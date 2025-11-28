package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import java.lang.reflect.Method;
import p048O0oO0o.C1021O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.audio.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f10278O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C1021O0oo0O0oo0 f10279O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f10280O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f10281O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f10282O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f10283O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f10284O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public long f10285O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public long f10286O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public Method f10287O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public long f10288O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f10289O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f10290O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public long f10291O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public long f10292O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public long f10293OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public long f10294OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public long f10295OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int f10296Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public int f10297Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public long f10298Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public long f10299Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public long f10300Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public long f10301OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public long f10302OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public long f10303OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean f10304OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public long f10305OoOoOOoOoO;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public long f10306OoOoOoOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f10307oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public AudioTrack f10308oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f10309oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long[] f10310oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.audio.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onInvalidLatency(long j);

        void onPositionAdvancing(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);

        void onUnderrun(int i, long j);
    }

    public oOoOoOoO(oOooOoOooO oooooooooo) {
        this.f10309oOooOoOooO = (oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo);
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 18) {
            try {
                this.f10287O0oO0O0oO0 = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f10310oOooooOooo = new long[10];
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static boolean m8510O0oOOO0oOO(int i) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 23) {
            return i == 5 || i == 6;
        }
        return false;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long m8511O000oO000o() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f10298Oo0OoOo0Oo;
        if (j != -9223372036854775807L) {
            return Math.min(this.f10303OoO0OoO0, this.f10300Oo0oOOo0oO + ((AbstractC6462OooOoOooOo.m17624o000oo000o((jElapsedRealtime * 1000) - j, this.f10283O0OooO0Ooo) * this.f10280O0O0oO0O0o) / 1000000));
        }
        if (jElapsedRealtime - this.f10291O0oooO0ooo >= 5) {
            m8527OOoOOOoO(jElapsedRealtime);
            this.f10291O0oooO0ooo = jElapsedRealtime;
        }
        return this.f10293OOOoOOOo + (this.f10294OOo0OOo0 << 32);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long m8512O00ooO00oo() {
        return m8531oOooooOooo(m8511O000oO000o());
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m8513O0O0oO0O0o(long j) {
        this.f10300Oo0oOOo0oO = m8511O000oO000o();
        this.f10298Oo0OoOo0Oo = SystemClock.elapsedRealtime() * 1000;
        this.f10303OoO0OoO0 = j;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean m8514O0OOoO0OOo(long j) {
        return j > m8511O000oO000o() || m8530oOooOoOooO();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean m8515O0Oo0O0Oo0() {
        return ((AudioTrack) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10308oOoOoOoO)).getPlayState() == 3;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m8516O0OooO0Ooo(long j) {
        return this.f10299Oo0o0Oo0o0 != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f10299Oo0o0Oo0o0 >= 200;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean m8517O0o00O0o00(long j) {
        int playState = ((AudioTrack) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10308oOoOoOoO)).getPlayState();
        if (this.f10281O0OOoO0OOo) {
            if (playState == 2) {
                this.f10289O0oOoO0oOo = false;
                return false;
            }
            if (playState == 1 && m8511O000oO000o() == 0) {
                return false;
            }
        }
        boolean z = this.f10289O0oOoO0oOo;
        boolean zM8514O0OOoO0OOo = m8514O0OOoO0OOo(j);
        this.f10289O0oOoO0oOo = zM8514O0OOoO0OOo;
        if (z && !zM8514O0OOoO0OOo && playState != 1) {
            this.f10309oOooOoOooO.onUnderrun(this.f10278O000oO000o, AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f10282O0Oo0O0Oo0));
        }
        return true;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m8518O0o0OO0o0O(long j) {
        C1021O0oo0O0oo0 c1021O0oo0O0oo0 = (C1021O0oo0O0oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10279O00ooO00oo);
        if (c1021O0oo0O0oo0.m985O000oO000o(j)) {
            long jM990oOoOoOoO = c1021O0oo0O0oo0.m990oOoOoOoO();
            long jM992oOooooOooo = c1021O0oo0O0oo0.m992oOooooOooo();
            long jM8512O00ooO00oo = m8512O00ooO00oo();
            if (Math.abs(jM990oOoOoOoO - j) > 5000000) {
                this.f10309oOooOoOooO.onSystemTimeUsMismatch(jM992oOooooOooo, jM990oOoOoOoO, j, jM8512O00ooO00oo);
                c1021O0oo0O0oo0.m986O00ooO00oo();
            } else if (Math.abs(m8531oOooooOooo(jM992oOooooOooo) - jM8512O00ooO00oo) <= 5000000) {
                c1021O0oo0O0oo0.m991oOooOoOooO();
            } else {
                this.f10309oOooOoOooO.onPositionFramesMismatch(jM992oOooooOooo, jM990oOoOoOoO, j, jM8512O00ooO00oo);
                c1021O0oo0O0oo0.m986O00ooO00oo();
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m8519O0o0oO0o0o() {
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.f10286O0o0oO0o0o >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long jM8512O00ooO00oo = m8512O00ooO00oo();
            if (jM8512O00ooO00oo != 0) {
                this.f10310oOooooOooo[this.f10296Oo00oOo00o] = AbstractC6462OooOoOooOo.m17630o00o0o00o0(jM8512O00ooO00oo, this.f10283O0OooO0Ooo) - jNanoTime;
                this.f10296Oo00oOo00o = (this.f10296Oo00oOo00o + 1) % 10;
                int i = this.f10297Oo0OOOo0OO;
                if (i < 10) {
                    this.f10297Oo0OOOo0OO = i + 1;
                }
                this.f10286O0o0oO0o0o = jNanoTime;
                this.f10285O0o0OO0o0O = 0L;
                int i2 = 0;
                while (true) {
                    int i3 = this.f10297Oo0OOOo0OO;
                    if (i2 >= i3) {
                        break;
                    }
                    this.f10285O0o0OO0o0O += this.f10310oOooooOooo[i2] / i3;
                    i2++;
                }
            } else {
                return;
            }
        }
        if (this.f10281O0OOoO0OOo) {
            return;
        }
        m8518O0o0OO0o0O(jNanoTime);
        m8520O0oO0O0oO0(jNanoTime);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m8520O0oO0O0oO0(long j) {
        Method method;
        if (!this.f10290O0oo0O0oo0 || (method = this.f10287O0oO0O0oO0) == null || j - this.f10292O0ooO0oo < 500000) {
            return;
        }
        try {
            long jIntValue = (((Integer) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((Integer) method.invoke(AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10308oOoOoOoO), null))).intValue() * 1000) - this.f10282O0Oo0O0Oo0;
            this.f10288O0oOOO0oOO = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f10288O0oOOO0oOO = jMax;
            if (jMax > 5000000) {
                this.f10309oOooOoOooO.onInvalidLatency(jMax);
                this.f10288O0oOOO0oOO = 0L;
            }
        } catch (Exception unused) {
            this.f10287O0oO0O0oO0 = null;
        }
        this.f10292O0ooO0oo = j;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m8521O0oOoO0oOo() {
        m8524O0ooO0oo();
        if (this.f10298Oo0OoOo0Oo != -9223372036854775807L) {
            return false;
        }
        ((C1021O0oo0O0oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10279O00ooO00oo)).m987O0O0oO0O0o();
        return true;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m8522O0oo0O0oo0() {
        m8524O0ooO0oo();
        this.f10308oOoOoOoO = null;
        this.f10279O00ooO00oo = null;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m8523O0oooO0ooo(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f10308oOoOoOoO = audioTrack;
        this.f10307oOOoooOOoo = i2;
        this.f10278O000oO000o = i3;
        this.f10279O00ooO00oo = new C1021O0oo0O0oo0(audioTrack);
        this.f10280O0O0oO0O0o = audioTrack.getSampleRate();
        this.f10281O0OOoO0OOo = z && m8510O0oOOO0oOO(i);
        boolean zM17643o0o0Oo0o0O = AbstractC6462OooOoOooOo.m17643o0o0Oo0o0O(i);
        this.f10290O0oo0O0oo0 = zM17643o0o0Oo0o0O;
        this.f10282O0Oo0O0Oo0 = zM17643o0o0Oo0o0O ? m8531oOooooOooo(i3 / i2) : -9223372036854775807L;
        this.f10293OOOoOOOo = 0L;
        this.f10294OOo0OOo0 = 0L;
        this.f10295OOoOOOoO = 0L;
        this.f10289O0oOoO0oOo = false;
        this.f10298Oo0OoOo0Oo = -9223372036854775807L;
        this.f10299Oo0o0Oo0o0 = -9223372036854775807L;
        this.f10292O0ooO0oo = 0L;
        this.f10288O0oOOO0oOO = 0L;
        this.f10283O0OooO0Ooo = 1.0f;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m8524O0ooO0oo() {
        this.f10285O0o0OO0o0O = 0L;
        this.f10297Oo0OOOo0OO = 0;
        this.f10296Oo00oOo00o = 0;
        this.f10286O0o0oO0o0o = 0L;
        this.f10301OoO0OOoO0O = 0L;
        this.f10305OoOoOOoOoO = 0L;
        this.f10284O0o00O0o00 = false;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m8525OOOoOOOo(float f) {
        this.f10283O0OooO0Ooo = f;
        C1021O0oo0O0oo0 c1021O0oo0O0oo0 = this.f10279O00ooO00oo;
        if (c1021O0oo0O0oo0 != null) {
            c1021O0oo0O0oo0.m987O0O0oO0O0o();
        }
        m8524O0ooO0oo();
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m8526OOo0OOo0() {
        ((C1021O0oo0O0oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10279O00ooO00oo)).m987O0O0oO0O0o();
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m8527OOoOOOoO(long j) {
        int playState = ((AudioTrack) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10308oOoOoOoO)).getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = r0.getPlaybackHeadPosition() & 4294967295L;
        if (this.f10281O0OOoO0OOo) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f10295OOoOOOoO = this.f10293OOOoOOOo;
            }
            playbackHeadPosition += this.f10295OOoOOOoO;
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO <= 29) {
            if (playbackHeadPosition == 0 && this.f10293OOOoOOOo > 0 && playState == 3) {
                if (this.f10299Oo0o0Oo0o0 == -9223372036854775807L) {
                    this.f10299Oo0o0Oo0o0 = j;
                    return;
                }
                return;
            }
            this.f10299Oo0o0Oo0o0 = -9223372036854775807L;
        }
        if (this.f10293OOOoOOOo > playbackHeadPosition) {
            this.f10294OOo0OOo0++;
        }
        this.f10293OOOoOOOo = playbackHeadPosition;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long m8528oOOoooOOoo(boolean z) {
        long jM8512O00ooO00oo;
        if (((AudioTrack) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10308oOoOoOoO)).getPlayState() == 3) {
            m8519O0o0oO0o0o();
        }
        long jNanoTime = System.nanoTime() / 1000;
        C1021O0oo0O0oo0 c1021O0oo0O0oo0 = (C1021O0oo0O0oo0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10279O00ooO00oo);
        boolean zM989oOOoooOOoo = c1021O0oo0O0oo0.m989oOOoooOOoo();
        if (zM989oOOoooOOoo) {
            jM8512O00ooO00oo = m8531oOooooOooo(c1021O0oo0O0oo0.m992oOooooOooo()) + AbstractC6462OooOoOooOo.m17624o000oo000o(jNanoTime - c1021O0oo0O0oo0.m990oOoOoOoO(), this.f10283O0OooO0Ooo);
        } else {
            jM8512O00ooO00oo = this.f10297Oo0OOOo0OO == 0 ? m8512O00ooO00oo() : AbstractC6462OooOoOooOo.m17624o000oo000o(this.f10285O0o0OO0o0O + jNanoTime, this.f10283O0OooO0Ooo);
            if (!z) {
                jM8512O00ooO00oo = Math.max(0L, jM8512O00ooO00oo - this.f10288O0oOOO0oOO);
            }
        }
        if (this.f10304OoOO0OoOO0 != zM989oOOoooOOoo) {
            this.f10305OoOoOOoOoO = this.f10301OoO0OOoO0O;
            this.f10306OoOoOoOo = this.f10302OoO0oOoO0o;
        }
        long j = jNanoTime - this.f10305OoOoOOoOoO;
        if (j < 1000000) {
            long jM17624o000oo000o = this.f10306OoOoOoOo + AbstractC6462OooOoOooOo.m17624o000oo000o(j, this.f10283O0OooO0Ooo);
            long j2 = (j * 1000) / 1000000;
            jM8512O00ooO00oo = ((jM8512O00ooO00oo * j2) + ((1000 - j2) * jM17624o000oo000o)) / 1000;
        }
        if (!this.f10284O0o00O0o00) {
            long j3 = this.f10302OoO0oOoO0o;
            if (jM8512O00ooO00oo > j3) {
                this.f10284O0o00O0o00 = true;
                this.f10309oOooOoOooO.onPositionAdvancing(System.currentTimeMillis() - AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(AbstractC6462OooOoOooOo.m17630o00o0o00o0(AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(jM8512O00ooO00oo - j3), this.f10283O0OooO0Ooo)));
            }
        }
        this.f10301OoO0OOoO0O = jNanoTime;
        this.f10302OoO0oOoO0o = jM8512O00ooO00oo;
        this.f10304OoOO0OoOO0 = zM989oOOoooOOoo;
        return jM8512O00ooO00oo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m8529oOoOoOoO(long j) {
        return this.f10278O000oO000o - ((int) (j - (m8511O000oO000o() * this.f10307oOOoooOOoo)));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m8530oOooOoOooO() {
        return this.f10281O0OOoO0OOo && ((AudioTrack) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10308oOoOoOoO)).getPlayState() == 2 && m8511O000oO000o() == 0;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long m8531oOooooOooo(long j) {
        return (j * 1000000) / this.f10280O0O0oO0O0o;
    }
}
