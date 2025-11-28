package p032O0oOOO0oOO;

import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0880O0OooO0Ooo;
import p024O0o00O0o00.O0o00O0o00;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oOOŲO0oOOࢲŲ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o implements InterfaceC0947O0oOOO0oOO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f667oOooOoOooO;

    public O000oO000o(List list) {
        this.f667oOooOoOooO = list;
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    public boolean isStatic() {
        return this.f667oOooOoOooO.size() == 1 && ((C1117oOooOoOooO) this.f667oOooOoOooO.get(0)).m1816O0Oo0O0Oo0();
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO mo556oOooOoOooO() {
        return ((C1117oOooOoOooO) this.f667oOooOoOooO.get(0)).m1816O0Oo0O0Oo0() ? new O0o00O0o00(this.f667oOooOoOooO) : new C0880O0OooO0Ooo(this.f667oOooOoOooO);
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public List mo557oOooooOooo() {
        return this.f667oOooOoOooO;
    }
}
