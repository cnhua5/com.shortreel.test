package com.ss.texturerender.effect.vr.director.sensordirector;

import android.hardware.SensorEvent;
import android.view.MotionEvent;
import androidx.camera.video.AudioStats;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.math.Matrix3x3d;
import com.ss.texturerender.math.Quaternion;
import com.ss.texturerender.math.Vector3d;

/* loaded from: classes3.dex */
public class SensorFusionEkf {
    private static final double DEFAULT_GYRO_TIME = 0.009999999776482582d;
    private static final double EPSILON = 1.0E-15d;
    private static final double INITIAL_STATE_COVARIANCE = 25.0d;
    private static final double KMinAccelNoiseSigma = 0.75d;
    private static final double MAX_ACC_NORM_CHANGE = 0.15d;
    private static final double NANO_TO_SEC = 9.999999717180685E-10d;
    private static final double kMaxAccelNoiseSigma = 7.0d;
    private final String LOG_TAG;
    private Matrix3x3d mAccMeasureCovariance;
    private Matrix3x3d mAccMeasureJacobian;
    private double mAverageAccNormChange;
    private GyroBiasEstimator mBiasEstimator;
    private int mDisplayRotation;
    private Quaternion mEkfToHeadTracker;
    private Vector3d mGyroBias;
    private Vector3d mGyroSample;
    private TimeFilter mGyroTimeFilter;
    private Vector3d mInnovation;
    private Matrix3x3d mInnovationCovariance;
    private boolean mIsAlignedGravity;
    private Matrix3x3d mKalmanGain;
    private Quaternion mLastRotationFromStart;
    private double mPreviousAccNorm;
    private Matrix3x3d mProcessCovariance;
    private Quaternion mRotationFromStart;
    private int mSensorStartPos;
    private Vector3d mStartDirection;
    private Matrix3x3d mStateCovariance;
    private int mTexType;
    private long mGyroTimeStamp = -1;
    private double MAX_GYRO_DELAY = 0.03999999910593033d;
    private boolean mGyroEnableSmoother = false;
    private double mGyroSmoothFactor = 1.0d;
    private Quaternion mPreviousRotation = null;
    private long mAccTimeStamp = -1;
    private Vector3d mAccSample = new Vector3d();
    private boolean mIsDisableZrotation = false;
    private Vector3d mTestZrot = null;
    private double mRadius = 800.0d;

    public SensorFusionEkf(int i) {
        this.mTexType = -1;
        String logTag = TextureRenderLog.getLogTag(this);
        this.LOG_TAG = logTag;
        this.mTexType = i;
        reset();
        TextureRenderLog.i(this.mTexType, logTag, "new SensorFusionEkf");
    }

    private Vector3d computeInnovation(Quaternion quaternion) {
        Quaternion quaternionRotateInto = Quaternion.rotateInto(Quaternion.applyToVector(this.mStartDirection, quaternion), this.mAccSample);
        Vector3d axis = quaternionRotateInto.getAxis();
        axis.scale(quaternionRotateInto.getAngle());
        return axis;
    }

    private void computeMeasurementJacobian() {
        Quaternion quaternionFromAxisAndAngle;
        for (int i = 0; i < 3; i++) {
            Vector3d vector3d = new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
            vector3d.setComponent(i, 1.0E-7d);
            double length = vector3d.length();
            if (length < EPSILON) {
                quaternionFromAxisAndAngle = new Quaternion();
            } else {
                vector3d.normalize();
                quaternionFromAxisAndAngle = Quaternion.fromAxisAndAngle(vector3d, length);
            }
            Vector3d.sub(this.mInnovation, computeInnovation(quaternionFromAxisAndAngle.times(this.mRotationFromStart)), vector3d);
            vector3d.devide(1.0E-7d);
            this.mAccMeasureJacobian.set(0, i, vector3d.x);
            this.mAccMeasureJacobian.set(1, i, vector3d.y);
            this.mAccMeasureJacobian.set(2, i, vector3d.z);
        }
    }

    private Quaternion getRotationFromGyro(Vector3d vector3d, double d) {
        double length = vector3d.length();
        return length < EPSILON ? new Quaternion() : Quaternion.fromAxisAndAngle(vector3d.devide(length), (-d) * length);
    }

