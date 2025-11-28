package com.thinkup.basead.exoplayer.oo.o;

import android.util.Pair;
import com.adjust.sdk.Constants;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.nn;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.on.o;
import com.thinkup.basead.exoplayer.oo.o.o;
import com.thinkup.basead.exoplayer.oo0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
final class m {
    private static final int mo = 3;
    private static final String o = "AtomParsers";
    private static final int m = m00.om("vide");
    private static final int n = m00.om("soun");
    private static final int o0 = m00.om("text");
    private static final int oo = m00.om("sbtl");
    private static final int om = m00.om("subt");
    private static final int on = m00.om("clcp");
    private static final int m0 = m00.om(Constants.REFERRER_API_META);

    /* renamed from: com.thinkup.basead.exoplayer.oo.o.m$m */
    public interface InterfaceC0480m {
        int m();

        boolean n();

        int o();
    }

    public static final class n {
        public static final int o = 8;
        public final mn[] m;
        public com.thinkup.basead.exoplayer.no n;
        public int o0;
        public int oo = 0;

        public n(int i) {
            this.m = new mn[i];
        }
    }

    public static final class o {
        public int m;
        private int m0;
        private int mo;
        public int n;
        public final int o;
        public long o0;
        private final o0n om;
        private final o0n on;
        private final boolean oo;

        public o(o0n o0nVar, o0n o0nVar2, boolean z) {
            this.on = o0nVar;
            this.om = o0nVar2;
            this.oo = z;
            o0nVar2.n(12);
            this.o = o0nVar2.no();
            o0nVar.n(12);
            this.mo = o0nVar.no();
            com.thinkup.basead.exoplayer.mn.o.m(o0nVar.mo() == 1, "first_chunk must be 1");
            this.m = -1;
        }

        public final boolean o() {
            int i = this.m + 1;
            this.m = i;
            if (i == this.o) {
                return false;
            }
            this.o0 = this.oo ? this.om.nm() : this.om.m0();
            if (this.m == this.m0) {
                this.n = this.on.no();
                this.on.o0(4);
                int i2 = this.mo - 1;
                this.mo = i2;
                this.m0 = i2 > 0 ? this.on.no() - 1 : -1;
            }
            return true;
        }
    }

    public static final class o0 implements InterfaceC0480m {
        private final int m;
        private final o0n n;
        private final int o;

