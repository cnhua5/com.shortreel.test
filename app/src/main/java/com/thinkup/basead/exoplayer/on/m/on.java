package com.thinkup.basead.exoplayer.on.m;

import android.util.Log;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o0n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class on implements com.thinkup.basead.exoplayer.on.m {
    private static final int m0 = 8;
    private static final int mm = 64;
    private static final int mn = 2;
    private static final int mo = 4;
    public static final int n = 10;
    private static final int n0 = 1;
    private static final int nm = 1;
    private static final int nn = 2;
    private static final int no = 0;
    private static final String o0 = "Id3Decoder";
    private static final int o00 = 3;
    private static final int om = 64;
    private static final int on = 32;
    private static final int oo = 128;
    private final o o0o;
    public static final o o = new o() { // from class: com.thinkup.basead.exoplayer.on.m.on.1
        @Override // com.thinkup.basead.exoplayer.on.m.on.o
        public final boolean o(int i, int i2, int i3, int i4, int i5) {
            return false;
        }
    };
    public static final int m = m00.om("ID3");

    public static final class m {
        private final boolean m;
        private final int n;
        private final int o;

        public m(int i, boolean z, int i2) {
            this.o = i;
            this.m = z;
            this.n = i2;
        }
    }

    public interface o {
        boolean o(int i, int i2, int i3, int i4, int i5);
    }

    public on() {
        this(null);
    }

    private static int m(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static mm n(o0n o0nVar, int i) {
        byte[] bArr = new byte[i];
        o0nVar.o(bArr, 0, i);
        int iM = m(bArr, 0);
        return new mm(new String(bArr, 0, iM, "ISO-8859-1"), m(bArr, iM + 1, i));
    }

    private static om o0(o0n o0nVar, int i) {
        int iO0 = o0nVar.o0();
        String strO = o(iO0);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o0nVar.o(bArr, 0, i2);
        int iM = m(bArr, 0);
        String str = new String(bArr, 0, iM, "ISO-8859-1");
        int i3 = iM + 1;
        int iO = o(bArr, i3, iO0);
        String strO2 = o(bArr, i3, iO, strO);
        int iM2 = iO + m(iO0);
        int iO2 = o(bArr, iM2, iO0);
        return new om(str, strO2, o(bArr, iM2, iO2, strO), m(bArr, iO2 + m(iO0), i2));
    }

    private static int om(o0n o0nVar, int i) {
        byte[] bArr = o0nVar.o;
        int iN = o0nVar.n();
        while (true) {
            int i2 = iN + 1;
            if (i2 >= i) {
                return i;
            }
            if ((bArr[iN] & UByte.MAX_VALUE) == 255 && bArr[i2] == 0) {
                System.arraycopy(bArr, iN + 2, bArr, i2, (i - iN) - 2);
                i--;
            }
            iN = i2;
        }
    }

    private static oo oo(o0n o0nVar, int i) {
        if (i < 4) {
            return null;
        }
        int iO0 = o0nVar.o0();
        String strO = o(iO0);
        byte[] bArr = new byte[3];
        o0nVar.o(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        o0nVar.o(bArr2, 0, i2);
        int iO = o(bArr2, 0, iO0);
        String str2 = new String(bArr2, 0, iO, strO);
        int iM = iO + m(iO0);
        return new oo(str, str2, o(bArr2, iM, o(bArr2, iM, iO0), strO));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    @Override // com.thinkup.basead.exoplayer.on.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.basead.exoplayer.on.o o(com.thinkup.basead.exoplayer.on.oo r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.on.m.on.o(com.thinkup.basead.exoplayer.on.oo):com.thinkup.basead.exoplayer.on.o");
    }

    private on(o oVar) {
        this.o0o = oVar;
    }

    private static n0 m(o0n o0nVar, int i) {
        if (i <= 0) {
            return null;
        }
        int iO0 = o0nVar.o0();
        String strO = o(iO0);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o0nVar.o(bArr, 0, i2);
        int iO = o(bArr, 0, iO0);
        String str = new String(bArr, 0, iO, strO);
        int iM = iO + m(iO0);
        return new n0("WXXX", str, o(bArr, iM, m(bArr, iM), "ISO-8859-1"));
    }

    private static com.thinkup.basead.exoplayer.on.m.m n(o0n o0nVar, int i, String str) {
        byte[] bArr = new byte[i];
        o0nVar.o(bArr, 0, i);
        return new com.thinkup.basead.exoplayer.on.m.m(str, bArr);
    }

    private static n0 m(o0n o0nVar, int i, String str) {
        byte[] bArr = new byte[i];
        o0nVar.o(bArr, 0, i);
        return new n0(str, null, new String(bArr, 0, m(bArr, 0), "ISO-8859-1"));
    }

    private static o0 m(o0n o0nVar, int i, int i2, boolean z, int i3, o oVar) throws Throwable {
        int iN = o0nVar.n();
        int iM = m(o0nVar.o, iN);
        String str = new String(o0nVar.o, iN, iM - iN, "ISO-8859-1");
        o0nVar.n(iM + 1);
        int iO0 = o0nVar.o0();
        boolean z2 = (iO0 & 2) != 0;
        boolean z3 = (iO0 & 1) != 0;
        int iO02 = o0nVar.o0();
        String[] strArr = new String[iO02];
        for (int i4 = 0; i4 < iO02; i4++) {
            int iN2 = o0nVar.n();
            int iM2 = m(o0nVar.o, iN2);
            strArr[i4] = new String(o0nVar.o, iN2, iM2 - iN2, "ISO-8859-1");
            o0nVar.n(iM2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i5 = iN + i;
        while (o0nVar.n() < i5) {
            m0 m0VarO = o(i2, o0nVar, z, i3, oVar);
            if (m0VarO != null) {
                arrayList.add(m0VarO);
            }
        }
        m0[] m0VarArr = new m0[arrayList.size()];
        arrayList.toArray(m0VarArr);
        return new o0(str, z2, z3, strArr, m0VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.thinkup.basead.exoplayer.on.o o(byte[] r13, int r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.on.m.on.o(byte[], int):com.thinkup.basead.exoplayer.on.o");
    }

    private static int m(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    private static byte[] m(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return new byte[0];
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    private static m o(o0n o0nVar) {
        if (o0nVar.o() < 10) {
            Log.w(o0, "Data too short to be an ID3 tag");
            return null;
        }
        int iOn = o0nVar.on();
        if (iOn != m) {
            Log.w(o0, "Unexpected first three bytes of ID3 tag header: ".concat(String.valueOf(iOn)));
            return null;
        }
        int iO0 = o0nVar.o0();
        o0nVar.o0(1);
        int iO02 = o0nVar.o0();
        int iN0 = o0nVar.n0();
        if (iO0 == 2) {
            if ((iO02 & 64) != 0) {
                Log.w(o0, "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iO0 == 3) {
            if ((iO02 & 64) != 0) {
                int iMo = o0nVar.mo();
                o0nVar.o0(iMo);
                iN0 -= iMo + 4;
            }
        } else {
            if (iO0 != 4) {
                Log.w(o0, "Skipped ID3 tag with unsupported majorVersion=".concat(String.valueOf(iO0)));
                return null;
            }
            if ((iO02 & 64) != 0) {
                int iN02 = o0nVar.n0();
                o0nVar.o0(iN02 - 4);
                iN0 -= iN02;
            }
            if ((iO02 & 16) != 0) {
                iN0 -= 10;
            }
        }
        return new m(iO0, iO0 < 4 && (iO02 & 128) != 0, iN0);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r3
  0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean o(com.thinkup.basead.exoplayer.mn.o0n r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.n()
        L8:
            int r3 = r1.o()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lae
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r1.mo()     // Catch: java.lang.Throwable -> L22
            long r8 = r1.m0()     // Catch: java.lang.Throwable -> L22
            int r10 = r1.oo()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb2
        L25:
            int r7 = r1.on()     // Catch: java.lang.Throwable -> L22
            int r8 = r1.on()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = r6
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.n(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4e
            r1.n(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7e
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = r4
            goto L77
        L76:
            r3 = r6
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L7c
            goto L8e
        L7c:
            r4 = r6
            goto L8e
        L7e:
            if (r0 != r3) goto L8c
            r3 = r10 & 32
            if (r3 == 0) goto L86
            r3 = r4
            goto L87
        L86:
            r3 = r6
        L87:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L7c
            goto L8e
        L8c:
            r3 = r6
            r4 = r3
        L8e:
            if (r4 == 0) goto L92
            int r3 = r3 + 4
        L92:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L9b
            r1.n(r2)
            return r6
        L9b:
            int r3 = r1.o()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La8
            r1.n(r2)
            return r6
        La8:
            int r3 = (int) r8
            r1.o0(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lae:
            r1.n(r2)
            return r4
        Lb2:
            r1.n(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.on.m.on.o(com.thinkup.basead.exoplayer.mn.o0n, int, int, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02df A[Catch: all -> 0x0272, UnsupportedEncodingException -> 0x02d8, TryCatch #2 {all -> 0x0272, blocks: (B:135:0x023f, B:154:0x029d, B:158:0x02b2, B:160:0x02bc, B:169:0x02fd, B:166:0x02df, B:168:0x02f9, B:180:0x033c), top: B:225:0x0218 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03c2 A[Catch: UnsupportedEncodingException -> 0x02d9, all -> 0x03bf, TRY_LEAVE, TryCatch #8 {UnsupportedEncodingException -> 0x02d9, blocks: (B:200:0x03ba, B:203:0x03c2), top: B:232:0x03a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0124  */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31, types: [com.thinkup.basead.exoplayer.mn.o0n] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.thinkup.basead.exoplayer.on.m.m0 o(int r22, com.thinkup.basead.exoplayer.mn.o0n r23, boolean r24, int r25, com.thinkup.basead.exoplayer.on.m.on.o r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.on.m.on.o(int, com.thinkup.basead.exoplayer.mn.o0n, boolean, int, com.thinkup.basead.exoplayer.on.m.on$o):com.thinkup.basead.exoplayer.on.m.m0");
    }

    private static mn o(o0n o0nVar, int i) {
        if (i <= 0) {
            return null;
        }
        int iO0 = o0nVar.o0();
        String strO = o(iO0);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o0nVar.o(bArr, 0, i2);
        int iO = o(bArr, 0, iO0);
        String str = new String(bArr, 0, iO, strO);
        int iM = iO + m(iO0);
        return new mn("TXXX", str, o(bArr, iM, o(bArr, iM, iO0), strO));
    }

    private static mn o(o0n o0nVar, int i, String str) {
        if (i <= 0) {
            return null;
        }
        int iO0 = o0nVar.o0();
        String strO = o(iO0);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        o0nVar.o(bArr, 0, i2);
        return new mn(str, null, new String(bArr, 0, o(bArr, 0, iO0), strO));
    }

    private static com.thinkup.basead.exoplayer.on.m.o o(o0n o0nVar, int i, int i2) {
        int iM;
        String strO0;
        int iO0 = o0nVar.o0();
        String strO = o(iO0);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        o0nVar.o(bArr, 0, i3);
        if (i2 == 2) {
            strO0 = "image/" + m00.o0(new String(bArr, 0, 3, "ISO-8859-1"));
            if ("image/jpg".equals(strO0)) {
                strO0 = "image/jpeg";
            }
            iM = 2;
        } else {
            iM = m(bArr, 0);
            strO0 = m00.o0(new String(bArr, 0, iM, "ISO-8859-1"));
            if (strO0.indexOf(47) == -1) {
                strO0 = "image/".concat(strO0);
            }
        }
        int i4 = bArr[iM + 1] & UByte.MAX_VALUE;
        int i5 = iM + 2;
        int iO = o(bArr, i5, iO0);
        return new com.thinkup.basead.exoplayer.on.m.o(strO0, new String(bArr, i5, iO - i5, strO), i4, m(bArr, iO + m(iO0), i3));
    }

    private static n o(o0n o0nVar, int i, int i2, boolean z, int i3, o oVar) throws Throwable {
        int iN = o0nVar.n();
        int iM = m(o0nVar.o, iN);
        String str = new String(o0nVar.o, iN, iM - iN, "ISO-8859-1");
        o0nVar.n(iM + 1);
        int iMo = o0nVar.mo();
        int iMo2 = o0nVar.mo();
        long jM0 = o0nVar.m0();
        if (jM0 == 4294967295L) {
            jM0 = -1;
        }
        long jM02 = o0nVar.m0();
        long j = jM02 == 4294967295L ? -1L : jM02;
        ArrayList arrayList = new ArrayList();
        int i4 = iN + i;
        while (o0nVar.n() < i4) {
            m0 m0VarO = o(i2, o0nVar, z, i3, oVar);
            if (m0VarO != null) {
                arrayList.add(m0VarO);
            }
        }
        m0[] m0VarArr = new m0[arrayList.size()];
        arrayList.toArray(m0VarArr);
        return new n(str, iMo, iMo2, jM0, j, m0VarArr);
    }

    private static String o(int i) {
        if (i == 1) {
            return "UTF-16";
        }
        if (i == 2) {
            return "UTF-16BE";
        }
        if (i != 3) {
            return "ISO-8859-1";
        }
        return "UTF-8";
    }

    private static String o(int i, int i2, int i3, int i4, int i5) {
        if (i == 2) {
            return String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int o(byte[] bArr, int i, int i2) {
        int iM = m(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iM;
        }
        while (iM < bArr.length - 1) {
            if (iM % 2 == 0 && bArr[iM + 1] == 0) {
                return iM;
            }
            iM = m(bArr, iM + 1);
        }
        return bArr.length;
    }

    private static String o(byte[] bArr, int i, int i2, String str) {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, str);
        }
        return "";
    }
}
