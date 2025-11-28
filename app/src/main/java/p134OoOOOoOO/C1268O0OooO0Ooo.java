package p134OoOOOoOO;

import com.google.android.gms.tasks.TaskCompletionSource;
import p001O000O000.oOOoooOOoo;

/* renamed from: OoOOʝOoOOǹʝ.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1268O0OooO0Ooo implements InterfaceC1270O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final TaskCompletionSource f3842oOooOoOooO;

    public C1268O0OooO0Ooo(TaskCompletionSource taskCompletionSource) {
        this.f3842oOooOoOooO = taskCompletionSource;
    }

    @Override // p134OoOOOoOO.InterfaceC1270O0o0oO0o0o
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo3208oOooOoOooO(Exception exc) {
        return false;
    }

    @Override // p134OoOOOoOO.InterfaceC1270O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo3209oOooooOooo(oOOoooOOoo oooooooooo) {
        if (!oooooooooo.m9O0o0OO0o0O() && !oooooooooo.m8O0o00O0o00() && !oooooooooo.m6O0Oo0O0Oo0()) {
            return false;
        }
        this.f3842oOooOoOooO.trySetResult(oooooooooo.mo18oOOoooOOoo());
        return true;
    }
}
