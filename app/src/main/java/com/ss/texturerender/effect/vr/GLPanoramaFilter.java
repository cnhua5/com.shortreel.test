package com.ss.texturerender.effect.vr;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.vr.director.IDirector;
import com.ss.texturerender.effect.vr.director.IDirectorEventListener;
import com.ss.texturerender.effect.vr.director.TouchDirector;
import com.ss.texturerender.effect.vr.director.picodirector.PicoDirector;
import com.ss.texturerender.effect.vr.director.sensordirector.SensorDirector;
import com.ss.texturerender.effect.vr.distortion.BrownDistortion;
import com.ss.texturerender.math.Quaternion;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.model.VideoRef;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class GLPanoramaFilter extends GLDefaultFilter implements IDirectorEventListener {
    private static final float DEFAULT_BORDER_SIZE_METER = 0.003f;
    private static final String cubemapShaderFragment = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvoid main() {\n    vec3 result = vec3((vTextureCoord - 0.5) / expandCoef + 0.5, 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
    private float DEFAULT_OUT_TEXTURE_SCALE;
    private float DEFAULT_PERSPEC_VIEW;
    private final String eac180FragShader;
    private final String eacFragShader;
    protected int mBackTextureSize;
    private float mCMPFaceInnerPadding;
    private float[] mCubeRotatesPerFace;
    private float[] mCubeTexOffsetPerFace;
    protected int mDesireViewSize;
    protected boolean mDidGetInitialModelMatrix;
    protected int mDirectMode;
    private Display mDisplay;
    private BrownDistortion mDistortion;
    private float[] mDistortionCoeffs;
    private short[][] mDistortionIndex;
    protected ShortBuffer[] mDistortionIndexBuffer;
    private float[][] mDistortionPos;
    private float[][] mDistortionTex;
    protected FloatBuffer[] mDistortionTextureBuffer;
    protected FloatBuffer[] mDistortionTriangleBuffer;
    protected int mEBO;
    private boolean mEnableTouchScaler;
    private float mExpandCoef;
    private int mExpandCoefHandle;
    private float[] mFov;
    private float[][] mFovTan;
    private int mFreezeDirector;
    protected float[] mFreezeModelMatrix;
    private float mHalfEyeDistance;
    private int mHeadposeCallbackCounter;
    private float[] mIdentityMat;
    protected float[] mInitialModelMatrixInvert;
    protected boolean mIsProcessed;
    private Quaternion mLastCallbackHeadpose;
    private float mLensToScreenDistance;
    private int mMVPMatrixHandle;
    protected float[] mModelMatrix;
    protected int mOffsetPitch;
    protected int mOffsetYaw;
    protected OrientationEventHandler mOrientationEventHandler;
    protected float mOutTextureScale;
    private int mPanoMode;
    protected float mPerspecView;
    public float mPerspecViewRatio;
    protected float[] mProjectionMatrix;
    protected float[] mRotateMatrix;
    private int mScreenH;
    private int mScreenW;
    protected IDirector mSensorDirector;
    protected boolean mSensorDirectorEnabled;
    protected int mSpaceOrientationPitch;
    protected int mTexVBO;
    private FloatBuffer mTextureVerticesRight;
    protected TouchDirector mTouchDirector;
    protected TouchScaler mTouchScaler;
    private float mTrayToLensDis;
    protected boolean mUseInitialHeadPoseAsFront;
    private int mVRModel;
    protected int mVerVBO;
    private int mVideoProjectModel;
    protected int mVideoStyle;
    protected float[] mViewMatrix;
    protected int mViewSize;
    private float mZOffset;
    private int mZOffsetHandle;
    private final String offsetCubicFragShader;
    private final String vertexDefaultShader;
    private static float[] SIDE_BY_SIDE_TEXSCALE_LEFT = {0.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    private static float[] SIDE_BY_SIDE_TEXSCALE_RIGHT = {0.5f, 0.0f, 0.5f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    private static float[] TOP_BOTTOM_TEXSCALE_LEFT = {1.0f, 0.0f, 0.0f, 0.0f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f};
    private static float[] TOP_BOTTOM_TEXSCALE_RIGHT = {1.0f, 0.0f, 0.0f, 0.0f, 0.5f, 0.5f, 0.0f, 0.0f, 0.0f};
    protected static float[] TEXSCALE_2D = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    private static float mRadius = 1.0f;
    private static float METERS_PER_INCH = 0.0254f;
    private static int LEFT = 0;
    private static int RIGHT = 1;
    private static float ZNEAR = 0.1f;
    private static float ZFAR = 100.0f;
    private static int RESOLUTION = 40;

    public class OrientationEventHandler extends OrientationEventListener {
        public OrientationEventHandler(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            GLPanoramaFilter gLPanoramaFilter = GLPanoramaFilter.this;
            TouchDirector touchDirector = gLPanoramaFilter.mTouchDirector;
            if (touchDirector != null) {
                touchDirector.updateDeviceOrientation(i, gLPanoramaFilter.mDirectMode != 2 && gLPanoramaFilter.mSensorDirectorEnabled);
            }
        }
    }

    public GLPanoramaFilter(int i, int i2) {
        super(i, i2);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nuniform mat4 u_MVPMatrix;\nuniform mat4 rotateMatrix;attribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;void main() {\n  gl_Position =  u_MVPMatrix * rotateMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n  verPosition = aPosition.xyz;}\n";
        this.eacFragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = 1.0 / 3.0 * clamp(floor(oriCoord.x * 3.0), 0.0, 2.0);\n    float yStep = 0.5 * step(0.5, oriCoord.y);\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 4.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 4.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture,  eacResult.xy);\n}";
        this.eac180FragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = -1.0 / 6.0 + step(1.0 / 6.0, oriCoord.x) / 3.0 + step(3.0 / 6.0, oriCoord.x) / 3.0 + step(2.0 / 3.0, oriCoord.x) / 6.0;\n    float yStep = 0.0;\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 2.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 2.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = step(0.0, -verPosition.z) * texture2D(sTexture, eacResult.xy);\n}";
        this.offsetCubicFragShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nvarying vec3 verPosition;\nuniform vec3 zOffset;\nuniform int cubemapMode;\nuniform vec2 texOffset[6];\nuniform mat2 rotates[6];\nuniform mat3 texScale;//one eye and two eye scale\nvec2 cubeToTexture(vec3 cubeCoord, float expand) {\n    vec2 result;\n    float absX = abs(cubeCoord.x);\n    float absY = abs(cubeCoord.y);\n    float absZ = abs(cubeCoord.z);\n    int index;//0:left 1:front 2:right 3:top 4:back 5:bottom\n    if (-cubeCoord.z >= absX && -cubeCoord.z >= absY) {\n        result = vec2(cubeCoord.x, cubeCoord.y);\n        index = 1;\n    } else if (cubeCoord.z >= absX && cubeCoord.z >= absY) {\n        result = vec2(-cubeCoord.x, cubeCoord.y);\n        index = 4;\n    } else if (cubeCoord.y >= absX && cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, cubeCoord.z);\n        index = 3;\n    } else if (-cubeCoord.y >= absX && -cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, -cubeCoord.z);\n        index = 5;\n    } else if (cubeCoord.x >= absY && cubeCoord.x >= absZ) {\n        result = vec2(cubeCoord.z, cubeCoord.y);\n        index = 2;\n    } else {\n        result = vec2(-cubeCoord.z, cubeCoord.y);\n        index = 0;\n    }\n    result = result * rotates[index] / expand;\n    result = vec2((result.x + 1.0) / 6.0, (result.y + 1.0) / 4.0) + texOffset[index];\n    return result;\n}\nvec2 offsetCubicTransFunc(vec3 inCubePosition) {\n    inCubePosition = inCubePosition - zOffset;\n    inCubePosition = inCubePosition / max(max(abs(inCubePosition.x),abs(inCubePosition.y)),abs(inCubePosition.z));\n    return cubeToTexture(inCubePosition, expandCoef);\n}\nvoid main() {\n    vec3 result = vec3(offsetCubicTransFunc(verPosition),1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
        this.mExpandCoef = 1.0f;
        this.mOffsetYaw = 0;
        this.mOffsetPitch = 0;
        this.mSpaceOrientationPitch = 0;
        this.mProjectionMatrix = new float[16];
        this.mModelMatrix = new float[16];
        this.mFreezeModelMatrix = new float[16];
        this.mInitialModelMatrixInvert = new float[16];
        this.mDidGetInitialModelMatrix = false;
        this.mUseInitialHeadPoseAsFront = false;
        this.mViewMatrix = new float[16];
        this.mRotateMatrix = new float[16];
        this.mSensorDirectorEnabled = true;
        this.mPanoMode = 2;
        this.mVideoStyle = 1;
        this.mVRModel = 1;
        this.mVideoProjectModel = 1;
        this.mViewSize = 360;
        this.mDesireViewSize = 360;
        this.mBackTextureSize = 180;
        this.mDirectMode = 1;
        this.DEFAULT_PERSPEC_VIEW = 100.0f;
        this.mPerspecView = 100.0f;
        this.mPerspecViewRatio = 1.0f;
        this.mFov = new float[]{100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f};
        this.mHalfEyeDistance = 0.03f;
        this.mIsProcessed = false;
        this.mLensToScreenDistance = 0.042f;
        this.mDistortionCoeffs = new float[]{0.441f, 0.156f};
        this.mTrayToLensDis = 0.035f;
        this.mScreenW = -1;
        this.mScreenH = -1;
        this.DEFAULT_OUT_TEXTURE_SCALE = 1.1f;
        this.mOutTextureScale = 1.1f;
        this.mTextureVerticesRight = null;
        this.mEBO = -1;
        this.mTexVBO = -1;
        this.mVerVBO = -1;
        this.mCMPFaceInnerPadding = 0.0f;
        this.mHeadposeCallbackCounter = 0;
        this.mLastCallbackHeadpose = null;
        this.mFreezeDirector = 0;
        this.mOrientationEventHandler = null;
        construct();
    }

    private float[] calculateFov(float f, float f2) {
        float f3 = this.mHalfEyeDistance;
        float f4 = f2 - (this.mTrayToLensDis - DEFAULT_BORDER_SIZE_METER);
        return new float[]{Math.min((float) Math.atan(this.mDistortion.distort(((f / 2.0f) - f3) / this.mLensToScreenDistance, 0.0f)[0]), (float) Math.toRadians(this.mFov[0])), Math.min((float) Math.atan(this.mDistortion.distort(f3 / this.mLensToScreenDistance, 0.0f)[0]), (float) Math.toRadians(this.mFov[1])), Math.min((float) Math.atan(this.mDistortion.distort(0.0f, r1 / this.mLensToScreenDistance)[1]), (float) Math.toRadians(this.mFov[2])), Math.min((float) Math.atan(this.mDistortion.distort(0.0f, f4 / this.mLensToScreenDistance)[1]), (float) Math.toRadians(this.mFov[3]))};
    }

    private void initGLData() {
        if (this.mEBO <= 0) {
            int[] iArr = new int[1];
            GLES20.glGenBuffers(1, iArr, 0);
            int i = iArr[0];
            if (i == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "glGenBuffers bufferID: 0");
                return;
            }
            this.mEBO = i;
        }
        if (this.mIndexBuffers == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "mIndexBuffers is null");
            return;
        }
        GLES20.glBindBuffer(34963, this.mEBO);
        this.mIndexBuffers.position(0);
        GLES20.glBufferData(34963, this.mIndexBuffers.capacity() * 2, this.mIndexBuffers, 35044);
        GLES20.glBindBuffer(34963, 0);
        if (this.mVerVBO <= 0) {
            int[] iArr2 = new int[1];
            GLES20.glGenBuffers(1, iArr2, 0);
            int i2 = iArr2[0];
            if (i2 == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "glGenBuffers bufferID: 0");
                return;
            }
            this.mVerVBO = i2;
        }
        if (this.mTriangleVertices == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "mTriangleVertices is null");
            return;
        }
        GLES20.glBindBuffer(34962, this.mVerVBO);
        this.mTriangleVertices.position(0);
        GLES20.glBufferData(34962, this.mTriangleVertices.capacity() * 4, this.mTriangleVertices, 35044);
        GLES20.glBindBuffer(34962, 0);
        if (this.mTexVBO <= 0) {
            int[] iArr3 = new int[1];
            GLES20.glGenBuffers(1, iArr3, 0);
            int i3 = iArr3[0];
            if (i3 == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "glGenBuffers bufferID: 0");
                return;
            }
            this.mTexVBO = i3;
        }
        if (this.mTextureVertices == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "mTextureVertices is null");
            return;
        }
        GLES20.glBindBuffer(34962, this.mTexVBO);
        this.mTextureVertices.position(0);
        GLES20.glBufferData(34962, this.mTextureVertices.capacity() * 4, this.mTextureVertices, 35044);
        GLES20.glBindBuffer(34962, 0);
    }

    private void renderDistortion(int i) {
        this.mDistortionTriangleBuffer[i].position(0);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 2, 5126, false, 8, (Buffer) this.mDistortionTriangleBuffer[i]);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mDistortionTextureBuffer[i].position(0);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, 8, (Buffer) this.mDistortionTextureBuffer[i]);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        this.mDistortionIndexBuffer[i].position(0);
        GLES20.glDrawElements(5, this.mDistortionIndexBuffer[i].remaining(), 5123, this.mDistortionIndexBuffer[i]);
    }

    private void updateDistortionParam(boolean z) {
        if (this.mPanoMode != 2 || DeviceManager.isVRDevice()) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Context context = TextureRenderManager.getManager().getContext();
        if (context != null) {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        }
        int i = displayMetrics.widthPixels;
        if (i == this.mScreenW && displayMetrics.heightPixels == this.mScreenH && !z) {
            return;
        }
        this.mScreenW = i;
        int i2 = displayMetrics.heightPixels;
        this.mScreenH = i2;
        float f = i / displayMetrics.xdpi;
        float f2 = METERS_PER_INCH;
        float f3 = f * f2;
        float f4 = (i2 / displayMetrics.ydpi) * f2;
        float[] fArrCalculateFov = calculateFov(f3, f4);
        this.mFovTan[LEFT][0] = (float) Math.tan(fArrCalculateFov[0]);
        this.mFovTan[LEFT][1] = (float) Math.tan(fArrCalculateFov[1]);
        this.mFovTan[LEFT][2] = (float) Math.tan(fArrCalculateFov[2]);
        this.mFovTan[LEFT][3] = (float) Math.tan(fArrCalculateFov[3]);
        this.mFovTan[RIGHT][0] = (float) Math.tan(fArrCalculateFov[1]);
        this.mFovTan[RIGHT][1] = (float) Math.tan(fArrCalculateFov[0]);
        this.mFovTan[RIGHT][2] = (float) Math.tan(fArrCalculateFov[2]);
        this.mFovTan[RIGHT][3] = (float) Math.tan(fArrCalculateFov[3]);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "realFov:" + Arrays.toString(fArrCalculateFov) + "screenWInMeter:" + f3 + " screenHInMeter:" + f4);
        float f5 = this.mLensToScreenDistance;
        float f6 = f3 / f5;
        float f7 = f4 / f5;
        float f8 = f3 / 2.0f;
        float f9 = this.mHalfEyeDistance;
        float f10 = (f8 - f9) / f5;
        float f11 = (f8 + f9) / f5;
        float f12 = (this.mTrayToLensDis - DEFAULT_BORDER_SIZE_METER) / f5;
        float fTan = (float) (Math.tan(fArrCalculateFov[0]) + Math.tan(fArrCalculateFov[1]));
        float fTan2 = (float) (Math.tan(fArrCalculateFov[2]) + Math.tan(fArrCalculateFov[3]));
        float fTan3 = (float) Math.tan(fArrCalculateFov[0]);
        float fTan4 = (float) Math.tan(fArrCalculateFov[1]);
        float fTan5 = (float) Math.tan(fArrCalculateFov[2]);
        updateMesh(LEFT, f6, f7, f10, f12, fTan, fTan2, fTan3, fTan5);
        updateMesh(RIGHT, f6, f7, f11, f12, fTan, fTan2, fTan4, fTan5);
    }

    private void updateMesh(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        int i2;
        float f9 = i == LEFT ? 0.0f : 0.5f;
        int i3 = 0;
        while (true) {
            if (i3 >= RESOLUTION) {
                break;
            }
            float f10 = (i3 * 1.0f) / (r3 - 1);
            int i4 = 0;
            while (true) {
                if (i4 < RESOLUTION) {
                    float f11 = (i4 * 1.0f) / (r7 - 1);
                    float[] fArrDistortInverse = this.mDistortion.distortInverse((f11 * f5) - f7, (f10 * f6) - f8);
                    float f12 = (fArrDistortInverse[0] + f3) / f;
                    float f13 = (fArrDistortInverse[1] + f4) / f2;
                    int i5 = ((RESOLUTION * i3) + i4) * 2;
                    float[] fArr = this.mDistortionPos[i];
                    fArr[i5] = (f12 * 2.0f) - 1.0f;
                    int i6 = i5 + 1;
                    fArr[i6] = (f13 * 2.0f) - 1.0f;
                    float[] fArr2 = this.mDistortionTex[i];
                    fArr2[i5] = (f11 / 2.0f) + f9;
                    fArr2[i6] = f10;
                    i4++;
                }
            }
            i3++;
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < RESOLUTION - 1; i9++) {
            if (i9 > 0) {
                short[] sArr = this.mDistortionIndex[i];
                sArr[i7] = sArr[i7 - 1];
                i7++;
            }
            int i10 = 0;
            while (true) {
                i2 = RESOLUTION;
                if (i10 < i2) {
                    if (i10 > 0) {
                        i8 = i9 % 2 == 0 ? i8 + 1 : i8 - 1;
                    }
                    short[] sArr2 = this.mDistortionIndex[i];
                    int i11 = i7 + 1;
                    sArr2[i7] = (short) i8;
                    i7 += 2;
                    sArr2[i11] = (short) (i2 + i8);
                    i10++;
                }
            }
            i8 += i2;
        }
        this.mDistortionTriangleBuffer[i] = ByteBuffer.allocateDirect(this.mDistortionPos[i].length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mDistortionTriangleBuffer[i].put(this.mDistortionPos[i]).position(0);
        this.mDistortionTextureBuffer[i] = ByteBuffer.allocateDirect(this.mDistortionTex[i].length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mDistortionTextureBuffer[i].put(this.mDistortionTex[i]).position(0);
        this.mDistortionIndexBuffer[i] = ByteBuffer.allocateDirect(this.mDistortionIndex[i].length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
        this.mDistortionIndexBuffer[i].put(this.mDistortionIndex[i]).position(0);
    }

    public void construct() {
        this.mOrder = 90;
        this.mEnableTouchScaler = true;
        this.mTouchScaler = new TouchScaler(this.mTexType);
        this.mDistortion = new BrownDistortion(this.mDistortionCoeffs, this.mTexType);
        int i = RESOLUTION;
        Class cls = Float.TYPE;
        this.mDistortionTex = (float[][]) Array.newInstance((Class<?>) cls, 2, i * i * 2);
        int i2 = RESOLUTION;
        this.mDistortionPos = (float[][]) Array.newInstance((Class<?>) cls, 2, i2 * i2 * 2);
        int i3 = RESOLUTION;
        this.mDistortionIndex = (short[][]) Array.newInstance((Class<?>) Short.TYPE, 2, ((i3 - 1) * 2 * i3) + (i3 - 2));
        this.mDistortionTriangleBuffer = new FloatBuffer[2];
        this.mDistortionTextureBuffer = new FloatBuffer[2];
        this.mDistortionIndexBuffer = new ShortBuffer[2];
        this.mFovTan = (float[][]) Array.newInstance((Class<?>) cls, 2, 4);
        float[] fArr = new float[16];
        this.mIdentityMat = fArr;
        Matrix.setIdentityM(fArr, 0);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLPanoramaFilter");
    }

    public void draw(ShortBuffer shortBuffer) {
        float[] fArr = new float[16];
        Matrix.multiplyMM(fArr, 0, this.mViewMatrix, 0, this.mModelMatrix, 0);
        Matrix.multiplyMM(fArr, 0, this.mProjectionMatrix, 0, fArr, 0);
        GLES20.glUniformMatrix4fv(this.mMVPMatrixHandle, 1, false, fArr, 0);
        shortBuffer.position(0);
        GLES20.glBindBuffer(34963, this.mEBO);
        GLES20.glDrawElements(4, shortBuffer.remaining(), 5123, 0);
        GLES20.glBindBuffer(34963, 0);
    }

    public float getExpandCoef() {
        return this.mExpandCoef;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        if (i == 10004 && DeviceManager.isVRDevice()) {
            return 36197;
        }
        return i == 10012 ? this.mPanoMode : super.getIntOption(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getShaderType() {
        /*
            r5 = this;
            int r0 = r5.mViewSize
            r1 = 90
            r2 = 1
            if (r0 != r1) goto L8
            goto L17
        L8:
            r1 = 180(0xb4, float:2.52E-43)
            if (r0 != r1) goto L16
            int r0 = r5.mVRModel
            if (r0 != r2) goto L16
            int r0 = r5.mVideoProjectModel
            r2 = 2
            if (r0 != r2) goto L16
            goto L17
        L16:
            r2 = 0
        L17:
            int r0 = r5.mTexType
            java.lang.String r1 = r5.LOG_TAG
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "pano_eac:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            com.ss.texturerender.TextureRenderLog.i(r0, r1, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.vr.GLPanoramaFilter.getShaderType():int");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i == 11000) {
            return "attribute vec4 aPosition;\nuniform mat4 u_MVPMatrix;\nuniform mat4 rotateMatrix;attribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;void main() {\n  gl_Position =  u_MVPMatrix * rotateMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n  verPosition = aPosition.xyz;}\n";
        }
        if (i != 11001) {
            return super.getStringOption(i);
        }
        int i2 = this.mVRModel;
        return i2 == 2 ? this.mViewSize == 180 ? "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = -1.0 / 6.0 + step(1.0 / 6.0, oriCoord.x) / 3.0 + step(3.0 / 6.0, oriCoord.x) / 3.0 + step(2.0 / 3.0, oriCoord.x) / 6.0;\n    float yStep = 0.0;\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 2.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 2.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = step(0.0, -verPosition.z) * texture2D(sTexture, eacResult.xy);\n}" : "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = 1.0 / 3.0 * clamp(floor(oriCoord.x * 3.0), 0.0, 2.0);\n    float yStep = 0.5 * step(0.5, oriCoord.y);\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 4.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 4.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture,  eacResult.xy);\n}" : i2 == 3 ? "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nvarying vec3 verPosition;\nuniform vec3 zOffset;\nuniform int cubemapMode;\nuniform vec2 texOffset[6];\nuniform mat2 rotates[6];\nuniform mat3 texScale;//one eye and two eye scale\nvec2 cubeToTexture(vec3 cubeCoord, float expand) {\n    vec2 result;\n    float absX = abs(cubeCoord.x);\n    float absY = abs(cubeCoord.y);\n    float absZ = abs(cubeCoord.z);\n    int index;//0:left 1:front 2:right 3:top 4:back 5:bottom\n    if (-cubeCoord.z >= absX && -cubeCoord.z >= absY) {\n        result = vec2(cubeCoord.x, cubeCoord.y);\n        index = 1;\n    } else if (cubeCoord.z >= absX && cubeCoord.z >= absY) {\n        result = vec2(-cubeCoord.x, cubeCoord.y);\n        index = 4;\n    } else if (cubeCoord.y >= absX && cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, cubeCoord.z);\n        index = 3;\n    } else if (-cubeCoord.y >= absX && -cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, -cubeCoord.z);\n        index = 5;\n    } else if (cubeCoord.x >= absY && cubeCoord.x >= absZ) {\n        result = vec2(cubeCoord.z, cubeCoord.y);\n        index = 2;\n    } else {\n        result = vec2(-cubeCoord.z, cubeCoord.y);\n        index = 0;\n    }\n    result = result * rotates[index] / expand;\n    result = vec2((result.x + 1.0) / 6.0, (result.y + 1.0) / 4.0) + texOffset[index];\n    return result;\n}\nvec2 offsetCubicTransFunc(vec3 inCubePosition) {\n    inCubePosition = inCubePosition - zOffset;\n    inCubePosition = inCubePosition / max(max(abs(inCubePosition.x),abs(inCubePosition.y)),abs(inCubePosition.z));\n    return cubeToTexture(inCubePosition, expandCoef);\n}\nvoid main() {\n    vec3 result = vec3(offsetCubicTransFunc(verPosition),1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}" : (i2 == 4 || i2 == 5) ? cubemapShaderFragment : super.getStringOption(i);
    }

    public void handleDirectModeChange() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleDirectModeChange mDirectMode:" + this.mDirectMode);
        int i = this.mDirectMode;
        if (i == 1) {
            startSensorDirector();
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.unRegisterTouchListener(this.mTouchDirector);
                return;
            }
            return;
        }
        if (i != 2) {
            startSensorDirector();
            registTouchDirector();
        } else {
            IDirector iDirector = this.mSensorDirector;
            if (iDirector != null) {
                iDirector.stop();
            }
            registTouchDirector();
        }
    }

    public void handleTouchScalerChange() {
        if (this.mSurfaceTexture == null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "Error: handleTouchScalerChange mSurfaceTexture is null");
            return;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleTouchScalerChange mEnableTouchScaler:" + this.mEnableTouchScaler);
        if (this.mEnableTouchScaler) {
            this.mTouchScaler.start();
            this.mSurfaceTexture.registerTouchListener(this.mTouchScaler);
        } else {
            this.mSurfaceTexture.unRegisterTouchListener(this.mTouchScaler);
            this.mTouchScaler.stop();
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        GLPanoramaFilter gLPanoramaFilter;
        boolean z;
        TouchScaler touchScaler;
        Context context;
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_VR_MODEL)) {
            int i = bundle.getInt(TextureRenderKeys.KEY_IS_VR_MODEL);
            this.mVRModel = i;
            this.mVideoProjectModel = i;
        }
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_VIDEO_PROJECTION_MODEL)) {
            this.mVideoProjectModel = bundle.getInt(TextureRenderKeys.KEY_IS_VIDEO_PROJECTION_MODEL);
        }
        this.mViewSize = bundle.getInt(TextureRenderKeys.KEY_IS_VIEW_SIZE, 360);
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture == null) {
                return -1;
            }
            videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
            return -1;
        }
        this.mMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "u_MVPMatrix");
        this.mExpandCoefHandle = GLES20.glGetUniformLocation(this.mProgram, "expandCoef");
        this.mZOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "zOffset");
        Matrix.setIdentityM(this.mModelMatrix, 0);
        Matrix.setIdentityM(this.mViewMatrix, 0);
        Matrix.setIdentityM(this.mProjectionMatrix, 0);
        this.mIsProcessed = false;
        this.mFreezeDirector = 0;
        this.mPanoMode = bundle.getInt(TextureRenderKeys.KEY_IS_PANORAMA_MODE, 2);
        boolean z2 = true;
        this.mVideoStyle = bundle.getInt(TextureRenderKeys.KEY_IS_VIDEO_STYLE, 1);
        this.mDirectMode = bundle.getInt(TextureRenderKeys.KEY_IS_DIRECT_MODE, 1);
        this.mUseInitialHeadPoseAsFront = bundle.getInt(TextureRenderKeys.KEY_IS_USE_INITIAL_HEAD_POSE_AS_FRONT, 0) != 0;
        this.mPerspecView = bundle.getFloat(TextureRenderKeys.KEY_IS_PERSPECTIVE_VIEW, this.DEFAULT_PERSPEC_VIEW);
        this.mDesireViewSize = bundle.getInt(TextureRenderKeys.KEY_IS_DESIRE_VIEW_SIZE, this.mViewSize);
        this.mOutTextureScale = bundle.getFloat(TextureRenderKeys.KEY_IS_VR_OUT_TEXTURE_SCALE, this.DEFAULT_OUT_TEXTURE_SCALE);
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_BACKGROUND_TEXTURE_SIZE)) {
            this.mBackTextureSize = bundle.getInt(TextureRenderKeys.KEY_IS_BACKGROUND_TEXTURE_SIZE);
        }
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_EXPAND_COEF)) {
            this.mExpandCoef = bundle.getFloat(TextureRenderKeys.KEY_IS_EXPAND_COEF);
        }
        this.mZOffset = bundle.getFloat(TextureRenderKeys.KEY_IS_Z_OFFSET, 0.0f);
        this.mOffsetYaw = bundle.getInt(TextureRenderKeys.KEY_IS_YAW);
        this.mOffsetPitch = bundle.getInt(TextureRenderKeys.KEY_IS_PITCH);
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_SPACE_ORIENTATION_PITCH)) {
            this.mSpaceOrientationPitch = bundle.getInt(TextureRenderKeys.KEY_IS_SPACE_ORIENTATION_PITCH);
        }
        this.mCMPFaceInnerPadding = bundle.getFloat(TextureRenderKeys.KEY_IS_CMP_FACE_INNER_PADDING, 0.0f);
        if (this.mDisplay == null) {
            this.mDisplay = ((WindowManager) TextureRenderManager.getManager().getContext().getSystemService("window")).getDefaultDisplay();
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "display rotation:" + this.mDisplay.getRotation() + ",perspec:" + this.mPerspecView);
        updateRenderParam(null, null);
        initGLData();
        TouchDirector touchDirector = new TouchDirector(this.mDisplay);
        this.mTouchDirector = touchDirector;
        touchDirector.start();
        this.mTouchDirector.setRadius(800.0f);
        if (this.mSensorDirector != null) {
            gLPanoramaFilter = this;
        } else {
            if (DeviceManager.isVRDevice()) {
                this.mSensorDirector = new PicoDirector(this.mDisplay);
            } else {
                Context context2 = TextureRenderManager.getManager().getContext();
                if (context2 != null) {
                    gLPanoramaFilter = this;
                    gLPanoramaFilter.mSensorDirector = new SensorDirector(context2, this.mDisplay, bundle.getInt(TextureRenderKeys.KEY_IS_SENSOR_START_POS, 1), bundle.getInt(TextureRenderKeys.KEY_IS_SENSOR_RESET_POS, 2), this.mTexType, bundle.getInt(TextureRenderKeys.KEY_IS_SENSOR_SMOOTHER_ENABLED, 0), bundle.getFloat(TextureRenderKeys.KEY_IS_SENSOR_SMOOTH_FACTOR, 1.0f), gLPanoramaFilter);
                }
            }
            gLPanoramaFilter = this;
        }
        IDirector iDirector = gLPanoramaFilter.mSensorDirector;
        if (iDirector != null) {
            iDirector.setParam(bundle);
        }
        if (gLPanoramaFilter.mOrientationEventHandler == null && bundle.getInt(TextureRenderKeys.KEY_IS_HANDLE_DEVICE_ORIENTATION_ENABLED, 0) != 0 && !DeviceManager.isVRDevice() && (context = TextureRenderManager.getManager().getContext()) != null) {
            gLPanoramaFilter.mOrientationEventHandler = new OrientationEventHandler(context);
        }
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_FOV)) {
            gLPanoramaFilter.mFov = bundle.getFloatArray(TextureRenderKeys.KEY_IS_FOV);
            z = true;
        } else {
            z = false;
        }
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_DISTORTION_COEFFS)) {
            gLPanoramaFilter.mDistortionCoeffs = bundle.getFloatArray(TextureRenderKeys.KEY_IS_DISTORTION_COEFFS);
            z = true;
        }
        if (bundle.containsKey(TextureRenderKeys.KEY_IS_LENS_TO_SCREEN_DISTANCE)) {
            gLPanoramaFilter.mLensToScreenDistance = bundle.getFloat(TextureRenderKeys.KEY_IS_LENS_TO_SCREEN_DISTANCE);
        } else {
            z2 = z;
        }
        updateDistortionParam(z2);
        if (gLPanoramaFilter.mEnableTouchScaler && (touchScaler = gLPanoramaFilter.mTouchScaler) != null) {
            touchScaler.setMaxScale(bundle.getFloat(TextureRenderKeys.KEY_IS_VR_MAX_SCALE, 4.0f));
            gLPanoramaFilter.mTouchScaler.setMinScale(bundle.getFloat(TextureRenderKeys.KEY_IS_VR_MIN_SCALE, 0.2f));
        }
        TextureRenderLog.i(gLPanoramaFilter.mTexType, gLPanoramaFilter.LOG_TAG, "init, manu:" + Build.MANUFACTURER);
        return 0;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirectorEventListener
    public void onDisplayRotationChanged(int i, boolean z) {
        if (z) {
            this.mSurfaceTexture.setOption(128, 1);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTextureGenTexture;
        EffectTexture effectTextureGenTexture2;
        VideoSurfaceTexture videoSurfaceTexture;
        Quaternion quaternion;
        float[] fArr;
        if (!this.mIsProcessed) {
            this.mIsProcessed = true;
            OrientationEventHandler orientationEventHandler = this.mOrientationEventHandler;
            if (orientationEventHandler != null) {
                orientationEventHandler.enable();
            }
            handleDirectModeChange();
            handleTouchScalerChange();
        }
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.notifyError(12, this.mEffectType, "error, texture miss match, accept:" + this.mInTextureTarget + ",in:" + effectTexture.getTexTarget());
                return effectTexture;
            }
        } else {
            if (this.mProgram != 0) {
                VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                if (videoSurfaceTexture3 != null) {
                    videoSurfaceTexture3.currentEffectProcessBegin(this.mEffectType);
                }
                GLES20.glUseProgram(this.mProgram);
                this.mViewPortWidth = this.mSurfaceTexture.getViewportWidth();
                this.mViewPortHeight = this.mSurfaceTexture.getViewportHeight();
                if (this.mVideoStyle == 1) {
                    updateRenderParam(effectTexture, frameBuffer);
                }
                GLES20.glBindBuffer(34962, this.mVerVBO);
                GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, 0);
                GLES20.glEnableVertexAttribArray(this.maPositionHandle);
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindBuffer(34962, this.mTexVBO);
                GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, 0);
                GLES20.glEnableVertexAttribArray(this.maTextureHandle);
                GLES20.glBindBuffer(34962, 0);
                if (this.mSensorDirectorEnabled || (fArr = this.mFreezeModelMatrix) == null) {
                    IDirector iDirector = this.mSensorDirector;
                    if (iDirector != null && this.mDirectMode != 2) {
                        iDirector.getView(this.mModelMatrix, 0);
                    }
                    if (!this.mDidGetInitialModelMatrix) {
                        Matrix.invertM(this.mInitialModelMatrixInvert, 0, this.mModelMatrix, 0);
                        this.mDidGetInitialModelMatrix = true;
                    }
                    if (this.mDirectMode != 2 && this.mUseInitialHeadPoseAsFront) {
                        float[] fArr2 = this.mModelMatrix;
                        Matrix.multiplyMM(fArr2, 0, fArr2, 0, this.mInitialModelMatrixInvert, 0);
                    }
                } else {
                    this.mModelMatrix = fArr;
                    if (!this.mDidGetInitialModelMatrix) {
                        IDirector iDirector2 = this.mSensorDirector;
                        if (iDirector2 != null && this.mDirectMode != 2) {
                            iDirector2.getView(fArr, 0);
                        }
                        Matrix.invertM(this.mInitialModelMatrixInvert, 0, this.mModelMatrix, 0);
                        float[] fArr3 = this.mModelMatrix;
                        Matrix.multiplyMM(fArr3, 0, fArr3, 0, this.mInitialModelMatrixInvert, 0);
                        this.mFreezeModelMatrix = this.mModelMatrix;
                        this.mDidGetInitialModelMatrix = true;
                    }
                }
                Matrix.setIdentityM(this.mRotateMatrix, 0);
                if (!DeviceManager.isVRDevice() || this.mOffsetYaw != 0 || this.mOffsetPitch != 0) {
                    Matrix.rotateM(this.mRotateMatrix, 0, this.mTouchDirector.getDiffX() + this.mOffsetPitch, 1.0f, 0.0f, 0.0f);
                    Matrix.rotateM(this.mRotateMatrix, 0, this.mTouchDirector.getDiffY() - this.mOffsetYaw, 0.0f, 1.0f, 0.0f);
                }
                Matrix.rotateM(this.mRotateMatrix, 0, this.mSpaceOrientationPitch, 1.0f, 0.0f, 0.0f);
                float[] fArr4 = new float[16];
                Matrix.multiplyMM(fArr4, 0, this.mModelMatrix, 0, this.mRotateMatrix, 0);
                Matrix.invertM(fArr4, 0, fArr4, 0);
                Quaternion quaternion2 = new Quaternion(fArr4);
                this.mSurfaceTexture.setHeadPose(quaternion2);
                this.mHeadposeCallbackCounter++;
                VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
                int intOption = this.mHeadposeCallbackCounter % (videoSurfaceTexture4 != null ? videoSurfaceTexture4.getIntOption(135) : 1);
                this.mHeadposeCallbackCounter = intOption;
                if (intOption == 0 && ((quaternion = this.mLastCallbackHeadpose) == null || Math.abs(quaternion.getX0() - quaternion2.getX0()) + Math.abs(this.mLastCallbackHeadpose.getX1() - quaternion2.getX1()) + Math.abs(this.mLastCallbackHeadpose.getX2() - quaternion2.getX2()) + Math.abs(this.mLastCallbackHeadpose.getX3() - quaternion2.getX3()) > 0.001d)) {
                    VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
                    if (videoSurfaceTexture5 != null) {
                        videoSurfaceTexture5.onHeadposeChanged(quaternion2);
                    }
                    this.mLastCallbackHeadpose = quaternion2;
                }
                float scale = this.mTouchScaler.getScale();
                GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.mProgram, "rotateMatrix"), 1, false, this.mRotateMatrix, 0);
                if (this.mVRModel == 3) {
                    GLES20.glUniform2fv(GLES20.glGetUniformLocation(this.mProgram, "texOffset"), 6, this.mCubeTexOffsetPerFace, 0);
                    GLES20.glUniformMatrix2fv(GLES20.glGetUniformLocation(this.mProgram, "rotates"), 6, false, this.mCubeRotatesPerFace, 0);
                    GLES20.glUniform3f(this.mZOffsetHandle, 0.0f, 0.0f, this.mZOffset);
                }
                GLES20.glUniform1f(this.mExpandCoefHandle, this.mExpandCoef);
                float viewportWidth = (this.mSurfaceTexture.getViewportWidth() * 1.0f) / this.mSurfaceTexture.getViewportHeight();
                this.mPerspecViewRatio = viewportWidth > 1.0f ? viewportWidth : 1.0f;
                if (frameBuffer != null) {
                    updateOutTexSize(viewportWidth);
                    effectTextureGenTexture = genTexture();
                    if (effectTextureGenTexture != null) {
                        frameBuffer.bindTexture2D(effectTextureGenTexture.getTexID());
                        this.mViewPortWidth = this.mOutTexWidth;
                        this.mViewPortHeight = this.mOutTexHeight;
                    }
                } else {
                    effectTextureGenTexture = null;
                }
                if (this.mNeedClear) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
                GLES20.glUniform1i(this.mInputTextureHandle, 0);
                if (this.mPanoMode == 1) {
                    GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, TEXSCALE_2D, 0);
                    Matrix.perspectiveM(this.mProjectionMatrix, 0, this.mPerspecView / this.mPerspecViewRatio, viewportWidth, 0.1f, 100.0f);
                    Matrix.scaleM(this.mProjectionMatrix, 0, scale, scale, 1.0f);
                    GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
                    Matrix.setLookAtM(this.mViewMatrix, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
                    draw(this.mIndexBuffers);
                    effectTexture.giveBack();
                } else {
                    if (DeviceManager.isVRDevice()) {
                        Matrix.perspectiveM(this.mProjectionMatrix, 0, this.mPerspecView, viewportWidth / 2.0f, 0.1f, 100.0f);
                    } else {
                        updateDistortionParam(false);
                        float[] fArr5 = this.mProjectionMatrix;
                        float[] fArr6 = this.mFovTan[LEFT];
                        float f = -fArr6[0];
                        float f2 = ZNEAR;
                        Matrix.frustumM(fArr5, 0, f * f2, fArr6[1] * f2, (-fArr6[2]) * f2, fArr6[3] * f2, f2, ZFAR);
                    }
                    if (this.mVideoStyle == 4) {
                        GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, SIDE_BY_SIDE_TEXSCALE_LEFT, 0);
                    } else {
                        GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, TOP_BOTTOM_TEXSCALE_LEFT, 0);
                    }
                    GLES20.glViewport(0, 0, this.mViewPortWidth / 2, this.mViewPortHeight);
                    Matrix.setLookAtM(this.mViewMatrix, 0, DeviceManager.isVRDevice() ? 0.0f : -this.mHalfEyeDistance, 0.0f, 0.0f, DeviceManager.isVRDevice() ? 0.0f : -this.mHalfEyeDistance, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
                    draw(this.mIndexBuffers);
                    FloatBuffer floatBuffer = this.mTextureVerticesRight;
                    if (floatBuffer != null) {
                        floatBuffer.position(0);
                        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVerticesRight);
                        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
                    }
                    if (!DeviceManager.isVRDevice()) {
                        float[] fArr7 = this.mProjectionMatrix;
                        float[] fArr8 = this.mFovTan[RIGHT];
                        float f3 = -fArr8[0];
                        float f4 = ZNEAR;
                        Matrix.frustumM(fArr7, 0, f3 * f4, fArr8[1] * f4, (-fArr8[2]) * f4, fArr8[3] * f4, f4, ZFAR);
                    }
                    if (this.mVideoStyle == 4) {
                        GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, SIDE_BY_SIDE_TEXSCALE_RIGHT, 0);
                    } else {
                        GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, TOP_BOTTOM_TEXSCALE_RIGHT, 0);
                    }
                    int i = this.mViewPortWidth;
                    GLES20.glViewport(i / 2, 0, i / 2, this.mViewPortHeight);
                    Matrix.setLookAtM(this.mViewMatrix, 0, DeviceManager.isVRDevice() ? 0.0f : this.mHalfEyeDistance, 0.0f, 0.0f, DeviceManager.isVRDevice() ? 0.0f : this.mHalfEyeDistance, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
                    draw(this.mIndexBuffers);
                    effectTexture.giveBack();
                    if (!DeviceManager.isVRDevice()) {
                        if (frameBuffer != null) {
                            effectTextureGenTexture2 = genTexture();
                            if (effectTextureGenTexture2 != null) {
                                frameBuffer.bindTexture2D(effectTextureGenTexture2.getTexID());
                            }
                        } else {
                            effectTextureGenTexture2 = null;
                        }
                        GLES20.glUseProgram(this.mProgram);
                        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                        GLES20.glClear(16384);
                        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(this.mInTextureTarget, effectTextureGenTexture.getTexID());
                        GLES20.glUniform1i(this.mInputTextureHandle, 0);
                        GLES20.glUniformMatrix4fv(this.mMVPMatrixHandle, 1, false, this.mIdentityMat, 0);
                        GLES20.glEnable(3089);
                        GLES20.glScissor(this.mViewPortX, this.mViewPortY, this.mViewPortWidth / 2, this.mViewPortHeight);
                        renderDistortion(LEFT);
                        int i2 = this.mViewPortWidth;
                        GLES20.glScissor((i2 / 2) + this.mViewPortX, this.mViewPortY, i2 / 2, this.mViewPortHeight);
                        renderDistortion(RIGHT);
                        GLES20.glDisable(3089);
                        effectTextureGenTexture.giveBack();
                        effectTextureGenTexture = effectTextureGenTexture2;
                    }
                }
                GLES20.glBindTexture(this.mInTextureTarget, 0);
                GLES20.glDisableVertexAttribArray(this.maPositionHandle);
                GLES20.glDisableVertexAttribArray(this.maTextureHandle);
                this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
                GLES20.glFinish();
                VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
                if (videoSurfaceTexture6 != null) {
                    videoSurfaceTexture6.currentEffectProcessEnd(this.mEffectType);
                }
                int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "error pano draw");
                if (iCheckGLError != 0 && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
                    videoSurfaceTexture.notifyError(iCheckGLError, this.mEffectType, "error pano draw");
                }
                if (frameBuffer == null) {
                    return null;
                }
                frameBuffer.unbindTexture2D();
                return effectTextureGenTexture;
            }
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "program error,don't process,filter:" + this.mEffectType);
            VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
            if (videoSurfaceTexture7 != null) {
                videoSurfaceTexture7.notifyError(13, this.mEffectType, "program error,don't process,filter:" + this.mEffectType);
                return effectTexture;
            }
        }
        return effectTexture;
    }

    public void registTouchDirector() {
        TouchDirector touchDirector;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null || (touchDirector = this.mTouchDirector) == null) {
            return;
        }
        if (this.mFreezeDirector == 2) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "freezing touch,don't regist");
        } else {
            videoSurfaceTexture.registerTouchListener(touchDirector);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        IDirector iDirector = this.mSensorDirector;
        if (iDirector != null) {
            iDirector.stop();
            this.mSensorDirector = null;
        }
        OrientationEventHandler orientationEventHandler = this.mOrientationEventHandler;
        if (orientationEventHandler != null) {
            orientationEventHandler.disable();
            this.mOrientationEventHandler = null;
        }
        this.mIsProcessed = false;
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        TouchDirector touchDirector;
        VideoSurfaceTexture videoSurfaceTexture;
        if (i != 1) {
            if (i == 101) {
                this.mPanoMode = i2;
                return;
            }
            if (i == 102) {
                this.mVideoStyle = i2;
                updateRenderParam(null, null);
                return;
            }
            if (i == 105) {
                this.mDirectMode = i2;
                handleDirectModeChange();
                return;
            }
            if (i != 106) {
                if (i == 108) {
                    this.mOffsetYaw = i2;
                } else if (i == 109) {
                    this.mOffsetPitch = i2;
                } else {
                    if (i == 128) {
                        this.mDidGetInitialModelMatrix = false;
                        if (i2 == 0 || (touchDirector = this.mTouchDirector) == null) {
                            return;
                        }
                        touchDirector.reset();
                        return;
                    }
                    if (i == 129) {
                        boolean z = i2 != 0;
                        this.mSensorDirectorEnabled = z;
                        if (z) {
                            return;
                        }
                        this.mFreezeModelMatrix = this.mModelMatrix;
                        return;
                    }
                    switch (i) {
                        case 137:
                            this.mFreezeDirector = i2;
                            if (i2 == 0) {
                                handleDirectModeChange();
                                return;
                            }
                            if (i2 == 1 || i2 == 2) {
                                IDirector iDirector = this.mSensorDirector;
                                if (iDirector != null) {
                                    iDirector.stop();
                                }
                                if (i2 != 2 || (videoSurfaceTexture = this.mSurfaceTexture) == null) {
                                    return;
                                }
                                videoSurfaceTexture.unRegisterTouchListener(this.mTouchDirector);
                                return;
                            }
                            return;
                        case 138:
                            this.mSpaceOrientationPitch = i2;
                            break;
                        case 139:
                            TouchScaler touchScaler = this.mTouchScaler;
                            if (touchScaler == null || !this.mEnableTouchScaler) {
                                return;
                            }
                            touchScaler.stop();
                            this.mTouchScaler.start();
                            return;
                    }
                }
            } else if (this.mSensorDirector != null) {
                if (i2 == 1) {
                    OrientationEventHandler orientationEventHandler = this.mOrientationEventHandler;
                    if (orientationEventHandler != null) {
                        orientationEventHandler.disable();
                    }
                    this.mSensorDirector.stop();
                } else {
                    OrientationEventHandler orientationEventHandler2 = this.mOrientationEventHandler;
                    if (orientationEventHandler2 != null) {
                        orientationEventHandler2.enable();
                    }
                    startSensorDirector();
                }
            }
        } else if (this.mSensorDirector != null) {
            if (i2 == 3) {
                OrientationEventHandler orientationEventHandler3 = this.mOrientationEventHandler;
                if (orientationEventHandler3 != null) {
                    orientationEventHandler3.disable();
                }
                this.mSensorDirector.stop();
                this.mSensorDirector.reset();
                this.mTouchDirector.stop();
                this.mTouchDirector.reset();
                this.mTouchScaler.stop();
                this.mFreezeDirector = 0;
            } else if (i2 == 1) {
                OrientationEventHandler orientationEventHandler4 = this.mOrientationEventHandler;
                if (orientationEventHandler4 != null) {
                    orientationEventHandler4.enable();
                }
                startSensorDirector();
                this.mTouchDirector.start();
                this.mTouchScaler.start();
            }
        }
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "setOption key:" + i + " value:" + i2);
        super.setOption(i, i2);
    }

    public void startSensorDirector() {
        IDirector iDirector = this.mSensorDirector;
        if (iDirector != null) {
            if (this.mFreezeDirector == 0) {
                iDirector.start();
            } else {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "freezing,don't start");
            }
        }
    }

    public void updateOutTexSize(float f) {
        if (this.mVideoProjectModel == 2 && this.mViewSize == 180) {
            this.mOutTexHeight = (int) Math.ceil(((this.mPerspecView / this.mPerspecViewRatio) / 90.0f) * this.mSurfaceTexture.getTexHeight() * this.mOutTextureScale);
        } else {
            this.mOutTexHeight = (int) Math.ceil(((this.mPerspecView / this.mPerspecViewRatio) / 180.0f) * this.mSurfaceTexture.getTexHeight() * this.mOutTextureScale);
        }
        int i = this.mOutTexHeight;
        this.mOutTexHeight = ((4 - (i % 4)) % 4) + i;
        this.mOutTexWidth = (int) Math.ceil(r1 * 1.0f * f);
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "pano OutTex h:" + this.mOutTexHeight + " w:" + this.mOutTexWidth + ",viewPortRatio:" + f);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i;
        char c;
        FloatBuffer floatBuffer;
        float[] fArr;
        float[][] fArr2;
        short[] sArr;
        short s;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "handleModlelChange mVideoStyle:" + this.mVideoStyle);
        int i2 = 2;
        if (this.mVideoStyle != 1) {
            int i3 = this.mVRModel;
            if (i3 == 1 || i3 == 3 || i3 == 6) {
                int i4 = (int) ((this.mDesireViewSize * 150.0d) / 360.0d);
                float f = (float) ((r1 / 180) * 3.141592653589793d);
                float f2 = 1.0f / 75;
                float f3 = 1.0f / i4;
                int i5 = i4 + 1;
                float[] fArr3 = new float[i5 * VideoRef.VALUE_VIDEO_REF_CODEC_HAS_h266];
                c = 1;
                short[] sArr2 = new short[i5 * MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME];
                short s2 = 0;
                int i6 = 0;
                i = 0;
                floatBuffer = null;
                while (true) {
                    if (s2 >= 76) {
                        break;
                    }
                    double d = s2 * 3.1415927f * f2;
                    float f4 = f2;
                    float fCos = (float) Math.cos(d);
                    float fSin = (float) Math.sin(d);
                    short s3 = 0;
                    while (s3 < i5) {
                        double d2 = (3.1415927f - (f / 2.0f)) + (s3 * f * f3);
                        double d3 = fSin;
                        float f5 = f;
                        float f6 = fSin;
                        float f7 = -((float) (Math.sin(d2) * d3));
                        float fCos2 = (float) (Math.cos(d2) * d3);
                        float f8 = mRadius;
                        fArr3[i6] = f7 * f8;
                        int i7 = i6 + 2;
                        fArr3[i6 + 1] = fCos * f8;
                        i6 += 3;
                        fArr3[i7] = fCos2 * f8;
                        s3 = (short) (s3 + 1);
                        f = f5;
                        fSin = f6;
                    }
                    s2 = (short) (s2 + 1);
                    f2 = f4;
                    i2 = 2;
                }
                float f9 = f2;
                int i8 = i2;
                fArr2 = new float[i8][];
                int i9 = i5 * 152;
                fArr2[0] = new float[i9];
                fArr2[1] = null;
                short s4 = 0;
                int i10 = 0;
                int i11 = 0;
                for (s = 76; s4 < s; s = 76) {
                    short s5 = 0;
                    while (s5 < i5) {
                        int i12 = this.mVideoStyle;
                        if (i12 == i8) {
                            int i13 = i10 + 1;
                            fArr2[0][i10] = s5 * f3;
                            if (DeviceManager.isVRDevice()) {
                                i10 += 2;
                                fArr2[0][i13] = s4 * f9;
                            } else {
                                i10 += 2;
                                fArr2[0][i13] = 1.0f - (s4 * f9);
                            }
                        } else if (i12 == 3) {
                            int i14 = i10 + 1;
                            float f10 = s5 * f3;
                            fArr2[0][i10] = f10;
                            if (DeviceManager.isVRDevice()) {
                                i10 += 2;
                                fArr2[0][i14] = s4 * f9;
                            } else {
                                i10 += 2;
                                fArr2[0][i14] = 1.0f - ((s4 * f9) * 0.5f);
                            }
                            if (fArr2[1] == null) {
                                fArr2[1] = new float[i9];
                            }
                            int i15 = i11 + 1;
                            fArr2[1][i11] = f10;
                            if (DeviceManager.isVRDevice()) {
                                i11 += 2;
                                fArr2[1][i15] = s4 * f9;
                            } else {
                                i11 += 2;
                                fArr2[1][i15] = 0.5f - ((s4 * f9) * 0.5f);
                            }
                        } else if (i12 == 4) {
                            if (DeviceManager.isVRDevice()) {
                                float[] fArr4 = fArr2[0];
                                int i16 = i10 + 1;
                                fArr4[i10] = s5 * f3;
                                i10 += 2;
                                fArr4[i16] = s4 * f9;
                            } else {
                                float[] fArr5 = fArr2[0];
                                int i17 = i10 + 1;
                                fArr5[i10] = s5 * f3 * 0.5f;
                                i10 += 2;
                                fArr5[i17] = 1.0f - (s4 * f9);
                            }
                            if (fArr2[1] == null) {
                                fArr2[1] = new float[i9];
                            }
                            if (DeviceManager.isVRDevice()) {
                                float[] fArr6 = fArr2[1];
                                int i18 = i11 + 1;
                                fArr6[i11] = s5 * f3;
                                i11 += 2;
                                fArr6[i18] = s4 * f9;
                            } else {
                                float[] fArr7 = fArr2[1];
                                int i19 = i11 + 1;
                                fArr7[i11] = (s5 * f3 * 0.5f) + 0.5f;
                                i11 += 2;
                                fArr7[i19] = 1.0f - (s4 * f9);
                            }
                        }
                        s5 = (short) (s5 + 1);
                        i8 = 2;
                    }
                    s4 = (short) (s4 + 1);
                    i8 = 2;
                }
                int i20 = 0;
                for (short s6 = 0; s6 < 75; s6 = (short) (s6 + 1)) {
                    short s7 = 0;
                    while (s7 < i4) {
                        int i21 = s6 * i5;
                        sArr2[i20] = (short) (i21 + s7);
                        int i22 = (s6 + 1) * i5;
                        short s8 = (short) (i22 + s7);
                        sArr2[i20 + 1] = s8;
                        int i23 = s7 + 1;
                        short s9 = (short) (i21 + i23);
                        sArr2[i20 + 2] = s9;
                        sArr2[i20 + 3] = s9;
                        int i24 = i20 + 5;
                        sArr2[i20 + 4] = s8;
                        i20 += 6;
                        sArr2[i24] = (short) (i22 + i23);
                        s7 = (short) i23;
                    }
                }
                if (this.mVRModel == 3) {
                    this.mCubeTexOffsetPerFace = new float[]{0.0f, 0.0f, 0.33333334f, 0.0f, 0.6666667f, 0.0f, 0.0f, 0.5f, 0.33333334f, 0.5f, 0.6666667f, 0.5f};
                    this.mCubeRotatesPerFace = new float[]{1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f};
                }
                fArr = fArr3;
                sArr = sArr2;
            } else {
                if (i3 == 2 || i3 == 4 || i3 == 5) {
                    fArr = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f};
                    sArr = new short[]{0, 1, 2, 1, 2, 3, 4, 5, 6, 5, 6, 7, 8, 9, 10, 9, 10, 11, 12, 13, 14, 13, 14, 15, 16, 17, 18, 17, 18, 19, 20, 21, 22, 21, 22, 23};
                    fArr2 = new float[2][];
                    if (i3 == 5) {
                        float f11 = this.mCMPFaceInnerPadding;
                        float f12 = 0.16666667f;
                        float f13 = 0.16666667f - (0.33333334f * f11);
                        float f14 = 0.25f - (f11 * 0.5f);
                        fArr2[0] = new float[48];
                        int i25 = 0;
                        while (i25 < 6) {
                            int i26 = i25 * 8;
                            float f15 = (((i25 % 3) * 2) + 1) * f12;
                            float f16 = (((i25 / 3) * 2) + 1) * 0.25f;
                            float[] fArr8 = fArr2[0];
                            float f17 = f15 - f13;
                            fArr8[i26] = f17;
                            float f18 = f16 - f14;
                            fArr8[i26 + 1] = f18;
                            float f19 = f15 + f13;
                            fArr8[i26 + 2] = f19;
                            fArr8[i26 + 3] = f18;
                            fArr8[i26 + 4] = f17;
                            float f20 = f16 + f14;
                            fArr8[i26 + 5] = f20;
                            fArr8[i26 + 6] = f19;
                            fArr8[i26 + 7] = f20;
                            i25++;
                            f12 = 0.16666667f;
                        }
                    } else if (i3 == 4) {
                        fArr2[0] = new float[]{0.0f, 0.0f, 0.33333334f, 0.0f, 0.0f, 0.5f, 0.33333334f, 0.5f, 0.33333334f, 0.0f, 0.6666667f, 0.0f, 0.33333334f, 0.5f, 0.6666667f, 0.5f, 0.6666667f, 0.0f, 1.0f, 0.0f, 0.6666667f, 0.5f, 1.0f, 0.5f, 0.0f, 1.0f, 0.0f, 0.5f, 0.33333334f, 1.0f, 0.33333334f, 0.5f, 0.6666667f, 0.5f, 0.6666667f, 1.0f, 0.33333334f, 0.5f, 0.33333334f, 1.0f, 0.6666667f, 1.0f, 0.6666667f, 0.5f, 1.0f, 1.0f, 1.0f, 0.5f};
                    } else if (this.mViewSize == 360) {
                        fArr2[0] = new float[]{0.0f, 0.5f, 0.33333334f, 0.5f, 0.0f, 1.0f, 0.33333334f, 1.0f, 0.33333334f, 0.5f, 0.6666667f, 0.5f, 0.33333334f, 1.0f, 0.6666667f, 1.0f, 0.6666667f, 0.5f, 1.0f, 0.5f, 0.6666667f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.5f, 0.6666667f, 0.0f, 0.6666667f, 0.5f, 0.33333334f, 0.5f, 0.33333334f, 0.0f, 0.6666667f, 0.5f, 0.6666667f, 0.0f, 0.33333334f, 0.0f, 0.33333334f, 0.5f, 0.0f, 0.0f, 0.0f, 0.5f};
                    } else {
                        fArr2[0] = new float[]{-0.16666667f, 0.0f, 0.16666667f, 0.0f, -0.16666667f, 1.0f, 0.16666667f, 1.0f, 0.16666667f, 0.0f, 0.5f, 0.0f, 0.16666667f, 1.0f, 0.5f, 1.0f, 0.5f, 0.0f, 0.8333333f, 0.0f, 0.5f, 1.0f, 0.8333333f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.6666667f, 0.0f, 0.6666667f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.6666667f, 0.0f, 0.6666667f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.6666667f, 0.0f, 0.6666667f, 1.0f};
                    }
                    i = 0;
                    c = 1;
                } else {
                    i = 0;
                    c = 1;
                    fArr2 = null;
                    fArr = null;
                    sArr = null;
                }
                floatBuffer = null;
            }
        } else {
            i = 0;
            c = 1;
            floatBuffer = null;
            if (effectTexture == null) {
                return -1;
            }
            float fTan = (float) (mRadius * Math.tan((((this.mPerspecView - 15.0f) / 2.0f) / 180.0f) * 3.141592653589793d));
            float width = (effectTexture.getWidth() * fTan) / effectTexture.getHeight();
            float f21 = -width;
            float f22 = -fTan;
            float f23 = mRadius;
            fArr = new float[]{f21, f22, -f23, width, f22, -f23, f21, fTan, -f23, width, fTan, -f23};
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "triangle ver:" + Arrays.toString(GLDefaultFilter.mTriangleVerticesData));
            fArr2 = new float[2][];
            fArr2[0] = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
            sArr = new short[]{0, 1, 2, 1, 2, 3};
        }
        if (fArr2 != null) {
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr2[i].length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.mTextureVertices = floatBufferAsFloatBuffer;
            if (floatBufferAsFloatBuffer != null) {
                floatBufferAsFloatBuffer.put(fArr2[i]).position(i);
            }
            float[] fArr9 = fArr2[c];
            if (fArr9 != null) {
                FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr9.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
                this.mTextureVerticesRight = floatBufferAsFloatBuffer2;
                if (floatBufferAsFloatBuffer2 != null) {
                    floatBufferAsFloatBuffer2.put(fArr2[c]).position(0);
                }
            } else {
                this.mTextureVerticesRight = floatBuffer;
            }
        }
        if (fArr != null) {
            FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.mTriangleVertices = floatBufferAsFloatBuffer3;
            if (floatBufferAsFloatBuffer3 != null) {
                floatBufferAsFloatBuffer3.put(fArr).position(0);
            }
        }
        if (sArr == null) {
            return 0;
        }
        ShortBuffer shortBufferAsShortBuffer = ByteBuffer.allocateDirect(sArr.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
        this.mIndexBuffers = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.put(sArr).position(0);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i == 103) {
            this.mPerspecView = f;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "perspective view:" + f);
            return;
        }
        if (i == 104) {
            this.mHalfEyeDistance = f / 2.0f;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "eye disfance:" + f);
            return;
        }
        if (i == 111) {
            this.mZOffset = f;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set zoffset:" + f);
            return;
        }
        if (i != 164) {
            super.setOption(i, f);
            return;
        }
        this.mOutTextureScale = f;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set textureScale:" + f);
    }

    public GLPanoramaFilter(int i) {
        super(i, 8);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nuniform mat4 u_MVPMatrix;\nuniform mat4 rotateMatrix;attribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;void main() {\n  gl_Position =  u_MVPMatrix * rotateMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n  verPosition = aPosition.xyz;}\n";
        this.eacFragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = 1.0 / 3.0 * clamp(floor(oriCoord.x * 3.0), 0.0, 2.0);\n    float yStep = 0.5 * step(0.5, oriCoord.y);\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 4.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 4.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture,  eacResult.xy);\n}";
        this.eac180FragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = -1.0 / 6.0 + step(1.0 / 6.0, oriCoord.x) / 3.0 + step(3.0 / 6.0, oriCoord.x) / 3.0 + step(2.0 / 3.0, oriCoord.x) / 6.0;\n    float yStep = 0.0;\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 2.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 2.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = step(0.0, -verPosition.z) * texture2D(sTexture, eacResult.xy);\n}";
        this.offsetCubicFragShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nvarying vec3 verPosition;\nuniform vec3 zOffset;\nuniform int cubemapMode;\nuniform vec2 texOffset[6];\nuniform mat2 rotates[6];\nuniform mat3 texScale;//one eye and two eye scale\nvec2 cubeToTexture(vec3 cubeCoord, float expand) {\n    vec2 result;\n    float absX = abs(cubeCoord.x);\n    float absY = abs(cubeCoord.y);\n    float absZ = abs(cubeCoord.z);\n    int index;//0:left 1:front 2:right 3:top 4:back 5:bottom\n    if (-cubeCoord.z >= absX && -cubeCoord.z >= absY) {\n        result = vec2(cubeCoord.x, cubeCoord.y);\n        index = 1;\n    } else if (cubeCoord.z >= absX && cubeCoord.z >= absY) {\n        result = vec2(-cubeCoord.x, cubeCoord.y);\n        index = 4;\n    } else if (cubeCoord.y >= absX && cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, cubeCoord.z);\n        index = 3;\n    } else if (-cubeCoord.y >= absX && -cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, -cubeCoord.z);\n        index = 5;\n    } else if (cubeCoord.x >= absY && cubeCoord.x >= absZ) {\n        result = vec2(cubeCoord.z, cubeCoord.y);\n        index = 2;\n    } else {\n        result = vec2(-cubeCoord.z, cubeCoord.y);\n        index = 0;\n    }\n    result = result * rotates[index] / expand;\n    result = vec2((result.x + 1.0) / 6.0, (result.y + 1.0) / 4.0) + texOffset[index];\n    return result;\n}\nvec2 offsetCubicTransFunc(vec3 inCubePosition) {\n    inCubePosition = inCubePosition - zOffset;\n    inCubePosition = inCubePosition / max(max(abs(inCubePosition.x),abs(inCubePosition.y)),abs(inCubePosition.z));\n    return cubeToTexture(inCubePosition, expandCoef);\n}\nvoid main() {\n    vec3 result = vec3(offsetCubicTransFunc(verPosition),1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
        this.mExpandCoef = 1.0f;
        this.mOffsetYaw = 0;
        this.mOffsetPitch = 0;
        this.mSpaceOrientationPitch = 0;
        this.mProjectionMatrix = new float[16];
        this.mModelMatrix = new float[16];
        this.mFreezeModelMatrix = new float[16];
        this.mInitialModelMatrixInvert = new float[16];
        this.mDidGetInitialModelMatrix = false;
        this.mUseInitialHeadPoseAsFront = false;
        this.mViewMatrix = new float[16];
        this.mRotateMatrix = new float[16];
        this.mSensorDirectorEnabled = true;
        this.mPanoMode = 2;
        this.mVideoStyle = 1;
        this.mVRModel = 1;
        this.mVideoProjectModel = 1;
        this.mViewSize = 360;
        this.mDesireViewSize = 360;
        this.mBackTextureSize = 180;
        this.mDirectMode = 1;
        this.DEFAULT_PERSPEC_VIEW = 100.0f;
        this.mPerspecView = 100.0f;
        this.mPerspecViewRatio = 1.0f;
        this.mFov = new float[]{100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f};
        this.mHalfEyeDistance = 0.03f;
        this.mIsProcessed = false;
        this.mLensToScreenDistance = 0.042f;
        this.mDistortionCoeffs = new float[]{0.441f, 0.156f};
        this.mTrayToLensDis = 0.035f;
        this.mScreenW = -1;
        this.mScreenH = -1;
        this.DEFAULT_OUT_TEXTURE_SCALE = 1.1f;
        this.mOutTextureScale = 1.1f;
        this.mTextureVerticesRight = null;
        this.mEBO = -1;
        this.mTexVBO = -1;
        this.mVerVBO = -1;
        this.mCMPFaceInnerPadding = 0.0f;
        this.mHeadposeCallbackCounter = 0;
        this.mLastCallbackHeadpose = null;
        this.mFreezeDirector = 0;
        this.mOrientationEventHandler = null;
        construct();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle != null && this.mEffectType == bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE)) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setOption:" + bundle.toString());
            if (bundle.getInt("action") != 134) {
                return;
            }
            IDirector iDirector = this.mSensorDirector;
            if (iDirector != null) {
                iDirector.stop();
                this.mSensorDirector.reset();
                startSensorDirector();
            }
            TouchDirector touchDirector = this.mTouchDirector;
            if (touchDirector != null) {
                touchDirector.stop();
                this.mTouchDirector.reset();
                this.mTouchDirector.start();
            }
            TouchScaler touchScaler = this.mTouchScaler;
            if (touchScaler == null || !this.mEnableTouchScaler) {
                return;
            }
            touchScaler.stop();
            this.mTouchScaler.start();
            return;
        }
        super.setOption(bundle);
    }
}
