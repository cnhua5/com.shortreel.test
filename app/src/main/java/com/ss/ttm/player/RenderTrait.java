package com.ss.ttm.player;

import android.hardware.HardwareBuffer;

@JNINamespace("PLAYER")
/* loaded from: classes7.dex */
public abstract class RenderTrait extends TraitObject {
    public static final int Version0 = 0;

    public RenderTrait(int i) {
        super(6, i, 0L);
    }

    @CalledByNative
    public abstract void onClose();

    @CalledByNative
    public abstract int onDrawFrame(HardwareBuffer hardwareBuffer, int[] iArr, int i);

    @CalledByNative
    public int onDrawFrame(AJCodecHardwareBuffer aJCodecHardwareBuffer) {
        return 0;
    }

    @CalledByNative
    public abstract int onOpen();
}
