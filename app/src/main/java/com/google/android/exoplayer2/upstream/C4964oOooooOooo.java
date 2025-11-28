package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.oOoOoOoO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O0O0oO0O0o;
import p211o0Ooo0Oo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.upstream.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4964oOooooOooo implements InterfaceC4963oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11982O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11983O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11984O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11985O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11986O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11987O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11988O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public InterfaceC4963oOooOoOooO f11989oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f11990oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f11991oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f11992oOooooOooo = new ArrayList();

    /* renamed from: com.google.android.exoplayer2.upstream.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public InterfaceC6373Oo0OoOo0Oo f11993oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f11994oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f11995oOooooOooo;

        public oOooOoOooO(Context context) {
            this(context, new oOoOoOoO.C4962oOooooOooo());
        }

        @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public C4964oOooooOooo createDataSource() {
            C4964oOooooOooo c4964oOooooOooo = new C4964oOooooOooo(this.f11994oOooOoOooO, this.f11995oOooooOooo.createDataSource());
            InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo = this.f11993oOoOoOoO;
            if (interfaceC6373Oo0OoOo0Oo != null) {
                c4964oOooooOooo.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
            }
            return c4964oOooooOooo;
        }

        public oOooOoOooO(Context context, InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO) {
            this.f11994oOooOoOooO = context.getApplicationContext();
            this.f11995oOooooOooo = interfaceC0276oOooOoOooO;
        }
    }

    public C4964oOooooOooo(Context context, InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO) {
        this.f11991oOooOoOooO = context.getApplicationContext();
        this.f11990oOoOoOoO = (InterfaceC4963oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4963oOooOoOooO);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10117O000oO000o() {
        if (this.f11983O00ooO00oo == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f11991oOooOoOooO);
            this.f11983O00ooO00oo = contentDataSource;
            m10125oOoOoOoO(contentDataSource);
        }
        return this.f11983O00ooO00oo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10118O00ooO00oo() {
        if (this.f11986O0Oo0O0Oo0 == null) {
            O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o();
            this.f11986O0Oo0O0Oo0 = o0O0oO0O0o;
            m10125oOoOoOoO(o0O0oO0O0o);
        }
        return this.f11986O0Oo0O0Oo0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10119O0O0oO0O0o() {
        if (this.f11989oOOoooOOoo == null) {
            FileDataSource fileDataSource = new FileDataSource();
            this.f11989oOOoooOOoo = fileDataSource;
            m10125oOoOoOoO(fileDataSource);
        }
        return this.f11989oOOoooOOoo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10120O0OOoO0OOo() {
        if (this.f11987O0OooO0Ooo == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f11991oOooOoOooO);
            this.f11987O0OooO0Ooo = rawResourceDataSource;
            m10125oOoOoOoO(rawResourceDataSource);
        }
        return this.f11987O0OooO0Ooo;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10121O0Oo0O0Oo0() {
        if (this.f11984O0O0oO0O0o == null) {
            try {
                InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO = (InterfaceC4963oOooOoOooO) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f11984O0O0oO0O0o = interfaceC4963oOooOoOooO;
                m10125oOoOoOoO(interfaceC4963oOooOoOooO);
            } catch (ClassNotFoundException unused) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.f11984O0O0oO0O0o == null) {
                this.f11984O0O0oO0O0o = this.f11990oOoOoOoO;
            }
        }
        return this.f11984O0O0oO0O0o;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10122O0OooO0Ooo() {
        if (this.f11985O0OOoO0OOo == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f11985O0OOoO0OOo = udpDataSource;
            m10125oOoOoOoO(udpDataSource);
        }
        return this.f11985O0OOoO0OOo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m10123O0o00O0o00(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        if (interfaceC4963oOooOoOooO != null) {
            interfaceC4963oOooOoOooO.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public void close() {
        InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO = this.f11988O0o00O0o00;
        if (interfaceC4963oOooOoOooO != null) {
            try {
                interfaceC4963oOooOoOooO.close();
            } finally {
                this.f11988O0o00O0o00 = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Map getResponseHeaders() {
        InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO = this.f11988O0o00O0o00;
        return interfaceC4963oOooOoOooO == null ? Collections.EMPTY_MAP : interfaceC4963oOooOoOooO.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    public Uri getUri() {
        InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO = this.f11988O0o00O0o00;
        if (interfaceC4963oOooOoOooO == null) {
            return null;
        }
        return interfaceC4963oOooOoOooO.getUri();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO m10124oOOoooOOoo() {
        if (this.f11982O000oO000o == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f11991oOooOoOooO);
            this.f11982O000oO000o = assetDataSource;
            m10125oOoOoOoO(assetDataSource);
        }
        return this.f11982O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m10125oOoOoOoO(InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO) {
        for (int i = 0; i < this.f11992oOooooOooo.size(); i++) {
            interfaceC4963oOooOoOooO.mo9787oOooooOooo((InterfaceC6373Oo0OoOo0Oo) this.f11992oOooooOooo.get(i));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11988O0o00O0o00 == null);
        String scheme = o0o00O0o00.f17165oOooOoOooO.getScheme();
        if (AbstractC6462OooOoOooOo.m17647o0oOo0oO(o0o00O0o00.f17165oOooOoOooO)) {
            String path = o0o00O0o00.f17165oOooOoOooO.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f11988O0o00O0o00 = m10119O0O0oO0O0o();
            } else {
                this.f11988O0o00O0o00 = m10124oOOoooOOoo();
            }
        } else if ("asset".equals(scheme)) {
            this.f11988O0o00O0o00 = m10124oOOoooOOoo();
        } else if ("content".equals(scheme)) {
            this.f11988O0o00O0o00 = m10117O000oO000o();
        } else if ("rtmp".equals(scheme)) {
            this.f11988O0o00O0o00 = m10121O0Oo0O0Oo0();
        } else if ("udp".equals(scheme)) {
            this.f11988O0o00O0o00 = m10122O0OooO0Ooo();
        } else if ("data".equals(scheme)) {
            this.f11988O0o00O0o00 = m10118O00ooO00oo();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f11988O0o00O0o00 = m10120O0OOoO0OOo();
        } else {
            this.f11988O0o00O0o00 = this.f11990oOoOoOoO;
        }
        return this.f11988O0o00O0o00.mo9786oOooOoOooO(o0o00O0o00);
    }

    @Override // com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC6373Oo0OoOo0Oo);
        this.f11990oOoOoOoO.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
        this.f11992oOooooOooo.add(interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11989oOOoooOOoo, interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11982O000oO000o, interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11983O00ooO00oo, interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11984O0O0oO0O0o, interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11985O0OOoO0OOo, interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11986O0Oo0O0Oo0, interfaceC6373Oo0OoOo0Oo);
        m10123O0o00O0o00(this.f11987O0OooO0Ooo, interfaceC6373Oo0OoOo0Oo);
    }

    @Override // p211o0Ooo0Oo.O00ooO00oo
    public int read(byte[] bArr, int i, int i2) {
        return ((InterfaceC4963oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11988O0o00O0o00)).read(bArr, i, i2);
    }
}
