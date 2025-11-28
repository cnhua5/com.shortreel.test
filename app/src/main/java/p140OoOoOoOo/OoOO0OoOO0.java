package p140OoOoOoOo;

import android.util.Base64;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.vorbis.VorbisComment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OoOoȮOoOoՏȮ.OoOO0ƏOoOO0ҞƏ */
/* loaded from: classes4.dex */
public abstract class OoOO0OoOO0 {

    /* renamed from: OoOoȮOoOoՏȮ.OoOO0ƏOoOO0ҞƏ$oOOooşoOOooವş */
    public static final class oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š */
        public final int f4118O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final int f4119O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final int f4120O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final int f4121O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final boolean f4122O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public final byte[] f4123O0OooO0Ooo;

        /* renamed from: oOOooşoOOooವş */
        public final int f4124oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int f4125oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f4126oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final int f4127oOooooOooo;

        public oOOoooOOoo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, byte[] bArr) {
            this.f4126oOooOoOooO = i;
            this.f4127oOooooOooo = i2;
            this.f4125oOoOoOoO = i3;
            this.f4124oOOoooOOoo = i4;
            this.f4118O000oO000o = i5;
            this.f4119O00ooO00oo = i6;
            this.f4120O0O0oO0O0o = i7;
            this.f4121O0OOoO0OOo = i8;
            this.f4122O0Oo0O0Oo0 = z;
            this.f4123O0OooO0Ooo = bArr;
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.OoOO0ƏOoOO0ҞƏ$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO {

        /* renamed from: oOOooşoOOooವş */
        public final int f4128oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int f4129oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final boolean f4130oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final int f4131oOooooOooo;

        public oOoOoOoO(boolean z, int i, int i2, int i3) {
            this.f4130oOooOoOooO = z;
            this.f4131oOooooOooo = i;
            this.f4129oOoOoOoO = i2;
            this.f4128oOOoooOOoo = i3;
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.OoOO0ƏOoOO0ҞƏ$oOooOęoOooOၑę */
    public static final class C1326oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š */
        public final boolean f4132O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final int f4133oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final long[] f4134oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f4135oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final int f4136oOooooOooo;

        public C1326oOooOoOooO(int i, int i2, long[] jArr, int i3, boolean z) {
            this.f4135oOooOoOooO = i;
            this.f4136oOooooOooo = i2;
            this.f4134oOoOoOoO = jArr;
            this.f4133oOOoooOOoo = i3;
            this.f4132O000oO000o = z;
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.OoOO0ƏOoOO0ҞƏ$oOoooĚoOoooюĚ */
    public static final class C1327oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final int f4137oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final String f4138oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final String[] f4139oOooooOooo;

        public C1327oOooooOooo(String str, String[] strArr, int i) {
            this.f4138oOooOoOooO = str;
            this.f4139oOooooOooo = strArr;
            this.f4137oOoOoOoO = i;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m3446O000oO000o(OoO0OOoO0O ooO0OOoO0O) throws ParserException {
        int iM3436oOOoooOOoo = ooO0OOoO0O.m3436oOOoooOOoo(6) + 1;
        for (int i = 0; i < iM3436oOOoooOOoo; i++) {
            int iM3436oOOoooOOoo2 = ooO0OOoO0O.m3436oOOoooOOoo(16);
            if (iM3436oOOoooOOoo2 == 0) {
                ooO0OOoO0O.m3435O000oO000o(8);
                ooO0OOoO0O.m3435O000oO000o(16);
                ooO0OOoO0O.m3435O000oO000o(16);
                ooO0OOoO0O.m3435O000oO000o(6);
                ooO0OOoO0O.m3435O000oO000o(8);
                int iM3436oOOoooOOoo3 = ooO0OOoO0O.m3436oOOoooOOoo(4) + 1;
                for (int i2 = 0; i2 < iM3436oOOoooOOoo3; i2++) {
                    ooO0OOoO0O.m3435O000oO000o(8);
                }
            } else {
                if (iM3436oOOoooOOoo2 != 1) {
                    throw ParserException.m8356oOooOoOooO("floor type greater than 1 not decodable: " + iM3436oOOoooOOoo2, null);
                }
                int iM3436oOOoooOOoo4 = ooO0OOoO0O.m3436oOOoooOOoo(5);
                int[] iArr = new int[iM3436oOOoooOOoo4];
                int i3 = -1;
                for (int i4 = 0; i4 < iM3436oOOoooOOoo4; i4++) {
                    int iM3436oOOoooOOoo5 = ooO0OOoO0O.m3436oOOoooOOoo(4);
                    iArr[i4] = iM3436oOOoooOOoo5;
                    if (iM3436oOOoooOOoo5 > i3) {
                        i3 = iM3436oOOoooOOoo5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = ooO0OOoO0O.m3436oOOoooOOoo(3) + 1;
                    int iM3436oOOoooOOoo6 = ooO0OOoO0O.m3436oOOoooOOoo(2);
                    if (iM3436oOOoooOOoo6 > 0) {
                        ooO0OOoO0O.m3435O000oO000o(8);
                    }
                    for (int i7 = 0; i7 < (1 << iM3436oOOoooOOoo6); i7++) {
                        ooO0OOoO0O.m3435O000oO000o(8);
                    }
                }
                ooO0OOoO0O.m3435O000oO000o(2);
                int iM3436oOOoooOOoo7 = ooO0OOoO0O.m3436oOOoooOOoo(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iM3436oOOoooOOoo4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        ooO0OOoO0O.m3435O000oO000o(iM3436oOOoooOOoo7);
                        i9++;
                    }
                }
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m3447O00ooO00oo(int i, OoO0OOoO0O ooO0OOoO0O) throws ParserException {
        int iM3436oOOoooOOoo = ooO0OOoO0O.m3436oOOoooOOoo(6) + 1;
        for (int i2 = 0; i2 < iM3436oOOoooOOoo; i2++) {
            int iM3436oOOoooOOoo2 = ooO0OOoO0O.m3436oOOoooOOoo(16);
            if (iM3436oOOoooOOoo2 != 0) {
                AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("VorbisUtil", "mapping type other than 0 not supported: " + iM3436oOOoooOOoo2);
            } else {
                int iM3436oOOoooOOoo3 = ooO0OOoO0O.m3437oOoOoOoO() ? ooO0OOoO0O.m3436oOOoooOOoo(4) + 1 : 1;
                if (ooO0OOoO0O.m3437oOoOoOoO()) {
                    int iM3436oOOoooOOoo4 = ooO0OOoO0O.m3436oOOoooOOoo(8) + 1;
                    for (int i3 = 0; i3 < iM3436oOOoooOOoo4; i3++) {
                        int i4 = i - 1;
                        ooO0OOoO0O.m3435O000oO000o(m3457oOooOoOooO(i4));
                        ooO0OOoO0O.m3435O000oO000o(m3457oOooOoOooO(i4));
                    }
                }
                if (ooO0OOoO0O.m3436oOOoooOOoo(2) != 0) {
                    throw ParserException.m8356oOooOoOooO("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM3436oOOoooOOoo3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        ooO0OOoO0O.m3435O000oO000o(4);
                    }
                }
                for (int i6 = 0; i6 < iM3436oOOoooOOoo3; i6++) {
                    ooO0OOoO0O.m3435O000oO000o(8);
                    ooO0OOoO0O.m3435O000oO000o(8);
                    ooO0OOoO0O.m3435O000oO000o(8);
                }
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static oOoOoOoO[] m3448O0O0oO0O0o(OoO0OOoO0O ooO0OOoO0O) {
        int iM3436oOOoooOOoo = ooO0OOoO0O.m3436oOOoooOOoo(6) + 1;
        oOoOoOoO[] ooooooooArr = new oOoOoOoO[iM3436oOOoooOOoo];
        for (int i = 0; i < iM3436oOOoooOOoo; i++) {
            ooooooooArr[i] = new oOoOoOoO(ooO0OOoO0O.m3437oOoOoOoO(), ooO0OOoO0O.m3436oOOoooOOoo(16), ooO0OOoO0O.m3436oOOoooOOoo(16), ooO0OOoO0O.m3436oOOoooOOoo(8));
        }
        return ooooooooArr;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static void m3449O0OOoO0OOo(OoO0OOoO0O ooO0OOoO0O) throws ParserException {
        int iM3436oOOoooOOoo = ooO0OOoO0O.m3436oOOoooOOoo(6) + 1;
        for (int i = 0; i < iM3436oOOoooOOoo; i++) {
            if (ooO0OOoO0O.m3436oOOoooOOoo(16) > 2) {
                throw ParserException.m8356oOooOoOooO("residueType greater than 2 is not decodable", null);
            }
            ooO0OOoO0O.m3435O000oO000o(24);
            ooO0OOoO0O.m3435O000oO000o(24);
            ooO0OOoO0O.m3435O000oO000o(24);
            int iM3436oOOoooOOoo2 = ooO0OOoO0O.m3436oOOoooOOoo(6) + 1;
            ooO0OOoO0O.m3435O000oO000o(8);
            int[] iArr = new int[iM3436oOOoooOOoo2];
            for (int i2 = 0; i2 < iM3436oOOoooOOoo2; i2++) {
                iArr[i2] = ((ooO0OOoO0O.m3437oOoOoOoO() ? ooO0OOoO0O.m3436oOOoooOOoo(5) : 0) * 8) + ooO0OOoO0O.m3436oOOoooOOoo(3);
            }
            for (int i3 = 0; i3 < iM3436oOOoooOOoo2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        ooO0OOoO0O.m3435O000oO000o(8);
                    }
                }
            }
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static C1327oOooooOooo m3450O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return m3451O0OooO0Ooo(c6454Oo0oOOo0oO, true, true);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static C1327oOooooOooo m3451O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, boolean z, boolean z2) throws ParserException {
        if (z) {
            m3454O0o0oO0o0o(3, c6454Oo0oOOo0oO, false);
        }
        String strM17512OoOO0OoOO0 = c6454Oo0oOOo0oO.m17512OoOO0OoOO0((int) c6454Oo0oOOo0oO.m17505Oo0OOOo0OO());
        int length = strM17512OoOO0OoOO0.length();
        long jM17505Oo0OOOo0OO = c6454Oo0oOOo0oO.m17505Oo0OOOo0OO();
        String[] strArr = new String[(int) jM17505Oo0OOOo0OO];
        int length2 = length + 15;
        for (int i = 0; i < jM17505Oo0OOOo0OO; i++) {
            String strM17512OoOO0OoOO02 = c6454Oo0oOOo0oO.m17512OoOO0OoOO0((int) c6454Oo0oOOo0oO.m17505Oo0OOOo0OO());
            strArr[i] = strM17512OoOO0OoOO02;
            length2 = length2 + 4 + strM17512OoOO0OoOO02.length();
        }
        if (z2 && (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 1) == 0) {
            throw ParserException.m8356oOooOoOooO("framing bit expected to be set", null);
        }
        return new C1327oOooooOooo(strM17512OoOO0OoOO0, strArr, length2 + 1);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static oOOoooOOoo m3452O0o00O0o00(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) throws ParserException {
        m3454O0o0oO0o0o(1, c6454Oo0oOOo0oO, false);
        int iM17506Oo0OoOo0Oo = c6454Oo0oOOo0oO.m17506Oo0OoOo0Oo();
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        int iM17506Oo0OoOo0Oo2 = c6454Oo0oOOo0oO.m17506Oo0OoOo0Oo();
        int iM17502OOo0OOo0 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        if (iM17502OOo0OOo0 <= 0) {
            iM17502OOo0OOo0 = -1;
        }
        int iM17502OOo0OOo02 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        if (iM17502OOo0OOo02 <= 0) {
            iM17502OOo0OOo02 = -1;
        }
        int iM17502OOo0OOo03 = c6454Oo0oOOo0oO.m17502OOo0OOo0();
        if (iM17502OOo0OOo03 <= 0) {
            iM17502OOo0OOo03 = -1;
        }
        int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        return new oOOoooOOoo(iM17506Oo0OoOo0Oo, iM17514OoOooOoOoo, iM17506Oo0OoOo0Oo2, iM17502OOo0OOo0, iM17502OOo0OOo02, iM17502OOo0OOo03, (int) Math.pow(2.0d, iM17514OoOooOoOoo2 & 15), (int) Math.pow(2.0d, (iM17514OoOooOoOoo2 & 240) >> 4), (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 1) > 0, Arrays.copyOf(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17488O0O0oO0O0o()));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static oOoOoOoO[] m3453O0o0OO0o0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) throws ParserException {
        m3454O0o0oO0o0o(5, c6454Oo0oOOo0oO, false);
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo() + 1;
        OoO0OOoO0O ooO0OOoO0O = new OoO0OOoO0O(c6454Oo0oOOo0oO.m17486O000oO000o());
        ooO0OOoO0O.m3435O000oO000o(c6454Oo0oOOo0oO.m17487O00ooO00oo() * 8);
        for (int i2 = 0; i2 < iM17514OoOooOoOoo; i2++) {
            m3455oOOoooOOoo(ooO0OOoO0O);
        }
        int iM3436oOOoooOOoo = ooO0OOoO0O.m3436oOOoooOOoo(6) + 1;
        for (int i3 = 0; i3 < iM3436oOOoooOOoo; i3++) {
            if (ooO0OOoO0O.m3436oOOoooOOoo(16) != 0) {
                throw ParserException.m8356oOooOoOooO("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m3446O000oO000o(ooO0OOoO0O);
        m3449O0OOoO0OOo(ooO0OOoO0O);
        m3447O00ooO00oo(i, ooO0OOoO0O);
        oOoOoOoO[] ooooooooArrM3448O0O0oO0O0o = m3448O0O0oO0O0o(ooO0OOoO0O);
        if (ooO0OOoO0O.m3437oOoOoOoO()) {
            return ooooooooArrM3448O0O0oO0O0o;
        }
        throw ParserException.m8356oOooOoOooO("framing bit after modes not set as expected", null);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static boolean m3454O0o0oO0o0o(int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO, boolean z) throws ParserException {
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.m8356oOooOoOooO("too short header: " + c6454Oo0oOOo0oO.m17533oOooOoOooO(), null);
        }
        if (c6454Oo0oOOo0oO.m17514OoOooOoOoo() != i) {
            if (z) {
                return false;
            }
            throw ParserException.m8356oOooOoOooO("expected header type " + Integer.toHexString(i), null);
        }
        if (c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 118 && c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 111 && c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 114 && c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 98 && c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 105 && c6454Oo0oOOo0oO.m17514OoOooOoOoo() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.m8356oOooOoOooO("expected characters 'vorbis'", null);
    }

    /* renamed from: oOOooşoOOooವş */
    public static C1326oOooOoOooO m3455oOOoooOOoo(OoO0OOoO0O ooO0OOoO0O) throws ParserException {
        if (ooO0OOoO0O.m3436oOOoooOOoo(24) != 5653314) {
            throw ParserException.m8356oOooOoOooO("expected code book to start with [0x56, 0x43, 0x42] at " + ooO0OOoO0O.m3439oOooooOooo(), null);
        }
        int iM3436oOOoooOOoo = ooO0OOoO0O.m3436oOOoooOOoo(16);
        int iM3436oOOoooOOoo2 = ooO0OOoO0O.m3436oOOoooOOoo(24);
        long[] jArr = new long[iM3436oOOoooOOoo2];
        boolean zM3437oOoOoOoO = ooO0OOoO0O.m3437oOoOoOoO();
        long jM3458oOooooOooo = 0;
        if (zM3437oOoOoOoO) {
            int iM3436oOOoooOOoo3 = ooO0OOoO0O.m3436oOOoooOOoo(5) + 1;
            int i = 0;
            while (i < iM3436oOOoooOOoo2) {
                int iM3436oOOoooOOoo4 = ooO0OOoO0O.m3436oOOoooOOoo(m3457oOooOoOooO(iM3436oOOoooOOoo2 - i));
                for (int i2 = 0; i2 < iM3436oOOoooOOoo4 && i < iM3436oOOoooOOoo2; i2++) {
                    jArr[i] = iM3436oOOoooOOoo3;
                    i++;
                }
                iM3436oOOoooOOoo3++;
            }
        } else {
            boolean zM3437oOoOoOoO2 = ooO0OOoO0O.m3437oOoOoOoO();
            for (int i3 = 0; i3 < iM3436oOOoooOOoo2; i3++) {
                if (!zM3437oOoOoOoO2) {
                    jArr[i3] = ooO0OOoO0O.m3436oOOoooOOoo(5) + 1;
                } else if (ooO0OOoO0O.m3437oOoOoOoO()) {
                    jArr[i3] = ooO0OOoO0O.m3436oOOoooOOoo(5) + 1;
                } else {
                    jArr[i3] = 0;
                }
            }
        }
        int iM3436oOOoooOOoo5 = ooO0OOoO0O.m3436oOOoooOOoo(4);
        if (iM3436oOOoooOOoo5 > 2) {
            throw ParserException.m8356oOooOoOooO("lookup type greater than 2 not decodable: " + iM3436oOOoooOOoo5, null);
        }
        if (iM3436oOOoooOOoo5 == 1 || iM3436oOOoooOOoo5 == 2) {
            ooO0OOoO0O.m3435O000oO000o(32);
            ooO0OOoO0O.m3435O000oO000o(32);
            int iM3436oOOoooOOoo6 = ooO0OOoO0O.m3436oOOoooOOoo(4) + 1;
            ooO0OOoO0O.m3435O000oO000o(1);
            if (iM3436oOOoooOOoo5 != 1) {
                jM3458oOooooOooo = iM3436oOOoooOOoo2 * iM3436oOOoooOOoo;
            } else if (iM3436oOOoooOOoo != 0) {
                jM3458oOooooOooo = m3458oOooooOooo(iM3436oOOoooOOoo2, iM3436oOOoooOOoo);
            }
            ooO0OOoO0O.m3435O000oO000o((int) (jM3458oOooooOooo * iM3436oOOoooOOoo6));
        }
        return new C1326oOooOoOooO(iM3436oOOoooOOoo, iM3436oOOoooOOoo2, jArr, iM3436oOOoooOOoo5, zM3437oOoOoOoO);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static Metadata m3456oOoOoOoO(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String[] strArrM17663oOO0oOO0 = AbstractC6462OooOoOooOo.m17663oOO0oOO0(str, "=");
            if (strArrM17663oOO0oOO0.length != 2) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM17663oOO0oOO0[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.m8886oOooOoOooO(new C6454Oo0oOOo0oO(Base64.decode(strArrM17663oOO0oOO0[1], 0))));
                } catch (RuntimeException e) {
                    AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new VorbisComment(strArrM17663oOO0oOO0[0], strArrM17663oOO0oOO0[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static int m3457oOooOoOooO(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static long m3458oOooooOooo(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }
}
