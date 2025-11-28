package com.thinkup.basead.exoplayer.mm.o;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.datasource.cache.ContentMetadata;
import com.thinkup.basead.exoplayer.mm.o.o;
import com.thinkup.basead.exoplayer.mm.o0m;
import com.thinkup.basead.exoplayer.mm.omm;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
public final class n implements com.thinkup.basead.exoplayer.mm.m0 {
    public static final int m = 1;
    private static final long m0 = 102400;
    public static final int n = 2;
    public static final long o = 2097152;
    public static final int o0 = 4;
    public static final int om = 1;
    private static final int on = -1;
    public static final int oo = 0;
    private final com.thinkup.basead.exoplayer.mm.m0 mm;
    private final com.thinkup.basead.exoplayer.mm.m0 mn;
    private final com.thinkup.basead.exoplayer.mm.o.o mo;
    private final com.thinkup.basead.exoplayer.mm.m0 n0;
    private final boolean nm;
    private final boolean nn;

    @Nullable
    private final m no;
    private final boolean o00;
    private boolean o0m;
    private Uri o0n;
    private com.thinkup.basead.exoplayer.mm.m0 o0o;
    private long om0;
    private boolean omm;
    private boolean omn;
    private oo omo;
    private long on0;
    private long ono;
    private Uri oo0;
    private String oom;
    private long oon;
    private int ooo;

    public interface m {
        void m();

        void o();
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.thinkup.basead.exoplayer.mm.o.n$n, reason: collision with other inner class name */
    public @interface InterfaceC0468n {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public n(com.thinkup.basead.exoplayer.mm.o.o oVar, com.thinkup.basead.exoplayer.mm.m0 m0Var) {
        this(oVar, m0Var, 0, (byte) 0);
    }

    private void m0() {
        com.thinkup.basead.exoplayer.mm.m0 m0Var = this.o0o;
        if (m0Var == null) {
            return;
        }
        try {
            m0Var.m();
        } finally {
            this.o0o = null;
            this.o0m = false;
            oo ooVar = this.omo;
            if (ooVar != null) {
                this.mo.o(ooVar);
                this.omo = null;
            }
        }
    }

    private void mm() {
        if (this.no == null || this.on0 <= 0) {
            return;
        }
        this.mo.n();
        this.on0 = 0L;
    }

    private static void mo() {
    }

    private void n() {
        this.om0 = 0L;
        if (on()) {
            this.mo.o0(this.oom, this.oon);
        }
    }

    private boolean o0() {
        return !om();
    }

    private boolean om() {
        return this.o0o == this.mm;
    }

    private boolean on() {
        return this.o0o == this.mn;
    }

    private boolean oo() {
        return this.o0o == this.n0;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() throws IOException {
        this.o0n = null;
        this.oo0 = null;
        if (this.no != null && this.on0 > 0) {
            this.mo.n();
            this.on0 = 0L;
        }
        try {
            m0();
        } catch (IOException e) {
            m(e);
            throw e;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(com.thinkup.basead.exoplayer.mm.mn mnVar) throws IOException {
        try {
            String strO = om.o(mnVar);
            this.oom = strO;
            Uri uri = mnVar.n;
            this.o0n = uri;
            Uri uri2 = null;
            String strO2 = this.mo.n(strO).o(ContentMetadata.KEY_REDIRECTED_URI, (String) null);
            if (strO2 != null) {
                uri2 = Uri.parse(strO2);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.oo0 = uri;
            this.ooo = mnVar.mo;
            this.oon = mnVar.om;
            boolean z = (this.nn && this.omm) || (this.o00 && mnVar.on == -1);
            this.omn = z;
            long j = mnVar.on;
            if (j != -1 || z) {
                this.om0 = j;
            } else {
                long jM = this.mo.m(this.oom);
                this.om0 = jM;
                if (jM != -1) {
                    long j2 = jM - mnVar.om;
                    this.om0 = j2;
                    if (j2 <= 0) {
                        throw new com.thinkup.basead.exoplayer.mm.mo();
                    }
                }
            }
            o(false);
            return this.om0;
        } catch (IOException e) {
            m(e);
            throw e;
        }
    }

    private n(com.thinkup.basead.exoplayer.mm.o.o oVar, com.thinkup.basead.exoplayer.mm.m0 m0Var, int i) {
        this(oVar, m0Var, i, (byte) 0);
    }

    private n(com.thinkup.basead.exoplayer.mm.o.o oVar, com.thinkup.basead.exoplayer.mm.m0 m0Var, int i, byte b) {
        this(oVar, m0Var, new o0m(), new com.thinkup.basead.exoplayer.mm.o.m(oVar), i, null);
    }

    private n(com.thinkup.basead.exoplayer.mm.o.o oVar, com.thinkup.basead.exoplayer.mm.m0 m0Var, com.thinkup.basead.exoplayer.mm.m0 m0Var2, com.thinkup.basead.exoplayer.mm.on onVar, int i, @Nullable m mVar) {
        this.mo = oVar;
        this.mm = m0Var2;
        this.nm = (i & 1) != 0;
        this.nn = (i & 2) != 0;
        this.o00 = (i & 4) != 0;
        this.n0 = m0Var;
        this.mn = new omm(m0Var, onVar);
        this.no = mVar;
    }

    private void m(IOException iOException) {
        if (om() || (iOException instanceof o.C0469o)) {
            this.omm = true;
        }
    }

    private int m(com.thinkup.basead.exoplayer.mm.mn mnVar) {
        if (this.nn && this.omm) {
            return 0;
        }
        return (this.o00 && mnVar.on == -1) ? 1 : -1;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.om0 == 0) {
            return -1;
        }
        try {
            if (this.oon >= this.ono) {
                o(true);
            }
            int iO = this.o0o.o(bArr, i, i2);
            if (iO != -1) {
                if (om()) {
                    this.on0 += iO;
                }
                long j = iO;
                this.oon += j;
                long j2 = this.om0;
                if (j2 != -1) {
                    this.om0 = j2 - j;
                    return iO;
                }
            } else {
                if (this.o0m) {
                    n();
                    return iO;
                }
                long j3 = this.om0;
                if (j3 <= 0) {
                    if (j3 == -1) {
                    }
                }
                m0();
                o(false);
                return o(bArr, i, i2);
            }
            return iO;
        } catch (IOException e) {
            if (this.o0m) {
                for (Throwable cause = e; cause != null; cause = cause.getCause()) {
                    if ((cause instanceof com.thinkup.basead.exoplayer.mm.mo) && ((com.thinkup.basead.exoplayer.mm.mo) cause).m == 0) {
                        n();
                        return -1;
                    }
                }
            }
            m(e);
            throw e;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        return this.oo0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(boolean r17) throws java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.mm.o.n.o(boolean):void");
    }

    private static Uri o(com.thinkup.basead.exoplayer.mm.o.o oVar, String str, Uri uri) {
        String strO = oVar.n(str).o(ContentMetadata.KEY_REDIRECTED_URI, (String) null);
        Uri uri2 = strO != null ? Uri.parse(strO) : null;
        return uri2 == null ? uri : uri2;
    }

    private static boolean o(IOException iOException) {
        for (IOException cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof com.thinkup.basead.exoplayer.mm.mo) && ((com.thinkup.basead.exoplayer.mm.mo) cause).m == 0) {
                return true;
            }
        }
        return false;
    }
}
