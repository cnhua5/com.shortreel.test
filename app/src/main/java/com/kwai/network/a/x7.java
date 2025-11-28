package com.kwai.network.a;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class x7 {
    public static final Charset a = Charset.forName("ISO-8859-1");

    public static class a {
        public static final a c = new a(false, false);
        public static final int[] d;
        public static final int[] e;
        public final boolean a;
        public final boolean b;

        static {
            int i = 0;
            new a(true, false);
            int[] iArr = new int[256];
            d = iArr;
            e = new int[256];
            Arrays.fill(iArr, -1);
            int i2 = 0;
            while (true) {
                char[] cArr = b.f;
                if (i2 >= cArr.length) {
                    break;
                }
                d[cArr[i2]] = i2;
                i2++;
            }
            d[61] = -2;
            Arrays.fill(e, -1);
            while (true) {
                char[] cArr2 = b.g;
                if (i >= cArr2.length) {
                    e[61] = -2;
                    return;
                } else {
                    e[cArr2[i]] = i;
                    i++;
                }
            }
        }

        public a(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }
    }

    public static class b {
        public static final b e = new b(false, null, -1, true);
        public static final char[] f;
        public static final char[] g;
        public final byte[] a;
        public final int b;
        public final boolean c;
        public final boolean d;

        static {
            new b(true, null, -1, false);
            f = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
            g = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_'};
        }

        public b(boolean z, byte[] bArr, int i, boolean z2) {
            this.c = z;
            this.a = bArr;
            this.b = i;
            this.d = z2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bc, code lost:
    
        if (r13 != 18) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.x7.a(java.lang.String):java.lang.String");
    }

    public static String b(String str) {
        int length;
        int i;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("sDAkk/dS");
        b bVar = b.e;
        byte[] bytes = str.getBytes();
        bVar.getClass();
        int length2 = bytes.length;
        if (bVar.d) {
            length = ((length2 + 2) / 3) * 4;
        } else {
            int i2 = length2 % 3;
            length = ((length2 / 3) * 4) + (i2 == 0 ? 0 : i2 + 1);
        }
        int i3 = bVar.b;
        if (i3 > 0) {
            length += ((length - 1) / i3) * bVar.a.length;
        }
        byte[] bArrCopyOf = new byte[length];
        int length3 = bytes.length;
        char[] cArr = bVar.c ? b.g : b.f;
        int i4 = (length3 / 3) * 3;
        if (i3 <= 0 || i4 <= (i = (i3 / 4) * 3)) {
            i = i4;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            int iMin = Math.min(i5 + i, i4);
            int i7 = i5;
            int i8 = i6;
            while (i7 < iMin) {
                int i9 = i7 + 2;
                byte[] bArr = bytes;
                int i10 = ((bArr[i7 + 1] & UByte.MAX_VALUE) << 8) | ((bytes[i7] & UByte.MAX_VALUE) << 16);
                i7 += 3;
                int i11 = i10 | (bArr[i9] & UByte.MAX_VALUE);
                bArrCopyOf[i8] = (byte) cArr[(i11 >>> 18) & 63];
                bArrCopyOf[i8 + 1] = (byte) cArr[(i11 >>> 12) & 63];
                int i12 = i8 + 3;
                bArrCopyOf[i8 + 2] = (byte) cArr[(i11 >>> 6) & 63];
                i8 += 4;
                bArrCopyOf[i12] = (byte) cArr[i11 & 63];
                bytes = bArr;
            }
            byte[] bArr2 = bytes;
            int i13 = ((iMin - i5) / 3) * 4;
            i6 += i13;
            if (i13 == bVar.b && iMin < length3) {
                byte[] bArr3 = bVar.a;
                int length4 = bArr3.length;
                int i14 = 0;
                while (i14 < length4) {
                    bArrCopyOf[i6] = bArr3[i14];
                    i14++;
                    i6++;
                }
            }
            i5 = iMin;
            bytes = bArr2;
        }
        byte[] bArr4 = bytes;
        if (i5 < length3) {
            int i15 = i5 + 1;
            int i16 = bArr4[i5] & UByte.MAX_VALUE;
            int i17 = i6 + 1;
            bArrCopyOf[i6] = (byte) cArr[i16 >> 2];
            if (i15 == length3) {
                int i18 = i6 + 2;
                bArrCopyOf[i17] = (byte) cArr[(i16 << 4) & 63];
                if (bVar.d) {
                    int i19 = i6 + 3;
                    bArrCopyOf[i18] = Base64.padSymbol;
                    i6 += 4;
                    bArrCopyOf[i19] = Base64.padSymbol;
                } else {
                    i6 = i18;
                }
            } else {
                int i20 = bArr4[i15] & UByte.MAX_VALUE;
                bArrCopyOf[i17] = (byte) cArr[((i16 << 4) & 63) | (i20 >> 4)];
                int i21 = i6 + 3;
                bArrCopyOf[i6 + 2] = (byte) cArr[(i20 << 2) & 63];
                if (bVar.d) {
                    i6 += 4;
                    bArrCopyOf[i21] = Base64.padSymbol;
                } else {
                    i6 = i21;
                }
            }
        }
        if (i6 != length) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
        }
        sb.append(new String(bArrCopyOf, j8.b));
        return sb.toString();
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("sDAkk/dS");
    }
}
