package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import com.adjust.sdk.Constants;
import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4906oo0O0oo0O0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.O000oO000o;
import com.google.android.exoplayer2.mediacodec.oOOoooOOoo;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import com.google.common.collect.Oo00oOo00o;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.util.List;
import p039O0ooOO0ooO.O0O0oO0O0o;
import p048O0oO0o.O0ooO0oo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.InterfaceC6448O0oooO0ooo;
import p232o0ooo0oo.OOOoOOOo;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: com.google.android.exoplayer2.audio.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo extends MediaCodecRenderer implements InterfaceC6448O0oooO0ooo {

    /* renamed from: oOO0OǜoOO0Oβǜ, reason: contains not printable characters */
    public final InterfaceC4812oOooooOooo.oOooOoOooO f10223oOO0OoOO0O;

    /* renamed from: oOO0ǛoOO0ĝǛ, reason: contains not printable characters */
    public final Context f10224oOO0oOO0;

    /* renamed from: oOOO0ǟoOOO0ࠡǟ, reason: contains not printable characters */
    public final AudioSink f10225oOOO0oOOO0;

    /* renamed from: oOOOOǡoOOOOՔǡ, reason: contains not printable characters */
    public boolean f10226oOOOOoOOOO;

    /* renamed from: oOOOoǢoOOOoӿǢ, reason: contains not printable characters */
    public C4857o0o0o0o0 f10227oOOOooOOOo;

    /* renamed from: oOOOǠoOOOྺǠ, reason: contains not printable characters */
    public int f10228oOOOoOOO;

    /* renamed from: oOOo0ǣoOOo0̞ǣ, reason: contains not printable characters */
    public C4857o0o0o0o0 f10229oOOo0oOOo0;

    /* renamed from: oOOoǤoOOoʬǤ, reason: contains not printable characters */
    public long f10230oOOooOOo;

    /* renamed from: oOo00ǦoOo00ႎǦ, reason: contains not printable characters */
    public boolean f10231oOo00oOo00;

    /* renamed from: oOo0OǨoOo0OకǨ, reason: contains not printable characters */
    public boolean f10232oOo0OoOo0O;

    /* renamed from: oOoOOǫoOoOOͧǫ, reason: contains not printable characters */
    public boolean f10233oOoOOoOoOO;

    /* renamed from: oOoo0ǬoOoo0ŒǬ, reason: contains not printable characters */
    public boolean f10234oOoo0oOoo0;

    /* renamed from: oOooǭoOooୢǭ, reason: contains not printable characters */
    public InterfaceC4918ooO0oooO0o.oOooOoOooO f10235oOoooOoo;

    /* renamed from: com.google.android.exoplayer2.audio.O0OOoŨO0OOoચŨ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO implements AudioSink.oOooOoOooO {
        public oOoOoOoO() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onAudioSinkError(Exception exc) {
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("MediaCodecAudioRenderer", "Audio sink error", exc);
            O0OOoO0OOo.this.f10223oOO0OoOO0O.m8557O0o0OO0o0O(exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onOffloadBufferEmptying() {
            if (O0OOoO0OOo.this.f10235oOoooOoo != null) {
                O0OOoO0OOo.this.f10235oOoooOoo.onWakeup();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onOffloadBufferFull() {
            if (O0OOoO0OOo.this.f10235oOoooOoo != null) {
                O0OOoO0OOo.this.f10235oOoooOoo.onSleep();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onPositionAdvancing(long j) {
            O0OOoO0OOo.this.f10223oOO0OoOO0O.m8564O0ooO0oo(j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onPositionDiscontinuity() {
            O0OOoO0OOo.this.m8488ooOo0ooOo0();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onSkipSilenceEnabledChanged(boolean z) {
            O0OOoO0OOo.this.f10223oOO0OoOO0O.m8563O0oooO0ooo(z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.oOooOoOooO
        public void onUnderrun(int i, long j, long j2) {
            O0OOoO0OOo.this.f10223oOO0OoOO0O.m8565OOOoOOOo(i, j, j2);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4807oOooooOooo {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m8489oOooOoOooO(AudioSink audioSink, @Nullable Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    public O0OOoO0OOo(Context context, oOoOoOoO.InterfaceC4829oOooooOooo interfaceC4829oOooooOooo, O000oO000o o000oO000o, boolean z, Handler handler, InterfaceC4812oOooooOooo interfaceC4812oOooooOooo, AudioSink audioSink) {
        super(1, interfaceC4829oOooooOooo, o000oO000o, z, 44100.0f);
        this.f10224oOO0oOO0 = context.getApplicationContext();
        this.f10225oOOO0oOOO0 = audioSink;
        this.f10223oOO0OoOO0O = new InterfaceC4812oOooooOooo.oOooOoOooO(handler, interfaceC4812oOooooOooo);
        audioSink.mo8364O0O0oO0O0o(new oOoOoOoO());
    }

    /* renamed from: oo0Ooǵoo0Ooũǵ, reason: contains not printable characters */
    public static boolean m8464oo0Oooo0Oo(String str) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24 || !"OMX.SEC.aac.dec".equals(str) || !Constants.REFERRER_API_SAMSUNG.equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO)) {
            return false;
        }
        String str2 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    /* renamed from: oo0o0Ƕoo0o0ƙǶ, reason: contains not printable characters */
    public static boolean m8466oo0o0oo0o0() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO != 23) {
            return false;
        }
        String str = AbstractC6462OooOoOooOo.f17700oOOoooOOoo;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    /* renamed from: oo0oǷoo0oӑǷ, reason: contains not printable characters */
    private int m8467oo0ooo0o(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        int i;
        if (!"OMX.google.raw.decoder".equals(oooooooooo.f10554oOooOoOooO) || (i = AbstractC6462OooOoOooOo.f17702oOooOoOooO) >= 24 || (i == 23 && AbstractC6462OooOoOooOo.m17646o0oOOo0oOO(this.f10224oOO0oOO0))) {
            return c4857o0o0o0o0.f10921O0oOoO0oOo;
        }
        return -1;
    }

    /* renamed from: ooO0OǻooO0O९ǻ, reason: contains not printable characters */
    public static List m8468ooO0OooO0O(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0, boolean z, AudioSink audioSink) {
        oOOoooOOoo ooooooooooM8797OOoOOOoO;
        String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
        if (str == null) {
            return Oo00oOo00o.m10882O0oooO0ooo();
        }
        if (audioSink.mo8369oOooOoOooO(c4857o0o0o0o0) && (ooooooooooM8797OOoOOOoO = MediaCodecUtil.m8797OOoOOOoO()) != null) {
            return Oo00oOo00o.m10883OOOoOOOo(ooooooooooM8797OOoOOOoO);
        }
        List decoderInfos = o000oO000o.getDecoderInfos(str, z, false);
        String strM8788O0o0oO0o0o = MediaCodecUtil.m8788O0o0oO0o0o(c4857o0o0o0o0);
        return strM8788O0o0oO0o0o == null ? Oo00oOo00o.m10879O0oO0O0oO0(decoderInfos) : Oo00oOo00o.m10875O0OooO0Ooo().m10896O0o00O0o00(decoderInfos).m10896O0o00O0o00(o000oO000o.getDecoderInfos(strM8788O0o0oO0o0o, z, false)).m10898O0o0oO0o0o();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo1767O0oO0O0oO0() {
        this.f10233oOoOOoOoOO = true;
        this.f10227oOOOooOOOo = null;
        try {
            this.f10225oOOO0oOOO0.flush();
            try {
                super.mo1767O0oO0O0oO0();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo1767O0oO0O0oO0();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void mo8286O0oOOO0oOO(boolean z, boolean z2) {
        super.mo8286O0oOOO0oOO(z, z2);
        this.f10223oOO0OoOO0O.m8561O0oOoO0oOo(this.f10522oO0o0oO0o0);
        if (m8280O0OOoO0OOo().f11473oOooOoOooO) {
            this.f10225oOOO0oOOO0.enableTunnelingV21();
        } else {
            this.f10225oOOO0oOOO0.disableTunneling();
        }
        this.f10225oOOO0oOOO0.mo8363O00ooO00oo(m8283O0o00O0o00());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOoųO0oOoৈų */
    public void mo1768O0oOoO0oOo(long j, boolean z) throws Exception {
        super.mo1768O0oOoO0oOo(j, z);
        if (this.f10234oOoo0oOoo0) {
            this.f10225oOOO0oOOO0.mo8362O000oO000o();
        } else {
            this.f10225oOOO0oOOO0.flush();
        }
        this.f10230oOOooOOo = j;
        this.f10231oOo00oOo00 = true;
        this.f10232oOo0OoOo0O = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo8287O0oo0O0oo0() {
        try {
            super.mo8287O0oo0O0oo0();
        } finally {
            if (this.f10233oOoOOoOoOO) {
                this.f10233oOoOOoOoOO = false;
                this.f10225oOOO0oOOO0.reset();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oooŷO0oooـŷ */
    public void mo8288O0oooO0ooo() {
        m8487ooOOooOO();
        this.f10225oOOO0oOOO0.pause();
        super.mo8288O0oooO0ooo();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0ooŵO0ooॷŵ */
    public void mo8289O0ooO0oo() {
        super.mo8289O0ooO0oo();
        this.f10225oOOO0oOOO0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public O0O0oO0O0o mo8469Oo0o0Oo0o0(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0 c4857o0o0o0o02) {
        O0O0oO0O0o o0O0oO0O0oM8844O00ooO00oo = oooooooooo.m8844O00ooO00oo(c4857o0o0o0o0, c4857o0o0o0o02);
        int i = o0O0oO0O0oM8844O00ooO00oo.f994O000oO000o;
        if (m8467oo0ooo0o(oooooooooo, c4857o0o0o0o02) > this.f10228oOOOoOOO) {
            i |= 64;
        }
        int i2 = i;
        return new O0O0oO0O0o(oooooooooo.f10554oOooOoOooO, c4857o0o0o0o0, c4857o0o0o0o02, i2 != 0 ? 0 : o0O0oO0O0oM8844O00ooO00oo.f995oOOoooOOoo, i2);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    public C4906oo0O0oo0O0 getPlaybackParameters() {
        return this.f10225oOOO0oOOO0.getPlaybackParameters();
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    public long getPositionUs() {
        if (getState() == 2) {
            m8487ooOOooOO();
        }
        return this.f10230oOOooOOo;
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo, com.google.android.exoplayer2.C4912oo0o0oo0o0.InterfaceC4913oOooooOooo
    public void handleMessage(int i, Object obj) {
        if (i == 2) {
            this.f10225oOOO0oOOO0.setVolume(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.f10225oOOO0oOOO0.mo8368oOoOoOoO((C4810oOooOoOooO) obj);
            return;
        }
        if (i == 6) {
            this.f10225oOOO0oOOO0.mo8367oOOoooOOoo((O0ooO0oo) obj);
            return;
        }
        switch (i) {
            case 9:
                this.f10225oOOO0oOOO0.setSkipSilenceEnabled(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.f10225oOOO0oOOO0.setAudioSessionId(((Integer) obj).intValue());
                break;
            case 11:
                this.f10235oOoooOoo = (InterfaceC4918ooO0oooO0o.oOooOoOooO) obj;
                break;
            case 12:
                if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23) {
                    C4807oOooooOooo.m8489oOooOoOooO(this.f10225oOOO0oOOO0, obj);
                    break;
                }
                break;
            default:
                super.handleMessage(i, obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isEnded() {
        return super.isEnded() && this.f10225oOOO0oOOO0.isEnded();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isReady() {
        return this.f10225oOOO0oOOO0.hasPendingData() || super.isReady();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public float mo8470o00o0o00o0(float f, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0[] c4857o0o0o0o0Arr) {
        int iMax = -1;
        for (C4857o0o0o0o0 c4857o0o0o0o02 : c4857o0o0o0o0Arr) {
            int i = c4857o0o0o0o02.f10934OoO0oOoO0o;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public oOoOoOoO.oOooOoOooO mo8471o0O0oo0O0o(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, MediaCrypto mediaCrypto, float f) {
        this.f10228oOOOoOOO = m8484oo0oooo0oo(oooooooooo, c4857o0o0o0o0, m8284O0o0OO0o0O());
        this.f10226oOOOOoOOOO = m8464oo0Oooo0Oo(oooooooooo.f10554oOooOoOooO);
        MediaFormat mediaFormatM8486ooO0oooO0o = m8486ooO0oooO0o(c4857o0o0o0o0, oooooooooo.f10553oOoOoOoO, this.f10228oOOOoOOO, f);
        this.f10229oOOo0oOOo0 = (!"audio/raw".equals(oooooooooo.f10555oOooooOooo) || "audio/raw".equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) ? null : c4857o0o0o0o0;
        return oOoOoOoO.oOooOoOooO.m8860oOooOoOooO(oooooooooo, mediaFormatM8486ooO0oooO0o, c4857o0o0o0o0, mediaCrypto);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public void mo8472o0oOOo0oOO(String str, oOoOoOoO.oOooOoOooO oooooooooo, long j, long j2) {
        this.f10223oOO0OoOO0O.m8558O0o0oO0o0o(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public void mo8473o0oOo0oO(Exception exc) {
        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f10223oOO0OoOO0O.m8556O0o00O0o00(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0oo0ǅo0oo0࣪ǅ, reason: contains not printable characters */
    public void mo8474o0oo0o0oo0(String str) {
        this.f10223oOO0OoOO0O.m8559O0oO0O0oO0(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0ooOǇo0ooO݁Ǉ, reason: contains not printable characters */
    public void mo8475o0ooOo0ooO(C4857o0o0o0o0 c4857o0o0o0o0, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        C4857o0o0o0o0 c4857o0o0o0o02 = this.f10229oOOo0oOOo0;
        int[] iArr = null;
        if (c4857o0o0o0o02 != null) {
            c4857o0o0o0o0 = c4857o0o0o0o02;
        } else if (m8742o00Oo00O() != null) {
            C4857o0o0o0o0 c4857o0o0o0o0M9242OoOoOOoOoO = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/raw").m9275oo000oo000("audio/raw".equals(c4857o0o0o0o0.f10920O0oOOO0oOO) ? c4857o0o0o0o0.f10933OoO0OOoO0O : (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? AbstractC6462OooOoOooOo.m17629o00Oo00O(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).m9249OoooOOoooO(c4857o0o0o0o0.f10936OoOO0OoOO0).m9252o0000o0000(c4857o0o0o0o0.f10939OoOoOoOo).m9245Ooo0OOoo0O(mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT)).m9268o0Oo0o0Oo0(mediaFormat.getInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE)).m9242OoOoOOoOoO();
            if (this.f10226oOOOOoOOOO && c4857o0o0o0o0M9242OoOoOOoOoO.f10935OoO0OoO0 == 6 && (i = c4857o0o0o0o0.f10935OoO0OoO0) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < c4857o0o0o0o0.f10935OoO0OoO0; i2++) {
                    iArr[i2] = i2;
                }
            }
            c4857o0o0o0o0 = c4857o0o0o0o0M9242OoOoOOoOoO;
        }
        try {
            this.f10225oOOO0oOOO0.mo8366O0Oo0O0Oo0(c4857o0o0o0o0, 0, iArr);
        } catch (AudioSink.ConfigurationException e) {
            throw m8278O00ooO00oo(e, e.format, 5001);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: o0ooǆo0ooӗǆ, reason: contains not printable characters */
    public O0O0oO0O0o mo8476o0ooo0oo(C4856o0o0Oo0o0O c4856o0o0Oo0o0O) throws Exception {
        this.f10227oOOOooOOOo = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(c4856o0o0Oo0o0O.f10875oOooooOooo);
        O0O0oO0O0o o0O0oO0O0oMo8476o0ooo0oo = super.mo8476o0ooo0oo(c4856o0o0Oo0o0O);
        this.f10223oOO0OoOO0O.m8562O0oo0O0oo0(this.f10227oOOOooOOOo, o0O0oO0O0oMo8476o0ooo0oo);
        return o0O0oO0O0oMo8476o0ooo0oo;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO00OǍoO00O߾Ǎ, reason: contains not printable characters */
    public void mo8477oO00OoO00O() {
        super.mo8477oO00OoO00O();
        this.f10225oOOO0oOOO0.handleDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO0O0ǊoO0O0ѰǊ, reason: contains not printable characters */
    public void mo8478oO0O0oO0O0(long j) {
        this.f10225oOOO0oOOO0.setOutputStreamOffsetUs(j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO0OOǎoO0OOĚǎ, reason: contains not printable characters */
    public void mo8479oO0OOoO0OO(DecoderInputBuffer decoderInputBuffer) {
        if (!this.f10231oOo00oOo00 || decoderInputBuffer.m812O00ooO00oo()) {
            return;
        }
        if (Math.abs(decoderInputBuffer.f10335O0OOoO0OOo - this.f10230oOOooOOo) > 500000) {
            this.f10230oOOooOOo = decoderInputBuffer.f10335O0OOoO0OOo;
        }
        this.f10231oOo00oOo00 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oO0ooǗoO0ooԍǗ, reason: contains not printable characters */
    public void mo8480oO0oooO0oo() throws ExoPlaybackException {
        try {
            this.f10225oOOO0oOOO0.playToEndOfStream();
        } catch (AudioSink.WriteException e) {
            throw m8279O0O0oO0O0o(e, e.format, e.isRecoverable, 5002);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oOoo0ǬoOoo0ŒǬ, reason: contains not printable characters */
    public boolean mo8481oOoo0oOoo0(C4857o0o0o0o0 c4857o0o0o0o0) {
        return this.f10225oOOO0oOOO0.mo8369oOooOoOooO(c4857o0o0o0o0);
    }

    @Override // p232o0ooo0oo.InterfaceC6448O0oooO0ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo8318oOooooOooo(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        this.f10225oOOO0oOOO0.mo8370oOooooOooo(c4906oo0O0oo0O0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oOooǭoOooୢǭ, reason: contains not printable characters */
    public int mo8482oOoooOoo(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0) {
        boolean z;
        if (!OOo0OOo0.m17428O0OOoO0OOo(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            return InterfaceC4922ooOo0ooOo0.create(0);
        }
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 ? 32 : 0;
        boolean z2 = true;
        boolean z3 = c4857o0o0o0o0.f10941Ooo0OOoo0O != 0;
        boolean zM8724oo00oo00 = MediaCodecRenderer.m8724oo00oo00(c4857o0o0o0o0);
        int i2 = 8;
        if (zM8724oo00oo00 && this.f10225oOOO0oOOO0.mo8369oOooOoOooO(c4857o0o0o0o0) && (!z3 || MediaCodecUtil.m8797OOoOOOoO() != null)) {
            return InterfaceC4922ooOo0ooOo0.create(4, 8, i);
        }
        if ("audio/raw".equals(c4857o0o0o0o0.f10920O0oOOO0oOO) && !this.f10225oOOO0oOOO0.mo8369oOooOoOooO(c4857o0o0o0o0)) {
            return InterfaceC4922ooOo0ooOo0.create(1);
        }
        if (!this.f10225oOOO0oOOO0.mo8369oOooOoOooO(AbstractC6462OooOoOooOo.m17627o00OOo00OO(2, c4857o0o0o0o0.f10935OoO0OoO0, c4857o0o0o0o0.f10934OoO0oOoO0o))) {
            return InterfaceC4922ooOo0ooOo0.create(1);
        }
        List listM8468ooO0OooO0O = m8468ooO0OooO0O(o000oO000o, c4857o0o0o0o0, false, this.f10225oOOO0oOOO0);
        if (listM8468ooO0OooO0O.isEmpty()) {
            return InterfaceC4922ooOo0ooOo0.create(1);
        }
        if (!zM8724oo00oo00) {
            return InterfaceC4922ooOo0ooOo0.create(2);
        }
        oOOoooOOoo oooooooooo = (oOOoooOOoo) listM8468ooO0OooO0O.get(0);
        boolean zM8850O0oOOO0oOO = oooooooooo.m8850O0oOOO0oOO(c4857o0o0o0o0);
        if (zM8850O0oOOO0oOO) {
            z = true;
            z2 = zM8850O0oOOO0oOO;
        } else {
            for (int i3 = 1; i3 < listM8468ooO0OooO0O.size(); i3++) {
                oOOoooOOoo oooooooooo2 = (oOOoooOOoo) listM8468ooO0OooO0O.get(i3);
                if (oooooooooo2.m8850O0oOOO0oOO(c4857o0o0o0o0)) {
                    z = false;
                    oooooooooo = oooooooooo2;
                    break;
                }
            }
            z = true;
            z2 = zM8850O0oOOO0oOO;
        }
        int i4 = z2 ? 4 : 3;
        if (z2 && oooooooooo.m8853O0ooO0oo(c4857o0o0o0o0)) {
            i2 = 16;
        }
        return InterfaceC4922ooOo0ooOo0.create(i4, i2, i, oooooooooo.f10548O0OOoO0OOo ? 64 : 0, z ? 128 : 0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public List mo8483oo000oo000(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0, boolean z) {
        return MediaCodecUtil.m8796OOo0OOo0(m8468ooO0OooO0O(o000oO000o, c4857o0o0o0o0, z, this.f10225oOOO0oOOO0), c4857o0o0o0o0);
    }

    /* renamed from: oo0ooǸoo0ooໆǸ, reason: contains not printable characters */
    public int m8484oo0oooo0oo(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0[] c4857o0o0o0o0Arr) {
        int iM8467oo0ooo0o = m8467oo0ooo0o(oooooooooo, c4857o0o0o0o0);
        if (c4857o0o0o0o0Arr.length == 1) {
            return iM8467oo0ooo0o;
        }
        for (C4857o0o0o0o0 c4857o0o0o0o02 : c4857o0o0o0o0Arr) {
            if (oooooooooo.m8844O00ooO00oo(c4857o0o0o0o0, c4857o0o0o0o02).f995oOOoooOOoo != 0) {
                iM8467oo0ooo0o = Math.max(iM8467oo0ooo0o, m8467oo0ooo0o(oooooooooo, c4857o0o0o0o02));
            }
        }
        return iM8467oo0ooo0o;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: ooO00ǒooO00Οǒ, reason: contains not printable characters */
    public boolean mo8485ooO00ooO00(long j, long j2, com.google.android.exoplayer2.mediacodec.oOoOoOoO oooooooo, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C4857o0o0o0o0 c4857o0o0o0o0) throws ExoPlaybackException {
        AbstractC6466oOooOoOooO.m17693O000oO000o(byteBuffer);
        if (this.f10229oOOo0oOOo0 != null && (i2 & 2) != 0) {
            ((com.google.android.exoplayer2.mediacodec.oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo)).releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            if (oooooooo != null) {
                oooooooo.releaseOutputBuffer(i, false);
            }
            this.f10522oO0o0oO0o0.f981O00ooO00oo += i3;
            this.f10225oOOO0oOOO0.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.f10225oOOO0oOOO0.handleBuffer(byteBuffer, j3, i3)) {
                return false;
            }
            if (oooooooo != null) {
                oooooooo.releaseOutputBuffer(i, false);
            }
            this.f10522oO0o0oO0o0.f980O000oO000o += i3;
            return true;
        } catch (AudioSink.InitializationException e) {
            throw m8279O0O0oO0O0o(e, this.f10227oOOOooOOOo, e.isRecoverable, 5001);
        } catch (AudioSink.WriteException e2) {
            throw m8279O0O0oO0O0o(e2, c4857o0o0o0o0, e2.isRecoverable, 5002);
        }
    }

    /* renamed from: ooO0oǼooO0oοǼ, reason: contains not printable characters */
    public MediaFormat m8486ooO0oooO0o(C4857o0o0o0o0 c4857o0o0o0o0, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, c4857o0o0o0o0.f10935OoO0OoO0);
        mediaFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_SAMPLE_RATE, c4857o0o0o0o0.f10934OoO0oOoO0o);
        OOOoOOOo.m17420O000oO000o(mediaFormat, c4857o0o0o0o0.f10922O0oo0O0oo0);
        OOOoOOOo.m17421oOOoooOOoo(mediaFormat, "max-input-size", i);
        int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i2 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f != -1.0f && !m8466oo0o0oo0o0()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && MimeTypes.AUDIO_AC4.equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24 && this.f10225oOOO0oOOO0.mo8365O0OOoO0OOo(AbstractC6462OooOoOooOo.m17627o00OOo00OO(4, c4857o0o0o0o0.f10935OoO0OoO0, c4857o0o0o0o0.f10934OoO0oOoO0o)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    /* renamed from: ooOOȀooOOǖȀ, reason: contains not printable characters */
    public final void m8487ooOOooOO() {
        long currentPositionUs = this.f10225oOOO0oOOO0.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.f10232oOo0OoOo0O) {
                currentPositionUs = Math.max(this.f10230oOOooOOo, currentPositionUs);
            }
            this.f10230oOOooOOo = currentPositionUs;
            this.f10232oOo0OoOo0O = false;
        }
    }

    /* renamed from: ooOo0ǾooOo0পǾ, reason: contains not printable characters */
    public void m8488ooOo0ooOo0() {
        this.f10232oOo0OoOo0O = true;
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo, com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public InterfaceC6448O0oooO0ooo getMediaClock() {
        return this;
    }
}
