package com.luck.picture.lib.language;

import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.video.dynview.o.o;
import java.util.Locale;

/* loaded from: classes6.dex */
public class LocaleTransform {
    public static Locale getLanguage(int i) {
        switch (i) {
            case 1:
                return Locale.TRADITIONAL_CHINESE;
            case 2:
                return Locale.ENGLISH;
            case 3:
                return Locale.KOREA;
            case 4:
                return Locale.GERMANY;
            case 5:
                return Locale.FRANCE;
            case 6:
                return Locale.JAPAN;
            case 7:
                return new Locale("vi");
            case 8:
                return new Locale("es", "ES");
            case 9:
                return new Locale("pt", "PT");
            case 10:
                return new Locale(o.n0m, "AE");
            case 11:
                return new Locale(o.n0n, "rRU");
            case 12:
                return new Locale(SRStrategy.MEDIAINFO_KEY_CACHE_SIZE, "rCZ");
            case 13:
                return new Locale("kk", "rKZ");
            default:
                return Locale.CHINESE;
        }
    }
}
