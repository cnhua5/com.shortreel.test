package p032O0oOOO0oOO;

import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0883O0oO0O0oO0;

/* renamed from: O0oOOŲO0oOOࢲŲ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 implements InterfaceC0947O0oOOO0oOO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C0950oOooooOooo f668oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C0950oOooooOooo f669oOooooOooo;

    public O0Oo0O0Oo0(C0950oOooooOooo c0950oOooooOooo, C0950oOooooOooo c0950oOooooOooo2) {
        this.f668oOooOoOooO = c0950oOooooOooo;
        this.f669oOooooOooo = c0950oOooooOooo2;
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    public boolean isStatic() {
        return this.f668oOooOoOooO.isStatic() && this.f669oOooooOooo.isStatic();
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOooOęoOooOၑę */
    public AbstractC0887oOooOoOooO mo556oOooOoOooO() {
        return new C0883O0oO0O0oO0(this.f668oOooOoOooO.mo556oOooOoOooO(), this.f669oOooooOooo.mo556oOooOoOooO());
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public List mo557oOooooOooo() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
