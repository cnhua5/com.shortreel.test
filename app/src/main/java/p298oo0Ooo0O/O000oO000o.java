package p298oo0Ooo0O;

import android.os.Bundle;
import java.util.Locale;
import p169OooOoo.InterfaceC1453oOooooOooo;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: oo0Oɭoo0Oϵɭ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o implements InterfaceC6524oOooOoOooO.oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public InterfaceC1453oOooooOooo f18567oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1453oOooooOooo f18568oOooooOooo;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m18568oOooooOooo(InterfaceC1453oOooooOooo interfaceC1453oOooooOooo, String str, Bundle bundle) {
        if (interfaceC1453oOooooOooo == null) {
            return;
        }
        interfaceC1453oOooooOooo.onEvent(str, bundle);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m18569O000oO000o(InterfaceC1453oOooooOooo interfaceC1453oOooooOooo) {
        this.f18567oOooOoOooO = interfaceC1453oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m18570oOOoooOOoo(InterfaceC1453oOooooOooo interfaceC1453oOooooOooo) {
        this.f18568oOooooOooo = interfaceC1453oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m18571oOoOoOoO(String str, Bundle bundle) {
        m18568oOooooOooo("clx".equals(bundle.getString("_o")) ? this.f18567oOooOoOooO : this.f18568oOooooOooo, str, bundle);
    }

    @Override // p268oOOooOOo.InterfaceC6524oOooOoOooO.oOooooOooo
    /* renamed from: oOooOęoOooOၑę */
    public void mo18091oOooOoOooO(int i, Bundle bundle) {
        String string;
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        m18571oOoOoOoO(string, bundle2);
    }
}
