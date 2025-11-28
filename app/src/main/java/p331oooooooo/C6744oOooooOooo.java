package p331oooooooo;

import java.util.Map;
import p010O00oO00o.InterfaceC0851oOooOoOooO;

/* renamed from: ooooȏoooo࣢ȏ.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public final class C6744oOooooOooo extends O00ooO00oo {

    /* renamed from: oOooOęoOooOၑę */
    public final InterfaceC0851oOooOoOooO f19400oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Map f19401oOooooOooo;

    public C6744oOooooOooo(InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, Map map) {
        if (interfaceC0851oOooOoOooO == null) {
            throw new NullPointerException("Null clock");
        }
        this.f19400oOooOoOooO = interfaceC0851oOooOoOooO;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f19401oOooooOooo = map;
    }

    @Override // p331oooooooo.O00ooO00oo
    /* renamed from: O000oŠO000o͗Š */
    public InterfaceC0851oOooOoOooO mo19308O000oO000o() {
        return this.f19400oOooOoOooO;
    }

    @Override // p331oooooooo.O00ooO00oo
    /* renamed from: O0OOoŨO0OOoચŨ */
    public Map mo19310O0OOoO0OOo() {
        return this.f19401oOooooOooo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O00ooO00oo) {
            O00ooO00oo o00ooO00oo = (O00ooO00oo) obj;
            if (this.f19400oOooOoOooO.equals(o00ooO00oo.mo19308O000oO000o()) && this.f19401oOooooOooo.equals(o00ooO00oo.mo19310O0OOoO0OOo())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f19400oOooOoOooO.hashCode() ^ 1000003) * 1000003) ^ this.f19401oOooooOooo.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f19400oOooOoOooO + ", values=" + this.f19401oOooooOooo + "}";
    }
}
