package p126OoO0OOoO0O;

import java.util.Queue;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoO0OƌOoO0Oҏƌ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Queue f3457oOooOoOooO = O0o00O0o00.m16107O00ooO00oo(20);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m2901oOoOoOoO(InterfaceC1228O0o0oO0o0o interfaceC1228O0o0oO0o0o) {
        if (this.f3457oOooOoOooO.size() < 20) {
            this.f3457oOooOoOooO.offer(interfaceC1228O0o0oO0o0o);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract InterfaceC1228O0o0oO0o0o mo2871oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1228O0o0oO0o0o m2902oOooooOooo() {
        InterfaceC1228O0o0oO0o0o interfaceC1228O0o0oO0o0o = (InterfaceC1228O0o0oO0o0o) this.f3457oOooOoOooO.poll();
        return interfaceC1228O0o0oO0o0o == null ? mo2871oOooOoOooO() : interfaceC1228O0o0oO0o0o;
    }
}
