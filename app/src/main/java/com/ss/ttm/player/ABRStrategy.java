package com.ss.ttm.player;

@JNINamespace("PLAYER")
/* loaded from: classes7.dex */
public abstract class ABRStrategy extends NativeObject {
    @CalledByNative
    public abstract int probeBitrate(int i);

    @CalledByNative
    public abstract String probeBitrate(String str);
}
