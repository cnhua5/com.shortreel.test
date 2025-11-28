package com.bytedance.adsdk.ugeno.yoga;

/* loaded from: classes3.dex */
public class mvp extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            rlu();
        } finally {
            super.finalize();
        }
    }

    public void rlu() {
        long j = this.fxn;
        if (j != 0) {
            this.fxn = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
