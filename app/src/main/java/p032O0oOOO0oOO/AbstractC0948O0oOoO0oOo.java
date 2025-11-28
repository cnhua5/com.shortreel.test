package p032O0oOOO0oOO;

import java.util.Arrays;
import java.util.List;
import p085OOoOOOoO.C1117oOooOoOooO;

/* renamed from: O0oOOŲO0oOOࢲŲ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0948O0oOoO0oOo implements InterfaceC0947O0oOOO0oOO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f691oOooOoOooO;

    public AbstractC0948O0oOoO0oOo(List list) {
        this.f691oOooOoOooO = list;
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    public boolean isStatic() {
        return this.f691oOooOoOooO.isEmpty() || (this.f691oOooOoOooO.size() == 1 && ((C1117oOooOoOooO) this.f691oOooOoOooO.get(0)).m1816O0Oo0O0Oo0());
    }

    @Override // p032O0oOOO0oOO.InterfaceC0947O0oOOO0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public List mo557oOooooOooo() {
        return this.f691oOooOoOooO;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f691oOooOoOooO.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f691oOooOoOooO.toArray()));
        }
        return sb.toString();
    }
}
