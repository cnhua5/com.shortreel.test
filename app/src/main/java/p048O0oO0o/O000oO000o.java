package p048O0oO0o;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import com.google.common.collect.Oo00oOo00o;
import com.google.common.primitives.O00ooO00oo;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* renamed from: O0oȥO0oࡐȥ.O000oŠO000o͗Š */
/* loaded from: classes4.dex */
public final class O000oO000o {

    /* renamed from: oOooOęoOooOၑę */
    public final int[] f1189oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final int f1190oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final O000oO000o f1188oOoOoOoO = new O000oO000o(new int[]{2}, 8);

    /* renamed from: oOOooşoOOooವş */
    public static final O000oO000o f1187oOOoooOOoo = new O000oO000o(new int[]{2, 5, 6}, 8);

    /* renamed from: O000oŠO000o͗Š */
    public static final AbstractC5188Oo0OoOo0Oo f1186O000oO000o = new AbstractC5188Oo0OoOo0Oo.oOooOoOooO().m10923O00ooO00oo(5, 6).m10923O00ooO00oo(17, 6).m10923O00ooO00oo(7, 6).m10923O00ooO00oo(18, 6).m10923O00ooO00oo(6, 8).m10923O00ooO00oo(8, 8).m10923O00ooO00oo(14, 8).m10928oOoOoOoO();

    /* renamed from: O0oȥO0oࡐȥ.O000oŠO000o͗Š$oOooOęoOooOၑę */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final AudioAttributes f1191oOooOoOooO = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        @DoNotInline
        /* renamed from: oOooOęoOooOၑę */
        public static int[] m982oOooOoOooO() {
            Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
            AbstractC5226o0O0oo0O0o it = O000oO000o.f1186O000oO000o.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(num.intValue()).setSampleRate(OpusUtil.SAMPLE_RATE).build(), f1191oOooOoOooO)) {
                    c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(num);
                }
            }
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(2);
            return O00ooO00oo.m11176O0o0oO0o0o(c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o());
        }

        @DoNotInline
        /* renamed from: oOoooĚoOoooюĚ */
        public static int m983oOooooOooo(int i, int i2) {
            for (int i3 = 8; i3 > 0; i3--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(AbstractC6462OooOoOooOo.m17607OoO0OOoO0O(i3)).build(), f1191oOooOoOooO)) {
                    return i3;
                }
            }
            return 0;
        }
    }

    public O000oO000o(int[] iArr, int i) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f1189oOooOoOooO = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f1189oOooOoOooO = new int[0];
        }
        this.f1190oOooooOooo = i;
    }

    /* renamed from: O000oŠO000o͗Š */
    public static int m973O000oO000o(int i) {
        int i2 = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(AbstractC6462OooOoOooOo.f17703oOooooOooo) && i == 1) {
            i = 2;
        }
        return AbstractC6462OooOoOooOo.m17607OoO0OOoO0O(i);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static int m974O0O0oO0O0o(int i, int i2) {
        return AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 29 ? oOooOoOooO.m983oOooooOooo(i, i2) : ((Integer) AbstractC6466oOooOoOooO.m17693O000oO000o((Integer) f1186O000oO000o.getOrDefault(Integer.valueOf(i), 0))).intValue();
    }

    /* renamed from: oOOooşoOOooವş */
    public static O000oO000o m975oOOoooOOoo(Context context, Intent intent) {
        return (m978oOooooOooo() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? f1187oOOoooOOoo : (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 29 || !(AbstractC6462OooOoOooOo.m17646o0oOOo0oOO(context) || AbstractC6462OooOoOooOo.m17642o0o00o0o00(context))) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f1188oOoOoOoO : new O000oO000o(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new O000oO000o(oOooOoOooO.m982oOooOoOooO(), 8);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static O000oO000o m976oOoOoOoO(Context context) {
        return m975oOOoooOOoo(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean m978oOooooOooo() {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 17) {
            return false;
        }
        String str = AbstractC6462OooOoOooOo.f17701oOoOoOoO;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    /* renamed from: O00ooťO00ooӂť */
    public Pair m979O00ooO00oo(C4857o0o0o0o0 c4857o0o0o0o0) {
        int iM17436oOooooOooo = OOo0OOo0.m17436oOooooOooo((String) AbstractC6466oOooOoOooO.m17693O000oO000o(c4857o0o0o0o0.f10920O0oOOO0oOO), c4857o0o0o0o0.f10917O0o0OO0o0O);
        if (!f1186O000oO000o.containsKey(Integer.valueOf(iM17436oOooooOooo))) {
            return null;
        }
        if (iM17436oOooooOooo == 18 && !m981O0Oo0O0Oo0(18)) {
            iM17436oOooooOooo = 6;
        } else if (iM17436oOooooOooo == 8 && !m981O0Oo0O0Oo0(8)) {
            iM17436oOooooOooo = 7;
        }
        if (!m981O0Oo0O0Oo0(iM17436oOooooOooo)) {
            return null;
        }
        int iM974O0O0oO0O0o = c4857o0o0o0o0.f10935OoO0OoO0;
        if (iM974O0O0oO0O0o == -1 || iM17436oOooooOooo == 18) {
            int i = c4857o0o0o0o0.f10934OoO0oOoO0o;
            if (i == -1) {
                i = OpusUtil.SAMPLE_RATE;
            }
            iM974O0O0oO0O0o = m974O0O0oO0O0o(iM17436oOooooOooo, i);
        } else if (iM974O0O0oO0O0o > this.f1190oOooooOooo) {
            return null;
        }
        int iM973O000oO000o = m973O000oO000o(iM974O0O0oO0O0o);
        if (iM973O000oO000o == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM17436oOooooOooo), Integer.valueOf(iM973O000oO000o));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean m980O0OOoO0OOo(C4857o0o0o0o0 c4857o0o0o0o0) {
        return m979O00ooO00oo(c4857o0o0o0o0) != null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean m981O0Oo0O0Oo0(int i) {
        return Arrays.binarySearch(this.f1189oOooOoOooO, i) >= 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O000oO000o)) {
            return false;
        }
        O000oO000o o000oO000o = (O000oO000o) obj;
        return Arrays.equals(this.f1189oOooOoOooO, o000oO000o.f1189oOooOoOooO) && this.f1190oOooooOooo == o000oO000o.f1190oOooooOooo;
    }

    public int hashCode() {
        return this.f1190oOooooOooo + (Arrays.hashCode(this.f1189oOooOoOooO) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f1190oOooooOooo + ", supportedEncodings=" + Arrays.toString(this.f1189oOooOoOooO) + "]";
    }
}
