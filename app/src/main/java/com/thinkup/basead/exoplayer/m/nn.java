package com.thinkup.basead.exoplayer.m;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.adjust.sdk.Constants;
import com.thinkup.basead.exoplayer.m.m0;
import com.thinkup.basead.exoplayer.m.on;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.oom;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;

@TargetApi(16)
/* loaded from: classes7.dex */
public final class nn extends com.thinkup.basead.exoplayer.om.m implements com.thinkup.basead.exoplayer.mn.nm {
    private final Context o0m;
    private final on.o o0n;
    private MediaFormat om0;
    private int omm;
    private int omn;
    private int omo;
    private int on0;
    private boolean onm;
    private boolean onn;
    private long ono;
    private final m0 oo0;
    private boolean oom;
    private boolean oon;
    private int ooo;

    public final class o implements m0.n {
        private o() {
        }

        @Override // com.thinkup.basead.exoplayer.m.m0.n
        public final void o(int i) {
            nn.this.o0n.o(i);
        }

        public /* synthetic */ o(nn nnVar, byte b) {
            this();
        }

        @Override // com.thinkup.basead.exoplayer.m.m0.n
        public final void o() {
            nn.m(nn.this);
        }

        @Override // com.thinkup.basead.exoplayer.m.m0.n
        public final void o(int i, long j, long j2) {
            nn.this.o0n.o(i, j, j2);
        }
    }

    private nn(Context context, com.thinkup.basead.exoplayer.om.n nVar) {
        this(context, nVar, null);
    }

    public static /* synthetic */ boolean m(nn nnVar) {
        nnVar.onn = true;
        return true;
    }

    private void m00() {
        long jO = this.oo0.o(oom());
        if (jO != Long.MIN_VALUE) {
            if (!this.onn) {
                jO = Math.max(this.ono, jO);
            }
            this.ono = jO;
            this.onn = false;
        }
    }

    private static void onm() {
    }

    private static void onn() {
    }

    private static void ono() {
    }

