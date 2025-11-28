package p309ooO0ooO0;

import android.util.Log;

/* renamed from: ooO0ˬooO0ၱˬ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC6606oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int f18645oOooOoOooO = 112;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final void m18627O000oO000o(int i, int i2) {
        f18645oOooOoOooO = (i2 << i) | ((~(1 << i)) & f18645oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final void m18628oOOoooOOoo(String str, String str2) {
        if (((f18645oOooOoOooO >> 2) & 1) == 1) {
            Log.i("TTVideoLog", String.format("<%s>%s", str, str2));
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m18629oOoOoOoO(String str, String str2) {
        if (((f18645oOooOoOooO >> 6) & 1) == 1) {
            Log.e("TTVideoLog", String.format("<%s>%s", str, str2));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final void m18630oOooOoOooO(String str, String str2) {
        if (((f18645oOooOoOooO >> 1) & 1) == 1) {
            Log.d("TTVideoLog", String.format("<%s>%s", str, str2));
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m18631oOooooOooo(Throwable th) {
        if (((f18645oOooOoOooO >> 1) & 1) == 1) {
            th.printStackTrace();
        }
    }
}
