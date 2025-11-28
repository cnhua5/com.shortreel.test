package com.thinkup.core.common.no.o;

import java.io.IOException;
import java.net.IDN;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.UByte;

/* loaded from: classes7.dex */
final class oo extends com.thinkup.core.common.no.o.o {
    private int mm;
    private String mn;
    private long mo;
    private com.thinkup.core.common.no.o.m n0;
    private int nm;
    private int nn;
    private byte[] no;
    private List<n0> o00;
    private List<n0> o0m;
    private List<n0> o0o;

    public static class m {
        private final int m;
        private final int n;
        private final String o;
        private int o0;
        private final List<n0> oo;

        public /* synthetic */ m(String str, int i, int i2, byte b) {
            this(str, i, i2);
        }

        private m(String str, int i, int i2) {
            this.o = str;
            this.m = i;
            this.n = i2;
            this.o0 = 0;
            this.oo = new ArrayList();
        }

        private void o(n0 n0Var) {
            if (n0Var != null) {
                this.oo.add(n0Var);
            }
        }

        public static /* synthetic */ void o(m mVar, n0 n0Var) {
            mVar.oo.add(n0Var);
        }
    }

    public static class o {
        private String m;
        private int o;

        private o() {
        }

        public /* synthetic */ o(byte b) {
            this();
        }
    }