    @Override // com.thinkup.basead.exoplayer.o, com.thinkup.basead.exoplayer.omo
    public final com.thinkup.basead.exoplayer.mn.nm n() {
        return this;
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void nm() {
        super.nm();
        this.oo0.o();
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void nn() {
        m00();
        this.oo0.m0();
        super.nn();
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final int o(com.thinkup.basead.exoplayer.om.o oVar, com.thinkup.basead.exoplayer.no noVar, com.thinkup.basead.exoplayer.no noVar2) {
        return 0;
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final long o0() {
        if (a_() == 2) {
            m00();
        }
        return this.ono;
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void o00() {
        try {
            this.oo0.mm();
            try {
                super.o00();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.o00();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final oom oo() {
        return this.oo0.om();
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.omo
    public final boolean oom() {
        return super.oom() && this.oo0.o0();
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void oon() throws com.thinkup.basead.exoplayer.on {
        try {
            this.oo0.n();
        } catch (m0.o0 e) {
            throw com.thinkup.basead.exoplayer.on.o(e, o0n());
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.omo
    public final boolean ooo() {
        return this.oo0.oo() || super.ooo();
    }

    private nn(Context context, com.thinkup.basead.exoplayer.om.n nVar, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar) {
        this(context, nVar, onVar, null, null);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void m(com.thinkup.basead.exoplayer.no noVar) throws com.thinkup.basead.exoplayer.on {
        super.m(noVar);
        this.o0n.o(noVar);
        this.omo = "audio/raw".equals(noVar.m0) ? noVar.oon : 2;
        this.omm = noVar.ooo;
        this.omn = noVar.om0;
        this.on0 = noVar.omo;
    }

    private nn(Context context, com.thinkup.basead.exoplayer.om.n nVar, @Nullable Handler handler, @Nullable on onVar) {
        this(context, nVar, null, handler, onVar);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final int o(com.thinkup.basead.exoplayer.om.n nVar, com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, com.thinkup.basead.exoplayer.no noVar) {
        boolean z;
        int i;
        int i2;
        String str = noVar.m0;
        if (!com.thinkup.basead.exoplayer.mn.nn.o(str)) {
            return 0;
        }
        int i3 = m00.o >= 21 ? 32 : 0;
        boolean zO = com.thinkup.basead.exoplayer.o.o(onVar, noVar.mn);
        if (zO && o(str) && nVar.o() != null) {
            return i3 | 12;
        }
        if (("audio/raw".equals(str) && !this.oo0.o(noVar.oon)) || !this.oo0.o(2)) {
            return 1;
        }
        com.thinkup.basead.exoplayer.o0.oo ooVar = noVar.mn;
        if (ooVar != null) {
            z = false;
            for (int i4 = 0; i4 < ooVar.m; i4++) {
                z |= ooVar.o(i4).o0;
            }
        } else {
            z = false;
        }
        com.thinkup.basead.exoplayer.om.o oVarO = nVar.o(str, z);
        if (oVarO == null) {
            return (!z || nVar.o(str, false) == null) ? 1 : 2;
        }
        if (zO) {
            return ((m00.o < 21 || (((i = noVar.oom) == -1 || oVarO.o(i)) && ((i2 = noVar.ooo) == -1 || oVarO.m(i2)))) ? 4 : 3) | i3 | 8;
        }
        return 2;
    }

    private nn(Context context, com.thinkup.basead.exoplayer.om.n nVar, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, @Nullable Handler handler, @Nullable on onVar2) {
        this(context, nVar, onVar, handler, onVar2, null, new om[0]);
    }

    public nn(Context context, com.thinkup.basead.exoplayer.om.n nVar, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, @Nullable Handler handler, @Nullable on onVar2, @Nullable n nVar2, om... omVarArr) {
        this(context, nVar, onVar, handler, onVar2, new n0(nVar2, omVarArr));
    }

    private nn(Context context, com.thinkup.basead.exoplayer.om.n nVar, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, @Nullable Handler handler, @Nullable on onVar2, m0 m0Var) {
        super(1, nVar, onVar, false);
        this.o0m = context.getApplicationContext();
        this.oo0 = m0Var;
        this.o0n = new on.o(handler, onVar2);
        m0Var.o(new o(this, (byte) 0));
    }

    private int m(com.thinkup.basead.exoplayer.om.o oVar, com.thinkup.basead.exoplayer.no noVar) {
        PackageManager packageManager;
        int i = m00.o;
        if (i >= 24 || !"OMX.google.raw.decoder".equals(oVar.n) || (i == 23 && (packageManager = this.o0m.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback"))) {
            return noVar.mo;
        }
        return -1;
    }

    private static boolean m(String str) {
        if (m00.o >= 24 || !"OMX.SEC.aac.dec".equals(str) || !Constants.REFERRER_API_SAMSUNG.equals(m00.n)) {
            return false;
        }
        String str2 = m00.m;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final com.thinkup.basead.exoplayer.om.o o(com.thinkup.basead.exoplayer.om.n nVar, com.thinkup.basead.exoplayer.no noVar, boolean z) {
        com.thinkup.basead.exoplayer.om.o oVarO;
        return (!o(noVar.m0) || (oVarO = nVar.o()) == null) ? super.o(nVar, noVar, z) : oVarO;
    }

    private boolean o(String str) {
        int iOo = com.thinkup.basead.exoplayer.mn.nn.oo(str);
        return iOo != 0 && this.oo0.o(iOo);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    @Override // com.thinkup.basead.exoplayer.om.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(com.thinkup.basead.exoplayer.om.o r8, android.media.MediaCodec r9, com.thinkup.basead.exoplayer.no r10, android.media.MediaCrypto r11) {
        /*
            r7 = this;
            r7.o0o()
            int r0 = com.thinkup.basead.exoplayer.mn.m00.o
            r1 = 23
            r2 = 24
            if (r0 >= r2) goto L2a
            java.lang.String r3 = "OMX.google.raw.decoder"
            java.lang.String r4 = r8.n
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L2a
            if (r0 != r1) goto L28
            android.content.Context r3 = r7.o0m
            android.content.pm.PackageManager r3 = r3.getPackageManager()
            if (r3 == 0) goto L28
            java.lang.String r4 = "android.software.leanback"
            boolean r3 = r3.hasSystemFeature(r4)
            if (r3 == 0) goto L28
            goto L2a
        L28:
            r3 = -1
            goto L2c
        L2a:
            int r3 = r10.mo
        L2c:
            r7.ooo = r3
            java.lang.String r3 = r8.n
            r4 = 0
            if (r0 >= r2) goto L61
            java.lang.String r2 = "OMX.SEC.aac.dec"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L61
            java.lang.String r2 = "samsung"
            java.lang.String r3 = com.thinkup.basead.exoplayer.mn.m00.n
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L61
            java.lang.String r2 = com.thinkup.basead.exoplayer.mn.m00.m
            java.lang.String r3 = "zeroflte"
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L5f
            java.lang.String r3 = "herolte"
            boolean r3 = r2.startsWith(r3)
            if (r3 != 0) goto L5f
            java.lang.String r3 = "heroqlte"
            boolean r2 = r2.startsWith(r3)
            if (r2 == 0) goto L61
        L5f:
            r2 = 1
            goto L62
        L61:
            r2 = r4
        L62:
            r7.oon = r2
            boolean r2 = r8.mo
            r7.oom = r2
            java.lang.String r8 = r8.o0
            if (r8 != 0) goto L6e
            java.lang.String r8 = "audio/raw"
        L6e:
            int r2 = r7.ooo
            android.media.MediaFormat r3 = new android.media.MediaFormat
            r3.<init>()
            java.lang.String r5 = "mime"
            r3.setString(r5, r8)
            java.lang.String r8 = "channel-count"
            int r6 = r10.ooo
            r3.setInteger(r8, r6)
            java.lang.String r8 = "sample-rate"
            int r6 = r10.oom
            r3.setInteger(r8, r6)
            java.util.List<byte[]> r8 = r10.mm
            com.thinkup.basead.exoplayer.om.oo.o(r3, r8)
            java.lang.String r8 = "max-input-size"
            com.thinkup.basead.exoplayer.om.oo.o(r3, r8, r2)
            if (r0 < r1) goto L99
            java.lang.String r8 = "priority"
            r3.setInteger(r8, r4)
        L99:
            r8 = 0
            r9.configure(r3, r8, r11, r4)
            boolean r9 = r7.oom
            if (r9 == 0) goto La9
            r7.om0 = r3
            java.lang.String r8 = r10.m0
            r3.setString(r5, r8)
            return
        La9:
            r7.om0 = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.m.nn.o(com.thinkup.basead.exoplayer.om.o, android.media.MediaCodec, com.thinkup.basead.exoplayer.no, android.media.MediaCrypto):void");
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void o(String str, long j, long j2) {
        this.o0n.o(str, j, j2);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void o(MediaCodec mediaCodec, MediaFormat mediaFormat) throws com.thinkup.basead.exoplayer.on {
        int iOo;
        int[] iArr;
        int i;
        MediaFormat mediaFormat2 = this.om0;
        if (mediaFormat2 != null) {
            iOo = com.thinkup.basead.exoplayer.mn.nn.oo(mediaFormat2.getString("mime"));
            mediaFormat = this.om0;
        } else {
            iOo = this.omo;
        }
        int i2 = iOo;
        int integer = mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT);
        int integer2 = mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE);
        if (this.oon && integer == 6 && (i = this.omm) < 6) {
            iArr = new int[i];
            for (int i3 = 0; i3 < this.omm; i3++) {
                iArr[i3] = i3;
            }
        } else {
            iArr = null;
        }
        try {
            this.oo0.o(i2, integer, integer2, iArr, this.omn, this.on0);
        } catch (m0.o e) {
            throw com.thinkup.basead.exoplayer.on.o(e, o0n());
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void o(boolean z) {
        super.o(z);
        this.o0n.o(((com.thinkup.basead.exoplayer.om.m) this).o0o);
        int i = o0m().m;
        if (i != 0) {
            this.oo0.n(i);
        } else {
            this.oo0.on();
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void o(long j, boolean z) throws com.thinkup.basead.exoplayer.on {
        super.o(j, z);
        this.oo0.mo();
        this.ono = j;
        this.onm = true;
        this.onn = true;
    }

    @Override // com.thinkup.basead.exoplayer.mn.nm
    public final oom o(oom oomVar) {
        return this.oo0.o(oomVar);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void o(com.thinkup.basead.exoplayer.n.oo ooVar) {
        if (!this.onm || ooVar.m()) {
            return;
        }
        if (Math.abs(ooVar.om - this.ono) > 500000) {
            this.ono = ooVar.om;
        }
        this.onm = false;
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final boolean o(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws com.thinkup.basead.exoplayer.on {
        if (this.oom && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            ((com.thinkup.basead.exoplayer.om.m) this).o0o.om++;
            this.oo0.m();
            return true;
        }
        try {
            if (!this.oo0.o(byteBuffer, j3)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i, false);
            ((com.thinkup.basead.exoplayer.om.m) this).o0o.oo++;
            return true;
        } catch (m0.m | m0.o0 e) {
            throw com.thinkup.basead.exoplayer.on.o(e, o0n());
        }
    }

    @Override // com.thinkup.basead.exoplayer.o, com.thinkup.basead.exoplayer.om0.m
    public final void o(int i, Object obj) {
        if (i == 2) {
            this.oo0.o(((Float) obj).floatValue());
        } else if (i != 3) {
            super.o(i, obj);
        } else {
            this.oo0.o((m) obj);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static MediaFormat o(com.thinkup.basead.exoplayer.no noVar, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, noVar.ooo);
        mediaFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE, noVar.oom);
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, noVar.mm);
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "max-input-size", i);
        if (m00.o >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        }
        return mediaFormat;
    }

    private static boolean o(com.thinkup.basead.exoplayer.no noVar, com.thinkup.basead.exoplayer.no noVar2) {
        return noVar.m0.equals(noVar2.m0) && noVar.ooo == noVar2.ooo && noVar.oom == noVar2.oom && noVar.om0 == 0 && noVar.omo == 0 && noVar2.om0 == 0 && noVar2.omo == 0 && noVar.m(noVar2);
    }

    private int o(com.thinkup.basead.exoplayer.om.o oVar, com.thinkup.basead.exoplayer.no noVar) {
        PackageManager packageManager;
        int i = m00.o;
        if (i >= 24 || !"OMX.google.raw.decoder".equals(oVar.n) || (i == 23 && (packageManager = this.o0m.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback"))) {
            return noVar.mo;
        }
        return -1;
    }
}
