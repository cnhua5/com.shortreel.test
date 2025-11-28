package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.oOoOoOoO;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import com.google.common.primitives.O00ooO00oo;
import java.util.Map;
import p041O0oooO0ooo.InterfaceC1003O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.drm.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4822oOooOoOooO implements InterfaceC1003O0oo0O0oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f10439O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f10440oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO f10441oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object f10442oOooOoOooO = new Object();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C4863o0ooOo0ooO.O00ooO00oo f10443oOooooOooo;

    @Override // p041O0oooO0ooo.InterfaceC1003O0oo0O0oo0
    /* renamed from: oOooOęoOooOၑę */
    public oOoOoOoO mo911oOooOoOooO(C4863o0ooOo0ooO c4863o0ooOo0ooO) {
        oOoOoOoO oooooooo;
        AbstractC6466oOooOoOooO.m17693O000oO000o(c4863o0ooOo0ooO.f10988O000oO000o);
        C4863o0ooOo0ooO.O00ooO00oo o00ooO00oo = c4863o0ooOo0ooO.f10988O000oO000o.f11038oOoOoOoO;
        if (o00ooO00oo == null || AbstractC6462OooOoOooOo.f17702oOooOoOooO < 18) {
            return oOoOoOoO.f10436oOooOoOooO;
        }
        synchronized (this.f10442oOooOoOooO) {
            try {
                if (!AbstractC6462OooOoOooOo.m17674oOoOoOoO(o00ooO00oo, this.f10443oOooooOooo)) {
                    this.f10443oOooooOooo = o00ooO00oo;
                    this.f10441oOoOoOoO = m8694oOooooOooo(o00ooO00oo);
                }
                oooooooo = (oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10441oOoOoOoO);
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooooooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOoOoOoO m8694oOooooOooo(C4863o0ooOo0ooO.O00ooO00oo o00ooO00oo) {
        InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooOM10116oOooooOooo = this.f10440oOOoooOOoo;
        if (interfaceC0276oOooOoOooOM10116oOooooOooo == null) {
            interfaceC0276oOooOoOooOM10116oOooooOooo = new oOoOoOoO.C4962oOooooOooo().m10116oOooooOooo(this.f10439O000oO000o);
        }
        Uri uri = o00ooO00oo.f11005oOoOoOoO;
        O0Oo0O0Oo0 o0Oo0O0Oo0 = new O0Oo0O0Oo0(uri == null ? null : uri.toString(), o00ooO00oo.f11000O0OOoO0OOo, interfaceC0276oOooOoOooOM10116oOooooOooo);
        AbstractC5226o0O0oo0O0o it = o00ooO00oo.f10997O000oO000o.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            o0Oo0O0Oo0.m8684O000oO000o((String) entry.getKey(), (String) entry.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerM8648oOooOoOooO = new DefaultDrmSessionManager.C4816oOooooOooo().m8645O000oO000o(o00ooO00oo.f11006oOooOoOooO, O0OOoO0OOo.f10428oOOoooOOoo).m8649oOooooOooo(o00ooO00oo.f10998O00ooO00oo).m8647oOoOoOoO(o00ooO00oo.f10999O0O0oO0O0o).m8646oOOoooOOoo(O00ooO00oo.m11176O0o0oO0o0o(o00ooO00oo.f11002O0OooO0Ooo)).m8648oOooOoOooO(o0Oo0O0Oo0);
        defaultDrmSessionManagerM8648oOooOoOooO.m8632OoOO0OoOO0(0, o00ooO00oo.m9283oOoOoOoO());
        return defaultDrmSessionManagerM8648oOooOoOooO;
    }
}
