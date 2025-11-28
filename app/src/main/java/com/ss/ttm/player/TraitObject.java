package com.ss.ttm.player;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p334oooooooo.oOooOoOooO;

@JNINamespace("PLAYER")
/* loaded from: classes7.dex */
public class TraitObject {
    public static final int AVLoadControl = 5;
    public static final int BufferProcessProto = 8;
    public static final int ExtRender = 6;
    public static final int ExtVoice = 1;
    public static final int HLSChooseStream = 7;
    public static final int Illegal = 0;
    private long mNativeObj;
    private long mRecycleObj;
    private ReleaseNativeTrait mReleaseFunc;

    @Type
    private final int mType;
    private final int mVersion;

    public interface ReleaseNativeTrait {
        void releaseNativeTrait(long j);
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface Type {
    }

    public TraitObject(@Type int i, long j) {
        this.mReleaseFunc = null;
        this.mType = i;
        this.mVersion = -1;
        this.mNativeObj = j;
        this.mRecycleObj = 0L;
    }

    private static native void _nativeRelease(long j);

    private static native void _nativeUnref(long j);

    @CalledByNative
    private long getRecycleObj() {
        return this.mRecycleObj;
    }

    private void releaseRecycleObj() {
        long j = this.mRecycleObj;
        this.mRecycleObj = 0L;
        if (j != 0) {
            _nativeUnref(j);
        }
    }

    @CalledByNative
    private void setRecycleObj(long j) {
        releaseRecycleObj();
        this.mRecycleObj = j;
    }

    @CalledByNative
    private long takeNativeObj() {
        long j = this.mNativeObj;
        this.mNativeObj = 0L;
        return j;
    }

    public void finalize() {
        release();
    }

    public final void release() {
        long jTakeNativeObj = takeNativeObj();
        if (jTakeNativeObj != 0) {
            try {
                _nativeRelease(jTakeNativeObj);
            } catch (UnsatisfiedLinkError unused) {
                if (this.mReleaseFunc != null) {
                    this.mReleaseFunc.releaseNativeTrait(jTakeNativeObj);
                } else {
                    oOooOoOooO.m19709oOooooOooo(new Throwable("MemLeak"), "NativeTrait");
                }
            }
        }
        releaseRecycleObj();
    }

    @CalledByNative
    public boolean sameAs(TraitObject traitObject) {
        if (traitObject == null) {
            return false;
        }
        return equals(traitObject);
    }

    public final void setReleaseFunc(ReleaseNativeTrait releaseNativeTrait) {
        this.mReleaseFunc = releaseNativeTrait;
    }

    @Type
    public final int type() {
        return this.mType;
    }

    public final int version() {
        return this.mVersion;
    }

    public TraitObject(@Type int i, int i2, long j) {
        this.mReleaseFunc = null;
        this.mType = i;
        this.mVersion = i2;
        this.mNativeObj = 0L;
        this.mRecycleObj = 0L;
    }
}
