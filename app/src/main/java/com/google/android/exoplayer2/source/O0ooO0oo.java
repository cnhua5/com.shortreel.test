package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4920ooOOoooOOo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O0OOoO0OOo;
import com.google.android.exoplayer2.upstream.InterfaceC4963oOooOoOooO;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.O00ooO00oo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p120Oo0oOo0o.OoOoOOoOoO;
import p120Oo0oOo0o.Ooo00Ooo00;
import p211o0Ooo0Oo.AbstractC6361O0OooO0Ooo;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O0o00O0o00;
import p211o0Ooo0Oo.Oo00oOo00o;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: com.google.android.exoplayer2.source.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0ooO0oo implements O0OOoO0OOo, Loader.InterfaceC4960oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO f11776O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC6373Oo0OoOo0Oo f11777O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O00ooO00oo f11778O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC4937O0OooO0Ooo.oOooOoOooO f11779O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final Ooo00Ooo00 f11780O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final long f11782O0o00O0o00;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final C4857o0o0o0o0 f11784O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final boolean f11785O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean f11786O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public byte[] f11787O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f11788O0oo0O0oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0o00O0o00 f11789oOOoooOOoo;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final ArrayList f11781O0OooO0Ooo = new ArrayList();

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final Loader f11783O0o0OO0o0O = new Loader("SingleSampleMediaPeriod");

    /* renamed from: com.google.android.exoplayer2.source.O0ooŵO0ooॷŵ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements Loader.O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public byte[] f11790oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Oo00oOo00o f11791oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f11792oOooOoOooO = C1201O0oO0O0oO0.m2652oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final O0o00O0o00 f11793oOooooOooo;

        public oOoOoOoO(O0o00O0o00 o0o00O0o00, InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooO) {
            this.f11793oOooooOooo = o0o00O0o00;
            this.f11791oOoOoOoO = new Oo00oOo00o(interfaceC4963oOooOoOooO);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.O000oO000o
        public void cancelLoad() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.O000oO000o
        public void load() {
            this.f11791oOoOoOoO.m16951O00ooO00oo();
            try {
                this.f11791oOoOoOoO.mo9786oOooOoOooO(this.f11793oOooooOooo);
                int i = 0;
                while (i != -1) {
                    int iM16953oOoOoOoO = (int) this.f11791oOoOoOoO.m16953oOoOoOoO();
                    byte[] bArr = this.f11790oOOoooOOoo;
                    if (bArr == null) {
                        this.f11790oOOoooOOoo = new byte[1024];
                    } else if (iM16953oOoOoOoO == bArr.length) {
                        this.f11790oOOoooOOoo = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    Oo00oOo00o oo00oOo00o = this.f11791oOoOoOoO;
                    byte[] bArr2 = this.f11790oOOoooOOoo;
                    i = oo00oOo00o.read(bArr2, iM16953oOoOoOoO, bArr2.length - iM16953oOoOoOoO);
                }
                AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f11791oOoOoOoO);
            } catch (Throwable th) {
                AbstractC6361O0OooO0Ooo.m16901oOooOoOooO(this.f11791oOoOoOoO);
                throw th;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0ooŵO0ooॷŵ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public final class C4952oOooooOooo implements InterfaceC1210OoO0OoO0 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f11795oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean f11796oOooooOooo;

        public C4952oOooooOooo() {
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public boolean isReady() {
            return O0ooO0oo.this.f11786O0oOOO0oOO;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public void maybeThrowError() throws IOException {
            O0ooO0oo o0ooO0oo = O0ooO0oo.this;
            if (o0ooO0oo.f11785O0oO0O0oO0) {
                return;
            }
            o0ooO0oo.f11783O0o0OO0o0O.m10041O0OooO0Ooo();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m9975oOoOoOoO() {
            if (this.f11795oOooOoOooO == 2) {
                this.f11795oOooOoOooO = 1;
            }
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        /* renamed from: oOooOęoOooOၑę */
        public int mo2641oOooOoOooO(C4856o0o0Oo0o0O c4856o0o0Oo0o0O, DecoderInputBuffer decoderInputBuffer, int i) {
            m9976oOooooOooo();
            O0ooO0oo o0ooO0oo = O0ooO0oo.this;
            boolean z = o0ooO0oo.f11786O0oOOO0oOO;
            if (z && o0ooO0oo.f11787O0oOoO0oOo == null) {
                this.f11795oOooOoOooO = 2;
            }
            int i2 = this.f11795oOooOoOooO;
            if (i2 == 2) {
                decoderInputBuffer.m820oOooOoOooO(4);
                return -4;
            }
            if ((i & 2) != 0 || i2 == 0) {
                c4856o0o0Oo0o0O.f10875oOooooOooo = o0ooO0oo.f11784O0o0oO0o0o;
                this.f11795oOooOoOooO = 1;
                return -5;
            }
            if (!z) {
                return -3;
            }
            AbstractC6466oOooOoOooO.m17693O000oO000o(o0ooO0oo.f11787O0oOoO0oOo);
            decoderInputBuffer.m820oOooOoOooO(1);
            decoderInputBuffer.f10335O0OOoO0OOo = 0L;
            if ((i & 4) == 0) {
                decoderInputBuffer.m8568O0o0oO0o0o(O0ooO0oo.this.f11788O0oo0O0oo0);
                ByteBuffer byteBuffer = decoderInputBuffer.f10333O00ooO00oo;
                O0ooO0oo o0ooO0oo2 = O0ooO0oo.this;
                byteBuffer.put(o0ooO0oo2.f11787O0oOoO0oOo, 0, o0ooO0oo2.f11788O0oo0O0oo0);
            }
            if ((i & 1) == 0) {
                this.f11795oOooOoOooO = 2;
            }
            return -4;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m9976oOooooOooo() {
            if (this.f11796oOooooOooo) {
                return;
            }
            O0ooO0oo.this.f11779O0OOoO0OOo.m9832O0OOoO0OOo(OOo0OOo0.m17426O00ooO00oo(O0ooO0oo.this.f11784O0o0oO0o0o.f10920O0oOOO0oOO), O0ooO0oo.this.f11784O0o0oO0o0o, 0, null, 0L);
            this.f11796oOooooOooo = true;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public int skipData(long j) {
            m9976oOooooOooo();
            if (j <= 0 || this.f11795oOooOoOooO == 2) {
                return 0;
            }
            this.f11795oOooOoOooO = 2;
            return 1;
        }
    }

    public O0ooO0oo(O0o00O0o00 o0o00O0o00, InterfaceC4963oOooOoOooO.InterfaceC0276oOooOoOooO interfaceC0276oOooOoOooO, InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo, C4857o0o0o0o0 c4857o0o0o0o0, long j, O00ooO00oo o00ooO00oo, InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo, boolean z) {
        this.f11789oOOoooOOoo = o0o00O0o00;
        this.f11776O000oO000o = interfaceC0276oOooOoOooO;
        this.f11777O00ooO00oo = interfaceC6373Oo0OoOo0Oo;
        this.f11784O0o0oO0o0o = c4857o0o0o0o0;
        this.f11782O0o00O0o00 = j;
        this.f11778O0O0oO0O0o = o00ooO00oo;
        this.f11779O0OOoO0OOo = oooooooooo;
        this.f11785O0oO0O0oO0 = z;
        this.f11780O0Oo0O0Oo0 = new Ooo00Ooo00(new OoOoOOoOoO(c4857o0o0o0o0));
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O00ooťO00ooӂť */
    public long mo9790O00ooO00oo(long j, C4920ooOOoooOOo c4920ooOOoooOOo) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo9791O0O0oO0O0o(O0OOoO0OOo.oOooOoOooO oooooooooo, long j) {
        oooooooooo.mo9161oOOoooOOoo(this);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.InterfaceC4960oOooooOooo
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9864O000oO000o(oOoOoOoO oooooooo, long j, long j2) {
        this.f11788O0oo0O0oo0 = (int) oooooooo.f11791oOoOoOoO.m16953oOoOoOoO();
        this.f11787O0oOoO0oOo = (byte[]) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo.f11790oOOoooOOoo);
        this.f11786O0oOOO0oOO = true;
        Oo00oOo00o oo00oOo00o = oooooooo.f11791oOoOoOoO;
        C1201O0oO0O0oO0 c1201O0oO0O0oO0 = new C1201O0oO0O0oO0(oooooooo.f11792oOooOoOooO, oooooooo.f11793oOooooOooo, oo00oOo00o.m16952oOOoooOOoo(), oo00oOo00o.m16950O000oO000o(), j, j2, this.f11788O0oo0O0oo0);
        this.f11778O0O0oO0O0o.onLoadTaskConcluded(oooooooo.f11792oOooOoOooO);
        this.f11779O0OOoO0OOo.m9836O0o0OO0o0O(c1201O0oO0O0oO0, 1, -1, this.f11784O0o0oO0o0o, 0, null, 0L, this.f11782O0o00O0o00);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.InterfaceC4960oOooooOooo
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Loader.oOoOoOoO mo9865O0OOoO0OOo(oOoOoOoO oooooooo, long j, long j2, IOException iOException, int i) {
        Loader.oOoOoOoO ooooooooM10032O0O0oO0O0o;
        Oo00oOo00o oo00oOo00o = oooooooo.f11791oOoOoOoO;
        C1201O0oO0O0oO0 c1201O0oO0O0oO0 = new C1201O0oO0O0oO0(oooooooo.f11792oOooOoOooO, oooooooo.f11793oOooooOooo, oo00oOo00o.m16952oOOoooOOoo(), oo00oOo00o.m16950O000oO000o(), j, j2, oo00oOo00o.m16953oOoOoOoO());
        long jMo10055oOooOoOooO = this.f11778O0O0oO0O0o.mo10055oOooOoOooO(new O00ooO00oo.oOooOoOooO(c1201O0oO0O0oO0, new C1202O0oOOO0oOO(1, -1, this.f11784O0o0oO0o0o, 0, null, 0L, AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f11782O0o00O0o00)), iOException, i));
        boolean z = jMo10055oOooOoOooO == -9223372036854775807L || i >= this.f11778O0O0oO0O0o.getMinimumLoadableRetryCount(1);
        if (this.f11785O0oO0O0oO0 && z) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f11786O0oOOO0oOO = true;
            ooooooooM10032O0O0oO0O0o = Loader.f11861O00ooO00oo;
        } else {
            ooooooooM10032O0O0oO0O0o = jMo10055oOooOoOooO != -9223372036854775807L ? Loader.m10032O0O0oO0O0o(false, jMo10055oOooOoOooO) : Loader.f11862O0O0oO0O0o;
        }
        Loader.oOoOoOoO oooooooo2 = ooooooooM10032O0O0oO0O0o;
        boolean zM10054oOoOoOoO = oooooooo2.m10054oOoOoOoO();
        this.f11779O0OOoO0OOo.m9838O0oO0O0oO0(c1201O0oO0O0oO0, 1, -1, this.f11784O0o0oO0o0o, 0, null, 0L, this.f11782O0o00O0o00, iOException, !zM10054oOoOoOoO);
        if (!zM10054oOoOoOoO) {
            this.f11778O0O0oO0O0o.onLoadTaskConcluded(oooooooo.f11792oOooOoOooO);
        }
        return oooooooo2;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m9971O0o00O0o00() {
        this.f11783O0o0OO0o0O.m10043O0o0OO0o0O();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean continueLoading(long j) {
        if (this.f11786O0oOOO0oOO || this.f11783O0o0OO0o0O.m10040O0Oo0O0Oo0() || this.f11783O0o0OO0o0O.m10039O0OOoO0OOo()) {
            return false;
        }
        InterfaceC4963oOooOoOooO interfaceC4963oOooOoOooOCreateDataSource = this.f11776O000oO000o.createDataSource();
        InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo = this.f11777O00ooO00oo;
        if (interfaceC6373Oo0OoOo0Oo != null) {
            interfaceC4963oOooOoOooOCreateDataSource.mo9787oOooooOooo(interfaceC6373Oo0OoOo0Oo);
        }
        oOoOoOoO oooooooo = new oOoOoOoO(this.f11789oOOoooOOoo, interfaceC4963oOooOoOooOCreateDataSource);
        this.f11779O0OOoO0OOo.m9840O0oOoO0oOo(new C1201O0oO0O0oO0(oooooooo.f11792oOooOoOooO, this.f11789oOOoooOOoo, this.f11783O0o0OO0o0O.m10045O0oO0O0oO0(oooooooo, this, this.f11778O0O0oO0O0o.getMinimumLoadableRetryCount(1))), 1, -1, this.f11784O0o0oO0o0o, 0, null, 0L, this.f11782O0o00O0o00);
        return true;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void discardBuffer(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getBufferedPositionUs() {
        return this.f11786O0oOOO0oOO ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getNextLoadPositionUs() {
        return (this.f11786O0oOOO0oOO || this.f11783O0o0OO0o0O.m10040O0Oo0O0Oo0()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public Ooo00Ooo00 getTrackGroups() {
        return this.f11780O0Oo0O0Oo0;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean isLoading() {
        return this.f11783O0o0OO0o0O.m10040O0Oo0O0Oo0();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void maybeThrowPrepareError() {
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo9798oOoOoOoO(p110Oo0OOo0O.O0ooO0oo[] o0ooO0ooArr, boolean[] zArr, InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr, boolean[] zArr2, long j) {
        for (int i = 0; i < o0ooO0ooArr.length; i++) {
            InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = interfaceC1210OoO0OoO0Arr[i];
            if (interfaceC1210OoO0OoO0 != null && (o0ooO0ooArr[i] == null || !zArr[i])) {
                this.f11781O0OooO0Ooo.remove(interfaceC1210OoO0OoO0);
                interfaceC1210OoO0OoO0Arr[i] = null;
            }
            if (interfaceC1210OoO0OoO0Arr[i] == null && o0ooO0ooArr[i] != null) {
                C4952oOooooOooo c4952oOooooOooo = new C4952oOooooOooo();
                this.f11781O0OooO0Ooo.add(c4952oOooooOooo);
                interfaceC1210OoO0OoO0Arr[i] = c4952oOooooOooo;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.InterfaceC4960oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9890oOOoooOOoo(oOoOoOoO oooooooo, long j, long j2, boolean z) {
        Oo00oOo00o oo00oOo00o = oooooooo.f11791oOoOoOoO;
        C1201O0oO0O0oO0 c1201O0oO0O0oO0 = new C1201O0oO0O0oO0(oooooooo.f11792oOooOoOooO, oooooooo.f11793oOooooOooo, oo00oOo00o.m16952oOOoooOOoo(), oo00oOo00o.m16950O000oO000o(), j, j2, oo00oOo00o.m16953oOoOoOoO());
        this.f11778O0O0oO0O0o.onLoadTaskConcluded(oooooooo.f11792oOooOoOooO);
        this.f11779O0OOoO0OOo.m9834O0OooO0Ooo(c1201O0oO0O0oO0, 1, -1, null, 0, null, 0L, this.f11782O0o00O0o00);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public void reevaluateBuffer(long j) {
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long seekToUs(long j) {
        for (int i = 0; i < this.f11781O0OooO0Ooo.size(); i++) {
            ((C4952oOooooOooo) this.f11781O0OooO0Ooo.get(i)).m9975oOoOoOoO();
        }
        return j;
    }
}
