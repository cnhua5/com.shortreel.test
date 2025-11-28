package p186o00o0o00o0;

import p186o00o0o00o0.O0OOoO0OOo;

/* renamed from: o00o0Ʃo00o0శƩ.O0oO0űO0oO0ƙű, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6193O0oO0O0oO0 implements O0OOoO0OOo.oOOoooOOoo {

    /* renamed from: o00o0Ʃo00o0శƩ.O0oO0űO0oO0ƙű$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ C6210OOo0OOo0 f16426oOOoooOOoo;

        public oOooOoOooO(C6193O0oO0O0oO0 c6193O0oO0O0oO0, C6210OOo0OOo0 c6210OOo0OOo0) {
            this.f16426oOOoooOOoo = c6210OOo0OOo0;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6210OOo0OOo0 c6210OOo0OOo0 = this.f16426oOOoooOOoo;
            C6322oooooooo c6322oooooooo = c6210OOo0OOo0.m16469O00ooO00oo("getConfig") ? null : c6210OOo0OOo0.f16551O0oo0O0oo0.f8293O0OOoO0OOo;
            if (c6322oooooooo == null || c6322oooooooo.f16914O0oo0O0oo0 || c6322oooooooo.f16903O00ooO00oo.getBoolean("enter_background_not_send", false)) {
                return;
            }
            this.f16426oOOoooOOoo.flush();
        }
    }

    @Override // p186o00o0o00o0.O0OOoO0OOo.oOOoooOOoo
    public void a(C6210OOo0OOo0 c6210OOo0OOo0) {
        OO0oOOO0oO.f16512oOooOoOooO.execute(new oOooOoOooO(this, c6210OOo0OOo0));
    }
}