    private Quaternion rotationFromVector(Vector3d vector3d) {
        double length = vector3d.length();
        if (length < EPSILON) {
            return new Quaternion();
        }
        vector3d.normalize();
        return Quaternion.fromAxisAndAngle(vector3d, length);
    }

    private Quaternion slerp(Quaternion quaternion, Quaternion quaternion2, double d) {
        double x0 = quaternion.getX0();
        double x1 = quaternion.getX1();
        double x2 = quaternion.getX2();
        double x3 = quaternion.getX3();
        double x02 = quaternion2.getX0();
        double x12 = quaternion2.getX1();
        double x22 = quaternion2.getX2();
        double x32 = quaternion2.getX3();
        double d2 = (x3 * x32) + (x0 * x02) + (x1 * x12) + (x2 * x22);
        if (Math.abs(d2) >= 1.0d) {
            return new Quaternion(x0, x1, x2, x3);
        }
        double dAcos = Math.acos(d2);
        double dSqrt = Math.sqrt(1.0d - (d2 * d2));
        if (Math.abs(dSqrt) < 0.001d) {
            return new Quaternion((x0 * 0.5d) + (x02 * 0.5d), (x1 * 0.5d) + (x12 * 0.5d), (x2 * 0.5d) + (x22 * 0.5d), (x3 * 0.5d) + (x32 * 0.5d));
        }
        double dSin = Math.sin((1.0d - d) * dAcos) / dSqrt;
        double dSin2 = Math.sin(dAcos * d) / dSqrt;
        return new Quaternion((x0 * dSin) + (x02 * dSin2), (x1 * dSin) + (x12 * dSin2), (x2 * dSin) + (x22 * dSin2), (x3 * dSin) + (x32 * dSin2));
    }

    private void updateMeasurementCovariance() {
        double length = this.mAccSample.length();
        double dAbs = Math.abs(length - this.mPreviousAccNorm);
        this.mPreviousAccNorm = length;
        double d = (this.mAverageAccNormChange + dAbs) / 2.0d;
        this.mAverageAccNormChange = d;
        double dMin = Math.min(7.0d, ((d / MAX_ACC_NORM_CHANGE) * 6.25d) + KMinAccelNoiseSigma);
        this.mAccMeasureCovariance.setIdentity();
        this.mAccMeasureCovariance.scale(dMin * dMin);
    }

    private void updateStateCovariance(Matrix3x3d matrix3x3d) {
        this.mStateCovariance = Matrix3x3d.mult(Matrix3x3d.mult(matrix3x3d, this.mStateCovariance), matrix3x3d.transpose());
    }

    public int getDisplayRotation() {
        return this.mDisplayRotation;
    }

