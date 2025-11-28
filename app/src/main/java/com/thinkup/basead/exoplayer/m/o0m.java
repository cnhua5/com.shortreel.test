package com.thinkup.basead.exoplayer.m;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.thinkup.basead.exoplayer.m.m0;
import com.thinkup.basead.exoplayer.m.on;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.onm;
import com.thinkup.basead.exoplayer.oom;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class o0m extends com.thinkup.basead.exoplayer.o implements com.thinkup.basead.exoplayer.mn.nm {
    private static final int nm = 0;
    private static final int nn = 1;
    private static final int o00 = 2;
    private int m00;
    private boolean m0m;
    private long m0n;
    private boolean m0o;
    private boolean mm0;
    private boolean mo0;
    private boolean mom;
    private boolean mon;
    private boolean moo;
    private final boolean o0m;
    private final on.o o0n;
    private final com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mo> o0o;
    private com.thinkup.basead.exoplayer.no om0;
    private int omm;
    private com.thinkup.basead.exoplayer.n.on<com.thinkup.basead.exoplayer.n.oo, ? extends com.thinkup.basead.exoplayer.n.m0, ? extends oo> omn;
    private int omo;
    private com.thinkup.basead.exoplayer.n.oo on0;
    private com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> onm;
    private com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> onn;
    private com.thinkup.basead.exoplayer.n.m0 ono;
    private final m0 oo0;
    private final com.thinkup.basead.exoplayer.n.oo oom;
    private com.thinkup.basead.exoplayer.n.o0 oon;
    private final com.thinkup.basead.exoplayer.nm ooo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    public final class o implements m0.n {
        private o() {
        }

        @Override // com.thinkup.basead.exoplayer.m.m0.n
        public final void o(int i) {
            o0m.this.o0n.o(i);
        }

        public /* synthetic */ o(o0m o0mVar, byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.m.m0.n
        public final void o() {
            o0m.m(o0m.this);
        }

        @Override // com.thinkup.basead.exoplayer.m.m0.n
        public final void o(int i, long j, long j2) {
            o0m.this.o0n.o(i, j, j2);
        }
    }

    public o0m() {
        this((Handler) null, (on) null, new om[0]);
    }

    public static /* synthetic */ boolean m(o0m o0mVar) {
        o0mVar.moo = true;
        return true;
    }

    private void m00() throws InterruptedException, com.thinkup.basead.exoplayer.on {
        this.mm0 = false;
        if (this.m00 != 0) {
            m0m();
            m0o();
            return;
        }
        this.on0 = null;
        com.thinkup.basead.exoplayer.n.m0 m0Var = this.ono;
        if (m0Var != null) {
            m0Var.oo();
            this.ono = null;
        }
        this.omn.o0();
        this.m0o = false;
    }

    private void m0m() throws InterruptedException {
        com.thinkup.basead.exoplayer.n.on<com.thinkup.basead.exoplayer.n.oo, ? extends com.thinkup.basead.exoplayer.n.m0, ? extends oo> onVar = this.omn;
        if (onVar == null) {
            return;
        }
        this.on0 = null;
        this.ono = null;
        onVar.oo();
        this.omn = null;
        this.oon.m++;
        this.m00 = 0;
        this.m0o = false;
    }

    private void m0n() {
        long jO = this.oo0.o(oom());
        if (jO != Long.MIN_VALUE) {
            if (!this.moo) {
                jO = Math.max(this.m0n, jO);
            }
            this.m0n = jO;
            this.moo = false;
        }
    }

    private void m0o() throws com.thinkup.basead.exoplayer.on {
        if (this.omn != null) {
            return;
        }
        com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar = this.onn;
        this.onm = omVar;
        if (omVar != null && omVar.on() == null && this.onm.om() == null) {
            return;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            onm.o("createAudioDecoder");
            this.omn = om0();
            onm.o();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.o0n.o(this.omn.o(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.oon.o++;
        } catch (oo e) {
            throw com.thinkup.basead.exoplayer.on.o(e, o0n());
        }
    }

    private static void omm() {
    }

    private static void omn() {
    }

    private static void omo() {
    }

    private com.thinkup.basead.exoplayer.no on0() {
        com.thinkup.basead.exoplayer.no noVar = this.om0;
        return com.thinkup.basead.exoplayer.no.o((String) null, "audio/raw", (String) null, -1, noVar.ooo, noVar.oom, 2, (List<byte[]>) null, (com.thinkup.basead.exoplayer.o0.oo) null, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onm() throws com.thinkup.basead.exoplayer.on, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.o0m.onm():boolean");
    }

    private void onn() throws com.thinkup.basead.exoplayer.on {
        this.mon = true;
        try {
            this.oo0.n();
        } catch (m0.o0 e) {
            throw com.thinkup.basead.exoplayer.on.o(e, o0n());
        }
    }

    private boolean ono() throws InterruptedException, com.thinkup.basead.exoplayer.on {
        if (this.ono == null) {
            com.thinkup.basead.exoplayer.n.m0 m0Var = (com.thinkup.basead.exoplayer.n.m0) this.omn.n();
            this.ono = m0Var;
            if (m0Var == null) {
                return false;
            }
            this.oon.om += m0Var.m;
        }
        if (this.ono.n()) {
            if (this.m00 == 2) {
                m0m();
                m0o();
                this.m0m = true;
            } else {
                this.ono.oo();
                this.ono = null;
                onn();
            }
            return false;
        }
        if (this.m0m) {
            com.thinkup.basead.exoplayer.no noVar = this.om0;
            com.thinkup.basead.exoplayer.no noVarO = com.thinkup.basead.exoplayer.no.o((String) null, "audio/raw", (String) null, -1, noVar.ooo, noVar.oom, 2, (List<byte[]>) null, (com.thinkup.basead.exoplayer.o0.oo) null, (String) null);
            this.oo0.o(noVarO.oon, noVarO.ooo, noVarO.oom, null, this.omo, this.omm);
            this.m0m = false;
        }
        m0 m0Var2 = this.oo0;
        com.thinkup.basead.exoplayer.n.m0 m0Var3 = this.ono;
        if (!m0Var2.o(m0Var3.n, ((com.thinkup.basead.exoplayer.n.om) m0Var3).o)) {
            return false;
        }
        this.oon.oo++;
        this.ono.oo();
        this.ono = null;
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.o, com.thinkup.basead.exoplayer.omo
    public final com.thinkup.basead.exoplayer.mn.nm n() {
        return this;
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void nm() {
        this.oo0.o();
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void nn() {
        m0n();
        this.oo0.m0();
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final long o0() {
        if (a_() == 2) {
            m0n();
        }
        return this.m0n;
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o00() {
        this.om0 = null;
        this.m0m = true;
        this.mm0 = false;
        try {
            m0m();
            this.oo0.mm();
            try {
                com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar = this.onm;
                if (omVar != null) {
                    this.o0o.o(omVar);
                }
                try {
                    com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar2 = this.onn;
                    if (omVar2 != null && omVar2 != this.onm) {
                        this.o0o.o(omVar2);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar3 = this.onn;
                    if (omVar3 != null && omVar3 != this.onm) {
                        this.o0o.o(omVar3);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar4 = this.onm;
                if (omVar4 != null) {
                    this.o0o.o(omVar4);
                }
                try {
                    com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar5 = this.onn;
                    if (omVar5 != null && omVar5 != this.onm) {
                        this.o0o.o(omVar5);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar6 = this.onn;
                    if (omVar6 != null && omVar6 != this.onm) {
                        this.o0o.o(omVar6);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    public abstract com.thinkup.basead.exoplayer.n.on<com.thinkup.basead.exoplayer.n.oo, ? extends com.thinkup.basead.exoplayer.n.m0, ? extends oo> om0();

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final oom oo() {
        return this.oo0.om();
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final boolean oom() {
        return this.mon && this.oo0.o0();
    }

    public abstract int oon();

    @Override // com.thinkup.basead.exoplayer.omo
    public final boolean ooo() {
        if (this.oo0.oo()) {
            return true;
        }
        if (this.om0 == null || this.mm0) {
            return false;
        }
        return oo0() || this.ono != null;
    }

    private o0m(Handler handler, on onVar, om... omVarArr) {
        this(handler, onVar, null, null, omVarArr);
    }

    private boolean m(int i) {
        return this.oo0.o(i);
    }

    @Override // com.thinkup.basead.exoplayer.omm
    public final int o(com.thinkup.basead.exoplayer.no noVar) {
        int iOon = oon();
        if (iOon <= 2) {
            return iOon;
        }
        return iOon | (m00.o >= 21 ? 32 : 0) | 8;
    }

    private o0m(Handler handler, on onVar, n nVar) {
        this(handler, onVar, nVar, null, new om[0]);
    }

    private boolean m(boolean z) throws com.thinkup.basead.exoplayer.on {
        com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVar = this.onm;
        if (omVar == null || (!z && this.o0m)) {
            return false;
        }
        int iOo = omVar.oo();
        if (iOo != 1) {
            return iOo != 4;
        }
        throw com.thinkup.basead.exoplayer.on.o(this.onm.om(), o0n());
    }

    private o0m(Handler handler, on onVar, n nVar, com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mo> onVar2, om... omVarArr) {
        this(handler, onVar, onVar2, new n0(nVar, omVarArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a A[Catch: o0 -> 0x006e, m -> 0x0071, o -> 0x0074, oo -> 0x0077, TryCatch #3 {m -> 0x0071, o -> 0x0074, o0 -> 0x006e, oo -> 0x0077, blocks: (B:19:0x004c, B:20:0x0051, B:22:0x0058, B:24:0x0064, B:45:0x00e3, B:47:0x00e7, B:49:0x00eb, B:52:0x00f1, B:54:0x00f5, B:57:0x00ff, B:59:0x0104, B:60:0x0116, B:68:0x012b, B:69:0x0133, B:71:0x013b, B:72:0x0148, B:75:0x0154, B:78:0x0159, B:85:0x0174, B:88:0x0179, B:90:0x0184, B:92:0x018a, B:94:0x019a, B:95:0x019e, B:96:0x01a0, B:83:0x0165, B:84:0x0173, B:63:0x011c, B:97:0x01b4, B:33:0x007a, B:35:0x0082, B:37:0x0086, B:38:0x008f, B:39:0x009a, B:41:0x009e, B:42:0x00c5, B:44:0x00d3), top: B:104:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[Catch: o0 -> 0x006e, m -> 0x0071, o -> 0x0074, oo -> 0x0077, TryCatch #3 {m -> 0x0071, o -> 0x0074, o0 -> 0x006e, oo -> 0x0077, blocks: (B:19:0x004c, B:20:0x0051, B:22:0x0058, B:24:0x0064, B:45:0x00e3, B:47:0x00e7, B:49:0x00eb, B:52:0x00f1, B:54:0x00f5, B:57:0x00ff, B:59:0x0104, B:60:0x0116, B:68:0x012b, B:69:0x0133, B:71:0x013b, B:72:0x0148, B:75:0x0154, B:78:0x0159, B:85:0x0174, B:88:0x0179, B:90:0x0184, B:92:0x018a, B:94:0x019a, B:95:0x019e, B:96:0x01a0, B:83:0x0165, B:84:0x0173, B:63:0x011c, B:97:0x01b4, B:33:0x007a, B:35:0x0082, B:37:0x0086, B:38:0x008f, B:39:0x009a, B:41:0x009e, B:42:0x00c5, B:44:0x00d3), top: B:104:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0179 A[Catch: o0 -> 0x006e, m -> 0x0071, o -> 0x0074, oo -> 0x0077, TryCatch #3 {m -> 0x0071, o -> 0x0074, o0 -> 0x006e, oo -> 0x0077, blocks: (B:19:0x004c, B:20:0x0051, B:22:0x0058, B:24:0x0064, B:45:0x00e3, B:47:0x00e7, B:49:0x00eb, B:52:0x00f1, B:54:0x00f5, B:57:0x00ff, B:59:0x0104, B:60:0x0116, B:68:0x012b, B:69:0x0133, B:71:0x013b, B:72:0x0148, B:75:0x0154, B:78:0x0159, B:85:0x0174, B:88:0x0179, B:90:0x0184, B:92:0x018a, B:94:0x019a, B:95:0x019e, B:96:0x01a0, B:83:0x0165, B:84:0x0173, B:63:0x011c, B:97:0x01b4, B:33:0x007a, B:35:0x0082, B:37:0x0086, B:38:0x008f, B:39:0x009a, B:41:0x009e, B:42:0x00c5, B:44:0x00d3), top: B:104:0x004c }] */
    @Override // com.thinkup.basead.exoplayer.omo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(long r19, long r21) throws com.thinkup.basead.exoplayer.on, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.o0m.o(long, long):void");
    }

    private o0m(Handler handler, on onVar, com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mo> onVar2, m0 m0Var) {
        super(1);
        this.o0o = onVar2;
        this.o0m = false;
        this.o0n = new on.o(handler, onVar);
        this.oo0 = m0Var;
        m0Var.o(new o(this, (byte) 0));
        this.ooo = new com.thinkup.basead.exoplayer.nm();
        this.oom = com.thinkup.basead.exoplayer.n.oo.oo();
        this.m00 = 0;
        this.m0m = true;
    }

    private void m(com.thinkup.basead.exoplayer.no noVar) throws com.thinkup.basead.exoplayer.on, InterruptedException {
        com.thinkup.basead.exoplayer.no noVar2 = this.om0;
        this.om0 = noVar;
        if (!m00.o(noVar.mn, noVar2 == null ? null : noVar2.mn)) {
            if (this.om0.mn != null) {
                com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mo> onVar = this.o0o;
                if (onVar != null) {
                    com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mo> omVarO = onVar.o(Looper.myLooper(), this.om0.mn);
                    this.onn = omVarO;
                    if (omVarO == this.onm) {
                        this.o0o.o(omVarO);
                    }
                } else {
                    throw com.thinkup.basead.exoplayer.on.o(new IllegalStateException("Media requires a DrmSessionManager"), o0n());
                }
            } else {
                this.onn = null;
            }
        }
        if (this.m0o) {
            this.m00 = 1;
        } else {
            m0m();
            m0o();
            this.m0m = true;
        }
        this.omo = noVar.om0;
        this.omm = noVar.omo;
        this.o0n.o(noVar);
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final oom o(oom oomVar) {
        return this.oo0.o(oomVar);
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o(boolean z) {
        com.thinkup.basead.exoplayer.n.o0 o0Var = new com.thinkup.basead.exoplayer.n.o0();
        this.oon = o0Var;
        this.o0n.o(o0Var);
        int i = o0m().m;
        if (i != 0) {
            this.oo0.n(i);
        } else {
            this.oo0.on();
        }
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o(long j, boolean z) throws InterruptedException, com.thinkup.basead.exoplayer.on {
        this.oo0.mo();
        this.m0n = j;
        this.mo0 = true;
        this.moo = true;
        this.mom = false;
        this.mon = false;
        if (this.omn != null) {
            this.mm0 = false;
            if (this.m00 != 0) {
                m0m();
                m0o();
                return;
            }
            this.on0 = null;
            com.thinkup.basead.exoplayer.n.m0 m0Var = this.ono;
            if (m0Var != null) {
                m0Var.oo();
                this.ono = null;
            }
            this.omn.o0();
            this.m0o = false;
        }
    }

    @Override // com.thinkup.basead.exoplayer.o, com.thinkup.basead.exoplayer.om0.m
    public final void o(int i, Object obj) {
        if (i == 2) {
            this.oo0.o(((Float) obj).floatValue());
        } else if (i != 3) {
            super.o(i, obj);
        } else {
            this.oo0.o((com.thinkup.basead.exoplayer.m.m) obj);
        }
    }

    private void o(com.thinkup.basead.exoplayer.n.oo ooVar) {
        if (!this.mo0 || ooVar.m()) {
            return;
        }
        if (Math.abs(ooVar.om - this.m0n) > 500000) {
            this.m0n = ooVar.om;
        }
        this.mo0 = false;
    }
}
