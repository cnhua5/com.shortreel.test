package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import p120Oo0oOo0o.AbstractC1200O0o0oO0o0o;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class ClippingMediaSource extends OOOoOOOo {

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final long f11555O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final long f11556O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final boolean f11557O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final boolean f11558O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean f11559O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.oOOoooOOoo f11560O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final ArrayList f11561O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public oOooOoOooO f11562OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public IllegalClippingException f11563OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public long f11564OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public long f11565Oo00oOo00o;

    public static final class IllegalClippingException extends IOException {
        public final int reason;

        public IllegalClippingException(int i) {
            super("Illegal clipping: " + m9777oOooOoOooO(i));
            this.reason = i;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static String m9777oOooOoOooO(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.ClippingMediaSource$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC1200O0o0oO0o0o {

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final long f11566O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final long f11567O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final long f11568O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public final boolean f11569O0o0oO0o0o;

        public oOooOoOooO(AbstractC4930oooooooooo abstractC4930oooooooooo, long j, long j2) throws IllegalClippingException {
            super(abstractC4930oooooooooo);
            boolean z = false;
            if (abstractC4930oooooooooo.mo2647O0o0oO0o0o() != 1) {
                throw new IllegalClippingException(0);
            }
            AbstractC4930oooooooooo.oOOoooOOoo ooooooooooM9722O0ooO0oo = abstractC4930oooooooooo.m9722O0ooO0oo(0, new AbstractC4930oooooooooo.oOOoooOOoo());
            long jMax = Math.max(0L, j);
            if (!ooooooooooM9722O0ooO0oo.f11526O0oOOO0oOO && jMax != 0 && !ooooooooooM9722O0ooO0oo.f11522O0o00O0o00) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j2 == Long.MIN_VALUE ? ooooooooooM9722O0ooO0oo.f11528O0oo0O0oo0 : Math.max(0L, j2);
            long j3 = ooooooooooM9722O0ooO0oo.f11528O0oo0O0oo0;
            if (j3 != -9223372036854775807L) {
                jMax2 = jMax2 > j3 ? j3 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f11566O0OooO0Ooo = jMax;
            this.f11567O0o00O0o00 = jMax2;
            this.f11568O0o0OO0o0O = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (ooooooooooM9722O0ooO0oo.f11523O0o0OO0o0O && (jMax2 == -9223372036854775807L || (j3 != -9223372036854775807L && jMax2 == j3))) {
                z = true;
            }
            this.f11569O0o0oO0o0o = z;
        }

        @Override // p120Oo0oOo0o.AbstractC1200O0o0oO0o0o, com.google.android.exoplayer2.AbstractC4930oooooooooo
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public AbstractC4930oooooooooo.C4932oOooooOooo mo2646O0o00O0o00(int i, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo, boolean z) {
            this.f3240O0Oo0O0Oo0.mo2646O0o00O0o00(0, c4932oOooooOooo, z);
            long jM9749O0oo0O0oo0 = c4932oOooooOooo.m9749O0oo0O0oo0() - this.f11566O0OooO0Ooo;
            long j = this.f11568O0o0OO0o0O;
            return c4932oOooooOooo.m9753OOo0OOo0(c4932oOooooOooo.f11549oOOoooOOoo, c4932oOooooOooo.f11543O000oO000o, 0, j != -9223372036854775807L ? j - jM9749O0oo0O0oo0 : -9223372036854775807L, jM9749O0oo0O0oo0);
        }

        @Override // p120Oo0oOo0o.AbstractC1200O0o0oO0o0o, com.google.android.exoplayer2.AbstractC4930oooooooooo
        /* renamed from: O0oooŷO0oooـŷ */
        public AbstractC4930oooooooooo.oOOoooOOoo mo2650O0oooO0ooo(int i, AbstractC4930oooooooooo.oOOoooOOoo oooooooooo, long j) {
            this.f3240O0Oo0O0Oo0.mo2650O0oooO0ooo(0, oooooooooo, 0L);
            long j2 = oooooooooo.f11531OOOoOOOo;
            long j3 = this.f11566O0OooO0Ooo;
            oooooooooo.f11531OOOoOOOo = j2 + j3;
            oooooooooo.f11528O0oo0O0oo0 = this.f11568O0o0OO0o0O;
            oooooooooo.f11523O0o0OO0o0O = this.f11569O0o0oO0o0o;
            long j4 = oooooooooo.f11527O0oOoO0oOo;
            if (j4 != -9223372036854775807L) {
                long jMax = Math.max(j4, j3);
                oooooooooo.f11527O0oOoO0oOo = jMax;
                long j5 = this.f11567O0o00O0o00;
                if (j5 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j5);
                }
                oooooooooo.f11527O0oOoO0oOo = jMax - this.f11566O0OooO0Ooo;
            }
            long jM17672oOo0OoOo0O = AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f11566O0OooO0Ooo);
            long j6 = oooooooooo.f11519O0OOoO0OOo;
            if (j6 != -9223372036854775807L) {
                oooooooooo.f11519O0OOoO0OOo = j6 + jM17672oOo0OoOo0O;
            }
            long j7 = oooooooooo.f11520O0Oo0O0Oo0;
            if (j7 != -9223372036854775807L) {
                oooooooooo.f11520O0Oo0O0Oo0 = j7 + jM17672oOo0OoOo0O;
            }
            return oooooooooo;
        }
    }

    public ClippingMediaSource(O0Oo0O0Oo0 o0Oo0O0Oo0, long j, long j2, boolean z, boolean z2, boolean z3) {
        super((O0Oo0O0Oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(o0Oo0O0Oo0));
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(j >= 0);
        this.f11555O0o0oO0o0o = j;
        this.f11556O0oO0O0oO0 = j2;
        this.f11557O0oOOO0oOO = z;
        this.f11558O0oOoO0oOo = z2;
        this.f11559O0oo0O0oo0 = z3;
        this.f11561O0ooO0oo = new ArrayList();
        this.f11560O0oooO0ooo = new AbstractC4930oooooooooo.oOOoooOOoo();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo9772O000oO000o(O0OOoO0OOo o0OOoO0OOo) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11561O0ooO0oo.remove(o0OOoO0OOo));
        this.f11798O0o00O0o00.mo9772O000oO000o(((C4957oOooooOooo) o0OOoO0OOo).f11840oOOoooOOoo);
        if (!this.f11561O0ooO0oo.isEmpty() || this.f11558O0oOoO0oOo) {
            return;
        }
        m9775Oooo0Oooo0(((oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11562OOOoOOOo)).f3240O0Oo0O0Oo0);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO, com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public void mo9773OOoOOOoO() {
        super.mo9773OOoOOOoO();
        this.f11563OOo0OOo0 = null;
        this.f11562OOOoOOOo = null;
    }

    @Override // com.google.android.exoplayer2.source.OOOoOOOo
    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public void mo9774Ooo00Ooo00(AbstractC4930oooooooooo abstractC4930oooooooooo) {
        if (this.f11563OOo0OOo0 != null) {
            return;
        }
        m9775Oooo0Oooo0(abstractC4930oooooooooo);
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void m9775Oooo0Oooo0(AbstractC4930oooooooooo abstractC4930oooooooooo) {
        long j;
        abstractC4930oooooooooo.m9722O0ooO0oo(0, this.f11560O0oooO0ooo);
        long jM9729O0O0oO0O0o = this.f11560O0oooO0ooo.m9729O0O0oO0O0o();
        if (this.f11562OOOoOOOo == null || this.f11561O0ooO0oo.isEmpty() || this.f11558O0oOoO0oOo) {
            j = this.f11555O0o0oO0o0o;
            long j2 = this.f11556O0oO0O0oO0;
            if (this.f11559O0oo0O0oo0) {
                long jM9727O000oO000o = this.f11560O0oooO0ooo.m9727O000oO000o();
                j += jM9727O000oO000o;
                j2 += jM9727O000oO000o;
            }
            this.f11564OOoOOOoO = jM9729O0O0oO0O0o + j;
            this.f11565Oo00oOo00o = this.f11556O0oO0O0oO0 != Long.MIN_VALUE ? jM9729O0O0oO0O0o + j2 : Long.MIN_VALUE;
            int size = this.f11561O0ooO0oo.size();
            for (int i = 0; i < size; i++) {
                ((C4957oOooooOooo) this.f11561O0ooO0oo.get(i)).m10022O0o00O0o00(this.f11564OOoOOOoO, this.f11565Oo00oOo00o);
            }
            j = j2;
        } else {
            j = this.f11564OOoOOOoO - jM9729O0O0oO0O0o;
            if (this.f11556O0oO0O0oO0 != Long.MIN_VALUE) {
                j = this.f11565Oo00oOo00o - jM9729O0O0oO0O0o;
            }
        }
        try {
            oOooOoOooO oooooooooo = new oOooOoOooO(abstractC4930oooooooooo, j, j);
            this.f11562OOOoOOOo = oooooooooo;
            m10017OOo0OOo0(oooooooooo);
        } catch (IllegalClippingException e) {
            this.f11563OOo0OOo0 = e;
            for (int i2 = 0; i2 < this.f11561O0ooO0oo.size(); i2++) {
                ((C4957oOooooOooo) this.f11561O0ooO0oo.get(i2)).m10021O0Oo0O0Oo0(this.f11563OOo0OOo0);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO, com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public void maybeThrowSourceInfoRefreshError() throws IllegalClippingException {
        IllegalClippingException illegalClippingException = this.f11563OOo0OOo0;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public O0OOoO0OOo mo9776oOoOoOoO(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, InterfaceC6376oOooooOooo interfaceC6376oOooooOooo, long j) {
        C4957oOooooOooo c4957oOooooOooo = new C4957oOooooOooo(this.f11798O0o00O0o00.mo9776oOoOoOoO(c4936oOooooOooo, interfaceC6376oOooooOooo, j), this.f11557O0oOOO0oOO, this.f11564OOoOOOoO, this.f11565Oo00oOo00o);
        this.f11561O0ooO0oo.add(c4957oOooooOooo);
        return c4957oOooooOooo;
    }
}
