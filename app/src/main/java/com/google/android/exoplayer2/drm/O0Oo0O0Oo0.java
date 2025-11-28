package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.drm.O0O0oO0O0o;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.thinkup.core.common.n0.o;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p211o0Ooo0Oo.O0o00O0o00;
import p211o0Ooo0Oo.Oo00oOo00o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.drm.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0Oo0O0Oo0 implements InterfaceC4819O0OooO0Ooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Map f10432oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f10433oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f10434oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f10435oOooooOooo;

    public O0Oo0O0Oo0(String str, boolean z, InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO((z && TextUtils.isEmpty(str)) ? false : true);
        this.f10434oOooOoOooO = interfaceC0276oOooOoOooO;
        this.f10435oOooooOooo = str;
        this.f10433oOoOoOoO = z;
        this.f10432oOOoooOOoo = new HashMap();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m8682oOOoooOOoo(HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = httpDataSource$InvalidResponseCodeException.responseCode;
        if ((i2 != 307 && i2 != 308) || i >= 5 || (map = httpDataSource$InvalidResponseCodeException.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static byte[] m8683oOoOoOoO(InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO, String str, byte[] bArr, Map map) throws MediaDrmCallbackException {
        Oo00oOo00o oo00oOo00o = new Oo00oOo00o(interfaceC0276oOooOoOooO.createDataSource());
        O0o00O0o00 o0o00O0o00M16916oOooOoOooO = new O0o00O0o00.C6362oOooooOooo().m16912O0OooO0Ooo(str).m16907O000oO000o(map).m16914oOOoooOOoo(2).m16915oOoOoOoO(bArr).m16917oOooooOooo(1).m16916oOooOoOooO();
        int i = 0;
        O0o00O0o00 o0o00O0o00M16916oOooOoOooO2 = o0o00O0o00M16916oOooOoOooO;
        while (true) {
            try {
                p211o0Ooo0Oo.O0Oo0O0Oo0 o0Oo0O0Oo0 = new p211o0Ooo0Oo.O0Oo0O0Oo0(oo00oOo00o, o0o00O0o00M16916oOooOoOooO2);
                try {
                    return AbstractC6462OooOoOooOo.m17665oOOOOoOOOO(o0Oo0O0Oo0);
                } catch (HttpDataSource$InvalidResponseCodeException e) {
                    try {
                        String strM8682oOOoooOOoo = m8682oOOoooOOoo(e, i);
                        if (strM8682oOOoooOOoo == null) {
                            throw e;
                        }
                        i++;
                        o0o00O0o00M16916oOooOoOooO2 = o0o00O0o00M16916oOooOoOooO2.m16905oOooOoOooO().m16912O0OooO0Ooo(strM8682oOOoooOOoo).m16916oOooOoOooO();
                        AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(o0Oo0O0Oo0);
                    } finally {
                        AbstractC6462OooOoOooOo.m17592O0o0oO0o0o(o0Oo0O0Oo0);
                    }
                }
            } catch (Exception e2) {
                throw new MediaDrmCallbackException(o0o00O0o00M16916oOooOoOooO, (Uri) AbstractC6466oOooOoOooO.m17693O000oO000o(oo00oOo00o.m16952oOOoooOOoo()), oo00oOo00o.getResponseHeaders(), oo00oOo00o.m16953oOoOoOoO(), e2);
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m8684O000oO000o(String str, String str2) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(str);
        AbstractC6466oOooOoOooO.m17693O000oO000o(str2);
        synchronized (this.f10432oOOoooOOoo) {
            this.f10432oOOoooOOoo.put(str, str2);
        }
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC4819O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] mo8685oOooOoOooO(UUID uuid, O0O0oO0O0o.C4817oOooOoOooO c4817oOooOoOooO) throws MediaDrmCallbackException {
        String strM8665oOooooOooo = c4817oOooOoOooO.m8665oOooooOooo();
        if (this.f10433oOoOoOoO || TextUtils.isEmpty(strM8665oOooooOooo)) {
            strM8665oOooooOooo = this.f10435oOooooOooo;
        }
        if (TextUtils.isEmpty(strM8665oOooooOooo)) {
            O0o00O0o00.C6362oOooooOooo c6362oOooooOooo = new O0o00O0o00.C6362oOooooOooo();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(c6362oOooooOooo.m16911O0Oo0O0Oo0(uri).m16916oOooOoOooO(), uri, AbstractC5188Oo0OoOo0Oo.m10902O0OooO0Ooo(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = com.google.android.exoplayer2.O0o00O0o00.f9953O000oO000o;
        map.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : com.google.android.exoplayer2.O0o00O0o00.f9955oOoOoOoO.equals(uuid) ? o.o0o : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f10432oOOoooOOoo) {
            map.putAll(this.f10432oOOoooOOoo);
        }
        return m8683oOoOoOoO(this.f10434oOooOoOooO, strM8665oOooooOooo, c4817oOooOoOooO.m8664oOooOoOooO(), map);
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC4819O0OooO0Ooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public byte[] mo8686oOooooOooo(UUID uuid, O0O0oO0O0o.oOOoooOOoo oooooooooo) {
        return m8683oOoOoOoO(this.f10434oOooOoOooO, oooooooooo.m8663oOooooOooo() + "&signedRequest=" + AbstractC6462OooOoOooOo.m17606Oo0oOOo0oO(oooooooooo.m8662oOooOoOooO()), null, Collections.EMPTY_MAP);
    }
}
