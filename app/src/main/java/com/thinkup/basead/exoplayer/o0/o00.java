package com.thinkup.basead.exoplayer.o0;

import android.util.Pair;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o00 {
    public static final String m = "PlaybackDurationRemaining";
    public static final String o = "LicenseDurationRemaining";

    private o00() {
    }

    public static Pair<Long, Long> o(om<?> omVar) {
        Map<String, String> mapM0 = omVar.m0();
        if (mapM0 == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(o(mapM0, "LicenseDurationRemaining")), Long.valueOf(o(mapM0, "PlaybackDurationRemaining")));
    }

    private static long o(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }
}
