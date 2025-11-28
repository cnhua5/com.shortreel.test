package com.thinkup.basead.exoplayer.mn;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class oon {
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    private oon() {
    }

    private static boolean m(int i, int i2) {
        if (i != 0) {
            return i != 1 ? i == 2 && (i2 & 2) != 0 : (i2 & 1) != 0;
        }
        return true;
    }

    private static int o(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (i4 == 0) {
                return i4;
            }
            if (i4 != 1) {
                if (i4 == 2 && (i2 & 2) != 0) {
                    return i4;
                }
            } else if ((i2 & 1) != 0) {
                return i4;
            }
        }
        return i;
    }
}
