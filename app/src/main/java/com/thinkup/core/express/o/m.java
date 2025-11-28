package com.thinkup.core.express.o;

import java.util.HashMap;
import java.util.Map;
import kotlin.UByte;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class m {
    private static Map<Character, Character> m = null;
    private static Map<Character, Character> n = null;
    public static final int o = 256;
    private static final char[] o0;
    private static final char om = '=';
    private static final byte[] on;
    private static char[] oo;

    static {
        char[] cArr = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        o0 = cArr;
        HashMap map = new HashMap();
        m = map;
        map.put('A', 'v');
        m.put('B', 'S');
        m.put('C', 'o');
        m.put('D', 'a');
        m.put('E', 'j');
        m.put('F', 'c');
        m.put('G', '7');
        m.put('H', 'd');
        m.put('I', 'R');
        m.put('J', 'z');
        m.put('K', 'p');
        m.put('L', 'W');
        m.put('M', 'i');
        m.put('N', 'f');
        m.put('O', 'G');
        m.put('P', 'y');
        m.put('Q', 'N');
        m.put('R', 'x');
        m.put('S', 'Z');
        m.put('T', 'n');
        m.put('U', 'V');
        m.put('V', '5');
        m.put('W', 'k');
        m.put('X', '+');
        m.put('Y', 'D');
        m.put('Z', 'H');
        m.put('a', 'L');
        m.put('b', 'Y');
        m.put('c', 'h');
        m.put('d', 'J');
        m.put('e', '4');
        m.put('f', '6');
        m.put('g', 'l');
        m.put('h', 't');
        m.put('i', '0');
        m.put('j', 'U');
        m.put('k', '3');
        m.put('l', 'Q');
        m.put('m', 'r');
        m.put('n', 'g');
        m.put('o', 'E');
        m.put('p', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        m.put('q', 'q');
        m.put('r', '8');
        m.put('s', 's');
        m.put('t', 'w');
        m.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), '/');
        m.put('v', 'X');
        m.put('w', 'M');
        m.put('x', 'e');
        m.put('y', 'B');
        m.put('z', 'A');
        m.put('0', 'T');
        m.put('1', '2');
        m.put('2', 'F');
        m.put('3', 'b');
        m.put('4', '9');
        m.put('5', 'P');
        m.put('6', '1');
        m.put('7', 'O');
        m.put('8', 'I');
        m.put('9', 'K');
        m.put('+', 'm');
        m.put('/', 'C');
        oo = new char[cArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            char[] cArr2 = o0;
            if (i2 >= cArr2.length) {
                break;
            }
            oo[i2] = m.get(Character.valueOf(cArr2[i2])).charValue();
            i2++;
        }
        on = new byte[128];
        int i3 = 0;
        while (true) {
            byte[] bArr = on;
            if (i3 >= bArr.length) {
                break;
            }
            bArr[i3] = 127;
            i3++;
        }
        while (true) {
            char[] cArr3 = oo;
            if (i >= cArr3.length) {
                return;
            }
            on[cArr3[i]] = (byte) i;
            i++;
        }
    }

    public static String m(String str) {
        byte[] bytes = str.getBytes();
        return o(bytes, bytes.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:2:0x0000, B:5:0x0009, B:7:0x0019, B:9:0x001d, B:13:0x002c, B:15:0x0032, B:17:0x0037, B:23:0x004c, B:19:0x003d, B:21:0x0044, B:10:0x0023, B:27:0x0055), top: B:31:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] n(java.lang.String r13) {
        /*
            int r0 = r13.length()     // Catch: java.lang.Exception -> L5b
            r1 = 259(0x103, float:3.63E-43)
            if (r0 >= r1) goto L9
            r1 = r0
        L9:
            char[] r1 = new char[r1]     // Catch: java.lang.Exception -> L5b
            int r2 = r0 >> 2
            int r2 = r2 * 3
            int r2 = r2 + 3
            byte[] r3 = new byte[r2]     // Catch: java.lang.Exception -> L5b
            r4 = 0
            r5 = r4
            r6 = r5
            r7 = r6
        L17:
            if (r5 >= r0) goto L52
            int r8 = r5 + 256
            if (r8 > r0) goto L23
            r13.getChars(r5, r8, r1, r7)     // Catch: java.lang.Exception -> L5b
            int r5 = r7 + 256
            goto L29
        L23:
            r13.getChars(r5, r0, r1, r7)     // Catch: java.lang.Exception -> L5b
            int r5 = r0 - r5
            int r5 = r5 + r7
        L29:
            r9 = r7
        L2a:
            if (r7 >= r5) goto L4f
            char r10 = r1[r7]     // Catch: java.lang.Exception -> L5b
            r11 = 61
            if (r10 == r11) goto L3d
            byte[] r11 = com.thinkup.core.express.o.m.on     // Catch: java.lang.Exception -> L5b
            int r12 = r11.length     // Catch: java.lang.Exception -> L5b
            if (r10 >= r12) goto L4c
            r11 = r11[r10]     // Catch: java.lang.Exception -> L5b
            r12 = 127(0x7f, float:1.78E-43)
            if (r11 == r12) goto L4c
        L3d:
            int r11 = r9 + 1
            r1[r9] = r10     // Catch: java.lang.Exception -> L5b
            r9 = 4
            if (r11 != r9) goto L4b
            int r9 = o(r1, r3, r6)     // Catch: java.lang.Exception -> L5b
            int r6 = r6 + r9
            r9 = r4
            goto L4c
        L4b:
            r9 = r11
        L4c:
            int r7 = r7 + 1
            goto L2a
        L4f:
            r5 = r8
            r7 = r9
            goto L17
        L52:
            if (r6 != r2) goto L55
            return r3
        L55:
            byte[] r13 = new byte[r6]     // Catch: java.lang.Exception -> L5b
            java.lang.System.arraycopy(r3, r4, r13, r4, r6)     // Catch: java.lang.Exception -> L5b
            return r13
        L5b:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.express.o.m.n(java.lang.String):byte[]");
    }

    private static int o(char[] cArr, byte[] bArr, int i) {
        try {
            char c = cArr[3];
            char c2 = c == '=' ? (char) 2 : (char) 3;
            char c3 = cArr[2];
            if (c3 == '=') {
                c2 = 1;
            }
            byte[] bArr2 = on;
            byte b = bArr2[cArr[0]];
            byte b2 = bArr2[cArr[1]];
            byte b3 = bArr2[c3];
            byte b4 = bArr2[c];
            if (c2 == 2) {
                bArr[i] = (byte) ((3 & (b2 >> 4)) | ((b << 2) & 252));
                bArr[i + 1] = (byte) (((b2 << 4) & 240) | ((b3 >> 2) & 15));
                return 2;
            }
            if (c2 != 3) {
                bArr[i] = (byte) (((b2 >> 4) & 3) | ((b << 2) & 252));
                return 1;
            }
            bArr[i] = (byte) (((b << 2) & 252) | ((b2 >> 4) & 3));
            bArr[i + 1] = (byte) (((b2 << 4) & 240) | ((b3 >> 2) & 15));
            bArr[i + 2] = (byte) (((b3 << 6) & 192) | (b4 & 63));
            return 3;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:3:0x0001, B:4:0x000f, B:6:0x0013, B:8:0x0019, B:10:0x001e, B:16:0x0032, B:12:0x0024, B:14:0x002a, B:19:0x0038), top: B:23:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] o(char[] r11, int r12, int r13) {
        /*
            r0 = 4
            char[] r1 = new char[r0]     // Catch: java.lang.Exception -> L3e
            int r2 = r13 >> 2
            int r2 = r2 * 3
            int r2 = r2 + 3
            byte[] r3 = new byte[r2]     // Catch: java.lang.Exception -> L3e
            r4 = 0
            r5 = r12
            r6 = r4
            r7 = r6
        Lf:
            int r8 = r12 + r13
            if (r5 >= r8) goto L35
            char r8 = r11[r5]     // Catch: java.lang.Exception -> L3e
            r9 = 61
            if (r8 == r9) goto L24
            byte[] r9 = com.thinkup.core.express.o.m.on     // Catch: java.lang.Exception -> L3e
            int r10 = r9.length     // Catch: java.lang.Exception -> L3e
            if (r8 >= r10) goto L32
            r9 = r9[r8]     // Catch: java.lang.Exception -> L3e
            r10 = 127(0x7f, float:1.78E-43)
            if (r9 == r10) goto L32
        L24:
            int r9 = r7 + 1
            r1[r7] = r8     // Catch: java.lang.Exception -> L3e
            if (r9 != r0) goto L31
            int r7 = o(r1, r3, r6)     // Catch: java.lang.Exception -> L3e
            int r6 = r6 + r7
            r7 = r4
            goto L32
        L31:
            r7 = r9
        L32:
            int r5 = r5 + 1
            goto Lf
        L35:
            if (r6 != r2) goto L38
            return r3
        L38:
            byte[] r11 = new byte[r6]     // Catch: java.lang.Exception -> L3e
            java.lang.System.arraycopy(r3, r4, r11, r4, r6)     // Catch: java.lang.Exception -> L3e
            return r11
        L3e:
            r11 = 0
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.express.o.m.o(char[], int, int):byte[]");
    }

    public static String o(String str) {
        byte[] bArrN = n(str);
        if (bArrN == null || bArrN.length <= 0) {
            return null;
        }
        return new String(bArrN);
    }

    private static String o(byte[] bArr) {
        return o(bArr, bArr.length);
    }

    private static String o(byte[] bArr, int i) {
        if (i <= 0) {
            return "";
        }
        try {
            char[] cArr = new char[((i / 3) << 2) + 4];
            int i2 = 0;
            int i3 = 0;
            while (i >= 3) {
                int i4 = ((bArr[i2] & UByte.MAX_VALUE) << 16) + ((bArr[i2 + 1] & UByte.MAX_VALUE) << 8) + (bArr[i2 + 2] & UByte.MAX_VALUE);
                char[] cArr2 = oo;
                cArr[i3] = cArr2[i4 >> 18];
                cArr[i3 + 1] = cArr2[(i4 >> 12) & 63];
                int i5 = i3 + 3;
                cArr[i3 + 2] = cArr2[(i4 >> 6) & 63];
                i3 += 4;
                cArr[i5] = cArr2[i4 & 63];
                i2 += 3;
                i -= 3;
            }
            if (i == 1) {
                int i6 = bArr[i2] & UByte.MAX_VALUE;
                char[] cArr3 = oo;
                cArr[i3] = cArr3[i6 >> 2];
                cArr[i3 + 1] = cArr3[(i6 << 4) & 63];
                int i7 = i3 + 3;
                cArr[i3 + 2] = om;
                i3 += 4;
                cArr[i7] = om;
            } else if (i == 2) {
                int i8 = ((bArr[i2] & UByte.MAX_VALUE) << 8) + (bArr[i2 + 1] & UByte.MAX_VALUE);
                char[] cArr4 = oo;
                cArr[i3] = cArr4[i8 >> 10];
                cArr[i3 + 1] = cArr4[(i8 >> 4) & 63];
                int i9 = i3 + 3;
                cArr[i3 + 2] = cArr4[(i8 << 2) & 63];
                i3 += 4;
                cArr[i9] = om;
            }
            return new String(cArr, 0, i3);
        } catch (Exception unused) {
            return null;
        }
    }
}
