package p334oooooooo;

import android.util.Log;

/* renamed from: oooo͖ooooŏ͖.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC6807oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static volatile boolean f19823oOooOoOooO = false;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static synchronized boolean m19710oOooOoOooO() {
        try {
            if (f19823oOooOoOooO) {
                return true;
            }
            oOooOoOooO.m19708oOooOoOooO();
            try {
                try {
                    System.loadLibrary("vcbasekit");
                    f19823oOooOoOooO = true;
                } catch (UnsatisfiedLinkError e) {
                    Log.e("vcbasekit", "Can't link vcbasekit:" + e.getMessage());
                }
            } catch (Throwable th) {
                Log.e("vcbasekit", "Can't load vcbasekit:" + th.getMessage());
            }
            return f19823oOooOoOooO;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
