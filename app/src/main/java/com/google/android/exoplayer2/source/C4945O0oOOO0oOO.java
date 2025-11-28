package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.C4946O0oOoO0oOo;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p039O0ooOO0ooO.oOoOoOoO;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p211o0Ooo0Oo.C6375oOooOoOooO;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p211o0Ooo0Oo.O00ooO00oo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: com.google.android.exoplayer2.source.O0oOOŲO0oOOࢲŲ */
/* loaded from: classes4.dex */
public class C4945O0oOOO0oOO {

    /* renamed from: O000oŠO000o͗Š */
    public oOooOoOooO f11713O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public oOooOoOooO f11714O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public long f11715O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public oOooOoOooO f11716oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6454Oo0oOOo0oO f11717oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final InterfaceC6376oOooooOooo f11718oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final int f11719oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.source.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę */
    public static final class oOooOoOooO implements InterfaceC6376oOooooOooo.oOooOoOooO {

        /* renamed from: oOOooşoOOooವş */
        public oOooOoOooO f11720oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public C6375oOooOoOooO f11721oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public long f11722oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public long f11723oOooooOooo;

        public oOooOoOooO(long j, int i) {
            m9923oOoOoOoO(j, i);
        }

        @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo.oOooOoOooO
        public C6375oOooOoOooO getAllocation() {
            return (C6375oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11721oOoOoOoO);
        }

        @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo.oOooOoOooO
        public InterfaceC6376oOooooOooo.oOooOoOooO next() {
            oOooOoOooO oooooooooo = this.f11720oOOoooOOoo;
            if (oooooooooo == null || oooooooooo.f11721oOoOoOoO == null) {
                return null;
            }
            return oooooooooo;
        }

        /* renamed from: oOOooşoOOooವş */
        public int m9922oOOoooOOoo(long j) {
            return ((int) (j - this.f11722oOooOoOooO)) + this.f11721oOoOoOoO.f17245oOooooOooo;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public void m9923oOoOoOoO(long j, int i) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11721oOoOoOoO == null);
            this.f11722oOooOoOooO = j;
            this.f11723oOooooOooo = j + i;
        }

        /* renamed from: oOooOęoOooOၑę */
        public oOooOoOooO m9924oOooOoOooO() {
            this.f11721oOoOoOoO = null;
            oOooOoOooO oooooooooo = this.f11720oOOoooOOoo;
            this.f11720oOOoooOOoo = null;
            return oooooooooo;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public void m9925oOooooOooo(C6375oOooOoOooO c6375oOooOoOooO, oOooOoOooO oooooooooo) {
            this.f11721oOoOoOoO = c6375oOooOoOooO;
            this.f11720oOOoooOOoo = oooooooooo;
        }
    }

