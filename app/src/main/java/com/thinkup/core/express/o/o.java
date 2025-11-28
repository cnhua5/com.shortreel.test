package com.thinkup.core.express.o;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.UByte;
import kotlin.io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class o {
    private static Map<Character, Character> m = null;
    private static Map<Character, Character> n = null;
    private static final String o = "o";
    private static char[] o0 = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    private static byte[] oo = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    static {
        HashMap map = new HashMap();
        n = map;
        map.put('v', 'A');
        n.put('S', 'B');
        n.put('o', 'C');
        n.put('a', 'D');
        n.put('j', 'E');
        n.put('c', 'F');
        n.put('7', 'G');
        n.put('d', 'H');
        n.put('R', 'I');
        n.put('z', 'J');
        n.put('p', 'K');
        n.put('W', 'L');
        n.put('i', 'M');
        n.put('f', 'N');
        n.put('G', 'O');
        n.put('y', 'P');
        n.put('N', 'Q');
        n.put('x', 'R');
        n.put('Z', 'S');
        n.put('n', 'T');
        n.put('V', 'U');
        n.put('5', 'V');
        n.put('k', 'W');
        n.put('+', 'X');
        n.put('D', 'Y');
        n.put('H', 'Z');
        n.put('L', 'a');
        n.put('Y', 'b');
        n.put('h', 'c');
        n.put('J', 'd');
        n.put('4', 'e');
        n.put('6', 'f');
        n.put('l', 'g');
        n.put('t', 'h');
        n.put('0', 'i');
        n.put('U', 'j');
        n.put('3', 'k');
        n.put('Q', 'l');
        n.put('r', 'm');
        n.put('g', 'n');
        n.put('E', 'o');
        n.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), 'p');
        n.put('q', 'q');
        n.put('8', 'r');
        n.put('s', 's');
        n.put('w', 't');
        n.put('/', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        n.put('X', 'v');
        n.put('M', 'w');
        n.put('e', 'x');
        n.put('B', 'y');
        n.put('A', 'z');
        n.put('T', '0');
        n.put('2', '1');
        n.put('F', '2');
        n.put('b', '3');
        n.put('9', '4');
        n.put('P', '5');
        n.put('1', '6');
        n.put('O', '7');
        n.put('I', '8');
        n.put('K', '9');
        n.put('m', '+');
        n.put('C', '/');
        HashMap map2 = new HashMap();
        m = map2;
        map2.put('A', 'v');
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
    }

    private o() {
    }

    public static String m(String str) {
        return m.o(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (r2 == (-1)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r1.write(r2 | ((r5 & 3) << 6));
        r2 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] n(java.lang.String r8) {
        /*
            byte[] r8 = r8.getBytes()
            int r0 = r8.length
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>(r0)
            r2 = 0
        Lb:
            if (r2 >= r0) goto L82
        Ld:
            byte[] r3 = com.thinkup.core.express.o.o.oo
            int r4 = r2 + 1
            r2 = r8[r2]
            r2 = r3[r2]
            r3 = -1
            if (r4 >= r0) goto L1d
            if (r2 == r3) goto L1b
            goto L1d
        L1b:
            r2 = r4
            goto Ld
        L1d:
            if (r2 == r3) goto L82
        L1f:
            byte[] r5 = com.thinkup.core.express.o.o.oo
            int r6 = r4 + 1
            r4 = r8[r4]
            r4 = r5[r4]
            if (r6 >= r0) goto L2e
            if (r4 == r3) goto L2c
            goto L2e
        L2c:
            r4 = r6
            goto L1f
        L2e:
            if (r4 == r3) goto L82
            int r2 = r2 << 2
            r5 = r4 & 48
            int r5 = r5 >>> 4
            r2 = r2 | r5
            r1.write(r2)
        L3a:
            int r2 = r6 + 1
            r5 = r8[r6]
            r6 = 61
            if (r5 != r6) goto L47
            byte[] r8 = r1.toByteArray()
            return r8
        L47:
            byte[] r7 = com.thinkup.core.express.o.o.oo
            r5 = r7[r5]
            if (r2 >= r0) goto L52
            if (r5 == r3) goto L50
            goto L52
        L50:
            r6 = r2
            goto L3a
        L52:
            if (r5 == r3) goto L82
            r4 = r4 & 15
            int r4 = r4 << 4
            r7 = r5 & 60
            int r7 = r7 >>> 2
            r4 = r4 | r7
            r1.write(r4)
        L60:
            int r4 = r2 + 1
            r2 = r8[r2]
            if (r2 != r6) goto L6b
            byte[] r8 = r1.toByteArray()
            return r8
        L6b:
            byte[] r7 = com.thinkup.core.express.o.o.oo
            r2 = r7[r2]
            if (r4 >= r0) goto L76
            if (r2 == r3) goto L74
            goto L76
        L74:
            r2 = r4
            goto L60
        L76:
            if (r2 == r3) goto L82
            r3 = r5 & 3
            int r3 = r3 << 6
            r2 = r2 | r3
            r1.write(r2)
            r2 = r4
            goto Lb
        L82:
            byte[] r8 = r1.toByteArray()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.express.o.o.n(java.lang.String):byte[]");
    }

    private static String o(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i2 = i + 1;
            byte b = bArr[i];
            int i3 = b & UByte.MAX_VALUE;
            if (i2 == length) {
                stringBuffer.append(o0[i3 >>> 2]);
                stringBuffer.append(o0[(b & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i4 = i + 2;
            byte b2 = bArr[i2];
            if (i4 == length) {
                stringBuffer.append(o0[i3 >>> 2]);
                stringBuffer.append(o0[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
                stringBuffer.append(o0[(b2 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            i += 3;
            byte b3 = bArr[i4];
            stringBuffer.append(o0[i3 >>> 2]);
            stringBuffer.append(o0[((b & 3) << 4) | ((b2 & 240) >>> 4)]);
            stringBuffer.append(o0[((b2 & 15) << 2) | ((b3 & 192) >>> 6)]);
            stringBuffer.append(o0[b3 & 63]);
        }
        return stringBuffer.toString();
    }

    public static String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return m.m(str);
    }
}