        public o0(o.m mVar) {
            o0n o0nVar = mVar.omo0;
            this.n = o0nVar;
            o0nVar.n(12);
            this.o = o0nVar.no();
            this.m = o0nVar.no();
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.m.InterfaceC0480m
        public final int m() {
            int i = this.o;
            return i == 0 ? this.n.no() : i;
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.m.InterfaceC0480m
        public final boolean n() {
            return this.o != 0;
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.m.InterfaceC0480m
        public final int o() {
            return this.m;
        }
    }

    public static final class om {
        private final long m;
        private final int n;
        private final int o;

        public om(int i, long j, int i2) {
            this.o = i;
            this.m = j;
            this.n = i2;
        }
    }

    public static final class on extends oo0 {
    }

    public static final class oo implements InterfaceC0480m {
        private final int m;
        private final int n;
        private final o0n o;
        private int o0;
        private int oo;

        public oo(o.m mVar) {
            o0n o0nVar = mVar.omo0;
            this.o = o0nVar;
            o0nVar.n(12);
            this.n = o0nVar.no() & 255;
            this.m = o0nVar.no();
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.m.InterfaceC0480m
        public final int m() {
            int i = this.n;
            if (i == 8) {
                return this.o.o0();
            }
            if (i == 16) {
                return this.o.oo();
            }
            int i2 = this.o0;
            this.o0 = i2 + 1;
            if (i2 % 2 != 0) {
                return this.oo & 15;
            }
            int iO0 = this.o.o0();
            this.oo = iO0;
            return (iO0 & 240) >> 4;
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.m.InterfaceC0480m
        public final boolean n() {
            return false;
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.m.InterfaceC0480m
        public final int o() {
            return this.m;
        }
    }

    private m() {
    }

    private static com.thinkup.basead.exoplayer.on.o m(o0n o0nVar, int i) {
        o0nVar.o0(8);
        ArrayList arrayList = new ArrayList();
        while (o0nVar.n() < i) {
            o.InterfaceC0479o interfaceC0479oO = com.thinkup.basead.exoplayer.oo.o.om.o(o0nVar);
            if (interfaceC0479oO != null) {
                arrayList.add(interfaceC0479oO);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new com.thinkup.basead.exoplayer.on.o(arrayList);
    }

    private static int n(o0n o0nVar) {
        o0nVar.n(16);
        int iMo = o0nVar.mo();
        if (iMo == n) {
            return 1;
        }
        if (iMo == m) {
            return 2;
        }
        if (iMo == o0 || iMo == oo || iMo == om || iMo == on) {
            return 3;
        }
        return iMo == m0 ? 4 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0098, code lost:
    
        r11 = -9223372036854775807L;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.exoplayer.oo.o.mm o(com.thinkup.basead.exoplayer.oo.o.o.C0481o r25, com.thinkup.basead.exoplayer.oo.o.o.m r26, long r27, com.thinkup.basead.exoplayer.o0.oo r29, boolean r30, boolean r31) throws com.thinkup.basead.exoplayer.oo0 {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.m.o(com.thinkup.basead.exoplayer.oo.o.o$o, com.thinkup.basead.exoplayer.oo.o.o$m, long, com.thinkup.basead.exoplayer.o0.oo, boolean, boolean):com.thinkup.basead.exoplayer.oo.o.mm");
    }

    private static Pair<Long, String> o0(o0n o0nVar) {
        o0nVar.n(8);
        int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
        o0nVar.o0(iO == 0 ? 8 : 16);
        long jM0 = o0nVar.m0();
        o0nVar.o0(iO == 0 ? 4 : 8);
        int iOo = o0nVar.oo();
        StringBuilder sb = new StringBuilder();
        sb.append((char) (((iOo >> 10) & 31) + 96));
        sb.append((char) (((iOo >> 5) & 31) + 96));
        sb.append((char) ((iOo & 31) + 96));
        return Pair.create(Long.valueOf(jM0), sb.toString());
    }

    private static int oo(o0n o0nVar) {
        int iO0 = o0nVar.o0();
        int i = iO0 & 127;
        while ((iO0 & 128) == 128) {
            iO0 = o0nVar.o0();
            i = (i << 7) | (iO0 & 127);
        }
        return i;
    }

    private static om m(o0n o0nVar) {
        long j;
        o0nVar.n(8);
        int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
        o0nVar.o0(iO == 0 ? 8 : 16);
        int iMo = o0nVar.mo();
        o0nVar.o0(4);
        int iN = o0nVar.n();
        int i = iO == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i3 < i) {
                if (o0nVar.o[iN + i3] != -1) {
                    long jM0 = iO == 0 ? o0nVar.m0() : o0nVar.nm();
                    if (jM0 != 0) {
                        j = jM0;
                    }
                } else {
                    i3++;
                }
            } else {
                o0nVar.o0(i);
                break;
            }
        }
        o0nVar.o0(16);
        int iMo2 = o0nVar.mo();
        int iMo3 = o0nVar.mo();
        o0nVar.o0(4);
        int iMo4 = o0nVar.mo();
        int iMo5 = o0nVar.mo();
        if (iMo2 == 0 && iMo3 == 65536 && iMo4 == -65536 && iMo5 == 0) {
            i2 = 90;
        } else if (iMo2 == 0 && iMo3 == -65536 && iMo4 == 65536 && iMo5 == 0) {
            i2 = 270;
        } else if (iMo2 == -65536 && iMo3 == 0 && iMo4 == 0 && iMo5 == -65536) {
            i2 = 180;
        }
        return new om(iMo, j, i2);
    }

    private static float n(o0n o0nVar, int i) {
        o0nVar.n(i + 8);
        return o0nVar.no() / o0nVar.no();
    }

    private static Pair<Integer, mn> n(o0n o0nVar, int i, int i2) {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String strNn = null;
        Integer numValueOf = null;
        while (i3 - i < i2) {
            o0nVar.n(i3);
            int iMo = o0nVar.mo();
            int iMo2 = o0nVar.mo();
            if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.nmn) {
                numValueOf = Integer.valueOf(o0nVar.mo());
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.nom) {
                o0nVar.o0(4);
                strNn = o0nVar.nn();
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.non) {
                i4 = i3;
                i5 = iMo;
            }
            i3 += iMo;
        }
        if (!"cenc".equals(strNn) && !"cbc1".equals(strNn) && !"cens".equals(strNn) && !"cbcs".equals(strNn)) {
            return null;
        }
        com.thinkup.basead.exoplayer.mn.o.o(numValueOf != null, "frma atom is mandatory");
        com.thinkup.basead.exoplayer.mn.o.o(i4 != -1, "schi atom is mandatory");
        mn mnVarO = o(o0nVar, i4, i5, strNn);
        com.thinkup.basead.exoplayer.mn.o.o(mnVarO != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, mnVarO);
    }

    private static Pair<String, byte[]> o0(o0n o0nVar, int i) {
        o0nVar.n(i + 12);
        o0nVar.o0(1);
        oo(o0nVar);
        o0nVar.o0(2);
        int iO0 = o0nVar.o0();
        if ((iO0 & 128) != 0) {
            o0nVar.o0(2);
        }
        if ((iO0 & 64) != 0) {
            o0nVar.o0(o0nVar.oo());
        }
        if ((iO0 & 32) != 0) {
            o0nVar.o0(2);
        }
        o0nVar.o0(1);
        oo(o0nVar);
        String strO = nn.o(o0nVar.o0());
        if (!"audio/mpeg".equals(strO) && !"audio/vnd.dts".equals(strO) && !"audio/vnd.dts.hd".equals(strO)) {
            o0nVar.o0(12);
            o0nVar.o0(1);
            int iOo = oo(o0nVar);
            byte[] bArr = new byte[iOo];
            o0nVar.o(bArr, 0, iOo);
            return Pair.create(strO, bArr);
        }
        return Pair.create(strO, null);
    }

    private static Pair<Integer, mn> m(o0n o0nVar, int i, int i2) {
        Pair<Integer, mn> pairN;
        int iN = o0nVar.n();
        while (iN - i < i2) {
            o0nVar.n(iN);
            int iMo = o0nVar.mo();
            com.thinkup.basead.exoplayer.mn.o.o(iMo > 0, "childAtomSize should be positive");
            if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.noo && (pairN = n(o0nVar, iN, iMo)) != null) {
                return pairN;
            }
            iN += iMo;
        }
        return null;
    }

    private static byte[] o0(o0n o0nVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            o0nVar.n(i3);
            int iMo = o0nVar.mo();
            if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.oono) {
                return Arrays.copyOfRange(o0nVar.o, i3, iMo + i3);
            }
            i3 += iMo;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.exoplayer.oo.o.no o(com.thinkup.basead.exoplayer.oo.o.mm r38, com.thinkup.basead.exoplayer.oo.o.o.C0481o r39, com.thinkup.basead.exoplayer.oo.mo r40) throws com.thinkup.basead.exoplayer.oo0 {
        /*
            Method dump skipped, instructions count: 1160
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.m.o(com.thinkup.basead.exoplayer.oo.o.mm, com.thinkup.basead.exoplayer.oo.o.o$o, com.thinkup.basead.exoplayer.oo.mo):com.thinkup.basead.exoplayer.oo.o.no");
    }

    public static com.thinkup.basead.exoplayer.on.o o(o.m mVar, boolean z) {
        if (z) {
            return null;
        }
        o0n o0nVar = mVar.omo0;
        o0nVar.n(8);
        while (o0nVar.o() >= 8) {
            int iN = o0nVar.n();
            int iMo = o0nVar.mo();
            if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.oooo) {
                o0nVar.n(iN);
                int i = iN + iMo;
                o0nVar.o0(12);
                while (true) {
                    if (o0nVar.n() >= i) {
                        break;
                    }
                    int iN2 = o0nVar.n();
                    int iMo2 = o0nVar.mo();
                    if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.ooom) {
                        o0nVar.n(iN2);
                        int i2 = iN2 + iMo2;
                        o0nVar.o0(8);
                        ArrayList arrayList = new ArrayList();
                        while (o0nVar.n() < i2) {
                            o.InterfaceC0479o interfaceC0479oO = com.thinkup.basead.exoplayer.oo.o.om.o(o0nVar);
                            if (interfaceC0479oO != null) {
                                arrayList.add(interfaceC0479oO);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            return new com.thinkup.basead.exoplayer.on.o(arrayList);
                        }
                    } else {
                        o0nVar.o0(iMo2 - 8);
                    }
                }
                return null;
            }
            o0nVar.o0(iMo - 8);
        }
        return null;
    }

    private static com.thinkup.basead.exoplayer.on.o o(o0n o0nVar, int i) {
        o0nVar.o0(12);
        while (o0nVar.n() < i) {
            int iN = o0nVar.n();
            int iMo = o0nVar.mo();
            if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.ooom) {
                o0nVar.n(iN);
                int i2 = iN + iMo;
                o0nVar.o0(8);
                ArrayList arrayList = new ArrayList();
                while (o0nVar.n() < i2) {
                    o.InterfaceC0479o interfaceC0479oO = com.thinkup.basead.exoplayer.oo.o.om.o(o0nVar);
                    if (interfaceC0479oO != null) {
                        arrayList.add(interfaceC0479oO);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new com.thinkup.basead.exoplayer.on.o(arrayList);
            }
            o0nVar.o0(iMo - 8);
        }
        return null;
    }

    private static long o(o0n o0nVar) {
        o0nVar.n(8);
        o0nVar.o0(com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo()) != 0 ? 16 : 8);
        return o0nVar.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static n o(o0n o0nVar, int i, int i2, String str, com.thinkup.basead.exoplayer.o0.oo ooVar, boolean z) throws oo0 {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        com.thinkup.basead.exoplayer.o0.oo ooVar2;
        byte[] bArrCopyOfRange;
        String str2;
        List<byte[]> list;
        String str3;
        com.thinkup.basead.exoplayer.o0.oo ooVarO;
        int iOo;
        int iMn;
        int iNo;
        com.thinkup.basead.exoplayer.o0.oo ooVarO2;
        String str4;
        int i8;
        int i9;
        List list2;
        String str5;
        int iN;
        String str6;
        int i10;
        char c;
        com.thinkup.basead.exoplayer.o0.oo ooVar3 = ooVar;
        o0nVar.n(12);
        int iMo = o0nVar.mo();
        n nVar = new n(iMo);
        int i11 = 0;
        int i12 = 0;
        while (i12 < iMo) {
            int iN2 = o0nVar.n();
            int iMo2 = o0nVar.mo();
            boolean z2 = true;
            com.thinkup.basead.exoplayer.mn.o.o(iMo2 > 0 ? 1 : i11, "childAtomSize should be positive");
            int iMo3 = o0nVar.mo();
            List listSingletonList = null;
            if (iMo3 != com.thinkup.basead.exoplayer.oo.o.o.on && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.m0 && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.nmo && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.o0oo && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.mo && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.mm && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.mn && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oonm && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oonn) {
                if (iMo3 != com.thinkup.basead.exoplayer.oo.o.o.nm && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.nmm && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.o0n && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.ooo && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oon && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.omm && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.om0 && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.omo && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oo0m && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oo0n && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.o0o && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.o0m && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.nn && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.om0m) {
                    int i13 = com.thinkup.basead.exoplayer.oo.o.o.o00n;
                    if (iMo3 != i13 && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.o0nm && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.o0nn && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oo00 && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.oo0o) {
                        if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.om0o) {
                            nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i), "application/x-camera-motion", (String) null, (com.thinkup.basead.exoplayer.o0.oo) null);
                        }
                        i3 = i12;
                        i4 = iMo;
                        i5 = i11;
                        i6 = iN2;
                        i7 = iMo2;
                    } else {
                        o0nVar.n(iN2 + 16);
                        String str7 = "application/ttml+xml";
                        long j = Long.MAX_VALUE;
                        if (iMo3 != i13) {
                            if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.o0nm) {
                                int i14 = iMo2 - 16;
                                byte[] bArr = new byte[i14];
                                o0nVar.o(bArr, i11, i14);
                                listSingletonList = Collections.singletonList(bArr);
                                str7 = "application/x-quicktime-tx3g";
                            } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.o0nn) {
                                str7 = "application/x-mp4-vtt";
                            } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.oo00) {
                                j = 0;
                            } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.oo0o) {
                                nVar.oo = 1;
                                str7 = "application/x-mp4-cea-608";
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                        i3 = i12;
                        i6 = iN2;
                        i4 = iMo;
                        i7 = iMo2;
                        nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i), str7, (String) null, -1, 0, str, -1, (com.thinkup.basead.exoplayer.o0.oo) null, j, (List<byte[]>) listSingletonList);
                        i5 = 0;
                    }
                } else {
                    i3 = i12;
                    i6 = iN2;
                    i4 = iMo;
                    String str8 = str;
                    i7 = iMo2;
                    o0nVar.n(i6 + 16);
                    if (z) {
                        iOo = o0nVar.oo();
                        o0nVar.o0(6);
                    } else {
                        o0nVar.o0(8);
                        iOo = 0;
                    }
                    if (iOo == 0 || iOo == 1) {
                        int iOo2 = o0nVar.oo();
                        o0nVar.o0(6);
                        iMn = o0nVar.mn();
                        if (iOo == 1) {
                            o0nVar.o0(16);
                        }
                        iNo = iOo2;
                    } else {
                        if (iOo == 2) {
                            o0nVar.o0(16);
                            iMn = (int) Math.round(Double.longBitsToDouble(o0nVar.mm()));
                            iNo = o0nVar.no();
                            o0nVar.o0(20);
                        }
                        i5 = 0;
                    }
                    int iN3 = o0nVar.n();
                    if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.nmm) {
                        Pair<Integer, mn> pairM = m(o0nVar, i6, i7);
                        if (pairM != null) {
                            iMo3 = ((Integer) pairM.first).intValue();
                            ooVarO2 = ooVar3 == null ? null : ooVar3.o(((mn) pairM.second).m);
                            nVar.m[i3] = (mn) pairM.second;
                        } else {
                            ooVarO2 = ooVar3;
                        }
                        o0nVar.n(iN3);
                    } else {
                        ooVarO2 = ooVar3;
                    }
                    String str9 = "audio/raw";
                    if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.o0n) {
                        str4 = "audio/ac3";
                    } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.ooo) {
                        str4 = "audio/eac3";
                    } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.oon) {
                        str4 = "audio/vnd.dts";
                    } else if (iMo3 != com.thinkup.basead.exoplayer.oo.o.o.om0 && iMo3 != com.thinkup.basead.exoplayer.oo.o.o.omo) {
                        if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.omm) {
                            str4 = "audio/vnd.dts.hd;profile=lbr";
                        } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.oo0m) {
                            str4 = "audio/3gpp";
                        } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.oo0n) {
                            str4 = "audio/amr-wb";
                        } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.o0o || iMo3 == com.thinkup.basead.exoplayer.oo.o.o.o0m) {
                            str4 = "audio/raw";
                        } else if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.nn) {
                            str4 = "audio/mpeg";
                        } else {
                            str4 = iMo3 == com.thinkup.basead.exoplayer.oo.o.o.om0m ? "audio/alac" : null;
                        }
                    } else {
                        str4 = "audio/vnd.dts.hd";
                    }
                    int iIntValue = iMn;
                    int i15 = iN3;
                    int iIntValue2 = iNo;
                    byte[] bArr2 = null;
                    while (i15 - i6 < i7) {
                        o0nVar.n(i15);
                        int iMo4 = o0nVar.mo();
                        com.thinkup.basead.exoplayer.mn.o.o(iMo4 > 0 ? z2 : false, "childAtomSize should be positive");
                        int iMo5 = o0nVar.mo();
                        int i16 = com.thinkup.basead.exoplayer.oo.o.o.mmo;
                        int i17 = i15;
                        if (iMo5 == i16 || (z && iMo5 == com.thinkup.basead.exoplayer.oo.o.o.o00)) {
                            i8 = iMo4;
                            String str10 = str4;
                            i9 = i7;
                            list2 = null;
                            str5 = str9;
                            if (iMo5 != i16) {
                                iN = o0nVar.n();
                                while (true) {
                                    if (iN - i17 >= i8) {
                                        iN = -1;
                                        break;
                                    }
                                    o0nVar.n(iN);
                                    int iMo6 = o0nVar.mo();
                                    com.thinkup.basead.exoplayer.mn.o.o(iMo6 > 0, "childAtomSize should be positive");
                                    if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.mmo) {
                                        break;
                                    }
                                    iN += iMo6;
                                }
                            } else {
                                iN = i17;
                            }
                            if (iN != -1) {
                                Pair<String, byte[]> pairO0 = o0(o0nVar, iN);
                                str4 = (String) pairO0.first;
                                bArr2 = (byte[]) pairO0.second;
                                if ("audio/mp4a-latm".equals(str4)) {
                                    Pair<Integer, Integer> pairO = com.thinkup.basead.exoplayer.mn.o0.o(bArr2);
                                    iIntValue = ((Integer) pairO.first).intValue();
                                    iIntValue2 = ((Integer) pairO.second).intValue();
                                }
                            } else {
                                str4 = str10;
                            }
                        } else {
                            if (iMo5 == com.thinkup.basead.exoplayer.oo.o.o.oo0) {
                                o0nVar.n(i17 + 8);
                                nVar.n = com.thinkup.basead.exoplayer.m.o.o(o0nVar, Integer.toString(i), str8, ooVarO2);
                            } else if (iMo5 == com.thinkup.basead.exoplayer.oo.o.o.oom) {
                                o0nVar.n(i17 + 8);
                                nVar.n = com.thinkup.basead.exoplayer.m.o.m(o0nVar, Integer.toString(i), str8, ooVarO2);
                            } else {
                                if (iMo5 == com.thinkup.basead.exoplayer.oo.o.o.omn) {
                                    str6 = str4;
                                    i8 = iMo4;
                                    i9 = i7;
                                    i10 = i17;
                                    c = 65535;
                                    list2 = null;
                                    str5 = str9;
                                    nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i), str6, null, -1, iIntValue2, iIntValue, null, ooVarO2, str);
                                } else {
                                    i8 = iMo4;
                                    str6 = str4;
                                    i9 = i7;
                                    i10 = i17;
                                    c = 65535;
                                    list2 = null;
                                    str5 = str9;
                                    if (iMo5 == com.thinkup.basead.exoplayer.oo.o.o.om0m) {
                                        byte[] bArr3 = new byte[i8];
                                        o0nVar.n(i10);
                                        o0nVar.o(bArr3, 0, i8);
                                        bArr2 = bArr3;
                                    }
                                    str4 = str6;
                                    i17 = i10;
                                }
                                str4 = str6;
                                i17 = i10;
                            }
                            i8 = iMo4;
                            str6 = str4;
                            i9 = i7;
                            i10 = i17;
                            c = 65535;
                            list2 = null;
                            str5 = str9;
                            str4 = str6;
                            i17 = i10;
                        }
                        i15 = i17 + i8;
                        str9 = str5;
                        i7 = i9;
                        listSingletonList = list2;
                        z2 = true;
                        str8 = str;
                    }
                    String str11 = str4;
                    List list3 = listSingletonList;
                    int i18 = i7;
                    String str12 = str9;
                    if (nVar.n != null || str11 == null) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i), str11, (String) null, -1, iIntValue2, iIntValue, str12.equals(str11) ? 2 : -1, (List<byte[]>) (bArr2 == null ? list3 : Collections.singletonList(bArr2)), ooVarO2, str);
                    }
                    ooVar3 = ooVar;
                    i7 = i18;
                }
            } else {
                i3 = i12;
                i4 = iMo;
                i5 = i11;
                i6 = iN2;
                o0nVar.n(i6 + 16);
                o0nVar.o0(16);
                int iOo3 = o0nVar.oo();
                int iOo4 = o0nVar.oo();
                o0nVar.o0(50);
                int iN4 = o0nVar.n();
                if (iMo3 == com.thinkup.basead.exoplayer.oo.o.o.nmo) {
                    i7 = iMo2;
                    Pair<Integer, mn> pairM2 = m(o0nVar, i6, i7);
                    if (pairM2 != null) {
                        iMo3 = ((Integer) pairM2.first).intValue();
                        if (ooVar == null) {
                            ooVar3 = ooVar;
                            ooVarO = null;
                        } else {
                            ooVar3 = ooVar;
                            ooVarO = ooVar3.o(((mn) pairM2.second).m);
                        }
                        nVar.m[i3] = (mn) pairM2.second;
                    } else {
                        ooVar3 = ooVar;
                        ooVarO = ooVar3;
                    }
                    o0nVar.n(iN4);
                    ooVar2 = ooVarO;
                } else {
                    ooVar3 = ooVar;
                    i7 = iMo2;
                    ooVar2 = ooVar3;
                }
                int i19 = -1;
                float fNo = 1.0f;
                int i20 = i5;
                String str13 = null;
                List<byte[]> listSingletonList2 = null;
                byte[] bArr4 = null;
                while (iN4 - i6 < i7) {
                    o0nVar.n(iN4);
                    int iN5 = o0nVar.n();
                    int iMo7 = o0nVar.mo();
                    if (iMo7 == 0 && o0nVar.n() - i6 == i7) {
                        break;
                    }
                    com.thinkup.basead.exoplayer.mn.o.o(iMo7 > 0 ? 1 : i5, "childAtomSize should be positive");
                    int iMo8 = o0nVar.mo();
                    if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.mon) {
                        com.thinkup.basead.exoplayer.mn.o.m(str13 == null ? 1 : i5);
                        o0nVar.n(iN5 + 8);
                        com.thinkup.basead.exoplayer.n0.o oVarO = com.thinkup.basead.exoplayer.n0.o.o(o0nVar);
                        list = oVarO.o;
                        nVar.o0 = oVarO.m;
                        if (i20 == 0) {
                            fNo = oVarO.oo;
                        }
                        str3 = "video/avc";
                    } else if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.mm0) {
                        com.thinkup.basead.exoplayer.mn.o.m(str13 == null ? 1 : i5);
                        o0nVar.n(iN5 + 8);
                        com.thinkup.basead.exoplayer.n0.o0 o0VarO = com.thinkup.basead.exoplayer.n0.o0.o(o0nVar);
                        list = o0VarO.o;
                        nVar.o0 = o0VarO.m;
                        str3 = "video/hevc";
                    } else {
                        if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.om00) {
                            com.thinkup.basead.exoplayer.mn.o.m(str13 == null ? 1 : i5);
                            str2 = iMo3 == com.thinkup.basead.exoplayer.oo.o.o.oonm ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                        } else if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.n0) {
                            com.thinkup.basead.exoplayer.mn.o.m(str13 == null ? 1 : i5);
                            str2 = "video/3gpp";
                        } else {
                            if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.mmo) {
                                com.thinkup.basead.exoplayer.mn.o.m(str13 == null ? 1 : i5);
                                Pair<String, byte[]> pairO02 = o0(o0nVar, iN5);
                                String str14 = (String) pairO02.first;
                                listSingletonList2 = Collections.singletonList((byte[]) pairO02.second);
                                str13 = str14;
                            } else if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.o00m) {
                                o0nVar.n(iN5 + 8);
                                fNo = o0nVar.no() / o0nVar.no();
                                i20 = 1;
                            } else if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.oon0) {
                                int i21 = iN5 + 8;
                                while (true) {
                                    if (i21 - iN5 >= iMo7) {
                                        bArrCopyOfRange = null;
                                        break;
                                    }
                                    o0nVar.n(i21);
                                    int iMo9 = o0nVar.mo();
                                    if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.oono) {
                                        bArrCopyOfRange = Arrays.copyOfRange(o0nVar.o, i21, iMo9 + i21);
                                        break;
                                    }
                                    i21 += iMo9;
                                }
                                bArr4 = bArrCopyOfRange;
                            } else {
                                if (iMo8 == com.thinkup.basead.exoplayer.oo.o.o.oomn) {
                                    int iO0 = o0nVar.o0();
                                    o0nVar.o0(3);
                                    if (iO0 == 0) {
                                        int iO02 = o0nVar.o0();
                                        if (iO02 == 0) {
                                            i19 = i5;
                                        } else if (iO02 == 1) {
                                            i19 = 1;
                                        } else if (iO02 == 2) {
                                            i19 = 2;
                                        } else if (iO02 == 3) {
                                            i19 = 3;
                                        }
                                    }
                                }
                                iN4 += iMo7;
                            }
                            iN4 += iMo7;
                        }
                        str13 = str2;
                        iN4 += iMo7;
                    }
                    str13 = str3;
                    listSingletonList2 = list;
                    iN4 += iMo7;
                }
                if (str13 != null) {
                    nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i), str13, null, -1, -1, iOo3, iOo4, -1.0f, listSingletonList2, i2, fNo, bArr4, i19, null, ooVar2);
                }
            }
            o0nVar.n(i6 + i7);
            i12 = i3 + 1;
            i11 = i5;
            iMo = i4;
        }
        return nVar;
    }

    private static void o(o0n o0nVar, int i, int i2, int i3, int i4, String str, n nVar) {
        o0nVar.n(i2 + 16);
        String str2 = "application/ttml+xml";
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i != com.thinkup.basead.exoplayer.oo.o.o.o00n) {
            if (i == com.thinkup.basead.exoplayer.oo.o.o.o0nm) {
                int i5 = i3 - 16;
                byte[] bArr = new byte[i5];
                o0nVar.o(bArr, 0, i5);
                listSingletonList = Collections.singletonList(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == com.thinkup.basead.exoplayer.oo.o.o.o0nn) {
                str2 = "application/x-mp4-vtt";
            } else if (i == com.thinkup.basead.exoplayer.oo.o.o.oo00) {
                j = 0;
            } else if (i == com.thinkup.basead.exoplayer.oo.o.o.oo0o) {
                nVar.oo = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                throw new IllegalStateException();
            }
        }
        nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i4), str2, (String) null, -1, 0, str, -1, (com.thinkup.basead.exoplayer.o0.oo) null, j, (List<byte[]>) listSingletonList);
    }

    private static void o(o0n o0nVar, int i, int i2, int i3, int i4, int i5, com.thinkup.basead.exoplayer.o0.oo ooVar, n nVar, int i6) throws oo0 {
        int i7 = i2;
        com.thinkup.basead.exoplayer.o0.oo ooVarO = ooVar;
        o0nVar.n(i7 + 16);
        o0nVar.o0(16);
        int iOo = o0nVar.oo();
        int iOo2 = o0nVar.oo();
        o0nVar.o0(50);
        int iN = o0nVar.n();
        String str = null;
        int iIntValue = i;
        if (iIntValue == com.thinkup.basead.exoplayer.oo.o.o.nmo) {
            Pair<Integer, mn> pairM = m(o0nVar, i7, i3);
            if (pairM != null) {
                iIntValue = ((Integer) pairM.first).intValue();
                ooVarO = ooVarO == null ? null : ooVarO.o(((mn) pairM.second).m);
                nVar.m[i6] = (mn) pairM.second;
            }
            o0nVar.n(iN);
        }
        com.thinkup.basead.exoplayer.o0.oo ooVar2 = ooVarO;
        float fNo = 1.0f;
        List<byte[]> listSingletonList = null;
        byte[] bArrCopyOfRange = null;
        int i8 = -1;
        boolean z = false;
        while (iN - i7 < i3) {
            o0nVar.n(iN);
            int iN2 = o0nVar.n();
            int iMo = o0nVar.mo();
            if (iMo == 0 && o0nVar.n() - i7 == i3) {
                break;
            }
            com.thinkup.basead.exoplayer.mn.o.o(iMo > 0, "childAtomSize should be positive");
            int iMo2 = o0nVar.mo();
            if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.mon) {
                com.thinkup.basead.exoplayer.mn.o.m(str == null);
                o0nVar.n(iN2 + 8);
                com.thinkup.basead.exoplayer.n0.o oVarO = com.thinkup.basead.exoplayer.n0.o.o(o0nVar);
                listSingletonList = oVarO.o;
                nVar.o0 = oVarO.m;
                if (!z) {
                    fNo = oVarO.oo;
                }
                str = "video/avc";
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.mm0) {
                com.thinkup.basead.exoplayer.mn.o.m(str == null);
                o0nVar.n(iN2 + 8);
                com.thinkup.basead.exoplayer.n0.o0 o0VarO = com.thinkup.basead.exoplayer.n0.o0.o(o0nVar);
                listSingletonList = o0VarO.o;
                nVar.o0 = o0VarO.m;
                str = "video/hevc";
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.om00) {
                com.thinkup.basead.exoplayer.mn.o.m(str == null);
                str = iIntValue == com.thinkup.basead.exoplayer.oo.o.o.oonm ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.n0) {
                com.thinkup.basead.exoplayer.mn.o.m(str == null);
                str = "video/3gpp";
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.mmo) {
                com.thinkup.basead.exoplayer.mn.o.m(str == null);
                Pair<String, byte[]> pairO0 = o0(o0nVar, iN2);
                str = (String) pairO0.first;
                listSingletonList = Collections.singletonList((byte[]) pairO0.second);
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.o00m) {
                o0nVar.n(iN2 + 8);
                fNo = o0nVar.no() / o0nVar.no();
                z = true;
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.oon0) {
                int i9 = iN2 + 8;
                while (true) {
                    if (i9 - iN2 >= iMo) {
                        bArrCopyOfRange = null;
                        break;
                    }
                    o0nVar.n(i9);
                    int iMo3 = o0nVar.mo();
                    if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.oono) {
                        bArrCopyOfRange = Arrays.copyOfRange(o0nVar.o, i9, iMo3 + i9);
                        break;
                    }
                    i9 += iMo3;
                }
            } else if (iMo2 == com.thinkup.basead.exoplayer.oo.o.o.oomn) {
                int iO0 = o0nVar.o0();
                o0nVar.o0(3);
                if (iO0 == 0) {
                    int iO02 = o0nVar.o0();
                    if (iO02 == 0) {
                        i8 = 0;
                    } else if (iO02 == 1) {
                        i8 = 1;
                    } else if (iO02 == 2) {
                        i8 = 2;
                    } else if (iO02 == 3) {
                        i8 = 3;
                    }
                }
            }
            iN += iMo;
            i7 = i2;
        }
        if (str == null) {
            return;
        }
        nVar.n = com.thinkup.basead.exoplayer.no.o(Integer.toString(i4), str, null, -1, -1, iOo, iOo2, -1.0f, listSingletonList, i5, fNo, bArrCopyOfRange, i8, null, ooVar2);
    }

    private static Pair<long[], long[]> o(o.C0481o c0481o) {
        o.m mVarO0;
        if (c0481o != null && (mVarO0 = c0481o.o0(com.thinkup.basead.exoplayer.oo.o.o.n00)) != null) {
            o0n o0nVar = mVarO0.omo0;
            o0nVar.n(8);
            int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
            int iNo = o0nVar.no();
            long[] jArr = new long[iNo];
            long[] jArr2 = new long[iNo];
            for (int i = 0; i < iNo; i++) {
                jArr[i] = iO == 1 ? o0nVar.nm() : o0nVar.m0();
                jArr2[i] = iO == 1 ? o0nVar.mm() : o0nVar.mo();
                if (o0nVar.om() == 1) {
                    o0nVar.o0(2);
                } else {
                    throw new IllegalArgumentException("Unsupported media rate.");
                }
            }
            return Pair.create(jArr, jArr2);
        }
        return Pair.create(null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:240:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01c5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void o(com.thinkup.basead.exoplayer.mn.o0n r18, int r19, int r20, int r21, int r22, java.lang.String r23, boolean r24, com.thinkup.basead.exoplayer.o0.oo r25, com.thinkup.basead.exoplayer.oo.o.m.n r26, int r27) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.m.o(com.thinkup.basead.exoplayer.mn.o0n, int, int, int, int, java.lang.String, boolean, com.thinkup.basead.exoplayer.o0.oo, com.thinkup.basead.exoplayer.oo.o.m$n, int):void");
    }

    private static int o(o0n o0nVar, int i, int i2) {
        int iN = o0nVar.n();
        while (iN - i < i2) {
            o0nVar.n(iN);
            int iMo = o0nVar.mo();
            com.thinkup.basead.exoplayer.mn.o.o(iMo > 0, "childAtomSize should be positive");
            if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.mmo) {
                return iN;
            }
            iN += iMo;
        }
        return -1;
    }

    private static mn o(o0n o0nVar, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            o0nVar.n(i5);
            int iMo = o0nVar.mo();
            if (o0nVar.mo() == com.thinkup.basead.exoplayer.oo.o.o.nm0) {
                int iO = com.thinkup.basead.exoplayer.oo.o.o.o(o0nVar.mo());
                o0nVar.o0(1);
                if (iO == 0) {
                    o0nVar.o0(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iO0 = o0nVar.o0();
                    i3 = iO0 & 15;
                    i4 = (iO0 & 240) >> 4;
                }
                boolean z = o0nVar.o0() == 1;
                int iO02 = o0nVar.o0();
                byte[] bArr2 = new byte[16];
                o0nVar.o(bArr2, 0, 16);
                if (z && iO02 == 0) {
                    int iO03 = o0nVar.o0();
                    bArr = new byte[iO03];
                    o0nVar.o(bArr, 0, iO03);
                }
                return new mn(z, str, iO02, bArr2, i4, i3, bArr);
            }
            i5 += iMo;
        }
    }

    private static boolean o(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[m00.o(3, 0, length)] && jArr[m00.o(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }
}
