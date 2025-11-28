package com.thinkup.core.common.no.m.o.oo;

import java.io.IOException;

/* loaded from: classes7.dex */
public final class oo {
    static final int m = 16384;
    static final byte m0 = 5;
    static final byte mm = 7;
    static final byte mn = 8;
    static final byte mo = 6;
    static final byte n = 0;
    static final byte n0 = 9;
    static final byte nm = 1;
    static final byte nn = 1;
    static final byte no = 0;
    static final byte o0 = 1;
    static final byte o00 = 4;
    static final byte o0m = 8;
    static final byte o0n = 32;
    static final byte o0o = 4;
    static final byte om = 3;
    static final byte on = 4;
    static final byte oo = 2;
    static final byte oo0 = 32;
    static final com.thinkup.core.common.no.n.om o = com.thinkup.core.common.no.n.om.o("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] oon = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    static final String[] ooo = new String[64];
    static final String[] oom = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = oom;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = com.thinkup.core.common.no.m.o.n.o("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = ooo;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 = 0; i3 <= 0; i3++) {
            int i4 = iArr[i3];
            String[] strArr3 = ooo;
            strArr3[i4 | 8] = strArr3[i4] + "|PADDED";
        }
        String[] strArr4 = ooo;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 <= 0; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = ooo;
                int i9 = i8 | i6;
                strArr5[i9] = strArr5[i8] + '|' + strArr5[i6];
                strArr5[i9 | 8] = strArr5[i8] + '|' + strArr5[i6] + "|PADDED";
            }
        }
        while (true) {
            String[] strArr6 = ooo;
            if (i >= strArr6.length) {
                return;
            }
            if (strArr6[i] == null) {
                strArr6[i] = oom[i];
            }
            i++;
        }
    }

    private oo() {
    }

    public static IOException m(String str, Object... objArr) throws IOException {
        throw new IOException(com.thinkup.core.common.no.m.o.n.o(str, objArr));
    }

    public static IllegalArgumentException o(String str, Object... objArr) {
        throw new IllegalArgumentException(com.thinkup.core.common.no.m.o.n.o(str, objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String o(boolean r3, int r4, int r5, byte r6, byte r7) {
        /*
            java.lang.String[] r0 = com.thinkup.core.common.no.m.o.oo.oo.oon
            int r1 = r0.length
            if (r6 >= r1) goto L8
            r0 = r0[r6]
            goto L16
        L8:
            java.lang.Byte r0 = java.lang.Byte.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "0x%02x"
            java.lang.String r0 = com.thinkup.core.common.no.m.o.n.o(r1, r0)
        L16:
            if (r7 != 0) goto L1b
            java.lang.String r6 = ""
            goto L6a
        L1b:
            r1 = 2
            if (r6 == r1) goto L66
            r1 = 3
            if (r6 == r1) goto L66
            r1 = 4
            if (r6 == r1) goto L5b
            r1 = 6
            if (r6 == r1) goto L5b
            r1 = 7
            if (r6 == r1) goto L66
            r1 = 8
            if (r6 == r1) goto L66
            java.lang.String[] r1 = com.thinkup.core.common.no.m.o.oo.oo.ooo
            int r2 = r1.length
            if (r7 >= r2) goto L36
            r1 = r1[r7]
            goto L3a
        L36:
            java.lang.String[] r1 = com.thinkup.core.common.no.m.o.oo.oo.oom
            r1 = r1[r7]
        L3a:
            r2 = 5
            if (r6 != r2) goto L4a
            r2 = r7 & 4
            if (r2 == 0) goto L4a
            java.lang.String r6 = "HEADERS"
            java.lang.String r7 = "PUSH_PROMISE"
            java.lang.String r6 = r1.replace(r6, r7)
            goto L6a
        L4a:
            if (r6 != 0) goto L59
            r6 = r7 & 32
            if (r6 == 0) goto L59
            java.lang.String r6 = "PRIORITY"
            java.lang.String r7 = "COMPRESSED"
            java.lang.String r6 = r1.replace(r6, r7)
            goto L6a
        L59:
            r6 = r1
            goto L6a
        L5b:
            r6 = 1
            if (r7 != r6) goto L61
            java.lang.String r6 = "ACK"
            goto L6a
        L61:
            java.lang.String[] r6 = com.thinkup.core.common.no.m.o.oo.oo.oom
            r6 = r6[r7]
            goto L6a
        L66:
            java.lang.String[] r6 = com.thinkup.core.common.no.m.o.oo.oo.oom
            r6 = r6[r7]
        L6a:
            if (r3 == 0) goto L6f
            java.lang.String r3 = "<<"
            goto L71
        L6f:
            java.lang.String r3 = ">>"
        L71:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4, r5, r0, r6}
            java.lang.String r4 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r3 = com.thinkup.core.common.no.m.o.n.o(r4, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.oo.oo.o(boolean, int, int, byte, byte):java.lang.String");
    }

    private static String o(byte b, byte b2) {
        if (b2 == 0) {
            return "";
        }
        if (b != 2 && b != 3) {
            if (b == 4 || b == 6) {
                return b2 == 1 ? "ACK" : oom[b2];
            }
            if (b != 7 && b != 8) {
                String[] strArr = ooo;
                String str = b2 < strArr.length ? strArr[b2] : oom[b2];
                if (b != 5 || (b2 & 4) == 0) {
                    return (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                }
                return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }
        return oom[b2];
    }
}
