package com.kwai.network.a;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes6.dex */
public class rd {
    public static boolean a = false;
    public static final Set<String> b = new HashSet();
    public static boolean c = false;
    public static int d = 0;
    public static int e = 0;

    public static void a(String str) {
        if (c) {
            if (d != 20) {
                throw null;
            }
            e++;
        }
    }

    public static void b(String str) {
    }

    public static float c(String str) {
        int i = e;
        if (i > 0) {
            e = i - 1;
            return 0.0f;
        }
        if (!c) {
            return 0.0f;
        }
        int i2 = d - 1;
        d = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        throw null;
    }

    public static void d(String str) {
        Set<String> set = b;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str);
        set.add(str);
    }
}
