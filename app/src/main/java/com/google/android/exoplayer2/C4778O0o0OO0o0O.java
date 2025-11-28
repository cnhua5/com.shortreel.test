package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.common.primitives.O0OOoO0OOo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4778O0o0OO0o0O implements InterfaceC4860o0oOOo0oOO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f9958O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f9959O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final float f9960O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public long f9961O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f9962O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public long f9963O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long f9964O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public long f9965O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public long f9966O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public float f9967O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public float f9968O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public float f9969O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public long f9970O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public long f9971O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public long f9972O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final float f9973oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f9974oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final float f9975oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final float f9976oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4779oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public float f9982oOooOoOooO = 0.97f;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public float f9983oOooooOooo = 1.03f;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f9981oOoOoOoO = 1000;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public float f9980oOOoooOOoo = 1.0E-7f;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public long f9977O000oO000o = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(20);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long f9978O00ooO00oo = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(500);

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public float f9979O0O0oO0O0o = 0.999f;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C4778O0o0OO0o0O m8301oOooOoOooO() {
            return new C4778O0o0OO0o0O(this.f9982oOooOoOooO, this.f9983oOooooOooo, this.f9981oOoOoOoO, this.f9980oOOoooOOoo, this.f9977O000oO000o, this.f9978O00ooO00oo, this.f9979O0O0oO0O0o);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static long m8296oOOoooOOoo(long j, long j2, float f) {
        return (long) ((j * f) + ((1.0f - f) * j2));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m8297O000oO000o(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.f9972O0ooO0oo;
        if (j4 == -9223372036854775807L) {
            this.f9972O0ooO0oo = j3;
            this.f9971O0oooO0ooo = 0L;
        } else {
            long jMax = Math.max(j3, m8296oOOoooOOoo(j4, j3, this.f9960O0O0oO0O0o));
            this.f9972O0ooO0oo = jMax;
            this.f9971O0oooO0ooo = m8296oOOoooOOoo(this.f9971O0oooO0ooo, Math.abs(j3 - jMax), this.f9960O0O0oO0O0o);
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4860o0oOOo0oOO
    public float getAdjustedPlaybackSpeed(long j, long j2) {
        if (this.f9961O0OOoO0OOo == -9223372036854775807L) {
            return 1.0f;
        }
        m8297O000oO000o(j, j2);
        if (this.f9970O0oo0O0oo0 != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f9970O0oo0O0oo0 < this.f9974oOoOoOoO) {
            return this.f9969O0oOoO0oOo;
        }
        this.f9970O0oo0O0oo0 = SystemClock.elapsedRealtime();
        m8300oOooooOooo(j);
        long j3 = j - this.f9966O0o0oO0o0o;
        if (Math.abs(j3) < this.f9958O000oO000o) {
            this.f9969O0oOoO0oOo = 1.0f;
        } else {
            this.f9969O0oOoO0oOo = AbstractC6462OooOoOooOo.m17594O0oOOO0oOO((this.f9973oOOoooOOoo * j3) + 1.0f, this.f9968O0oOOO0oOO, this.f9967O0oO0O0oO0);
        }
        return this.f9969O0oOoO0oOo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4860o0oOOo0oOO
    public long getTargetLiveOffsetUs() {
        return this.f9966O0o0oO0o0o;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4860o0oOOo0oOO
    public void notifyRebuffer() {
        long j = this.f9966O0o0oO0o0o;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f9959O00ooO00oo;
        this.f9966O0o0oO0o0o = j2;
        long j3 = this.f9965O0o0OO0o0O;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.f9966O0o0oO0o0o = j3;
        }
        this.f9970O0oo0O0oo0 = -9223372036854775807L;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m8298oOoOoOoO() {
        long j = this.f9961O0OOoO0OOo;
        if (j != -9223372036854775807L) {
            long j2 = this.f9962O0Oo0O0Oo0;
            if (j2 != -9223372036854775807L) {
                j = j2;
            }
            long j3 = this.f9964O0o00O0o00;
            if (j3 != -9223372036854775807L && j < j3) {
                j = j3;
            }
            long j4 = this.f9965O0o0OO0o0O;
            if (j4 != -9223372036854775807L && j > j4) {
                j = j4;
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f9963O0OooO0Ooo == j) {
            return;
        }
        this.f9963O0OooO0Ooo = j;
        this.f9966O0o0oO0o0o = j;
        this.f9972O0ooO0oo = -9223372036854775807L;
        this.f9971O0oooO0ooo = -9223372036854775807L;
        this.f9970O0oo0O0oo0 = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4860o0oOOo0oOO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo8299oOooOoOooO(C4863o0ooOo0ooO.O0O0oO0O0o o0O0oO0O0o) {
        this.f9961O0OOoO0OOo = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(o0O0oO0O0o.f11027oOOoooOOoo);
        this.f9964O0o00O0o00 = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(o0O0oO0O0o.f11023O000oO000o);
        this.f9965O0o0OO0o0O = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(o0O0oO0O0o.f11024O00ooO00oo);
        float f = o0O0oO0O0o.f11025O0O0oO0O0o;
        if (f == -3.4028235E38f) {
            f = this.f9975oOooOoOooO;
        }
        this.f9968O0oOOO0oOO = f;
        float f2 = o0O0oO0O0o.f11026O0OOoO0OOo;
        if (f2 == -3.4028235E38f) {
            f2 = this.f9976oOooooOooo;
        }
        this.f9967O0oO0O0oO0 = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.f9961O0OOoO0OOo = -9223372036854775807L;
        }
        m8298oOoOoOoO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m8300oOooooOooo(long j) {
        long j2 = this.f9972O0ooO0oo + (this.f9971O0oooO0ooo * 3);
        if (this.f9966O0o0oO0o0o > j2) {
            float fM17649o0ooOo0ooO = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(this.f9974oOoOoOoO);
            this.f9966O0o0oO0o0o = O0OOoO0OOo.m11190oOOoooOOoo(j2, this.f9963O0OooO0Ooo, this.f9966O0o0oO0o0o - (((long) ((this.f9969O0oOoO0oOo - 1.0f) * fM17649o0ooOo0ooO)) + ((long) ((this.f9967O0oO0O0oO0 - 1.0f) * fM17649o0ooOo0ooO))));
            return;
        }
        long jM17596O0oo0O0oo0 = AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(j - ((long) (Math.max(0.0f, this.f9969O0oOoO0oOo - 1.0f) / this.f9973oOOoooOOoo)), this.f9966O0o0oO0o0o, j2);
        this.f9966O0o0oO0o0o = jM17596O0oo0O0oo0;
        long j3 = this.f9965O0o0OO0o0O;
        if (j3 == -9223372036854775807L || jM17596O0oo0O0oo0 <= j3) {
            return;
        }
        this.f9966O0o0oO0o0o = j3;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4860o0oOOo0oOO
    public void setTargetLiveOffsetOverrideUs(long j) {
        this.f9962O0Oo0O0Oo0 = j;
        m8298oOoOoOoO();
    }

    public C4778O0o0OO0o0O(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f9975oOooOoOooO = f;
        this.f9976oOooooOooo = f2;
        this.f9974oOoOoOoO = j;
        this.f9973oOOoooOOoo = f3;
        this.f9958O000oO000o = j2;
        this.f9959O00ooO00oo = j3;
        this.f9960O0O0oO0O0o = f4;
        this.f9961O0OOoO0OOo = -9223372036854775807L;
        this.f9962O0Oo0O0Oo0 = -9223372036854775807L;
        this.f9964O0o00O0o00 = -9223372036854775807L;
        this.f9965O0o0OO0o0O = -9223372036854775807L;
        this.f9968O0oOOO0oOO = f;
        this.f9967O0oO0O0oO0 = f2;
        this.f9969O0oOoO0oOo = 1.0f;
        this.f9970O0oo0O0oo0 = -9223372036854775807L;
        this.f9963O0OooO0Ooo = -9223372036854775807L;
        this.f9966O0o0oO0o0o = -9223372036854775807L;
        this.f9972O0ooO0oo = -9223372036854775807L;
        this.f9971O0oooO0ooo = -9223372036854775807L;
    }
}
