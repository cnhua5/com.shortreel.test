package p056OO0OOO0O;

import android.util.Pair;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ParserException;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import kotlin.UByte;
import p048O0oO0o.Oo0OOOo0OO;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1313O0o0OO0o0O;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p140OoOoOoOo.InterfaceC1317O0oOoO0oOo;
import p140OoOoOoOo.InterfaceC1325OoO0OoO0;
import p140OoOoOoOo.O0o00O0o00;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OO0OȼOO0Oڞȼ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1039oOooooOooo implements O0o00O0o00 {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final InterfaceC1317O0oOoO0oOo f1425O0OOoO0OOo = new InterfaceC1317O0oOoO0oOo() { // from class: OO0OȼOO0Oڞȼ.oOooOęoOooOၑę
        @Override // p140OoOoOoOo.InterfaceC1317O0oOoO0oOo
        public final O0o00O0o00[] createExtractors() {
            return C1039oOooooOooo.m1172oOOoooOOoo();
        }
    };

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public InterfaceC0014oOooooOooo f1426O000oO000o;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public InterfaceC1314O0o0oO0o0o f1431oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public InterfaceC1325OoO0OoO0 f1432oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f1430oOoOoOoO = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f1429oOOoooOOoo = -1;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f1427O00ooO00oo = -1;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f1428O0O0oO0O0o = -1;

    /* renamed from: OO0OȼOO0Oڞȼ.oOoooĚoOoooюĚ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC0014oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int f1433O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long f1434O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f1435O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public long f1436O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final C4857o0o0o0o0 f1437oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final p056OO0OOO0O.oOoOoOoO f1438oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC1314O0o0oO0o0o f1439oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC1325OoO0OoO0 f1440oOooooOooo;

        public oOoOoOoO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0, p056OO0OOO0O.oOoOoOoO oooooooo, String str, int i) throws ParserException {
            this.f1439oOooOoOooO = interfaceC1314O0o0oO0o0o;
            this.f1440oOooooOooo = interfaceC1325OoO0OoO0;
            this.f1438oOoOoOoO = oooooooo;
            int i2 = (oooooooo.f1424oOooooOooo * oooooooo.f1419O00ooO00oo) / 8;
            if (oooooooo.f1418O000oO000o == i2) {
                int i3 = oooooooo.f1422oOoOoOoO;
                int i4 = i3 * i2 * 8;
                int iMax = Math.max(i2, (i3 * i2) / 10);
                this.f1433O000oO000o = iMax;
                this.f1437oOOoooOOoo = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo(str).m9244Ooo00Ooo00(i4).m9262o0O0Oo0O0O(i4).m9260o00o0o00o0(iMax).m9245Ooo0OOoo0O(oooooooo.f1424oOooooOooo).m9268o0Oo0o0Oo0(oooooooo.f1422oOoOoOoO).m9275oo000oo000(i).m9242OoOoOOoOoO();
                return;
            }
            throw ParserException.m8356oOooOoOooO("Expected block size: " + i2 + "; got: " + oooooooo.f1418O000oO000o, null);
        }

        @Override // p056OO0OOO0O.C1039oOooooOooo.InterfaceC0014oOooooOooo
        public void init(int i, long j) {
            this.f1439oOooOoOooO.mo1193oOooooOooo(new O000oO000o(this.f1438oOoOoOoO, 1, i, j));
            this.f1440oOooooOooo.mo3391oOoOoOoO(this.f1437oOOoooOOoo);
        }

        @Override // p056OO0OOO0O.C1039oOooooOooo.InterfaceC0014oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean mo1178oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j) {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.f1435O0O0oO0O0o) < (i2 = this.f1433O000oO000o)) {
                int iM3444O00ooO00oo = this.f1440oOooooOooo.m3444O00ooO00oo(interfaceC1313O0o0OO0o0O, (int) Math.min(i2 - i, j2), true);
                if (iM3444O00ooO00oo == -1) {
                    j2 = 0;
                } else {
                    this.f1435O0O0oO0O0o += iM3444O00ooO00oo;
                    j2 -= iM3444O00ooO00oo;
                }
            }
            int i3 = this.f1438oOoOoOoO.f1418O000oO000o;
            int i4 = this.f1435O0O0oO0O0o / i3;
            if (i4 > 0) {
                long jM17657oO0o0oO0o0 = this.f1434O00ooO00oo + AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(this.f1436O0OOoO0OOo, 1000000L, r1.f1422oOoOoOoO);
                int i5 = i4 * i3;
                int i6 = this.f1435O0O0oO0O0o - i5;
                this.f1440oOooooOooo.mo3390oOOoooOOoo(jM17657oO0o0oO0o0, 1, i5, i6, null);
                this.f1436O0OOoO0OOo += i4;
                this.f1435O0O0oO0O0o = i6;
            }
            return j2 <= 0;
        }

        @Override // p056OO0OOO0O.C1039oOooooOooo.InterfaceC0014oOooooOooo
        public void reset(long j) {
            this.f1434O00ooO00oo = j;
            this.f1435O0O0oO0O0o = 0;
            this.f1436O0OOoO0OOo = 0L;
        }
    }

    /* renamed from: OO0OȼOO0Oڞȼ.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements InterfaceC0014oOooooOooo {

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public static final int[] f1441O0o0oO0o0o = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public static final int[] f1442O0oO0O0oO0 = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_ABR, 544, 598, 658, 724, 796, 876, 963, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_INTERVAL, 1166, 1282, TTVideoEngineInterface.PLAYER_STRATEGY_STRING_PLAY_RANGE_CONFIG, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final byte[] f1443O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final C6454Oo0oOOo0oO f1444O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f1445O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final C4857o0o0o0o0 f1446O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f1447O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public long f1448O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public int f1449O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public long f1450O0o0OO0o0O;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f1451oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final p056OO0OOO0O.oOoOoOoO f1452oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC1314O0o0oO0o0o f1453oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC1325OoO0OoO0 f1454oOooooOooo;

        public oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o, InterfaceC1325OoO0OoO0 interfaceC1325OoO0OoO0, p056OO0OOO0O.oOoOoOoO oooooooo) throws ParserException {
            this.f1453oOooOoOooO = interfaceC1314O0o0oO0o0o;
            this.f1454oOooooOooo = interfaceC1325OoO0OoO0;
            this.f1452oOoOoOoO = oooooooo;
            int iMax = Math.max(1, oooooooo.f1422oOoOoOoO / 10);
            this.f1445O0O0oO0O0o = iMax;
            C6454Oo0oOOo0oO c6454Oo0oOOo0oO = new C6454Oo0oOOo0oO(oooooooo.f1420O0O0oO0O0o);
            c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
            int iM17507Oo0o0Oo0o0 = c6454Oo0oOOo0oO.m17507Oo0o0Oo0o0();
            this.f1451oOOoooOOoo = iM17507Oo0o0Oo0o0;
            int i = oooooooo.f1424oOooooOooo;
            int i2 = (((oooooooo.f1418O000oO000o - (i * 4)) * 8) / (oooooooo.f1419O00ooO00oo * i)) + 1;
            if (iM17507Oo0o0Oo0o0 == i2) {
                int iM17591O0o0OO0o0O = AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(iMax, iM17507Oo0o0Oo0o0);
                this.f1443O000oO000o = new byte[oooooooo.f1418O000oO000o * iM17591O0o0OO0o0O];
                this.f1444O00ooO00oo = new C6454Oo0oOOo0oO(iM17591O0o0OO0o0O * m1179O00ooO00oo(iM17507Oo0o0Oo0o0, i));
                int i3 = ((oooooooo.f1422oOoOoOoO * oooooooo.f1418O000oO000o) * 8) / iM17507Oo0o0Oo0o0;
                this.f1446O0OOoO0OOo = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/raw").m9244Ooo00Ooo00(i3).m9262o0O0Oo0O0O(i3).m9260o00o0o00o0(m1179O00ooO00oo(iMax, i)).m9245Ooo0OOoo0O(oooooooo.f1424oOooooOooo).m9268o0Oo0o0Oo0(oooooooo.f1422oOoOoOoO).m9275oo000oo000(2).m9242OoOoOOoOoO();
                return;
            }
            throw ParserException.m8356oOooOoOooO("Expected frames per block: " + i2 + "; got: " + iM17507Oo0o0Oo0o0, null);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static int m1179O00ooO00oo(int i, int i2) {
            return i * 2 * i2;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int m1180O000oO000o(int i) {
            return m1179O00ooO00oo(i, this.f1452oOoOoOoO.f1424oOooooOooo);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final void m1181O0O0oO0O0o(int i) {
            long jM17657oO0o0oO0o0 = this.f1448O0OooO0Ooo + AbstractC6462OooOoOooOo.m17657oO0o0oO0o0(this.f1450O0o0OO0o0O, 1000000L, this.f1452oOoOoOoO.f1422oOoOoOoO);
            int iM1180O000oO000o = m1180O000oO000o(i);
            this.f1454oOooooOooo.mo3390oOOoooOOoo(jM17657oO0o0oO0o0, 1, iM1180O000oO000o, this.f1449O0o00O0o00 - iM1180O000oO000o, null);
            this.f1450O0o0OO0o0O += i;
            this.f1449O0o00O0o00 -= iM1180O000oO000o;
        }

        @Override // p056OO0OOO0O.C1039oOooooOooo.InterfaceC0014oOooooOooo
        public void init(int i, long j) {
            this.f1453oOooOoOooO.mo1193oOooooOooo(new O000oO000o(this.f1452oOoOoOoO, this.f1451oOOoooOOoo, i, j));
            this.f1454oOooooOooo.mo3391oOoOoOoO(this.f1446O0OOoO0OOo);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int m1182oOOoooOOoo(int i) {
            return i / (this.f1452oOoOoOoO.f1424oOooooOooo * 2);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final void m1183oOoOoOoO(byte[] bArr, int i, int i2, byte[] bArr2) {
            p056OO0OOO0O.oOoOoOoO oooooooo = this.f1452oOoOoOoO;
            int i3 = oooooooo.f1418O000oO000o;
            int i4 = oooooooo.f1424oOooooOooo;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int iM17595O0oOoO0oOo = (short) (((bArr[i5 + 1] & UByte.MAX_VALUE) << 8) | (bArr[i5] & UByte.MAX_VALUE));
            int iMin = Math.min(bArr[i5 + 2] & UByte.MAX_VALUE, 88);
            int i8 = f1442O0oO0O0oO0[iMin];
            int i9 = ((i * this.f1451oOOoooOOoo * i4) + i2) * 2;
            bArr2[i9] = (byte) (iM17595O0oOoO0oOo & 255);
            bArr2[i9 + 1] = (byte) (iM17595O0oOoO0oOo >> 8);
            for (int i10 = 0; i10 < i7 * 2; i10++) {
                byte b = bArr[((i10 / 8) * i4 * 4) + i6 + ((i10 / 2) % 4)];
                int i11 = i10 % 2 == 0 ? b & 15 : (b & UByte.MAX_VALUE) >> 4;
                int i12 = ((((i11 & 7) * 2) + 1) * i8) >> 3;
                if ((i11 & 8) != 0) {
                    i12 = -i12;
                }
                iM17595O0oOoO0oOo = AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(iM17595O0oOoO0oOo + i12, -32768, 32767);
                i9 += i4 * 2;
                bArr2[i9] = (byte) (iM17595O0oOoO0oOo & 255);
                bArr2[i9 + 1] = (byte) (iM17595O0oOoO0oOo >> 8);
                int i13 = iMin + f1441O0o0oO0o0o[i11];
                int[] iArr = f1442O0oO0O0oO0;
                iMin = AbstractC6462OooOoOooOo.m17595O0oOoO0oOo(i13, 0, iArr.length - 1);
                i8 = iArr[iMin];
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // p056OO0OOO0O.C1039oOooooOooo.InterfaceC0014oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo1178oOooOoOooO(p140OoOoOoOo.InterfaceC1313O0o0OO0o0O r7, long r8) {
            /*
                r6 = this;
                int r0 = r6.f1445O0O0oO0O0o
                int r1 = r6.f1449O0o00O0o00
                int r1 = r6.m1182oOOoooOOoo(r1)
                int r0 = r0 - r1
                int r1 = r6.f1451oOOoooOOoo
                int r0 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(r0, r1)
                OO0OȼOO0Oڞȼ.oOoOŞoOoO๓Ş r1 = r6.f1452oOoOoOoO
                int r1 = r1.f1418O000oO000o
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f1447O0Oo0O0Oo0
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f1443O000oO000o
                int r5 = r6.f1447O0Oo0O0Oo0
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f1447O0Oo0O0Oo0
                int r4 = r4 + r3
                r6.f1447O0Oo0O0Oo0 = r4
                goto L1e
            L3e:
                int r7 = r6.f1447O0Oo0O0Oo0
                OO0OȼOO0Oڞȼ.oOoOŞoOoO๓Ş r8 = r6.f1452oOoOoOoO
                int r8 = r8.f1418O000oO000o
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f1443O000oO000o
                o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ r9 = r6.f1444O00ooO00oo
                r6.m1184oOooooOooo(r8, r7, r9)
                int r8 = r6.f1447O0Oo0O0Oo0
                OO0OȼOO0Oڞȼ.oOoOŞoOoO๓Ş r9 = r6.f1452oOoOoOoO
                int r9 = r9.f1418O000oO000o
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f1447O0Oo0O0Oo0 = r8
                o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ r7 = r6.f1444O00ooO00oo
                int r7 = r7.m17488O0O0oO0O0o()
                OoOoȮOoOoՏȮ.OoO0ƊOoO0јƊ r8 = r6.f1454oOooooOooo
                o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ r9 = r6.f1444O00ooO00oo
                r8.m3445oOooOoOooO(r9, r7)
                int r8 = r6.f1449O0o00O0o00
                int r8 = r8 + r7
                r6.f1449O0o00O0o00 = r8
                int r7 = r6.m1182oOOoooOOoo(r8)
                int r8 = r6.f1445O0O0oO0O0o
                if (r7 < r8) goto L75
                r6.m1181O0O0oO0O0o(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f1449O0o00O0o00
                int r7 = r6.m1182oOOoooOOoo(r7)
                if (r7 <= 0) goto L82
                r6.m1181O0O0oO0O0o(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p056OO0OOO0O.C1039oOooooOooo.oOooOoOooO.mo1178oOooOoOooO(OoOoȮOoOoՏȮ.O0o0OŮO0o0OࢎŮ, long):boolean");
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m1184oOooooOooo(byte[] bArr, int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f1452oOoOoOoO.f1424oOooooOooo; i3++) {
                    m1183oOoOoOoO(bArr, i2, i3, c6454Oo0oOOo0oO.m17486O000oO000o());
                }
            }
            int iM1180O000oO000o = m1180O000oO000o(this.f1451oOOoooOOoo * i);
            c6454Oo0oOOo0oO.m17528o00O0o00O0(0);
            c6454Oo0oOOo0oO.m17526o000oo000o(iM1180O000oO000o);
        }

        @Override // p056OO0OOO0O.C1039oOooooOooo.InterfaceC0014oOooooOooo
        public void reset(long j) {
            this.f1447O0Oo0O0Oo0 = 0;
            this.f1448O0OooO0Ooo = j;
            this.f1449O0o00O0o00 = 0;
            this.f1450O0o0OO0o0O = 0L;
        }
    }

    /* renamed from: OO0OȼOO0Oڞȼ.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0014oOooooOooo {
        void init(int i, long j);

        /* renamed from: oOooOęoOooOၑę */
        boolean mo1178oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j);

        void reset(long j);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    private void m1171O000oO000o() {
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f1432oOooooOooo);
        AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f1431oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ O0o00O0o00[] m1172oOOoooOOoo() {
        return new O0o00O0o00[]{new C1039oOooooOooo()};
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m1173O00ooO00oo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(interfaceC1313O0o0OO0o0O.getPosition() == 0);
        int i = this.f1427O00ooO00oo;
        if (i != -1) {
            interfaceC1313O0o0OO0o0O.skipFully(i);
            this.f1430oOoOoOoO = 4;
        } else {
            if (!oOOoooOOoo.m1168oOooOoOooO(interfaceC1313O0o0OO0o0O)) {
                throw ParserException.m8356oOooOoOooO("Unsupported or unrecognized wav file type.", null);
            }
            interfaceC1313O0o0OO0o0O.skipFully((int) (interfaceC1313O0o0OO0o0O.getPeekPosition() - interfaceC1313O0o0OO0o0O.getPosition()));
            this.f1430oOoOoOoO = 1;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m1174O0O0oO0O0o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        p056OO0OOO0O.oOoOoOoO ooooooooM1169oOooooOooo = oOOoooOOoo.m1169oOooooOooo(interfaceC1313O0o0OO0o0O);
        int i = ooooooooM1169oOooooOooo.f1423oOooOoOooO;
        if (i == 17) {
            this.f1426O000oO000o = new oOooOoOooO(this.f1431oOooOoOooO, this.f1432oOooooOooo, ooooooooM1169oOooooOooo);
        } else if (i == 6) {
            this.f1426O000oO000o = new oOoOoOoO(this.f1431oOooOoOooO, this.f1432oOooooOooo, ooooooooM1169oOooooOooo, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.f1426O000oO000o = new oOoOoOoO(this.f1431oOooOoOooO, this.f1432oOooooOooo, ooooooooM1169oOooooOooo, "audio/g711-mlaw", -1);
        } else {
            int iM1048oOooOoOooO = Oo0OOOo0OO.m1048oOooOoOooO(i, ooooooooM1169oOooooOooo.f1419O00ooO00oo);
            if (iM1048oOooOoOooO == 0) {
                throw ParserException.m8355oOoOoOoO("Unsupported WAV format type: " + ooooooooM1169oOooooOooo.f1423oOooOoOooO);
            }
            this.f1426O000oO000o = new oOoOoOoO(this.f1431oOooOoOooO, this.f1432oOooooOooo, ooooooooM1169oOooooOooo, "audio/raw", iM1048oOooOoOooO);
        }
        this.f1430oOoOoOoO = 3;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m1175O0OOoO0OOo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        this.f1429oOOoooOOoo = oOOoooOOoo.m1167oOoOoOoO(interfaceC1313O0o0OO0o0O);
        this.f1430oOoOoOoO = 2;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int m1176O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f1428O0O0oO0O0o != -1);
        return ((InterfaceC0014oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1426O000oO000o)).mo1178oOooOoOooO(interfaceC1313O0o0OO0o0O, this.f1428O0O0oO0O0o - interfaceC1313O0o0OO0o0O.getPosition()) ? -1 : 0;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m1177O0OooO0Ooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) throws ParserException {
        Pair pairM1165O000oO000o = oOOoooOOoo.m1165O000oO000o(interfaceC1313O0o0OO0o0O);
        this.f1427O00ooO00oo = ((Long) pairM1165O000oO000o.first).intValue();
        long jLongValue = ((Long) pairM1165O000oO000o.second).longValue();
        long j = this.f1429oOOoooOOoo;
        if (j != -1 && jLongValue == 4294967295L) {
            jLongValue = j;
        }
        this.f1428O0O0oO0O0o = this.f1427O00ooO00oo + jLongValue;
        long length = interfaceC1313O0o0OO0o0O.getLength();
        if (length != -1 && this.f1428O0O0oO0O0o > length) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WavExtractor", "Data exceeds input length: " + this.f1428O0O0oO0O0o + ", " + length);
            this.f1428O0O0oO0O0o = length;
        }
        ((InterfaceC0014oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f1426O000oO000o)).init(this.f1427O00ooO00oo, this.f1428O0O0oO0O0o);
        this.f1430oOoOoOoO = 4;
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoOŞoOoO๓Ş */
    public int mo956oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) throws ParserException {
        m1171O000oO000o();
        int i = this.f1430oOoOoOoO;
        if (i == 0) {
            m1173O00ooO00oo(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 1) {
            m1175O0OOoO0OOo(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 2) {
            m1174O0O0oO0O0o(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 3) {
            m1177O0OooO0Ooo(interfaceC1313O0o0OO0o0O);
            return 0;
        }
        if (i == 4) {
            return m1176O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O);
        }
        throw new IllegalStateException();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOooOęoOooOၑę */
    public void mo957oOooOoOooO(InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o) {
        this.f1431oOooOoOooO = interfaceC1314O0o0oO0o0o;
        this.f1432oOooooOooo = interfaceC1314O0o0oO0o0o.track(0, 1);
        interfaceC1314O0o0oO0o0o.endTracks();
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo958oOooooOooo(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O) {
        return oOOoooOOoo.m1168oOooOoOooO(interfaceC1313O0o0OO0o0O);
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void seek(long j, long j2) {
        this.f1430oOoOoOoO = j == 0 ? 0 : 4;
        InterfaceC0014oOooooOooo interfaceC0014oOooooOooo = this.f1426O000oO000o;
        if (interfaceC0014oOooooOooo != null) {
            interfaceC0014oOooooOooo.reset(j2);
        }
    }

    @Override // p140OoOoOoOo.O0o00O0o00
    public void release() {
    }
}
