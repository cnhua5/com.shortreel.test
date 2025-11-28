package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.emoji2.text.ExecutorC1895oOooOoOooO;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4906oo0O0oo0O0;
import com.google.android.exoplayer2.InterfaceC4786O0oooO0ooo;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.audio.O00ooO00oo;
import com.google.android.exoplayer2.audio.oOoOoOoO;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p048O0oO0o.AbstractC1023OOoOOOoO;
import p048O0oO0o.AbstractC1024oOoOoOoO;
import p048O0oO0o.AbstractC1027oOooooOooo;
import p048O0oO0o.O0ooO0oo;
import p048O0oO0o.OOOoOOOo;
import p048O0oO0o.OOo0OOo0;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public static final Object f10114o0OOOo0OOO = new Object();

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public static ExecutorService f10115o0OOoo0OOo = null;

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public static boolean f10116o0OOo0OO = false;

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public static int f10117o0Oo0o0Oo0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C4809O0o0OO0o0O f10118O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AudioProcessor[] f10119O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final AudioProcessor[] f10120O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final p232o0ooo0oo.O0OOoO0OOo f10121O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final com.google.android.exoplayer2.audio.oOoOoOoO f10122O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final ArrayDeque f10123O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean f10124O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final int f10125O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public C4804O0o0OO0o0O f10126O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final C4803O0OooO0Ooo f10127O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final C4803O0OooO0Ooo f10128O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final O000oO000o f10129O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final InterfaceC4786O0oooO0ooo.oOooOoOooO f10130O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public AudioSink.oOooOoOooO f10131O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public C0933o0oO0o0oO0 f10132O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public O0O0oO0O0o f10133OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public O0O0oO0O0o f10134OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public AudioTrack f10135OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public C4810oOooOoOooO f10136Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f10137Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f10138Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public C4906oo0O0oo0O0 f10139Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public ByteBuffer f10140Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public long f10141OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public long f10142OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public int f10143OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public long f10144OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public int f10145OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public boolean f10146OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public long f10147OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public boolean f10148Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public long f10149Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public float f10150Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public AudioProcessor[] f10151OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public ByteBuffer[] f10152Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public ByteBuffer f10153OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public int f10154OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public ByteBuffer f10155OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public byte[] f10156o0000o0000;

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public int f10157o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public boolean f10158o000oo000o;

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public int f10159o000o000;

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public boolean f10160o00O0o00O0;

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public boolean f10161o00OOo00OO;

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public int f10162o00Ooo00Oo;

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public boolean f10163o00Oo00O;

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public O0ooO0oo f10164o00o0o00o0;

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public oOOoooOOoo f10165o00ooo00oo;

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public long f10166o0O0Oo0O0O;

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public boolean f10167o0O0oo0O0o;

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public boolean f10168o0OO0o0OO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final com.google.android.exoplayer2.audio.O000oO000o f10169oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f10170oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final p048O0oO0o.O000oO000o f10171oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p048O0oO0o.O00ooO00oo f10172oOooooOooo;

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public boolean f10173oo000oo000;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O000oŠO000o͗Š, reason: invalid class name */
    public interface O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final O000oO000o f10174oOooOoOooO = new O00ooO00oo.oOooOoOooO().m8461O0O0oO0O0o();

        int getBufferSizeInBytes(int i, int i2, int i3, int i4, int i5, int i6, double d);
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O00ooťO00ooӂť, reason: invalid class name */
    public static final class O00ooO00oo {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public InterfaceC4786O0oooO0ooo.oOooOoOooO f10177O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f10178oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean f10179oOoOoOoO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public p048O0oO0o.O00ooO00oo f10181oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public p048O0oO0o.O000oO000o f10180oOooOoOooO = p048O0oO0o.O000oO000o.f1188oOoOoOoO;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f10175O000oO000o = 0;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public O000oO000o f10176O00ooO00oo = O000oO000o.f10174oOooOoOooO;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public DefaultAudioSink m8422O00ooO00oo() {
            if (this.f10181oOooooOooo == null) {
                this.f10181oOooooOooo = new O0OOoO0OOo(new AudioProcessor[0]);
            }
            return new DefaultAudioSink(this);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public O00ooO00oo m8423O0O0oO0O0o(p048O0oO0o.O000oO000o o000oO000o) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(o000oO000o);
            this.f10180oOooOoOooO = o000oO000o;
            return this;
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public O00ooO00oo m8424O0OOoO0OOo(boolean z) {
            this.f10178oOOoooOOoo = z;
            return this;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public O00ooO00oo m8425O0Oo0O0Oo0(boolean z) {
            this.f10179oOoOoOoO = z;
            return this;
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public O00ooO00oo m8426O0OooO0Ooo(int i) {
            this.f10175O000oO000o = i;
            return this;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public static final class O0O0oO0O0o {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final int f10182O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f10183O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final int f10184O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final int f10185O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final AudioProcessor[] f10186O0Oo0O0Oo0;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f10187oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f10188oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C4857o0o0o0o0 f10189oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f10190oOooooOooo;

        public O0O0oO0O0o(C4857o0o0o0o0 c4857o0o0o0o0, int i, int i2, int i3, int i4, int i5, int i6, int i7, AudioProcessor[] audioProcessorArr) {
            this.f10189oOooOoOooO = c4857o0o0o0o0;
            this.f10190oOooooOooo = i;
            this.f10188oOoOoOoO = i2;
            this.f10187oOOoooOOoo = i3;
            this.f10182O000oO000o = i4;
            this.f10183O00ooO00oo = i5;
            this.f10184O0O0oO0O0o = i6;
            this.f10185O0OOoO0OOo = i7;
            this.f10186O0Oo0O0Oo0 = audioProcessorArr;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static AudioAttributes m8427O0Oo0O0Oo0(C4810oOooOoOooO c4810oOooOoOooO, boolean z) {
            return z ? m8428O0OooO0Ooo() : c4810oOooOoOooO.m8533oOooooOooo().f10329oOooOoOooO;
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public static AudioAttributes m8428O0OooO0Ooo() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final AudioTrack m8429O000oO000o(boolean z, C4810oOooOoOooO c4810oOooOoOooO, int i) {
            return new AudioTrack(m8427O0Oo0O0Oo0(c4810oOooOoOooO, z), DefaultAudioSink.m8379Oo0OoOo0Oo(this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10184O0O0oO0O0o), this.f10185O0OOoO0OOo, 1, i);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final AudioTrack m8430O00ooO00oo(boolean z, C4810oOooOoOooO c4810oOooOoOooO, int i) {
            return new AudioTrack.Builder().setAudioAttributes(m8427O0Oo0O0Oo0(c4810oOooOoOooO, z)).setAudioFormat(DefaultAudioSink.m8379Oo0OoOo0Oo(this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10184O0O0oO0O0o)).setTransferMode(1).setBufferSizeInBytes(this.f10185O0OOoO0OOo).setSessionId(i).setOffloadedPlayback(this.f10188oOoOoOoO == 1).build();
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final AudioTrack m8431O0O0oO0O0o(C4810oOooOoOooO c4810oOooOoOooO, int i) {
            int iM17631o00ooo00oo = AbstractC6462OooOoOooOo.m17631o00ooo00oo(c4810oOooOoOooO.f10319O00ooO00oo);
            return i == 0 ? new AudioTrack(iM17631o00ooo00oo, this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10184O0O0oO0O0o, this.f10185O0OOoO0OOo, 1) : new AudioTrack(iM17631o00ooo00oo, this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10184O0O0oO0O0o, this.f10185O0OOoO0OOo, 1, i);
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public long m8432O0OOoO0OOo(long j) {
            return (j * 1000000) / this.f10182O000oO000o;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public long m8433O0o00O0o00(long j) {
            return (j * 1000000) / this.f10189oOooOoOooO.f10934OoO0oOoO0o;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public boolean m8434O0o0OO0o0O() {
            return this.f10188oOoOoOoO == 1;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final AudioTrack m8435oOOoooOOoo(boolean z, C4810oOooOoOooO c4810oOooOoOooO, int i) {
            int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
            return i2 >= 29 ? m8430O00ooO00oo(z, c4810oOooOoOooO, i) : i2 >= 21 ? m8429O000oO000o(z, c4810oOooOoOooO, i) : m8431O0O0oO0O0o(c4810oOooOoOooO, i);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public O0O0oO0O0o m8436oOoOoOoO(int i) {
            return new O0O0oO0O0o(this.f10189oOooOoOooO, this.f10190oOooooOooo, this.f10188oOoOoOoO, this.f10187oOOoooOOoo, this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10184O0O0oO0O0o, i, this.f10186O0Oo0O0Oo0);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public AudioTrack m8437oOooOoOooO(boolean z, C4810oOooOoOooO c4810oOooOoOooO, int i) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackM8435oOOoooOOoo = m8435oOOoooOOoo(z, c4810oOooOoOooO, i);
                int state = audioTrackM8435oOOoooOOoo.getState();
                if (state == 1) {
                    return audioTrackM8435oOOoooOOoo;
                }
                try {
                    audioTrackM8435oOOoooOOoo.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10185O0OOoO0OOo, this.f10189oOooOoOooO, m8434O0o0OO0o0O(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                throw new AudioSink.InitializationException(0, this.f10182O000oO000o, this.f10183O00ooO00oo, this.f10185O0OOoO0OOo, this.f10189oOooOoOooO, m8434O0o0OO0o0O(), e);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m8438oOooooOooo(O0O0oO0O0o o0O0oO0O0o) {
            return o0O0oO0O0o.f10188oOoOoOoO == this.f10188oOoOoOoO && o0O0oO0O0o.f10184O0O0oO0O0o == this.f10184O0O0oO0O0o && o0O0oO0O0o.f10182O000oO000o == this.f10182O000oO000o && o0O0oO0O0o.f10183O00ooO00oo == this.f10183O00ooO00oo && o0O0oO0O0o.f10187oOOoooOOoo == this.f10187oOOoooOOoo;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0OOoŨO0OOoચŨ, reason: invalid class name */
    public static class O0OOoO0OOo implements p048O0oO0o.O00ooO00oo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final com.google.android.exoplayer2.audio.O0o00O0o00 f10191oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AudioProcessor[] f10192oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C4808O0OooO0Ooo f10193oOooooOooo;

        public O0OOoO0OOo(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new C4808O0OooO0Ooo(), new com.google.android.exoplayer2.audio.O0o00O0o00());
        }

        @Override // p048O0oO0o.O00ooO00oo
        public boolean applySkipSilenceEnabled(boolean z) {
            this.f10193oOooooOooo.m8500O0oo0O0oo0(z);
            return z;
        }

        @Override // p048O0oO0o.O00ooO00oo
        public AudioProcessor[] getAudioProcessors() {
            return this.f10192oOooOoOooO;
        }

        @Override // p048O0oO0o.O00ooO00oo
        public long getMediaDuration(long j) {
            return this.f10191oOoOoOoO.m8504oOooooOooo(j);
        }

        @Override // p048O0oO0o.O00ooO00oo
        public long getSkippedOutputFrameCount() {
            return this.f10193oOooooOooo.m8494O0o00O0o00();
        }

        @Override // p048O0oO0o.O00ooO00oo
        /* renamed from: oOooOęoOooOၑę */
        public C4906oo0O0oo0O0 mo984oOooOoOooO(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
            this.f10191oOoOoOoO.m8502oOOoooOOoo(c4906oo0O0oo0O0.f11401oOOoooOOoo);
            this.f10191oOoOoOoO.m8503oOoOoOoO(c4906oo0O0oo0O0.f11399O000oO000o);
            return c4906oo0O0oo0O0;
        }

        public O0OOoO0OOo(AudioProcessor[] audioProcessorArr, C4808O0OooO0Ooo c4808O0OooO0Ooo, com.google.android.exoplayer2.audio.O0o00O0o00 o0o00O0o00) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f10192oOooOoOooO = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f10193oOooooOooo = c4808O0OooO0Ooo;
            this.f10191oOoOoOoO = o0o00O0o00;
            audioProcessorArr2[audioProcessorArr.length] = c4808O0OooO0Ooo;
            audioProcessorArr2[audioProcessorArr.length + 1] = o0o00O0o00;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
    public static final class O0Oo0O0Oo0 {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f10194oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f10195oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C4906oo0O0oo0O0 f10196oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f10197oOooooOooo;

        public O0Oo0O0Oo0(C4906oo0O0oo0O0 c4906oo0O0oo0O0, boolean z, long j, long j2) {
            this.f10196oOooOoOooO = c4906oo0O0oo0O0;
            this.f10197oOooooOooo = z;
            this.f10195oOoOoOoO = j;
            this.f10194oOOoooOOoo = j2;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
    public static final class C4803O0OooO0Ooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f10198oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f10199oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Exception f10200oOooooOooo;

        public C4803O0OooO0Ooo(long j) {
            this.f10199oOooOoOooO = j;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m8439oOooOoOooO() {
            this.f10200oOooooOooo = null;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m8440oOooooOooo(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f10200oOooooOooo == null) {
                this.f10200oOooooOooo = exc;
                this.f10198oOoOoOoO = this.f10199oOooOoOooO + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f10198oOoOoOoO) {
                Exception exc2 = this.f10200oOooooOooo;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f10200oOooooOooo;
                m8439oOooOoOooO();
                throw exc3;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0o00ŬO0o00̹Ŭ, reason: invalid class name */
    public final class O0o00O0o00 implements oOoOoOoO.oOooOoOooO {
        public O0o00O0o00() {
        }

        @Override // com.google.android.exoplayer2.audio.oOoOoOoO.oOooOoOooO
        public void onInvalidLatency(long j) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j);
        }

        @Override // com.google.android.exoplayer2.audio.oOoOoOoO.oOooOoOooO
        public void onPositionAdvancing(long j) {
            if (DefaultAudioSink.this.f10131O0oooO0ooo != null) {
                DefaultAudioSink.this.f10131O0oooO0ooo.onPositionAdvancing(j);
            }
        }

        @Override // com.google.android.exoplayer2.audio.oOoOoOoO.oOooOoOooO
        public void onPositionFramesMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m8401OoOoOoOo() + ", " + DefaultAudioSink.this.m8399OoOoOOoOoO();
            if (DefaultAudioSink.f10116o0OOo0OO) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.oOoOoOoO.oOooOoOooO
        public void onSystemTimeUsMismatch(long j, long j2, long j3, long j4) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j + ", " + j2 + ", " + j3 + ", " + j4 + ", " + DefaultAudioSink.this.m8401OoOoOoOo() + ", " + DefaultAudioSink.this.m8399OoOoOOoOoO();
            if (DefaultAudioSink.f10116o0OOo0OO) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.oOoOoOoO.oOooOoOooO
        public void onUnderrun(int i, long j) {
            if (DefaultAudioSink.this.f10131O0oooO0ooo != null) {
                DefaultAudioSink.this.f10131O0oooO0ooo.onUnderrun(i, j, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f10166o0O0Oo0O0O);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
    public final class C4804O0o0OO0o0O {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Handler f10203oOooOoOooO = new Handler(Looper.myLooper());

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final AudioTrack$StreamEventCallback f10204oOooooOooo;

        /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO extends AudioTrack$StreamEventCallback {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final /* synthetic */ DefaultAudioSink f10205oOooOoOooO;

            public oOooOoOooO(DefaultAudioSink defaultAudioSink) {
                this.f10205oOooOoOooO = defaultAudioSink;
            }

            public void onDataRequest(AudioTrack audioTrack, int i) {
                if (audioTrack.equals(DefaultAudioSink.this.f10135OOoOOOoO) && DefaultAudioSink.this.f10131O0oooO0ooo != null && DefaultAudioSink.this.f10163o00Oo00O) {
                    DefaultAudioSink.this.f10131O0oooO0ooo.onOffloadBufferEmptying();
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f10135OOoOOOoO) && DefaultAudioSink.this.f10131O0oooO0ooo != null && DefaultAudioSink.this.f10163o00Oo00O) {
                    DefaultAudioSink.this.f10131O0oooO0ooo.onOffloadBufferEmptying();
                }
            }
        }

        public C4804O0o0OO0o0O() {
            this.f10204oOooooOooo = new oOooOoOooO(DefaultAudioSink.this);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m8441oOooOoOooO(AudioTrack audioTrack) {
            Handler handler = this.f10203oOooOoOooO;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC1895oOooOoOooO(handler), this.f10204oOooooOooo);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m8442oOooooOooo(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f10204oOooooOooo);
            this.f10203oOooOoOooO.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AudioDeviceInfo f10207oOooOoOooO;

        public oOOoooOOoo(AudioDeviceInfo audioDeviceInfo) {
            this.f10207oOooOoOooO = audioDeviceInfo;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m8443oOooOoOooO(AudioTrack audioTrack, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
            LogSessionId logSessionIdM453oOooOoOooO = c0933o0oO0o0oO0.m453oOooOoOooO();
            if (logSessionIdM453oOooOoOooO.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM453oOooOoOooO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.DefaultAudioSink$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4806oOooooOooo {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static void m8444oOooOoOooO(AudioTrack audioTrack, @Nullable oOOoooOOoo oooooooooo) {
            audioTrack.setPreferredDevice(oooooooooo == null ? null : oooooooooo.f10207oOooOoOooO);
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ void m8371O0OooO0Ooo(AudioTrack audioTrack, p232o0ooo0oo.O0OOoO0OOo o0OOoO0OOo) {
        try {
            audioTrack.flush();
            audioTrack.release();
            o0OOoO0OOo.m17372O00ooO00oo();
            synchronized (f10114o0OOOo0OOO) {
                try {
                    int i = f10117o0Oo0o0Oo0 - 1;
                    f10117o0Oo0o0Oo0 = i;
                    if (i == 0) {
                        f10115o0OOoo0OOo.shutdown();
                        f10115o0OOoo0OOo = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            o0OOoO0OOo.m17372O00ooO00oo();
            synchronized (f10114o0OOOo0OOO) {
                try {
                    int i2 = f10117o0Oo0o0Oo0 - 1;
                    f10117o0Oo0o0Oo0 = i2;
                    if (i2 == 0) {
                        f10115o0OOoo0OOo.shutdown();
                        f10115o0OOoo0OOo = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static AudioFormat m8379Oo0OoOo0Oo(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static int m8380Oo0oOOo0oO(int i, int i2, int i3) {
        int minBufferSize = AudioTrack.getMinBufferSize(i, i2, i3);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(minBufferSize != -2);
        return minBufferSize;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static int m8381OoO0OoO0(int i, ByteBuffer byteBuffer) {
        switch (i) {
            case 5:
            case 6:
            case 18:
                return AbstractC1027oOooooOooo.m1061O000oO000o(byteBuffer);
            case 7:
            case 8:
                return OOOoOOOo.m996O000oO000o(byteBuffer);
            case 9:
                int iM1011O0o0oO0o0o = OOo0OOo0.m1011O0o0oO0o0o(AbstractC6462OooOoOooOo.m17613OoOoOoOo(byteBuffer, byteBuffer.position()));
                if (iM1011O0o0oO0o0o != -1) {
                    return iM1011O0o0oO0o0o;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            case 19:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i);
            case 14:
                int iM1070oOooooOooo = AbstractC1027oOooooOooo.m1070oOooooOooo(byteBuffer);
                if (iM1070oOooooOooo == -1) {
                    return 0;
                }
                return AbstractC1027oOooooOooo.m1065O0Oo0O0Oo0(byteBuffer, iM1070oOooooOooo) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return AbstractC1024oOoOoOoO.m1052oOoOoOoO(byteBuffer);
            case 20:
                return AbstractC1023OOoOOOoO.m1019O0O0oO0O0o(byteBuffer);
        }
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static boolean m8382Ooo00Ooo00(int i) {
        return (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 24 && i == -6) || i == -32;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static boolean m8383Ooo0oOoo0o(AudioTrack audioTrack) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static void m8384OoooOOoooO(final AudioTrack audioTrack, final p232o0ooo0oo.O0OOoO0OOo o0OOoO0OOo) {
        o0OOoO0OOo.m17373oOOoooOOoo();
        synchronized (f10114o0OOOo0OOO) {
            try {
                if (f10115o0OOoo0OOo == null) {
                    f10115o0OOoo0OOo = AbstractC6462OooOoOooOo.m17654oO0O0oO0O0("ExoPlayer:AudioTrackReleaseThread");
                }
                f10117o0Oo0o0Oo0++;
                f10115o0OOoo0OOo.execute(new Runnable() { // from class: O0oȥO0oࡐȥ.O0oooŷO0oooـŷ
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.m8371O0OooO0Ooo(audioTrack, o0OOoO0OOo);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public static void m8385o00O0o00O0(AudioTrack audioTrack, float f) {
        audioTrack.setVolume(f);
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public static void m8386o00Oo00O(AudioTrack audioTrack, float f) {
        audioTrack.setStereoVolume(f, f);
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public static int m8387o0O0Oo0O0O(AudioTrack audioTrack, ByteBuffer byteBuffer, int i) {
        return audioTrack.write(byteBuffer, i, 1);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: O000oŠO000o͗Š */
    public void mo8362O000oO000o() throws IllegalStateException {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 25) {
            flush();
            return;
        }
        this.f10128O0oOOO0oOO.m8439oOooOoOooO();
        this.f10127O0oO0O0oO0.m8439oOooOoOooO();
        if (m8402Ooo0OOoo0O()) {
            m8407o0000o0000();
            if (this.f10122O0Oo0O0Oo0.m8515O0Oo0O0Oo0()) {
                this.f10135OOoOOOoO.pause();
            }
            this.f10135OOoOOOoO.flush();
            this.f10122O0Oo0O0Oo0.m8522O0oo0O0oo0();
            com.google.android.exoplayer2.audio.oOoOoOoO oooooooo = this.f10122O0Oo0O0Oo0;
            AudioTrack audioTrack = this.f10135OOoOOOoO;
            O0O0oO0O0o o0O0oO0O0o = this.f10134OOo0OOo0;
            oooooooo.m8523O0oooO0ooo(audioTrack, o0O0oO0O0o.f10188oOoOoOoO == 2, o0O0oO0O0o.f10184O0O0oO0O0o, o0O0oO0O0o.f10187oOOoooOOoo, o0O0oO0O0o.f10185O0OOoO0OOo);
            this.f10148Ooo00Ooo00 = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: O00ooťO00ooӂť */
    public void mo8363O00ooO00oo(C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        this.f10132O0ooO0oo = c0933o0oO0o0oO0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo8364O0O0oO0O0o(AudioSink.oOooOoOooO oooooooooo) {
        this.f10131O0oooO0ooo = oooooooooo;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: O0OOoŨO0OOoચŨ */
    public int mo8365O0OOoO0OOo(C4857o0o0o0o0 c4857o0o0o0o0) {
        if (!"audio/raw".equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            return ((this.f10167o0O0oo0O0o || !m8414o00ooo00oo(c4857o0o0o0o0, this.f10136Oo00oOo00o)) && !this.f10171oOooOoOooO.m980O0OOoO0OOo(c4857o0o0o0o0)) ? 0 : 2;
        }
        if (AbstractC6462OooOoOooOo.m17643o0o0Oo0o0O(c4857o0o0o0o0.f10933OoO0OOoO0O)) {
            int i = c4857o0o0o0o0.f10933OoO0OOoO0O;
            return (i == 2 || (this.f10170oOoOoOoO && i == 4)) ? 2 : 1;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultAudioSink", "Invalid PCM encoding: " + c4857o0o0o0o0.f10933OoO0OOoO0O);
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8366O0Oo0O0Oo0(C4857o0o0o0o0 c4857o0o0o0o0, int i, int[] iArr) throws AudioSink.ConfigurationException {
        AudioProcessor[] audioProcessorArr;
        int i2;
        int iIntValue;
        int iIntValue2;
        int i3;
        int iM17628o00Ooo00Oo;
        int iM17628o00Ooo00Oo2;
        int i4;
        int bufferSizeInBytes;
        int[] iArr2;
        if ("audio/raw".equals(c4857o0o0o0o0.f10920O0oOOO0oOO)) {
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(AbstractC6462OooOoOooOo.m17643o0o0Oo0o0O(c4857o0o0o0o0.f10933OoO0OOoO0O));
            iM17628o00Ooo00Oo = AbstractC6462OooOoOooOo.m17628o00Ooo00Oo(c4857o0o0o0o0.f10933OoO0OOoO0O, c4857o0o0o0o0.f10935OoO0OoO0);
            audioProcessorArr = m8413o00o0o00o0(c4857o0o0o0o0.f10933OoO0OOoO0O) ? this.f10120O0O0oO0O0o : this.f10119O00ooO00oo;
            this.f10118O000oO000o.m8507O0OooO0Ooo(c4857o0o0o0o0.f10936OoOO0OoOO0, c4857o0o0o0o0.f10939OoOoOoOo);
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 && c4857o0o0o0o0.f10935OoO0OoO0 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i5 = 0; i5 < 6; i5++) {
                    iArr2[i5] = i5;
                }
            } else {
                iArr2 = iArr;
            }
            this.f10169oOOoooOOoo.m8446O0OOoO0OOo(iArr2);
            AudioProcessor.oOooOoOooO oooooooooo = new AudioProcessor.oOooOoOooO(c4857o0o0o0o0.f10934OoO0oOoO0o, c4857o0o0o0o0.f10935OoO0OoO0, c4857o0o0o0o0.f10933OoO0OOoO0O);
            for (AudioProcessor audioProcessor : audioProcessorArr) {
                try {
                    AudioProcessor.oOooOoOooO ooooooooooMo8361oOooOoOooO = audioProcessor.mo8361oOooOoOooO(oooooooooo);
                    if (audioProcessor.isActive()) {
                        oooooooooo = ooooooooooMo8361oOooOoOooO;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e) {
                    throw new AudioSink.ConfigurationException(e, c4857o0o0o0o0);
                }
            }
            iIntValue = oooooooooo.f10111oOoOoOoO;
            i2 = oooooooooo.f10112oOooOoOooO;
            iIntValue2 = AbstractC6462OooOoOooOo.m17607OoO0OOoO0O(oooooooooo.f10113oOooooOooo);
            iM17628o00Ooo00Oo2 = AbstractC6462OooOoOooOo.m17628o00Ooo00Oo(iIntValue, oooooooooo.f10113oOooooOooo);
            i3 = 0;
        } else {
            audioProcessorArr = new AudioProcessor[0];
            i2 = c4857o0o0o0o0.f10934OoO0oOoO0o;
            if (m8414o00ooo00oo(c4857o0o0o0o0, this.f10136Oo00oOo00o)) {
                iIntValue = p232o0ooo0oo.OOo0OOo0.m17436oOooooOooo((String) AbstractC6466oOooOoOooO.m17693O000oO000o(c4857o0o0o0o0.f10920O0oOOO0oOO), c4857o0o0o0o0.f10917O0o0OO0o0O);
                iIntValue2 = AbstractC6462OooOoOooOo.m17607OoO0OOoO0O(c4857o0o0o0o0.f10935OoO0OoO0);
                iM17628o00Ooo00Oo = -1;
                iM17628o00Ooo00Oo2 = -1;
                i3 = 1;
            } else {
                Pair pairM979O00ooO00oo = this.f10171oOooOoOooO.m979O00ooO00oo(c4857o0o0o0o0);
                if (pairM979O00ooO00oo == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + c4857o0o0o0o0, c4857o0o0o0o0);
                }
                iIntValue = ((Integer) pairM979O00ooO00oo.first).intValue();
                iIntValue2 = ((Integer) pairM979O00ooO00oo.second).intValue();
                i3 = 2;
                iM17628o00Ooo00Oo = -1;
                iM17628o00Ooo00Oo2 = -1;
            }
        }
        int i6 = iIntValue;
        int i7 = iIntValue2;
        if (i6 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i3 + ") for: " + c4857o0o0o0o0, c4857o0o0o0o0);
        }
        if (i7 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i3 + ") for: " + c4857o0o0o0o0, c4857o0o0o0o0);
        }
        if (i != 0) {
            bufferSizeInBytes = i;
            i4 = i2;
        } else {
            i4 = i2;
            bufferSizeInBytes = this.f10129O0oOoO0oOo.getBufferSizeInBytes(m8380Oo0oOOo0oO(i2, i7, i6), i6, i3, iM17628o00Ooo00Oo2 != -1 ? iM17628o00Ooo00Oo2 : 1, i4, c4857o0o0o0o0.f10916O0o00O0o00, this.f10124O0o00O0o00 ? 8.0d : 1.0d);
        }
        this.f10167o0O0oo0O0o = false;
        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(c4857o0o0o0o0, iM17628o00Ooo00Oo, i3, iM17628o00Ooo00Oo2, i4, i7, i6, bufferSizeInBytes, audioProcessorArr);
        if (m8402Ooo0OOoo0O()) {
            this.f10133OOOoOOOo = o0O0oO0O0o;
        } else {
            this.f10134OOo0OOo0 = o0O0oO0O0o;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final long m8388O0oooO0ooo(long j) {
        while (!this.f10123O0OooO0Ooo.isEmpty() && j >= ((O0Oo0O0Oo0) this.f10123O0OooO0Ooo.getFirst()).f10194oOOoooOOoo) {
            this.f10138Oo0OoOo0Oo = (O0Oo0O0Oo0) this.f10123O0OooO0Ooo.remove();
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f10138Oo0OoOo0Oo;
        long j2 = j - o0Oo0O0Oo0.f10194oOOoooOOoo;
        if (o0Oo0O0Oo0.f10196oOooOoOooO.equals(C4906oo0O0oo0O0.f11395O0O0oO0O0o)) {
            return this.f10138Oo0OoOo0Oo.f10195oOoOoOoO + j2;
        }
        if (this.f10123O0OooO0Ooo.isEmpty()) {
            return this.f10138Oo0OoOo0Oo.f10195oOoOoOoO + this.f10172oOooooOooo.getMediaDuration(j2);
        }
        O0Oo0O0Oo0 o0Oo0O0Oo02 = (O0Oo0O0Oo0) this.f10123O0OooO0Ooo.getFirst();
        return o0Oo0O0Oo02.f10195oOoOoOoO - AbstractC6462OooOoOooOo.m17624o000oo000o(o0Oo0O0Oo02.f10194oOOoooOOoo - j, this.f10138Oo0OoOo0Oo.f10196oOooOoOooO.f11401oOOoooOOoo);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m8389O0ooO0oo(long j) {
        C4906oo0O0oo0O0 c4906oo0O0oo0O0Mo984oOooOoOooO = m8412o00Ooo00Oo() ? this.f10172oOooooOooo.mo984oOooOoOooO(m8395Oo0o0Oo0o0()) : C4906oo0O0oo0O0.f11395O0O0oO0O0o;
        boolean zApplySkipSilenceEnabled = m8412o00Ooo00Oo() ? this.f10172oOooooOooo.applySkipSilenceEnabled(m8398OoOO0OoOO0()) : false;
        this.f10123O0OooO0Ooo.add(new O0Oo0O0Oo0(c4906oo0O0oo0O0Mo984oOooOoOooO, zApplySkipSilenceEnabled, Math.max(0L, j), this.f10134OOo0OOo0.m8432O0OOoO0OOo(m8399OoOoOOoOoO())));
        m8411o00OOo00OO();
        AudioSink.oOooOoOooO oooooooooo = this.f10131O0oooO0ooo;
        if (oooooooooo != null) {
            oooooooooo.onSkipSilenceEnabledChanged(zApplySkipSilenceEnabled);
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final long m8390OOOoOOOo(long j) {
        return j + this.f10134OOo0OOo0.m8432O0OOoO0OOo(this.f10172oOooooOooo.getSkippedOutputFrameCount());
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final AudioTrack m8391OOo0OOo0(O0O0oO0O0o o0O0oO0O0o) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackM8437oOooOoOooO = o0O0oO0O0o.m8437oOooOoOooO(this.f10173oo000oo000, this.f10136Oo00oOo00o, this.f10162o00Ooo00Oo);
            InterfaceC4786O0oooO0ooo.oOooOoOooO oooooooooo = this.f10130O0oo0O0oo0;
            if (oooooooooo == null) {
                return audioTrackM8437oOooOoOooO;
            }
            oooooooooo.m8336O0Oo0O0Oo0(m8383Ooo0oOoo0o(audioTrackM8437oOooOoOooO));
            return audioTrackM8437oOooOoOooO;
        } catch (AudioSink.InitializationException e) {
            AudioSink.oOooOoOooO oooooooooo2 = this.f10131O0oooO0ooo;
            if (oooooooooo2 != null) {
                oooooooooo2.onAudioSinkError(e);
            }
            throw e;
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final AudioTrack m8392OOoOOOoO() throws AudioSink.InitializationException {
        try {
            return m8391OOo0OOo0((O0O0oO0O0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10134OOo0OOo0));
        } catch (AudioSink.InitializationException e) {
            O0O0oO0O0o o0O0oO0O0o = this.f10134OOo0OOo0;
            if (o0O0oO0O0o.f10185O0OOoO0OOo > 1000000) {
                O0O0oO0O0o o0O0oO0O0oM8436oOoOoOoO = o0O0oO0O0o.m8436oOoOoOoO(1000000);
                try {
                    AudioTrack audioTrackM8391OOo0OOo0 = m8391OOo0OOo0(o0O0oO0O0oM8436oOoOoOoO);
                    this.f10134OOo0OOo0 = o0O0oO0O0oM8436oOoOoOoO;
                    return audioTrackM8391OOo0OOo0;
                } catch (AudioSink.InitializationException e2) {
                    e.addSuppressed(e2);
                    m8403OooOoOooOo();
                    throw e;
                }
            }
            m8403OooOoOooOo();
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m8393Oo00oOo00o() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.f10157o000Oo000O
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.f10157o000Oo000O = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.f10157o000Oo000O
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.f10151OooOoOooOo
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.queueEndOfStream()
        L1f:
            r9.m8406OoooOooo(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.f10157o000Oo000O
            int r0 = r0 + r1
            r9.f10157o000Oo000O = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.f10153OoooOOoooO
            if (r0 == 0) goto L3b
            r9.m8416oo000oo000(r0, r7)
            java.nio.ByteBuffer r0 = r9.f10153OoooOOoooO
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.f10157o000Oo000O = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.m8393Oo00oOo00o():boolean");
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m8394Oo0OOOo0OO() {
        int i = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.f10151OooOoOooOo;
            if (i >= audioProcessorArr.length) {
                return;
            }
            AudioProcessor audioProcessor = audioProcessorArr[i];
            audioProcessor.flush();
            this.f10152Oooo0Oooo0[i] = audioProcessor.getOutput();
            i++;
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final C4906oo0O0oo0O0 m8395Oo0o0Oo0o0() {
        return m8397OoO0oOoO0o().f10196oOooOoOooO;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final int m8396OoO0OOoO0O(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i == 30 && AbstractC6462OooOoOooOo.f17700oOOoooOOoo.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 m8397OoO0oOoO0o() {
        O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f10137Oo0OOOo0OO;
        return o0Oo0O0Oo0 != null ? o0Oo0O0Oo0 : !this.f10123O0OooO0Ooo.isEmpty() ? (O0Oo0O0Oo0) this.f10123O0OooO0Ooo.getLast() : this.f10138Oo0OoOo0Oo;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean m8398OoOO0OoOO0() {
        return m8397OoO0oOoO0o().f10197oOooooOooo;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final long m8399OoOoOOoOoO() {
        return this.f10134OOo0OOo0.f10188oOoOoOoO == 0 ? this.f10144OoOO0OoOO0 / r0.f10187oOOoooOOoo : this.f10147OoOoOoOo;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final boolean m8400OoOooOoOoo() throws AudioSink.InitializationException {
        C0933o0oO0o0oO0 c0933o0oO0o0oO0;
        if (!this.f10121O0OOoO0OOo.m17371O000oO000o()) {
            return false;
        }
        AudioTrack audioTrackM8392OOoOOOoO = m8392OOoOOOoO();
        this.f10135OOoOOOoO = audioTrackM8392OOoOOOoO;
        if (m8383Ooo0oOoo0o(audioTrackM8392OOoOOOoO)) {
            m8405OooooOoooo(this.f10135OOoOOOoO);
            if (this.f10125O0o0OO0o0O != 3) {
                AudioTrack audioTrack = this.f10135OOoOOOoO;
                C4857o0o0o0o0 c4857o0o0o0o0 = this.f10134OOo0OOo0.f10189oOooOoOooO;
                audioTrack.setOffloadDelayPadding(c4857o0o0o0o0.f10936OoOO0OoOO0, c4857o0o0o0o0.f10939OoOoOoOo);
            }
        }
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i >= 31 && (c0933o0oO0o0oO0 = this.f10132O0ooO0oo) != null) {
            oOoOoOoO.m8443oOooOoOooO(this.f10135OOoOOOoO, c0933o0oO0o0oO0);
        }
        this.f10162o00Ooo00Oo = this.f10135OOoOOOoO.getAudioSessionId();
        com.google.android.exoplayer2.audio.oOoOoOoO oooooooo = this.f10122O0Oo0O0Oo0;
        AudioTrack audioTrack2 = this.f10135OOoOOOoO;
        O0O0oO0O0o o0O0oO0O0o = this.f10134OOo0OOo0;
        oooooooo.m8523O0oooO0ooo(audioTrack2, o0O0oO0O0o.f10188oOoOoOoO == 2, o0O0oO0O0o.f10184O0O0oO0O0o, o0O0oO0O0o.f10187oOOoooOOoo, o0O0oO0O0o.f10185O0OOoO0OOo);
        m8409o000oo000o();
        int i2 = this.f10164o00o0o00o0.f1230oOooOoOooO;
        if (i2 != 0) {
            this.f10135OOoOOOoO.attachAuxEffect(i2);
            this.f10135OOoOOOoO.setAuxEffectSendLevel(this.f10164o00o0o00o0.f1231oOooooOooo);
        }
        oOOoooOOoo oooooooooo = this.f10165o00ooo00oo;
        if (oooooooooo != null && i >= 23) {
            C4806oOooooOooo.m8444oOooOoOooO(this.f10135OOoOOOoO, oooooooooo);
        }
        this.f10148Ooo00Ooo00 = true;
        return true;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final long m8401OoOoOoOo() {
        return this.f10134OOo0OOo0.f10188oOoOoOoO == 0 ? this.f10142OoO0oOoO0o / r0.f10190oOooooOooo : this.f10141OoO0OOoO0O;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final boolean m8402Ooo0OOoo0O() {
        return this.f10135OOoOOOoO != null;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final void m8403OooOoOooOo() {
        if (this.f10134OOo0OOo0.m8434O0o0OO0o0O()) {
            this.f10167o0O0oo0O0o = true;
        }
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void m8404Oooo0Oooo0() throws IllegalStateException {
        if (this.f10160o00O0o00O0) {
            return;
        }
        this.f10160o00O0o00O0 = true;
        this.f10122O0Oo0O0Oo0.m8513O0O0oO0O0o(m8399OoOoOOoOoO());
        this.f10135OOoOOOoO.stop();
        this.f10143OoO0OoO0 = 0;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final void m8405OooooOoooo(AudioTrack audioTrack) {
        if (this.f10126O0o0oO0o0o == null) {
            this.f10126O0o0oO0o0o = new C4804O0o0OO0o0O();
        }
        this.f10126O0o0oO0o0o.m8441oOooOoOooO(audioTrack);
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final void m8406OoooOooo(long j) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.f10151OooOoOooOo.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.f10152Oooo0Oooo0[i - 1];
            } else {
                byteBuffer = this.f10155OoooOooo;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f10108oOooOoOooO;
                }
            }
            if (i == length) {
                m8416oo000oo000(byteBuffer, j);
            } else {
                AudioProcessor audioProcessor = this.f10151OooOoOooOo[i];
                if (i > this.f10157o000Oo000O) {
                    audioProcessor.queueInput(byteBuffer);
                }
                ByteBuffer output = audioProcessor.getOutput();
                this.f10152Oooo0Oooo0[i] = output;
                if (output.hasRemaining()) {
                    i++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i--;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() throws IllegalStateException {
        if (this.f10173oo000oo000) {
            this.f10173oo000oo000 = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void enableTunnelingV21() throws IllegalStateException {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10161o00OOo00OO);
        if (this.f10173oo000oo000) {
            return;
        }
        this.f10173oo000oo000 = true;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() throws IllegalStateException {
        if (m8402Ooo0OOoo0O()) {
            m8407o0000o0000();
            if (this.f10122O0Oo0O0Oo0.m8515O0Oo0O0Oo0()) {
                this.f10135OOoOOOoO.pause();
            }
            if (m8383Ooo0oOoo0o(this.f10135OOoOOOoO)) {
                ((C4804O0o0OO0o0O) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10126O0o0oO0o0o)).m8442oOooooOooo(this.f10135OOoOOOoO);
            }
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 && !this.f10161o00OOo00OO) {
                this.f10162o00Ooo00Oo = 0;
            }
            O0O0oO0O0o o0O0oO0O0o = this.f10133OOOoOOOo;
            if (o0O0oO0O0o != null) {
                this.f10134OOo0OOo0 = o0O0oO0O0o;
                this.f10133OOOoOOOo = null;
            }
            this.f10122O0Oo0O0Oo0.m8522O0oo0O0oo0();
            m8384OoooOOoooO(this.f10135OOoOOOoO, this.f10121O0OOoO0OOo);
            this.f10135OOoOOOoO = null;
        }
        this.f10128O0oOOO0oOO.m8439oOooOoOooO();
        this.f10127O0oO0O0oO0.m8439oOooOoOooO();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean z) {
        if (!m8402Ooo0OOoo0O() || this.f10148Ooo00Ooo00) {
            return Long.MIN_VALUE;
        }
        return m8390OOOoOOOo(m8388O0oooO0ooo(Math.min(this.f10122O0Oo0O0Oo0.m8528oOOoooOOoo(z), this.f10134OOo0OOo0.m8432O0OOoO0OOo(m8399OoOoOOoOoO()))));
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public C4906oo0O0oo0O0 getPlaybackParameters() {
        return this.f10124O0o00O0o00 ? this.f10139Oo0o0Oo0o0 : m8395Oo0o0Oo0o0();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean handleBuffer(ByteBuffer byteBuffer, long j, int i) throws Exception {
        ByteBuffer byteBuffer2 = this.f10155OoooOooo;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f10133OOOoOOOo != null) {
            if (!m8393Oo00oOo00o()) {
                return false;
            }
            if (this.f10133OOOoOOOo.m8438oOooooOooo(this.f10134OOo0OOo0)) {
                this.f10134OOo0OOo0 = this.f10133OOOoOOOo;
                this.f10133OOOoOOOo = null;
                if (m8383Ooo0oOoo0o(this.f10135OOoOOOoO) && this.f10125O0o0OO0o0O != 3) {
                    if (this.f10135OOoOOOoO.getPlayState() == 3) {
                        this.f10135OOoOOOoO.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.f10135OOoOOOoO;
                    C4857o0o0o0o0 c4857o0o0o0o0 = this.f10134OOo0OOo0.f10189oOooOoOooO;
                    audioTrack.setOffloadDelayPadding(c4857o0o0o0o0.f10936OoOO0OoOO0, c4857o0o0o0o0.f10939OoOoOoOo);
                    this.f10168o0OO0o0OO0 = true;
                }
            } else {
                m8404Oooo0Oooo0();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            m8389O0ooO0oo(j);
        }
        if (!m8402Ooo0OOoo0O()) {
            try {
                if (!m8400OoOooOoOoo()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e) {
                if (e.isRecoverable) {
                    throw e;
                }
                this.f10127O0oO0O0oO0.m8440oOooooOooo(e);
                return false;
            }
        }
        this.f10127O0oO0O0oO0.m8439oOooOoOooO();
        if (this.f10148Ooo00Ooo00) {
            this.f10149Ooo0OOoo0O = Math.max(0L, j);
            this.f10146OoOooOoOoo = false;
            this.f10148Ooo00Ooo00 = false;
            if (this.f10124O0o00O0o00 && AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 23) {
                m8408o000Oo000O(this.f10139Oo0o0Oo0o0);
            }
            m8389O0ooO0oo(j);
            if (this.f10163o00Oo00O) {
                play();
            }
        }
        if (!this.f10122O0Oo0O0Oo0.m8517O0o00O0o00(m8399OoOoOOoOoO())) {
            return false;
        }
        if (this.f10155OoooOooo == null) {
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            O0O0oO0O0o o0O0oO0O0o = this.f10134OOo0OOo0;
            if (o0O0oO0O0o.f10188oOoOoOoO != 0 && this.f10145OoOoOOoOoO == 0) {
                int iM8381OoO0OoO0 = m8381OoO0OoO0(o0O0oO0O0o.f10184O0O0oO0O0o, byteBuffer);
                this.f10145OoOoOOoOoO = iM8381OoO0OoO0;
                if (iM8381OoO0OoO0 == 0) {
                    return true;
                }
            }
            if (this.f10137Oo0OOOo0OO != null) {
                if (!m8393Oo00oOo00o()) {
                    return false;
                }
                m8389O0ooO0oo(j);
                this.f10137Oo0OOOo0OO = null;
            }
            long jM8433O0o00O0o00 = this.f10149Ooo0OOoo0O + this.f10134OOo0OOo0.m8433O0o00O0o00(m8401OoOoOoOo() - this.f10118O000oO000o.m8505O0OOoO0OOo());
            if (!this.f10146OoOooOoOoo && Math.abs(jM8433O0o00O0o00 - j) > 200000) {
                AudioSink.oOooOoOooO oooooooooo = this.f10131O0oooO0ooo;
                if (oooooooooo != null) {
                    oooooooooo.onAudioSinkError(new AudioSink.UnexpectedDiscontinuityException(j, jM8433O0o00O0o00));
                }
                this.f10146OoOooOoOoo = true;
            }
            if (this.f10146OoOooOoOoo) {
                if (!m8393Oo00oOo00o()) {
                    return false;
                }
                long j2 = j - jM8433O0o00O0o00;
                this.f10149Ooo0OOoo0O += j2;
                this.f10146OoOooOoOoo = false;
                m8389O0ooO0oo(j);
                AudioSink.oOooOoOooO oooooooooo2 = this.f10131O0oooO0ooo;
                if (oooooooooo2 != null && j2 != 0) {
                    oooooooooo2.onPositionDiscontinuity();
                }
            }
            if (this.f10134OOo0OOo0.f10188oOoOoOoO == 0) {
                this.f10142OoO0oOoO0o += byteBuffer.remaining();
            } else {
                this.f10141OoO0OOoO0O += this.f10145OoOoOOoOoO * i;
            }
            this.f10155OoooOooo = byteBuffer;
            this.f10154OooooOoooo = i;
        }
        m8406OoooOooo(j);
        if (!this.f10155OoooOooo.hasRemaining()) {
            this.f10155OoooOooo = null;
            this.f10154OooooOoooo = 0;
            return true;
        }
        if (!this.f10122O0Oo0O0Oo0.m8516O0OooO0Ooo(m8399OoOoOOoOoO())) {
            return false;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
        this.f10146OoOooOoOoo = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
        return m8402Ooo0OOoo0O() && this.f10122O0Oo0O0Oo0.m8514O0OOoO0OOo(m8399OoOoOOoOoO());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
        if (m8402Ooo0OOoo0O()) {
            return this.f10158o000oo000o && !hasPendingData();
        }
        return true;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m8407o0000o0000() {
        this.f10142OoO0oOoO0o = 0L;
        this.f10141OoO0OOoO0O = 0L;
        this.f10144OoOO0OoOO0 = 0L;
        this.f10147OoOoOoOo = 0L;
        this.f10168o0OO0o0OO0 = false;
        this.f10145OoOoOOoOoO = 0;
        this.f10138Oo0OoOo0Oo = new O0Oo0O0Oo0(m8395Oo0o0Oo0o0(), m8398OoOO0OoOO0(), 0L, 0L);
        this.f10149Ooo0OOoo0O = 0L;
        this.f10137Oo0OOOo0OO = null;
        this.f10123O0OooO0Ooo.clear();
        this.f10155OoooOooo = null;
        this.f10154OooooOoooo = 0;
        this.f10153OoooOOoooO = null;
        this.f10160o00O0o00O0 = false;
        this.f10158o000oo000o = false;
        this.f10157o000Oo000O = -1;
        this.f10140Oo0oOOo0oO = null;
        this.f10143OoO0OoO0 = 0;
        this.f10118O000oO000o.m8506O0Oo0O0Oo0();
        m8394Oo0OOOo0OO();
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public final void m8408o000Oo000O(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        if (m8402Ooo0OOoo0O()) {
            try {
                this.f10135OOoOOOoO.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(c4906oo0O0oo0O0.f11401oOOoooOOoo).setPitch(c4906oo0O0oo0O0.f11399O000oO000o).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("DefaultAudioSink", "Failed to set playback params", e);
            }
            c4906oo0O0oo0O0 = new C4906oo0O0oo0O0(this.f10135OOoOOOoO.getPlaybackParams().getSpeed(), this.f10135OOoOOOoO.getPlaybackParams().getPitch());
            this.f10122O0Oo0O0Oo0.m8525OOOoOOOo(c4906oo0O0oo0O0.f11401oOOoooOOoo);
        }
        this.f10139Oo0o0Oo0o0 = c4906oo0O0oo0O0;
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final void m8409o000oo000o() {
        if (m8402Ooo0OOoo0O()) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 21) {
                m8385o00O0o00O0(this.f10135OOoOOOoO, this.f10150Ooo0oOoo0o);
            } else {
                m8386o00Oo00O(this.f10135OOoOOOoO, this.f10150Ooo0oOoo0o);
            }
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final void m8410o000o000(C4906oo0O0oo0O0 c4906oo0O0oo0O0, boolean z) {
        O0Oo0O0Oo0 o0Oo0O0Oo0M8397OoO0oOoO0o = m8397OoO0oOoO0o();
        if (c4906oo0O0oo0O0.equals(o0Oo0O0Oo0M8397OoO0oOoO0o.f10196oOooOoOooO) && z == o0Oo0O0Oo0M8397OoO0oOoO0o.f10197oOooooOooo) {
            return;
        }
        O0Oo0O0Oo0 o0Oo0O0Oo0 = new O0Oo0O0Oo0(c4906oo0O0oo0O0, z, -9223372036854775807L, -9223372036854775807L);
        if (m8402Ooo0OOoo0O()) {
            this.f10137Oo0OOOo0OO = o0Oo0O0Oo0;
        } else {
            this.f10138Oo0OoOo0Oo = o0Oo0O0Oo0;
        }
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public final void m8411o00OOo00OO() {
        AudioProcessor[] audioProcessorArr = this.f10134OOo0OOo0.f10186O0Oo0O0Oo0;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.f10151OooOoOooOo = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.f10152Oooo0Oooo0 = new ByteBuffer[size];
        m8394Oo0OOOo0OO();
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final boolean m8412o00Ooo00Oo() {
        return (this.f10173oo000oo000 || !"audio/raw".equals(this.f10134OOo0OOo0.f10189oOooOoOooO.f10920O0oOOO0oOO) || m8413o00o0o00o0(this.f10134OOo0OOo0.f10189oOooOoOooO.f10933OoO0OOoO0O)) ? false : true;
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final boolean m8413o00o0o00o0(int i) {
        return this.f10170oOoOoOoO && AbstractC6462OooOoOooOo.m17644o0o0o0o0(i);
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final boolean m8414o00ooo00oo(C4857o0o0o0o0 c4857o0o0o0o0, C4810oOooOoOooO c4810oOooOoOooO) {
        int iM17436oOooooOooo;
        int iM17607OoO0OOoO0O;
        int iM8396OoO0OOoO0O;
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 29 || this.f10125O0o0OO0o0O == 0 || (iM17436oOooooOooo = p232o0ooo0oo.OOo0OOo0.m17436oOooooOooo((String) AbstractC6466oOooOoOooO.m17693O000oO000o(c4857o0o0o0o0.f10920O0oOOO0oOO), c4857o0o0o0o0.f10917O0o0OO0o0O)) == 0 || (iM17607OoO0OOoO0O = AbstractC6462OooOoOooOo.m17607OoO0OOoO0O(c4857o0o0o0o0.f10935OoO0OoO0)) == 0 || (iM8396OoO0OOoO0O = m8396OoO0OOoO0O(m8379Oo0OoOo0Oo(c4857o0o0o0o0.f10934OoO0oOoO0o, iM17607OoO0OOoO0O, iM17436oOooooOooo), c4810oOooOoOooO.m8533oOooooOooo().f10329oOooOoOooO)) == 0) {
            return false;
        }
        if (iM8396OoO0OOoO0O == 1) {
            return ((c4857o0o0o0o0.f10936OoOO0OoOO0 != 0 || c4857o0o0o0o0.f10939OoOoOoOo != 0) && (this.f10125O0o0OO0o0O == 1)) ? false : true;
        }
        if (iM8396OoO0OOoO0O == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters */
    public final int m8415o0O0oo0O0o(AudioTrack audioTrack, ByteBuffer byteBuffer, int i, long j) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26) {
            return audioTrack.write(byteBuffer, i, 1, j * 1000);
        }
        if (this.f10140Oo0oOOo0oO == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f10140Oo0oOOo0oO = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f10140Oo0oOOo0oO.putInt(1431633921);
        }
        if (this.f10143OoO0OoO0 == 0) {
            this.f10140Oo0oOOo0oO.putInt(4, i);
            this.f10140Oo0oOOo0oO.putLong(8, j * 1000);
            this.f10140Oo0oOOo0oO.position(0);
            this.f10143OoO0OoO0 = i;
        }
        int iRemaining = this.f10140Oo0oOOo0oO.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f10140Oo0oOOo0oO, iRemaining, 1);
            if (iWrite < 0) {
                this.f10143OoO0OoO0 = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM8387o0O0Oo0O0O = m8387o0O0Oo0O0O(audioTrack, byteBuffer, i);
        if (iM8387o0O0Oo0O0O < 0) {
            this.f10143OoO0OoO0 = 0;
            return iM8387o0O0Oo0O0O;
        }
        this.f10143OoO0OoO0 -= iM8387o0O0Oo0O0O;
        return iM8387o0O0Oo0O0O;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: oOOooşoOOooವş */
    public void mo8367oOOoooOOoo(O0ooO0oo o0ooO0oo) {
        if (this.f10164o00o0o00o0.equals(o0ooO0oo)) {
            return;
        }
        int i = o0ooO0oo.f1230oOooOoOooO;
        float f = o0ooO0oo.f1231oOooooOooo;
        AudioTrack audioTrack = this.f10135OOoOOOoO;
        if (audioTrack != null) {
            if (this.f10164o00o0o00o0.f1230oOooOoOooO != i) {
                audioTrack.attachAuxEffect(i);
            }
            if (i != 0) {
                this.f10135OOoOOOoO.setAuxEffectSendLevel(f);
            }
        }
        this.f10164o00o0o00o0 = o0ooO0oo;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo8368oOoOoOoO(C4810oOooOoOooO c4810oOooOoOooO) throws IllegalStateException {
        if (this.f10136Oo00oOo00o.equals(c4810oOooOoOooO)) {
            return;
        }
        this.f10136Oo00oOo00o = c4810oOooOoOooO;
        if (this.f10173oo000oo000) {
            return;
        }
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo8369oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0) {
        return mo8365O0OOoO0OOo(c4857o0o0o0o0) != 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo8370oOooooOooo(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        C4906oo0O0oo0O0 c4906oo0O0oo0O02 = new C4906oo0O0oo0O0(AbstractC6462OooOoOooOo.m17594O0oOOO0oOO(c4906oo0O0oo0O0.f11401oOOoooOOoo, 0.1f, 8.0f), AbstractC6462OooOoOooOo.m17594O0oOOO0oOO(c4906oo0O0oo0O0.f11399O000oO000o, 0.1f, 8.0f));
        if (!this.f10124O0o00O0o00 || AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23) {
            m8410o000o000(c4906oo0O0oo0O02, m8398OoOO0OoOO0());
        } else {
            m8408o000Oo000O(c4906oo0O0oo0O02);
        }
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public final void m8416oo000oo000(ByteBuffer byteBuffer, long j) throws Exception {
        DefaultAudioSink defaultAudioSink;
        ByteBuffer byteBuffer2;
        int iM8387o0O0Oo0O0O;
        AudioSink.oOooOoOooO oooooooooo;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer3 = this.f10153OoooOOoooO;
            if (byteBuffer3 != null) {
                AbstractC6466oOooOoOooO.m17701oOooOoOooO(byteBuffer3 == byteBuffer);
            } else {
                this.f10153OoooOOoooO = byteBuffer;
                if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.f10156o0000o0000;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.f10156o0000o0000 = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.f10156o0000o0000, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.f10159o000o000 = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21) {
                int iM8529oOoOoOoO = this.f10122O0Oo0O0Oo0.m8529oOoOoOoO(this.f10144OoOO0OoOO0);
                if (iM8529oOoOoOoO > 0) {
                    iM8387o0O0Oo0O0O = this.f10135OOoOOOoO.write(this.f10156o0000o0000, this.f10159o000o000, Math.min(iRemaining2, iM8529oOoOoOoO));
                    if (iM8387o0O0Oo0O0O > 0) {
                        this.f10159o000o000 += iM8387o0O0Oo0O0O;
                        byteBuffer.position(byteBuffer.position() + iM8387o0O0Oo0O0O);
                    }
                } else {
                    iM8387o0O0Oo0O0O = 0;
                }
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
            } else if (this.f10173oo000oo000) {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(j != -9223372036854775807L);
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iM8387o0O0Oo0O0O = defaultAudioSink.m8415o0O0oo0O0o(this.f10135OOoOOOoO, byteBuffer2, iRemaining2, j);
            } else {
                defaultAudioSink = this;
                byteBuffer2 = byteBuffer;
                iM8387o0O0Oo0O0O = m8387o0O0Oo0O0O(defaultAudioSink.f10135OOoOOOoO, byteBuffer2, iRemaining2);
            }
            defaultAudioSink.f10166o0O0Oo0O0O = SystemClock.elapsedRealtime();
            if (iM8387o0O0Oo0O0O < 0) {
                AudioSink.WriteException writeException = new AudioSink.WriteException(iM8387o0O0Oo0O0O, defaultAudioSink.f10134OOo0OOo0.f10189oOooOoOooO, m8382Ooo00Ooo00(iM8387o0O0Oo0O0O) && defaultAudioSink.f10147OoOoOoOo > 0);
                AudioSink.oOooOoOooO oooooooooo2 = defaultAudioSink.f10131O0oooO0ooo;
                if (oooooooooo2 != null) {
                    oooooooooo2.onAudioSinkError(writeException);
                }
                if (writeException.isRecoverable) {
                    throw writeException;
                }
                defaultAudioSink.f10128O0oOOO0oOO.m8440oOooooOooo(writeException);
                return;
            }
            defaultAudioSink.f10128O0oOOO0oOO.m8439oOooOoOooO();
            if (m8383Ooo0oOoo0o(defaultAudioSink.f10135OOoOOOoO)) {
                if (defaultAudioSink.f10147OoOoOoOo > 0) {
                    defaultAudioSink.f10168o0OO0o0OO0 = false;
                }
                if (defaultAudioSink.f10163o00Oo00O && (oooooooooo = defaultAudioSink.f10131O0oooO0ooo) != null && iM8387o0O0Oo0O0O < iRemaining2 && !defaultAudioSink.f10168o0OO0o0OO0) {
                    oooooooooo.onOffloadBufferFull();
                }
            }
            int i = defaultAudioSink.f10134OOo0OOo0.f10188oOoOoOoO;
            if (i == 0) {
                defaultAudioSink.f10144OoOO0OoOO0 += iM8387o0O0Oo0O0O;
            }
            if (iM8387o0O0Oo0O0O == iRemaining2) {
                if (i != 0) {
                    AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(byteBuffer2 == defaultAudioSink.f10155OoooOooo);
                    defaultAudioSink.f10147OoOoOoOo += defaultAudioSink.f10145OoOoOOoOoO * defaultAudioSink.f10154OooooOoooo;
                }
                defaultAudioSink.f10153OoooOOoooO = null;
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() throws IllegalStateException {
        this.f10163o00Oo00O = false;
        if (m8402Ooo0OOoo0O() && this.f10122O0Oo0O0Oo0.m8521O0oOoO0oOo()) {
            this.f10135OOoOOOoO.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() throws IllegalStateException {
        this.f10163o00Oo00O = true;
        if (m8402Ooo0OOoo0O()) {
            this.f10122O0Oo0O0Oo0.m8526OOo0OOo0();
            this.f10135OOoOOOoO.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() throws IllegalStateException {
        if (!this.f10158o000oo000o && m8402Ooo0OOoo0O() && m8393Oo00oOo00o()) {
            m8404Oooo0Oooo0();
            this.f10158o000oo000o = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() throws IllegalStateException {
        flush();
        for (AudioProcessor audioProcessor : this.f10119O00ooO00oo) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f10120O0O0oO0O0o) {
            audioProcessor2.reset();
        }
        this.f10163o00Oo00O = false;
        this.f10167o0O0oo0O0o = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioSessionId(int i) throws IllegalStateException {
        if (this.f10162o00Ooo00Oo != i) {
            this.f10162o00Ooo00Oo = i;
            this.f10161o00OOo00OO = i != 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        oOOoooOOoo oooooooooo = audioDeviceInfo == null ? null : new oOOoooOOoo(audioDeviceInfo);
        this.f10165o00ooo00oo = oooooooooo;
        AudioTrack audioTrack = this.f10135OOoOOOoO;
        if (audioTrack != null) {
            C4806oOooooOooo.m8444oOooOoOooO(audioTrack, oooooooooo);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setSkipSilenceEnabled(boolean z) {
        m8410o000o000(m8395Oo0o0Oo0o0(), z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f) {
        if (this.f10150Ooo0oOoo0o != f) {
            this.f10150Ooo0oOoo0o = f;
            m8409o000oo000o();
        }
    }

    public DefaultAudioSink(O00ooO00oo o00ooO00oo) {
        this.f10171oOooOoOooO = o00ooO00oo.f10180oOooOoOooO;
        p048O0oO0o.O00ooO00oo o00ooO00oo2 = o00ooO00oo.f10181oOooooOooo;
        this.f10172oOooooOooo = o00ooO00oo2;
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        this.f10170oOoOoOoO = i >= 21 && o00ooO00oo.f10179oOoOoOoO;
        this.f10124O0o00O0o00 = i >= 23 && o00ooO00oo.f10178oOOoooOOoo;
        this.f10125O0o0OO0o0O = i >= 29 ? o00ooO00oo.f10175O000oO000o : 0;
        this.f10129O0oOoO0oOo = o00ooO00oo.f10176O00ooO00oo;
        p232o0ooo0oo.O0OOoO0OOo o0OOoO0OOo = new p232o0ooo0oo.O0OOoO0OOo(p232o0ooo0oo.O000oO000o.f17559oOooOoOooO);
        this.f10121O0OOoO0OOo = o0OOoO0OOo;
        o0OOoO0OOo.m17372O00ooO00oo();
        this.f10122O0Oo0O0Oo0 = new com.google.android.exoplayer2.audio.oOoOoOoO(new O0o00O0o00());
        com.google.android.exoplayer2.audio.O000oO000o o000oO000o = new com.google.android.exoplayer2.audio.O000oO000o();
        this.f10169oOOoooOOoo = o000oO000o;
        C4809O0o0OO0o0O c4809O0o0OO0o0O = new C4809O0o0OO0o0O();
        this.f10118O000oO000o = c4809O0o0OO0o0O;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new com.google.android.exoplayer2.audio.O0Oo0O0Oo0(), o000oO000o, c4809O0o0OO0o0O);
        Collections.addAll(arrayList, o00ooO00oo2.getAudioProcessors());
        this.f10119O00ooO00oo = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f10120O0O0oO0O0o = new AudioProcessor[]{new com.google.android.exoplayer2.audio.O0O0oO0O0o()};
        this.f10150Ooo0oOoo0o = 1.0f;
        this.f10136Oo00oOo00o = C4810oOooOoOooO.f10311O0OooO0Ooo;
        this.f10162o00Ooo00Oo = 0;
        this.f10164o00o0o00o0 = new O0ooO0oo(0, 0.0f);
        C4906oo0O0oo0O0 c4906oo0O0oo0O0 = C4906oo0O0oo0O0.f11395O0O0oO0O0o;
        this.f10138Oo0OoOo0Oo = new O0Oo0O0Oo0(c4906oo0O0oo0O0, false, 0L, 0L);
        this.f10139Oo0o0Oo0o0 = c4906oo0O0oo0O0;
        this.f10157o000Oo000O = -1;
        this.f10151OooOoOooOo = new AudioProcessor[0];
        this.f10152Oooo0Oooo0 = new ByteBuffer[0];
        this.f10123O0OooO0Ooo = new ArrayDeque();
        this.f10127O0oO0O0oO0 = new C4803O0OooO0Ooo(100L);
        this.f10128O0oOOO0oOO = new C4803O0OooO0Ooo(100L);
        this.f10130O0oo0O0oo0 = o00ooO00oo.f10177O0O0oO0O0o;
    }
}
