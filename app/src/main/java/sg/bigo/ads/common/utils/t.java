package sg.bigo.ads.common.utils;

import android.content.Context;
import android.widget.Toast;

/* loaded from: classes8.dex */
public final class t {
    private static boolean a = false;

    public static void a(Context context, String str) {
        try {
            if (a) {
                Toast.makeText(context, str, 1).show();
                sg.bigo.ads.common.t.a.a(0, 3, "toastDebug", str);
            }
        } catch (Exception unused) {
        }
    }

    public static boolean b() {
        return a;
    }

    public static void a(String str) {
        if (a) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void a(boolean z) {
        a = z;
    }

    public static boolean a() {
        return false;
    }
}
