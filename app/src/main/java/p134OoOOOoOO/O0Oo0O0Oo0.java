package p134OoOOOoOO;

import com.google.android.gms.tasks.TaskCompletionSource;
import p001O000O000.oOOoooOOoo;

/* renamed from: OoOOʝOoOOǹʝ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes5.dex */
public class O0Oo0O0Oo0 implements InterfaceC1270O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1271O0oO0O0oO0 f3840oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final TaskCompletionSource f3841oOooooOooo;

    public O0Oo0O0Oo0(C1271O0oO0O0oO0 c1271O0oO0O0oO0, TaskCompletionSource taskCompletionSource) {
        this.f3840oOooOoOooO = c1271O0oO0O0oO0;
        this.f3841oOooooOooo = taskCompletionSource;
    }

    @Override // p134OoOOOoOO.InterfaceC1270O0o0oO0o0o
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean mo3208oOooOoOooO(Exception exc) {
        this.f3841oOooooOooo.trySetException(exc);
        return true;
    }

    @Override // p134OoOOOoOO.InterfaceC1270O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean mo3209oOooooOooo(oOOoooOOoo oooooooooo) {
        if (!oooooooooo.m8O0o00O0o00() || this.f3840oOooOoOooO.m3226O00ooO00oo(oooooooooo)) {
            return false;
        }
        this.f3841oOooooOooo.setResult(O0o00O0o00.m3210oOooOoOooO().mo3217oOooooOooo(oooooooooo.mo20oOooooOooo()).mo3214oOOoooOOoo(oooooooooo.mo19oOoOoOoO()).mo3215oOoOoOoO(oooooooooo.mo5O0OOoO0OOo()).mo3216oOooOoOooO());
        return true;
    }
}
