package com.ss.ttm.player;

@Keep
/* loaded from: classes7.dex */
public class TTVersion {
    public static final boolean ENABLE_AUDIO_EFFECT = false;
    public static final boolean ENABLE_BORINGSSL = true;
    public static final boolean ENABLE_EXT_LIBYUV = false;
    public static final boolean ENABLE_EXT_SSL = false;
    public static final boolean ENABLE_SHARED_FFMPEG = true;

    @Keep
    public static final int VERSION = 1;
    public static final String VERSION_INFO = "2025-07-31 09:29:27";
    public static final String VERSION_NAME = "2.10.218.104-tob-widevine";

    public static void saveVersionInfo() {
        TTPlayerConfiger.setValue(15, "2025-07-31 09:29:27");
        TTPlayerConfiger.setValue(13, 1);
        TTPlayerConfiger.setValue(14, "2.10.218.104-tob-widevine");
    }
}
