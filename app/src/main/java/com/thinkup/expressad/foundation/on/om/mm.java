package com.thinkup.expressad.foundation.on.om;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;

/* loaded from: classes7.dex */
public abstract class mm<T> implements Comparable<mm<T>> {
    private static final String n = "mm";
    protected oo<T> m;
    private mn m0;
    private no mm;
    private Object mn;
    private boolean mo;
    protected ConcurrentHashMap<String, String> o;
    private final int o0;
    private final boolean om;
    private Integer on;
    private final String oo;

    public class m {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
        public static final int o0 = 4;

        private m() {
        }
    }

    public interface o {
        public static final int m = 1;
        public static final int m0 = 7;
        public static final int n = 2;
        public static final int o = 0;
        public static final int o0 = 3;
        public static final int om = 5;
        public static final int on = 6;
        public static final int oo = 4;
    }

    public mm(int i, String str, oo<T> ooVar) {
        this.o = new ConcurrentHashMap<>();
        this.mo = false;
        this.oo = str;
        this.o0 = i;
        this.m = ooVar;
        this.om = false;
        this.mm = new com.thinkup.expressad.foundation.on.om.m();
    }

    public static com.thinkup.expressad.foundation.on.om.o.o o(com.thinkup.expressad.foundation.on.om.o.o oVar) {
        return oVar;
    }

    private int o00() {
        Integer num = this.on;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("getSequence called before setSequence");
    }

    private static void o0m() {
    }

    private static void o0o() {
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        mm mmVar = (mm) obj;
        int iMm = mm();
        int iMm2 = mmVar.mm();
        return iMm == iMm2 ? this.on.intValue() - mmVar.on.intValue() : iMm2 - iMm;
    }

    public final Object m() {
        return this.mn;
    }

    public byte[] m0() {
        return null;
    }

    public int mm() {
        return 2;
    }

    public final int mn() {
        return this.mm.m();
    }

    public void mo() {
        o("Charset", "UTF-8");
        if (this.om) {
            o("Connection", "keep-alive");
        } else {
            o("Connection", "close");
        }
    }

    public final void n() {
        mn mnVar = this.m0;
        if (mnVar != null) {
            mnVar.m(this);
        }
    }

    public final no n0() {
        return this.mm;
    }

    public final void nm() {
        oo<T> ooVar = this.m;
        if (ooVar != null) {
            ooVar.m();
        }
    }

    public final void nn() {
        oo<T> ooVar = this.m;
        if (ooVar != null) {
            ooVar.o();
        }
    }

    public final void no() {
        oo<T> ooVar = this.m;
        if (ooVar != null) {
            ooVar.n();
        }
    }

    public abstract n0<T> o(com.thinkup.expressad.foundation.on.om.om.n nVar);

    public final String o0() {
        return this.oo;
    }

    public final boolean om() {
        return this.mo;
    }

    public final Map<String, String> on() {
        return this.o;
    }

    public final void oo() {
        this.mo = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mo ? "[X] " : "[ ] ");
        sb.append(this.oo);
        sb.append(" ");
        sb.append(mm());
        sb.append(" ");
        sb.append(this.on);
        return sb.toString();
    }

    public final void m(com.thinkup.expressad.foundation.on.om.o.o oVar) {
        oo<T> ooVar = this.m;
        if (ooVar != null) {
            ooVar.o(oVar);
        }
    }

    public void o(OutputStream outputStream) {
    }

    public final int o() {
        return this.o0;
    }

    public final void o(oo<T> ooVar) {
        this.m = ooVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private mm<?> o(Object obj) {
        this.mn = obj;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mm<?> o(no noVar) {
        this.mm = noVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mm<?> o(mn mnVar) {
        this.m0 = mnVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mm<?> o(int i) {
        this.on = Integer.valueOf(i);
        return this;
    }

    public final void o(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            o(entry.getKey(), entry.getValue());
        }
    }

    public mm(int i, String str, oo<T> ooVar, boolean z) {
        this.o = new ConcurrentHashMap<>();
        this.mo = false;
        this.oo = str;
        this.o0 = i;
        this.m = ooVar;
        this.om = z;
        this.mm = new com.thinkup.expressad.foundation.on.om.m();
    }

    private void o(String str) {
        this.o.remove(str);
    }

    public byte[] o(com.thinkup.expressad.foundation.on.om.om.m mVar, n nVar) {
        if (mVar.n() != null) {
            return o(mVar);
        }
        return new byte[0];
    }

    private static byte[] o(com.thinkup.expressad.foundation.on.om.om.m mVar) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            InputStream inputStreamN = mVar.n();
            try {
                if (com.thinkup.expressad.foundation.on.om.on.o0.m(mVar.m()) && !(inputStreamN instanceof GZIPInputStream)) {
                    inputStreamN = new GZIPInputStream(inputStreamN);
                }
                if (inputStreamN != null) {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamN.read(bArr);
                            if (i != -1) {
                                byteArrayOutputStream2.write(bArr, 0, i);
                            } else {
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                try {
                                    inputStreamN.close();
                                    byteArrayOutputStream2.close();
                                    return byteArray;
                                } catch (IOException e) {
                                    e.getMessage();
                                    return byteArray;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        inputStream = inputStreamN;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        th = th;
                        inputStream2 = inputStream;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e2) {
                                e2.getMessage();
                                throw th;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } else {
                    throw new com.thinkup.expressad.foundation.on.om.o.o(7, null);
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamN;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    public mm(String str) {
        this.o = new ConcurrentHashMap<>();
        this.m = null;
        this.mo = false;
        this.oo = str;
        this.o0 = 0;
        this.om = false;
        this.mm = new com.thinkup.expressad.foundation.on.om.m();
    }

    public final void o(n0<T> n0Var) {
        oo<T> ooVar = this.m;
        if (ooVar != null) {
            ooVar.o(n0Var);
        }
    }

    public final void o(long j, long j2) {
        oo<T> ooVar = this.m;
        if (ooVar != null) {
            ooVar.o(j, j2);
        }
    }

    private int o(mm<T> mmVar) {
        int iMm = mm();
        int iMm2 = mmVar.mm();
        return iMm == iMm2 ? this.on.intValue() - mmVar.on.intValue() : iMm2 - iMm;
    }

    public final void o(String str, String str2) {
        this.o.remove(str);
        this.o.put(str, str2);
    }
}
