package p222o0oO0o0oO0;

import android.util.Log;

/* renamed from: o0oO0ǁo0oO0Ҋǁ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6419oOooooOooo implements oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final C6419oOooooOooo f17468oOoOoOoO = new C6419oOooooOooo();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f17469oOooOoOooO = "unknown";

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f17470oOooooOooo = 5;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static C6419oOooooOooo m17250O000oO000o() {
        return f17468oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String m17251O00ooO00oo(String str, Throwable th) {
        return str + '\n' + m17252O0O0oO0O0o(th);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static String m17252O0O0oO0O0o(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final String m17253O0OOoO0OOo(String str) {
        if (this.f17469oOooOoOooO == null) {
            return str;
        }
        return this.f17469oOooOoOooO + ":" + str;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m17254O0Oo0O0Oo0(int i, String str, String str2) {
        Log.println(i, m17253O0OOoO0OOo(str), str2);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m17255O0OooO0Ooo(int i, String str, String str2, Throwable th) {
        Log.println(i, m17253O0OOoO0OOo(str), m17251O00ooO00oo(str2, th));
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    public void d(String str, String str2) {
        m17254O0Oo0O0Oo0(3, str, str2);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    public void e(String str, String str2) {
        m17254O0Oo0O0Oo0(6, str, str2);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    /* renamed from: oOOooşoOOooವş */
    public boolean mo17224oOOoooOOoo(int i) {
        return this.f17470oOooooOooo <= i;
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo17225oOoOoOoO(String str, String str2, Throwable th) {
        m17255O0OooO0Ooo(6, str, str2, th);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo17226oOooOoOooO(String str, String str2) {
        m17254O0Oo0O0Oo0(6, str, str2);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo17227oOooooOooo(String str, String str2) {
        m17254O0Oo0O0Oo0(2, str, str2);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    public void w(String str, String str2) {
        m17254O0Oo0O0Oo0(5, str, str2);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    public void d(String str, String str2, Throwable th) {
        m17255O0OooO0Ooo(3, str, str2, th);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    public void e(String str, String str2, Throwable th) {
        m17255O0OooO0Ooo(6, str, str2, th);
    }

    @Override // p222o0oO0o0oO0.oOoOoOoO
    public void w(String str, String str2, Throwable th) {
        m17255O0OooO0Ooo(5, str, str2, th);
    }
}
