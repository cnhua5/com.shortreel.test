package com.thinkup.basead.exoplayer.n0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.nn;
import com.thinkup.basead.exoplayer.mn.onm;
import com.thinkup.basead.exoplayer.n0.m0;
import com.thinkup.basead.exoplayer.no;
import com.thinkup.basead.exoplayer.o0.mn;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;

@TargetApi(16)
/* loaded from: classes7.dex */
public class oo extends com.thinkup.basead.exoplayer.om.m {
    private static final String o0n = "MediaCodecVideoRenderer";
    private static final int[] om0 = {1920, 1600, 1440, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 960, 854, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 540, 480};
    private static boolean omm = false;
    private static boolean omn = false;
    private static final int omo = 10;
    private static final String oo0 = "crop-left";
    private static final String oom = "crop-bottom";
    private static final String oon = "crop-top";
    private static final String ooo = "crop-right";
    private final int m00;
    private final long[] m0m;
    private final long[] m0n;
    private final boolean m0o;
    private int mm0;
    private long mmm;
    private long mmn;
    private boolean mmo;
    private long mn0;
    private int mnm;
    private int mnn;
    private int mno;
    private o mo0;
    private Surface mom;
    private Surface mon;
    private boolean moo;
    private long n00;
    private float n0m;
    private int n0n;
    private int n0o;
    private int nm0;
    private float nmm;
    private boolean nmn;
    private int nmo;
    private int nn0;
    private long nnm;
    private int nnn;
    private long nno;
    private int no0;
    private float nom;
    private int non;
    private int noo;
    m o0m;
    private final Context on0;
    private final m0.o onm;
    private final long onn;
    private final om ono;

    @TargetApi(23)
    public final class m implements MediaCodec.OnFrameRenderedListener {
        public /* synthetic */ m(oo ooVar, MediaCodec mediaCodec, byte b) {
            this(mediaCodec);
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public final void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            oo ooVar = oo.this;
            if (this != ooVar.o0m) {
                return;
            }
            ooVar.ono();
        }

        private m(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }
    }

    public static final class o {
        public final int m;
        public final int n;
        public final int o;

        public o(int i, int i2, int i3) {
            this.o = i;
            this.m = i2;
            this.n = i3;
        }
    }

    private oo(Context context, com.thinkup.basead.exoplayer.om.n nVar) {
        this(context, nVar, (byte) 0);
    }

    private static boolean m0(long j) {
        return j < -500000;
    }

    private void m00() {
        if (this.mmo) {
            this.onm.o(this.mom);
        }
    }

    private void m0m() {
        int i = this.n0n;
        if (i == -1 && this.no0 == -1) {
            return;
        }
        if (this.non == i && this.nm0 == this.no0 && this.nmo == this.noo && this.nmm == this.nom) {
            return;
        }
        this.onm.o(i, this.no0, this.noo, this.nom);
        this.non = this.n0n;
        this.nm0 = this.no0;
        this.nmo = this.noo;
        this.nmm = this.nom;
    }

    private void m0n() {
        int i = this.non;
        if (i == -1 && this.nm0 == -1) {
            return;
        }
        this.onm.o(i, this.nm0, this.nmo, this.nmm);
    }

    private void m0o() {
        this.non = -1;
        this.nm0 = -1;
        this.nmm = -1.0f;
        this.nmo = -1;
    }

    private void mo0() {
        if (this.mno > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.onm.o(this.mno, jElapsedRealtime - this.mn0);
            this.mno = 0;
            this.mn0 = jElapsedRealtime;
        }
    }

    private static boolean moo() {
        return m00.o <= 22 && "foster".equals(m00.m) && "NVIDIA".equals(m00.n);
    }

    private static boolean o0(long j) {
        return on(j);
    }

    private boolean om(long j) throws com.thinkup.basead.exoplayer.on {
        int iM = m(j);
        if (iM == 0) {
            return false;
        }
        ((com.thinkup.basead.exoplayer.om.m) this).o0o.mo++;
        m(this.mnn + iM);
        on0();
        return true;
    }

    private static boolean on(long j) {
        return j < -30000;
    }

    private void onm() {
        this.mmn = this.onn > 0 ? SystemClock.elapsedRealtime() + this.onn : -9223372036854775807L;
    }

    private void onn() {
        MediaCodec mediaCodecOmo;
        byte b = 0;
        this.mmo = false;
        if (m00.o < 23 || !this.nmn || (mediaCodecOmo = omo()) == null) {
            return;
        }
        this.o0m = new m(this, mediaCodecOmo, b);
    }

