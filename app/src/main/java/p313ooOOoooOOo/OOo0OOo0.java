package p313ooOOoooOOo;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p010O00oO00o.InterfaceC0851oOooOoOooO;
import p313ooOOoooOOo.O0Oo0O0Oo0;
import p317ooOo0ooOo0.C6673oOooooOooo;
import p317ooOo0ooOo0.InterfaceC6671O0OooO0Ooo;
import p317ooOo0ooOo0.O0Oo0O0Oo0;
import p328oooOOoooOO.O000oO000o;
import p331oooooooo.C6740OOoOOOoO;
import p331oooooooo.O0ooO0oo;

/* renamed from: ooOOoȂooOOoྔȂ.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes4.dex */
public class OOo0OOo0 implements OOOoOOOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static volatile AbstractC6653OOoOOOoO f18901O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0ooO0oo f18902oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O000oO000o f18903oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f18904oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC0851oOooOoOooO f18905oOooooOooo;

    public OOo0OOo0(InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO, InterfaceC0851oOooOoOooO interfaceC0851oOooOoOooO2, O000oO000o o000oO000o, O0ooO0oo o0ooO0oo, C6740OOoOOOoO c6740OOoOOOoO) {
        this.f18904oOooOoOooO = interfaceC0851oOooOoOooO;
        this.f18905oOooooOooo = interfaceC0851oOooOoOooO2;
        this.f18903oOoOoOoO = o000oO000o;
        this.f18902oOOoooOOoo = o0ooO0oo;
        c6740OOoOOOoO.m19343oOoOoOoO();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m18854O00ooO00oo(Context context) {
        if (f18901O000oO000o == null) {
            synchronized (OOo0OOo0.class) {
                try {
                    if (f18901O000oO000o == null) {
                        f18901O000oO000o = O000oO000o.m18779oOooOoOooO().setApplicationContext(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Set m18855oOOoooOOoo(O00ooO00oo o00ooO00oo) {
        return o00ooO00oo instanceof O0O0oO0O0o ? Collections.unmodifiableSet(((O0O0oO0O0o) o00ooO00oo).mo18784oOooOoOooO()) : Collections.singleton(C6673oOooooOooo.m18980oOooooOooo("proto"));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static OOo0OOo0 m18856oOoOoOoO() {
        AbstractC6653OOoOOOoO abstractC6653OOoOOOoO = f18901O000oO000o;
        if (abstractC6653OOoOOOoO != null) {
            return abstractC6653OOoOOOoO.mo18781oOOoooOOoo();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public O0ooO0oo m18857O000oO000o() {
        return this.f18902oOOoooOOoo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public O0Oo0O0Oo0 m18858O0O0oO0O0o(O00ooO00oo o00ooO00oo) {
        return new C6651O0oo0O0oo0(m18855oOOoooOOoo(o00ooO00oo), AbstractC6650O0oOoO0oOo.m18838oOooOoOooO().mo18847oOooooOooo(o00ooO00oo.getName()).mo18845oOoOoOoO(o00ooO00oo.getExtras()).mo18846oOooOoOooO(), this);
    }

    @Override // p313ooOOoooOOo.OOOoOOOo
    /* renamed from: oOooOęoOooOၑę */
    public void mo18853oOooOoOooO(AbstractC6649O0oOOO0oOO abstractC6649O0oOOO0oOO, InterfaceC6671O0OooO0Ooo interfaceC6671O0OooO0Ooo) {
        this.f18903oOoOoOoO.mo19178oOooOoOooO(abstractC6649O0oOOO0oOO.mo18827O00ooO00oo().m18840O00ooO00oo(abstractC6649O0oOOO0oOO.mo18830oOoOoOoO().mo18976oOOoooOOoo()), m18859oOooooOooo(abstractC6649O0oOOO0oOO), interfaceC6671O0OooO0Ooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 m18859oOooooOooo(AbstractC6649O0oOOO0oOO abstractC6649O0oOOO0oOO) {
        O0Oo0O0Oo0.oOooOoOooO ooooooooooMo18805O0O0oO0O0o = O0Oo0O0Oo0.m18787oOooOoOooO().mo18807O0Oo0O0Oo0(this.f18904oOooOoOooO.getTime()).mo18813O0oOOO0oOO(this.f18905oOooooOooo.getTime()).mo18812O0oO0O0oO0(abstractC6649O0oOOO0oOO.mo18828O0O0oO0O0o()).mo18806O0OOoO0OOo(new O0OOoO0OOo(abstractC6649O0oOOO0oOO.mo18831oOooooOooo(), abstractC6649O0oOOO0oOO.m18829oOOoooOOoo())).mo18805O0O0oO0O0o(abstractC6649O0oOOO0oOO.mo18830oOoOoOoO().mo18978oOooOoOooO());
        abstractC6649O0oOOO0oOO.mo18830oOoOoOoO().mo18975O000oO000o();
        abstractC6649O0oOOO0oOO.mo18830oOoOoOoO().mo18979oOooooOooo();
        return ooooooooooMo18805O0O0oO0O0o.mo18814oOOoooOOoo();
    }
}
