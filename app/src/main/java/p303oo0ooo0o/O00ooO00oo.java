package p303oo0ooo0o;

import android.util.Log;

/* renamed from: oo0oɮoo0oႆɮ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public class O00ooO00oo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final O00ooO00oo f18585oOoOoOoO = new O00ooO00oo("FirebaseCrashlytics");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f18586oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f18587oOooooOooo = 4;

    public O00ooO00oo(String str) {
        this.f18586oOooOoOooO = str;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O00ooO00oo m18593O00ooO00oo() {
        return f18585oOoOoOoO;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m18594O000oO000o(String str, Throwable th) {
        if (m18603oOooOoOooO(6)) {
            Log.e(this.f18586oOooOoOooO, str, th);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m18595O0O0oO0O0o(String str) {
        m18596O0OOoO0OOo(str, null);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m18596O0OOoO0OOo(String str, Throwable th) {
        if (m18603oOooOoOooO(4)) {
            Log.i(this.f18586oOooOoOooO, str, th);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m18597O0Oo0O0Oo0(String str) {
        m18598O0OooO0Ooo(str, null);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m18598O0OooO0Ooo(String str, Throwable th) {
        if (m18603oOooOoOooO(2)) {
            Log.v(this.f18586oOooOoOooO, str, th);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m18599O0o00O0o00(String str) {
        m18600O0o0OO0o0O(str, null);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m18600O0o0OO0o0O(String str, Throwable th) {
        if (m18603oOooOoOooO(5)) {
            Log.w(this.f18586oOooOoOooO, str, th);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m18601oOOoooOOoo(String str) {
        m18594O000oO000o(str, null);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m18602oOoOoOoO(String str, Throwable th) {
        if (m18603oOooOoOooO(3)) {
            Log.d(this.f18586oOooOoOooO, str, th);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m18603oOooOoOooO(int i) {
        return this.f18587oOooooOooo <= i || Log.isLoggable(this.f18586oOooOoOooO, i);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m18604oOooooOooo(String str) {
        m18602oOoOoOoO(str, null);
    }
}
