package com.thinkup.core.common.no.m.o.mo;

import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.no.m.o.on.n;
import com.thinkup.core.common.no.n.n0;
import com.thinkup.core.common.no.n.nm;
import com.thinkup.core.common.no.n.oo;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte;

/* loaded from: classes7.dex */
public final class o {
    public static final String o = "publicsuffixes.gz";
    private static final byte oo = 33;
    private byte[] mm;
    private byte[] mo;
    private static final byte[] m = {42};
    private static final String[] n = new String[0];
    private static final String[] o0 = {ProxyConfig.MATCH_ALL_SCHEMES};
    private static final o om = new o();
    private final AtomicBoolean on = new AtomicBoolean(false);
    private final CountDownLatch m0 = new CountDownLatch(1);

    private void m() {
        boolean z = false;
        while (true) {
            try {
                try {
                    n();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    n.oo().o(5, "Failed to read public suffix list", e);
                    if (!z) {
                        return;
                    }
                }
            } finally {
                if (z) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private void n() {
        InputStream resourceAsStream = o.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        oo ooVarO = nm.o(new n0(nm.o(resourceAsStream)));
        try {
            byte[] bArr = new byte[ooVarO.no()];
            ooVarO.m(bArr);
            byte[] bArr2 = new byte[ooVarO.no()];
            ooVarO.m(bArr2);
            ooVarO.close();
            synchronized (this) {
                this.mo = bArr;
                this.mm = bArr2;
            }
            this.m0.countDown();
        } catch (Throwable th) {
            try {
                ooVarO.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static o o() {
        return om;
    }

    public final String o(String str) throws InterruptedException {
        int length;
        int length2;
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrO = o(strArrSplit);
        if (strArrSplit.length == strArrO.length && strArrO[0].charAt(0) != '!') {
            return null;
        }
        if (strArrO[0].charAt(0) == '!') {
            length = strArrSplit.length;
            length2 = strArrO.length;
        } else {
            length = strArrSplit.length;
            length2 = strArrO.length + 1;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit2 = str.split("\\.");
        for (int i = length - length2; i < strArrSplit2.length; i++) {
            sb.append(strArrSplit2[i]);
            sb.append('.');
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    private String[] o(String[] strArr) throws InterruptedException {
        String str;
        String strO;
        String strO2;
        String[] strArrSplit;
        String[] strArrSplit2;
        int i = 0;
        if (this.on.get() || !this.on.compareAndSet(false, true)) {
            try {
                this.m0.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        try {
                            n();
                            break;
                        } catch (InterruptedIOException unused2) {
                            Thread.interrupted();
                            z = true;
                        }
                    } catch (IOException e) {
                        n.oo().o(5, "Failed to read public suffix list", e);
                        if (z) {
                        }
                    }
                } finally {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        synchronized (this) {
            if (this.mo == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(StandardCharsets.UTF_8);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                strO = null;
                break;
            }
            strO = o(this.mo, bArr, i3);
            if (strO != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = m;
                strO2 = o(this.mo, bArr2, i4);
                if (strO2 != null) {
                    break;
                }
            }
            strO2 = null;
        } else {
            strO2 = null;
        }
        if (strO2 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String strO3 = o(this.mm, bArr, i);
                if (strO3 != null) {
                    str = strO3;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return "!".concat(str).split("\\.");
        }
        if (strO == null && strO2 == null) {
            return o0;
        }
        if (strO != null) {
            strArrSplit = strO.split("\\.");
        } else {
            strArrSplit = n;
        }
        if (strO2 != null) {
            strArrSplit2 = strO2.split("\\.");
        } else {
            strArrSplit2 = n;
        }
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    private static String o(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 >= 0 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    z = z2;
                    i3 = bArr2[i10][i11] & UByte.MAX_VALUE;
                }
                i4 = i3 - (bArr[i7 + i12] & UByte.MAX_VALUE);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i13 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    while (true) {
                        i10++;
                        if (i10 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i10].length;
                    }
                    if (length2 >= i13) {
                        if (length2 <= i13) {
                            return new String(bArr, i7, i9, StandardCharsets.UTF_8);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    private void o(byte[] bArr, byte[] bArr2) {
        this.mo = bArr;
        this.mm = bArr2;
        this.on.set(true);
        this.m0.countDown();
    }
}
