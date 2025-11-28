package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.MimeTypes;
import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4920ooOOoooOOo;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.C4940O0o0oO0o0o;
import com.google.android.exoplayer2.source.C4946O0oOoO0oOo;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O000oO000o;
import com.google.android.exoplayer2.source.O0OOoO0OOo;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.O00ooO00oo;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p120Oo0oOo0o.OoOoOOoOoO;
import p120Oo0oOo0o.Ooo00Ooo00;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p211o0Ooo0Oo.AbstractC6361O0OooO0Ooo;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p211o0Ooo0Oo.O0o00O0o00;
import p211o0Ooo0Oo.Oo00oOo00o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: com.google.android.exoplayer2.source.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4940O0o0oO0o0o implements O0OOoO0OOo, InterfaceC1314O0o0oO0o0o, Loader.InterfaceC4960oOooooOooo, Loader.O00ooO00oo, C4946O0oOoO0oOo.oOOoooOOoo {

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static final Map f11632OoooOOoooO = m9863Oo0OoOo0Oo();

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public static final C4857o0o0o0o0 f11633o0000o0000 = new C4857o0o0o0o0.C4858oOooooOooo().m9256o00O0o00O0("icy").m9266o0OOoo0OOo(MimeTypes.APPLICATION_ICY).m9242OoOoOOoOoO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO f11634O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final com.google.android.exoplayer2.drm.oOoOoOoO f11635O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O00ooO00oo f11636O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC4937O0OooO0Ooo.oOooOoOooO f11637O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC4823oOooooOooo.oOooOoOooO f11638O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final InterfaceC4942oOooooOooo f11639O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final InterfaceC6376oOooooOooo f11640O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final String f11641O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final long f11642O0o0oO0o0o;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final InterfaceC4939O0o0OO0o0O f11644O0oOOO0oOO;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public O0OOoO0OOo.oOooOoOooO f11649OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public IcyHeaders f11650OOo0OOo0;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public boolean f11653Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public boolean f11654Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public boolean f11655Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public O000oO000o f11656Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f11657OoO0OOoO0O;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public Oo0o0Oo0o0 f11659OoO0OoO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public boolean f11661OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int f11662OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public boolean f11663OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public boolean f11664Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public long f11665Ooo0OOoo0O;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public boolean f11667OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public int f11668Oooo0Oooo0;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public boolean f11669OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public boolean f11670OoooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Uri f11671oOOoooOOoo;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Loader f11643O0oO0O0oO0 = new Loader("ProgressiveMediaPeriod");

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final p232o0ooo0oo.O0OOoO0OOo f11645O0oOoO0oOo = new p232o0ooo0oo.O0OOoO0OOo();

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final Runnable f11646O0oo0O0oo0 = new Runnable() { // from class: Oo0oɈOo0oٰɈ.OOoOŽOOoOࣗŽ
        @Override // java.lang.Runnable
        public final void run() {
            this.f3282oOOoooOOoo.m9873OoOO0OoOO0();
        }
    };

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final Runnable f11648O0ooO0oo = new Runnable() { // from class: Oo0oɈOo0oٰɈ.Oo00oƀOo00oરƀ
        @Override // java.lang.Runnable
        public final void run() {
            C4940O0o0oO0o0o.m9851O0o00O0o00(this.f3283oOOoooOOoo);
        }
    };

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final Handler f11647O0oooO0ooo = AbstractC6462OooOoOooOo.m17600OOo0OOo0();

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public oOOoooOOoo[] f11652Oo00oOo00o = new oOOoooOOoo[0];

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public C4946O0oOoO0oOo[] f11651OOoOOOoO = new C4946O0oOoO0oOo[0];

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public long f11666Ooo0oOoo0o = -9223372036854775807L;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public long f11658OoO0oOoO0o = -9223372036854775807L;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public int f11660OoOO0OoOO0 = 1;

    /* renamed from: com.google.android.exoplayer2.source.O0o0oůO0o0oͻů$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final boolean[] f11672oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean[] f11673oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Ooo00Ooo00 f11674oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean[] f11675oOooooOooo;

        public O000oO000o(Ooo00Ooo00 ooo00Ooo00, boolean[] zArr) {
            this.f11674oOooOoOooO = ooo00Ooo00;
            this.f11675oOooooOooo = zArr;
            int i = ooo00Ooo00.f3322oOOoooOOoo;
            this.f11673oOoOoOoO = new boolean[i];
            this.f11672oOOoooOOoo = new boolean[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0o0oůO0o0oͻů$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f11676oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f11677oOooooOooo;

        public oOOoooOOoo(int i, boolean z) {
            this.f11676oOooOoOooO = i;
            this.f11677oOooooOooo = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oOOoooOOoo.class == obj.getClass()) {
                oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
                if (this.f11676oOooOoOooO == oooooooooo.f11676oOooOoOooO && this.f11677oOooooOooo == oooooooooo.f11677oOooooOooo) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f11676oOooOoOooO * 31) + (this.f11677oOooooOooo ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0o0oůO0o0oͻů$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO implements InterfaceC1210OoO0OoO0 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f11678oOooOoOooO;

        public oOoOoOoO(int i) {
            this.f11678oOooOoOooO = i;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public boolean isReady() {
            return C4940O0o0oO0o0o.this.m9870OoO0OOoO0O(this.f11678oOooOoOooO);
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public void maybeThrowError() throws IOException {
            C4940O0o0oO0o0o.this.m9877Ooo00Ooo00(this.f11678oOooOoOooO);
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        /* renamed from: oOooOęoOooOၑę */
        public int mo2641oOooOoOooO(C4856o0o0Oo0o0O c4856o0o0Oo0o0O, DecoderInputBuffer decoderInputBuffer, int i) {
            return C4940O0o0oO0o0o.this.m9883OooooOoooo(this.f11678oOooOoOooO, c4856o0o0Oo0o0O, decoderInputBuffer, i);
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public int skipData(long j) {
            return C4940O0o0oO0o0o.this.m9886o000Oo000O(this.f11678oOooOoOooO, j);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public final class C4941oOooOoOooO implements Loader.O000oO000o, O000oO000o.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final InterfaceC1314O0o0oO0o0o f11680O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final p232o0ooo0oo.O0OOoO0OOo f11681O00ooO00oo;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public volatile boolean f11683O0OOoO0OOo;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public long f11685O0OooO0Ooo;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public InterfaceC1325OoO0OoO0 f11687O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public boolean f11688O0o0oO0o0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final InterfaceC4939O0o0OO0o0O f11690oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Oo00oOo00o f11691oOoOoOoO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Uri f11693oOooooOooo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final C1321Oo0OoOo0Oo f11682O0O0oO0O0o = new C1321Oo0OoOo0Oo();

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public boolean f11684O0Oo0O0Oo0 = true;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f11692oOooOoOooO = C1201O0oO0O0oO0.m2652oOooOoOooO();

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public O0o00O0o00 f11686O0o00O0o00 = m9898O0O0oO0O0o(0);

        public C4941oOooOoOooO(Uri uri, InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, InterfaceC4939O0o0OO0o0O interfaceC4939O0o0OO0o0O, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, p232o0ooo0oo.O0OOoO0OOo o0OOoO0OOo) {
            this.f11693oOooooOooo = uri;
            this.f11691oOoOoOoO = new Oo00oOo00o(interfaceC4963oOooOoOooO);
            this.f11690oOOoooOOoo = interfaceC4939O0o0OO0o0O;
            this.f11680O000oO000o = interfaceC1314O0o0oO0o0o;
            this.f11681O00ooO00oo = o0OOoO0OOo;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final O0o00O0o00 m9898O0O0oO0O0o(long j) {
            return new O0o00O0o00.C6362oOooooOooo().m16911O0Oo0O0Oo0(this.f11693oOooooOooo).m16910O0OOoO0OOo(j).m16908O00ooO00oo(C4940O0o0oO0o0o.this.f11641O0o0OO0o0O).m16917oOooooOooo(6).m16907O000oO000o(C4940O0o0oO0o0o.f11632OoooOOoooO).m16916oOooOoOooO();
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final void m9899O0OOoO0OOo(long j, long j2) {
            this.f11682O0O0oO0O0o.f4095oOooOoOooO = j;
            this.f11685O0OooO0Ooo = j2;
            this.f11684O0Oo0O0Oo0 = true;
            this.f11688O0o0oO0o0o = false;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.O000oO000o
        public void cancelLoad() {
            this.f11683O0OOoO0OOo = true;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.O000oO000o
        public void load() {
            int iMo2676oOooOoOooO = 0;
            while (iMo2676oOooOoOooO == 0 && !this.f11683O0OOoO0OOo) {
                try {
                    long j = this.f11682O0O0oO0O0o.f4095oOooOoOooO;
                    O0o00O0o00 o0o00O0o00M9898O0O0oO0O0o = m9898O0O0oO0O0o(j);
                    this.f11686O0o00O0o00 = o0o00O0o00M9898O0O0oO0O0o;
                    long jMo9786oOooOoOooO = this.f11691oOoOoOoO.mo9786oOooOoOooO(o0o00O0o00M9898O0O0oO0O0o);
                    if (jMo9786oOooOoOooO != -1) {
                        jMo9786oOooOoOooO += j;
                        C4940O0o0oO0o0o.this.m9878Ooo0OOoo0O();
                    }
                    long j2 = jMo9786oOooOoOooO;
                    C4940O0o0oO0o0o.this.f11650OOo0OOo0 = IcyHeaders.m8891oOooOoOooO(this.f11691oOoOoOoO.getResponseHeaders());
                    p211o0Ooo0Oo.O00ooO00oo o000oO000o = this.f11691oOoOoOoO;
                    if (C4940O0o0oO0o0o.this.f11650OOo0OOo0 != null && C4940O0o0oO0o0o.this.f11650OOo0OOo0.f10599O0Oo0O0Oo0 != -1) {
                        o000oO000o = new com.google.android.exoplayer2.source.O000oO000o(this.f11691oOoOoOoO, C4940O0o0oO0o0o.this.f11650OOo0OOo0.f10599O0Oo0O0Oo0, this);
                        InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0M9872OoO0OoO0 = C4940O0o0oO0o0o.this.m9872OoO0OoO0();
                        this.f11687O0o0OO0o0O = interfaceC1325OoO0OoO0M9872OoO0OoO0;
                        interfaceC1325OoO0OoO0M9872OoO0OoO0.mo3391oOoOoOoO(C4940O0o0oO0o0o.f11633o0000o0000);
                    }
                    this.f11690oOOoooOOoo.mo2677oOooooOooo(o000oO000o, this.f11693oOooooOooo, this.f11691oOoOoOoO.getResponseHeaders(), j, j2, this.f11680O000oO000o);
                    if (C4940O0o0oO0o0o.this.f11650OOo0OOo0 != null) {
                        this.f11690oOOoooOOoo.disableSeekingOnMp3Streams();
                    }
                    if (this.f11684O0Oo0O0Oo0) {
                        this.f11690oOOoooOOoo.seek(j, this.f11685O0OooO0Ooo);
                        this.f11684O0Oo0O0Oo0 = false;
                    }
                    while (iMo2676oOooOoOooO == 0 && !this.f11683O0OOoO0OOo) {
                        try {
                            this.f11681O00ooO00oo.m17375oOooOoOooO();
                            iMo2676oOooOoOooO = this.f11690oOOoooOOoo.mo2676oOooOoOooO(this.f11682O0O0oO0O0o);
                            long currentInputPosition = this.f11690oOOoooOOoo.getCurrentInputPosition();
                            if (currentInputPosition > C4940O0o0oO0o0o.this.f11642O0o0oO0o0o + j) {
                                this.f11681O00ooO00oo.m17373oOOoooOOoo();
                                C4940O0o0oO0o0o.this.f11647O0oooO0ooo.post(C4940O0o0oO0o0o.this.f11648O0ooO0oo);
                                j = currentInputPosition;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iMo2676oOooOoOooO == 1) {
                        iMo2676oOooOoOooO = 0;
                    } else if (this.f11690oOOoooOOoo.getCurrentInputPosition() != -1) {
                        this.f11682O0O0oO0O0o.f4095oOooOoOooO = this.f11690oOOoooOOoo.getCurrentInputPosition();
                    }
                    AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f11691oOoOoOoO);
                } catch (Throwable th) {
                    if (iMo2676oOooOoOooO != 1 && this.f11690oOOoooOOoo.getCurrentInputPosition() != -1) {
                        this.f11682O0O0oO0O0o.f4095oOooOoOooO = this.f11690oOOoooOOoo.getCurrentInputPosition();
                    }
                    AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f11691oOoOoOoO);
                    throw th;
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public void mo9788oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            long jMax = !this.f11688O0o0oO0o0o ? this.f11685O0OooO0Ooo : Math.max(C4940O0o0oO0o0o.this.m9869Oo0oOOo0oO(true), this.f11685O0OooO0Ooo);
            int iM17533oOooOoOooO = c6454Oo0oOOo0oO.m17533oOooOoOooO();
            InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0 = (InterfaceC1325OoO0OoO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11687O0o0OO0o0O);
            interfaceC1325OoO0OoO0.m3445oOooOoOooO(c6454Oo0oOOo0oO, iM17533oOooOoOooO);
            interfaceC1325OoO0OoO0.mo3390oOOoooOOoo(jMax, 1, iM17533oOooOoOooO, 0, null);
            this.f11688O0o0oO0o0o = true;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4942oOooooOooo {
        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        void mo9900O0OOoO0OOo(long j, boolean z, boolean z2);
    }

    public C4940O0o0oO0o0o(Uri uri, InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO, InterfaceC4939O0o0OO0o0O interfaceC4939O0o0OO0o0O, com.google.android.exoplayer2.drm.oOoOoOoO oooooooo, InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, O00ooO00oo o00ooO00oo, InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo2, InterfaceC4942oOooooOooo interfaceC4942oOooooOooo, InterfaceC6376oOooooOooo interfaceC6376oOooooOooo, String str, int i) {
        this.f11671oOOoooOOoo = uri;
        this.f11634O000oO000o = interfaceC4963oOooOoOooO;
        this.f11635O00ooO00oo = oooooooo;
        this.f11638O0Oo0O0Oo0 = oooooooooo;
        this.f11636O0O0oO0O0o = o00ooO00oo;
        this.f11637O0OOoO0OOo = oooooooooo2;
        this.f11639O0OooO0Ooo = interfaceC4942oOooooOooo;
        this.f11640O0o00O0o00 = interfaceC6376oOooooOooo;
        this.f11641O0o0OO0o0O = str;
        this.f11642O0o0oO0o0o = i;
        this.f11644O0oOOO0oOO = interfaceC4939O0o0OO0o0O;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static /* synthetic */ void m9851O0o00O0o00(C4940O0o0oO0o0o c4940O0o0oO0o0o) {
        if (c4940O0o0oO0o0o.f11669OooooOoooo) {
            return;
        }
        ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(c4940O0o0oO0o0o.f11649OOOoOOOo)).mo9167oOooOoOooO(c4940O0o0oO0o0o);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static Map m9863Oo0OoOo0Oo() {
        HashMap map = new HashMap();
        map.put(androidx.media3.extractor.metadata.icy.IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O00ooťO00ooӂť */
    public long mo9790O00ooO00oo(long j, C4920ooOOoooOOo c4920ooOOoooOOo) {
        m9866Oo00oOo00o();
        if (!this.f11659OoO0OoO0.isSeekable()) {
            return 0L;
        }
        Oo0o0Oo0o0.oOooOoOooO seekPoints = this.f11659OoO0OoO0.getSeekPoints(j);
        return c4920ooOOoooOOo.m9699oOooOoOooO(j, seekPoints.f4096oOooOoOooO.f4101oOooOoOooO, seekPoints.f4097oOooooOooo.f4101oOooOoOooO);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo9791O0O0oO0O0o(O0OOoO0OOo.oOooOoOooO oooooooooo, long j) {
        this.f11649OOOoOOOo = oooooooooo;
        this.f11645O0oOoO0oOo.m17372O00ooO00oo();
        m9887o000oo000o();
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m9866Oo00oOo00o() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11654Oo0OoOo0Oo);
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11656Oo0oOOo0oO);
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11659OoO0OoO0);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final boolean m9867Oo0OOOo0OO(C4941oOooOoOooO c4941oOooOoOooO, int i) {
        Oo0o0Oo0o0 oo0o0Oo0o0;
        if (this.f11664Ooo00Ooo00 || !((oo0o0Oo0o0 = this.f11659OoO0OoO0) == null || oo0o0Oo0o0.getDurationUs() == -9223372036854775807L)) {
            this.f11668Oooo0Oooo0 = i;
            return true;
        }
        if (this.f11654Oo0OoOo0Oo && !m9889o00O0o00O0()) {
            this.f11667OooOoOooOo = true;
            return false;
        }
        this.f11661OoOoOOoOoO = this.f11654Oo0OoOo0Oo;
        this.f11665Ooo0OOoo0O = 0L;
        this.f11668Oooo0Oooo0 = 0;
        for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
            c4946O0oOoO0oOo.m9958Oooo0Oooo0();
        }
        c4941oOooOoOooO.m9899O0OOoO0OOo(0L, 0L);
        return true;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final int m9868Oo0o0Oo0o0() {
        int iM9946Oo0oOOo0oO = 0;
        for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
            iM9946Oo0oOOo0oO += c4946O0oOoO0oOo.m9946Oo0oOOo0oO();
        }
        return iM9946Oo0oOOo0oO;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final long m9869Oo0oOOo0oO(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.f11651OOoOOOoO.length; i++) {
            if (z || ((O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11656Oo0oOOo0oO)).f11673oOoOoOoO[i]) {
                jMax = Math.max(jMax, this.f11651OOoOOOoO[i].m9939OOOoOOOo());
            }
        }
        return jMax;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean m9870OoO0OOoO0O(int i) {
        return !m9889o00O0o00O0() && this.f11651OOoOOOoO[i].m9947OoO0OOoO0O(this.f11670OoooOooo);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final boolean m9871OoO0oOoO0o() {
        return this.f11666Ooo0oOoo0o != -9223372036854775807L;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 m9872OoO0OoO0() {
        return m9884OoooOooo(new oOOoooOOoo(0, true));
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m9873OoOO0OoOO0() {
        if (this.f11669OooooOoooo || this.f11654Oo0OoOo0Oo || !this.f11653Oo0OOOo0OO || this.f11659OoO0OoO0 == null) {
            return;
        }
        for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
            if (c4946O0oOoO0oOo.m9945Oo0o0Oo0o0() == null) {
                return;
            }
        }
        this.f11645O0oOoO0oOo.m17373oOOoooOOoo();
        int length = this.f11651OOoOOOoO.length;
        OoOoOOoOoO[] ooOoOOoOoOArr = new OoOoOOoOoO[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            C4857o0o0o0o0 c4857o0o0o0o0M9242OoOoOOoOoO = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11651OOoOOOoO[i].m9945Oo0o0Oo0o0());
            String str = c4857o0o0o0o0M9242OoOoOOoOoO.f10920O0oOOO0oOO;
            boolean zM17428O0OOoO0OOo = OOo0OOo0.m17428O0OOoO0OOo(str);
            boolean z = zM17428O0OOoO0OOo || OOo0OOo0.m17431O0o00O0o00(str);
            zArr[i] = z;
            this.f11655Oo0o0Oo0o0 = z | this.f11655Oo0o0Oo0o0;
            IcyHeaders icyHeaders = this.f11650OOo0OOo0;
            if (icyHeaders != null) {
                if (zM17428O0OOoO0OOo || this.f11652Oo00oOo00o[i].f11677oOooooOooo) {
                    Metadata metadata = c4857o0o0o0o0M9242OoOoOOoOoO.f10918O0o0oO0o0o;
                    c4857o0o0o0o0M9242OoOoOOoOoO = c4857o0o0o0o0M9242OoOoOOoOoO.m9209oOooooOooo().m9261o00ooo00oo(metadata == null ? new Metadata(icyHeaders) : metadata.m8878oOooOoOooO(icyHeaders)).m9242OoOoOOoOoO();
                }
                if (zM17428O0OOoO0OOo && c4857o0o0o0o0M9242OoOoOOoOoO.f10914O0Oo0O0Oo0 == -1 && c4857o0o0o0o0M9242OoOoOOoOoO.f10915O0OooO0Ooo == -1 && icyHeaders.f10600oOOoooOOoo != -1) {
                    c4857o0o0o0o0M9242OoOoOOoOoO = c4857o0o0o0o0M9242OoOoOOoOoO.m9209oOooooOooo().m9244Ooo00Ooo00(icyHeaders.f10600oOOoooOOoo).m9242OoOoOOoOoO();
                }
            }
            ooOoOOoOoOArr[i] = new OoOoOOoOoO(Integer.toString(i), c4857o0o0o0o0M9242OoOoOOoOoO.m9208oOoOoOoO(this.f11635O00ooO00oo.mo8635oOOoooOOoo(c4857o0o0o0o0M9242OoOoOOoOoO)));
        }
        this.f11656Oo0oOOo0oO = new O000oO000o(new Ooo00Ooo00(ooOoOOoOoOArr), zArr);
        this.f11654Oo0OoOo0Oo = true;
        ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11649OOOoOOOo)).mo9161oOOoooOOoo(this);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m9874OoOoOOoOoO(int i) {
        m9866Oo00oOo00o();
        boolean[] zArr = this.f11656Oo0oOOo0oO.f11675oOooooOooo;
        if (this.f11667OooOoOooOo && zArr[i]) {
            if (this.f11651OOoOOOoO[i].m9947OoO0OOoO0O(false)) {
                return;
            }
            this.f11666Ooo0oOoo0o = 0L;
            this.f11667OooOoOooOo = false;
            this.f11661OoOoOOoOoO = true;
            this.f11665Ooo0OOoo0O = 0L;
            this.f11668Oooo0Oooo0 = 0;
            for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
                c4946O0oOoO0oOo.m9958Oooo0Oooo0();
            }
            ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11649OOOoOOOo)).mo9167oOooOoOooO(this);
        }
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public void m9875OoOooOoOoo() throws IOException {
        this.f11643O0oO0O0oO0.m10042O0o00O0o00(this.f11636O0O0oO0O0o.getMinimumLoadableRetryCount(this.f11660OoOO0OoOO0));
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m9876OoOoOoOo(int i) {
        m9866Oo00oOo00o();
        O000oO000o o000oO000o = this.f11656Oo0oOOo0oO;
        boolean[] zArr = o000oO000o.f11672oOOoooOOoo;
        if (zArr[i]) {
            return;
        }
        C4857o0o0o0o0 c4857o0o0o0o0M2670oOoOoOoO = o000oO000o.f11674oOooOoOooO.m2675oOooooOooo(i).m2670oOoOoOoO(0);
        this.f11637O0OOoO0OOo.m9832O0OOoO0OOo(OOo0OOo0.m17426O00ooO00oo(c4857o0o0o0o0M2670oOoOoOoO.f10920O0oOOO0oOO), c4857o0o0o0o0M2670oOoOoOoO, 0, null, this.f11665Ooo0OOoo0O);
        zArr[i] = true;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public void m9877Ooo00Ooo00(int i) throws IOException {
        this.f11651OOoOOOoO[i].m9953OoOoOoOo();
        m9875OoOooOoOoo();
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final void m9878Ooo0OOoo0O() {
        this.f11647O0oooO0ooo.post(new Runnable() { // from class: Oo0oɈOo0oٰɈ.Oo0OOƂOo0OOஐƂ
            @Override // java.lang.Runnable
            public final void run() {
                this.f3284oOOoooOOoo.f11664Ooo00Ooo00 = true;
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.InterfaceC4960oOooooOooo
    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9890oOOoooOOoo(C4941oOooOoOooO c4941oOooOoOooO, long j, long j2, boolean z) {
        Oo00oOo00o oo00oOo00o = c4941oOooOoOooO.f11691oOoOoOoO;
        C1201O0oO0O0oO0 c1201O0oO0O0oO0 = new C1201O0oO0O0oO0(c4941oOooOoOooO.f11692oOooOoOooO, c4941oOooOoOooO.f11686O0o00O0o00, oo00oOo00o.m16952oOOoooOOoo(), oo00oOo00o.m16950O000oO000o(), j, j2, oo00oOo00o.m16953oOoOoOoO());
        this.f11636O0O0oO0O0o.onLoadTaskConcluded(c4941oOooOoOooO.f11692oOooOoOooO);
        this.f11637O0OOoO0OOo.m9834O0OooO0Ooo(c1201O0oO0O0oO0, 1, -1, null, 0, null, c4941oOooOoOooO.f11685O0OooO0Ooo, this.f11658OoO0oOoO0o);
        if (z) {
            return;
        }
        for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
            c4946O0oOoO0oOo.m9958Oooo0Oooo0();
        }
        if (this.f11662OoOooOoOoo > 0) {
            ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11649OOOoOOOo)).mo9167oOooOoOooO(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.InterfaceC4960oOooooOooo
    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9864O000oO000o(C4941oOooOoOooO c4941oOooOoOooO, long j, long j2) {
        Oo0o0Oo0o0 oo0o0Oo0o0;
        if (this.f11658OoO0oOoO0o == -9223372036854775807L && (oo0o0Oo0o0 = this.f11659OoO0OoO0) != null) {
            boolean zIsSeekable = oo0o0Oo0o0.isSeekable();
            long jM9869Oo0oOOo0oO = m9869Oo0oOOo0oO(true);
            long j3 = jM9869Oo0oOOo0oO == Long.MIN_VALUE ? 0L : jM9869Oo0oOOo0oO + 10000;
            this.f11658OoO0oOoO0o = j3;
            this.f11639O0OooO0Ooo.mo9900O0OOoO0OOo(j3, zIsSeekable, this.f11657OoO0OOoO0O);
        }
        Oo00oOo00o oo00oOo00o = c4941oOooOoOooO.f11691oOoOoOoO;
        C1201O0oO0O0oO0 c1201O0oO0O0oO0 = new C1201O0oO0O0oO0(c4941oOooOoOooO.f11692oOooOoOooO, c4941oOooOoOooO.f11686O0o00O0o00, oo00oOo00o.m16952oOOoooOOoo(), oo00oOo00o.m16950O000oO000o(), j, j2, oo00oOo00o.m16953oOoOoOoO());
        this.f11636O0O0oO0O0o.onLoadTaskConcluded(c4941oOooOoOooO.f11692oOooOoOooO);
        this.f11637O0OOoO0OOo.m9836O0o0OO0o0O(c1201O0oO0O0oO0, 1, -1, null, 0, null, c4941oOooOoOooO.f11685O0OooO0Ooo, this.f11658OoO0oOoO0o);
        this.f11670OoooOooo = true;
        ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11649OOOoOOOo)).mo9167oOooOoOooO(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.InterfaceC4960oOooooOooo
    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.oOoOoOoO mo9865O0OOoO0OOo(C4941oOooOoOooO c4941oOooOoOooO, long j, long j2, IOException iOException, int i) {
        C4941oOooOoOooO c4941oOooOoOooO2;
        Loader.oOoOoOoO ooooooooM10032O0O0oO0O0o;
        Oo00oOo00o oo00oOo00o = c4941oOooOoOooO.f11691oOoOoOoO;
        C1201O0oO0O0oO0 c1201O0oO0O0oO0 = new C1201O0oO0O0oO0(c4941oOooOoOooO.f11692oOooOoOooO, c4941oOooOoOooO.f11686O0o00O0o00, oo00oOo00o.m16952oOOoooOOoo(), oo00oOo00o.m16950O000oO000o(), j, j2, oo00oOo00o.m16953oOoOoOoO());
        long jMo10055oOooOoOooO = this.f11636O0O0oO0O0o.mo10055oOooOoOooO(new O00ooO00oo.oOooOoOooO(c1201O0oO0O0oO0, new C1202O0oOOO0oOO(1, -1, null, 0, null, AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(c4941oOooOoOooO.f11685O0OooO0Ooo), AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f11658OoO0oOoO0o)), iOException, i));
        if (jMo10055oOooOoOooO == -9223372036854775807L) {
            ooooooooM10032O0O0oO0O0o = Loader.f11862O0O0oO0O0o;
            c4941oOooOoOooO2 = c4941oOooOoOooO;
        } else {
            int iM9868Oo0o0Oo0o0 = m9868Oo0o0Oo0o0();
            c4941oOooOoOooO2 = c4941oOooOoOooO;
            ooooooooM10032O0O0oO0O0o = m9867Oo0OOOo0OO(c4941oOooOoOooO2, iM9868Oo0o0Oo0o0) ? Loader.m10032O0O0oO0O0o(iM9868Oo0o0Oo0o0 > this.f11668Oooo0Oooo0, jMo10055oOooOoOooO) : Loader.f11861O00ooO00oo;
        }
        boolean zM10054oOoOoOoO = ooooooooM10032O0O0oO0O0o.m10054oOoOoOoO();
        this.f11637O0OOoO0OOo.m9838O0oO0O0oO0(c1201O0oO0O0oO0, 1, -1, null, 0, null, c4941oOooOoOooO2.f11685O0OooO0Ooo, this.f11658OoO0oOoO0o, iOException, !zM10054oOoOoOoO);
        if (!zM10054oOoOoOoO) {
            this.f11636O0O0oO0O0o.onLoadTaskConcluded(c4941oOooOoOooO2.f11692oOooOoOooO);
        }
        return ooooooooM10032O0O0oO0O0o;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public void m9882OoooOOoooO() {
        if (this.f11654Oo0OoOo0Oo) {
            for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
                c4946O0oOoO0oOo.m9954Ooo00Ooo00();
            }
        }
        this.f11643O0oO0O0oO0.m10044O0o0oO0o0o(this);
        this.f11647O0oooO0ooo.removeCallbacksAndMessages(null);
        this.f11649OOOoOOOo = null;
        this.f11669OooooOoooo = true;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public int m9883OooooOoooo(int i, C4856o0o0Oo0o0O c4856o0o0Oo0o0O, DecoderInputBuffer decoderInputBuffer, int i2) {
        if (m9889o00O0o00O0()) {
            return -3;
        }
        m9876OoOoOoOo(i);
        int iM9955Ooo0OOoo0O = this.f11651OOoOOOoO[i].m9955Ooo0OOoo0O(c4856o0o0Oo0o0O, decoderInputBuffer, i2, this.f11670OoooOooo);
        if (iM9955Ooo0OOoo0O == -3) {
            m9874OoOoOOoOoO(i);
        }
        return iM9955Ooo0OOoo0O;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final InterfaceC1325OoO0OoO0 m9884OoooOooo(oOOoooOOoo oooooooooo) {
        int length = this.f11651OOoOOOoO.length;
        for (int i = 0; i < length; i++) {
            if (oooooooooo.equals(this.f11652Oo00oOo00o[i])) {
                return this.f11651OOoOOOoO[i];
            }
        }
        C4946O0oOoO0oOo c4946O0oOoO0oOoM9927O0o00O0o00 = C4946O0oOoO0oOo.m9927O0o00O0o00(this.f11640O0o00O0o00, this.f11635O00ooO00oo, this.f11638O0Oo0O0Oo0);
        c4946O0oOoO0oOoM9927O0o00O0o00.m9963o000Oo000O(this);
        int i2 = length + 1;
        oOOoooOOoo[] ooooooooooArr = (oOOoooOOoo[]) Arrays.copyOf(this.f11652Oo00oOo00o, i2);
        ooooooooooArr[length] = oooooooooo;
        this.f11652Oo00oOo00o = (oOOoooOOoo[]) AbstractC6462OooOoOooOo.m17590O0o00O0o00(ooooooooooArr);
        C4946O0oOoO0oOo[] c4946O0oOoO0oOoArr = (C4946O0oOoO0oOo[]) Arrays.copyOf(this.f11651OOoOOOoO, i2);
        c4946O0oOoO0oOoArr[length] = c4946O0oOoO0oOoM9927O0o00O0o00;
        this.f11651OOoOOOoO = (C4946O0oOoO0oOo[]) AbstractC6462OooOoOooOo.m17590O0o00O0o00(c4946O0oOoO0oOoArr);
        return c4946O0oOoO0oOoM9927O0o00O0o00;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean continueLoading(long j) {
        if (this.f11670OoooOooo || this.f11643O0oO0O0oO0.m10039O0OOoO0OOo() || this.f11667OooOoOooOo) {
            return false;
        }
        if (this.f11654Oo0OoOo0Oo && this.f11662OoOooOoOoo == 0) {
            return false;
        }
        boolean zM17372O00ooO00oo = this.f11645O0oOoO0oOo.m17372O00ooO00oo();
        if (this.f11643O0oO0O0oO0.m10040O0Oo0O0Oo0()) {
            return zM17372O00ooO00oo;
        }
        m9887o000oo000o();
        return true;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void discardBuffer(long j, boolean z) {
        m9866Oo00oOo00o();
        if (m9871OoO0oOoO0o()) {
            return;
        }
        boolean[] zArr = this.f11656Oo0oOOo0oO.f11673oOoOoOoO;
        int length = this.f11651OOoOOOoO.length;
        for (int i = 0; i < length; i++) {
            this.f11651OOoOOOoO[i].m9934O0oOOO0oOO(j, z, zArr[i]);
        }
    }

    @Override // p140OoOoOoOo.InterfaceC1314O0o0oO0o0o
    public void endTracks() {
        this.f11653Oo0OOOo0OO = true;
        this.f11647O0oooO0ooo.post(this.f11646O0oo0O0oo0);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getBufferedPositionUs() {
        long jM9869Oo0oOOo0oO;
        m9866Oo00oOo00o();
        if (this.f11670OoooOooo || this.f11662OoOooOoOoo == 0) {
            return Long.MIN_VALUE;
        }
        if (m9871OoO0oOoO0o()) {
            return this.f11666Ooo0oOoo0o;
        }
        if (this.f11655Oo0o0Oo0o0) {
            int length = this.f11651OOoOOOoO.length;
            jM9869Oo0oOOo0oO = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                O000oO000o o000oO000o = this.f11656Oo0oOOo0oO;
                if (o000oO000o.f11675oOooooOooo[i] && o000oO000o.f11673oOoOoOoO[i] && !this.f11651OOoOOOoO[i].m9948OoO0oOoO0o()) {
                    jM9869Oo0oOOo0oO = Math.min(jM9869Oo0oOOo0oO, this.f11651OOoOOOoO[i].m9939OOOoOOOo());
                }
            }
        } else {
            jM9869Oo0oOOo0oO = Long.MAX_VALUE;
        }
        if (jM9869Oo0oOOo0oO == Long.MAX_VALUE) {
            jM9869Oo0oOOo0oO = m9869Oo0oOOo0oO(false);
        }
        return jM9869Oo0oOOo0oO == Long.MIN_VALUE ? this.f11665Ooo0OOoo0O : jM9869Oo0oOOo0oO;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public Ooo00Ooo00 getTrackGroups() {
        m9866Oo00oOo00o();
        return this.f11656Oo0oOOo0oO.f11674oOooOoOooO;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean isLoading() {
        return this.f11643O0oO0O0oO0.m10040O0Oo0O0Oo0() && this.f11645O0oOoO0oOo.m17371O000oO000o();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void maybeThrowPrepareError() throws IOException {
        m9875OoOooOoOoo();
        if (this.f11670OoooOooo && !this.f11654Oo0OoOo0Oo) {
            throw ParserException.m8356oOooOoOooO("Loading finished before preparation is complete.", null);
        }
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final boolean m9885o0000o0000(boolean[] zArr, long j) {
        int length = this.f11651OOoOOOoO.length;
        for (int i = 0; i < length; i++) {
            if (!this.f11651OOoOOOoO[i].m9959OoooOOoooO(j, false) && (zArr[i] || !this.f11655Oo0o0Oo0o0)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public int m9886o000Oo000O(int i, long j) throws Throwable {
        if (m9889o00O0o00O0()) {
            return 0;
        }
        m9876OoOoOoOo(i);
        C4946O0oOoO0oOo c4946O0oOoO0oOo = this.f11651OOoOOOoO[i];
        int iM9944Oo0OoOo0Oo = c4946O0oOoO0oOo.m9944Oo0OoOo0Oo(j, this.f11670OoooOooo);
        c4946O0oOoO0oOo.m9964o000oo000o(iM9944Oo0OoOo0Oo);
        if (iM9944Oo0OoOo0Oo == 0) {
            m9874OoOoOOoOoO(i);
        }
        return iM9944Oo0OoOo0Oo;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final void m9887o000oo000o() {
        C4941oOooOoOooO c4941oOooOoOooO = new C4941oOooOoOooO(this.f11671oOOoooOOoo, this.f11634O000oO000o, this.f11644O0oOOO0oOO, this, this.f11645O0oOoO0oOo);
        if (this.f11654Oo0OoOo0Oo) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(m9871OoO0oOoO0o());
            long j = this.f11658OoO0oOoO0o;
            if (j != -9223372036854775807L && this.f11666Ooo0oOoo0o > j) {
                this.f11670OoooOooo = true;
                this.f11666Ooo0oOoo0o = -9223372036854775807L;
                return;
            }
            c4941oOooOoOooO.m9899O0OOoO0OOo(((Oo0o0Oo0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11659OoO0OoO0)).getSeekPoints(this.f11666Ooo0oOoo0o).f4096oOooOoOooO.f4102oOooooOooo, this.f11666Ooo0oOoo0o);
            for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
                c4946O0oOoO0oOo.m9962o0000o0000(this.f11666Ooo0oOoo0o);
            }
            this.f11666Ooo0oOoo0o = -9223372036854775807L;
        }
        this.f11668Oooo0Oooo0 = m9868Oo0o0Oo0o0();
        this.f11637O0OOoO0OOo.m9840O0oOoO0oOo(new C1201O0oO0O0oO0(c4941oOooOoOooO.f11692oOooOoOooO, c4941oOooOoOooO.f11686O0o00O0o00, this.f11643O0oO0O0oO0.m10045O0oO0O0oO0(c4941oOooOoOooO, this, this.f11636O0O0oO0O0o.getMinimumLoadableRetryCount(this.f11660OoOO0OoOO0))), 1, -1, null, 0, null, c4941oOooOoOooO.f11685O0OooO0Ooo, this.f11658OoO0oOoO0o);
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final void m9888o000o000(Oo0o0Oo0o0 oo0o0Oo0o0) {
        this.f11659OoO0OoO0 = this.f11650OOo0OOo0 == null ? oo0o0Oo0o0 : new Oo0o0Oo0o0.C1322oOooooOooo(-9223372036854775807L);
        this.f11658OoO0oOoO0o = oo0o0Oo0o0.getDurationUs();
        boolean z = !this.f11664Ooo00Ooo00 && oo0o0Oo0o0.getDurationUs() == -9223372036854775807L;
        this.f11657OoO0OOoO0O = z;
        this.f11660OoOO0OoOO0 = z ? 7 : 1;
        this.f11639O0OooO0Ooo.mo9900O0OOoO0OOo(this.f11658OoO0oOoO0o, oo0o0Oo0o0.isSeekable(), this.f11657OoO0OOoO0O);
        if (this.f11654Oo0OoOo0Oo) {
            return;
        }
        m9873OoOO0OoOO0();
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public final boolean m9889o00O0o00O0() {
        return this.f11661OoOoOOoOoO || m9871OoO0oOoO0o();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo9798oOoOoOoO(O0ooO0oo[] o0ooO0ooArr, boolean[] zArr, InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr, boolean[] zArr2, long j) {
        O0ooO0oo o0ooO0oo;
        m9866Oo00oOo00o();
        O000oO000o o000oO000o = this.f11656Oo0oOOo0oO;
        Ooo00Ooo00 ooo00Ooo00 = o000oO000o.f11674oOooOoOooO;
        boolean[] zArr3 = o000oO000o.f11673oOoOoOoO;
        int i = this.f11662OoOooOoOoo;
        int i2 = 0;
        for (int i3 = 0; i3 < o0ooO0ooArr.length; i3++) {
            InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = interfaceC1210OoO0OoO0Arr[i3];
            if (interfaceC1210OoO0OoO0 != null && (o0ooO0ooArr[i3] == null || !zArr[i3])) {
                int i4 = ((oOoOoOoO) interfaceC1210OoO0OoO0).f11678oOooOoOooO;
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(zArr3[i4]);
                this.f11662OoOooOoOoo--;
                zArr3[i4] = false;
                interfaceC1210OoO0OoO0Arr[i3] = null;
            }
        }
        boolean z = !this.f11663OoOoOoOo ? j == 0 : i != 0;
        for (int i5 = 0; i5 < o0ooO0ooArr.length; i5++) {
            if (interfaceC1210OoO0OoO0Arr[i5] == null && (o0ooO0oo = o0ooO0ooArr[i5]) != null) {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(o0ooO0oo.length() == 1);
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(o0ooO0oo.getIndexInTrackGroup(0) == 0);
                int iM2674oOoOoOoO = ooo00Ooo00.m2674oOoOoOoO(o0ooO0oo.getTrackGroup());
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!zArr3[iM2674oOoOoOoO]);
                this.f11662OoOooOoOoo++;
                zArr3[iM2674oOoOoOoO] = true;
                interfaceC1210OoO0OoO0Arr[i5] = new oOoOoOoO(iM2674oOoOoOoO);
                zArr2[i5] = true;
                if (!z) {
                    C4946O0oOoO0oOo c4946O0oOoO0oOo = this.f11651OOoOOOoO[iM2674oOoOoOoO];
                    z = (c4946O0oOoO0oOo.m9959OoooOOoooO(j, true) || c4946O0oOoO0oOo.m9942Oo00oOo00o() == 0) ? false : true;
                }
            }
        }
        if (this.f11662OoOooOoOoo == 0) {
            this.f11667OooOoOooOo = false;
            this.f11661OoOoOOoOoO = false;
            if (this.f11643O0oO0O0oO0.m10040O0Oo0O0Oo0()) {
                C4946O0oOoO0oOo[] c4946O0oOoO0oOoArr = this.f11651OOoOOOoO;
                int length = c4946O0oOoO0oOoArr.length;
                while (i2 < length) {
                    c4946O0oOoO0oOoArr[i2].m9935O0oOoO0oOo();
                    i2++;
                }
                this.f11643O0oO0O0oO0.m10037O000oO000o();
            } else {
                C4946O0oOoO0oOo[] c4946O0oOoO0oOoArr2 = this.f11651OOoOOOoO;
                int length2 = c4946O0oOoO0oOoArr2.length;
                while (i2 < length2) {
                    c4946O0oOoO0oOoArr2[i2].m9958Oooo0Oooo0();
                    i2++;
                }
            }
        } else if (z) {
            j = seekToUs(j);
            while (i2 < interfaceC1210OoO0OoO0Arr.length) {
                if (interfaceC1210OoO0OoO0Arr[i2] != null) {
                    zArr2[i2] = true;
                }
                i2++;
            }
        }
        this.f11663OoOoOoOo = true;
        return j;
    }

    @Override // com.google.android.exoplayer2.source.C4946O0oOoO0oOo.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo9891oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
        this.f11647O0oooO0ooo.post(this.f11646O0oo0O0oo0);
    }

    @Override // p140OoOoOoOo.InterfaceC1314O0o0oO0o0o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1193oOooooOooo(final Oo0o0Oo0o0 oo0o0Oo0o0) {
        this.f11647O0oooO0ooo.post(new Runnable() { // from class: Oo0oɈOo0oٰɈ.Oo0OoƃOo0Oo෦ƃ
            @Override // java.lang.Runnable
            public final void run() {
                this.f3286oOOoooOOoo.m9888o000o000(oo0o0Oo0o0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.O00ooO00oo
    public void onLoaderReleased() {
        for (C4946O0oOoO0oOo c4946O0oOoO0oOo : this.f11651OOoOOOoO) {
            c4946O0oOoO0oOo.m9956Ooo0oOoo0o();
        }
        this.f11644O0oOOO0oOO.release();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long readDiscontinuity() {
        if (!this.f11661OoOoOOoOoO) {
            return -9223372036854775807L;
        }
        if (!this.f11670OoooOooo && m9868Oo0o0Oo0o0() <= this.f11668Oooo0Oooo0) {
            return -9223372036854775807L;
        }
        this.f11661OoOoOOoOoO = false;
        return this.f11665Ooo0OOoo0O;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public void reevaluateBuffer(long j) {
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long seekToUs(long j) {
        m9866Oo00oOo00o();
        boolean[] zArr = this.f11656Oo0oOOo0oO.f11675oOooooOooo;
        if (!this.f11659OoO0OoO0.isSeekable()) {
            j = 0;
        }
        int i = 0;
        this.f11661OoOoOOoOoO = false;
        this.f11665Ooo0OOoo0O = j;
        if (m9871OoO0oOoO0o()) {
            this.f11666Ooo0oOoo0o = j;
            return j;
        }
        if (this.f11660OoOO0OoOO0 == 7 || !m9885o0000o0000(zArr, j)) {
            this.f11667OooOoOooOo = false;
            this.f11666Ooo0oOoo0o = j;
            this.f11670OoooOooo = false;
            if (this.f11643O0oO0O0oO0.m10040O0Oo0O0Oo0()) {
                C4946O0oOoO0oOo[] c4946O0oOoO0oOoArr = this.f11651OOoOOOoO;
                int length = c4946O0oOoO0oOoArr.length;
                while (i < length) {
                    c4946O0oOoO0oOoArr[i].m9935O0oOoO0oOo();
                    i++;
                }
                this.f11643O0oO0O0oO0.m10037O000oO000o();
                return j;
            }
            this.f11643O0oO0O0oO0.m10038O00ooO00oo();
            C4946O0oOoO0oOo[] c4946O0oOoO0oOoArr2 = this.f11651OOoOOOoO;
            int length2 = c4946O0oOoO0oOoArr2.length;
            while (i < length2) {
                c4946O0oOoO0oOoArr2[i].m9958Oooo0Oooo0();
                i++;
            }
        }
        return j;
    }

    @Override // p140OoOoOoOo.InterfaceC1314O0o0oO0o0o
    public InterfaceC1325OoO0OoO0 track(int i, int i2) {
        return m9884OoooOooo(new oOOoooOOoo(i, false));
    }
}
