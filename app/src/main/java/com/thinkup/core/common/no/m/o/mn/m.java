package com.thinkup.core.common.no.m.o.mn;

import com.thinkup.core.common.no.n.n;
import com.thinkup.core.common.no.n.om;

/* loaded from: classes7.dex */
public final class m {
    static final int m = 128;
    static final int m0 = 128;
    static final int mm = 0;
    static final int mn = 1;
    static final int mo = 127;
    static final int n = 64;
    static final int n0 = 2;
    static final int nm = 9;
    static final int nn = 10;
    static final int no = 8;
    static final String o = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    static final int o0 = 32;
    static final long o00 = 125;
    static final int o0m = 126;
    static final long o0n = 65535;
    static final long o0o = 123;
    static final int om = 15;
    static final int on = 8;
    static final int oo = 16;
    static final int oo0 = 127;
    static final int oom = 1005;
    static final int ooo = 1001;

    private m() {
        throw new AssertionError("No instances.");
    }

    public static void m(int i) {
        String strO = o(i);
        if (strO != null) {
            throw new IllegalArgumentException(strO);
        }
    }

    public static void o(n.o oVar, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = oVar.o0;
            int i2 = oVar.oo;
            int i3 = oVar.om;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (oVar.o() != -1);
    }

    public static String o(int i) {
        if (i < 1000 || i >= 5000) {
            return "Code must be in range [1000,5000): ".concat(String.valueOf(i));
        }
        if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        }
        return "Code " + i + " is reserved and may not be used.";
    }

    private static String o(String str) {
        return om.o(str + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").o0().m();
    }
}
