package com.google.android.exoplayer2.audio;

import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import java.math.RoundingMode;
import p049O0oO0o.oOoOoOoO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: com.google.android.exoplayer2.audio.O00ooťO00ooӂť */
/* loaded from: classes4.dex */
public class O00ooO00oo implements DefaultAudioSink.O000oO000o {

    /* renamed from: O000oŠO000o͗Š */
    public final int f10210O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final int f10211O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final int f10212O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public final int f10213oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final int f10214oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final int f10215oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.audio.O00ooťO00ooӂť$oOooOęoOooOၑę */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public int f10220oOooOoOooO = 250000;

        /* renamed from: oOoooĚoOoooюĚ */
        public int f10221oOooooOooo = 750000;

        /* renamed from: oOoOŞoOoO๓Ş */
        public int f10219oOoOoOoO = 4;

        /* renamed from: oOOooşoOOooವş */
        public int f10218oOOoooOOoo = 250000;

        /* renamed from: O000oŠO000o͗Š */
        public int f10216O000oO000o = 50000000;

        /* renamed from: O00ooťO00ooӂť */
        public int f10217O00ooO00oo = 2;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public O00ooO00oo m8461O0O0oO0O0o() {
            return new O00ooO00oo(this);
        }
    }

    public O00ooO00oo(oOooOoOooO oooooooooo) {
        this.f10215oOooooOooo = oooooooooo.f10220oOooOoOooO;
        this.f10214oOoOoOoO = oooooooooo.f10221oOooooOooo;
        this.f10213oOOoooOOoo = oooooooooo.f10219oOoOoOoO;
        this.f10210O000oO000o = oooooooooo.f10218oOOoooOOoo;
        this.f10211O00ooO00oo = oooooooooo.f10216O000oO000o;
        this.f10212O0O0oO0O0o = oooooooooo.f10217O00ooO00oo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m8449oOoOoOoO(int i) {
        switch (i) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return 7000;
            case 13:
            case 19:
            default:
                throw new IllegalArgumentException();
            case 14:
                return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
            case 15:
                return 8000;
            case 16:
                return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
            case 17:
                return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
            case 20:
                return OpusUtil.MAX_BYTES_PER_SECOND;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static int m8450oOooOoOooO(int i, int i2, int i3) {
        return com.google.common.primitives.O00ooO00oo.m11168O000oO000o(((i * i2) * i3) / 1000000);
    }

    /* renamed from: O000oŠO000o͗Š */
    public int m8451O000oO000o(int i, int i2) {
        int i3 = this.f10210O000oO000o;
        if (i == 5) {
            i3 *= this.f10212O0O0oO0O0o;
        }
        return com.google.common.primitives.O00ooO00oo.m11168O000oO000o((i3 * (i2 != -1 ? oOoOoOoO.m1082oOooooOooo(i2, 8, RoundingMode.CEILING) : m8449oOoOoOoO(i))) / 1000000);
    }

    /* renamed from: O00ooťO00ooӂť */
    public int m8452O00ooO00oo(int i, int i2, int i3) {
        return AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(i * this.f10213oOOoooOOoo, m8450oOooOoOooO(this.f10215oOooooOooo, i2, i3), m8450oOooOoOooO(this.f10214oOoOoOoO, i2, i3));
    }

    @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.O000oO000o
    public int getBufferSizeInBytes(int i, int i2, int i3, int i4, int i5, int i6, double d) {
        return (((Math.max(i, (int) (m8454oOooooOooo(i, i2, i3, i4, i5, i6) * d)) + i4) - 1) / i4) * i4;
    }

    /* renamed from: oOOooşoOOooವş */
    public int m8453oOOoooOOoo(int i) {
        return com.google.common.primitives.O00ooO00oo.m11168O000oO000o((this.f10211O00ooO00oo * m8449oOoOoOoO(i)) / 1000000);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public int m8454oOooooOooo(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 == 0) {
            return m8452O00ooO00oo(i, i5, i4);
        }
        if (i3 == 1) {
            return m8453oOOoooOOoo(i2);
        }
        if (i3 == 2) {
            return m8451O000oO000o(i2, i6);
        }
        throw new IllegalArgumentException();
    }
}
