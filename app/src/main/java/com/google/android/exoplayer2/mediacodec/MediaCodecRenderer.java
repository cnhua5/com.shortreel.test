package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.media3.common.PlaybackException;
import com.adjust.sdk.Constants;
import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.O0OOoO0OOo;
import com.google.android.exoplayer2.O0o00O0o00;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import com.thinkup.core.common.n.mo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p039O0ooOO0ooO.InterfaceC0972oOooooOooo;
import p039O0ooOO0ooO.O000oO000o;
import p041O0oooO0ooo.O0ooO0oo;
import p061OO0oOO0o.O0O0oO0O0o;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6449OOoOOOoO;
import p232o0ooo0oo.AbstractC6460Ooo0OOoo0O;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6458OoOooOoOoo;

/* loaded from: classes4.dex */
public abstract class MediaCodecRenderer extends O0OOoO0OOo {

    /* renamed from: oOO00ǚoOO00ྰǚ, reason: contains not printable characters */
    public static final byte[] f10460oOO00oOO00 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final oOoOoOoO.InterfaceC4829oOooooOooo f10461O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean f10462O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final O000oO000o f10463O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final float f10464OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final DecoderInputBuffer f10465OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final DecoderInputBuffer f10466OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final DecoderInputBuffer f10467Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final O0O0oO0O0o f10468Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final ArrayList f10469Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final MediaCodec.BufferInfo f10470Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final ArrayDeque f10471Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public DrmSession f10472OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public C4857o0o0o0o0 f10473OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public C4857o0o0o0o0 f10474OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public DrmSession f10475OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public boolean f10476OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public long f10477OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public MediaCrypto f10478OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public float f10479Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public float f10480Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public oOoOoOoO f10481Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public C4857o0o0o0o0 f10482OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public MediaFormat f10483Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public ArrayDeque f10484OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public float f10485OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public boolean f10486OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public DecoderInitializationException f10487o0000o0000;

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public int f10488o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public boolean f10489o000oo000o;

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public oOOoooOOoo f10490o000o000;

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public boolean f10491o00O0o00O0;

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public boolean f10492o00OOo00OO;

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public boolean f10493o00Ooo00Oo;

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public boolean f10494o00Oo00O;

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public boolean f10495o00o0o00o0;

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public boolean f10496o00ooo00oo;

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public boolean f10497o0O0Oo0O0O;

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public boolean f10498o0O0oo0O0o;

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public p061OO0oOO0o.O0OOoO0OOo f10499o0OO0o0OO0;

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public int f10500o0OOOo0OOO;

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public int f10501o0OOoo0OOo;

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public long f10502o0OOo0OO;

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public ByteBuffer f10503o0Oo0o0Oo0;

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public boolean f10504o0OoOo0OoO;

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public boolean f10505o0Oooo0Ooo;

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public boolean f10506o0Ooo0Oo;

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public boolean f10507o0o00o0o00;

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public boolean f10508o0o0Oo0o0O;

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public boolean f10509o0o0o0o0;

    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    public int f10510o0oO0o0oO0;

    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public int f10511o0oOOo0oOO;

    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public int f10512o0oOo0oO;

    /* renamed from: o0oo0ǅo0oo0࣪ǅ, reason: contains not printable characters */
    public boolean f10513o0oo0o0oo0;

    /* renamed from: o0ooOǇo0ooO݁Ǉ, reason: contains not printable characters */
    public boolean f10514o0ooOo0ooO;

    /* renamed from: o0ooǆo0ooӗǆ, reason: contains not printable characters */
    public boolean f10515o0ooo0oo;

    /* renamed from: oO000ǋoO000ٷǋ, reason: contains not printable characters */
    public long f10516oO000oO000;

    /* renamed from: oO00OǍoO00O߾Ǎ, reason: contains not printable characters */
    public boolean f10517oO00OoO00O;

    /* renamed from: oO00oǏoO00oӊǏ, reason: contains not printable characters */
    public boolean f10518oO00ooO00o;

    /* renamed from: oO0O0ǊoO0O0ѰǊ, reason: contains not printable characters */
    public long f10519oO0O0oO0O0;

    /* renamed from: oO0OOǎoO0OOĚǎ, reason: contains not printable characters */
    public boolean f10520oO0OOoO0OO;

    /* renamed from: oO0OoǓoO0Oo̯Ǔ, reason: contains not printable characters */
    public ExoPlaybackException f10521oO0OooO0Oo;

    /* renamed from: oO0o0ǔoO0o0Цǔ, reason: contains not printable characters */
    public O000oO000o f10522oO0o0oO0o0;

    /* renamed from: oO0oOǖoO0oOฒǖ, reason: contains not printable characters */
    public long f10523oO0oOoO0oO;

    /* renamed from: oO0ooǗoO0ooԍǗ, reason: contains not printable characters */
    public boolean f10524oO0oooO0oo;

    /* renamed from: oO0oǕoO0oՏǕ, reason: contains not printable characters */
    public C4825oOooooOooo f10525oO0ooO0o;

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public boolean f10526oo000oo000;

    /* renamed from: ooO00ǒooO00Οǒ, reason: contains not printable characters */
    public boolean f10527ooO00ooO00;

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m8779oOooOoOooO(oOoOoOoO.oOooOoOooO oooooooooo, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
            LogSessionId logSessionIdM453oOooOoOooO = c0933o0oO0o0oO0.m453oOooOoOooO();
            if (logSessionIdM453oOooOoOooO.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            oooooooooo.f10561oOooooOooo.setString("log-session-id", logSessionIdM453oOooOoOooO.getStringId());
        }
    }

