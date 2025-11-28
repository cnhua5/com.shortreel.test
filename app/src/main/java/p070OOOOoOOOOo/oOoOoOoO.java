package p070OOOOoOOOOo;

import java.util.Objects;
import p079OOOoOOOo.InterfaceC1097oOooOoOooO;
import p095OOooOOoo.oOooOoOooO;

/* renamed from: OOOOoΊOOOOoඋΊ.oOoOŞoOoO๓Ş */
/* loaded from: classes8.dex */
public interface oOoOoOoO {
    /* renamed from: O000oŠO000o͗Š */
    static oOoOoOoO m1521O000oO000o(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new O00ooO00oo(runnable);
    }

    /* renamed from: O00ooťO00ooӂť */
    static oOoOoOoO m1522O00ooO00oo(InterfaceC1097oOooOoOooO interfaceC1097oOooOoOooO) {
        Objects.requireNonNull(interfaceC1097oOooOoOooO, "action is null");
        return new C1085oOooOoOooO(interfaceC1097oOooOoOooO);
    }

    static oOoOoOoO empty() {
        return m1521O000oO000o(oOooOoOooO.f2644oOooooOooo);
    }

    /* renamed from: oOOooşoOOooವş */
    static oOoOoOoO m1523oOOoooOOoo() {
        return p091OOoOOOoO.oOoOoOoO.INSTANCE;
    }

    void dispose();

    boolean isDisposed();
}