    public C4945O0oOOO0oOO(InterfaceC6376oOooooOooo interfaceC6376oOooooOooo) {
        this.f11718oOooOoOooO = interfaceC6376oOooooOooo;
        int individualAllocationLength = interfaceC6376oOooooOooo.getIndividualAllocationLength();
        this.f11719oOooooOooo = individualAllocationLength;
        this.f11717oOoOoOoO = new C6454Oo0oOOo0oO(32);
        oOooOoOooO oooooooooo = new oOooOoOooO(0L, individualAllocationLength);
        this.f11716oOOoooOOoo = oooooooooo;
        this.f11713O000oO000o = oooooooooo;
        this.f11714O00ooO00oo = oooooooooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static oOooOoOooO m9906O0OOoO0OOo(oOooOoOooO oooooooooo, long j, ByteBuffer byteBuffer, int i) {
        oOooOoOooO ooooooooooM9910oOoOoOoO = m9910oOoOoOoO(oooooooooo, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (ooooooooooM9910oOoOoOoO.f11723oOooooOooo - j));
            byteBuffer.put(ooooooooooM9910oOoOoOoO.f11721oOoOoOoO.f17244oOooOoOooO, ooooooooooM9910oOoOoOoO.m9922oOOoooOOoo(j), iMin);
            i -= iMin;
            j += iMin;
            if (j == ooooooooooM9910oOoOoOoO.f11723oOooooOooo) {
                ooooooooooM9910oOoOoOoO = ooooooooooM9910oOoOoOoO.f11720oOOoooOOoo;
            }
        }
        return ooooooooooM9910oOoOoOoO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static oOooOoOooO m9907O0Oo0O0Oo0(oOooOoOooO oooooooooo, long j, byte[] bArr, int i) {
        oOooOoOooO ooooooooooM9910oOoOoOoO = m9910oOoOoOoO(oooooooooo, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (ooooooooooM9910oOoOoOoO.f11723oOooooOooo - j));
            System.arraycopy(ooooooooooM9910oOoOoOoO.f11721oOoOoOoO.f17244oOooOoOooO, ooooooooooM9910oOoOoOoO.m9922oOOoooOOoo(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += iMin;
            if (j == ooooooooooM9910oOoOoOoO.f11723oOooooOooo) {
                ooooooooooM9910oOoOoOoO = ooooooooooM9910oOoOoOoO.f11720oOOoooOOoo;
            }
        }
        return ooooooooooM9910oOoOoOoO;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static oOooOoOooO m9908O0OooO0Ooo(oOooOoOooO oooooooooo, DecoderInputBuffer decoderInputBuffer, C4946O0oOoO0oOo.C4948oOooooOooo c4948oOooooOooo, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        long j = c4948oOooooOooo.f11761oOooooOooo;
        int iM17523OoooOooo = 1;
        c6454Oo0oOOo0oO.m17524o0000o0000(1);
        oOooOoOooO ooooooooooM9907O0Oo0O0Oo0 = m9907O0Oo0O0Oo0(oooooooooo, j, c6454Oo0oOOo0oO.m17486O000oO000o(), 1);
        long j2 = j + 1;
        byte b = c6454Oo0oOOo0oO.m17486O000oO000o()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        oOoOoOoO oooooooo = decoderInputBuffer.f10332O000oO000o;
        byte[] bArr = oooooooo.f1021oOooOoOooO;
        if (bArr == null) {
            oooooooo.f1021oOooOoOooO = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        oOooOoOooO ooooooooooM9907O0Oo0O0Oo02 = m9907O0Oo0O0Oo0(ooooooooooM9907O0Oo0O0Oo0, j2, oooooooo.f1021oOooOoOooO, i);
        long j3 = j2 + i;
        if (z) {
            c6454Oo0oOOo0oO.m17524o0000o0000(2);
            ooooooooooM9907O0Oo0O0Oo02 = m9907O0Oo0O0Oo0(ooooooooooM9907O0Oo0O0Oo02, j3, c6454Oo0oOOo0oO.m17486O000oO000o(), 2);
            j3 += 2;
            iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
        }
        int i2 = iM17523OoooOooo;
        int[] iArr = oooooooo.f1019oOOoooOOoo;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = oooooooo.f1013O000oO000o;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            c6454Oo0oOOo0oO.m17524o0000o0000(i3);
            ooooooooooM9907O0Oo0O0Oo02 = m9907O0Oo0O0Oo0(ooooooooooM9907O0Oo0O0Oo02, j3, c6454Oo0oOOo0oO.m17486O000oO000o(), i3);
            j3 += i3;
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = c6454Oo0oOOo0oO.m17523OoooOooo();
                iArr4[i4] = c6454Oo0oOOo0oO.m17519OooOoOooOo();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = c4948oOooooOooo.f11760oOooOoOooO - ((int) (j3 - c4948oOooooOooo.f11761oOooooOooo));
        }
        InterfaceC1325OoO0OoO0.oOooOoOooO oooooooooo2 = (InterfaceC1325OoO0OoO0.oOooOoOooO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(c4948oOooooOooo.f11759oOoOoOoO);
        oooooooo.m806oOoOoOoO(i2, iArr2, iArr4, oooooooooo2.f4117oOooooOooo, oooooooo.f1021oOooOoOooO, oooooooooo2.f4116oOooOoOooO, oooooooooo2.f4115oOoOoOoO, oooooooooo2.f4114oOOoooOOoo);
        long j4 = c4948oOooooOooo.f11761oOooooOooo;
        int i5 = (int) (j3 - j4);
        c4948oOooooOooo.f11761oOooooOooo = j4 + i5;
        c4948oOooooOooo.f11760oOooOoOooO -= i5;
        return ooooooooooM9907O0Oo0O0Oo02;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static oOooOoOooO m9909O0o00O0o00(oOooOoOooO oooooooooo, DecoderInputBuffer decoderInputBuffer, C4946O0oOoO0oOo.C4948oOooooOooo c4948oOooooOooo, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        if (decoderInputBuffer.m8570O0oOOO0oOO()) {
            oooooooooo = m9908O0OooO0Ooo(oooooooooo, decoderInputBuffer, c4948oOooooOooo, c6454Oo0oOOo0oO);
        }
        if (!decoderInputBuffer.m811O000oO000o()) {
            decoderInputBuffer.m8568O0o0oO0o0o(c4948oOooooOooo.f11760oOooOoOooO);
            return m9906O0OOoO0OOo(oooooooooo, c4948oOooooOooo.f11761oOooooOooo, decoderInputBuffer.f10333O00ooO00oo, c4948oOooooOooo.f11760oOooOoOooO);
        }
        c6454Oo0oOOo0oO.m17524o0000o0000(4);
        oOooOoOooO ooooooooooM9907O0Oo0O0Oo0 = m9907O0Oo0O0Oo0(oooooooooo, c4948oOooooOooo.f11761oOooooOooo, c6454Oo0oOOo0oO.m17486O000oO000o(), 4);
        int iM17519OooOoOooOo = c6454Oo0oOOo0oO.m17519OooOoOooOo();
        c4948oOooooOooo.f11761oOooooOooo += 4;
        c4948oOooooOooo.f11760oOooOoOooO -= 4;
        decoderInputBuffer.m8568O0o0oO0o0o(iM17519OooOoOooOo);
        oOooOoOooO ooooooooooM9906O0OOoO0OOo = m9906O0OOoO0OOo(ooooooooooM9907O0Oo0O0Oo0, c4948oOooooOooo.f11761oOooooOooo, decoderInputBuffer.f10333O00ooO00oo, iM17519OooOoOooOo);
        c4948oOooooOooo.f11761oOooooOooo += iM17519OooOoOooOo;
        int i = c4948oOooooOooo.f11760oOooOoOooO - iM17519OooOoOooOo;
        c4948oOooooOooo.f11760oOooOoOooO = i;
        decoderInputBuffer.m8571O0oo0O0oo0(i);
        return m9906O0OOoO0OOo(ooooooooooM9906O0OOoO0OOo, c4948oOooooOooo.f11761oOooooOooo, decoderInputBuffer.f10336O0Oo0O0Oo0, c4948oOooooOooo.f11760oOooOoOooO);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static oOooOoOooO m9910oOoOoOoO(oOooOoOooO oooooooooo, long j) {
        while (j >= oooooooooo.f11723oOooooOooo) {
            oooooooooo = oooooooooo.f11720oOOoooOOoo;
        }
        return oooooooooo;
    }

    /* renamed from: O000oŠO000o͗Š */
    public void m9911O000oO000o(DecoderInputBuffer decoderInputBuffer, C4946O0oOoO0oOo.C4948oOooooOooo c4948oOooooOooo) {
        m9909O0o00O0o00(this.f11713O000oO000o, decoderInputBuffer, c4948oOooooOooo, this.f11717oOoOoOoO);
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m9912O00ooO00oo(int i) {
        long j = this.f11715O0O0oO0O0o + i;
        this.f11715O0O0oO0O0o = j;
        oOooOoOooO oooooooooo = this.f11714O00ooO00oo;
        if (j == oooooooooo.f11723oOooooOooo) {
            this.f11714O00ooO00oo = oooooooooo.f11720oOOoooOOoo;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final int m9913O0O0oO0O0o(int i) {
        oOooOoOooO oooooooooo = this.f11714O00ooO00oo;
        if (oooooooooo.f11721oOoOoOoO == null) {
            oooooooooo.m9925oOooooOooo(this.f11718oOooOoOooO.allocate(), new oOooOoOooO(this.f11714O00ooO00oo.f11723oOooooOooo, this.f11719oOooooOooo));
        }
        return Math.min(i, (int) (this.f11714O00ooO00oo.f11723oOooooOooo - this.f11715O0O0oO0O0o));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void m9914O0o0OO0o0O(DecoderInputBuffer decoderInputBuffer, C4946O0oOoO0oOo.C4948oOooooOooo c4948oOooooOooo) {
        this.f11713O000oO000o = m9909O0o00O0o00(this.f11713O000oO000o, decoderInputBuffer, c4948oOooooOooo, this.f11717oOoOoOoO);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void m9915O0o0oO0o0o() {
        m9920oOooOoOooO(this.f11716oOOoooOOoo);
        this.f11716oOOoooOOoo.m9923oOoOoOoO(0L, this.f11719oOooooOooo);
        oOooOoOooO oooooooooo = this.f11716oOOoooOOoo;
        this.f11713O000oO000o = oooooooooo;
        this.f11714O00ooO00oo = oooooooooo;
        this.f11715O0O0oO0O0o = 0L;
        this.f11718oOooOoOooO.trim();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public void m9916O0oO0O0oO0() {
        this.f11713O000oO000o = this.f11716oOOoooOOoo;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public int m9917O0oOOO0oOO(O00ooO00oo o00ooO00oo, int i, boolean z) throws EOFException {
        int iM9913O0O0oO0O0o = m9913O0O0oO0O0o(i);
        oOooOoOooO oooooooooo = this.f11714O00ooO00oo;
        int i2 = o00ooO00oo.read(oooooooooo.f11721oOoOoOoO.f17244oOooOoOooO, oooooooooo.m9922oOOoooOOoo(this.f11715O0O0oO0O0o), iM9913O0O0oO0O0o);
        if (i2 != -1) {
            m9912O00ooO00oo(i2);
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public void m9918O0oOoO0oOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        while (i > 0) {
            int iM9913O0O0oO0O0o = m9913O0O0oO0O0o(i);
            oOooOoOooO oooooooooo = this.f11714O00ooO00oo;
            c6454Oo0oOOo0oO.m17493O0o0OO0o0O(oooooooooo.f11721oOoOoOoO.f17244oOooOoOooO, oooooooooo.m9922oOOoooOOoo(this.f11715O0O0oO0O0o), iM9913O0O0oO0O0o);
            i -= iM9913O0O0oO0O0o;
            m9912O00ooO00oo(iM9913O0O0oO0O0o);
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public long m9919oOOoooOOoo() {
        return this.f11715O0O0oO0O0o;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m9920oOooOoOooO(oOooOoOooO oooooooooo) {
        if (oooooooooo.f11721oOoOoOoO == null) {
            return;
        }
        this.f11718oOooOoOooO.mo16921oOooOoOooO(oooooooooo);
        oooooooooo.m9924oOooOoOooO();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m9921oOooooOooo(long j) {
        oOooOoOooO oooooooooo;
        if (j == -1) {
            return;
        }
        while (true) {
            oooooooooo = this.f11716oOOoooOOoo;
            if (j < oooooooooo.f11723oOooooOooo) {
                break;
            }
            this.f11718oOooOoOooO.mo16922oOooooOooo(oooooooooo.f11721oOoOoOoO);
            this.f11716oOOoooOOoo = this.f11716oOOoooOOoo.m9924oOooOoOooO();
        }
        if (this.f11713O000oO000o.f11722oOooOoOooO < oooooooooo.f11722oOooOoOooO) {
            this.f11713O000oO000o = oooooooooo;
        }
    }
}