    /* renamed from: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4825oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final C4825oOooooOooo f10528O000oO000o = new C4825oOooooOooo(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final C6458OoOooOoOoo f10529oOOoooOOoo = new C6458OoOooOoOoo();

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f10530oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f10531oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f10532oOooooOooo;

        public C4825oOooooOooo(long j, long j2, long j3) {
            this.f10531oOooOoOooO = j;
            this.f10532oOooooOooo = j2;
            this.f10530oOoOoOoO = j3;
        }
    }

    public MediaCodecRenderer(int i, oOoOoOoO.InterfaceC4829oOooooOooo interfaceC4829oOooooOooo, O000oO000o o000oO000o, boolean z, float f) {
        super(i);
        this.f10461O0oo0O0oo0 = interfaceC4829oOooooOooo;
        this.f10463O0ooO0oo = (O000oO000o) AbstractC6466oOooOoOooO.m17693O000oO000o(o000oO000o);
        this.f10462O0oooO0ooo = z;
        this.f10464OOOoOOOo = f;
        this.f10465OOo0OOo0 = DecoderInputBuffer.m8566O0oOoO0oOo();
        this.f10466OOoOOOoO = new DecoderInputBuffer(0);
        this.f10467Oo00oOo00o = new DecoderInputBuffer(2);
        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o();
        this.f10468Oo0OOOo0OO = o0O0oO0O0o;
        this.f10469Oo0OoOo0Oo = new ArrayList();
        this.f10470Oo0o0Oo0o0 = new MediaCodec.BufferInfo();
        this.f10479Ooo00Ooo00 = 1.0f;
        this.f10480Ooo0OOoo0O = 1.0f;
        this.f10477OoOooOoOoo = -9223372036854775807L;
        this.f10471Oo0oOOo0oO = new ArrayDeque();
        m8764oOOOOoOOOO(C4825oOooooOooo.f10528O000oO000o);
        o0O0oO0O0o.m8568O0o0oO0o0o(0);
        o0O0oO0O0o.f10333O00ooO00oo.order(ByteOrder.nativeOrder());
        this.f10485OooooOoooo = -1.0f;
        this.f10488o000Oo000O = 0;
        this.f10510o0oO0o0oO0 = 0;
        this.f10500o0OOOo0OOO = -1;
        this.f10501o0OOoo0OOo = -1;
        this.f10502o0OOo0OO = -9223372036854775807L;
        this.f10519oO0O0oO0O0 = -9223372036854775807L;
        this.f10516oO000oO000 = -9223372036854775807L;
        this.f10523oO0oOoO0oO = -9223372036854775807L;
        this.f10512o0oOo0oO = 0;
        this.f10511o0oOOo0oOO = 0;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static boolean m8713OoO0OOoO0O(String str) {
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i > 19) {
            return false;
        }
        String str2 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static boolean m8714OoO0oOoO0o(String str) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !Constants.REFERRER_API_SAMSUNG.equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO)) {
            return false;
        }
        String str2 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static boolean m8715OoO0OoO0(String str, C4857o0o0o0o0 c4857o0o0o0o0) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 && c4857o0o0o0o0.f10922O0oo0O0oo0.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static boolean m8716OoOO0OoOO0(String str) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public static boolean m8717OoOoOOoOoO(String str) {
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i < 18) {
            return true;
        }
        if (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) {
            return true;
        }
        if (i == 19 && AbstractC6462OooOoOooOo.f17700oOOoooOOoo.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static boolean m8718OoOooOoOoo(String str, C4857o0o0o0o0 c4857o0o0o0o0) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO <= 18 && c4857o0o0o0o0.f10935OoO0OoO0 == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public static boolean m8719OoOoOoOo(oOOoooOOoo oooooooooo) {
        String str = oooooooooo.f10554oOooOoOooO;
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) {
            return true;
        }
        if (i > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(AbstractC6462OooOoOooOo.f17701oOoOoOoO) && "AFTS".equals(AbstractC6462OooOoOooOo.f17700oOOoooOOoo) && oooooooooo.f10547O0O0oO0O0o;
        }
        return true;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static boolean m8720Ooo00Ooo00(String str) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public static boolean m8721o0Oooo0Ooo(IllegalStateException illegalStateException) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 && m8722o0o00o0o00(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    public static boolean m8722o0o00o0o00(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public static boolean m8723o0o0o0o0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* renamed from: oo00Ǯoo00ൾǮ, reason: contains not printable characters */
    public static boolean m8724oo00oo00(C4857o0o0o0o0 c4857o0o0o0o0) {
        int i = c4857o0o0o0o0.f10941Ooo0OOoo0O;
        return i == 0 || i == 2;
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oO0űO0oO0ƙű */
    public void mo1767O0oO0O0oO0() throws MediaCryptoException {
        this.f10474OoO0OoO0 = null;
        m8764oOOOOoOOOO(C4825oOooooOooo.f10528O000oO000o);
        this.f10471Oo0oOOo0oO.clear();
        m8737o000oo000o();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public void mo8286O0oOOO0oOO(boolean z, boolean z2) {
        this.f10522oO0o0oO0o0 = new O000oO000o();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oOoųO0oOoৈų */
    public void mo1768O0oOoO0oOo(long j, boolean z) throws Exception {
        this.f10517oO00OoO00O = false;
        this.f10520oO0OOoO0OO = false;
        this.f10527ooO00ooO00 = false;
        if (this.f10505o0Oooo0Ooo) {
            this.f10468Oo0OOOo0OO.mo821oOooooOooo();
            this.f10467Oo00oOo00o.mo821oOooooOooo();
            this.f10507o0o00o0o00 = false;
        } else {
            m8736o000Oo000O();
        }
        if (this.f10525oO0ooO0o.f10529oOOoooOOoo.m17567O0o0OO0o0O() > 0) {
            this.f10518oO00ooO00o = true;
        }
        this.f10525oO0ooO0o.f10529oOOoooOOoo.m17569oOoOoOoO();
        this.f10471Oo0oOOo0oO.clear();
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public void mo8287O0oo0O0oo0() {
        try {
            m8729Ooo0oOoo0o();
            m8758oO0oOoO0oO();
        } finally {
            m8768oOOooOOo(null);
        }
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0oooŷO0oooـŷ */
    public void mo8288O0oooO0ooo() {
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: O0ooŵO0ooॷŵ */
    public void mo8289O0ooO0oo() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // com.google.android.exoplayer2.O0OOoO0OOo
    /* renamed from: OOOoźOOOoօź */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1769OOOoOOOo(com.google.android.exoplayer2.C4857o0o0o0o0[] r13, long r14, long r16) {
        /*
            r12 = this;
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ r13 = r12.f10525oO0ooO0o
            long r0 = r13.f10530oOoOoOoO
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ r4 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.m8764oOOOOoOOOO(r4)
            return
        L1e:
            java.util.ArrayDeque r13 = r12.f10471Oo0oOOo0oO
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L52
            long r0 = r12.f10519oO0O0oO0O0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L36
            long r4 = r12.f10523oO0oOoO0oO
            int r13 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r13 == 0) goto L52
            int r13 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r13 < 0) goto L52
        L36:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ r5 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.m8764oOOOOoOOOO(r5)
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ r13 = r12.f10525oO0ooO0o
            long r13 = r13.f10530oOoOoOoO
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.mo8477oO00OoO00O()
        L51:
            return
        L52:
            java.util.ArrayDeque r13 = r12.f10471Oo0oOOo0oO
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ r5 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$oOoooĚoOoooюĚ
            long r6 = r12.f10519oO0O0oO0O0
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.mo1769OOOoOOOo(com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ[], long, long):void");
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m8725Oo0OOOo0OO() throws Exception {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f10517oO00OoO00O);
        C4856o0o0Oo0o0O c4856o0o0Oo0o0OM8281O0Oo0O0Oo0 = m8281O0Oo0O0Oo0();
        this.f10467Oo00oOo00o.mo821oOooooOooo();
        do {
            this.f10467Oo00oOo00o.mo821oOooooOooo();
            int iM8290OOo0OOo0 = m8290OOo0OOo0(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0, this.f10467Oo00oOo00o, 0);
            if (iM8290OOo0OOo0 == -5) {
                mo8476o0ooo0oo(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0);
                return;
            }
            if (iM8290OOo0OOo0 != -4) {
                if (iM8290OOo0OOo0 != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f10467Oo00oOo00o.m813O0O0oO0O0o()) {
                    this.f10517oO00OoO00O = true;
                    return;
                }
                if (this.f10518oO00ooO00o) {
                    C4857o0o0o0o0 c4857o0o0o0o0 = (C4857o0o0o0o0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10474OoO0OoO0);
                    this.f10473OoO0oOoO0o = c4857o0o0o0o0;
                    mo8475o0ooOo0ooO(c4857o0o0o0o0, null);
                    this.f10518oO00ooO00o = false;
                }
                this.f10467Oo00oOo00o.m8569O0oO0O0oO0();
            }
        } while (this.f10468Oo0OOOo0OO.m1285O0ooO0oo(this.f10467Oo00oOo00o));
        this.f10507o0o00o0o00 = true;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final boolean m8726Oo0OoOo0Oo(long j, long j2) throws Exception {
        boolean z;
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f10520oO0OOoO0OO);
        if (this.f10468Oo0OOOo0OO.m1289Oo00oOo00o()) {
            O0O0oO0O0o o0O0oO0O0o = this.f10468Oo0OOOo0OO;
            z = false;
            if (!mo8485ooO00ooO00(j, j2, null, o0O0oO0O0o.f10333O00ooO00oo, this.f10501o0OOoo0OOo, 0, o0O0oO0O0o.m1288OOoOOOoO(), this.f10468Oo0OOOo0OO.m1286OOOoOOOo(), this.f10468Oo0OOOo0OO.m812O00ooO00oo(), this.f10468Oo0OOOo0OO.m813O0O0oO0O0o(), this.f10473OoO0oOoO0o)) {
                return false;
            }
            mo8754oO000oO000(this.f10468Oo0OOOo0OO.m1287OOo0OOo0());
            this.f10468Oo0OOOo0OO.mo821oOooooOooo();
        } else {
            z = false;
        }
        if (this.f10517oO00OoO00O) {
            this.f10520oO0OOoO0OO = true;
            return z;
        }
        if (this.f10507o0o00o0o00) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10468Oo0OOOo0OO.m1285O0ooO0oo(this.f10467Oo00oOo00o));
            this.f10507o0o00o0o00 = z;
        }
        if (this.f10509o0o0o0o0) {
            if (this.f10468Oo0OOOo0OO.m1289Oo00oOo00o()) {
                return true;
            }
            m8729Ooo0oOoo0o();
            this.f10509o0o0o0o0 = z;
            m8752o0o0Oo0o0O();
            if (!this.f10505o0Oooo0Ooo) {
                return z;
            }
        }
        m8725Oo0OOOo0OO();
        if (this.f10468Oo0OOOo0OO.m1289Oo00oOo00o()) {
            this.f10468Oo0OOOo0OO.m8569O0oO0O0oO0();
        }
        if (this.f10468Oo0OOOo0OO.m1289Oo00oOo00o() || this.f10517oO00OoO00O || this.f10509o0o0o0o0) {
            return true;
        }
        return z;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public abstract p039O0ooOO0ooO.O0O0oO0O0o mo8469Oo0o0Oo0o0(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0 c4857o0o0o0o02);

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final int m8727Oo0oOOo0oO(String str) {
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = AbstractC6462OooOoOooOo.f17700oOOoooOOoo;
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
        String str3 = AbstractC6462OooOoOooOo.f17703oOooooOooo;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public MediaCodecDecoderException mo8728Ooo0OOoo0O(Throwable th, oOOoooOOoo oooooooooo) {
        return new MediaCodecDecoderException(th, oooooooooo);
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final void m8729Ooo0oOoo0o() {
        this.f10509o0o0o0o0 = false;
        this.f10468Oo0OOOo0OO.mo821oOooooOooo();
        this.f10467Oo00oOo00o.mo821oOooooOooo();
        this.f10507o0o00o0o00 = false;
        this.f10505o0Oooo0Ooo = false;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final boolean m8730OooOoOooOo() {
        if (this.f10513o0oo0o0oo0) {
            this.f10512o0oOo0oO = 1;
            if (this.f10491o00O0o00O0 || this.f10492o00OOo00OO) {
                this.f10511o0oOOo0oOO = 3;
                return false;
            }
            this.f10511o0oOOo0oOO = 1;
        }
        return true;
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void m8731Oooo0Oooo0() throws Exception {
        if (!this.f10513o0oo0o0oo0) {
            m8759oO0ooO0o();
        } else {
            this.f10512o0oOo0oO = 1;
            this.f10511o0oOOo0oOO = 3;
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final boolean m8732OoooOOoooO(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, DrmSession drmSession, DrmSession drmSession2) {
        O0ooO0oo o0ooO0ooM8744o0O0Oo0O0O;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 == null || drmSession == null || !drmSession2.getSchemeUuid().equals(drmSession.getSchemeUuid()) || AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23) {
            return true;
        }
        UUID uuid = O0o00O0o00.f9953O000oO000o;
        if (uuid.equals(drmSession.getSchemeUuid()) || uuid.equals(drmSession2.getSchemeUuid()) || (o0ooO0ooM8744o0O0Oo0O0O = m8744o0O0Oo0O0O(drmSession2)) == null) {
            return true;
        }
        return !oooooooooo.f10547O0O0oO0O0o && (o0ooO0ooM8744o0O0Oo0O0O.f1112oOoOoOoO ? false : drmSession2.requiresSecureDecoder(c4857o0o0o0o0.f10920O0oOOO0oOO));
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final boolean m8733OooooOoooo(long j, long j2) throws Exception {
        boolean z;
        boolean zMo8485ooO00ooO00;
        int iDequeueOutputBufferIndex;
        if (!m8747o0OOoo0OOo()) {
            if (this.f10493o00Ooo00Oo && this.f10515o0ooo0oo) {
                try {
                    iDequeueOutputBufferIndex = this.f10481Ooo0oOoo0o.dequeueOutputBufferIndex(this.f10470Oo0o0Oo0o0);
                } catch (IllegalStateException unused) {
                    m8755oO00ooO00o();
                    if (this.f10520oO0OOoO0OO) {
                        m8758oO0oOoO0oO();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBufferIndex = this.f10481Ooo0oOoo0o.dequeueOutputBufferIndex(this.f10470Oo0o0Oo0o0);
            }
            if (iDequeueOutputBufferIndex < 0) {
                if (iDequeueOutputBufferIndex == -2) {
                    m8756oO0OooO0Oo();
                    return true;
                }
                if (this.f10498o0O0oo0O0o && (this.f10517oO00OoO00O || this.f10512o0oOo0oO == 2)) {
                    m8755oO00ooO00o();
                }
                return false;
            }
            if (this.f10497o0O0Oo0O0O) {
                this.f10497o0O0Oo0O0O = false;
                this.f10481Ooo0oOoo0o.releaseOutputBuffer(iDequeueOutputBufferIndex, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f10470Oo0o0Oo0o0;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m8755oO00ooO00o();
                return false;
            }
            this.f10501o0OOoo0OOo = iDequeueOutputBufferIndex;
            ByteBuffer outputBuffer = this.f10481Ooo0oOoo0o.getOutputBuffer(iDequeueOutputBufferIndex);
            this.f10503o0Oo0o0Oo0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.f10470Oo0o0Oo0o0.offset);
                ByteBuffer byteBuffer = this.f10503o0Oo0o0Oo0;
                MediaCodec.BufferInfo bufferInfo2 = this.f10470Oo0o0Oo0o0;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f10495o00o0o00o0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f10470Oo0o0Oo0o0;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j3 = this.f10519oO0O0oO0O0;
                    if (j3 != -9223372036854775807L) {
                        bufferInfo3.presentationTimeUs = j3;
                    }
                }
            }
            this.f10506o0Ooo0Oo = m8750o0OoOo0OoO(this.f10470Oo0o0Oo0o0.presentationTimeUs);
            long j4 = this.f10516oO000oO000;
            long j5 = this.f10470Oo0o0Oo0o0.presentationTimeUs;
            this.f10504o0OoOo0OoO = j4 == j5;
            m8774oo0O0oo0O0(j5);
        }
        if (this.f10493o00Ooo00Oo && this.f10515o0ooo0oo) {
            try {
                oOoOoOoO oooooooo = this.f10481Ooo0oOoo0o;
                ByteBuffer byteBuffer2 = this.f10503o0Oo0o0Oo0;
                int i = this.f10501o0OOoo0OOo;
                MediaCodec.BufferInfo bufferInfo4 = this.f10470Oo0o0Oo0o0;
                z = false;
                try {
                    zMo8485ooO00ooO00 = mo8485ooO00ooO00(j, j2, oooooooo, byteBuffer2, i, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f10506o0Ooo0Oo, this.f10504o0OoOo0OoO, this.f10473OoO0oOoO0o);
                } catch (IllegalStateException unused2) {
                    m8755oO00ooO00o();
                    if (this.f10520oO0OOoO0OO) {
                        m8758oO0oOoO0oO();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        } else {
            z = false;
            oOoOoOoO oooooooo2 = this.f10481Ooo0oOoo0o;
            ByteBuffer byteBuffer3 = this.f10503o0Oo0o0Oo0;
            int i2 = this.f10501o0OOoo0OOo;
            MediaCodec.BufferInfo bufferInfo5 = this.f10470Oo0o0Oo0o0;
            zMo8485ooO00ooO00 = mo8485ooO00ooO00(j, j2, oooooooo2, byteBuffer3, i2, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f10506o0Ooo0Oo, this.f10504o0OoOo0OoO, this.f10473OoO0oOoO0o);
        }
        if (zMo8485ooO00ooO00) {
            mo8754oO000oO000(this.f10470Oo0o0Oo0o0.presentationTimeUs);
            boolean z2 = (this.f10470Oo0o0Oo0o0.flags & 4) != 0 ? true : z;
            m8763oOOO0oOOO0();
            if (!z2) {
                return true;
            }
            m8755oO00ooO00o();
        }
        return z;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final boolean m8734OoooOooo() throws ExoPlaybackException, MediaCryptoException {
        if (this.f10513o0oo0o0oo0) {
            this.f10512o0oOo0oO = 1;
            if (this.f10491o00O0o00O0 || this.f10492o00OOo00OO) {
                this.f10511o0oOOo0oOO = 3;
                return false;
            }
            this.f10511o0oOOo0oOO = 2;
        } else {
            m8773oo00ooo00o();
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isEnded() {
        return this.f10520oO0OOoO0OO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public boolean isReady() {
        if (this.f10474OoO0OoO0 == null) {
            return false;
        }
        if (m8285O0o0oO0o0o() || m8747o0OOoo0OOo()) {
            return true;
        }
        return this.f10502o0OOo0OO != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f10502o0OOo0OO;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final boolean m8735o0000o0000() throws Exception {
        int i;
        if (this.f10481Ooo0oOoo0o == null || (i = this.f10512o0oOo0oO) == 2 || this.f10517oO00OoO00O) {
            return false;
        }
        if (i == 0 && m8771oOoOOoOoOO()) {
            m8731Oooo0Oooo0();
        }
        if (this.f10500o0OOOo0OOO < 0) {
            int iDequeueInputBufferIndex = this.f10481Ooo0oOoo0o.dequeueInputBufferIndex();
            this.f10500o0OOOo0OOO = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            this.f10466OOoOOOoO.f10333O00ooO00oo = this.f10481Ooo0oOoo0o.getInputBuffer(iDequeueInputBufferIndex);
            this.f10466OOoOOOoO.mo821oOooooOooo();
        }
        if (this.f10512o0oOo0oO == 1) {
            if (!this.f10498o0O0oo0O0o) {
                this.f10515o0ooo0oo = true;
                this.f10481Ooo0oOoo0o.queueInputBuffer(this.f10500o0OOOo0OOO, 0, 0, 0L, 4);
                m8761oOO0OoOO0O();
            }
            this.f10512o0oOo0oO = 2;
            return false;
        }
        if (this.f10526oo000oo000) {
            this.f10526oo000oo000 = false;
            ByteBuffer byteBuffer = this.f10466OOoOOOoO.f10333O00ooO00oo;
            byte[] bArr = f10460oOO00oOO00;
            byteBuffer.put(bArr);
            this.f10481Ooo0oOoo0o.queueInputBuffer(this.f10500o0OOOo0OOO, 0, bArr.length, 0L, 0);
            m8761oOO0OoOO0O();
            this.f10513o0oo0o0oo0 = true;
            return true;
        }
        if (this.f10510o0oO0o0oO0 == 1) {
            for (int i2 = 0; i2 < this.f10482OooOoOooOo.f10922O0oo0O0oo0.size(); i2++) {
                this.f10466OOoOOOoO.f10333O00ooO00oo.put((byte[]) this.f10482OooOoOooOo.f10922O0oo0O0oo0.get(i2));
            }
            this.f10510o0oO0o0oO0 = 2;
        }
        int iPosition = this.f10466OOoOOOoO.f10333O00ooO00oo.position();
        C4856o0o0Oo0o0O c4856o0o0Oo0o0OM8281O0Oo0O0Oo0 = m8281O0Oo0O0Oo0();
        try {
            int iM8290OOo0OOo0 = m8290OOo0OOo0(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0, this.f10466OOoOOOoO, 0);
            if (hasReadStreamToEnd() || this.f10466OOoOOOoO.m816O0OooO0Ooo()) {
                this.f10516oO000oO000 = this.f10519oO0O0oO0O0;
            }
            if (iM8290OOo0OOo0 == -3) {
                return false;
            }
            if (iM8290OOo0OOo0 == -5) {
                if (this.f10510o0oO0o0oO0 == 2) {
                    this.f10466OOoOOOoO.mo821oOooooOooo();
                    this.f10510o0oO0o0oO0 = 1;
                }
                mo8476o0ooo0oo(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0);
                return true;
            }
            if (this.f10466OOoOOOoO.m813O0O0oO0O0o()) {
                if (this.f10510o0oO0o0oO0 == 2) {
                    this.f10466OOoOOOoO.mo821oOooooOooo();
                    this.f10510o0oO0o0oO0 = 1;
                }
                this.f10517oO00OoO00O = true;
                if (!this.f10513o0oo0o0oo0) {
                    m8755oO00ooO00o();
                    return false;
                }
                try {
                    if (!this.f10498o0O0oo0O0o) {
                        this.f10515o0ooo0oo = true;
                        this.f10481Ooo0oOoo0o.queueInputBuffer(this.f10500o0OOOo0OOO, 0, 0, 0L, 4);
                        m8761oOO0OoOO0O();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw m8278O00ooO00oo(e, this.f10474OoO0OoO0, AbstractC6462OooOoOooOo.m17620OooooOoooo(e.getErrorCode()));
                }
            }
            if (!this.f10513o0oo0o0oo0 && !this.f10466OOoOOOoO.m815O0Oo0O0Oo0()) {
                this.f10466OOoOOOoO.mo821oOooooOooo();
                if (this.f10510o0oO0o0oO0 == 2) {
                    this.f10510o0oO0o0oO0 = 1;
                }
                return true;
            }
            boolean zM8570O0oOOO0oOO = this.f10466OOoOOOoO.m8570O0oOOO0oOO();
            if (zM8570O0oOOO0oOO) {
                this.f10466OOoOOOoO.f10332O000oO000o.m808oOooooOooo(iPosition);
            }
            if (this.f10489o000oo000o && !zM8570O0oOOO0oOO) {
                AbstractC6449OOoOOOoO.m17454oOooooOooo(this.f10466OOoOOOoO.f10333O00ooO00oo);
                if (this.f10466OOoOOOoO.f10333O00ooO00oo.position() == 0) {
                    return true;
                }
                this.f10489o000oo000o = false;
            }
            DecoderInputBuffer decoderInputBuffer = this.f10466OOoOOOoO;
            long jM1291oOOoooOOoo = decoderInputBuffer.f10335O0OOoO0OOo;
            p061OO0oOO0o.O0OOoO0OOo o0OOoO0OOo = this.f10499o0OO0o0OO0;
            if (o0OOoO0OOo != null) {
                jM1291oOOoooOOoo = o0OOoO0OOo.m1291oOOoooOOoo(this.f10474OoO0OoO0, decoderInputBuffer);
                this.f10519oO0O0oO0O0 = Math.max(this.f10519oO0O0oO0O0, this.f10499o0OO0o0OO0.m1294oOooooOooo(this.f10474OoO0OoO0));
            }
            long j = jM1291oOOoooOOoo;
            if (this.f10466OOoOOOoO.m812O00ooO00oo()) {
                this.f10469Oo0OoOo0Oo.add(Long.valueOf(j));
            }
            if (this.f10518oO00ooO00o) {
                if (this.f10471Oo0oOOo0oO.isEmpty()) {
                    this.f10525oO0ooO0o.f10529oOOoooOOoo.m17570oOooOoOooO(j, this.f10474OoO0OoO0);
                } else {
                    ((C4825oOooooOooo) this.f10471Oo0oOOo0oO.peekLast()).f10529oOOoooOOoo.m17570oOooOoOooO(j, this.f10474OoO0OoO0);
                }
                this.f10518oO00ooO00o = false;
            }
            this.f10519oO0O0oO0O0 = Math.max(this.f10519oO0O0oO0O0, j);
            this.f10466OOoOOOoO.m8569O0oO0O0oO0();
            if (this.f10466OOoOOOoO.m811O000oO000o()) {
                mo8746o0OOOo0OOO(this.f10466OOoOOOoO);
            }
            mo8479oO0OOoO0OO(this.f10466OOoOOOoO);
            try {
                if (zM8570O0oOOO0oOO) {
                    this.f10481Ooo0oOoo0o.mo8822oOooOoOooO(this.f10500o0OOOo0OOO, 0, this.f10466OOoOOOoO.f10332O000oO000o, j, 0);
                } else {
                    this.f10481Ooo0oOoo0o.queueInputBuffer(this.f10500o0OOOo0OOO, 0, this.f10466OOoOOOoO.f10333O00ooO00oo.limit(), j, 0);
                }
                m8761oOO0OoOO0O();
                this.f10513o0oo0o0oo0 = true;
                this.f10510o0oO0o0oO0 = 0;
                this.f10522oO0o0oO0o0.f989oOoOoOoO++;
                return true;
            } catch (MediaCodec.CryptoException e2) {
                throw m8278O00ooO00oo(e2, this.f10474OoO0OoO0, AbstractC6462OooOoOooOo.m17620OooooOoooo(e2.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e3) {
            mo8473o0oOo0oO(e3);
            m8757oO0o0oO0o0(0);
            m8738o000o000();
            return true;
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final boolean m8736o000Oo000O() throws Exception {
        boolean zM8737o000oo000o = m8737o000oo000o();
        if (zM8737o000oo000o) {
            m8752o0o0Oo0o0O();
        }
        return zM8737o000oo000o;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public boolean m8737o000oo000o() throws MediaCryptoException {
        if (this.f10481Ooo0oOoo0o == null) {
            return false;
        }
        int i = this.f10511o0oOOo0oOO;
        if (i == 3 || this.f10491o00O0o00O0 || ((this.f10494o00Oo00O && !this.f10514o0ooOo0ooO) || (this.f10492o00OOo00OO && this.f10515o0ooo0oo))) {
            m8758oO0oOoO0oO();
            return true;
        }
        if (i == 2) {
            int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(i2 >= 23);
            if (i2 >= 23) {
                try {
                    m8773oo00ooo00o();
                } catch (ExoPlaybackException e) {
                    AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
                    m8758oO0oOoO0oO();
                    return true;
                }
            }
        }
        m8738o000o000();
        return false;
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final void m8738o000o000() {
        try {
            this.f10481Ooo0oOoo0o.flush();
        } finally {
            mo8760oOO00oOO00();
        }
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public final List m8739o00O0o00O0(boolean z) {
        List listMo8483oo000oo000 = mo8483oo000oo000(this.f10463O0ooO0oo, this.f10474OoO0OoO0, z);
        if (!listMo8483oo000oo000.isEmpty() || !z) {
            return listMo8483oo000oo000;
        }
        List listMo8483oo000oo0002 = mo8483oo000oo000(this.f10463O0ooO0oo, this.f10474OoO0OoO0, false);
        if (!listMo8483oo000oo0002.isEmpty()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecRenderer", "Drm session requires secure decoder for " + this.f10474OoO0OoO0.f10920O0oOOO0oOO + ", but no secure decoder available. Trying to proceed with " + listMo8483oo000oo0002 + mo.on0);
        }
        return listMo8483oo000oo0002;
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public final oOOoooOOoo m8740o00OOo00OO() {
        return this.f10490o000o000;
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public boolean mo8741o00Ooo00Oo() {
        return false;
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public final oOoOoOoO m8742o00Oo00O() {
        return this.f10481Ooo0oOoo0o;
    }

    /* renamed from: o00o0Ʃo00o0శƩ */
    public abstract float mo8470o00o0o00o0(float f, C4857o0o0o0o0 c4857o0o0o0o0, C4857o0o0o0o0[] c4857o0o0o0o0Arr);

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final MediaFormat m8743o00ooo00oo() {
        return this.f10483Oooo0Oooo0;
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final O0ooO0oo m8744o0O0Oo0O0O(DrmSession drmSession) throws ExoPlaybackException {
        InterfaceC0972oOooooOooo cryptoConfig = drmSession.getCryptoConfig();
        if (cryptoConfig == null || (cryptoConfig instanceof O0ooO0oo)) {
            return (O0ooO0oo) cryptoConfig;
        }
        throw m8278O00ooO00oo(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + cryptoConfig), this.f10474OoO0OoO0, 6001);
    }

    /* renamed from: o0O0oƲo0O0oၜƲ */
    public abstract oOoOoOoO.oOooOoOooO mo8471o0O0oo0O0o(oOOoooOOoo oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, MediaCrypto mediaCrypto, float f);

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public final long m8745o0OO0o0OO0() {
        return this.f10525oO0ooO0o.f10530oOoOoOoO;
    }

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public void mo8746o0OOOo0OOO(DecoderInputBuffer decoderInputBuffer) {
    }

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public final boolean m8747o0OOoo0OOo() {
        return this.f10501o0OOoo0OOo >= 0;
    }

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public float m8748o0OOo0OO() {
        return this.f10479Ooo00Ooo00;
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public final void m8749o0Oo0o0Oo0(C4857o0o0o0o0 c4857o0o0o0o0) {
        m8729Ooo0oOoo0o();
        String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f10468Oo0OOOo0OO.m1290Oo0OOOo0OO(32);
        } else {
            this.f10468Oo0OOOo0OO.m1290Oo0OOOo0OO(1);
        }
        this.f10505o0Oooo0Ooo = true;
    }

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public final boolean m8750o0OoOo0OoO(long j) {
        int size = this.f10469Oo0OoOo0Oo.size();
        for (int i = 0; i < size; i++) {
            if (((Long) this.f10469Oo0OoOo0Oo.get(i)).longValue() == j) {
                this.f10469Oo0OoOo0Oo.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public final void m8751o0Ooo0Oo(oOOoooOOoo oooooooooo, MediaCrypto mediaCrypto) {
        String str = oooooooooo.f10554oOooOoOooO;
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        float fMo8470o00o0o00o0 = i < 23 ? -1.0f : mo8470o00o0o00o0(this.f10480Ooo0OOoo0O, this.f10474OoO0OoO0, m8284O0o0OO0o0O());
        float f = fMo8470o00o0o00o0 > this.f10464OOOoOOOo ? fMo8470o00o0o00o0 : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        oOoOoOoO.oOooOoOooO ooooooooooMo8471o0O0oo0O0o = mo8471o0O0oo0O0o(oooooooooo, this.f10474OoO0OoO0, mediaCrypto, f);
        if (i >= 31) {
            oOooOoOooO.m8779oOooOoOooO(ooooooooooMo8471o0O0oo0O0o, m8283O0o00O0o00());
        }
        try {
            AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("createCodec:" + str);
            this.f10481Ooo0oOoo0o = this.f10461O0oo0O0oo0.mo8824oOooOoOooO(ooooooooooMo8471o0O0oo0O0o);
            AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!oooooooooo.m8850O0oOOO0oOO(this.f10474OoO0OoO0)) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MediaCodecRenderer", AbstractC6462OooOoOooOo.m17605Oo0o0Oo0o0("Format exceeds selected codec's capabilities [%s, %s]", C4857o0o0o0o0.m9202O0OooO0Ooo(this.f10474OoO0OoO0), str));
            }
            this.f10490o000o000 = oooooooooo;
            this.f10485OooooOoooo = f;
            this.f10482OooOoOooOo = this.f10474OoO0OoO0;
            this.f10488o000Oo000O = m8727Oo0oOOo0oO(str);
            this.f10489o000oo000o = m8715OoO0OoO0(str, this.f10482OooOoOooOo);
            this.f10491o00O0o00O0 = m8717OoOoOOoOoO(str);
            this.f10494o00Oo00O = m8720Ooo00Ooo00(str);
            this.f10492o00OOo00OO = m8713OoO0OOoO0O(str);
            this.f10493o00Ooo00Oo = m8716OoOO0OoOO0(str);
            this.f10495o00o0o00o0 = m8714OoO0oOoO0o(str);
            this.f10496o00ooo00oo = m8718OoOooOoOoo(str, this.f10482OooOoOooOo);
            this.f10498o0O0oo0O0o = m8719OoOoOoOo(oooooooooo) || mo8741o00Ooo00Oo();
            if (this.f10481Ooo0oOoo0o.needsReconfiguration()) {
                this.f10508o0o0Oo0o0O = true;
                this.f10510o0oO0o0oO0 = 1;
                this.f10526oo000oo000 = this.f10488o000Oo000O != 0;
            }
            if ("c2.android.mp3.decoder".equals(oooooooooo.f10554oOooOoOooO)) {
                this.f10499o0OO0o0OO0 = new p061OO0oOO0o.O0OOoO0OOo();
            }
            if (getState() == 2) {
                this.f10502o0OOo0OO = SystemClock.elapsedRealtime() + 1000;
            }
            this.f10522oO0o0oO0o0.f990oOooOoOooO++;
            mo8472o0oOOo0oOO(str, ooooooooooMo8471o0O0oo0O0o, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
            throw th;
        }
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public final void m8752o0o0Oo0o0O() throws Exception {
        C4857o0o0o0o0 c4857o0o0o0o0;
        if (this.f10481Ooo0oOoo0o != null || this.f10505o0Oooo0Ooo || (c4857o0o0o0o0 = this.f10474OoO0OoO0) == null) {
            return;
        }
        if (this.f10475OoOO0OoOO0 == null && mo8481oOoo0oOoo0(c4857o0o0o0o0)) {
            m8749o0Oo0o0Oo0(this.f10474OoO0OoO0);
            return;
        }
        m8766oOOOoOOO(this.f10475OoOO0OoOO0);
        String str = this.f10474OoO0OoO0.f10920O0oOOO0oOO;
        DrmSession drmSession = this.f10472OoO0OOoO0O;
        if (drmSession != null) {
            if (this.f10478OoOoOoOo == null) {
                O0ooO0oo o0ooO0ooM8744o0O0Oo0O0O = m8744o0O0Oo0O0O(drmSession);
                if (o0ooO0ooM8744o0O0Oo0O0O != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(o0ooO0ooM8744o0O0Oo0O0O.f1113oOooOoOooO, o0ooO0ooM8744o0O0Oo0O0O.f1114oOooooOooo);
                        this.f10478OoOoOoOo = mediaCrypto;
                        this.f10476OoOoOOoOoO = !o0ooO0ooM8744o0O0Oo0O0O.f1112oOoOoOoO && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw m8278O00ooO00oo(e, this.f10474OoO0OoO0, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
                    }
                } else if (this.f10472OoO0OOoO0O.getError() == null) {
                    return;
                }
            }
            if (O0ooO0oo.f1111oOOoooOOoo) {
                int state = this.f10472OoO0OOoO0O.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10472OoO0OOoO0O.getError());
                    throw m8278O00ooO00oo(drmSessionException, this.f10474OoO0OoO0, drmSessionException.errorCode);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m8753o0oO0o0oO0(this.f10478OoOoOoOo, this.f10476OoOoOOoOoO);
        } catch (DecoderInitializationException e2) {
            throw m8278O00ooO00oo(e2, this.f10474OoO0OoO0, 4001);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004a A[SYNTHETIC] */
    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m8753o0oO0o0oO0(android.media.MediaCrypto r8, boolean r9) throws java.lang.Exception {
        /*
            r7 = this;
            java.util.ArrayDeque r0 = r7.f10484OoooOOoooO
            r1 = 0
            if (r0 != 0) goto L3a
            java.util.List r0 = r7.m8739o00O0o00O0(r9)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            java.util.ArrayDeque r2 = new java.util.ArrayDeque     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r2.<init>()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r7.f10484OoooOOoooO = r2     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            boolean r3 = r7.f10462O0oooO0ooo     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            if (r3 == 0) goto L1a
            r2.addAll(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            goto L2c
        L18:
            r8 = move-exception
            goto L2f
        L1a:
            boolean r2 = r0.isEmpty()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            if (r2 != 0) goto L2c
            java.util.ArrayDeque r2 = r7.f10484OoooOOoooO     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r3 = 0
            java.lang.Object r0 = r0.get(r3)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            com.google.android.exoplayer2.mediacodec.oOOooşoOOooವş r0 = (com.google.android.exoplayer2.mediacodec.oOOoooOOoo) r0     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r2.add(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
        L2c:
            r7.f10487o0000o0000 = r1     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            goto L3a
        L2f:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ r1 = r7.f10474OoO0OoO0
            r2 = -49998(0xffffffffffff3cb2, float:NaN)
            r0.<init>(r1, r8, r9, r2)
            throw r0
        L3a:
            java.util.ArrayDeque r0 = r7.f10484OoooOOoooO
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb6
            java.util.ArrayDeque r0 = r7.f10484OoooOOoooO
            java.lang.Object r0 = r0.peekFirst()
            com.google.android.exoplayer2.mediacodec.oOOooşoOOooವş r0 = (com.google.android.exoplayer2.mediacodec.oOOoooOOoo) r0
        L4a:
            com.google.android.exoplayer2.mediacodec.oOoOŞoOoO๓Ş r2 = r7.f10481Ooo0oOoo0o
            if (r2 != 0) goto Lb3
            java.util.ArrayDeque r2 = r7.f10484OoooOOoooO
            java.lang.Object r2 = r2.peekFirst()
            com.google.android.exoplayer2.mediacodec.oOOooşoOOooವş r2 = (com.google.android.exoplayer2.mediacodec.oOOoooOOoo) r2
            boolean r3 = r7.mo8770oOo0OoOo0O(r2)
            if (r3 != 0) goto L5d
            return
        L5d:
            r7.m8751o0Ooo0Oo(r2, r8)     // Catch: java.lang.Exception -> L61
            goto L4a
        L61:
            r3 = move-exception
            java.lang.String r4 = "MediaCodecRenderer"
            if (r2 != r0) goto L76
            java.lang.String r3 = "Preferred decoder instantiation failed. Sleeping for 50ms then retrying."
            p232o0ooo0oo.AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0(r4, r3)     // Catch: java.lang.Exception -> L74
            r5 = 50
            java.lang.Thread.sleep(r5)     // Catch: java.lang.Exception -> L74
            r7.m8751o0Ooo0Oo(r2, r8)     // Catch: java.lang.Exception -> L74
            goto L4a
        L74:
            r3 = move-exception
            goto L77
        L76:
            throw r3     // Catch: java.lang.Exception -> L74
        L77:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to initialize decoder: "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            p232o0ooo0oo.AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo(r4, r5, r3)
            java.util.ArrayDeque r4 = r7.f10484OoooOOoooO
            r4.removeFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r4 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ r5 = r7.f10474OoO0OoO0
            r4.<init>(r5, r3, r9, r2)
            r7.mo8473o0oOo0oO(r4)
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r2 = r7.f10487o0000o0000
            if (r2 != 0) goto La1
            r7.f10487o0000o0000 = r4
            goto La7
        La1:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r2 = com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException.m8776oOooOoOooO(r2, r4)
            r7.f10487o0000o0000 = r2
        La7:
            java.util.ArrayDeque r2 = r7.f10484OoooOOoooO
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lb0
            goto L4a
        Lb0:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r8 = r7.f10487o0000o0000
            throw r8
        Lb3:
            r7.f10484OoooOOoooO = r1
            return
        Lb6:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r8 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ r0 = r7.f10474OoO0OoO0
            r2 = -49999(0xffffffffffff3cb1, float:NaN)
            r8.<init>(r0, r1, r9, r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.m8753o0oO0o0oO0(android.media.MediaCrypto, boolean):void");
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public abstract void mo8472o0oOOo0oOO(String str, oOoOoOoO.oOooOoOooO oooooooooo, long j, long j2);

    /* renamed from: o0oOǂo0oOЪǂ */
    public abstract void mo8473o0oOo0oO(Exception exc);

    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public abstract void mo8474o0oo0o0oo0(String str);

    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public abstract void mo8475o0ooOo0ooO(C4857o0o0o0o0 c4857o0o0o0o0, MediaFormat mediaFormat);

    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /* renamed from: o0ooǆo0ooӗǆ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p039O0ooOO0ooO.O0O0oO0O0o mo8476o0ooo0oo(com.google.android.exoplayer2.C4856o0o0Oo0o0O r12) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.mo8476o0ooo0oo(com.google.android.exoplayer2.o0o0Oƾo0o0Oĉƾ):O0ooOȬO0ooOࡈȬ.O0O0oŦO0O0oࢼŦ");
    }

    /* renamed from: oO000ǋoO000ٷǋ, reason: contains not printable characters */
    public void mo8754oO000oO000(long j) {
        this.f10523oO0oOoO0oO = j;
        while (!this.f10471Oo0oOOo0oO.isEmpty() && j >= ((C4825oOooooOooo) this.f10471Oo0oOOo0oO.peek()).f10531oOooOoOooO) {
            m8764oOOOOoOOOO((C4825oOooooOooo) this.f10471Oo0oOOo0oO.poll());
            mo8477oO00OoO00O();
        }
    }

    /* renamed from: oO00OǍoO00O߾Ǎ */
    public void mo8477oO00OoO00O() {
    }

    /* renamed from: oO00oǏoO00oӊǏ, reason: contains not printable characters */
    public final void m8755oO00ooO00o() throws Exception {
        int i = this.f10511o0oOOo0oOO;
        if (i == 1) {
            m8738o000o000();
            return;
        }
        if (i == 2) {
            m8738o000o000();
            m8773oo00ooo00o();
        } else if (i == 3) {
            m8759oO0ooO0o();
        } else {
            this.f10520oO0OOoO0OO = true;
            mo8480oO0oooO0oo();
        }
    }

    /* renamed from: oO0O0ǊoO0O0ѰǊ */
    public void mo8478oO0O0oO0O0(long j) {
    }

    /* renamed from: oO0OOǎoO0OOĚǎ */
    public abstract void mo8479oO0OOoO0OO(DecoderInputBuffer decoderInputBuffer);

    /* renamed from: oO0OoǓoO0Oo̯Ǔ, reason: contains not printable characters */
    public final void m8756oO0OooO0Oo() {
        this.f10514o0ooOo0ooO = true;
        MediaFormat outputFormat = this.f10481Ooo0oOoo0o.getOutputFormat();
        if (this.f10488o000Oo000O != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f10497o0O0Oo0O0O = true;
            return;
        }
        if (this.f10496o00ooo00oo) {
            outputFormat.setInteger(com.ss.ttm.player.MediaFormat.KEY_CHANNEL_COUNT, 1);
        }
        this.f10483Oooo0Oooo0 = outputFormat;
        this.f10486OoooOooo = true;
    }

    /* renamed from: oO0o0ǔoO0o0Цǔ, reason: contains not printable characters */
    public final boolean m8757oO0o0oO0o0(int i) throws Exception {
        C4856o0o0Oo0o0O c4856o0o0Oo0o0OM8281O0Oo0O0Oo0 = m8281O0Oo0O0Oo0();
        this.f10465OOo0OOo0.mo821oOooooOooo();
        int iM8290OOo0OOo0 = m8290OOo0OOo0(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0, this.f10465OOo0OOo0, i | 4);
        if (iM8290OOo0OOo0 == -5) {
            mo8476o0ooo0oo(c4856o0o0Oo0o0OM8281O0Oo0O0Oo0);
            return true;
        }
        if (iM8290OOo0OOo0 != -4 || !this.f10465OOo0OOo0.m813O0O0oO0O0o()) {
            return false;
        }
        this.f10517oO00OoO00O = true;
        m8755oO00ooO00o();
        return false;
    }

    /* renamed from: oO0oOǖoO0oOฒǖ, reason: contains not printable characters */
    public void m8758oO0oOoO0oO() {
        try {
            oOoOoOoO oooooooo = this.f10481Ooo0oOoo0o;
            if (oooooooo != null) {
                oooooooo.release();
                this.f10522oO0o0oO0o0.f991oOooooOooo++;
                mo8474o0oo0o0oo0(this.f10490o000o000.f10554oOooOoOooO);
            }
            this.f10481Ooo0oOoo0o = null;
            try {
                MediaCrypto mediaCrypto = this.f10478OoOoOoOo;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f10481Ooo0oOoo0o = null;
            try {
                MediaCrypto mediaCrypto2 = this.f10478OoOoOoOo;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: oO0ooǗoO0ooԍǗ */
    public void mo8480oO0oooO0oo() {
    }

    /* renamed from: oO0oǕoO0oՏǕ, reason: contains not printable characters */
    public final void m8759oO0ooO0o() throws Exception {
        m8758oO0oOoO0oO();
        m8752o0o0Oo0o0O();
    }

    /* renamed from: oOO00ǚoOO00ྰǚ, reason: contains not printable characters */
    public void mo8760oOO00oOO00() {
        m8761oOO0OoOO0O();
        m8763oOOO0oOOO0();
        this.f10502o0OOo0OO = -9223372036854775807L;
        this.f10515o0ooo0oo = false;
        this.f10513o0oo0o0oo0 = false;
        this.f10526oo000oo000 = false;
        this.f10497o0O0Oo0O0O = false;
        this.f10506o0Ooo0Oo = false;
        this.f10504o0OoOo0OoO = false;
        this.f10469Oo0OoOo0Oo.clear();
        this.f10519oO0O0oO0O0 = -9223372036854775807L;
        this.f10516oO000oO000 = -9223372036854775807L;
        this.f10523oO0oOoO0oO = -9223372036854775807L;
        p061OO0oOO0o.O0OOoO0OOo o0OOoO0OOo = this.f10499o0OO0o0OO0;
        if (o0OOoO0OOo != null) {
            o0OOoO0OOo.m1292oOoOoOoO();
        }
        this.f10512o0oOo0oO = 0;
        this.f10511o0oOOo0oOO = 0;
        this.f10510o0oO0o0oO0 = this.f10508o0o0Oo0o0O ? 1 : 0;
    }

    /* renamed from: oOO0OǜoOO0Oβǜ, reason: contains not printable characters */
    public final void m8761oOO0OoOO0O() {
        this.f10500o0OOOo0OOO = -1;
        this.f10466OOoOOOoO.f10333O00ooO00oo = null;
    }

    /* renamed from: oOO0ǛoOO0ĝǛ, reason: contains not printable characters */
    public void m8762oOO0oOO0() {
        mo8760oOO00oOO00();
        this.f10521oO0OooO0Oo = null;
        this.f10499o0OO0o0OO0 = null;
        this.f10484OoooOOoooO = null;
        this.f10490o000o000 = null;
        this.f10482OooOoOooOo = null;
        this.f10483Oooo0Oooo0 = null;
        this.f10486OoooOooo = false;
        this.f10514o0ooOo0ooO = false;
        this.f10485OooooOoooo = -1.0f;
        this.f10488o000Oo000O = 0;
        this.f10489o000oo000o = false;
        this.f10491o00O0o00O0 = false;
        this.f10494o00Oo00O = false;
        this.f10492o00OOo00OO = false;
        this.f10493o00Ooo00Oo = false;
        this.f10495o00o0o00o0 = false;
        this.f10496o00ooo00oo = false;
        this.f10498o0O0oo0O0o = false;
        this.f10508o0o0Oo0o0O = false;
        this.f10510o0oO0o0oO0 = 0;
        this.f10476OoOoOOoOoO = false;
    }

    /* renamed from: oOOO0ǟoOOO0ࠡǟ, reason: contains not printable characters */
    public final void m8763oOOO0oOOO0() {
        this.f10501o0OOoo0OOo = -1;
        this.f10503o0Oo0o0Oo0 = null;
    }

    /* renamed from: oOOOOǡoOOOOՔǡ, reason: contains not printable characters */
    public final void m8764oOOOOoOOOO(C4825oOooooOooo c4825oOooooOooo) {
        this.f10525oO0ooO0o = c4825oOooooOooo;
        long j = c4825oOooooOooo.f10530oOoOoOoO;
        if (j != -9223372036854775807L) {
            this.f10524oO0oooO0oo = true;
            mo8478oO0O0oO0O0(j);
        }
    }

    /* renamed from: oOOOoǢoOOOoӿǢ, reason: contains not printable characters */
    public final void m8765oOOOooOOOo() {
        this.f10527ooO00ooO00 = true;
    }

    /* renamed from: oOOOǠoOOOྺǠ, reason: contains not printable characters */
    public final void m8766oOOOoOOO(DrmSession drmSession) {
        DrmSession.m8659oOooooOooo(this.f10472OoO0OOoO0O, drmSession);
        this.f10472OoO0OOoO0O = drmSession;
    }

    /* renamed from: oOOo0ǣoOOo0̞ǣ, reason: contains not printable characters */
    public final void m8767oOOo0oOOo0(ExoPlaybackException exoPlaybackException) {
        this.f10521oO0OooO0Oo = exoPlaybackException;
    }

    /* renamed from: oOOoǤoOOoʬǤ, reason: contains not printable characters */
    public final void m8768oOOooOOo(DrmSession drmSession) {
        DrmSession.m8659oOooooOooo(this.f10475OoOO0OoOO0, drmSession);
        this.f10475OoOO0OoOO0 = drmSession;
    }

    /* renamed from: oOo00ǦoOo00ႎǦ, reason: contains not printable characters */
    public final boolean m8769oOo00oOo00(long j) {
        return this.f10477OoOooOoOoo == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.f10477OoOooOoOoo;
    }

    /* renamed from: oOo0OǨoOo0OకǨ, reason: contains not printable characters */
    public boolean mo8770oOo0OoOo0O(oOOoooOOoo oooooooooo) {
        return true;
    }

    /* renamed from: oOoOOǫoOoOOͧǫ, reason: contains not printable characters */
    public boolean m8771oOoOOoOoOO() {
        return false;
    }

    /* renamed from: oOoo0ǬoOoo0ŒǬ */
    public boolean mo8481oOoo0oOoo0(C4857o0o0o0o0 c4857o0o0o0o0) {
        return false;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    /* renamed from: oOooOęoOooOၑę */
    public final int mo1781oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) throws ExoPlaybackException {
        try {
            return mo8482oOoooOoo(this.f10463O0ooO0oo, c4857o0o0o0o0);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw m8278O00ooO00oo(e, c4857o0o0o0o0, 4002);
        }
    }

    /* renamed from: oOooǭoOooୢǭ */
    public abstract int mo8482oOoooOoo(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: oo000ưoo000ວư */
    public abstract List mo8483oo000oo000(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0, boolean z);

    /* renamed from: oo00Oǯoo00Oڻǯ, reason: contains not printable characters */
    public final boolean m8772oo00Ooo00O(C4857o0o0o0o0 c4857o0o0o0o0) throws Exception {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23 && this.f10481Ooo0oOoo0o != null && this.f10511o0oOOo0oOO != 3 && getState() != 0) {
            float fMo8470o00o0o00o0 = mo8470o00o0o00o0(this.f10480Ooo0OOoo0O, c4857o0o0o0o0, m8284O0o0OO0o0O());
            float f = this.f10485OooooOoooo;
            if (f == fMo8470o00o0o00o0) {
                return true;
            }
            if (fMo8470o00o0o00o0 == -1.0f) {
                m8731Oooo0Oooo0();
                return false;
            }
            if (f == -1.0f && fMo8470o00o0o00o0 <= this.f10464OOOoOOOo) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo8470o00o0o00o0);
            this.f10481Ooo0oOoo0o.setParameters(bundle);
            this.f10485OooooOoooo = fMo8470o00o0o00o0;
        }
        return true;
    }

    /* renamed from: oo00oǰoo00o݂ǰ, reason: contains not printable characters */
    public final void m8773oo00ooo00o() throws ExoPlaybackException, MediaCryptoException {
        try {
            this.f10478OoOoOoOo.setMediaDrmSession(m8744o0O0Oo0O0O(this.f10475OoOO0OoOO0).f1114oOooooOooo);
            m8766oOOOoOOO(this.f10475OoOO0OoOO0);
            this.f10512o0oOo0oO = 0;
            this.f10511o0oOOo0oOO = 0;
        } catch (MediaCryptoException e) {
            throw m8278O00ooO00oo(e, this.f10474OoO0OoO0, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    /* renamed from: oo0O0ǲoo0O0෯ǲ, reason: contains not printable characters */
    public final void m8774oo0O0oo0O0(long j) {
        C4857o0o0o0o0 c4857o0o0o0o0 = (C4857o0o0o0o0) this.f10525oO0ooO0o.f10529oOOoooOOoo.m17565O0OooO0Ooo(j);
        if (c4857o0o0o0o0 == null && this.f10524oO0oooO0oo && this.f10483Oooo0Oooo0 != null) {
            c4857o0o0o0o0 = (C4857o0o0o0o0) this.f10525oO0ooO0o.f10529oOOoooOOoo.m17564O0Oo0O0Oo0();
        }
        if (c4857o0o0o0o0 != null) {
            this.f10473OoO0oOoO0o = c4857o0o0o0o0;
        } else if (!this.f10486OoooOooo || this.f10473OoO0oOoO0o == null) {
            return;
        }
        mo8475o0ooOo0ooO(this.f10473OoO0oOoO0o, this.f10483Oooo0Oooo0);
        this.f10486OoooOooo = false;
        this.f10524oO0oooO0oo = false;
    }

    /* renamed from: ooO00ǒooO00Οǒ */
    public abstract boolean mo8485ooO00ooO00(long j, long j2, oOoOoOoO oooooooo, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C4857o0o0o0o0 c4857o0o0o0o0);

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public void render(long j, long j2) throws Exception {
        boolean z = false;
        if (this.f10527ooO00ooO00) {
            this.f10527ooO00ooO00 = false;
            m8755oO00ooO00o();
        }
        ExoPlaybackException exoPlaybackException = this.f10521oO0OooO0Oo;
        if (exoPlaybackException != null) {
            this.f10521oO0OooO0Oo = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f10520oO0OOoO0OO) {
                mo8480oO0oooO0oo();
                return;
            }
            if (this.f10474OoO0OoO0 != null || m8757oO0o0oO0o0(2)) {
                m8752o0o0Oo0o0O();
                if (this.f10505o0Oooo0Ooo) {
                    AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("bypassRender");
                    while (m8726Oo0OoOo0Oo(j, j2)) {
                    }
                    AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                } else if (this.f10481Ooo0oOoo0o != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    AbstractC6460Ooo0OOoo0O.m17582oOooOoOooO("drainAndFeed");
                    while (m8733OooooOoooo(j, j2) && m8769oOo00oOo00(jElapsedRealtime)) {
                    }
                    while (m8735o0000o0000() && m8769oOo00oOo00(jElapsedRealtime)) {
                    }
                    AbstractC6460Ooo0OOoo0O.m17581oOoOoOoO();
                } else {
                    this.f10522oO0o0oO0o0.f988oOOoooOOoo += m8292Oo00oOo00o(j);
                    m8757oO0o0oO0o0(1);
                }
                this.f10522oO0o0oO0o0.m784oOoOoOoO();
            }
        } catch (IllegalStateException e) {
            if (!m8721o0Oooo0Ooo(e)) {
                throw e;
            }
            mo8473o0oOo0oO(e);
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 && m8723o0o0o0o0(e)) {
                z = true;
            }
            if (z) {
                m8758oO0oOoO0oO();
            }
            throw m8279O0O0oO0O0o(mo8728Ooo0OOoo0O(e, m8740o00OOo00OO()), this.f10474OoO0OoO0, z, 4003);
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o
    public void setPlaybackSpeed(float f, float f2) throws Exception {
        this.f10479Ooo00Ooo00 = f;
        this.f10480Ooo0OOoo0O = f2;
        m8772oo00Ooo00O(this.f10482OooOoOooOo);
    }

    @Override // com.google.android.exoplayer2.O0OOoO0OOo, com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    public static class DecoderInitializationException extends Exception {

        @Nullable
        public final oOOoooOOoo codecInfo;

        @Nullable
        public final String diagnosticInfo;

        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(C4857o0o0o0o0 c4857o0o0o0o0, Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + c4857o0o0o0o0, th, c4857o0o0o0o0.f10920O0oOOO0oOO, z, null, m8777oOooooOooo(i), null);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static String m8775oOOoooOOoo(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static String m8777oOooooOooo(int i) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final DecoderInitializationException m8778oOoOoOoO(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        public DecoderInitializationException(C4857o0o0o0o0 c4857o0o0o0o0, Throwable th, boolean z, oOOoooOOoo oooooooooo) {
            this("Decoder init failed: " + oooooooooo.f10554oOooOoOooO + ", " + c4857o0o0o0o0, th, c4857o0o0o0o0.f10920O0oOOO0oOO, z, oooooooooo, AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21 ? m8775oOOoooOOoo(th) : null, null);
        }

        public DecoderInitializationException(String str, Throwable th, String str2, boolean z, oOOoooOOoo oooooooooo, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.codecInfo = oooooooooo;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }
    }
}
