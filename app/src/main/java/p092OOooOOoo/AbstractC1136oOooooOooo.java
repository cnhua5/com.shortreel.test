package p092OOooOOoo;

import android.util.Pair;
import androidx.media3.common.MimeTypes;
import androidx.media3.container.Mp4Box;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.common.collect.Oo00oOo00o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p092OOooOOoo.AbstractC1135oOooOoOooO;
import p140OoOoOoOo.AbstractC1315O0oO0O0oO0;
import p140OoOoOoOo.C1320OOoOOOoO;
import p184o00Oo00O.C6181oOoOoOoO;
import p184o00Oo00O.C6182oOooOoOooO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public abstract class AbstractC1136oOooooOooo {

    /* renamed from: oOooOęoOooOၑę */
    public static final byte[] f2602oOooOoOooO = AbstractC6462OooOoOooOo.m17635o0OOOo0OOO("OpusHead");

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$O000oŠO000o͗Š */
    public static final class O000oO000o implements oOoOoOoO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final C6454Oo0oOOo0oO f2603oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f2604oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final int f2605oOooooOooo;

        public O000oO000o(AbstractC1135oOooOoOooO.oOooooOooo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO = oooooooooo.f2601oOooooOooo;
            this.f2603oOoOoOoO = c6454Oo0oOOo0oO;
            c6454Oo0oOOo0oO.m17528o00O0o00O0(12);
            int iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
            if ("audio/raw".equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
                int iM17628o00Ooo00Oo = AbstractC6462OooOoOooOo.m17628o00Ooo00Oo(c4857o0o0o0o0.f10933OoO0OOoO0O, c4857o0o0o0o0.f10935OoO0OoO0);
                if (iM17519OooOoOooOo == 0 || iM17519OooOoOooOo % iM17628o00Ooo00Oo != 0) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AtomParsers", "Audio sample size mismatch. stsd sample size: " + iM17628o00Ooo00Oo + ", stsz sample size: " + iM17519OooOoOooOo);
                    iM17519OooOoOooOo = iM17628o00Ooo00Oo;
                }
            }
            this.f2604oOooOoOooO = iM17519OooOoOooOo == 0 ? -1 : iM17519OooOoOooOo;
            this.f2605oOooooOooo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        }

        @Override // p092OOooOOoo.AbstractC1136oOooooOooo.oOoOoOoO
        public int getFixedSampleSize() {
            return this.f2604oOooOoOooO;
        }

        @Override // p092OOooOOoo.AbstractC1136oOooooOooo.oOoOoOoO
        public int getSampleCount() {
            return this.f2605oOooooOooo;
        }

        @Override // p092OOooOOoo.AbstractC1136oOooooOooo.oOoOoOoO
        public int readNextSampleSize() {
            int i = this.f2604oOooOoOooO;
            return i == -1 ? this.f2603oOoOoOoO.m17519OooOoOooOo() : i;
        }
    }

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$O00ooťO00ooӂť */
    public static final class O00ooO00oo implements oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š */
        public int f2606O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public int f2607oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int f2608oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final C6454Oo0oOOo0oO f2609oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final int f2610oOooooOooo;

        public O00ooO00oo(AbstractC1135oOooOoOooO.oOooooOooo oooooooooo) {
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO = oooooooooo.f2601oOooooOooo;
            this.f2609oOooOoOooO = c6454Oo0oOOo0oO;
            c6454Oo0oOOo0oO.m17528o00O0o00O0(12);
            this.f2608oOoOoOoO = c6454Oo0oOOo0oO.m17519OooOoOooOo() & 255;
            this.f2610oOooooOooo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        }

        @Override // p092OOooOOoo.AbstractC1136oOooooOooo.oOoOoOoO
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // p092OOooOOoo.AbstractC1136oOooooOooo.oOoOoOoO
        public int getSampleCount() {
            return this.f2610oOooooOooo;
        }

        @Override // p092OOooOOoo.AbstractC1136oOooooOooo.oOoOoOoO
        public int readNextSampleSize() {
            int i = this.f2608oOoOoOoO;
            if (i == 8) {
                return this.f2609oOooOoOooO.m17514OoOooOoOoo();
            }
            if (i == 16) {
                return this.f2609oOooOoOooO.m17523OoooOooo();
            }
            int i2 = this.f2607oOOoooOOoo;
            this.f2607oOOoooOOoo = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f2606O000oO000o & 15;
            }
            int iM17514OoOooOoOoo = this.f2609oOooOoOooO.m17514OoOooOoOoo();
            this.f2606O000oO000o = iM17514OoOooOoOoo;
            return (iM17514OoOooOoOoo & 240) >> 4;
        }
    }

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$O0O0oŦO0O0oࢼŦ */
    public static final class O0O0oO0O0o {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int f2611oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f2612oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final long f2613oOooooOooo;

        public O0O0oO0O0o(int i, long j, int i2) {
            this.f2612oOooOoOooO = i;
            this.f2613oOooooOooo = j;
            this.f2611oOoOoOoO = i2;
        }
    }

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$oOOooşoOOooವş */
    public static final class oOOoooOOoo {

        /* renamed from: oOOooşoOOooವş */
        public int f2614oOOoooOOoo = 0;

        /* renamed from: oOoOŞoOoO๓Ş */
        public int f2615oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final C1132O0oOoO0oOo[] f2616oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public C4857o0o0o0o0 f2617oOooooOooo;

        public oOOoooOOoo(int i) {
            this.f2616oOooOoOooO = new C1132O0oOoO0oOo[i];
        }
    }

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş */
    public interface oOoOoOoO {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public static final class C1137oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public final boolean f2618O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final C6454Oo0oOOo0oO f2619O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final C6454Oo0oOOo0oO f2620O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public int f2621O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public int f2622O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş */
        public long f2623oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public int f2624oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f2625oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public int f2626oOooooOooo;

        public C1137oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, C6454Oo0oOOo0oO c6454Oo0oOOo0oO2, boolean z) throws ParserException {
            this.f2620O0O0oO0O0o = c6454Oo0oOOo0oO;
            this.f2619O00ooO00oo = c6454Oo0oOOo0oO2;
            this.f2618O000oO000o = z;
            c6454Oo0oOOo0oO2.m17528o00O0o00O0(12);
            this.f2625oOooOoOooO = c6454Oo0oOOo0oO2.m17519OooOoOooOo();
            c6454Oo0oOOo0oO.m17528o00O0o00O0(12);
            this.f2622O0Oo0O0Oo0 = c6454Oo0oOOo0oO.m17519OooOoOooOo();
            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1, "first_chunk must be 1");
            this.f2626oOooooOooo = -1;
        }

        /* renamed from: oOooOęoOooOၑę */
        public boolean m2058oOooOoOooO() {
            int i = this.f2626oOooooOooo + 1;
            this.f2626oOooooOooo = i;
            if (i == this.f2625oOooOoOooO) {
                return false;
            }
            this.f2623oOOoooOOoo = this.f2618O000oO000o ? this.f2619O00ooO00oo.m17520Oooo0Oooo0() : this.f2619O00ooO00oo.m17517Ooo0OOoo0O();
            if (this.f2626oOooooOooo == this.f2621O0OOoO0OOo) {
                this.f2624oOoOoOoO = this.f2620O0O0oO0O0o.m17519OooOoOooOo();
                this.f2620O0O0oO0O0o.m17530o00Oo00O(4);
                int i2 = this.f2622O0Oo0O0Oo0 - 1;
                this.f2622O0Oo0O0Oo0 = i2;
                this.f2621O0OOoO0OOo = i2 > 0 ? this.f2620O0O0oO0O0o.m17519OooOoOooOo() - 1 : -1;
            }
            return true;
        }
    }

    /* renamed from: OOooȹOOooપȹ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ */
    public static final class C0026oOooooOooo {

        /* renamed from: oOOooşoOOooವş */
        public final long f2627oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final long f2628oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final String f2629oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final byte[] f2630oOooooOooo;

        public C0026oOooooOooo(String str, byte[] bArr, long j, long j2) {
            this.f2629oOooOoOooO = str;
            this.f2630oOooooOooo = bArr;
            this.f2628oOoOoOoO = j;
            this.f2627oOOoooOOoo = j2;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m2025O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() != 1751411826) {
            iM17487O00ooO00oo += 4;
        }
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
    }

    /* JADX WARN: Removed duplicated region for block: B:277:0x016a  */
    /* renamed from: O00ooťO00ooӂť */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2026O00ooO00oo(p232o0ooo0oo.C6454Oo0oOOo0oO r22, int r23, int r24, int r25, int r26, java.lang.String r27, boolean r28, com.google.android.exoplayer2.drm.DrmInitData r29, p092OOooOOoo.AbstractC1136oOooooOooo.oOOoooOOoo r30, int r31) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p092OOooOOoo.AbstractC1136oOooooOooo.m2026O00ooO00oo(o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, OOooȹOOooપȹ.oOoooĚoOoooюĚ$oOOooşoOOooವş, int):void");
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static Pair m2027O0O0oO0O0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2) throws ParserException {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String strM17512OoOO0OoOO0 = null;
        Integer numValueOf = null;
        while (i3 - i < i2) {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(i3);
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (iM17498O0oo0O0oo02 == 1718775137) {
                numValueOf = Integer.valueOf(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
            } else if (iM17498O0oo0O0oo02 == 1935894637) {
                c6454Oo0oOOo0oO.m17530o00Oo00O(4);
                strM17512OoOO0OoOO0 = c6454Oo0oOOo0oO.m17512OoOO0OoOO0(4);
            } else if (iM17498O0oo0O0oo02 == 1935894633) {
                i4 = i3;
                i5 = iM17498O0oo0O0oo0;
            }
            i3 += iM17498O0oo0O0oo0;
        }
        if (!"cenc".equals(strM17512OoOO0OoOO0) && !"cbc1".equals(strM17512OoOO0OoOO0) && !"cens".equals(strM17512OoOO0OoOO0) && !"cbcs".equals(strM17512OoOO0OoOO0)) {
            return null;
        }
        AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(numValueOf != null, "frma atom is mandatory");
        AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(i4 != -1, "schi atom is mandatory");
        C1132O0oOoO0oOo c1132O0oOoO0oOoM2040OOOoOOOo = m2040OOOoOOOo(c6454Oo0oOOo0oO, i4, i5, strM17512OoOO0OoOO0);
        AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(c1132O0oOoO0oOoM2040OOOoOOOo != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (C1132O0oOoO0oOo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(c1132O0oOoO0oOoM2040OOOoOOOo));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static Pair m2028O0OOoO0OOo(AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO) {
        AbstractC1135oOooOoOooO.oOooooOooo ooooooooooM2023O0O0oO0O0o = c0025oOooOoOooO.m2023O0O0oO0O0o(Mp4Box.TYPE_elst);
        if (ooooooooooM2023O0O0oO0O0o == null) {
            return null;
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = ooooooooooM2023O0O0oO0O0o.f2601oOooooOooo;
        c6454Oo0oOOo0oO.m17528o00O0o00O0(8);
        int iM2018oOoOoOoO = AbstractC1135oOooOoOooO.m2018oOoOoOoO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
        int iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        long[] jArr = new long[iM17519OooOoOooOo];
        long[] jArr2 = new long[iM17519OooOoOooOo];
        for (int i = 0; i < iM17519OooOoOooOo; i++) {
            jArr[i] = iM2018oOoOoOoO == 1 ? c6454Oo0oOOo0oO.m17520Oooo0Oooo0() : c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
            jArr2[i] = iM2018oOoOoOoO == 1 ? c6454Oo0oOOo0oO.m17508Oo0oOOo0oO() : c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (c6454Oo0oOOo0oO.m17509OoO0OOoO0O() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static C0026oOooooOooo m2029O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i + 12);
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        m2030O0OooO0Ooo(c6454Oo0oOOo0oO);
        c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        if ((iM17514OoOooOoOoo & 128) != 0) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        }
        if ((iM17514OoOooOoOoo & 64) != 0) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(c6454Oo0oOOo0oO.m17514OoOooOoOoo());
        }
        if ((iM17514OoOooOoOoo & 32) != 0) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(2);
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        m2030O0OooO0Ooo(c6454Oo0oOOo0oO);
        String strM17434oOoOoOoO = OOo0OOo0.m17434oOoOoOoO(c6454Oo0oOOo0oO.m17514OoOooOoOoo());
        if ("audio/mpeg".equals(strM17434oOoOoOoO) || "audio/vnd.dts".equals(strM17434oOoOoOoO) || "audio/vnd.dts.hd".equals(strM17434oOoOoOoO)) {
            return new C0026oOooooOooo(strM17434oOoOoOoO, null, -1L, -1L);
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        long jM17517Ooo0OOoo0O2 = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        int iM2030O0OooO0Ooo = m2030O0OooO0Ooo(c6454Oo0oOOo0oO);
        long j = jM17517Ooo0OOoo0O2;
        byte[] bArr = new byte[iM2030O0OooO0Ooo];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, iM2030O0OooO0Ooo);
        if (j <= 0) {
            j = -1;
        }
        return new C0026oOooooOooo(strM17434oOoOoOoO, bArr, j, jM17517Ooo0OOoo0O > 0 ? jM17517Ooo0OOoo0O : -1L);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static int m2030O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int i = iM17514OoOooOoOoo & 127;
        while ((iM17514OoOooOoOoo & 128) == 128) {
            iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            i = (i << 7) | (iM17514OoOooOoOoo & 127);
        }
        return i;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static int m2031O0o00O0o00(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(16);
        return c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static Metadata m2032O0o0OO0o0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(8);
        ArrayList arrayList = new ArrayList();
        while (c6454Oo0oOOo0oO.m17487O00ooO00oo() < i) {
            Metadata.Entry entryM1960oOoOoOoO = O0OOoO0OOo.m1960oOoOoOoO(c6454Oo0oOOo0oO);
            if (entryM1960oOoOoOoO != null) {
                arrayList.add(entryM1960oOoOoOoO);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static Pair m2033O0o0oO0o0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(8);
        int iM2018oOoOoOoO = AbstractC1135oOooOoOooO.m2018oOoOoOoO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
        c6454Oo0oOOo0oO.m17530o00Oo00O(iM2018oOoOoOoO == 0 ? 8 : 16);
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        c6454Oo0oOOo0oO.m17530o00Oo00O(iM2018oOoOoOoO == 0 ? 4 : 8);
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        return Pair.create(Long.valueOf(jM17517Ooo0OOoo0O), "" + ((char) (((iM17523OoooOooo >> 10) & 31) + 96)) + ((char) (((iM17523OoooOooo >> 5) & 31) + 96)) + ((char) ((iM17523OoooOooo & 31) + 96)));
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static Metadata m2034O0oO0O0oO0(AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO) {
        AbstractC1135oOooOoOooO.oOooooOooo ooooooooooM2023O0O0oO0O0o = c0025oOooOoOooO.m2023O0O0oO0O0o(Mp4Box.TYPE_hdlr);
        AbstractC1135oOooOoOooO.oOooooOooo ooooooooooM2023O0O0oO0O0o2 = c0025oOooOoOooO.m2023O0O0oO0O0o(Mp4Box.TYPE_keys);
        AbstractC1135oOooOoOooO.oOooooOooo ooooooooooM2023O0O0oO0O0o3 = c0025oOooOoOooO.m2023O0O0oO0O0o(Mp4Box.TYPE_ilst);
        if (ooooooooooM2023O0O0oO0O0o == null || ooooooooooM2023O0O0oO0O0o2 == null || ooooooooooM2023O0O0oO0O0o3 == null || m2031O0o00O0o00(ooooooooooM2023O0O0oO0O0o.f2601oOooooOooo) != 1835299937) {
            return null;
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = ooooooooooM2023O0O0oO0O0o2.f2601oOooooOooo;
        c6454Oo0oOOo0oO.m17528o00O0o00O0(12);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        String[] strArr = new String[iM17498O0oo0O0oo0];
        for (int i = 0; i < iM17498O0oo0O0oo0; i++) {
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            c6454Oo0oOOo0oO.m17530o00Oo00O(4);
            strArr[i] = c6454Oo0oOOo0oO.m17512OoOO0OoOO0(iM17498O0oo0O0oo02 - 8);
        }
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO2 = ooooooooooM2023O0O0oO0O0o3.f2601oOooooOooo;
        c6454Oo0oOOo0oO2.m17528o00O0o00O0(8);
        ArrayList arrayList = new ArrayList();
        while (c6454Oo0oOOo0oO2.m17533oOooOoOooO() > 8) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO2.m17487O00ooO00oo();
            int iM17498O0oo0O0oo03 = c6454Oo0oOOo0oO2.m17498O0oo0O0oo0();
            int iM17498O0oo0O0oo04 = c6454Oo0oOOo0oO2.m17498O0oo0O0oo0() - 1;
            if (iM17498O0oo0O0oo04 < 0 || iM17498O0oo0O0oo04 >= iM17498O0oo0O0oo0) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AtomParsers", "Skipped metadata with unknown key index: " + iM17498O0oo0O0oo04);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryM1952O00ooO00oo = O0OOoO0OOo.m1952O00ooO00oo(c6454Oo0oOOo0oO2, iM17487O00ooO00oo + iM17498O0oo0O0oo03, strArr[iM17498O0oo0O0oo04]);
                if (mdtaMetadataEntryM1952O00ooO00oo != null) {
                    arrayList.add(mdtaMetadataEntryM1952O00ooO00oo);
                }
            }
            c6454Oo0oOOo0oO2.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo03);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static void m2035O0oOOO0oOO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, int i3, oOOoooOOoo oooooooooo) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i2 + 16);
        if (i == 1835365492) {
            c6454Oo0oOOo0oO.m17511OoO0OoO0();
            String strM17511OoO0OoO0 = c6454Oo0oOOo0oO.m17511OoO0OoO0();
            if (strM17511OoO0OoO0 != null) {
                oooooooooo.f2617oOooooOooo = new C4857o0o0o0o0.C4858oOooooOooo().m9254o000oo000o(i3).m9266o0OOoo0OOo(strM17511OoO0OoO0).m9242OoOoOOoOoO();
            }
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static long m2036O0oOoO0oOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(8);
        c6454Oo0oOOo0oO.m17530o00Oo00O(AbstractC1135oOooOoOooO.m2018oOoOoOoO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0()) != 0 ? 16 : 8);
        return c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static float m2037O0oo0O0oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i + 8);
        return c6454Oo0oOOo0oO.m17519OooOoOooOo() / c6454Oo0oOOo0oO.m17519OooOoOooOo();
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static Pair m2038O0oooO0ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2) throws ParserException {
        Pair pairM2027O0O0oO0O0o;
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        while (iM17487O00ooO00oo - i < i2) {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(iM17498O0oo0O0oo0 > 0, "childAtomSize must be positive");
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1936289382 && (pairM2027O0O0oO0O0o = m2027O0O0oO0O0o(c6454Oo0oOOo0oO, iM17487O00ooO00oo, iM17498O0oo0O0oo0)) != null) {
                return pairM2027O0O0oO0O0o;
            }
            iM17487O00ooO00oo += iM17498O0oo0O0oo0;
        }
        return null;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static byte[] m2039O0ooO0oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(i3);
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1886547818) {
                return Arrays.copyOfRange(c6454Oo0oOOo0oO.m17486O000oO000o(), i3, iM17498O0oo0O0oo0 + i3);
            }
            i3 += iM17498O0oo0O0oo0;
        }
        return null;
    }

    /* renamed from: OOOoźOOOoօź */
    public static C1132O0oOoO0oOo m2040OOOoOOOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(i5);
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1952804451) {
                int iM2018oOoOoOoO = AbstractC1135oOooOoOooO.m2018oOoOoOoO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
                c6454Oo0oOOo0oO.m17530o00Oo00O(1);
                if (iM2018oOoOoOoO == 0) {
                    c6454Oo0oOOo0oO.m17530o00Oo00O(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    i3 = iM17514OoOooOoOoo & 15;
                    i4 = (iM17514OoOooOoOoo & 240) >> 4;
                }
                boolean z = c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 1;
                int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                byte[] bArr2 = new byte[16];
                c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr2, 0, 16);
                if (z && iM17514OoOooOoOoo2 == 0) {
                    int iM17514OoOooOoOoo3 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    bArr = new byte[iM17514OoOooOoOoo3];
                    c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, iM17514OoOooOoOoo3);
                }
                return new C1132O0oOoO0oOo(z, str, iM17514OoOooOoOoo2, bArr2, i4, i3, bArr);
            }
            i5 += iM17498O0oo0O0oo0;
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static Metadata m2041OOo0OOo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(12);
        while (c6454Oo0oOOo0oO.m17487O00ooO00oo() < i) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1935766900) {
                if (iM17498O0oo0O0oo0 < 14) {
                    return null;
                }
                c6454Oo0oOOo0oO.m17530o00Oo00O(5);
                int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                if (iM17514OoOooOoOoo != 12 && iM17514OoOooOoOoo != 13) {
                    return null;
                }
                float f = iM17514OoOooOoOoo == 12 ? 240.0f : 120.0f;
                c6454Oo0oOOo0oO.m17530o00Oo00O(1);
                return new Metadata(new SmtaMetadataEntry(f, c6454Oo0oOOo0oO.m17514OoOooOoOoo()));
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x027d  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v23, types: [boolean] */
    /* renamed from: OOoOŽOOoOࣗŽ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p092OOooOOoo.O0ooO0oo m2042OOoOOOoO(p092OOooOOoo.C1131O0oOOO0oOO r36, p092OOooOOoo.AbstractC1135oOooOoOooO.C0025oOooOoOooO r37, p140OoOoOoOo.C1320OOoOOOoO r38) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p092OOooOOoo.AbstractC1136oOooooOooo.m2042OOoOOOoO(OOooȹOOooપȹ.O0oOOŲO0oOOࢲŲ, OOooȹOOooપȹ.oOooOęoOooOၑę$oOooOęoOooOၑę, OoOoȮOoOoՏȮ.OOoOŽOOoOࣗŽ):OOooȹOOooપȹ.O0ooŵO0ooॷŵ");
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static oOOoooOOoo m2043Oo00oOo00o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(12);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        oOOoooOOoo oooooooooo = new oOOoooOOoo(iM17498O0oo0O0oo0);
        int i3 = 0;
        while (i3 < iM17498O0oo0O0oo0) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(iM17498O0oo0O0oo02 > 0, "childAtomSize must be positive");
            int iM17498O0oo0O0oo03 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (iM17498O0oo0O0oo03 == 1635148593 || iM17498O0oo0O0oo03 == 1635148595 || iM17498O0oo0O0oo03 == 1701733238 || iM17498O0oo0O0oo03 == 1831958048 || iM17498O0oo0O0oo03 == 1836070006 || iM17498O0oo0O0oo03 == 1752589105 || iM17498O0oo0O0oo03 == 1751479857 || iM17498O0oo0O0oo03 == 1932670515 || iM17498O0oo0O0oo03 == 1211250227 || iM17498O0oo0O0oo03 == 1987063864 || iM17498O0oo0O0oo03 == 1987063865 || iM17498O0oo0O0oo03 == 1635135537 || iM17498O0oo0O0oo03 == 1685479798 || iM17498O0oo0O0oo03 == 1685479729 || iM17498O0oo0O0oo03 == 1685481573 || iM17498O0oo0O0oo03 == 1685481521) {
                oOOoooOOoo oooooooooo2 = oooooooooo;
                int i4 = i3;
                m2048OoO0OOoO0O(c6454Oo0oOOo0oO, iM17498O0oo0O0oo03, iM17487O00ooO00oo, iM17498O0oo0O0oo02, i, i2, drmInitData, oooooooooo2, i4);
                oooooooooo = oooooooooo2;
                i3 = i4;
            } else if (iM17498O0oo0O0oo03 == 1836069985 || iM17498O0oo0O0oo03 == 1701733217 || iM17498O0oo0O0oo03 == 1633889587 || iM17498O0oo0O0oo03 == 1700998451 || iM17498O0oo0O0oo03 == 1633889588 || iM17498O0oo0O0oo03 == 1835823201 || iM17498O0oo0O0oo03 == 1685353315 || iM17498O0oo0O0oo03 == 1685353317 || iM17498O0oo0O0oo03 == 1685353320 || iM17498O0oo0O0oo03 == 1685353324 || iM17498O0oo0O0oo03 == 1685353336 || iM17498O0oo0O0oo03 == 1935764850 || iM17498O0oo0O0oo03 == 1935767394 || iM17498O0oo0O0oo03 == 1819304813 || iM17498O0oo0O0oo03 == 1936684916 || iM17498O0oo0O0oo03 == 1953984371 || iM17498O0oo0O0oo03 == 778924082 || iM17498O0oo0O0oo03 == 778924083 || iM17498O0oo0O0oo03 == 1835557169 || iM17498O0oo0O0oo03 == 1835560241 || iM17498O0oo0O0oo03 == 1634492771 || iM17498O0oo0O0oo03 == 1634492791 || iM17498O0oo0O0oo03 == 1970037111 || iM17498O0oo0O0oo03 == 1332770163 || iM17498O0oo0O0oo03 == 1716281667) {
                oOOoooOOoo oooooooooo3 = oooooooooo;
                m2026O00ooO00oo(c6454Oo0oOOo0oO, iM17498O0oo0O0oo03, iM17487O00ooO00oo, iM17498O0oo0O0oo02, i, str, z, drmInitData, oooooooooo3, i3);
                oooooooooo = oooooooooo3;
            } else if (iM17498O0oo0O0oo03 == 1414810956 || iM17498O0oo0O0oo03 == 1954034535 || iM17498O0oo0O0oo03 == 2004251764 || iM17498O0oo0O0oo03 == 1937010800 || iM17498O0oo0O0oo03 == 1664495672) {
                m2044Oo0OOOo0OO(c6454Oo0oOOo0oO, iM17498O0oo0O0oo03, iM17487O00ooO00oo, iM17498O0oo0O0oo02, i, str, oooooooooo);
            } else if (iM17498O0oo0O0oo03 == 1835365492) {
                m2035O0oOOO0oOO(c6454Oo0oOOo0oO, iM17498O0oo0O0oo03, iM17487O00ooO00oo, i, oooooooooo);
            } else if (iM17498O0oo0O0oo03 == 1667329389) {
                oooooooooo.f2617oOooooOooo = new C4857o0o0o0o0.C4858oOooooOooo().m9254o000oo000o(i).m9266o0OOoo0OOo("application/x-camera-motion").m9242OoOoOOoOoO();
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo02);
            i3++;
        }
        return oooooooooo;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static void m2044Oo0OOOo0OO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, int i3, int i4, String str, oOOoooOOoo oooooooooo) {
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i2 + 16);
        String str2 = "application/ttml+xml";
        Oo00oOo00o oo00oOo00oM10883OOOoOOOo = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = i3 - 16;
                byte[] bArr = new byte[i5];
                c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i5);
                oo00oOo00oM10883OOOoOOOo = Oo00oOo00o.m10883OOOoOOOo(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else {
                if (i != 1664495672) {
                    throw new IllegalStateException();
                }
                oooooooooo.f2614oOOoooOOoo = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        oooooooooo.f2617oOooooOooo = new C4857o0o0o0o0.C4858oOooooOooo().m9254o000oo000o(i4).m9266o0OOoo0OOo(str2).m9258o00Ooo00Oo(str).m9270o0Oooo0Ooo(j).m9259o00Oo00O(oo00oOo00oM10883OOOoOOOo).m9242OoOoOOoOoO();
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static O0O0oO0O0o m2045Oo0OoOo0Oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        long j;
        c6454Oo0oOOo0oO.m17528o00O0o00O0(8);
        int iM2018oOoOoOoO = AbstractC1135oOooOoOooO.m2018oOoOoOoO(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
        c6454Oo0oOOo0oO.m17530o00Oo00O(iM2018oOoOoOoO == 0 ? 8 : 16);
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int i = iM2018oOoOoOoO == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i3 >= i) {
                c6454Oo0oOOo0oO.m17530o00Oo00O(i);
                break;
            }
            if (c6454Oo0oOOo0oO.m17486O000oO000o()[iM17487O00ooO00oo + i3] != -1) {
                long jM17517Ooo0OOoo0O = iM2018oOoOoOoO == 0 ? c6454Oo0oOOo0oO.m17517Ooo0OOoo0O() : c6454Oo0oOOo0oO.m17520Oooo0Oooo0();
                if (jM17517Ooo0OOoo0O != 0) {
                    j = jM17517Ooo0OOoo0O;
                }
            } else {
                i3++;
            }
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O(16);
        int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo03 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int iM17498O0oo0O0oo04 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo05 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (iM17498O0oo0O0oo02 == 0 && iM17498O0oo0O0oo03 == 65536 && iM17498O0oo0O0oo04 == -65536 && iM17498O0oo0O0oo05 == 0) {
            i2 = 90;
        } else if (iM17498O0oo0O0oo02 == 0 && iM17498O0oo0O0oo03 == -65536 && iM17498O0oo0O0oo04 == 65536 && iM17498O0oo0O0oo05 == 0) {
            i2 = 270;
        } else if (iM17498O0oo0O0oo02 == -65536 && iM17498O0oo0O0oo03 == 0 && iM17498O0oo0O0oo04 == 0 && iM17498O0oo0O0oo05 == -65536) {
            i2 = 180;
        }
        return new O0O0oO0O0o(iM17498O0oo0O0oo0, j, i2);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static C1131O0oOOO0oOO m2046Oo0o0Oo0o0(AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO, AbstractC1135oOooOoOooO.oOooooOooo oooooooooo, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooOM2022O00ooO00oo;
        Pair pairM2028O0OOoO0OOo;
        AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO2 = (AbstractC1135oOooOoOooO.C0025oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO.m2022O00ooO00oo(Mp4Box.TYPE_mdia));
        int iM2051oOOoooOOoo = m2051oOOoooOOoo(m2031O0o00O0o00(((AbstractC1135oOooOoOooO.oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO2.m2023O0O0oO0O0o(Mp4Box.TYPE_hdlr))).f2601oOooooOooo));
        if (iM2051oOOoooOOoo == -1) {
            return null;
        }
        O0O0oO0O0o o0O0oO0O0oM2045Oo0OoOo0Oo = m2045Oo0OoOo0Oo(((AbstractC1135oOooOoOooO.oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO.m2023O0O0oO0O0o(Mp4Box.TYPE_tkhd))).f2601oOooooOooo);
        long j2 = j == -9223372036854775807L ? o0O0oO0O0oM2045Oo0OoOo0Oo.f2613oOooooOooo : j;
        long jM2036O0oOoO0oOo = m2036O0oOoO0oOo(oooooooooo.f2601oOooooOooo);
        long jM17657oO0o0oO0o0 = j2 != -9223372036854775807L ? AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(j2, 1000000L, jM2036O0oOoO0oOo) : -9223372036854775807L;
        AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO3 = (AbstractC1135oOooOoOooO.C0025oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(((AbstractC1135oOooOoOooO.C0025oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO2.m2022O00ooO00oo(Mp4Box.TYPE_minf))).m2022O00ooO00oo(Mp4Box.TYPE_stbl));
        Pair pairM2033O0o0oO0o0o = m2033O0o0oO0o0o(((AbstractC1135oOooOoOooO.oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO2.m2023O0O0oO0O0o(Mp4Box.TYPE_mdhd))).f2601oOooooOooo);
        AbstractC1135oOooOoOooO.oOooooOooo ooooooooooM2023O0O0oO0O0o = c0025oOooOoOooO3.m2023O0O0oO0O0o(Mp4Box.TYPE_stsd);
        if (ooooooooooM2023O0O0oO0O0o == null) {
            throw ParserException.m8356oOooOoOooO("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        oOOoooOOoo ooooooooooM2043Oo00oOo00o = m2043Oo00oOo00o(ooooooooooM2023O0O0oO0O0o.f2601oOooooOooo, o0O0oO0O0oM2045Oo0OoOo0Oo.f2612oOooOoOooO, o0O0oO0O0oM2045Oo0OoOo0Oo.f2611oOoOoOoO, (String) pairM2033O0o0oO0o0o.second, drmInitData, z2);
        if (z || (c0025oOooOoOooOM2022O00ooO00oo = c0025oOooOoOooO.m2022O00ooO00oo(Mp4Box.TYPE_edts)) == null || (pairM2028O0OOoO0OOo = m2028O0OOoO0OOo(c0025oOooOoOooOM2022O00ooO00oo)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM2028O0OOoO0OOo.first;
            jArr2 = (long[]) pairM2028O0OOoO0OOo.second;
            jArr = jArr3;
        }
        if (ooooooooooM2043Oo00oOo00o.f2617oOooooOooo == null) {
            return null;
        }
        return new C1131O0oOOO0oOO(o0O0oO0O0oM2045Oo0OoOo0Oo.f2612oOooOoOooO, iM2051oOOoooOOoo, ((Long) pairM2033O0o0oO0o0o.first).longValue(), jM2036O0oOoO0oOo, jM17657oO0o0oO0o0, ooooooooooM2043Oo00oOo00o.f2617oOooooOooo, ooooooooooM2043Oo00oOo00o.f2614oOOoooOOoo, ooooooooooM2043Oo00oOo00o.f2616oOooOoOooO, ooooooooooM2043Oo00oOo00o.f2615oOoOoOoO, jArr, jArr2);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static List m2047Oo0oOOo0oO(AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO, C1320OOoOOOoO c1320OOoOOOoO, long j, DrmInitData drmInitData, boolean z, boolean z2, com.google.common.base.O0O0oO0O0o o0O0oO0O0o) {
        C1131O0oOOO0oOO c1131O0oOOO0oOO;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c0025oOooOoOooO.f2598oOOoooOOoo.size(); i++) {
            AbstractC1135oOooOoOooO.C0025oOooOoOooO c0025oOooOoOooO2 = (AbstractC1135oOooOoOooO.C0025oOooOoOooO) c0025oOooOoOooO.f2598oOOoooOOoo.get(i);
            if (c0025oOooOoOooO2.f2597oOooOoOooO == 1953653099 && (c1131O0oOOO0oOO = (C1131O0oOOO0oOO) o0O0oO0O0o.apply(m2046Oo0o0Oo0o0(c0025oOooOoOooO2, (AbstractC1135oOooOoOooO.oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO.m2023O0O0oO0O0o(Mp4Box.TYPE_mvhd)), j, drmInitData, z, z2))) != null) {
                arrayList.add(m2042OOoOOOoO(c1131O0oOOO0oOO, (AbstractC1135oOooOoOooO.C0025oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(((AbstractC1135oOooOoOooO.C0025oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(((AbstractC1135oOooOoOooO.C0025oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(c0025oOooOoOooO2.m2022O00ooO00oo(Mp4Box.TYPE_mdia))).m2022O00ooO00oo(Mp4Box.TYPE_minf))).m2022O00ooO00oo(Mp4Box.TYPE_stbl)), c1320OOoOOOoO));
            }
        }
        return arrayList;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static void m2048OoO0OOoO0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, oOOoooOOoo oooooooooo, int i6) throws ParserException {
        DrmInitData drmInitData2;
        int i7;
        int i8;
        String str;
        float f;
        List list;
        int i9;
        int i10;
        int i11;
        String str2;
        int i12 = i2;
        int i13 = i3;
        DrmInitData drmInitDataM8651oOoOoOoO = drmInitData;
        oOOoooOOoo oooooooooo2 = oooooooooo;
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i12 + 16);
        c6454Oo0oOOo0oO.m17530o00Oo00O(16);
        int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        int iM17523OoooOooo2 = c6454Oo0oOOo0oO.m17523OoooOooo();
        c6454Oo0oOOo0oO.m17530o00Oo00O(50);
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair pairM2038O0oooO0ooo = m2038O0oooO0ooo(c6454Oo0oOOo0oO, i12, i13);
            if (pairM2038O0oooO0ooo != null) {
                iIntValue = ((Integer) pairM2038O0oooO0ooo.first).intValue();
                drmInitDataM8651oOoOoOoO = drmInitDataM8651oOoOoOoO == null ? null : drmInitDataM8651oOoOoOoO.m8651oOoOoOoO(((C1132O0oOoO0oOo) pairM2038O0oooO0ooo.second).f2560oOooooOooo);
                oooooooooo2.f2616oOooOoOooO[i6] = (C1132O0oOoO0oOo) pairM2038O0oooO0ooo.second;
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        }
        String str3 = "video/3gpp";
        String str4 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
        float fM2037O0oo0O0oo0 = 1.0f;
        String str5 = null;
        List listM10883OOOoOOOo = null;
        byte[] bArrM2039O0ooO0oo = null;
        int i14 = -1;
        int iM16285oOooooOooo = -1;
        int i15 = -1;
        int iM16283oOoOoOoO = -1;
        ByteBuffer byteBufferM2053oOooOoOooO = null;
        C0026oOooooOooo c0026oOooooOoooM2029O0Oo0O0Oo0 = null;
        boolean z = false;
        while (iM17487O00ooO00oo - i12 < i13) {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            int iM17487O00ooO00oo2 = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (iM17498O0oo0O0oo0 == 0 && c6454Oo0oOOo0oO.m17487O00ooO00oo() - i2 == i13) {
                break;
            }
            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(iM17498O0oo0O0oo0 > 0, "childAtomSize must be positive");
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (iM17498O0oo0O0oo02 == 1635148611) {
                AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(str4 == null, null);
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo2 + 8);
                C6182oOooOoOooO c6182oOooOoOooOM16287oOooooOooo = C6182oOooOoOooO.m16287oOooooOooo(c6454Oo0oOOo0oO);
                listM10883OOOoOOOo = c6182oOooOoOooOM16287oOooooOooo.f16380oOooOoOooO;
                oooooooooo2.f2615oOoOoOoO = c6182oOooOoOooOM16287oOooooOooo.f16381oOooooOooo;
                if (!z) {
                    fM2037O0oo0O0oo0 = c6182oOooOoOooOM16287oOooooOooo.f16376O000oO000o;
                }
                str5 = c6182oOooOoOooOM16287oOooooOooo.f16377O00ooO00oo;
                str4 = "video/avc";
                drmInitData2 = drmInitDataM8651oOoOoOoO;
                i7 = iM17487O00ooO00oo;
            } else {
                if (iM17498O0oo0O0oo02 == 1752589123) {
                    AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(str4 == null, null);
                    c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo2 + 8);
                    p184o00Oo00O.O00ooO00oo o00ooO00ooM16183oOooOoOooO = p184o00Oo00O.O00ooO00oo.m16183oOooOoOooO(c6454Oo0oOOo0oO);
                    listM10883OOOoOOOo = o00ooO00ooM16183oOooOoOooO.f16251oOooOoOooO;
                    oooooooooo2.f2615oOoOoOoO = o00ooO00ooM16183oOooOoOooO.f16252oOooooOooo;
                    if (!z) {
                        fM2037O0oo0O0oo0 = o00ooO00ooM16183oOooOoOooO.f16244O000oO000o;
                    }
                    str5 = o00ooO00ooM16183oOooOoOooO.f16248O0Oo0O0Oo0;
                    int i16 = o00ooO00ooM16183oOooOoOooO.f16245O00ooO00oo;
                    int i17 = o00ooO00ooM16183oOooOoOooO.f16246O0O0oO0O0o;
                    iM16283oOoOoOoO = o00ooO00ooM16183oOooOoOooO.f16247O0OOoO0OOo;
                    iM16285oOooooOooo = i16;
                    drmInitData2 = drmInitDataM8651oOoOoOoO;
                    i7 = iM17487O00ooO00oo;
                    i15 = i17;
                    i8 = iIntValue;
                    str = str3;
                    str4 = "video/hevc";
                } else {
                    if (iM17498O0oo0O0oo02 == 1685480259 || iM17498O0oo0O0oo02 == 1685485123) {
                        drmInitData2 = drmInitDataM8651oOoOoOoO;
                        i7 = iM17487O00ooO00oo;
                        i8 = iIntValue;
                        str = str3;
                        f = fM2037O0oo0O0oo0;
                        list = listM10883OOOoOOOo;
                        i9 = iM16285oOooooOooo;
                        i10 = i15;
                        i11 = iM16283oOoOoOoO;
                        p184o00Oo00O.oOOoooOOoo ooooooooooM16282oOooOoOooO = p184o00Oo00O.oOOoooOOoo.m16282oOooOoOooO(c6454Oo0oOOo0oO);
                        if (ooooooooooM16282oOooOoOooO != null) {
                            str5 = ooooooooooM16282oOooOoOooO.f16362oOoOoOoO;
                            str4 = MimeTypes.VIDEO_DOLBY_VISION;
                        }
                    } else {
                        i7 = iM17487O00ooO00oo;
                        if (iM17498O0oo0O0oo02 == 1987076931) {
                            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(str4 == null, null);
                            str2 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo2 + 12);
                            c6454Oo0oOOo0oO.m17530o00Oo00O(2);
                            boolean z2 = (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 1) != 0;
                            int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                            int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                            iM16285oOooooOooo = C6181oOoOoOoO.m16285oOooooOooo(iM17514OoOooOoOoo);
                            i15 = z2 ? 1 : 2;
                            iM16283oOoOoOoO = C6181oOoOoOoO.m16283oOoOoOoO(iM17514OoOooOoOoo2);
                        } else if (iM17498O0oo0O0oo02 == 1635135811) {
                            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(str4 == null, null);
                            str2 = "video/av01";
                        } else if (iM17498O0oo0O0oo02 == 1668050025) {
                            if (byteBufferM2053oOooOoOooO == null) {
                                byteBufferM2053oOooOoOooO = m2053oOooOoOooO();
                            }
                            ByteBuffer byteBuffer = byteBufferM2053oOooOoOooO;
                            byteBuffer.position(21);
                            byteBuffer.putShort(c6454Oo0oOOo0oO.m17509OoO0OOoO0O());
                            byteBuffer.putShort(c6454Oo0oOOo0oO.m17509OoO0OOoO0O());
                            byteBufferM2053oOooOoOooO = byteBuffer;
                            drmInitData2 = drmInitDataM8651oOoOoOoO;
                        } else if (iM17498O0oo0O0oo02 == 1835295606) {
                            if (byteBufferM2053oOooOoOooO == null) {
                                byteBufferM2053oOooOoOooO = m2053oOooOoOooO();
                            }
                            ByteBuffer byteBuffer2 = byteBufferM2053oOooOoOooO;
                            short sM17509OoO0OOoO0O = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            short sM17509OoO0OOoO0O2 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            short sM17509OoO0OOoO0O3 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            i8 = iIntValue;
                            short sM17509OoO0OOoO0O4 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            str = str3;
                            short sM17509OoO0OOoO0O5 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            short sM17509OoO0OOoO0O6 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            drmInitData2 = drmInitDataM8651oOoOoOoO;
                            short sM17509OoO0OOoO0O7 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            List list2 = listM10883OOOoOOOo;
                            short sM17509OoO0OOoO0O8 = c6454Oo0oOOo0oO.m17509OoO0OOoO0O();
                            long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
                            long jM17517Ooo0OOoo0O2 = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
                            byteBuffer2.position(1);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O5);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O6);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O2);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O3);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O4);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O7);
                            byteBuffer2.putShort(sM17509OoO0OOoO0O8);
                            byteBuffer2.putShort((short) (jM17517Ooo0OOoo0O / 10000));
                            byteBuffer2.putShort((short) (jM17517Ooo0OOoo0O2 / 10000));
                            byteBufferM2053oOooOoOooO = byteBuffer2;
                            listM10883OOOoOOOo = list2;
                            fM2037O0oo0O0oo0 = fM2037O0oo0O0oo0;
                        } else {
                            drmInitData2 = drmInitDataM8651oOoOoOoO;
                            i8 = iIntValue;
                            str = str3;
                            f = fM2037O0oo0O0oo0;
                            list = listM10883OOOoOOOo;
                            if (iM17498O0oo0O0oo02 == 1681012275) {
                                AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(str4 == null, null);
                                str4 = str;
                            } else if (iM17498O0oo0O0oo02 == 1702061171) {
                                AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(str4 == null, null);
                                c0026oOooooOoooM2029O0Oo0O0Oo0 = m2029O0Oo0O0Oo0(c6454Oo0oOOo0oO, iM17487O00ooO00oo2);
                                String str6 = c0026oOooooOoooM2029O0Oo0O0Oo0.f2629oOooOoOooO;
                                byte[] bArr = c0026oOooooOoooM2029O0Oo0O0Oo0.f2630oOooooOooo;
                                listM10883OOOoOOOo = bArr != null ? Oo00oOo00o.m10883OOOoOOOo(bArr) : list;
                                str4 = str6;
                                fM2037O0oo0O0oo0 = f;
                                iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
                                i12 = i2;
                                i13 = i3;
                                oooooooooo2 = oooooooooo;
                                iIntValue = i8;
                                str3 = str;
                                drmInitDataM8651oOoOoOoO = drmInitData2;
                            } else if (iM17498O0oo0O0oo02 == 1885434736) {
                                fM2037O0oo0O0oo0 = m2037O0oo0O0oo0(c6454Oo0oOOo0oO, iM17487O00ooO00oo2);
                                listM10883OOOoOOOo = list;
                                z = true;
                                iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
                                i12 = i2;
                                i13 = i3;
                                oooooooooo2 = oooooooooo;
                                iIntValue = i8;
                                str3 = str;
                                drmInitDataM8651oOoOoOoO = drmInitData2;
                            } else if (iM17498O0oo0O0oo02 == 1937126244) {
                                bArrM2039O0ooO0oo = m2039O0ooO0oo(c6454Oo0oOOo0oO, iM17487O00ooO00oo2, iM17498O0oo0O0oo0);
                            } else if (iM17498O0oo0O0oo02 == 1936995172) {
                                int iM17514OoOooOoOoo3 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                                c6454Oo0oOOo0oO.m17530o00Oo00O(3);
                                if (iM17514OoOooOoOoo3 == 0) {
                                    int iM17514OoOooOoOoo4 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                                    if (iM17514OoOooOoOoo4 == 0) {
                                        i14 = 0;
                                    } else if (iM17514OoOooOoOoo4 == 1) {
                                        i14 = 1;
                                    } else if (iM17514OoOooOoOoo4 == 2) {
                                        i14 = 2;
                                    } else if (iM17514OoOooOoOoo4 == 3) {
                                        i14 = 3;
                                    }
                                }
                            } else {
                                i9 = iM16285oOooooOooo;
                                if (iM17498O0oo0O0oo02 == 1668246642) {
                                    i10 = i15;
                                    if (i9 == -1) {
                                        i11 = iM16283oOoOoOoO;
                                        if (i10 == -1 && i11 == -1) {
                                            int iM17498O0oo0O0oo03 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
                                            if (iM17498O0oo0O0oo03 == 1852009592 || iM17498O0oo0O0oo03 == 1852009571) {
                                                int iM17523OoooOooo3 = c6454Oo0oOOo0oO.m17523OoooOooo();
                                                int iM17523OoooOooo4 = c6454Oo0oOOo0oO.m17523OoooOooo();
                                                c6454Oo0oOOo0oO.m17530o00Oo00O(2);
                                                boolean z3 = iM17498O0oo0O0oo0 == 19 && (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 128) != 0;
                                                iM16285oOooooOooo = C6181oOoOoOoO.m16285oOooooOooo(iM17523OoooOooo3);
                                                i15 = z3 ? 1 : 2;
                                                iM16283oOoOoOoO = C6181oOoOoOoO.m16283oOoOoOoO(iM17523OoooOooo4);
                                            } else {
                                                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("AtomParsers", "Unsupported color type: " + AbstractC1135oOooOoOooO.m2019oOooOoOooO(iM17498O0oo0O0oo03));
                                            }
                                        }
                                        iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
                                        i12 = i2;
                                        i13 = i3;
                                        oooooooooo2 = oooooooooo;
                                        iIntValue = i8;
                                        str3 = str;
                                        drmInitDataM8651oOoOoOoO = drmInitData2;
                                    }
                                } else {
                                    i10 = i15;
                                }
                                i11 = iM16283oOoOoOoO;
                            }
                            listM10883OOOoOOOo = list;
                            fM2037O0oo0O0oo0 = f;
                            iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
                            i12 = i2;
                            i13 = i3;
                            oooooooooo2 = oooooooooo;
                            iIntValue = i8;
                            str3 = str;
                            drmInitDataM8651oOoOoOoO = drmInitData2;
                        }
                        str4 = str2;
                        drmInitData2 = drmInitDataM8651oOoOoOoO;
                    }
                    i15 = i10;
                    iM16283oOoOoOoO = i11;
                    iM16285oOooooOooo = i9;
                    listM10883OOOoOOOo = list;
                    fM2037O0oo0O0oo0 = f;
                    iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
                    i12 = i2;
                    i13 = i3;
                    oooooooooo2 = oooooooooo;
                    iIntValue = i8;
                    str3 = str;
                    drmInitDataM8651oOoOoOoO = drmInitData2;
                }
                iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
                i12 = i2;
                i13 = i3;
                oooooooooo2 = oooooooooo;
                iIntValue = i8;
                str3 = str;
                drmInitDataM8651oOoOoOoO = drmInitData2;
            }
            i8 = iIntValue;
            str = str3;
            iM17487O00ooO00oo = i7 + iM17498O0oo0O0oo0;
            i12 = i2;
            i13 = i3;
            oooooooooo2 = oooooooooo;
            iIntValue = i8;
            str3 = str;
            drmInitDataM8651oOoOoOoO = drmInitData2;
        }
        DrmInitData drmInitData3 = drmInitDataM8651oOoOoOoO;
        float f2 = fM2037O0oo0O0oo0;
        List list3 = listM10883OOOoOOOo;
        int i18 = iM16285oOooooOooo;
        int i19 = i15;
        int i20 = iM16283oOoOoOoO;
        if (str4 == null) {
            return;
        }
        C4857o0o0o0o0.C4858oOooooOooo c4858oOooooOoooM9250OooooOoooo = new C4857o0o0o0o0.C4858oOooooOooo().m9254o000oo000o(i4).m9266o0OOoo0OOo(str4).m9246Ooo0oOoo0o(str5).m9273o0o0Oo0o0O(iM17523OoooOooo).m9253o000Oo000O(iM17523OoooOooo2).m9263o0O0oo0O0o(f2).m9265o0OOOo0OOO(i5).m9264o0OO0o0OO0(bArrM2039O0ooO0oo).m9269o0OoOo0OoO(i14).m9259o00Oo00O(list3).m9250OooooOoooo(drmInitData3);
        if (i18 != -1 || i19 != -1 || i20 != -1 || byteBufferM2053oOooOoOooO != null) {
            c4858oOooooOoooM9250OooooOoooo.m9247OooOoOooOo(new C6181oOoOoOoO(i18, i19, i20, byteBufferM2053oOooOoOooO != null ? byteBufferM2053oOooOoOooO.array() : null));
        }
        if (c0026oOooooOoooM2029O0Oo0O0Oo0 != null) {
            c4858oOooooOoooM9250OooooOoooo.m9244Ooo00Ooo00(com.google.common.primitives.O00ooO00oo.m11175O0o0OO0o0O(c0026oOooooOoooM2029O0Oo0O0Oo0.f2628oOoOoOoO)).m9262o0O0Oo0O0O(com.google.common.primitives.O00ooO00oo.m11175O0o0OO0o0O(c0026oOooooOoooM2029O0Oo0O0Oo0.f2627oOOoooOOoo));
        }
        oooooooooo.f2617oOooooOooo = c4858oOooooOoooM9250OooooOoooo.m9242OoOoOOoOoO();
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static Metadata m2049OoO0oOoO0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(8);
        m2025O000oO000o(c6454Oo0oOOo0oO);
        while (c6454Oo0oOOo0oO.m17487O00ooO00oo() < i) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1768715124) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                return m2032O0o0OO0o0O(c6454Oo0oOOo0oO, iM17487O00ooO00oo + iM17498O0oo0O0oo0);
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo0);
        }
        return null;
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static Pair m2050OoO0OoO0(AbstractC1135oOooOoOooO.oOooooOooo oooooooooo) {
        C6454Oo0oOOo0oO c6454Oo0oOOo0oO = oooooooooo.f2601oOooooOooo;
        c6454Oo0oOOo0oO.m17528o00O0o00O0(8);
        Metadata metadataM2049OoO0oOoO0o = null;
        Metadata metadataM2041OOo0OOo0 = null;
        while (c6454Oo0oOOo0oO.m17533oOooOoOooO() >= 8) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (iM17498O0oo0O0oo02 == 1835365473) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                metadataM2049OoO0oOoO0o = m2049OoO0oOoO0o(c6454Oo0oOOo0oO, iM17487O00ooO00oo + iM17498O0oo0O0oo0);
            } else if (iM17498O0oo0O0oo02 == 1936553057) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                metadataM2041OOo0OOo0 = m2041OOo0OOo0(c6454Oo0oOOo0oO, iM17487O00ooO00oo + iM17498O0oo0O0oo0);
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo0);
        }
        return Pair.create(metadataM2049OoO0oOoO0o, metadataM2041OOo0OOo0);
    }

    /* renamed from: oOOooşoOOooವş */
    public static int m2051oOOoooOOoo(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m2052oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, int i2, int i3) throws ParserException {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(iM17487O00ooO00oo >= i2, null);
        while (iM17487O00ooO00oo - i2 < i3) {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            AbstractC1315O0oO0O0oO0.m3396oOooOoOooO(iM17498O0oo0O0oo0 > 0, "childAtomSize must be positive");
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == i) {
                return iM17487O00ooO00oo;
            }
            iM17487O00ooO00oo += iM17498O0oo0O0oo0;
        }
        return -1;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static ByteBuffer m2053oOooOoOooO() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean m2054oOooooOooo(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(4, 0, length)] && jArr[AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }
}