    private static boolean oo(long j) {
        return j < -500000;
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void m(no noVar) throws com.thinkup.basead.exoplayer.on {
        super.m(noVar);
        this.onm.o(noVar);
        this.n0m = noVar.o0o;
        this.n0o = noVar.o00;
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    @CallSuper
    public final void n(long j) {
        this.mnn--;
        while (true) {
            int i = this.nnn;
            if (i == 0 || j < this.m0n[0]) {
                return;
            }
            long[] jArr = this.m0m;
            this.nnm = jArr[0];
            int i2 = i - 1;
            this.nnn = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.m0n;
            System.arraycopy(jArr2, 1, jArr2, 0, this.nnn);
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void nm() {
        super.nm();
        this.mno = 0;
        this.mn0 = SystemClock.elapsedRealtime();
        this.n00 = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void nn() {
        this.mmn = -9223372036854775807L;
        mo0();
        super.nn();
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final int o(com.thinkup.basead.exoplayer.om.n nVar, com.thinkup.basead.exoplayer.o0.on<mn> onVar, no noVar) {
        boolean z;
        int i;
        int i2;
        String str = noVar.m0;
        if (!nn.m(str)) {
            return 0;
        }
        com.thinkup.basead.exoplayer.o0.oo ooVar = noVar.mn;
        if (ooVar != null) {
            z = false;
            for (int i3 = 0; i3 < ooVar.m; i3++) {
                z |= ooVar.o(i3).o0;
            }
        } else {
            z = false;
        }
        com.thinkup.basead.exoplayer.om.o oVarO = nVar.o(str, z);
        if (oVarO == null) {
            return (!z || nVar.o(str, false) == null) ? 1 : 2;
        }
        if (!com.thinkup.basead.exoplayer.o.o(onVar, ooVar)) {
            return 2;
        }
        boolean zM = oVarO.m(noVar.oo);
        if (zM && (i = noVar.no) > 0 && (i2 = noVar.nm) > 0) {
            if (m00.o >= 21) {
                zM = oVarO.o(i, i2, noVar.nn);
            } else {
                boolean z2 = i * i2 <= com.thinkup.basead.exoplayer.om.o0.m();
                if (!z2) {
                    Log.d(o0n, "FalseCheck [legacyFrameSize, " + noVar.no + TextureRenderKeys.KEY_IS_X + noVar.nm + "] [" + m00.oo + "]");
                }
                zM = z2;
            }
        }
        return (zM ? 4 : 3) | (oVarO.om ? 16 : 8) | (oVarO.on ? 32 : 0);
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void o00() {
        this.n0n = -1;
        this.no0 = -1;
        this.nom = -1.0f;
        this.n0m = -1.0f;
        this.nnm = -9223372036854775807L;
        this.nno = -9223372036854775807L;
        this.nnn = 0;
        m0o();
        onn();
        this.ono.m();
        this.o0m = null;
        this.nmn = false;
        try {
            super.o00();
        } finally {
            this.onm.m(((com.thinkup.basead.exoplayer.om.m) this).o0o);
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    @CallSuper
    public final void omn() {
        try {
            super.omn();
            this.mnn = 0;
            Surface surface = this.mon;
            if (surface != null) {
                if (this.mom == surface) {
                    this.mom = null;
                }
                surface.release();
                this.mon = null;
            }
        } catch (Throwable th) {
            this.mnn = 0;
            if (this.mon != null) {
                Surface surface2 = this.mom;
                Surface surface3 = this.mon;
                if (surface2 == surface3) {
                    this.mom = null;
                }
                surface3.release();
                this.mon = null;
            }
            throw th;
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    @CallSuper
    public final void on0() throws com.thinkup.basead.exoplayer.on {
        super.on0();
        this.mnn = 0;
    }

    public final void ono() {
        if (this.mmo) {
            return;
        }
        this.mmo = true;
        this.onm.o(this.mom);
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.omo
    public final boolean ooo() {
        Surface surface;
        if (super.ooo() && (this.mmo || (((surface = this.mon) != null && this.mom == surface) || omo() == null || this.nmn))) {
            this.mmn = -9223372036854775807L;
            return true;
        }
        if (this.mmn == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.mmn) {
            return true;
        }
        this.mmn = -9223372036854775807L;
        return false;
    }

    private oo(Context context, com.thinkup.basead.exoplayer.om.n nVar, byte b) {
        this(context, nVar, null, null);
    }

    private oo(Context context, com.thinkup.basead.exoplayer.om.n nVar, @Nullable Handler handler, @Nullable m0 m0Var) {
        this(context, nVar, 0L, null, handler, m0Var, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo(Context context, com.thinkup.basead.exoplayer.om.n nVar, long j, @Nullable com.thinkup.basead.exoplayer.o0.on<mn> onVar, @Nullable Handler handler, @Nullable m0 m0Var, int i) {
        super(2, nVar, onVar, false);
        boolean z = false;
        this.onn = j;
        this.m00 = i;
        Context applicationContext = context.getApplicationContext();
        this.on0 = applicationContext;
        this.ono = new om(applicationContext);
        this.onm = new m0.o(handler, m0Var);
        if (m00.o <= 22 && "foster".equals(m00.m) && "NVIDIA".equals(m00.n)) {
            z = true;
        }
        this.m0o = z;
        this.m0m = new long[10];
        this.m0n = new long[10];
        this.nnm = -9223372036854775807L;
        this.nno = -9223372036854775807L;
        this.mmn = -9223372036854775807L;
        this.n0n = -1;
        this.no0 = -1;
        this.nom = -1.0f;
        this.n0m = -1.0f;
        this.mm0 = 1;
        m0o();
    }

    private static boolean m(long j, long j2) {
        return on(j) && j2 > SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
    }

    private void m(MediaCodec mediaCodec, int i) {
        onm.o("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        onm.o();
        m(1);
    }

    private void n(MediaCodec mediaCodec, int i) {
        m0m();
        onm.o("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        onm.o();
        this.n00 = SystemClock.elapsedRealtime() * 1000;
        ((com.thinkup.basead.exoplayer.om.m) this).o0o.oo++;
        this.mnm = 0;
        ono();
    }

    private void m(int i) {
        com.thinkup.basead.exoplayer.n.o0 o0Var = ((com.thinkup.basead.exoplayer.om.m) this).o0o;
        o0Var.on += i;
        this.mno += i;
        int i2 = this.mnm + i;
        this.mnm = i2;
        o0Var.m0 = Math.max(i2, o0Var.m0);
        if (this.mno >= this.m00) {
            mo0();
        }
    }

    private boolean m(com.thinkup.basead.exoplayer.om.o oVar) {
        if (m00.o < 23 || this.nmn || o(oVar.n)) {
            return false;
        }
        return !oVar.m0 || n.o(this.on0);
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void o(boolean z) {
        super.o(z);
        int i = o0m().m;
        this.nn0 = i;
        this.nmn = i != 0;
        this.onm.o(((com.thinkup.basead.exoplayer.om.m) this).o0o);
        this.ono.o();
    }

    private static int m(com.thinkup.basead.exoplayer.om.o oVar, no noVar) {
        if (noVar.mo != -1) {
            int size = noVar.mm.size();
            int length = 0;
            for (int i = 0; i < size; i++) {
                length += noVar.mm.get(i).length;
            }
            return noVar.mo + length;
        }
        return o(oVar, noVar.m0, noVar.no, noVar.nm);
    }

    @Override // com.thinkup.basead.exoplayer.o
    public final void o(no[] noVarArr, long j) {
        if (this.nnm == -9223372036854775807L) {
            this.nnm = j;
        } else {
            int i = this.nnn;
            if (i == this.m0m.length) {
                Log.w(o0n, "Too many stream changes, so dropping offset: " + this.m0m[this.nnn - 1]);
            } else {
                this.nnn = i + 1;
            }
            long[] jArr = this.m0m;
            int i2 = this.nnn;
            jArr[i2 - 1] = j;
            this.m0n[i2 - 1] = this.nno;
        }
        super.o(noVarArr, j);
    }

    @Override // com.thinkup.basead.exoplayer.om.m, com.thinkup.basead.exoplayer.o
    public final void o(long j, boolean z) throws com.thinkup.basead.exoplayer.on {
        super.o(j, z);
        onn();
        this.mmm = -9223372036854775807L;
        this.mnm = 0;
        this.nno = -9223372036854775807L;
        int i = this.nnn;
        if (i != 0) {
            this.nnm = this.m0m[i - 1];
            this.nnn = 0;
        }
        if (z) {
            onm();
        } else {
            this.mmn = -9223372036854775807L;
        }
    }

    @Override // com.thinkup.basead.exoplayer.o, com.thinkup.basead.exoplayer.om0.m
    public final void o(int i, Object obj) throws com.thinkup.basead.exoplayer.on {
        if (i != 1) {
            if (i == 4) {
                this.mm0 = ((Integer) obj).intValue();
                MediaCodec mediaCodecOmo = omo();
                if (mediaCodecOmo != null) {
                    mediaCodecOmo.setVideoScalingMode(this.mm0);
                    return;
                }
                return;
            }
            super.o(i, obj);
            return;
        }
        Surface surfaceO = (Surface) obj;
        if (surfaceO == null) {
            Surface surface = this.mon;
            if (surface != null) {
                surfaceO = surface;
            } else {
                com.thinkup.basead.exoplayer.om.o oVarOmm = omm();
                if (oVarOmm != null && m(oVarOmm)) {
                    surfaceO = n.o(this.on0, oVarOmm.m0);
                    this.mon = surfaceO;
                }
            }
        }
        if (this.mom != surfaceO) {
            this.mom = surfaceO;
            int iA_ = a_();
            if (iA_ == 1 || iA_ == 2) {
                MediaCodec mediaCodecOmo2 = omo();
                if (m00.o >= 23 && mediaCodecOmo2 != null && surfaceO != null && !this.moo) {
                    mediaCodecOmo2.setOutputSurface(surfaceO);
                } else {
                    omn();
                    om0();
                }
            }
            if (surfaceO != null && surfaceO != this.mon) {
                m0n();
                onn();
                if (iA_ == 2) {
                    onm();
                    return;
                }
                return;
            }
            m0o();
            onn();
            return;
        }
        if (surfaceO == null || surfaceO == this.mon) {
            return;
        }
        m0n();
        if (this.mmo) {
            this.onm.o(this.mom);
        }
    }

    private void o(Surface surface) throws com.thinkup.basead.exoplayer.on {
        if (surface == null) {
            Surface surface2 = this.mon;
            if (surface2 != null) {
                surface = surface2;
            } else {
                com.thinkup.basead.exoplayer.om.o oVarOmm = omm();
                if (oVarOmm != null && m(oVarOmm)) {
                    surface = n.o(this.on0, oVarOmm.m0);
                    this.mon = surface;
                }
            }
        }
        if (this.mom != surface) {
            this.mom = surface;
            int iA_ = a_();
            if (iA_ == 1 || iA_ == 2) {
                MediaCodec mediaCodecOmo = omo();
                if (m00.o >= 23 && mediaCodecOmo != null && surface != null && !this.moo) {
                    mediaCodecOmo.setOutputSurface(surface);
                } else {
                    omn();
                    om0();
                }
            }
            if (surface != null && surface != this.mon) {
                m0n();
                onn();
                if (iA_ == 2) {
                    onm();
                    return;
                }
                return;
            }
            m0o();
            onn();
            return;
        }
        if (surface == null || surface == this.mon) {
            return;
        }
        m0n();
        if (this.mmo) {
            this.onm.o(this.mom);
        }
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final boolean o(com.thinkup.basead.exoplayer.om.o oVar) {
        return this.mom != null || m(oVar);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void o(com.thinkup.basead.exoplayer.om.o oVar, MediaCodec mediaCodec, no noVar, MediaCrypto mediaCrypto) {
        o oVar2;
        no[] noVarArrO0o = o0o();
        int iMax = noVar.no;
        int iMax2 = noVar.nm;
        int iM = m(oVar, noVar);
        byte b = 0;
        if (noVarArrO0o.length == 1) {
            oVar2 = new o(iMax, iMax2, iM);
        } else {
            boolean z = false;
            for (no noVar2 : noVarArrO0o) {
                if (o(oVar.om, noVar, noVar2)) {
                    int i = noVar2.no;
                    z |= i == -1 || noVar2.nm == -1;
                    iMax = Math.max(iMax, i);
                    iMax2 = Math.max(iMax2, noVar2.nm);
                    iM = Math.max(iM, m(oVar, noVar2));
                }
            }
            if (z) {
                Log.w(o0n, "Resolutions unknown. Codec max resolution: " + iMax + TextureRenderKeys.KEY_IS_X + iMax2);
                Point pointO = o(oVar, noVar);
                if (pointO != null) {
                    iMax = Math.max(iMax, pointO.x);
                    iMax2 = Math.max(iMax2, pointO.y);
                    iM = Math.max(iM, o(oVar, noVar.m0, iMax, iMax2));
                    Log.w(o0n, "Codec max resolution adjusted to: " + iMax + TextureRenderKeys.KEY_IS_X + iMax2);
                }
            }
            oVar2 = new o(iMax, iMax2, iM);
        }
        this.mo0 = oVar2;
        boolean z2 = this.m0o;
        int i2 = this.nn0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", noVar.m0);
        mediaFormat.setInteger("width", noVar.no);
        mediaFormat.setInteger("height", noVar.nm);
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, noVar.mm);
        float f = noVar.nn;
        if (f != -1.0f) {
            mediaFormat.setFloat(com.ss.ttm.player.MediaFormat.KEY_FRAME_RATE, f);
        }
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "rotation-degrees", noVar.o00);
        com.thinkup.basead.exoplayer.n0.m mVar = noVar.oo0;
        if (mVar != null) {
            com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "color-transfer", mVar.n);
            com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "color-standard", mVar.o);
            com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "color-range", mVar.m);
            byte[] bArr = mVar.o0;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        mediaFormat.setInteger("max-width", oVar2.o);
        mediaFormat.setInteger("max-height", oVar2.m);
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "max-input-size", oVar2.n);
        int i3 = m00.o;
        if (i3 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        }
        if (z2) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i2 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i2);
        }
        if (this.mom == null) {
            com.thinkup.basead.exoplayer.mn.o.m(m(oVar));
            if (this.mon == null) {
                this.mon = n.o(this.on0, oVar.m0);
            }
            this.mom = this.mon;
        }
        mediaCodec.configure(mediaFormat, this.mom, mediaCrypto, 0);
        if (i3 < 23 || !this.nmn) {
            return;
        }
        this.o0m = new m(this, mediaCodec, b);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final int o(com.thinkup.basead.exoplayer.om.o oVar, no noVar, no noVar2) {
        if (!o(oVar.om, noVar, noVar2)) {
            return 0;
        }
        int i = noVar2.no;
        o oVar2 = this.mo0;
        if (i > oVar2.o || noVar2.nm > oVar2.m || m(oVar, noVar2) > this.mo0.n) {
            return 0;
        }
        return noVar.m(noVar2) ? 1 : 3;
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void o(String str, long j, long j2) {
        this.onm.o(str, j, j2);
        this.moo = o(str);
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    @CallSuper
    public final void o(com.thinkup.basead.exoplayer.n.oo ooVar) {
        this.mnn++;
        this.nno = Math.max(ooVar.om, this.nno);
        if (m00.o >= 23 || !this.nmn) {
            return;
        }
        ono();
    }

    @Override // com.thinkup.basead.exoplayer.om.m
    public final void o(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        boolean z = mediaFormat.containsKey(ooo) && mediaFormat.containsKey(oo0) && mediaFormat.containsKey(oom) && mediaFormat.containsKey(oon);
        if (z) {
            integer = (mediaFormat.getInteger(ooo) - mediaFormat.getInteger(oo0)) + 1;
        } else {
            integer = mediaFormat.getInteger("width");
        }
        this.n0n = integer;
        if (z) {
            integer2 = (mediaFormat.getInteger(oom) - mediaFormat.getInteger(oon)) + 1;
        } else {
            integer2 = mediaFormat.getInteger("height");
        }
        this.no0 = integer2;
        float f = this.n0m;
        this.nom = f;
        if (m00.o >= 21) {
            int i = this.n0o;
            if (i == 90 || i == 270) {
                int i2 = this.n0n;
                this.n0n = integer2;
                this.no0 = i2;
                this.nom = 1.0f / f;
            }
        } else {
            this.noo = this.n0o;
        }
        mediaCodec.setVideoScalingMode(this.mm0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r7 > androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) goto L62;
     */
    @Override // com.thinkup.basead.exoplayer.om.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(long r23, long r25, android.media.MediaCodec r27, java.nio.ByteBuffer r28, int r29, int r30, long r31, boolean r33) throws com.thinkup.basead.exoplayer.on, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.n0.oo.o(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean):boolean");
    }

    private void o(MediaCodec mediaCodec, int i) {
        onm.o("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        onm.o();
        ((com.thinkup.basead.exoplayer.om.m) this).o0o.om++;
    }

    @TargetApi(21)
    private void o(MediaCodec mediaCodec, int i, long j) {
        m0m();
        onm.o("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j);
        onm.o();
        this.n00 = SystemClock.elapsedRealtime() * 1000;
        ((com.thinkup.basead.exoplayer.om.m) this).o0o.oo++;
        this.mnm = 0;
        ono();
    }

    @TargetApi(23)
    private static void o(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    private static void o(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    private static MediaFormat o(no noVar, o oVar, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", noVar.m0);
        mediaFormat.setInteger("width", noVar.no);
        mediaFormat.setInteger("height", noVar.nm);
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, noVar.mm);
        float f = noVar.nn;
        if (f != -1.0f) {
            mediaFormat.setFloat(com.ss.ttm.player.MediaFormat.KEY_FRAME_RATE, f);
        }
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "rotation-degrees", noVar.o00);
        com.thinkup.basead.exoplayer.n0.m mVar = noVar.oo0;
        if (mVar != null) {
            com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "color-transfer", mVar.n);
            com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "color-standard", mVar.o);
            com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "color-range", mVar.m);
            byte[] bArr = mVar.o0;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        mediaFormat.setInteger("max-width", oVar.o);
        mediaFormat.setInteger("max-height", oVar.m);
        com.thinkup.basead.exoplayer.om.oo.o(mediaFormat, "max-input-size", oVar.n);
        if (m00.o >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i);
        }
        return mediaFormat;
    }

    private static o o(com.thinkup.basead.exoplayer.om.o oVar, no noVar, no[] noVarArr) {
        int iMax = noVar.no;
        int iMax2 = noVar.nm;
        int iM = m(oVar, noVar);
        if (noVarArr.length == 1) {
            return new o(iMax, iMax2, iM);
        }
        boolean z = false;
        for (no noVar2 : noVarArr) {
            if (o(oVar.om, noVar, noVar2)) {
                int i = noVar2.no;
                z |= i == -1 || noVar2.nm == -1;
                iMax = Math.max(iMax, i);
                iMax2 = Math.max(iMax2, noVar2.nm);
                iM = Math.max(iM, m(oVar, noVar2));
            }
        }
        if (z) {
            Log.w(o0n, "Resolutions unknown. Codec max resolution: " + iMax + TextureRenderKeys.KEY_IS_X + iMax2);
            Point pointO = o(oVar, noVar);
            if (pointO != null) {
                iMax = Math.max(iMax, pointO.x);
                iMax2 = Math.max(iMax2, pointO.y);
                iM = Math.max(iM, o(oVar, noVar.m0, iMax, iMax2));
                Log.w(o0n, "Codec max resolution adjusted to: " + iMax + TextureRenderKeys.KEY_IS_X + iMax2);
            }
        }
        return new o(iMax, iMax2, iM);
    }

    private static Point o(com.thinkup.basead.exoplayer.om.o oVar, no noVar) {
        int i = noVar.nm;
        int i2 = noVar.no;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : om0) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (m00.o >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point pointO = oVar.o(i6, i4);
                if (oVar.o(pointO.x, pointO.y, noVar.nn)) {
                    return pointO;
                }
            } else {
                int iO = m00.o(i4, 16) * 16;
                int iO2 = m00.o(i5, 16) * 16;
                if (iO * iO2 <= com.thinkup.basead.exoplayer.om.o0.m()) {
                    int i7 = z ? iO2 : iO;
                    if (!z) {
                        iO = iO2;
                    }
                    return new Point(i7, iO);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int o(com.thinkup.basead.exoplayer.om.o r5, java.lang.String r6, int r7, int r8) {
        /*
            r0 = -1
            if (r7 == r0) goto L9b
            if (r8 != r0) goto L7
            goto L9b
        L7:
            r6.getClass()
            int r1 = r6.hashCode()
            r2 = 4
            r3 = 3
            r4 = 2
            switch(r1) {
                case -1664118616: goto L4d;
                case -1662541442: goto L42;
                case 1187890754: goto L37;
                case 1331836730: goto L2c;
                case 1599127256: goto L21;
                case 1599127257: goto L16;
                default: goto L14;
            }
        L14:
            r6 = r0
            goto L57
        L16:
            java.lang.String r1 = "video/x-vnd.on2.vp9"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L1f
            goto L14
        L1f:
            r6 = 5
            goto L57
        L21:
            java.lang.String r1 = "video/x-vnd.on2.vp8"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L2a
            goto L14
        L2a:
            r6 = r2
            goto L57
        L2c:
            java.lang.String r1 = "video/avc"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L35
            goto L14
        L35:
            r6 = r3
            goto L57
        L37:
            java.lang.String r1 = "video/mp4v-es"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L40
            goto L14
        L40:
            r6 = r4
            goto L57
        L42:
            java.lang.String r1 = "video/hevc"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L4b
            goto L14
        L4b:
            r6 = 1
            goto L57
        L4d:
            java.lang.String r1 = "video/3gpp"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L56
            goto L14
        L56:
            r6 = 0
        L57:
            switch(r6) {
                case 0: goto L5b;
                case 1: goto L96;
                case 2: goto L5b;
                case 3: goto L5e;
                case 4: goto L5b;
                case 5: goto L96;
                default: goto L5a;
            }
        L5a:
            return r0
        L5b:
            int r7 = r7 * r8
        L5c:
            r2 = r4
            goto L97
        L5e:
            java.lang.String r6 = com.thinkup.basead.exoplayer.mn.m00.o0
            java.lang.String r1 = "BRAVIA 4K 2015"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L95
            java.lang.String r1 = "Amazon"
            java.lang.String r2 = com.thinkup.basead.exoplayer.mn.m00.n
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L87
            java.lang.String r1 = "KFSOWI"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L95
            java.lang.String r1 = "AFTS"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L87
            boolean r5 = r5.m0
            if (r5 == 0) goto L87
            goto L95
        L87:
            r5 = 16
            int r6 = com.thinkup.basead.exoplayer.mn.m00.o(r7, r5)
            int r5 = com.thinkup.basead.exoplayer.mn.m00.o(r8, r5)
            int r6 = r6 * r5
            int r7 = r6 * 256
            goto L5c
        L95:
            return r0
        L96:
            int r7 = r7 * r8
        L97:
            int r7 = r7 * r3
            int r2 = r2 * r4
            int r7 = r7 / r2
            return r7
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.n0.oo.o(com.thinkup.basead.exoplayer.om.o, java.lang.String, int, int):int");
    }

    private static boolean o(boolean z, no noVar, no noVar2) {
        if (noVar.m0.equals(noVar2.m0) && noVar.o00 == noVar2.o00) {
            return (z || (noVar.no == noVar2.no && noVar.nm == noVar2.nm)) && m00.o(noVar.oo0, noVar2.oo0);
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean o(String str) {
        if (m00.o >= 27 || str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (oo.class) {
            try {
                if (!omm) {
                    String str2 = m00.m;
                    switch (str2.hashCode()) {
                        case -2144781245:
                            if (str2.equals("GIONEE_SWW1609")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -2144781185:
                            if (str2.equals("GIONEE_SWW1627")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -2144781160:
                            if (str2.equals("GIONEE_SWW1631")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -2097309513:
                            if (str2.equals("K50a40")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -2022874474:
                            if (str2.equals("CP8676_I02")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1978993182:
                            if (str2.equals("NX541J")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1978990237:
                            if (str2.equals("NX573J")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1936688988:
                            if (str2.equals("PGN528")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1936688066:
                            if (str2.equals("PGN610")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1936688065:
                            if (str2.equals("PGN611")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1931988508:
                            if (str2.equals("AquaPowerM")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1696512866:
                            if (str2.equals("XT1663")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1680025915:
                            if (str2.equals("ComioS1")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1615810839:
                            if (str2.equals("Phantom6")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1554255044:
                            if (str2.equals("vernee_M5")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1481772737:
                            if (str2.equals("panell_dl")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1481772730:
                            if (str2.equals("panell_ds")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1481772729:
                            if (str2.equals("panell_dt")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1320080169:
                            if (str2.equals("GiONEE_GBL7319")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1217592143:
                            if (str2.equals("BRAVIA_ATV2")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1180384755:
                            if (str2.equals("iris60")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1139198265:
                            if (str2.equals("Slate_Pro")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -1052835013:
                            if (str2.equals("namath")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -993250464:
                            if (str2.equals("A10-70F")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -965403638:
                            if (str2.equals("s905x018")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -958336948:
                            if (str2.equals("ELUGA_Ray_X")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -879245230:
                            if (str2.equals("tcl_eu")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -842500323:
                            if (str2.equals("nicklaus_f")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -821392978:
                            if (str2.equals("A7000-a")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -797483286:
                            if (str2.equals("SVP-DTV15")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -794946968:
                            if (str2.equals("watson")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -788334647:
                            if (str2.equals("whyred")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -782144577:
                            if (str2.equals("OnePlus5T")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -575125681:
                            if (str2.equals("GiONEE_CBL7513")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -521118391:
                            if (str2.equals("GIONEE_GBL7360")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -430914369:
                            if (str2.equals("Pixi4-7_3G")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -290434366:
                            if (str2.equals("taido_row")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -282781963:
                            if (str2.equals("BLACK-1X")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -277133239:
                            if (str2.equals("Z12_PRO")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -173639913:
                            if (str2.equals("ELUGA_A3_Pro")) {
                                omn = true;
                                break;
                            }
                            break;
                        case -56598463:
                            if (str2.equals("woods_fn")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2126:
                            if (str2.equals("C1")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2564:
                            if (str2.equals("Q5")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2715:
                            if (str2.equals("V1")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2719:
                            if (str2.equals("V5")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 3483:
                            if (str2.equals("mh")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 73405:
                            if (str2.equals("JGZ")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 75739:
                            if (str2.equals("M5c")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 76779:
                            if (str2.equals("MX6")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 78669:
                            if (str2.equals("P85")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 79305:
                            if (str2.equals("PLE")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 80618:
                            if (str2.equals("QX1")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 88274:
                            if (str2.equals("Z80")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 98846:
                            if (str2.equals("cv1")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 98848:
                            if (str2.equals("cv3")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 99329:
                            if (str2.equals("deb")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 101481:
                            if (str2.equals("flo")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1513190:
                            if (str2.equals("1601")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1514184:
                            if (str2.equals("1713")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1514185:
                            if (str2.equals("1714")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2436959:
                            if (str2.equals("P681")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2463773:
                            if (str2.equals("Q350")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2464648:
                            if (str2.equals("Q427")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2689555:
                            if (str2.equals("XE2X")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 3351335:
                            if (str2.equals("mido")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 3386211:
                            if (str2.equals("p212")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 41325051:
                            if (str2.equals("MEIZU_M5")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 55178625:
                            if (str2.equals("Aura_Note_2")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 61542055:
                            if (str2.equals("A1601")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 65355429:
                            if (str2.equals("E5643")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66214468:
                            if (str2.equals("F3111")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66214470:
                            if (str2.equals("F3113")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66214473:
                            if (str2.equals("F3116")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66215429:
                            if (str2.equals("F3211")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66215431:
                            if (str2.equals("F3213")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66215433:
                            if (str2.equals("F3215")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 66216390:
                            if (str2.equals("F3311")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 76402249:
                            if (str2.equals("PRO7S")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 76404105:
                            if (str2.equals("Q4260")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 76404911:
                            if (str2.equals("Q4310")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 80963634:
                            if (str2.equals("V23GB")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 82882791:
                            if (str2.equals("X3_HK")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 102844228:
                            if (str2.equals("le_x6")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 165221241:
                            if (str2.equals("A2016a40")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 182191441:
                            if (str2.equals("CPY83_I00")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 245388979:
                            if (str2.equals("marino_f")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 287431619:
                            if (str2.equals("griffin")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 307593612:
                            if (str2.equals("A7010a48")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 308517133:
                            if (str2.equals("A7020a48")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 316215098:
                            if (str2.equals("TB3-730F")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 316215116:
                            if (str2.equals("TB3-730X")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 316246811:
                            if (str2.equals("TB3-850F")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 316246818:
                            if (str2.equals("TB3-850M")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 407160593:
                            if (str2.equals("Pixi5-10_4G")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 507412548:
                            if (str2.equals("QM16XE_U")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 793982701:
                            if (str2.equals("GIONEE_WBL5708")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 794038622:
                            if (str2.equals("GIONEE_WBL7365")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 794040393:
                            if (str2.equals("GIONEE_WBL7519")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 835649806:
                            if (str2.equals("manning")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 917340916:
                            if (str2.equals("A7000plus")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 958008161:
                            if (str2.equals("j2xlteins")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1060579533:
                            if (str2.equals("panell_d")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1150207623:
                            if (str2.equals("LS-5017")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1176899427:
                            if (str2.equals("itel_S41")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1280332038:
                            if (str2.equals("hwALE-H")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1306947716:
                            if (str2.equals("EverStar_S")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1349174697:
                            if (str2.equals("htc_e56ml_dtul")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1522194893:
                            if (str2.equals("woods_f")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1691543273:
                            if (str2.equals("CPH1609")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1709443163:
                            if (str2.equals("iball8735_9806")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1865889110:
                            if (str2.equals("santoni")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1906253259:
                            if (str2.equals("PB2-670M")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 1977196784:
                            if (str2.equals("Infinix-X572")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2029784656:
                            if (str2.equals("HWBLN-H")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2030379515:
                            if (str2.equals("HWCAM-H")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2047190025:
                            if (str2.equals("ELUGA_Note")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2047252157:
                            if (str2.equals("ELUGA_Prim")) {
                                omn = true;
                                break;
                            }
                            break;
                        case 2048319463:
                            if (str2.equals("HWVNS-H")) {
                                omn = true;
                                break;
                            }
                            break;
                    }
                    String str3 = m00.o0;
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 2006354) {
                        if (iHashCode == 2006367 && str3.equals("AFTN")) {
                            omn = true;
                        }
                        omm = true;
                    } else {
                        if (str3.equals("AFTA")) {
                            omn = true;
                        }
                        omm = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return omn;
    }
}
