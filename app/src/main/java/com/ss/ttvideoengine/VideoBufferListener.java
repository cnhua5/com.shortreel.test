package com.ss.ttvideoengine;

@Deprecated
/* loaded from: classes7.dex */
public interface VideoBufferListener {
    public static final int BUFFERING_TYPE_DECODER = 1;
    public static final int BUFFERING_TYPE_NET = 0;

    @Deprecated
    void onBufferEnd(int i);

    @Deprecated
    void onBufferStart(int i);
}