    public oo(String str, com.thinkup.core.common.no.o.m mVar, byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            throw new IOException("response data is empty");
        }
        this.mn = str;
        this.mm = 4;
        this.n0 = mVar;
        this.no = bArr;
        this.mo = new Date().getTime() / 1000;
        if (this.no.length < 12) {
            throw new IOException("response data too small");
        }
        byte b = 0;
        short sN = n(0);
        this.oo = sN;
        if (sN != this.n0.oo) {
            throw new IOException("question id error");
        }
        int iM = m(2);
        if ((m(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.om = (iM >> 3) & 7;
        this.nm = (iM >> 2) & 1;
        this.on = iM & 1;
        int iM2 = m(3);
        this.m0 = (iM2 >> 7) & 1;
        this.nn = iM2 & 15;
        int iO0 = o0();
        m mVar2 = new m("answer", n(6), iO0, b);
        o(mVar2);
        this.o00 = mVar2.oo;
        int i = iO0 + mVar2.o0;
        m mVar3 = new m("authority", n(8), i, b);
        o(mVar3);
        this.o0o = mVar3.oo;
        String str2 = "additional";
        m mVar4 = new m(str2, n(10), i + mVar3.o0, b);
        o(mVar4);
        this.o0m = mVar4.oo;
    }

    private void m() throws IOException {
        if (this.no.length < 12) {
            throw new IOException("response data too small");
        }
        byte b = 0;
        short sN = n(0);
        this.oo = sN;
        if (sN != this.n0.oo) {
            throw new IOException("question id error");
        }
        int iM = m(2);
        if ((m(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.om = (iM >> 3) & 7;
        this.nm = (iM >> 2) & 1;
        this.on = iM & 1;
        int iM2 = m(3);
        this.m0 = (iM2 >> 7) & 1;
        this.nn = iM2 & 15;
        int iO0 = o0();
        m mVar = new m("answer", n(6), iO0, b);
        o(mVar);
        this.o00 = mVar.oo;
        int i = iO0 + mVar.o0;
        m mVar2 = new m("authority", n(8), i, b);
        o(mVar2);
        this.o0o = mVar2.oo;
        String str = "additional";
        m mVar3 = new m(str, n(10), i + mVar2.o0, b);
        o(mVar3);
        this.o0m = mVar3.oo;
    }

    private List<n0> m0() {
        return this.o0o;
    }

    private void n() throws IOException {
        short sN = n(0);
        this.oo = sN;
        if (sN != this.n0.oo) {
            throw new IOException("question id error");
        }
        int iM = m(2);
        if ((m(2) & 128) == 0) {
            throw new IOException("not a response data");
        }
        this.om = (iM >> 3) & 7;
        this.nm = (iM >> 2) & 1;
        this.on = iM & 1;
        int iM2 = m(3);
        this.m0 = (iM2 >> 7) & 1;
        this.nn = iM2 & 15;
    }

    private void o(m mVar) throws IOException {
        int i = mVar.n;
        for (int i2 = mVar.m; i2 > 0; i2--) {
            o oVarO = o(i);
            if (oVarO == null) {
                throw new IOException("read " + mVar.o + " error");
            }
            int i3 = i + oVarO.o;
            short sN = n(i3);
            short sN2 = n(i3 + 2);
            int i4 = i3 + 4;
            int i5 = i3 + 7;
            byte[] bArr = this.no;
            if (i5 >= bArr.length) {
                throw new IOException("read response data out of range");
            }
            int i6 = (bArr[i5] & UByte.MAX_VALUE) + ((bArr[i4] & UByte.MAX_VALUE) << 24) + ((bArr[i3 + 5] & UByte.MAX_VALUE) << 16) + ((bArr[i3 + 6] & UByte.MAX_VALUE) << 8);
            short sN3 = n(i3 + 8);
            int i7 = i3 + 10;
            String strO = o(sN, i7, sN3);
            if (sN2 == 1 && (sN == 5 || sN == this.n0.o())) {
                m.o(mVar, new n0(strO, sN, i6, this.mo, this.mm, this.mn));
            }
            i = i7 + sN3;
        }
        mVar.o0 = i - mVar.n;
    }

    private int o0() throws IOException {
        int i = 12;
        for (int iN = n(4); iN > 0; iN--) {
            o oVarO = o(i);
            if (oVarO == null) {
                throw new IOException("read Question error");
            }
            i += oVarO.o + 4;
        }
        return i;
    }

    private int om() {
        return this.nn;
    }

    private List<n0> on() {
        return this.o0m;
    }

    private int oo() {
        return this.nm;
    }

    public final String toString() {
        return String.format(Locale.getDefault(), "{messageId:%d, rd:%d, ra:%d, aa:%d, rCode:%d, server:%s, request:%s, answerArray:%s, authorityArray:%s, additionalArray:%s}", Short.valueOf(this.oo), Integer.valueOf(this.on), Integer.valueOf(this.m0), Integer.valueOf(this.nm), Integer.valueOf(this.nn), this.mn, this.n0, this.o00, this.o0o, this.o0m);
    }

    private int o0(int i) throws IOException {
        int i2 = i + 3;
        byte[] bArr = this.no;
        if (i2 < bArr.length) {
            int i3 = (bArr[i] & UByte.MAX_VALUE) << 24;
            int i4 = (bArr[i + 1] & UByte.MAX_VALUE) << 16;
            return i3 + i4 + ((bArr[i + 2] & UByte.MAX_VALUE) << 8) + (bArr[i2] & UByte.MAX_VALUE);
        }
        throw new IOException("read response data out of range");
    }

    private short n(int i) throws IOException {
        int i2 = i + 1;
        byte[] bArr = this.no;
        if (i2 < bArr.length) {
            return (short) (((bArr[i] & UByte.MAX_VALUE) << 8) + (bArr[i2] & UByte.MAX_VALUE));
        }
        throw new IOException("read response data out of range");
    }

    private o o(int i) throws IOException {
        StringBuilder sb = new StringBuilder();
        o oVar = new o((byte) 0);
        int i2 = 128;
        int iM = i;
        do {
            int iM2 = m(iM);
            int i3 = iM2 & 192;
            if (i3 == 192) {
                if (oVar.o <= 0) {
                    oVar.o = (iM + 2) - i;
                }
                iM = m(iM + 1) | ((iM2 & 63) << 8);
            } else {
                if (i3 > 0) {
                    return null;
                }
                iM++;
                if (iM2 > 0) {
                    if (sb.length() > 0) {
                        sb.append(com.thinkup.core.common.n.mo.on0);
                    }
                    int i4 = iM + iM2;
                    sb.append(IDN.toUnicode(new String(Arrays.copyOfRange(this.no, iM, i4))));
                    iM = i4;
                }
            }
            if (iM2 <= 0) {
                break;
            }
            i2--;
        } while (i2 > 0);
        oVar.m = sb.toString();
        if (oVar.o <= 0) {
            oVar.o = iM - i;
        }
        return oVar;
    }

    private int m(int i) throws IOException {
        byte[] bArr = this.no;
        if (i < bArr.length) {
            return bArr[i] & UByte.MAX_VALUE;
        }
        throw new IOException("read response data out of range");
    }

    private String o(int i, int i2, int i3) {
        if (i == 1) {
            if (i3 != 4) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(m(i2));
            for (int i4 = 1; i4 < 4; i4++) {
                sb.append(com.thinkup.core.common.n.mo.on0);
                sb.append(m(i2 + i4));
            }
            return sb.toString();
        }
        if (i == 5) {
            if (i3 > 1) {
                return o(i2).m;
            }
            return null;
        }
        if (i == 16) {
            if (i3 <= 0) {
                return null;
            }
            int i5 = i3 + i2;
            byte[] bArr = this.no;
            if (i5 < bArr.length) {
                return IDN.toUnicode(new String(Arrays.copyOfRange(bArr, i2, i5)));
            }
            return null;
        }
        if (i != 28 || i3 != 16) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i6 = 0;
        while (i6 < 16) {
            sb2.append(i6 > 0 ? ":" : "");
            int i7 = i2 + i6;
            sb2.append(m(i7));
            sb2.append(m(i7 + 1));
            i6 += 2;
        }
        return sb2.toString();
    }

    public final List<n0> o() {
        return this.o00;
    }
}
