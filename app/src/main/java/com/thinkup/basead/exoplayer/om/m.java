package com.thinkup.basead.exoplayer.om;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.onm;
import com.thinkup.basead.exoplayer.nm;
import com.thinkup.basead.exoplayer.no;
import com.thinkup.basead.exoplayer.o0.mn;
import com.thinkup.basead.exoplayer.o0.om;
import com.thinkup.basead.exoplayer.o0.on;
import com.thinkup.basead.exoplayer.om.o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes7.dex */
public abstract class m extends com.thinkup.basead.exoplayer.o {
    protected static final int nm = 0;
    protected static final int nn = 1;
    protected static final int o00 = 3;
    private static final String o0m = "MediaCodecRenderer";
    private static final long o0n = 1000;
    private static final int om0 = 1;
    private static final int omm = 0;
    private static final int omn = 1;
    private static final int omo = 2;
    private static final int on0 = 2;
    private static final int onm = 32;
    private static final byte[] ono = m00.on("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private static final int oo0 = 0;
    private static final int oom = 2;
    private static final int oon = 0;
    private static final int ooo = 1;

    @Nullable
    private final on<mn> m00;
    private final com.thinkup.basead.exoplayer.n.oo m0m;
    private final com.thinkup.basead.exoplayer.n.oo m0n;
    private final boolean m0o;
    private om<mn> mm0;
    private MediaCodec mmm;
    private com.thinkup.basead.exoplayer.om.o mmn;
    private om<mn> mmo;
    private int mn0;
    private boolean mnm;
    private boolean mnn;
    private boolean mno;
    private final nm mo0;
    private final MediaCodec.BufferInfo mom;
    private no mon;
    private final List<Long> moo;
    private boolean n00;
    private boolean n0m;
    private boolean n0n;
    private boolean n0o;
    private int nm0;
    private ByteBuffer nmm;
    private boolean nmn;
    private int nmo;
    private boolean nn0;
    private int nnm;
    private boolean nnn;
    private int nno;
    private boolean no0;
    private ByteBuffer[] nom;
    private long non;
    private ByteBuffer[] noo;
    private boolean o000;
    private boolean o00m;
    private boolean o00n;
    private boolean o00o;
    protected com.thinkup.basead.exoplayer.n.o0 o0o;
    private boolean o0o0;
    private final com.thinkup.basead.exoplayer.om.n onn;

    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface o0 {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface oo {
    }

    public m(int i, com.thinkup.basead.exoplayer.om.n nVar, @Nullable on<mn> onVar, boolean z) {
        super(i);
        com.thinkup.basead.exoplayer.mn.o.m(m00.o >= 16);
        this.onn = (com.thinkup.basead.exoplayer.om.n) com.thinkup.basead.exoplayer.mn.o.o(nVar);
        this.m00 = onVar;
        this.m0o = false;
        this.m0m = new com.thinkup.basead.exoplayer.n.oo(0);
        this.m0n = com.thinkup.basead.exoplayer.n.oo.oo();
        this.mo0 = new nm();
        this.moo = new ArrayList();
        this.mom = new MediaCodec.BufferInfo();
        this.nno = 0;
        this.nnm = 0;
    }

    private ByteBuffer m(int i) {
        return m00.o >= 21 ? this.mmm.getInputBuffer(i) : this.noo[i];
    }

    private boolean m00() {
        return this.nmo >= 0;
    }

    private void m0m() {
        this.nmo = -1;
        this.nmm = null;
    }

    private static long m0n() {
        return 0L;
    }

    private void m0o() {
        this.nm0 = -1;
        this.m0m.oo = null;
    }

    private void mo0() {
        MediaFormat outputFormat = this.mmm.getOutputFormat();
        if (this.mn0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.no0 = true;
            return;
        }
        if (this.n0m) {
            outputFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, 1);
        }
        o(this.mmm, outputFormat);
    }

    private void mom() throws com.thinkup.basead.exoplayer.on {
        if (this.nnm == 2) {
            omn();
            om0();
        } else {
            this.o00m = true;
            oon();
        }
    }

    private static boolean mon() {
        if (!"Amazon".equals(m00.n)) {
            return false;
        }
        String str = m00.o0;
        return "AFTM".equals(str) || "AFTB".equals(str);
    }

    private void moo() {
        if (m00.o < 21) {
            this.nom = this.mmm.getOutputBuffers();
        }
    }

    private boolean o0(long j) {
        int size = this.moo.size();
        for (int i = 0; i < size; i++) {
            if (this.moo.get(i).longValue() == j) {
                this.moo.remove(i);
                return true;
            }
        }
        return false;
    }

    private void onm() {
        if (m00.o < 21) {
            this.noo = this.mmm.getInputBuffers();
            this.nom = this.mmm.getOutputBuffers();
        }
    }

    private void onn() {
        if (m00.o < 21) {
            this.noo = null;
            this.nom = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean ono() throws android.media.MediaCodec.CryptoException, com.thinkup.basead.exoplayer.on {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.m.ono():boolean");
    }

    public void n(long j) {
    }

    @Override // com.thinkup.basead.exoplayer.o
    public void nm() {
    }

    @Override // com.thinkup.basead.exoplayer.o
    public void nn() {
    }

    @Override // com.thinkup.basead.exoplayer.o, com.thinkup.basead.exoplayer.omm
    public final int no() {
        return 8;
    }

    public abstract int o(com.thinkup.basead.exoplayer.om.n nVar, on<mn> onVar, no noVar);

    public int o(com.thinkup.basead.exoplayer.om.o oVar, no noVar, no noVar2) {
        return 0;
    }

    public abstract void o(com.thinkup.basead.exoplayer.om.o oVar, MediaCodec mediaCodec, no noVar, MediaCrypto mediaCrypto);

    public abstract boolean o(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z);

    @Override // com.thinkup.basead.exoplayer.o
    public void o00() {
        this.mon = null;
        try {
            omn();
            try {
                om<mn> omVar = this.mm0;
                if (omVar != null) {
                    this.m00.o(omVar);
                }
                try {
                    om<mn> omVar2 = this.mmo;
                    if (omVar2 != null && omVar2 != this.mm0) {
                        this.m00.o(omVar2);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    om<mn> omVar3 = this.mmo;
                    if (omVar3 != null && omVar3 != this.mm0) {
                        this.m00.o(omVar3);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.mm0 != null) {
                    this.m00.o(this.mm0);
                }
                try {
                    om<mn> omVar4 = this.mmo;
                    if (omVar4 != null && omVar4 != this.mm0) {
                        this.m00.o(omVar4);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    om<mn> omVar5 = this.mmo;
                    if (omVar5 != null && omVar5 != this.mm0) {
                        this.m00.o(omVar5);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void om0() throws com.thinkup.basead.exoplayer.on {
        /*
            Method dump skipped, instructions count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.m.om0():void");
    }

    public final com.thinkup.basead.exoplayer.om.o omm() {
        return this.mmn;
    }

    public void omn() {
        this.non = -9223372036854775807L;
        m0o();
        m0m();
        this.o00n = false;
        this.nmn = false;
        this.moo.clear();
        if (m00.o < 21) {
            this.noo = null;
            this.nom = null;
        }
        this.mmn = null;
        this.nn0 = false;
        this.nnn = false;
        this.mno = false;
        this.mnm = false;
        this.mn0 = 0;
        this.mnn = false;
        this.n00 = false;
        this.n0m = false;
        this.n0n = false;
        this.no0 = false;
        this.o000 = false;
        this.nno = 0;
        this.nnm = 0;
        MediaCodec mediaCodec = this.mmm;
        if (mediaCodec != null) {
            this.o0o.m++;
            try {
                mediaCodec.stop();
                try {
                    this.mmm.release();
                    this.mmm = null;
                    om<mn> omVar = this.mm0;
                    if (omVar == null || this.mmo == omVar) {
                        return;
                    }
                    try {
                        this.m00.o(omVar);
                    } finally {
                    }
                } catch (Throwable th) {
                    this.mmm = null;
                    om<mn> omVar2 = this.mm0;
                    if (omVar2 != null && this.mmo != omVar2) {
                        try {
                            this.m00.o(omVar2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.mmm.release();
                    this.mmm = null;
                    om<mn> omVar3 = this.mm0;
                    if (omVar3 != null && this.mmo != omVar3) {
                        try {
                            this.m00.o(omVar3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.mmm = null;
                    om<mn> omVar4 = this.mm0;
                    if (omVar4 != null && this.mmo != omVar4) {
                        try {
                            this.m00.o(omVar4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    public final MediaCodec omo() {
        return this.mmm;
    }

    public void on0() throws com.thinkup.basead.exoplayer.on {
        this.non = -9223372036854775807L;
        m0o();
        m0m();
        this.o0o0 = true;
        this.o00n = false;
        this.nmn = false;
        this.moo.clear();
        this.n0n = false;
        this.no0 = false;
        if (this.mnm || ((this.n00 && this.o000) || this.nnm != 0)) {
            omn();
            om0();
        } else {
            this.mmm.flush();
            this.nnn = false;
        }
        if (!this.nn0 || this.mon == null) {
            return;
        }
        this.nno = 1;
    }

    public boolean oom() {
        return this.o00m;
    }

    public void oon() {
    }

    public boolean ooo() {
        if (this.mon == null || this.o00n) {
            return false;
        }
        if (oo0() || m00()) {
            return true;
        }
        return this.non != -9223372036854775807L && SystemClock.elapsedRealtime() < this.non;
    }

    /* renamed from: com.thinkup.basead.exoplayer.om.m$m, reason: collision with other inner class name */
    public static class C0477m extends Exception {
        private static final int om = -49999;
        private static final int on = -49998;
        private static final int oo = -50000;
        public final boolean m;
        public final String n;
        public final String o;
        public final String o0;

        public C0477m(no noVar, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + noVar, th);
            this.o = noVar.m0;
            this.m = z;
            this.n = null;
            this.o0 = "com.google.android.exoplayer.MediaCodecTrackRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        @TargetApi(21)
        private static String o(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        private static String o(int i) {
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        public C0477m(no noVar, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + noVar, th);
            this.o = noVar.m0;
            this.m = z;
            this.n = str;
            String diagnosticInfo = null;
            if (m00.o >= 21 && (th instanceof MediaCodec.CodecException)) {
                diagnosticInfo = ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            this.o0 = diagnosticInfo;
        }
    }

    private ByteBuffer n(int i) {
        return m00.o >= 21 ? this.mmm.getOutputBuffer(i) : this.nom[i];
    }

    public void o(MediaCodec mediaCodec, MediaFormat mediaFormat) {
    }

    public void o(com.thinkup.basead.exoplayer.n.oo ooVar) {
    }

    private boolean m(boolean z) throws com.thinkup.basead.exoplayer.on {
        om<mn> omVar = this.mm0;
        if (omVar == null || (!z && this.m0o)) {
            return false;
        }
        int iOo = omVar.oo();
        if (iOo != 1) {
            return iOo != 4;
        }
        throw com.thinkup.basead.exoplayer.on.o(this.mm0.om(), o0n());
    }

    private static boolean o0(String str) {
        return m00.o == 21 && "OMX.google.aac.decoder".equals(str);
    }

    public void o(String str, long j, long j2) {
    }

    private static boolean n(String str) {
        int i = m00.o;
        if (i <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i > 19 || !"hb2000".equals(m00.m)) {
            return false;
        }
        return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
    }

    public boolean o(com.thinkup.basead.exoplayer.om.o oVar) {
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.omm
    public final int o(no noVar) throws com.thinkup.basead.exoplayer.on {
        try {
            return o(this.onn, this.m00, noVar);
        } catch (o0.m e) {
            throw com.thinkup.basead.exoplayer.on.o(e, o0n());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(com.thinkup.basead.exoplayer.no r5) throws com.thinkup.basead.exoplayer.on {
        /*
            r4 = this;
            com.thinkup.basead.exoplayer.no r0 = r4.mon
            r4.mon = r5
            com.thinkup.basead.exoplayer.o0.oo r5 = r5.mn
            r1 = 0
            if (r0 != 0) goto Lb
            r2 = r1
            goto Ld
        Lb:
            com.thinkup.basead.exoplayer.o0.oo r2 = r0.mn
        Ld:
            boolean r5 = com.thinkup.basead.exoplayer.mn.m00.o(r5, r2)
            if (r5 != 0) goto L47
            com.thinkup.basead.exoplayer.no r5 = r4.mon
            com.thinkup.basead.exoplayer.o0.oo r5 = r5.mn
            if (r5 == 0) goto L45
            com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> r5 = r4.m00
            if (r5 == 0) goto L35
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.thinkup.basead.exoplayer.no r2 = r4.mon
            com.thinkup.basead.exoplayer.o0.oo r2 = r2.mn
            com.thinkup.basead.exoplayer.o0.om r5 = r5.o(r1, r2)
            r4.mmo = r5
            com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mn> r1 = r4.mm0
            if (r5 != r1) goto L47
            com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> r1 = r4.m00
            r1.o(r5)
            goto L47
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r5.<init>(r0)
            int r0 = r4.o0n()
            com.thinkup.basead.exoplayer.on r5 = com.thinkup.basead.exoplayer.on.o(r5, r0)
            throw r5
        L45:
            r4.mmo = r1
        L47:
            com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mn> r5 = r4.mmo
            com.thinkup.basead.exoplayer.o0.om<com.thinkup.basead.exoplayer.o0.mn> r1 = r4.mm0
            r2 = 1
            if (r5 != r1) goto L86
            android.media.MediaCodec r5 = r4.mmm
            if (r5 == 0) goto L86
            com.thinkup.basead.exoplayer.om.o r5 = r4.mmn
            com.thinkup.basead.exoplayer.no r1 = r4.mon
            int r5 = r4.o(r5, r0, r1)
            if (r5 == 0) goto L86
            if (r5 == r2) goto L85
            r1 = 3
            if (r5 != r1) goto L7f
            r4.nn0 = r2
            r4.nno = r2
            int r5 = r4.mn0
            r1 = 2
            if (r5 == r1) goto L7c
            if (r5 != r2) goto L7b
            com.thinkup.basead.exoplayer.no r5 = r4.mon
            int r1 = r5.no
            int r3 = r0.no
            if (r1 != r3) goto L7b
            int r5 = r5.nm
            int r0 = r0.nm
            if (r5 != r0) goto L7b
            goto L7c
        L7b:
            r2 = 0
        L7c:
            r4.n0n = r2
            return
        L7f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
        L85:
            return
        L86:
            boolean r5 = r4.nnn
            if (r5 == 0) goto L8d
            r4.nnm = r2
            return
        L8d:
            r4.omn()
            r4.om0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.m.m(com.thinkup.basead.exoplayer.no):void");
    }

    public com.thinkup.basead.exoplayer.om.o o(com.thinkup.basead.exoplayer.om.n nVar, no noVar, boolean z) {
        return nVar.o(noVar.m0, z);
    }

    private void o(C0477m c0477m) throws com.thinkup.basead.exoplayer.on {
        throw com.thinkup.basead.exoplayer.on.o(c0477m, o0n());
    }

    @Override // com.thinkup.basead.exoplayer.o
    public void o(boolean z) {
        this.o0o = new com.thinkup.basead.exoplayer.n.o0();
    }

    @Override // com.thinkup.basead.exoplayer.o
    public void o(long j, boolean z) throws com.thinkup.basead.exoplayer.on {
        this.o00o = false;
        this.o00m = false;
        if (this.mmm != null) {
            on0();
        }
    }

    @Override // com.thinkup.basead.exoplayer.omo
    public final void o(long j, long j2) throws com.thinkup.basead.exoplayer.on {
        if (this.o00m) {
            oon();
            return;
        }
        if (this.mon == null) {
            this.m0n.o();
            int iO = o(this.mo0, this.m0n, true);
            if (iO != -5) {
                if (iO == -4) {
                    com.thinkup.basead.exoplayer.mn.o.m(this.m0n.n());
                    this.o00o = true;
                    mom();
                    return;
                }
                return;
            }
            m(this.mo0.o);
        }
        om0();
        if (this.mmm != null) {
            onm.o("drainAndFeed");
            while (m(j, j2)) {
            }
            while (ono()) {
            }
            onm.o();
            return;
        }
        this.o0o.o0 += m(j);
        this.m0n.o();
        int iO2 = o(this.mo0, this.m0n, false);
        if (iO2 == -5) {
            m(this.mo0.o);
        } else if (iO2 == -4) {
            com.thinkup.basead.exoplayer.mn.o.m(this.m0n.n());
            this.o00o = true;
            mom();
        }
    }

    private boolean m(long j, long j2) throws com.thinkup.basead.exoplayer.on {
        boolean zO;
        int iDequeueOutputBuffer;
        ByteBuffer outputBuffer;
        boolean z;
        if (!m00()) {
            if (this.n0o && this.o000) {
                try {
                    iDequeueOutputBuffer = this.mmm.dequeueOutputBuffer(this.mom, 0L);
                } catch (IllegalStateException unused) {
                    mom();
                    if (this.o00m) {
                        omn();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBuffer = this.mmm.dequeueOutputBuffer(this.mom, 0L);
            }
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = this.mmm.getOutputFormat();
                    if (this.mn0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                        this.no0 = true;
                    } else {
                        if (this.n0m) {
                            outputFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, 1);
                        }
                        o(this.mmm, outputFormat);
                    }
                    return true;
                }
                if (iDequeueOutputBuffer == -3) {
                    if (m00.o < 21) {
                        this.nom = this.mmm.getOutputBuffers();
                    }
                    return true;
                }
                if (this.mnn && (this.o00o || this.nnm == 2)) {
                    mom();
                }
                return false;
            }
            if (this.no0) {
                this.no0 = false;
                this.mmm.releaseOutputBuffer(iDequeueOutputBuffer, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.mom;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                mom();
                return false;
            }
            this.nmo = iDequeueOutputBuffer;
            if (m00.o >= 21) {
                outputBuffer = this.mmm.getOutputBuffer(iDequeueOutputBuffer);
            } else {
                outputBuffer = this.nom[iDequeueOutputBuffer];
            }
            this.nmm = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.mom.offset);
                ByteBuffer byteBuffer = this.nmm;
                MediaCodec.BufferInfo bufferInfo2 = this.mom;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            long j3 = this.mom.presentationTimeUs;
            int size = this.moo.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                if (this.moo.get(i).longValue() == j3) {
                    this.moo.remove(i);
                    z = true;
                    break;
                }
                i++;
            }
            this.nmn = z;
        }
        if (this.n0o && this.o000) {
            try {
                MediaCodec mediaCodec = this.mmm;
                ByteBuffer byteBuffer2 = this.nmm;
                int i2 = this.nmo;
                MediaCodec.BufferInfo bufferInfo3 = this.mom;
                zO = o(j, j2, mediaCodec, byteBuffer2, i2, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.nmn);
            } catch (IllegalStateException unused2) {
                mom();
                if (this.o00m) {
                    omn();
                }
                return false;
            }
        } else {
            MediaCodec mediaCodec2 = this.mmm;
            ByteBuffer byteBuffer3 = this.nmm;
            int i3 = this.nmo;
            MediaCodec.BufferInfo bufferInfo4 = this.mom;
            zO = o(j, j2, mediaCodec2, byteBuffer3, i3, bufferInfo4.flags, bufferInfo4.presentationTimeUs, this.nmn);
        }
        if (zO) {
            n(this.mom.presentationTimeUs);
            boolean z2 = (this.mom.flags & 4) != 0;
            m0m();
            if (!z2) {
                return true;
            }
            mom();
        }
        return false;
    }

    private static MediaCodec.CryptoInfo o(com.thinkup.basead.exoplayer.n.oo ooVar, int i) {
        MediaCodec.CryptoInfo cryptoInfoO = ooVar.o0.o();
        if (i == 0) {
            return cryptoInfoO;
        }
        if (cryptoInfoO.numBytesOfClearData == null) {
            cryptoInfoO.numBytesOfClearData = new int[1];
        }
        int[] iArr = cryptoInfoO.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return cryptoInfoO;
    }

    private static boolean o(String str) {
        int i = m00.o;
        if (i < 18) {
            return true;
        }
        if (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) {
            return true;
        }
        if (i == 19 && m00.o0.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    private static boolean o(String str, no noVar) {
        return m00.o < 21 && noVar.mm.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static int m(String str) {
        int i = m00.o;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = m00.o0;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = m00.m;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean m(com.thinkup.basead.exoplayer.om.o oVar) {
        String str = oVar.n;
        if (m00.o > 17 || !("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) {
            return "Amazon".equals(m00.n) && "AFTS".equals(m00.o0) && oVar.m0;
        }
        return true;
    }

    private static boolean m(String str, no noVar) {
        return m00.o <= 18 && noVar.ooo == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
