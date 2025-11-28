package p086OOoOOOoO;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.IOException;
import p140OoOoOoOo.AbstractC1315O0oO0O0oO0;
import p140OoOoOoOo.C1323Oo0oOOo0oO;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOoOȺOOoO̺Ⱥ.oOooOęoOooOၑę */
/* loaded from: classes4.dex */
public final class C1121oOooOoOooO implements O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š */
    public int f2419O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public long f2420O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f2421O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public long f2422O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public long f2423O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public long f2424O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public long f2425O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public long f2426O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş */
    public final O0Oo0O0Oo0 f2427oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final long f2428oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final O00ooO00oo f2429oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final long f2430oOooooOooo;

    /* renamed from: OOoOȺOOoO̺Ⱥ.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public final class oOooooOooo implements Oo0o0Oo0o0 {
        public oOooooOooo() {
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public long getDurationUs() {
            return C1121oOooOoOooO.this.f2427oOOoooOOoo.m1854oOooooOooo(C1121oOooOoOooO.this.f2420O00ooO00oo);
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
            return new Oo0o0Oo0o0.oOooOoOooO(new C1323Oo0oOOo0oO(j, AbstractC6462OooOoOooOo.m17596O0oo0O0oo0((C1121oOooOoOooO.this.f2430oOooooOooo + ((C1121oOooOoOooO.this.f2427oOOoooOOoo.m1852oOoOoOoO(j) * (C1121oOooOoOooO.this.f2428oOoOoOoO - C1121oOooOoOooO.this.f2430oOooooOooo)) / C1121oOooOoOooO.this.f2420O00ooO00oo)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, C1121oOooOoOooO.this.f2430oOooooOooo, C1121oOooOoOooO.this.f2428oOoOoOoO - 1)));
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public boolean isSeekable() {
            return true;
        }

        public /* synthetic */ oOooooOooo(C1121oOooOoOooO c1121oOooOoOooO, C0023oOooOoOooO c0023oOooOoOooO) {
            this();
        }
    }

    public C1121oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0, long j, long j2, long j3, long j4, boolean z) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j >= 0 && j2 > j);
        this.f2427oOOoooOOoo = o0Oo0O0Oo0;
        this.f2430oOooooOooo = j;
        this.f2428oOoOoOoO = j2;
        if (j3 == j2 - j || z) {
            this.f2420O00ooO00oo = j4;
            this.f2419O000oO000o = 4;
        } else {
            this.f2419O000oO000o = 0;
        }
        this.f2429oOooOoOooO = new O00ooO00oo();
    }

    @Override // p086OOoOOOoO.O0O0oO0O0o
    /* renamed from: O00ooťO00ooӂť */
    public oOooooOooo createSeekMap() {
        if (this.f2420O00ooO00oo != 0) {
            return new oOooooOooo();
        }
        return null;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final long m1868O0O0oO0O0o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws IOException {
        if (this.f2423O0Oo0O0Oo0 == this.f2424O0OooO0Ooo) {
            return -1L;
        }
        long position = interfaceC1313O0o0OO0o0O.getPosition();
        if (!this.f2429oOooOoOooO.m1835oOOoooOOoo(interfaceC1313O0o0OO0o0O, this.f2424O0OooO0Ooo)) {
            long j = this.f2423O0Oo0O0Oo0;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f2429oOooOoOooO.m1837oOooOoOooO(interfaceC1313O0o0OO0o0O, false);
        interfaceC1313O0o0OO0o0O.resetPeekPosition();
        long j2 = this.f2422O0OOoO0OOo;
        O00ooO00oo o00ooO00oo = this.f2429oOooOoOooO;
        long j3 = o00ooO00oo.f2384oOoOoOoO;
        long j4 = j2 - j3;
        int i = o00ooO00oo.f2379O0OOoO0OOo + o00ooO00oo.f2380O0Oo0O0Oo0;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.f2424O0OooO0Ooo = position;
            this.f2426O0o0OO0o0O = j3;
        } else {
            this.f2423O0Oo0O0Oo0 = interfaceC1313O0o0OO0o0O.getPosition() + i;
            this.f2425O0o00O0o00 = this.f2429oOooOoOooO.f2384oOoOoOoO;
        }
        long j5 = this.f2424O0OooO0Ooo;
        long j6 = this.f2423O0Oo0O0Oo0;
        if (j5 - j6 < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) {
            this.f2424O0OooO0Ooo = j6;
            return j6;
        }
        long position2 = interfaceC1313O0o0OO0o0O.getPosition() - (i * (j4 <= 0 ? 2L : 1L));
        long j7 = this.f2424O0OooO0Ooo;
        long j8 = this.f2423O0Oo0O0Oo0;
        return AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(position2 + ((j4 * (j7 - j8)) / (this.f2426O0o0OO0o0O - this.f2425O0o00O0o00)), j8, j7 - 1);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public long m1869O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException, EOFException {
        this.f2429oOooOoOooO.m1838oOooooOooo();
        if (!this.f2429oOooOoOooO.m1836oOoOoOoO(interfaceC1313O0o0OO0o0O)) {
            throw new EOFException();
        }
        this.f2429oOooOoOooO.m1837oOooOoOooO(interfaceC1313O0o0OO0o0O, false);
        O00ooO00oo o00ooO00oo = this.f2429oOooOoOooO;
        interfaceC1313O0o0OO0o0O.skipFully(o00ooO00oo.f2379O0OOoO0OOo + o00ooO00oo.f2380O0Oo0O0Oo0);
        long j = this.f2429oOooOoOooO.f2384oOoOoOoO;
        while (true) {
            O00ooO00oo o00ooO00oo2 = this.f2429oOooOoOooO;
            if ((o00ooO00oo2.f2386oOooooOooo & 4) == 4 || !o00ooO00oo2.m1836oOoOoOoO(interfaceC1313O0o0OO0o0O) || interfaceC1313O0o0OO0o0O.getPosition() >= this.f2428oOoOoOoO || !this.f2429oOooOoOooO.m1837oOooOoOooO(interfaceC1313O0o0OO0o0O, true)) {
                break;
            }
            O00ooO00oo o00ooO00oo3 = this.f2429oOooOoOooO;
            if (!AbstractC1315O0oO0O0oO0.m3393O000oO000o(interfaceC1313O0o0OO0o0O, o00ooO00oo3.f2379O0OOoO0OOo + o00ooO00oo3.f2380O0Oo0O0Oo0)) {
                break;
            }
            j = this.f2429oOooOoOooO.f2384oOoOoOoO;
        }
        return j;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final void m1870O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        while (true) {
            this.f2429oOooOoOooO.m1836oOoOoOoO(interfaceC1313O0o0OO0o0O);
            this.f2429oOooOoOooO.m1837oOooOoOooO(interfaceC1313O0o0OO0o0O, false);
            O00ooO00oo o00ooO00oo = this.f2429oOooOoOooO;
            if (o00ooO00oo.f2384oOoOoOoO > this.f2422O0OOoO0OOo) {
                interfaceC1313O0o0OO0o0O.resetPeekPosition();
                return;
            } else {
                interfaceC1313O0o0OO0o0O.skipFully(o00ooO00oo.f2379O0OOoO0OOo + o00ooO00oo.f2380O0Oo0O0Oo0);
                this.f2423O0Oo0O0Oo0 = interfaceC1313O0o0OO0o0O.getPosition();
                this.f2425O0o00O0o00 = this.f2429oOooOoOooO.f2384oOoOoOoO;
            }
        }
    }

    @Override // p086OOoOOOoO.O0O0oO0O0o
    /* renamed from: oOooOęoOooOၑę */
    public long mo1839oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws IOException {
        int i = this.f2419O000oO000o;
        if (i == 0) {
            long position = interfaceC1313O0o0OO0o0O.getPosition();
            this.f2421O0O0oO0O0o = position;
            this.f2419O000oO000o = 1;
            long j = this.f2428oOoOoOoO - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jM1868O0O0oO0O0o = m1868O0O0oO0O0o(interfaceC1313O0o0OO0o0O);
                if (jM1868O0O0oO0O0o != -1) {
                    return jM1868O0O0oO0O0o;
                }
                this.f2419O000oO000o = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m1870O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O);
            this.f2419O000oO000o = 4;
            return -(this.f2425O0o00O0o00 + 2);
        }
        this.f2420O00ooO00oo = m1869O0OOoO0OOo(interfaceC1313O0o0OO0o0O);
        this.f2419O000oO000o = 4;
        return this.f2421O0O0oO0O0o;
    }

    @Override // p086OOoOOOoO.O0O0oO0O0o
    public void startSeek(long j) {
        this.f2422O0OOoO0OOo = AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(j, 0L, this.f2420O00ooO00oo - 1);
        this.f2419O000oO000o = 2;
        this.f2423O0Oo0O0Oo0 = this.f2430oOooooOooo;
        this.f2424O0OooO0Ooo = this.f2428oOoOoOoO;
        this.f2425O0o00O0o00 = 0L;
        this.f2426O0o0OO0o0O = this.f2420O00ooO00oo;
    }
}
