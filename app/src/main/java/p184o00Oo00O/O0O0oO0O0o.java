package p184o00Oo00O;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.O000oO000o;
import com.google.android.exoplayer2.mediacodec.oOOoooOOoo;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import com.google.android.exoplayer2.video.PlaceholderSurface;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.Oo00oOo00o;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.di.ServiceProvider;
import java.nio.ByteBuffer;
import java.util.List;
import p184o00Oo00O.InterfaceC6180OOoOOOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6460Ooo0OOoo0O;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOOoOOOo;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: o00Oɝo00Oඉɝ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0O0oO0O0o extends MediaCodecRenderer {

    /* renamed from: O00oȗO00oǁȗ, reason: contains not printable characters */
    public static boolean f16253O00oO00o;

    /* renamed from: oooooȐoooooງȐ, reason: contains not printable characters */
    public static final int[] f16254oooooooooo = {1920, 1600, 1440, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 960, 854, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAME_DTS_CHECK, 540, 480};

    /* renamed from: ooooȑooooސȑ, reason: contains not printable characters */
    public static boolean f16255oooooooo;

    /* renamed from: oOO0OǜoOO0Oβǜ, reason: contains not printable characters */
    public final O0o00O0o00 f16256oOO0OoOO0O;

    /* renamed from: oOO0ǛoOO0ĝǛ, reason: contains not printable characters */
    public final Context f16257oOO0oOO0;

    /* renamed from: oOOO0ǟoOOO0ࠡǟ, reason: contains not printable characters */
    public final InterfaceC6180OOoOOOoO.oOooOoOooO f16258oOOO0oOOO0;

    /* renamed from: oOOOOǡoOOOOՔǡ, reason: contains not printable characters */
    public final int f16259oOOOOoOOOO;

    /* renamed from: oOOOoǢoOOOoӿǢ, reason: contains not printable characters */
    public final boolean f16260oOOOooOOOo;

    /* renamed from: oOOOǠoOOOྺǠ, reason: contains not printable characters */
    public final long f16261oOOOoOOO;

    /* renamed from: oOOo0ǣoOOo0̞ǣ, reason: contains not printable characters */
    public C6169oOooooOooo f16262oOOo0oOOo0;

    /* renamed from: oOOoǤoOOoʬǤ, reason: contains not printable characters */
    public boolean f16263oOOooOOo;

    /* renamed from: oOo00ǦoOo00ႎǦ, reason: contains not printable characters */
    public boolean f16264oOo00oOo00;

    /* renamed from: oOo0OǨoOo0OకǨ, reason: contains not printable characters */
    public Surface f16265oOo0OoOo0O;

    /* renamed from: oOoOOǫoOoOOͧǫ, reason: contains not printable characters */
    public PlaceholderSurface f16266oOoOOoOoOO;

    /* renamed from: oOoo0ǬoOoo0ŒǬ, reason: contains not printable characters */
    public boolean f16267oOoo0oOoo0;

    /* renamed from: oOooǭoOooୢǭ, reason: contains not printable characters */
    public int f16268oOoooOoo;

    /* renamed from: oo00Oǯoo00Oڻǯ, reason: contains not printable characters */
    public boolean f16269oo00Ooo00O;

    /* renamed from: oo00oǰoo00o݂ǰ, reason: contains not printable characters */
    public boolean f16270oo00ooo00o;

    /* renamed from: oo00Ǯoo00ൾǮ, reason: contains not printable characters */
    public boolean f16271oo00oo00;

    /* renamed from: oo0O0ǲoo0O0෯ǲ, reason: contains not printable characters */
    public long f16272oo0O0oo0O0;

    /* renamed from: oo0OOǴoo0OOݷǴ, reason: contains not printable characters */
    public long f16273oo0OOoo0OO;

    /* renamed from: oo0Ooǵoo0Ooũǵ, reason: contains not printable characters */
    public int f16274oo0Oooo0Oo;

    /* renamed from: oo0Oǳoo0Oಪǳ, reason: contains not printable characters */
    public long f16275oo0Ooo0O;

    /* renamed from: oo0o0Ƕoo0o0ƙǶ, reason: contains not printable characters */
    public int f16276oo0o0oo0o0;

    /* renamed from: oo0ooǸoo0ooໆǸ, reason: contains not printable characters */
    public long f16277oo0oooo0oo;

    /* renamed from: oo0oǷoo0oӑǷ, reason: contains not printable characters */
    public int f16278oo0ooo0o;

    /* renamed from: ooO0OǻooO0O९ǻ, reason: contains not printable characters */
    public long f16279ooO0OooO0O;

    /* renamed from: ooO0oǼooO0oοǼ, reason: contains not printable characters */
    public long f16280ooO0oooO0o;

    /* renamed from: ooOOOȁooOOOԚȁ, reason: contains not printable characters */
    public int f16281ooOOOooOOO;

    /* renamed from: ooOOoȂooOOoྔȂ, reason: contains not printable characters */
    public int f16282ooOOoooOOo;

    /* renamed from: ooOOȀooOOǖȀ, reason: contains not printable characters */
    public long f16283ooOOooOO;

    /* renamed from: ooOo0ǾooOo0পǾ, reason: contains not printable characters */
    public int f16284ooOo0ooOo0;

    /* renamed from: ooOoOȄooOoOͿȄ, reason: contains not printable characters */
    public int f16285ooOoOooOoO;

    /* renamed from: ooOooȅooOooǻȅ, reason: contains not printable characters */
    public float f16286ooOooooOoo;

    /* renamed from: ooo0oȈooo0oʹȈ, reason: contains not printable characters */
    public boolean f16287ooo0oooo0o;

    /* renamed from: ooo0ȇooo0एȇ, reason: contains not printable characters */
    public Oo0OOOo0OO f16288ooo0ooo0;

    /* renamed from: oooO0ȊoooO0ຼȊ, reason: contains not printable characters */
    public int f16289oooO0oooO0;

    /* renamed from: oooOOȌoooOOšȌ, reason: contains not printable characters */
    public oOoOoOoO f16290oooOOoooOO;

    /* renamed from: ooooȏoooo࣢ȏ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f16291oooooooo;

    /* renamed from: o00Oɝo00Oඉɝ.O0O0oŦO0O0oࢼŦ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO implements oOoOoOoO.InterfaceC0268oOoOoOoO, Handler.Callback {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Handler f16293oOOoooOOoo;

        public oOoOoOoO(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo) {
            Handler handlerM17601OOoOOOoO = AbstractC6462OooOoOooOo.m17601OOoOOOoO(this);
            this.f16293oOOoooOOoo = handlerM17601OOoOOOoO;
            oooooooo.mo8823oOooooOooo(this, handlerM17601OOoOOOoO);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m16227oOooooOooo(AbstractC6462OooOoOooOo.m17666oOOOooOOOo(message.arg1, message.arg2));
            return true;
        }

        @Override // com.google.android.exoplayer2.mediacodec.oOoOoOoO.InterfaceC0268oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public void mo8859oOooOoOooO(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, long j, long j2) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 30) {
                m16227oOooooOooo(j);
            } else {
                this.f16293oOOoooOOoo.sendMessageAtFrontOfQueue(Message.obtain(this.f16293oOOoooOOoo, 0, (int) (j >> 32), (int) j));
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m16227oOooooOooo(long j) {
            O0O0oO0O0o o0O0oO0O0o = O0O0oO0O0o.this;
            if (this != o0O0oO0O0o.f16290oooOOoooOO || o0O0oO0O0o.m8742o00Oo00O() == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                O0O0oO0O0o.this.m16218OoOoOoOo();
                return;
            }
            try {
                O0O0oO0O0o.this.m16203O0oooO0ooo(j);
            } catch (ExoPlaybackException e) {
                O0O0oO0O0o.this.m8767oOOo0oOOo0(e);
            }
        }
    }

    /* renamed from: o00Oɝo00Oඉɝ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static boolean m16228oOooOoOooO(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: o00Oɝo00Oඉɝ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6169oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f16294oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f16295oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f16296oOooooOooo;

        public C6169oOooooOooo(int i, int i2, int i3) {
            this.f16295oOooOoOooO = i;
            this.f16296oOooooOooo = i2;
            this.f16294oOoOoOoO = i3;
        }
    }

    public O0O0oO0O0o(Context context, oOoOoOoO.InterfaceC4829oOooooOooo interfaceC4829oOooooOooo, O000oO000o o000oO000o, long j, boolean z, Handler handler, InterfaceC6180OOoOOOoO interfaceC6180OOoOOOoO, int i) {
        this(context, interfaceC4829oOooooOooo, o000oO000o, j, z, handler, interfaceC6180OOoOOOoO, i, 30.0f);
    }

    /* renamed from: Oo0o0ȳOo0o0ۋȳ, reason: contains not printable characters */
    public static void m16184Oo0o0Oo0o0(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        oooooooo.setParameters(bundle);
    }

    /* renamed from: ooO0OǻooO0O९ǻ, reason: contains not printable characters */
    public static void m16188ooO0OooO0O(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    /* renamed from: ooO0oǼooO0oοǼ, reason: contains not printable characters */
    public static boolean m16189ooO0oooO0o() {
        return "NVIDIA".equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* renamed from: ooOOOȁooOOOԚȁ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m16190ooOOOooOOO(com.google.android.exoplayer2.mediacodec.oOOoooOOoo r9, com.google.android.exoplayer2.C4857o0o0o0o0 r10) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p184o00Oo00O.O0O0oO0O0o.m16190ooOOOooOOO(com.google.android.exoplayer2.mediacodec.oOOooşoOOooವş, com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ):int");
    }

    /* renamed from: ooOOoȂooOOoྔȂ, reason: contains not printable characters */
    public static Point m16191ooOOoooOOo(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        int i = c4857o0o0o0o0.f10926OOo0OOo0;
        int i2 = c4857o0o0o0o0.f10925OOOoOOOo;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f = i / i3;
        for (int i4 : f16254oooooooooo) {
            int i5 = (int) (i4 * f);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point pointM8857oOoOoOoO = oooooooooo.m8857oOoOoOoO(i6, i4);
                if (oooooooooo.m8854Oo00oOo00o(pointM8857oOoOoOoO.x, pointM8857oOoOoOoO.y, c4857o0o0o0o0.f10927OOoOOOoO)) {
                    return pointM8857oOoOoOoO;
                }
            } else {
                try {
                    int iM17591O0o0OO0o0O = AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(i4, 16) * 16;
                    int iM17591O0o0OO0o0O2 = AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(i5, 16) * 16;
                    if (iM17591O0o0OO0o0O * iM17591O0o0OO0o0O2 <= MediaCodecUtil.m8811Ooo0OOoo0O()) {
                        int i7 = z ? iM17591O0o0OO0o0O2 : iM17591O0o0OO0o0O;
                        if (!z) {
                            iM17591O0o0OO0o0O = iM17591O0o0OO0o0O2;
                        }
                        return new Point(i7, iM17591O0o0OO0o0O);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* renamed from: ooOOȀooOOǖȀ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m16192ooOOooOO() {
        /*
            Method dump skipped, instructions count: 3182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p184o00Oo00O.O0O0oO0O0o.m16192ooOOooOO():boolean");
    }

    /* renamed from: ooOooȅooOooǻȅ, reason: contains not printable characters */
    public static List m16193ooOooooOoo(Context context, O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0, boolean z, boolean z2) {
        String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
        if (str == null) {
            return Oo00oOo00o.m10882O0oooO0ooo();
        }
        List decoderInfos = o000oO000o.getDecoderInfos(str, z, z2);
        String strM8788O0o0oO0o0o = MediaCodecUtil.m8788O0o0oO0o0o(c4857o0o0o0o0);
        if (strM8788O0o0oO0o0o == null) {
            return Oo00oOo00o.m10879O0oO0O0oO0(decoderInfos);
        }
        List decoderInfos2 = o000oO000o.getDecoderInfos(strM8788O0o0oO0o0o, z, z2);
        return (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 26 || !MimeTypes.VIDEO_DOLBY_VISION.equals(c4857o0o0o0o0.f10920O0oOOO0oOO) || decoderInfos2.isEmpty() || oOooOoOooO.m16228oOooOoOooO(context)) ? Oo00oOo00o.m10875O0OooO0Ooo().m10896O0o00O0o00(decoderInfos).m10896O0o00O0o00(decoderInfos2).m10898O0o0oO0o0o() : Oo00oOo00o.m10879O0oO0O0oO0(decoderInfos2);
    }

    /* renamed from: ooo0oȈooo0oʹȈ, reason: contains not printable characters */
    public static int m16194ooo0oooo0o(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    /* renamed from: ooo0ȇooo0एȇ, reason: contains not printable characters */
    public static int m16195ooo0ooo0(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        if (c4857o0o0o0o0.f10921O0oOoO0oOo == -1) {
            return m16190ooOOOooOOO(oooooooooo, c4857o0o0o0o0);
        }
        int size = c4857o0o0o0o0.f10922O0oo0O0oo0.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += ((byte[]) c4857o0o0o0o0.f10922O0oo0O0oo0.get(i)).length;
        }
        return c4857o0o0o0o0.f10921O0oOoO0oOo + length;
    }

    /* renamed from: oooOOȌoooOOšȌ, reason: contains not printable characters */
    public static boolean m16196oooOOoooOO(long j) {
        return j < -30000;
    }

    /* renamed from: ooooȏoooo࣢ȏ, reason: contains not printable characters */
    public static boolean m16197oooooooo(long j) {
        return j < -500000;
    }

    /* renamed from: O00oȗO00oǁȗ, reason: contains not printable characters */
    public void m16198O00oO00o() {
        this.f16270oo00ooo00o = true;
        if (this.f16271oo00oo00) {
            return;
        }
        this.f16271oo00oo00 = true;
        this.f16258oOOO0oOOO0.m16277O0oo0O0oo0(this.f16265oOo0OoOo0O);
        this.f16267oOoo0oOoo0 = true;
    }

    /* renamed from: O0O0oȘO0O0oಌȘ, reason: contains not printable characters */
    public final void m16199O0O0oO0O0o() {
        int i = this.f16284ooOo0ooOo0;
        if (i != 0) {
            this.f16258oOOO0oOOO0.m16279O0ooO0oo(this.f16280ooO0oooO0o, i);
            this.f16280ooO0oooO0o = 0L;
            this.f16284ooOo0ooOo0 = 0;
        }
    }

    /* renamed from: O0o0ȢO0o0ၭȢ, reason: contains not printable characters */
    public final void m16200O0o0O0o0() {
        int i = this.f16281ooOOOooOOO;
        if (i == -1 && this.f16282ooOOoooOOo == -1) {
            return;
        }
        Oo0OOOo0OO oo0OOOo0OO = this.f16288ooo0ooo0;
        if (oo0OOOo0OO != null && oo0OOOo0OO.f16361oOOoooOOoo == i && oo0OOOo0OO.f16358O000oO000o == this.f16282ooOOoooOOo && oo0OOOo0OO.f16359O00ooO00oo == this.f16285ooOoOooOoO && oo0OOOo0OO.f16360O0O0oO0O0o == this.f16286ooOooooOoo) {
            return;
        }
        Oo0OOOo0OO oo0OOOo0OO2 = new Oo0OOOo0OO(this.f16281ooOOOooOOO, this.f16282ooOOoooOOo, this.f16285ooOoOooOoO, this.f16286ooOooooOoo);
        this.f16288ooo0ooo0 = oo0OOOo0OO2;
        this.f16258oOOO0oOOO0.m16280OOOoOOOo(oo0OOOo0OO2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo1767O0oO0O0oO0() {
        m16221oo0ooo0o();
        m16219oo0o0oo0o0();
        this.f16267oOoo0oOoo0 = false;
        this.f16290oooOOoooOO = null;
        try {
            super.mo1767O0oO0O0oO0();
        } finally {
            this.f16258oOOO0oOOO0.m16273O0o0oO0o0o(this.f10522oO0o0oO0o0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void mo8286O0oOOO0oOO(boolean z, boolean z2) {
        super.mo8286O0oOOO0oOO(z, z2);
        boolean z3 = m8280O0OOoO0OOo().f11473oOooOoOooO;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o((z3 && this.f16289oooO0oooO0 == 0) ? false : true);
        if (this.f16287ooo0oooo0o != z3) {
            this.f16287ooo0oooo0o = z3;
            m8758oO0oOoO0oO();
        }
        this.f16258oOOO0oOOO0.m16275O0oOOO0oOO(this.f10522oO0o0oO0o0);
        this.f16269oo00Ooo00O = z2;
        this.f16270oo00ooo00o = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOoųO0oOoৈų */
    public void mo1768O0oOoO0oOo(long j, boolean z) throws Exception {
        super.mo1768O0oOoO0oOo(j, z);
        m16219oo0o0oo0o0();
        this.f16256oOO0OoOO0O.m16237O0OooO0Ooo();
        this.f16277oo0oooo0oo = -9223372036854775807L;
        this.f16272oo0O0oo0O0 = -9223372036854775807L;
        this.f16276oo0o0oo0o0 = 0;
        if (z) {
            m16210OO0o0OO0o0();
        } else {
            this.f16275oo0Ooo0O = -9223372036854775807L;
        }
    }

    /* renamed from: O0oOȧO0oOɼȧ, reason: contains not printable characters */
    public final void m16201O0oOO0oO() {
        Oo0OOOo0OO oo0OOOo0OO = this.f16288ooo0ooo0;
        if (oo0OOOo0OO != null) {
            this.f16258oOOO0oOOO0.m16280OOOoOOOo(oo0OOOo0OO);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo8287O0oo0O0oo0() {
        try {
            super.mo8287O0oo0O0oo0();
        } finally {
            if (this.f16266oOoOOoOoOO != null) {
                m16206OO00OOO00O();
            }
        }
    }

    /* renamed from: O0ooOȬO0ooOࡈȬ, reason: contains not printable characters */
    public final void m16202O0ooOO0ooO(long j, long j2, C4857o0o0o0o0 c4857o0o0o0o0) {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f16291oooooooo;
        if (o0Oo0O0Oo0 != null) {
            o0Oo0O0Oo0.mo9062oOooOoOooO(j, j2, c4857o0o0o0o0, m8743o00ooo00oo());
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oooŷO0oooـŷ */
    public void mo8288O0oooO0ooo() {
        this.f16275oo0Ooo0O = -9223372036854775807L;
        m16226oooooooo();
        m16199O0O0oO0O0o();
        this.f16256oOO0OoOO0O.m16239O0o0OO0o0O();
        super.mo8288O0oooO0ooo();
    }

    /* renamed from: O0oooȭO0oooжȭ, reason: contains not printable characters */
    public void m16203O0oooO0ooo(long j) {
        m8774oo0O0oo0O0(j);
        m16200O0o0O0o0();
        this.f10522oO0o0oO0o0.f980O000oO000o++;
        m16198O00oO00o();
        mo8754oO000oO000(j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0ooŵO0ooॷŵ */
    public void mo8289O0ooO0oo() {
        super.mo8289O0ooO0oo();
        this.f16274oo0Oooo0Oo = 0;
        this.f16273oo0OOoo0OO = SystemClock.elapsedRealtime();
        this.f16279ooO0OooO0O = SystemClock.elapsedRealtime() * 1000;
        this.f16280ooO0oooO0o = 0L;
        this.f16284ooOo0ooOo0 = 0;
        this.f16256oOO0OoOO0O.m16238O0o00O0o00();
    }

    /* renamed from: O0ooȷO0ooऑȷ, reason: contains not printable characters */
    public void m16204O0ooO0oo(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, Surface surface) {
        oooooooo.setOutputSurface(surface);
    }

    /* renamed from: O0oȥO0oࡐȥ, reason: contains not printable characters */
    public final void m16205O0oO0o() {
        if (this.f16267oOoo0oOoo0) {
            this.f16258oOOO0oOOO0.m16277O0oo0O0oo0(this.f16265oOo0OoOo0O);
        }
    }

    /* renamed from: OO00OȰOO00OࢠȰ, reason: contains not printable characters */
    public final void m16206OO00OOO00O() {
        Surface surface = this.f16265oOo0OoOo0O;
        PlaceholderSurface placeholderSurface = this.f16266oOoOOoOoOO;
        if (surface == placeholderSurface) {
            this.f16265oOo0OoOo0O = null;
        }
        placeholderSurface.release();
        this.f16266oOoOOoOoOO = null;
    }

    /* renamed from: OO00oȱOO00oԀȱ, reason: contains not printable characters */
    public void m16207OO00oOO00o(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, int i, long j) {
        m16200O0o0O0o0();
        AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("releaseOutputBuffer");
        oooooooo.releaseOutputBuffer(i, true);
        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
        this.f16279ooO0OooO0O = SystemClock.elapsedRealtime() * 1000;
        this.f10522oO0o0oO0o0.f980O000oO000o++;
        this.f16276oo0o0oo0o0 = 0;
        m16198O00oO00o();
    }

    /* renamed from: OO0OȲOO0OൊȲ, reason: contains not printable characters */
    public void m16208OO0OOO0O(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, int i, long j, long j2) {
        m16200O0o0O0o0();
        AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("releaseOutputBuffer");
        oooooooo.releaseOutputBuffer(i, j2);
        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
        this.f16279ooO0OooO0O = SystemClock.elapsedRealtime() * 1000;
        this.f10522oO0o0oO0o0.f980O000oO000o++;
        this.f16276oo0o0oo0o0 = 0;
        m16198O00oO00o();
    }

    /* renamed from: OO0OȼOO0Oڞȼ, reason: contains not printable characters */
    public final boolean m16209OO0OOO0O(oOOoooOOoo oooooooooo) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23 || this.f16287ooo0oooo0o || m16220oo0oooo0oo(oooooooooo.f10554oOooOoOooO)) {
            return false;
        }
        return !oooooooooo.f10547O0O0oO0O0o || PlaceholderSurface.m10159oOoOoOoO(this.f16257oOO0oOO0);
    }

    /* renamed from: OO0o0ȵOO0o0ڰȵ, reason: contains not printable characters */
    public final void m16210OO0o0OO0o0() {
        this.f16275oo0Ooo0O = this.f16261oOOOoOOO > 0 ? SystemClock.elapsedRealtime() + this.f16261oOOOoOOO : -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.exoplayer2.O0OOoŨO0OOoચŨ, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, o00Oɝo00Oඉɝ.O0O0oŦO0O0oࢼŦ] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.Surface] */
    /* renamed from: OO0oOȶOO0oOګȶ, reason: contains not printable characters */
    public final void m16211OO0oOOO0oO(Object obj) throws Exception {
        PlaceholderSurface placeholderSurfaceM10158O000oO000o = obj instanceof Surface ? (Surface) obj : null;
        if (placeholderSurfaceM10158O000oO000o == null) {
            PlaceholderSurface placeholderSurface = this.f16266oOoOOoOoOO;
            if (placeholderSurface != null) {
                placeholderSurfaceM10158O000oO000o = placeholderSurface;
            } else {
                oOOoooOOoo ooooooooooM8740o00OOo00OO = m8740o00OOo00OO();
                if (ooooooooooM8740o00OOo00OO != null && m16209OO0OOO0O(ooooooooooM8740o00OOo00OO)) {
                    placeholderSurfaceM10158O000oO000o = PlaceholderSurface.m10158O000oO000o(this.f16257oOO0oOO0, ooooooooooM8740o00OOo00OO.f10547O0O0oO0O0o);
                    this.f16266oOoOOoOoOO = placeholderSurfaceM10158O000oO000o;
                }
            }
        }
        if (this.f16265oOo0OoOo0O == placeholderSurfaceM10158O000oO000o) {
            if (placeholderSurfaceM10158O000oO000o == null || placeholderSurfaceM10158O000oO000o == this.f16266oOoOOoOoOO) {
                return;
            }
            m16201O0oOO0oO();
            m16205O0oO0o();
            return;
        }
        this.f16265oOo0OoOo0O = placeholderSurfaceM10158O000oO000o;
        this.f16256oOO0OoOO0O.m16240O0o0oO0o0o(placeholderSurfaceM10158O000oO000o);
        this.f16267oOoo0oOoo0 = false;
        int state = getState();
        com.google.android.exoplayer2.mediacodec.oOoOoOoO ooooooooM8742o00Oo00O = m8742o00Oo00O();
        if (ooooooooM8742o00Oo00O != null) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23 || placeholderSurfaceM10158O000oO000o == null || this.f16263oOOooOOo) {
                m8758oO0oOoO0oO();
                m8752o0o0Oo0o0O();
            } else {
                m16204O0ooO0oo(ooooooooM8742o00Oo00O, placeholderSurfaceM10158O000oO000o);
            }
        }
        if (placeholderSurfaceM10158O000oO000o == null || placeholderSurfaceM10158O000oO000o == this.f16266oOoOOoOoOO) {
            m16221oo0ooo0o();
            m16219oo0o0oo0o0();
            return;
        }
        m16201O0oOO0oO();
        m16219oo0o0oo0o0();
        if (state == 2) {
            m16210OO0o0OO0o0();
        }
    }

    /* renamed from: OO0oȽOO0oݨȽ, reason: contains not printable characters */
    public void m16212OO0oOO0o(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, int i, long j) {
        AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("skipVideoBuffer");
        oooooooo.releaseOutputBuffer(i, false);
        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
        this.f10522oO0o0oO0o0.f981O00ooO00oo++;
    }

    /* renamed from: OOO0ȻOOO0ůȻ, reason: contains not printable characters */
    public boolean m16213OOO0OOO0(long j, long j2) {
        return m16196oooOOoooOO(j) && j2 > SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
    }

    /* renamed from: OOOOOɀOOOOO४ɀ, reason: contains not printable characters */
    public void m16214OOOOOOOOOO(long j) {
        this.f10522oO0o0oO0o0.m785oOooOoOooO(j);
        this.f16280ooO0oooO0o += j;
        this.f16284ooOo0ooOo0++;
    }

    /* renamed from: OOOOȿOOOOդȿ, reason: contains not printable characters */
    public void m16215OOOOOOOO(int i, int i2) {
        p039O0ooOO0ooO.O000oO000o o000oO000o = this.f10522oO0o0oO0o0;
        o000oO000o.f983O0OOoO0OOo += i;
        int i3 = i + i2;
        o000oO000o.f982O0O0oO0O0o += i3;
        this.f16274oo0Oooo0Oo += i3;
        int i4 = this.f16276oo0o0oo0o0 + i3;
        this.f16276oo0o0oo0o0 = i4;
        o000oO000o.f984O0Oo0O0Oo0 = Math.max(i4, o000oO000o.f984O0Oo0O0Oo0);
        int i5 = this.f16259oOOOOoOOOO;
        if (i5 <= 0 || this.f16274oo0Oooo0Oo < i5) {
            return;
        }
        m16226oooooooo();
    }

    /* renamed from: OOoOȺOOoO̺Ⱥ, reason: contains not printable characters */
    public boolean m16216OOoOOOoO(long j, long j2, boolean z) {
        return m16196oooOOoooOO(j) && !z;
    }

    /* renamed from: OOooȹOOooપȹ, reason: contains not printable characters */
    public boolean m16217OOooOOoo(long j, long j2, boolean z) {
        return m16197oooooooo(j) && !z;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public p039O0ooOO0ooO.O0O0oO0O0o mo8469Oo0o0Oo0o0(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0 c4857o0o0o0o02) {
        p039O0ooOO0ooO.O0O0oO0O0o o0O0oO0O0oM8844O00ooO00oo = oooooooooo.m8844O00ooO00oo(c4857o0o0o0o0, c4857o0o0o0o02);
        int i = o0O0oO0O0oM8844O00ooO00oo.f994O000oO000o;
        int i2 = c4857o0o0o0o02.f10925OOOoOOOo;
        C6169oOooooOooo c6169oOooooOooo = this.f16262oOOo0oOOo0;
        if (i2 > c6169oOooooOooo.f16295oOooOoOooO || c4857o0o0o0o02.f10926OOo0OOo0 > c6169oOooooOooo.f16296oOooooOooo) {
            i |= 256;
        }
        if (m16195ooo0ooo0(oooooooooo, c4857o0o0o0o02) > this.f16262oOOo0oOOo0.f16294oOoOoOoO) {
            i |= 64;
        }
        int i3 = i;
        return new p039O0ooOO0ooO.O0O0oO0O0o(oooooooooo.f10554oOooOoOooO, c4857o0o0o0o0, c4857o0o0o0o02, i3 != 0 ? 0 : o0O0oO0O0oM8844O00ooO00oo.f995oOOoooOOoo, i3);
    }

    /* renamed from: OoOoȮOoOoՏȮ, reason: contains not printable characters */
    public final void m16218OoOoOoOo() {
        m8765oOOOooOOOo();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public MediaCodecDecoderException mo8728Ooo0OOoo0O(Throwable th, oOOoooOOoo oooooooooo) {
        return new MediaCodecVideoDecoderException(th, oooooooooo, this.f16265oOo0OoOo0O);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo, com.google.android.exoplayer2.C4912oo0o0oo0o0.InterfaceC4913oOooooOooo
    public void handleMessage(int i, Object obj) throws Exception {
        if (i == 1) {
            m16211OO0oOOO0oO(obj);
            return;
        }
        if (i == 7) {
            this.f16291oooooooo = (O0Oo0O0Oo0) obj;
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f16289oooO0oooO0 != iIntValue) {
                this.f16289oooO0oooO0 = iIntValue;
                if (this.f16287ooo0oooo0o) {
                    m8758oO0oOoO0oO();
                    return;
                }
                return;
            }
            return;
        }
        if (i != 4) {
            if (i != 5) {
                super.handleMessage(i, obj);
                return;
            } else {
                this.f16256oOO0OoOO0O.m16242O0oOOO0oOO(((Integer) obj).intValue());
                return;
            }
        }
        this.f16268oOoooOoo = ((Integer) obj).intValue();
        com.google.android.exoplayer2.mediacodec.oOoOoOoO ooooooooM8742o00Oo00O = m8742o00Oo00O();
        if (ooooooooM8742o00Oo00O != null) {
            ooooooooM8742o00Oo00O.setVideoScalingMode(this.f16268oOoooOoo);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        if (super.isReady() && (this.f16271oo00oo00 || (((placeholderSurface = this.f16266oOoOOoOoOO) != null && this.f16265oOo0OoOo0O == placeholderSurface) || m8742o00Oo00O() == null || this.f16287ooo0oooo0o))) {
            this.f16275oo0Ooo0O = -9223372036854775807L;
            return true;
        }
        if (this.f16275oo0Ooo0O == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f16275oo0Ooo0O) {
            return true;
        }
        this.f16275oo0Ooo0O = -9223372036854775807L;
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public boolean mo8741o00Ooo00Oo() {
        return this.f16287ooo0oooo0o && AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o00o0Ʃo00o0శƩ */
    public float mo8470o00o0o00o0(float f, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0[] c4857o0o0o0o0Arr) {
        float fMax = -1.0f;
        for (C4857o0o0o0o0 c4857o0o0o0o02 : c4857o0o0o0o0Arr) {
            float f2 = c4857o0o0o0o02.f10927OOoOOOoO;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0O0oƲo0O0oၜƲ */
    public oOoOoOoO.oOooOoOooO mo8471o0O0oo0O0o(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, MediaCrypto mediaCrypto, float f) {
        PlaceholderSurface placeholderSurface = this.f16266oOoOOoOoOO;
        if (placeholderSurface != null && placeholderSurface.f12022oOOoooOOoo != oooooooooo.f10547O0O0oO0O0o) {
            m16206OO00OOO00O();
        }
        String str = oooooooooo.f10553oOoOoOoO;
        C6169oOooooOooo c6169oOooooOoooM16223ooOoOooOoO = m16223ooOoOooOoO(oooooooooo, c4857o0o0o0o0, m8284O0o0OO0o0O());
        this.f16262oOOo0oOOo0 = c6169oOooooOoooM16223ooOoOooOoO;
        MediaFormat mediaFormatM16224oooO0oooO0 = m16224oooO0oooO0(c4857o0o0o0o0, str, c6169oOooooOoooM16223ooOoOooOoO, f, this.f16260oOOOooOOOo, this.f16287ooo0oooo0o ? this.f16289oooO0oooO0 : 0);
        if (this.f16265oOo0OoOo0O == null) {
            if (!m16209OO0OOO0O(oooooooooo)) {
                throw new IllegalStateException();
            }
            if (this.f16266oOoOOoOoOO == null) {
                this.f16266oOoOOoOoOO = PlaceholderSurface.m10158O000oO000o(this.f16257oOO0oOO0, oooooooooo.f10547O0O0oO0O0o);
            }
            this.f16265oOo0OoOo0O = this.f16266oOoOOoOoOO;
        }
        return oOoOoOoO.oOooOoOooO.m8861oOooooOooo(oooooooooo, mediaFormatM16224oooO0oooO0, c4857o0o0o0o0, this.f16265oOo0OoOo0O, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0OOOƶo0OOOདƶ */
    public void mo8746o0OOOo0OOO(DecoderInputBuffer decoderInputBuffer) {
        if (this.f16264oOo00oOo00) {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC6466oOooOoOooO.m17693O000oO000o(decoderInputBuffer.f10336O0Oo0O0Oo0);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        m16184Oo0o0Oo0o0(m8742o00Oo00O(), bArr);
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public void mo8472o0oOOo0oOO(String str, oOoOoOoO.oOooOoOooO oooooooooo, long j, long j2) {
        this.f16258oOOO0oOOO0.m16271O0o00O0o00(str, j, j2);
        this.f16263oOOooOOo = m16220oo0oooo0oo(str);
        this.f16264oOo00oOo00 = ((oOOoooOOoo) AbstractC6466oOooOoOooO.m17693O000oO000o(m8740o00OOo00OO())).m8851O0oOoO0oOo();
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23 || !this.f16287ooo0oooo0o) {
            return;
        }
        this.f16290oooOOoooOO = new oOoOoOoO((com.google.android.exoplayer2.mediacodec.oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(m8742o00Oo00O()));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0oOǂo0oOЪǂ */
    public void mo8473o0oOo0oO(Exception exc) {
        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f16258oOOO0oOOO0.m16278O0oooO0ooo(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public void mo8474o0oo0o0oo0(String str) {
        this.f16258oOOO0oOOO0.m16272O0o0OO0o0O(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public void mo8475o0ooOo0ooO(C4857o0o0o0o0 c4857o0o0o0o0, MediaFormat mediaFormat) {
        com.google.android.exoplayer2.mediacodec.oOoOoOoO ooooooooM8742o00Oo00O = m8742o00Oo00O();
        if (ooooooooM8742o00Oo00O != null) {
            ooooooooM8742o00Oo00O.setVideoScalingMode(this.f16268oOoooOoo);
        }
        if (this.f16287ooo0oooo0o) {
            this.f16281ooOOOooOOO = c4857o0o0o0o0.f10925OOOoOOOo;
            this.f16282ooOOoooOOo = c4857o0o0o0o0.f10926OOo0OOo0;
        } else {
            AbstractC6466oOooOoOooO.m17693O000oO000o(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f16281ooOOOooOOO = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f16282ooOOoooOOo = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f = c4857o0o0o0o0.f10929Oo0OOOo0OO;
        this.f16286ooOooooOoo = f;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
            int i = c4857o0o0o0o0.f10928Oo00oOo00o;
            if (i == 90 || i == 270) {
                int i2 = this.f16281ooOOOooOOO;
                this.f16281ooOOOooOOO = this.f16282ooOOoooOOo;
                this.f16282ooOOoooOOo = i2;
                this.f16286ooOooooOoo = 1.0f / f;
            }
        } else {
            this.f16285ooOoOooOoO = c4857o0o0o0o0.f10928Oo00oOo00o;
        }
        this.f16256oOO0OoOO0O.m16234O0O0oO0O0o(c4857o0o0o0o0.f10927OOoOOOoO);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0ooǆo0ooӗǆ */
    public p039O0ooOO0ooO.O0O0oO0O0o mo8476o0ooo0oo(C4856o0o0Oo0o0O c4856o0o0Oo0o0O) throws Exception {
        p039O0ooOO0ooO.O0O0oO0O0o o0O0oO0O0oMo8476o0ooo0oo = super.mo8476o0ooo0oo(c4856o0o0Oo0o0O);
        this.f16258oOOO0oOOO0.m16276O0oOoO0oOo(c4856o0o0Oo0o0O.f10875oOooooOooo, o0O0oO0O0oMo8476o0ooo0oo);
        return o0O0oO0O0oMo8476o0ooo0oo;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO000ǋoO000ٷǋ */
    public void mo8754oO000oO000(long j) {
        super.mo8754oO000oO000(j);
        if (this.f16287ooo0oooo0o) {
            return;
        }
        this.f16278oo0ooo0o--;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO00OǍoO00O߾Ǎ */
    public void mo8477oO00OoO00O() {
        super.mo8477oO00OoO00O();
        m16219oo0o0oo0o0();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO0OOǎoO0OOĚǎ */
    public void mo8479oO0OOoO0OO(DecoderInputBuffer decoderInputBuffer) {
        boolean z = this.f16287ooo0oooo0o;
        if (!z) {
            this.f16278oo0ooo0o++;
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23 || !z) {
            return;
        }
        m16203O0oooO0ooo(decoderInputBuffer.f10335O0OOoO0OOo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oOO00ǚoOO00ྰǚ */
    public void mo8760oOO00oOO00() {
        super.mo8760oOO00oOO00();
        this.f16278oo0ooo0o = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oOo0OǨoOo0OకǨ */
    public boolean mo8770oOo0OoOo0O(oOOoooOOoo oooooooooo) {
        return this.f16265oOo0OoOo0O != null || m16209OO0OOO0O(oooooooooo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oOooǭoOooୢǭ */
    public int mo8482oOoooOoo(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0) {
        boolean z;
        int i = 0;
        if (!OOo0OOo0.m17431O0o00O0o00(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            return InterfaceC4922ooOo0ooOo0.create(0);
        }
        boolean z2 = c4857o0o0o0o0.f10924O0ooO0oo != null;
        List listM16193ooOooooOoo = m16193ooOooooOoo(this.f16257oOO0oOO0, o000oO000o, c4857o0o0o0o0, z2, false);
        if (z2 && listM16193ooOooooOoo.isEmpty()) {
            listM16193ooOooooOoo = m16193ooOooooOoo(this.f16257oOO0oOO0, o000oO000o, c4857o0o0o0o0, false, false);
        }
        if (listM16193ooOooooOoo.isEmpty()) {
            return InterfaceC4922ooOo0ooOo0.create(1);
        }
        if (!MediaCodecRenderer.m8724oo00oo00(c4857o0o0o0o0)) {
            return InterfaceC4922ooOo0ooOo0.create(2);
        }
        oOOoooOOoo oooooooooo = (oOOoooOOoo) listM16193ooOooooOoo.get(0);
        boolean zM8850O0oOOO0oOO = oooooooooo.m8850O0oOOO0oOO(c4857o0o0o0o0);
        if (zM8850O0oOOO0oOO) {
            z = true;
        } else {
            for (int i2 = 1; i2 < listM16193ooOooooOoo.size(); i2++) {
                oOOoooOOoo oooooooooo2 = (oOOoooOOoo) listM16193ooOooooOoo.get(i2);
                if (oooooooooo2.m8850O0oOOO0oOO(c4857o0o0o0o0)) {
                    z = false;
                    zM8850O0oOOO0oOO = true;
                    oooooooooo = oooooooooo2;
                    break;
                }
            }
            z = true;
        }
        int i3 = zM8850O0oOOO0oOO ? 4 : 3;
        int i4 = oooooooooo.m8853O0ooO0oo(c4857o0o0o0o0) ? 16 : 8;
        int i5 = oooooooooo.f10548O0OOoO0OOo ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 && MimeTypes.VIDEO_DOLBY_VISION.equals(c4857o0o0o0o0.f10920O0oOOO0oOO) && !oOooOoOooO.m16228oOooOoOooO(this.f16257oOO0oOO0)) {
            i6 = 256;
        }
        if (zM8850O0oOOO0oOO) {
            List listM16193ooOooooOoo2 = m16193ooOooooOoo(this.f16257oOO0oOO0, o000oO000o, c4857o0o0o0o0, z2, true);
            if (!listM16193ooOooooOoo2.isEmpty()) {
                oOOoooOOoo oooooooooo3 = (oOOoooOOoo) MediaCodecUtil.m8796OOo0OOo0(listM16193ooOooooOoo2, c4857o0o0o0o0).get(0);
                if (oooooooooo3.m8850O0oOOO0oOO(c4857o0o0o0o0) && oooooooooo3.m8853O0ooO0oo(c4857o0o0o0o0)) {
                    i = 32;
                }
            }
        }
        return InterfaceC4922ooOo0ooOo0.create(i3, i4, i, i5, i6);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oo000ưoo000ວư */
    public List mo8483oo000oo000(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0, boolean z) {
        return MediaCodecUtil.m8796OOo0OOo0(m16193ooOooooOoo(this.f16257oOO0oOO0, o000oO000o, c4857o0o0o0o0, z, this.f16287ooo0oooo0o), c4857o0o0o0o0);
    }

    /* renamed from: oo0o0Ƕoo0o0ƙǶ, reason: contains not printable characters */
    public final void m16219oo0o0oo0o0() {
        com.google.android.exoplayer2.mediacodec.oOoOoOoO ooooooooM8742o00Oo00O;
        this.f16271oo00oo00 = false;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23 || !this.f16287ooo0oooo0o || (ooooooooM8742o00Oo00O = m8742o00Oo00O()) == null) {
            return;
        }
        this.f16290oooOOoooOO = new oOoOoOoO(ooooooooM8742o00Oo00O);
    }

    /* renamed from: oo0ooǸoo0ooໆǸ, reason: contains not printable characters */
    public boolean m16220oo0oooo0oo(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (O0O0oO0O0o.class) {
            try {
                if (!f16255oooooooo) {
                    f16253O00oO00o = m16192ooOOooOO();
                    f16255oooooooo = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f16253O00oO00o;
    }

    /* renamed from: oo0oǷoo0oӑǷ, reason: contains not printable characters */
    public final void m16221oo0ooo0o() {
        this.f16288ooo0ooo0 = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: ooO00ǒooO00Οǒ */
    public boolean mo8485ooO00ooO00(long j, long j2, com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C4857o0o0o0o0 c4857o0o0o0o0) throws InterruptedException {
        boolean z3;
        boolean z4;
        long j4;
        O0O0oO0O0o o0O0oO0O0o;
        AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo);
        if (this.f16272oo0O0oo0O0 == -9223372036854775807L) {
            this.f16272oo0O0oo0O0 = j;
        }
        if (j3 != this.f16277oo0oooo0oo) {
            this.f16256oOO0OoOO0O.m16235O0OOoO0OOo(j3);
            this.f16277oo0oooo0oo = j3;
        }
        long jM8745o0OO0o0OO0 = m8745o0OO0o0OO0();
        long j5 = j3 - jM8745o0OO0o0OO0;
        if (z && !z2) {
            m16212OO0oOO0o(oooooooo, i, j5);
            return true;
        }
        double dM8748o0OOo0OO = m8748o0OOo0OO();
        boolean z5 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j6 = (long) ((j3 - j) / dM8748o0OOo0OO);
        if (z5) {
            j6 -= jElapsedRealtime - j2;
        }
        if (this.f16265oOo0OoOo0O == this.f16266oOoOOoOoOO) {
            if (!m16196oooOOoooOO(j6)) {
                return false;
            }
            m16212OO0oOO0o(oooooooo, i, j5);
            m16214OOOOOOOOOO(j6);
            return true;
        }
        long j7 = jElapsedRealtime - this.f16279ooO0OooO0O;
        if (this.f16270oo00ooo00o ? this.f16271oo00oo00 : !(z5 || this.f16269oo00Ooo00O)) {
            z3 = true;
            z4 = false;
        } else {
            z3 = true;
            z4 = true;
        }
        if (this.f16275oo0Ooo0O == -9223372036854775807L && j >= jM8745o0OO0o0OO0 && (z4 || (z5 && m16213OOO0OOO0(j6, j7)))) {
            long jNanoTime = System.nanoTime();
            m16202O0ooOO0ooO(j5, jNanoTime, c4857o0o0o0o0);
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
                m16208OO0OOO0O(oooooooo, i, j5, jNanoTime);
                o0O0oO0O0o = this;
            } else {
                o0O0oO0O0o = this;
                o0O0oO0O0o.m16207OO00oOO00o(oooooooo, i, j5);
            }
            o0O0oO0O0o.m16214OOOOOOOOOO(j6);
            return z3;
        }
        if (z5 && j != this.f16272oo0O0oo0O0) {
            long jNanoTime2 = System.nanoTime();
            long jM16247oOooooOooo = this.f16256oOO0OoOO0O.m16247oOooooOooo((j6 * 1000) + jNanoTime2);
            long j8 = (jM16247oOooooOooo - jNanoTime2) / 1000;
            boolean z6 = this.f16275oo0Ooo0O != -9223372036854775807L ? z3 : false;
            if (m16217OOooOOoo(j8, j2, z2) && m16225oooooooooo(j, z6)) {
                return false;
            }
            if (m16216OOoOOOoO(j8, j2, z2)) {
                if (z6) {
                    m16212OO0oOO0o(oooooooo, i, j5);
                } else {
                    m16222ooOo0ooOo0(oooooooo, i, j5);
                }
                m16214OOOOOOOOOO(j8);
                return z3;
            }
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
                if (j8 < ServiceProvider.SCAR_SIGNALS_FETCH_TIMEOUT) {
                    if (jM16247oOooooOooo == this.f16283ooOOooOO) {
                        m16212OO0oOO0o(oooooooo, i, j5);
                        j4 = jM16247oOooooOooo;
                    } else {
                        m16202O0ooOO0ooO(j5, jM16247oOooooOooo, c4857o0o0o0o0);
                        m16208OO0OOO0O(oooooooo, i, j5, jM16247oOooooOooo);
                        j4 = jM16247oOooooOooo;
                    }
                    m16214OOOOOOOOOO(j8);
                    this.f16283ooOOooOO = j4;
                    return z3;
                }
            } else if (j8 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                if (j8 > 11000) {
                    try {
                        Thread.sleep((j8 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                m16202O0ooOO0ooO(j5, jM16247oOooooOooo, c4857o0o0o0o0);
                m16207OO00oOO00o(oooooooo, i, j5);
                m16214OOOOOOOOOO(j8);
                return z3;
            }
        }
        return false;
    }

    /* renamed from: ooOo0ǾooOo0পǾ, reason: contains not printable characters */
    public void m16222ooOo0ooOo0(com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, int i, long j) {
        AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("dropVideoBuffer");
        oooooooo.releaseOutputBuffer(i, false);
        AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
        m16215OOOOOOOO(0, 1);
    }

    /* renamed from: ooOoOȄooOoOͿȄ, reason: contains not printable characters */
    public C6169oOooooOooo m16223ooOoOooOoO(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0[] c4857o0o0o0o0Arr) {
        int iM16190ooOOOooOOO;
        int iMax = c4857o0o0o0o0.f10925OOOoOOOo;
        int iMax2 = c4857o0o0o0o0.f10926OOo0OOo0;
        int iM16195ooo0ooo0 = m16195ooo0ooo0(oooooooooo, c4857o0o0o0o0);
        if (c4857o0o0o0o0Arr.length == 1) {
            if (iM16195ooo0ooo0 != -1 && (iM16190ooOOOooOOO = m16190ooOOOooOOO(oooooooooo, c4857o0o0o0o0)) != -1) {
                iM16195ooo0ooo0 = Math.min((int) (iM16195ooo0ooo0 * 1.5f), iM16190ooOOOooOOO);
            }
            return new C6169oOooooOooo(iMax, iMax2, iM16195ooo0ooo0);
        }
        int length = c4857o0o0o0o0Arr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            C4857o0o0o0o0 c4857o0o0o0o0M9242OoOoOOoOoO = c4857o0o0o0o0Arr[i];
            if (c4857o0o0o0o0.f10932Oo0oOOo0oO != null && c4857o0o0o0o0M9242OoOoOOoOoO.f10932Oo0oOOo0oO == null) {
                c4857o0o0o0o0M9242OoOoOOoOoO = c4857o0o0o0o0M9242OoOoOOoOoO.m9209oOooooOooo().m9247OooOoOooOo(c4857o0o0o0o0.f10932Oo0oOOo0oO).m9242OoOoOOoOoO();
            }
            if (oooooooooo.m8844O00ooO00oo(c4857o0o0o0o0, c4857o0o0o0o0M9242OoOoOOoOoO).f995oOOoooOOoo != 0) {
                int i2 = c4857o0o0o0o0M9242OoOoOOoOoO.f10925OOOoOOOo;
                z |= i2 == -1 || c4857o0o0o0o0M9242OoOoOOoOoO.f10926OOo0OOo0 == -1;
                iMax = Math.max(iMax, i2);
                iMax2 = Math.max(iMax2, c4857o0o0o0o0M9242OoOoOOoOoO.f10926OOo0OOo0);
                iM16195ooo0ooo0 = Math.max(iM16195ooo0ooo0, m16195ooo0ooo0(oooooooooo, c4857o0o0o0o0M9242OoOoOOoOoO));
            }
        }
        if (z) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + TextureRenderKeys.KEY_IS_X + iMax2);
            Point pointM16191ooOOoooOOo = m16191ooOOoooOOo(oooooooooo, c4857o0o0o0o0);
            if (pointM16191ooOOoooOOo != null) {
                iMax = Math.max(iMax, pointM16191ooOOoooOOo.x);
                iMax2 = Math.max(iMax2, pointM16191ooOOoooOOo.y);
                iM16195ooo0ooo0 = Math.max(iM16195ooo0ooo0, m16190ooOOOooOOO(oooooooooo, c4857o0o0o0o0.m9209oOooooOooo().m9273o0o0Oo0o0O(iMax).m9253o000Oo000O(iMax2).m9242OoOoOOoOoO()));
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + TextureRenderKeys.KEY_IS_X + iMax2);
            }
        }
        return new C6169oOooooOooo(iMax, iMax2, iM16195ooo0ooo0);
    }

    /* renamed from: oooO0ȊoooO0ຼȊ, reason: contains not printable characters */
    public MediaFormat m16224oooO0oooO0(C4857o0o0o0o0 c4857o0o0o0o0, String str, C6169oOooooOooo c6169oOooooOooo, float f, boolean z, int i) {
        Pair pairM8792O0oo0O0oo0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", c4857o0o0o0o0.f10925OOOoOOOo);
        mediaFormat.setInteger("height", c4857o0o0o0o0.f10926OOo0OOo0);
        OOOoOOOo.m17420O000oO000o(mediaFormat, c4857o0o0o0o0.f10922O0oo0O0oo0);
        OOOoOOOo.m17422oOoOoOoO(mediaFormat, com.ss.ttm.player.MediaFormat.KEY_FRAME_RATE, c4857o0o0o0o0.f10927OOoOOOoO);
        OOOoOOOo.m17421oOOoooOOoo(mediaFormat, "rotation-degrees", c4857o0o0o0o0.f10928Oo00oOo00o);
        OOOoOOOo.m17424oOooooOooo(mediaFormat, c4857o0o0o0o0.f10932Oo0oOOo0oO);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(c4857o0o0o0o0.f10920O0oOOO0oOO) && (pairM8792O0oo0O0oo0 = MediaCodecUtil.m8792O0oo0O0oo0(c4857o0o0o0o0)) != null) {
            OOOoOOOo.m17421oOOoooOOoo(mediaFormat, Scopes.PROFILE, ((Integer) pairM8792O0oo0O0oo0.first).intValue());
        }
        mediaFormat.setInteger("max-width", c6169oOooooOooo.f16295oOooOoOooO);
        mediaFormat.setInteger("max-height", c6169oOooooOooo.f16296oOooooOooo);
        OOOoOOOo.m17421oOOoooOOoo(mediaFormat, "max-input-size", c6169oOooooOooo.f16294oOoOoOoO);
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m16188ooO0OooO0O(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* renamed from: oooooȐoooooງȐ, reason: contains not printable characters */
    public boolean m16225oooooooooo(long j, boolean z) throws Exception {
        int iM8292Oo00oOo00o = m8292Oo00oOo00o(j);
        if (iM8292Oo00oOo00o == 0) {
            return false;
        }
        if (z) {
            p039O0ooOO0ooO.O000oO000o o000oO000o = this.f10522oO0o0oO0o0;
            o000oO000o.f988oOOoooOOoo += iM8292Oo00oOo00o;
            o000oO000o.f981O00ooO00oo += this.f16278oo0ooo0o;
        } else {
            this.f10522oO0o0oO0o0.f985O0OooO0Ooo++;
            m16215OOOOOOOO(iM8292Oo00oOo00o, this.f16278oo0ooo0o);
        }
        m8736o000Oo000O();
        return true;
    }

    /* renamed from: ooooȑooooސȑ, reason: contains not printable characters */
    public final void m16226oooooooo() {
        if (this.f16274oo0Oooo0Oo > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f16258oOOO0oOOO0.m16274O0oO0O0oO0(this.f16274oo0Oooo0Oo, jElapsedRealtime - this.f16273oo0OOoo0OO);
            this.f16274oo0Oooo0Oo = 0;
            this.f16273oo0OOoo0OO = jElapsedRealtime;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public void setPlaybackSpeed(float f, float f2) throws Exception {
        super.setPlaybackSpeed(f, f2);
        this.f16256oOO0OoOO0O.m16236O0Oo0O0Oo0(f);
    }

    public O0O0oO0O0o(Context context, oOoOoOoO.InterfaceC4829oOooooOooo interfaceC4829oOooooOooo, O000oO000o o000oO000o, long j, boolean z, Handler handler, InterfaceC6180OOoOOOoO interfaceC6180OOoOOOoO, int i, float f) {
        super(2, interfaceC4829oOooooOooo, o000oO000o, z, f);
        this.f16261oOOOoOOO = j;
        this.f16259oOOOOoOOOO = i;
        Context applicationContext = context.getApplicationContext();
        this.f16257oOO0oOO0 = applicationContext;
        this.f16256oOO0OoOO0O = new O0o00O0o00(applicationContext);
        this.f16258oOOO0oOOO0 = new InterfaceC6180OOoOOOoO.oOooOoOooO(handler, interfaceC6180OOoOOOoO);
        this.f16260oOOOooOOOo = m16189ooO0oooO0o();
        this.f16275oo0Ooo0O = -9223372036854775807L;
        this.f16281ooOOOooOOO = -1;
        this.f16282ooOOoooOOo = -1;
        this.f16286ooOooooOoo = -1.0f;
        this.f16268oOoooOoo = 1;
        this.f16289oooO0oooO0 = 0;
        m16221oo0ooo0o();
    }
}
