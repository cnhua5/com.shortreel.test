package p027O0o0O0o0;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.exoplayer.analytics.AbstractC2075oO00OoO00O;
import androidx.media3.exoplayer.analytics.AbstractC2076oO00ooO00o;
import androidx.media3.exoplayer.analytics.AbstractC2078oO0OOoO0OO;
import androidx.media3.exoplayer.analytics.AbstractC2090ooO00ooO00;
import androidx.media3.exoplayer.analytics.C2079oO0OooO0Oo;
import androidx.media3.exoplayer.analytics.C2080oO0o0oO0o0;
import androidx.media3.exoplayer.analytics.oO000oO000;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O;
import com.google.android.exoplayer2.O0o00O0o00;
import com.google.android.exoplayer2.O0oO0o;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import com.google.common.collect.Oo00oOo00o;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O;
import p027O0o0O0o0.InterfaceC0937oOooooOooo;
import p039O0ooOO0ooO.O000oO000o;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.Oo0OOOo0OO;

/* renamed from: O0o0ȢO0o0ၭȢ.o0o0ƽo0o0Ȋƽ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class o0o0o0o0 implements InterfaceC0937oOooooOooo, InterfaceC0931o0o0Oo0o0O.oOooOoOooO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String f558O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public PlaybackMetrics.Builder f559O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f560O0o00O0o00;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public PlaybackException f563O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public C0932oOooooOooo f564O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public C0932oOooooOooo f565O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public C0932oOooooOooo f566O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public C4857o0o0o0o0 f567O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public C4857o0o0o0o0 f568O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public C4857o0o0o0o0 f569OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public boolean f570OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public int f571OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean f572Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public int f573Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public int f574Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public int f575Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public boolean f576Oo0oOOo0oO;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final PlaybackSession f578oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f579oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC0931o0o0Oo0o0O f580oOooooOooo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.oOOoooOOoo f554O000oO000o = new AbstractC4930oooooooooo.oOOoooOOoo();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.C4932oOooooOooo f555O00ooO00oo = new AbstractC4930oooooooooo.C4932oOooooOooo();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final HashMap f557O0OOoO0OOo = new HashMap();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final HashMap f556O0O0oO0O0o = new HashMap();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f577oOOoooOOoo = SystemClock.elapsedRealtime();

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f561O0o0OO0o0O = 0;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f562O0o0oO0o0o = 0;

    /* renamed from: O0o0ȢO0o0ၭȢ.o0o0ƽo0o0Ȋƽ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f581oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f582oOooooOooo;

        public oOooOoOooO(int i, int i2) {
            this.f581oOooOoOooO = i;
            this.f582oOooooOooo = i2;
        }
    }

    /* renamed from: O0o0ȢO0o0ၭȢ.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C0932oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final String f583oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C4857o0o0o0o0 f584oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f585oOooooOooo;

        public C0932oOooooOooo(C4857o0o0o0o0 c4857o0o0o0o0, int i, String str) {
            this.f584oOooOoOooO = c4857o0o0o0o0;
            this.f585oOooooOooo = i;
            this.f583oOoOoOoO = str;
        }
    }

    public o0o0o0o0(Context context, PlaybackSession playbackSession) {
        this.f579oOooOoOooO = context.getApplicationContext();
        this.f578oOoOoOoO = playbackSession;
        C0930o0o00o0o00 c0930o0o00o0o00 = new C0930o0o00o0o00();
        this.f580oOooooOooo = c0930o0o00o0o00;
        c0930o0o00o0o00.mo403oOooooOooo(this);
    }

    /* renamed from: oO00OǍoO00O߾Ǎ, reason: contains not printable characters */
    public static o0o0o0o0 m421oO00OoO00O(Context context) {
        MediaMetricsManager mediaMetricsManagerM5305oOooOoOooO = C2080oO0o0oO0o0.m5305oOooOoOooO(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM5305oOooOoOooO == null) {
            return null;
        }
        return new o0o0o0o0(context, mediaMetricsManagerM5305oOooOoOooO.createPlaybackSession());
    }

    /* renamed from: oO00oǏoO00oӊǏ, reason: contains not printable characters */
    public static int m422oO00ooO00o(int i) {
        switch (AbstractC6462OooOoOooOo.m17620OooooOoooo(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case androidx.media3.common.PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED /* 6004 */:
                return 25;
            case androidx.media3.common.PlaybackException.ERROR_CODE_DRM_DISALLOWED_OPERATION /* 6005 */:
                return 26;
            default:
                return 27;
        }
    }

    /* renamed from: oO0OoǓoO0Oo̯Ǔ, reason: contains not printable characters */
    public static int m423oO0OooO0Oo(DrmInitData drmInitData) {
        for (int i = 0; i < drmInitData.f10415O0O0oO0O0o; i++) {
            UUID uuid = drmInitData.m8650O000oO000o(i).f10417O000oO000o;
            if (uuid.equals(O0o00O0o00.f9954oOOoooOOoo)) {
                return 3;
            }
            if (uuid.equals(O0o00O0o00.f9953O000oO000o)) {
                return 2;
            }
            if (uuid.equals(O0o00O0o00.f9955oOoOoOoO)) {
                return 6;
            }
        }
        return 1;
    }

    /* renamed from: oO0o0ǔoO0o0Цǔ, reason: contains not printable characters */
    public static oOooOoOooO m424oO0o0oO0o0(PlaybackException playbackException, Context context, boolean z) throws NumberFormatException {
        int i;
        boolean z2;
        if (playbackException.errorCode == 1001) {
            return new oOooOoOooO(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z2 = exoPlaybackException.type == 1;
            i = exoPlaybackException.rendererFormatSupport;
        } else {
            i = 0;
            z2 = false;
        }
        Throwable th = (Throwable) AbstractC6466oOooOoOooO.m17693O000oO000o(playbackException.getCause());
        if (!(th instanceof IOException)) {
            if (z2 && (i == 0 || i == 1)) {
                return new oOooOoOooO(35, 0);
            }
            if (z2 && i == 3) {
                return new oOooOoOooO(15, 0);
            }
            if (z2 && i == 2) {
                return new oOooOoOooO(23, 0);
            }
            if (th instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new oOooOoOooO(13, AbstractC6462OooOoOooOo.m17619OoooOOoooO(((MediaCodecRenderer.DecoderInitializationException) th).diagnosticInfo));
            }
            if (th instanceof MediaCodecDecoderException) {
                return new oOooOoOooO(14, AbstractC6462OooOoOooOo.m17619OoooOOoooO(((MediaCodecDecoderException) th).diagnosticInfo));
            }
            if (th instanceof OutOfMemoryError) {
                return new oOooOoOooO(14, 0);
            }
            if (th instanceof AudioSink.InitializationException) {
                return new oOooOoOooO(17, ((AudioSink.InitializationException) th).audioTrackState);
            }
            if (th instanceof AudioSink.WriteException) {
                return new oOooOoOooO(18, ((AudioSink.WriteException) th).errorCode);
            }
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 16 || !(th instanceof MediaCodec.CryptoException)) {
                return new oOooOoOooO(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th).getErrorCode();
            return new oOooOoOooO(m422oO00ooO00o(errorCode), errorCode);
        }
        if (th instanceof HttpDataSource$InvalidResponseCodeException) {
            return new oOooOoOooO(5, ((HttpDataSource$InvalidResponseCodeException) th).responseCode);
        }
        if ((th instanceof HttpDataSource$InvalidContentTypeException) || (th instanceof ParserException)) {
            return new oOooOoOooO(z ? 10 : 11, 0);
        }
        boolean z3 = th instanceof HttpDataSource$HttpDataSourceException;
        if (z3 || (th instanceof UdpDataSource.UdpDataSourceException)) {
            if (Oo0OOOo0OO.m17457oOOoooOOoo(context).m17461O00ooO00oo() == 1) {
                return new oOooOoOooO(3, 0);
            }
            Throwable cause = th.getCause();
            return cause instanceof UnknownHostException ? new oOooOoOooO(6, 0) : cause instanceof SocketTimeoutException ? new oOooOoOooO(7, 0) : (z3 && ((HttpDataSource$HttpDataSourceException) th).type == 1) ? new oOooOoOooO(4, 0) : new oOooOoOooO(8, 0);
        }
        if (playbackException.errorCode == 1002) {
            return new oOooOoOooO(21, 0);
        }
        if (!(th instanceof DrmSession.DrmSessionException)) {
            if (!(th instanceof FileDataSource.FileDataSourceException) || !(th.getCause() instanceof FileNotFoundException)) {
                return new oOooOoOooO(9, 0);
            }
            Throwable cause2 = ((Throwable) AbstractC6466oOooOoOooO.m17693O000oO000o(th.getCause())).getCause();
            return (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new oOooOoOooO(32, 0) : new oOooOoOooO(31, 0);
        }
        Throwable th2 = (Throwable) AbstractC6466oOooOoOooO.m17693O000oO000o(th.getCause());
        int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i2 < 21 || !(th2 instanceof MediaDrm.MediaDrmStateException)) {
            return (i2 < 23 || !(th2 instanceof MediaDrmResetException)) ? (i2 < 18 || !(th2 instanceof NotProvisionedException)) ? (i2 < 18 || !(th2 instanceof DeniedByServerException)) ? th2 instanceof UnsupportedDrmException ? new oOooOoOooO(23, 0) : th2 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new oOooOoOooO(28, 0) : new oOooOoOooO(30, 0) : new oOooOoOooO(29, 0) : new oOooOoOooO(24, 0) : new oOooOoOooO(27, 0);
        }
        int iM17619OoooOOoooO = AbstractC6462OooOoOooOo.m17619OoooOOoooO(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo());
        return new oOooOoOooO(m422oO00ooO00o(iM17619OoooOOoooO), iM17619OoooOOoooO);
    }

    /* renamed from: oO0ooǗoO0ooԍǗ, reason: contains not printable characters */
    public static int m425oO0oooO0oo(Context context) {
        switch (Oo0OOOo0OO.m17457oOOoooOOoo(context).m17461O00ooO00oo()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    /* renamed from: oO0oǕoO0oՏǕ, reason: contains not printable characters */
    public static Pair m426oO0ooO0o(String str) {
        String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00(str, "-");
        return Pair.create(strArrM17661oOO00oOO00[0], strArrM17661oOO00oOO00.length >= 2 ? strArrM17661oOO00oOO00[1] : null);
    }

    /* renamed from: oOO00ǚoOO00ྰǚ, reason: contains not printable characters */
    public static int m427oOO00oOO00(C4863o0ooOo0ooO c4863o0ooOo0ooO) {
        C4863o0ooOo0ooO.O0OOoO0OOo o0OOoO0OOo = c4863o0ooOo0ooO.f10988O000oO000o;
        if (o0OOoO0OOo == null) {
            return 0;
        }
        int iM17641o0Ooo0Oo = AbstractC6462OooOoOooOo.m17641o0Ooo0Oo(o0OOoO0OOo.f11039oOooOoOooO, o0OOoO0OOo.f11040oOooooOooo);
        if (iM17641o0Ooo0Oo == 0) {
            return 3;
        }
        if (iM17641o0Ooo0Oo != 1) {
            return iM17641o0Ooo0Oo != 2 ? 1 : 4;
        }
        return 5;
    }

    /* renamed from: oOO0ǛoOO0ĝǛ, reason: contains not printable characters */
    public static int m428oOO0oOO0(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 1 : 4;
        }
        return 3;
    }

    /* renamed from: ooO00ǒooO00Οǒ, reason: contains not printable characters */
    public static DrmInitData m429ooO00ooO00(Oo00oOo00o oo00oOo00o) {
        DrmInitData drmInitData;
        AbstractC5226o0O0oo0O0o it = oo00oOo00o.iterator();
        while (it.hasNext()) {
            O0oO0o.oOooOoOooO oooooooooo = (O0oO0o.oOooOoOooO) it.next();
            for (int i = 0; i < oooooooooo.f10077oOOoooOOoo; i++) {
                if (oooooooooo.m8350O000oO000o(i) && (drmInitData = oooooooooo.m8353oOooooOooo(i).f10924O0ooO0oo) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O.oOooOoOooO
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo417O0oO0O0oO0(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, String str, boolean z) {
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = oooooooooo.f604oOOoooOOoo;
        if ((c4936oOooooOooo == null || !c4936oOooooOooo.m2654oOooooOooo()) && str.equals(this.f558O0Oo0O0Oo0)) {
            m437oO0OOoO0OO();
        }
        this.f556O0O0oO0O0o.remove(str);
        this.f557O0OOoO0OOo.remove(str);
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void mo430Oo00oOo00o(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, InterfaceC0937oOooooOooo.C0007oOooooOooo c0007oOooooOooo) throws NumberFormatException {
        if (c0007oOooooOooo.m515oOOoooOOoo() == 0) {
            return;
        }
        m439oOO0OoOO0O(c0007oOooooOooo);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m445oOOooOOo(interfaceC4909oo0Ooo0O, c0007oOooooOooo);
        m443oOOOoOOO(jElapsedRealtime);
        m442oOOOooOOOo(interfaceC4909oo0Ooo0O, c0007oOooooOooo, jElapsedRealtime);
        m440oOOO0oOOO0(jElapsedRealtime);
        m441oOOOOoOOOO(interfaceC4909oo0Ooo0O, c0007oOooooOooo, jElapsedRealtime);
        if (c0007oOooooOooo.m517oOooOoOooO(1028)) {
            this.f580oOooooOooo.mo402oOooOoOooO(c0007oOooooOooo.m516oOoOoOoO(1028));
        }
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O.oOooOoOooO
    /* renamed from: OoOooƔOoOooғƔ */
    public void mo419OoOooOoOoo(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, String str) {
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = oooooooooo.f604oOOoooOOoo;
        if (c4936oOooooOooo == null || !c4936oOooooOooo.m2654oOooooOooo()) {
            m437oO0OOoO0OO();
            this.f558O0Oo0O0Oo0 = str;
            this.f559O0OooO0Ooo = AbstractC2078oO0OOoO0OO.m5303oOooOoOooO().setPlayerName("ExoPlayerLib").setPlayerVersion("2.18.7");
            m447oOo0OoOo0O(oooooooooo.f607oOooooOooo, oooooooooo.f604oOOoooOOoo);
        }
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public void mo431Ooo0OOoo0O(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO, IOException iOException, boolean z) {
        this.f571OOoOOOoO = c1202O0oOOO0oOO.f3254oOooOoOooO;
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public void mo432OoooOooo(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, O000oO000o o000oO000o) {
        this.f573Oo0OOOo0OO += o000oO000o.f982O0O0oO0O0o;
        this.f574Oo0OoOo0Oo += o000oO000o.f980O000oO000o;
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public void mo433o0Oooo0Ooo(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, p184o00Oo00O.Oo0OOOo0OO oo0OOOo0OO) {
        C0932oOooooOooo c0932oOooooOooo = this.f564O0oOOO0oOO;
        if (c0932oOooooOooo != null) {
            C4857o0o0o0o0 c4857o0o0o0o0 = c0932oOooooOooo.f584oOooOoOooO;
            if (c4857o0o0o0o0.f10926OOo0OOo0 == -1) {
                this.f564O0oOOO0oOO = new C0932oOooooOooo(c4857o0o0o0o0.m9209oOooooOooo().m9273o0o0Oo0o0O(oo0OOOo0OO.f16361oOOoooOOoo).m9253o000Oo000O(oo0OOOo0OO.f16358O000oO000o).m9242OoOoOOoOoO(), c0932oOooooOooo.f585oOooooOooo, c0932oOooooOooo.f583oOoOoOoO);
            }
        }
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public void mo434o0o0Oo0o0O(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, PlaybackException playbackException) {
        this.f563O0oO0O0oO0 = playbackException;
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: o0ooOǇo0ooO݁Ǉ, reason: contains not printable characters */
    public void mo435o0ooOo0ooO(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, InterfaceC4909oo0Ooo0O.O000oO000o o000oO000o, InterfaceC4909oo0Ooo0O.O000oO000o o000oO000o2, int i) {
        if (i == 1) {
            this.f570OOo0OOo0 = true;
        }
        this.f560O0o00O0o00 = i;
    }

    /* renamed from: oO000ǋoO000ٷǋ, reason: contains not printable characters */
    public final boolean m436oO000oO000(C0932oOooooOooo c0932oOooooOooo) {
        return c0932oOooooOooo != null && c0932oOooooOooo.f583oOoOoOoO.equals(this.f580oOooooOooo.getActiveSessionId());
    }

    /* renamed from: oO0OOǎoO0OOĚǎ, reason: contains not printable characters */
    public final void m437oO0OOoO0OO() {
        PlaybackMetrics.Builder builder = this.f559O0OooO0Ooo;
        if (builder != null && this.f576Oo0oOOo0oO) {
            builder.setAudioUnderrunCount(this.f575Oo0o0Oo0o0);
            this.f559O0OooO0Ooo.setVideoFramesDropped(this.f573Oo0OOOo0OO);
            this.f559O0OooO0Ooo.setVideoFramesPlayed(this.f574Oo0OoOo0Oo);
            Long l = (Long) this.f556O0O0oO0O0o.get(this.f558O0Oo0O0Oo0);
            this.f559O0OooO0Ooo.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l2 = (Long) this.f557O0OOoO0OOo.get(this.f558O0Oo0O0Oo0);
            this.f559O0OooO0Ooo.setNetworkBytesRead(l2 == null ? 0L : l2.longValue());
            this.f559O0OooO0Ooo.setStreamSource((l2 == null || l2.longValue() <= 0) ? 0 : 1);
            this.f578oOoOoOoO.reportPlaybackMetrics(this.f559O0OooO0Ooo.build());
        }
        this.f559O0OooO0Ooo = null;
        this.f558O0Oo0O0Oo0 = null;
        this.f575Oo0o0Oo0o0 = 0;
        this.f573Oo0OOOo0OO = 0;
        this.f574Oo0OoOo0Oo = 0;
        this.f568O0ooO0oo = null;
        this.f567O0oooO0ooo = null;
        this.f569OOOoOOOo = null;
        this.f576Oo0oOOo0oO = false;
    }

    /* renamed from: oO0oOǖoO0oOฒǖ, reason: contains not printable characters */
    public LogSessionId m438oO0oOoO0oO() {
        return this.f578oOoOoOoO.getSessionId();
    }

    /* renamed from: oOO0OǜoOO0Oβǜ, reason: contains not printable characters */
    public final void m439oOO0OoOO0O(InterfaceC0937oOooooOooo.C0007oOooooOooo c0007oOooooOooo) {
        for (int i = 0; i < c0007oOooooOooo.m515oOOoooOOoo(); i++) {
            int iM518oOooooOooo = c0007oOooooOooo.m518oOooooOooo(i);
            InterfaceC0937oOooooOooo.oOooOoOooO ooooooooooM516oOoOoOoO = c0007oOooooOooo.m516oOoOoOoO(iM518oOooooOooo);
            if (iM518oOooooOooo == 0) {
                this.f580oOooooOooo.mo401oOoOoOoO(ooooooooooM516oOoOoOoO);
            } else if (iM518oOooooOooo == 11) {
                this.f580oOooooOooo.mo396O000oO000o(ooooooooooM516oOoOoOoO, this.f560O0o00O0o00);
            } else {
                this.f580oOooooOooo.mo400oOOoooOOoo(ooooooooooM516oOoOoOoO);
            }
        }
    }

    /* renamed from: oOOO0ǟoOOO0ࠡǟ, reason: contains not printable characters */
    public final void m440oOOO0oOOO0(long j) {
        int iM425oO0oooO0oo = m425oO0oooO0oo(this.f579oOooOoOooO);
        if (iM425oO0oooO0oo != this.f562O0o0oO0o0o) {
            this.f562O0o0oO0o0o = iM425oO0oooO0oo;
            this.f578oOoOoOoO.reportNetworkEvent(AbstractC2075oO00OoO00O.m5301oOooOoOooO().setNetworkType(iM425oO0oooO0oo).setTimeSinceCreatedMillis(j - this.f577oOOoooOOoo).build());
        }
    }

    /* renamed from: oOOOOǡoOOOOՔǡ, reason: contains not printable characters */
    public final void m441oOOOOoOOOO(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, InterfaceC0937oOooooOooo.C0007oOooooOooo c0007oOooooOooo, long j) {
        if (interfaceC4909oo0Ooo0O.getPlaybackState() != 2) {
            this.f570OOo0OOo0 = false;
        }
        if (interfaceC4909oo0Ooo0O.getPlayerError() == null) {
            this.f572Oo00oOo00o = false;
        } else if (c0007oOooooOooo.m517oOooOoOooO(10)) {
            this.f572Oo00oOo00o = true;
        }
        int iM452oOoooOoo = m452oOoooOoo(interfaceC4909oo0Ooo0O);
        if (this.f561O0o0OO0o0O != iM452oOoooOoo) {
            this.f561O0o0OO0o0O = iM452oOoooOoo;
            this.f576Oo0oOOo0oO = true;
            this.f578oOoOoOoO.reportPlaybackStateEvent(AbstractC2090ooO00ooO00.m5306oOooOoOooO().setState(this.f561O0o0OO0o0O).setTimeSinceCreatedMillis(j - this.f577oOOoooOOoo).build());
        }
    }

    /* renamed from: oOOOoǢoOOOoӿǢ, reason: contains not printable characters */
    public final void m442oOOOooOOOo(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, InterfaceC0937oOooooOooo.C0007oOooooOooo c0007oOooooOooo, long j) {
        if (c0007oOooooOooo.m517oOooOoOooO(2)) {
            O0oO0o currentTracks = interfaceC4909oo0Ooo0O.getCurrentTracks();
            boolean zM8347oOoOoOoO = currentTracks.m8347oOoOoOoO(2);
            boolean zM8347oOoOoOoO2 = currentTracks.m8347oOoOoOoO(1);
            boolean zM8347oOoOoOoO3 = currentTracks.m8347oOoOoOoO(3);
            if (zM8347oOoOoOoO || zM8347oOoOoOoO2 || zM8347oOoOoOoO3) {
                if (!zM8347oOoOoOoO) {
                    m448oOoOOoOoOO(j, null, 0);
                }
                if (!zM8347oOoOoOoO2) {
                    m444oOOo0oOOo0(j, null, 0);
                }
                if (!zM8347oOoOoOoO3) {
                    m446oOo00oOo00(j, null, 0);
                }
            }
        }
        if (m436oO000oO000(this.f564O0oOOO0oOO)) {
            C0932oOooooOooo c0932oOooooOooo = this.f564O0oOOO0oOO;
            C4857o0o0o0o0 c4857o0o0o0o0 = c0932oOooooOooo.f584oOooOoOooO;
            if (c4857o0o0o0o0.f10926OOo0OOo0 != -1) {
                m448oOoOOoOoOO(j, c4857o0o0o0o0, c0932oOooooOooo.f585oOooooOooo);
                this.f564O0oOOO0oOO = null;
            }
        }
        if (m436oO000oO000(this.f565O0oOoO0oOo)) {
            C0932oOooooOooo c0932oOooooOooo2 = this.f565O0oOoO0oOo;
            m444oOOo0oOOo0(j, c0932oOooooOooo2.f584oOooOoOooO, c0932oOooooOooo2.f585oOooooOooo);
            this.f565O0oOoO0oOo = null;
        }
        if (m436oO000oO000(this.f566O0oo0O0oo0)) {
            C0932oOooooOooo c0932oOooooOooo3 = this.f566O0oo0O0oo0;
            m446oOo00oOo00(j, c0932oOooooOooo3.f584oOooOoOooO, c0932oOooooOooo3.f585oOooooOooo);
            this.f566O0oo0O0oo0 = null;
        }
    }

    /* renamed from: oOOOǠoOOOྺǠ, reason: contains not printable characters */
    public final void m443oOOOoOOO(long j) throws NumberFormatException {
        PlaybackException playbackException = this.f563O0oO0O0oO0;
        if (playbackException == null) {
            return;
        }
        oOooOoOooO ooooooooooM424oO0o0oO0o0 = m424oO0o0oO0o0(playbackException, this.f579oOooOoOooO, this.f571OOoOOOoO == 4);
        this.f578oOoOoOoO.reportPlaybackErrorEvent(AbstractC2076oO00ooO00o.m5302oOooOoOooO().setTimeSinceCreatedMillis(j - this.f577oOOoooOOoo).setErrorCode(ooooooooooM424oO0o0oO0o0.f581oOooOoOooO).setSubErrorCode(ooooooooooM424oO0o0oO0o0.f582oOooooOooo).setException(playbackException).build());
        this.f576Oo0oOOo0oO = true;
        this.f563O0oO0O0oO0 = null;
    }

    /* renamed from: oOOo0ǣoOOo0̞ǣ, reason: contains not printable characters */
    public final void m444oOOo0oOOo0(long j, C4857o0o0o0o0 c4857o0o0o0o0, int i) {
        if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f567O0oooO0ooo, c4857o0o0o0o0)) {
            return;
        }
        if (this.f567O0oooO0ooo == null && i == 0) {
            i = 1;
        }
        this.f567O0oooO0ooo = c4857o0o0o0o0;
        m450oOoo0oOoo0(0, j, c4857o0o0o0o0, i);
    }

    /* renamed from: oOOoǤoOOoʬǤ, reason: contains not printable characters */
    public final void m445oOOooOOo(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O, InterfaceC0937oOooooOooo.C0007oOooooOooo c0007oOooooOooo) {
        DrmInitData drmInitDataM429ooO00ooO00;
        if (c0007oOooooOooo.m517oOooOoOooO(0)) {
            InterfaceC0937oOooooOooo.oOooOoOooO ooooooooooM516oOoOoOoO = c0007oOooooOooo.m516oOoOoOoO(0);
            if (this.f559O0OooO0Ooo != null) {
                m447oOo0OoOo0O(ooooooooooM516oOoOoOoO.f607oOooooOooo, ooooooooooM516oOoOoOoO.f604oOOoooOOoo);
            }
        }
        if (c0007oOooooOooo.m517oOooOoOooO(2) && this.f559O0OooO0Ooo != null && (drmInitDataM429ooO00ooO00 = m429ooO00ooO00(interfaceC4909oo0Ooo0O.getCurrentTracks().m8348oOooooOooo())) != null) {
            C2079oO0OooO0Oo.m5304oOooOoOooO(AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f559O0OooO0Ooo)).setDrmType(m423oO0OooO0Oo(drmInitDataM429ooO00ooO00));
        }
        if (c0007oOooooOooo.m517oOooOoOooO(1011)) {
            this.f575Oo0o0Oo0o0++;
        }
    }

    /* renamed from: oOo00ǦoOo00ႎǦ, reason: contains not printable characters */
    public final void m446oOo00oOo00(long j, C4857o0o0o0o0 c4857o0o0o0o0, int i) {
        if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f569OOOoOOOo, c4857o0o0o0o0)) {
            return;
        }
        if (this.f569OOOoOOOo == null && i == 0) {
            i = 1;
        }
        this.f569OOOoOOOo = c4857o0o0o0o0;
        m450oOoo0oOoo0(2, j, c4857o0o0o0o0, i);
    }

    /* renamed from: oOo0OǨoOo0OకǨ, reason: contains not printable characters */
    public final void m447oOo0OoOo0O(AbstractC4930oooooooooo abstractC4930oooooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        int iMo2643O00ooO00oo;
        PlaybackMetrics.Builder builder = this.f559O0OooO0Ooo;
        if (c4936oOooooOooo == null || (iMo2643O00ooO00oo = abstractC4930oooooooooo.mo2643O00ooO00oo(c4936oOooooOooo.f3259oOooOoOooO)) == -1) {
            return;
        }
        abstractC4930oooooooooo.m9719O0OooO0Ooo(iMo2643O00ooO00oo, this.f555O00ooO00oo);
        abstractC4930oooooooooo.m9722O0ooO0oo(this.f555O00ooO00oo.f11544O00ooO00oo, this.f554O000oO000o);
        builder.setStreamType(m427oOO00oOO00(this.f554O000oO000o.f11517O00ooO00oo));
        AbstractC4930oooooooooo.oOOoooOOoo oooooooooo = this.f554O000oO000o;
        if (oooooooooo.f11528O0oo0O0oo0 != -9223372036854775807L && !oooooooooo.f11526O0oOOO0oOO && !oooooooooo.f11523O0o0OO0o0O && !oooooooooo.m9730O0OOoO0OOo()) {
            builder.setMediaDurationMillis(this.f554O000oO000o.m9728O00ooO00oo());
        }
        builder.setPlaybackType(this.f554O000oO000o.m9730O0OOoO0OOo() ? 2 : 1);
        this.f576Oo0oOOo0oO = true;
    }

    /* renamed from: oOoOOǫoOoOOͧǫ, reason: contains not printable characters */
    public final void m448oOoOOoOoOO(long j, C4857o0o0o0o0 c4857o0o0o0o0, int i) {
        if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f568O0ooO0oo, c4857o0o0o0o0)) {
            return;
        }
        if (this.f568O0ooO0oo == null && i == 0) {
            i = 1;
        }
        this.f568O0ooO0oo = c4857o0o0o0o0;
        m450oOoo0oOoo0(1, j, c4857o0o0o0o0, i);
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo449oOoOoOoO(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, C1202O0oOOO0oOO c1202O0oOOO0oOO) {
        if (oooooooooo.f604oOOoooOOoo == null) {
            return;
        }
        C0932oOooooOooo c0932oOooooOooo = new C0932oOooooOooo((C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c1202O0oOOO0oOO.f3253oOoOoOoO), c1202O0oOOO0oOO.f3252oOOoooOOoo, this.f580oOooooOooo.mo397O00ooO00oo(oooooooooo.f607oOooooOooo, (O0Oo0O0Oo0.C4936oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo.f604oOOoooOOoo)));
        int i = c1202O0oOOO0oOO.f3255oOooooOooo;
        if (i != 0) {
            if (i == 1) {
                this.f565O0oOoO0oOo = c0932oOooooOooo;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.f566O0oo0O0oo0 = c0932oOooooOooo;
                return;
            }
        }
        this.f564O0oOOO0oOO = c0932oOooooOooo;
    }

    /* renamed from: oOoo0ǬoOoo0ŒǬ, reason: contains not printable characters */
    public final void m450oOoo0oOoo0(int i, long j, C4857o0o0o0o0 c4857o0o0o0o0, int i2) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = oO000oO000.m5300oOooOoOooO(i).setTimeSinceCreatedMillis(j - this.f577oOOoooOOoo);
        if (c4857o0o0o0o0 != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(m428oOO0oOO0(i2));
            String str = c4857o0o0o0o0.f10919O0oO0O0oO0;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c4857o0o0o0o0.f10920O0oOOO0oOO;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c4857o0o0o0o0.f10917O0o0OO0o0O;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i3 = c4857o0o0o0o0.f10916O0o00O0o00;
            if (i3 != -1) {
                timeSinceCreatedMillis.setBitrate(i3);
            }
            int i4 = c4857o0o0o0o0.f10925OOOoOOOo;
            if (i4 != -1) {
                timeSinceCreatedMillis.setWidth(i4);
            }
            int i5 = c4857o0o0o0o0.f10926OOo0OOo0;
            if (i5 != -1) {
                timeSinceCreatedMillis.setHeight(i5);
            }
            int i6 = c4857o0o0o0o0.f10935OoO0OoO0;
            if (i6 != -1) {
                timeSinceCreatedMillis.setChannelCount(i6);
            }
            int i7 = c4857o0o0o0o0.f10934OoO0oOoO0o;
            if (i7 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i7);
            }
            String str4 = c4857o0o0o0o0.f10911O00ooO00oo;
            if (str4 != null) {
                Pair pairM426oO0ooO0o = m426oO0ooO0o(str4);
                timeSinceCreatedMillis.setLanguage((String) pairM426oO0ooO0o.first);
                Object obj = pairM426oO0ooO0o.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = c4857o0o0o0o0.f10927OOoOOOoO;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f576Oo0oOOo0oO = true;
        this.f578oOoOoOoO.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @Override // p027O0o0O0o0.InterfaceC0937oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo451oOooooOooo(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, int i, long j, long j2) {
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = oooooooooo.f604oOOoooOOoo;
        if (c4936oOooooOooo != null) {
            String strMo397O00ooO00oo = this.f580oOooooOooo.mo397O00ooO00oo(oooooooooo.f607oOooooOooo, (O0Oo0O0Oo0.C4936oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(c4936oOooooOooo));
            Long l = (Long) this.f557O0OOoO0OOo.get(strMo397O00ooO00oo);
            Long l2 = (Long) this.f556O0O0oO0O0o.get(strMo397O00ooO00oo);
            this.f557O0OOoO0OOo.put(strMo397O00ooO00oo, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            this.f556O0O0oO0O0o.put(strMo397O00ooO00oo, Long.valueOf((l2 != null ? l2.longValue() : 0L) + i));
        }
    }

    /* renamed from: oOooǭoOooୢǭ, reason: contains not printable characters */
    public final int m452oOoooOoo(InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O) {
        int playbackState = interfaceC4909oo0Ooo0O.getPlaybackState();
        if (this.f570OOo0OOo0) {
            return 5;
        }
        if (this.f572Oo00oOo00o) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i = this.f561O0o0OO0o0O;
            if (i == 0 || i == 2) {
                return 2;
            }
            if (interfaceC4909oo0Ooo0O.getPlayWhenReady()) {
                return interfaceC4909oo0Ooo0O.getPlaybackSuppressionReason() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (interfaceC4909oo0Ooo0O.getPlayWhenReady()) {
                return interfaceC4909oo0Ooo0O.getPlaybackSuppressionReason() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.f561O0o0OO0o0O == 0) {
            return this.f561O0o0OO0o0O;
        }
        return 12;
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O.oOooOoOooO
    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public void mo418Oo0o0Oo0o0(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, String str) {
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O.oOooOoOooO
    /* renamed from: OoooOƟOoooOˡƟ */
    public void mo420OoooOOoooO(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, String str, String str2) {
    }
}
