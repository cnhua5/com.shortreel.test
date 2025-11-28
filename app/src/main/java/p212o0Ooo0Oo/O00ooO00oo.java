package p212o0Ooo0Oo;

import java.util.logging.Level;
import p221o0o0o0o0.AbstractC6417oOooOoOooO;

/* renamed from: o0OoΥo0OoࢍΥ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes8.dex */
public interface O00ooO00oo {

    /* renamed from: o0OoΥo0OoࢍΥ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static O00ooO00oo m16965oOooOoOooO() {
            return AbstractC6417oOooOoOooO.m17219oOooOoOooO() ? AbstractC6417oOooOoOooO.m17220oOooooOooo().f17465oOooOoOooO : new C6377oOooooOooo();
        }
    }

    /* renamed from: o0OoΥo0OoࢍΥ.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C6377oOooooOooo implements O00ooO00oo {
        @Override // p212o0Ooo0Oo.O00ooO00oo
        /* renamed from: oOooOęoOooOၑę */
        public void mo16963oOooOoOooO(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }

        @Override // p212o0Ooo0Oo.O00ooO00oo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo16964oOooooOooo(Level level, String str, Throwable th) {
            System.out.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void mo16963oOooOoOooO(Level level, String str);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void mo16964oOooooOooo(Level level, String str, Throwable th);
}