    public Quaternion getRotation() {
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "mDisplayRotation:" + this.mDisplayRotation + ",rotation:" + this.mRotationFromStart + ";acc:" + this.mAccSample.toString());
        Quaternion quaternionTimes = this.mRotationFromStart;
        if (quaternionTimes == null) {
            return null;
        }
        Quaternion quaternion = this.mLastRotationFromStart;
        if (quaternion != null) {
            quaternionTimes = quaternionTimes.times(quaternion);
        }
        Quaternion quaternion2 = new Quaternion();
        int i = this.mDisplayRotation;
        if (i == 1) {
            Quaternion quaternion3 = new Quaternion(-quaternionTimes.getX1(), quaternionTimes.getX0(), quaternionTimes.getX2(), quaternionTimes.getX3());
            quaternion2 = Quaternion.fromAxisAndAngle(new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d), 1.5707963267948966d);
            quaternionTimes = quaternion3;
        } else if (i == 2) {
            Quaternion quaternion4 = new Quaternion(-quaternionTimes.getX0(), -quaternionTimes.getX1(), quaternionTimes.getX2(), quaternionTimes.getX3());
            quaternion2 = Quaternion.fromAxisAndAngle(new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d), 3.141592653589793d);
            quaternionTimes = quaternion4;
        } else if (i == 3) {
            Quaternion quaternion5 = new Quaternion(quaternionTimes.getX1(), -quaternionTimes.getX0(), quaternionTimes.getX2(), quaternionTimes.getX3());
            quaternion2 = Quaternion.fromAxisAndAngle(new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d), 4.71238898038469d);
            quaternionTimes = quaternion5;
        }
        if (quaternionTimes == null) {
            return null;
        }
        Quaternion quaternion6 = this.mEkfToHeadTracker;
        if (quaternion6 != null) {
            quaternionTimes = quaternionTimes.times(quaternion6);
        }
        Quaternion quaternionTimes2 = quaternionTimes.times(quaternion2);
        if (this.mIsDisableZrotation) {
            if (this.mTestZrot == null) {
                this.mTestZrot = new Vector3d(1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
            }
            Vector3d vector3dApplyToVector = Quaternion.applyToVector(this.mTestZrot, quaternionTimes2);
            vector3dApplyToVector.setComponent(2, AudioStats.AUDIO_AMPLITUDE_NONE);
            quaternionTimes2 = quaternionTimes2.times(Quaternion.rotateInto(vector3dApplyToVector, this.mTestZrot));
        }
        if (!this.mGyroEnableSmoother) {
            return quaternionTimes2;
        }
        if (this.mPreviousRotation == null) {
            this.mPreviousRotation = quaternionTimes2;
        }
        Quaternion quaternionSlerp = slerp(this.mPreviousRotation, quaternionTimes2, this.mGyroSmoothFactor);
        this.mPreviousRotation = quaternionSlerp;
        return quaternionSlerp;
    }

    public boolean isAlignedGravity() {
        return this.mIsAlignedGravity;
    }

    public synchronized void processAcc(SensorEvent sensorEvent) {
        try {
            if (this.mAccTimeStamp > sensorEvent.timestamp) {
                return;
            }
            Vector3d vector3d = this.mAccSample;
            float[] fArr = sensorEvent.values;
            vector3d.set(fArr[0], fArr[1], fArr[2]);
            long j = sensorEvent.timestamp;
            this.mAccTimeStamp = j;
            this.mBiasEstimator.processAccelerometer(this.mAccSample, j);
            if (!this.mIsAlignedGravity) {
                this.mIsAlignedGravity = true;
                if (this.mSensorStartPos == 2) {
                    this.mStartDirection = new Vector3d(this.mAccSample);
                } else {
                    int i = this.mDisplayRotation;
                    if (i == 0) {
                        this.mStartDirection = new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE);
                    } else if (i == 1) {
                        this.mStartDirection = new Vector3d(1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
                    } else if (i == 2) {
                        this.mStartDirection = new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, -1.0d, AudioStats.AUDIO_AMPLITUDE_NONE);
                    } else if (i == 3) {
                        this.mStartDirection = new Vector3d(-1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE);
                    }
                }
                this.mRotationFromStart = Quaternion.rotateInto(this.mStartDirection, this.mAccSample);
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "rotation start:" + this.mRotationFromStart + ";acc:" + this.mAccSample.toString());
                this.mPreviousAccNorm = this.mAccSample.length();
                return;
            }
            updateMeasurementCovariance();
            this.mInnovation = computeInnovation(this.mRotationFromStart);
            computeMeasurementJacobian();
            Matrix3x3d matrix3x3dTranspose = this.mAccMeasureJacobian.transpose();
            Matrix3x3d.mult(this.mAccMeasureJacobian, this.mStateCovariance, this.mInnovationCovariance);
            Matrix3x3d matrix3x3d = this.mInnovationCovariance;
            Matrix3x3d.mult(matrix3x3d, matrix3x3dTranspose, matrix3x3d);
            Matrix3x3d matrix3x3d2 = this.mInnovationCovariance;
            Matrix3x3d.add(matrix3x3d2, this.mAccMeasureCovariance, matrix3x3d2);
            Matrix3x3d matrix3x3d3 = new Matrix3x3d();
            this.mInnovationCovariance.invert(matrix3x3d3);
            Matrix3x3d.mult(this.mStateCovariance, matrix3x3dTranspose, this.mKalmanGain);
            Matrix3x3d matrix3x3d4 = this.mKalmanGain;
            Matrix3x3d.mult(matrix3x3d4, matrix3x3d3, matrix3x3d4);
            Vector3d vector3d2 = new Vector3d();
            Matrix3x3d.mult(this.mKalmanGain, this.mInnovation, vector3d2);
            Matrix3x3d matrix3x3d5 = new Matrix3x3d();
            Matrix3x3d.mult(this.mKalmanGain, this.mAccMeasureJacobian, matrix3x3d5);
            Matrix3x3d matrix3x3d6 = new Matrix3x3d();
            matrix3x3d6.setIdentity();
            matrix3x3d6.minusEquals(matrix3x3d5);
            Matrix3x3d matrix3x3d7 = this.mStateCovariance;
            Matrix3x3d.mult(matrix3x3d6, matrix3x3d7, matrix3x3d7);
            Quaternion quaternionRotationFromVector = rotationFromVector(vector3d2);
            this.mRotationFromStart = quaternionRotationFromVector.times(this.mRotationFromStart);
            updateStateCovariance(Matrix3x3d.rotationMatrix3x3(quaternionRotationFromVector));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void processGyro(SensorEvent sensorEvent) {
        long j = this.mGyroTimeStamp;
        if (j > sensorEvent.timestamp) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "lastTime > curTime, return");
            return;
        }
        if (j > 0) {
            double filteredTime = (r2 - j) * NANO_TO_SEC;
            if (this.mGyroTimeFilter == null) {
                this.mGyroTimeFilter = new TimeFilter();
            }
            if (filteredTime > this.MAX_GYRO_DELAY) {
                filteredTime = this.mGyroTimeFilter.isFilterValid() ? this.mGyroTimeFilter.getFilteredTime() : DEFAULT_GYRO_TIME;
            } else {
                this.mGyroTimeFilter.addSample(filteredTime);
            }
            Vector3d vector3d = this.mGyroSample;
            float[] fArr = sensorEvent.values;
            vector3d.set(fArr[0], fArr[1], fArr[2]);
            this.mBiasEstimator.processGyroscope(this.mGyroSample, sensorEvent.timestamp);
            this.mBiasEstimator.getGyroBias(this.mGyroBias);
            if (this.mIsAlignedGravity) {
                Quaternion rotationFromGyro = getRotationFromGyro(this.mGyroSample.sub(this.mGyroBias), filteredTime);
                this.mRotationFromStart = rotationFromGyro.times(this.mRotationFromStart);
                updateStateCovariance(Matrix3x3d.rotationMatrix3x3(rotationFromGyro));
                this.mStateCovariance.plusEquals(this.mProcessCovariance.mult(filteredTime * filteredTime));
            }
        }
        this.mGyroTimeStamp = sensorEvent.timestamp;
    }

    public boolean processScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.mRotationFromStart = Quaternion.rotateInto(new Vector3d(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, -this.mRadius), new Vector3d(-f, f2, -this.mRadius)).times(this.mRotationFromStart);
        return true;
    }

    public void reset() {
        this.mGyroTimeFilter = new TimeFilter();
        this.mBiasEstimator = new GyroBiasEstimator();
        this.mRotationFromStart = new Quaternion();
        Matrix3x3d matrix3x3d = new Matrix3x3d();
        this.mStateCovariance = matrix3x3d;
        matrix3x3d.setIdentity();
        this.mStateCovariance.scale(INITIAL_STATE_COVARIANCE);
        this.mGyroSample = new Vector3d();
        this.mGyroBias = new Vector3d();
        Matrix3x3d matrix3x3d2 = new Matrix3x3d();
        this.mProcessCovariance = matrix3x3d2;
        matrix3x3d2.setIdentity();
        this.mIsAlignedGravity = false;
        this.mAccMeasureCovariance = new Matrix3x3d();
        this.mAccMeasureJacobian = new Matrix3x3d();
        this.mKalmanGain = new Matrix3x3d();
        this.mInnovationCovariance = new Matrix3x3d();
        this.mEkfToHeadTracker = null;
        this.mDisplayRotation = 0;
        this.mPreviousRotation = null;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "ekf reset");
    }

    public void setDisplayRotation(int i) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "display rotation:" + i);
        if (this.mDisplayRotation != i) {
            this.mPreviousRotation = null;
        }
        this.mDisplayRotation = i;
    }

    public void setGyroSmootherParam(boolean z, double d) {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "enable smoother:" + z + ",factor:" + d);
        this.mGyroEnableSmoother = z;
        this.mGyroSmoothFactor = d;
    }

    public void setIsDisableZrotation(boolean z) {
        this.mIsDisableZrotation = z;
    }

    public void setRotationFromStart(Quaternion quaternion) {
        this.mLastRotationFromStart = quaternion;
        this.mPreviousRotation = null;
    }

    public void setSensorStartPos(int i) {
        this.mSensorStartPos = i;
    }
}
