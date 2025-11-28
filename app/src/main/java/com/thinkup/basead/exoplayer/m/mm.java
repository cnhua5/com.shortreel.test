package com.thinkup.basead.exoplayer.m;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.thinkup.basead.exoplayer.mn.m00;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

/* loaded from: classes7.dex */
final class mm {
    private static final int m = 2;
    private static final int m0 = 30000;
    private static final int mo = 500000;
    private static final int n = 3;
    private static final int o = 1;
    private static final long o0 = 5000000;
    private static final long om = 200;
    private static final int on = 10;
    private static final long oo = 5000000;
    private long m00;
    private long m0m;
    private long m0o;
    private final o mm;
    private final long[] mn;
    private AudioTrack n0;
    private int nm;
    private mo nn;
    private int no;
    private int o00;
    private long o0m;
    private long o0n;
    private boolean o0o;
    private boolean om0;
    private long omm;
    private long omn;
    private long omo;
    private long on0;
    private int onm;
    private long onn;
    private int ono;
    private long oo0;
    private long oom;
    private boolean oon;
    private Method ooo;

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    public interface o {
        void m(long j, long j2, long j3, long j4);

        void o(int i, long j);

        void o(long j);

        void o(long j, long j2, long j3, long j4);
    }

    public mm(o oVar) {
        this.mm = (o) com.thinkup.basead.exoplayer.mn.o.o(oVar);
        if (m00.o >= 18) {
            try {
                this.ooo = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.mn = new long[10];
    }

    private long m0() {
        return on(mo());
    }

    private long mo() {
        if (this.onn != -9223372036854775807L) {
            return Math.min(this.m0m, this.m0o + ((((SystemClock.elapsedRealtime() * 1000) - this.onn) * this.o00) / 1000000));
        }
        int playState = this.n0.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = this.n0.getPlaybackHeadPosition() & 4294967295L;
        if (this.o0o) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.on0 = this.omm;
            }
            playbackHeadPosition += this.on0;
        }
        if (m00.o <= 28) {
            if (playbackHeadPosition == 0 && this.omm > 0 && playState == 3) {
                if (this.m00 == -9223372036854775807L) {
                    this.m00 = SystemClock.elapsedRealtime();
                }
                return this.omm;
            }
            this.m00 = -9223372036854775807L;
        }
        if (this.omm > playbackHeadPosition) {
            this.omn++;
        }
        this.omm = playbackHeadPosition;
        return playbackHeadPosition + (this.omn << 32);
    }

    private void om(long j) {
        Method method;
        if (!this.om0 || (method = this.ooo) == null || j - this.omo < 500000) {
            return;
        }
        try {
            long jIntValue = (((Integer) method.invoke(this.n0, null)).intValue() * 1000) - this.o0m;
            this.oom = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.oom = jMax;
            if (jMax > 5000000) {
                this.mm.o(jMax);
                this.oom = 0L;
            }
        } catch (Exception unused) {
            this.ooo = null;
        }
        this.omo = j;
    }

    private long on(long j) {
        return (j * 1000000) / this.o00;
    }

    public final boolean m() {
        return this.n0.getPlayState() == 3;
    }

    public final boolean n(long j) {
        return this.m00 != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.m00 >= om;
    }

    public final void o(AudioTrack audioTrack, int i, int i2, int i3) {
        this.n0 = audioTrack;
        this.no = i2;
        this.nm = i3;
        this.nn = new mo(audioTrack);
        this.o00 = audioTrack.getSampleRate();
        this.o0o = m00.o < 23 && (i == 5 || i == 6);
        boolean zM = m00.m(i);
        this.om0 = zM;
        this.o0m = zM ? on(i3 / i2) : -9223372036854775807L;
        this.omm = 0L;
        this.omn = 0L;
        this.on0 = 0L;
        this.oon = false;
        this.onn = -9223372036854775807L;
        this.m00 = -9223372036854775807L;
        this.oom = 0L;
    }

    public final void o0(long j) {
        this.m0o = mo();
        this.onn = SystemClock.elapsedRealtime() * 1000;
        this.m0m = j;
    }

    public final boolean oo(long j) {
        return j > mo() || on();
    }

    private boolean on() {
        return this.o0o && this.n0.getPlayState() == 2 && mo() == 0;
    }

    public final int m(long j) {
        return this.nm - ((int) (j - (mo() * this.no)));
    }

    private void oo() {
        long jM0 = m0();
        if (jM0 == 0) {
            return;
        }
        long jNanoTime = System.nanoTime() / 1000;
        if (jNanoTime - this.oo0 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
            long[] jArr = this.mn;
            int i = this.ono;
            jArr[i] = jM0 - jNanoTime;
            this.ono = (i + 1) % 10;
            int i2 = this.onm;
            if (i2 < 10) {
                this.onm = i2 + 1;
            }
            this.oo0 = jNanoTime;
            this.o0n = 0L;
            int i3 = 0;
            while (true) {
                int i4 = this.onm;
                if (i3 >= i4) {
                    break;
                }
                this.o0n += this.mn[i3] / i4;
                i3++;
            }
        }
        if (this.o0o) {
            return;
        }
        if (this.nn.o(jNanoTime)) {
            long jOm = this.nn.om();
            long jOn = this.nn.on();
            if (Math.abs(jOm - jNanoTime) > 5000000) {
                this.mm.m(jOn, jOm, jNanoTime, jM0);
                this.nn.o();
            } else if (Math.abs(on(jOn) - jM0) > 5000000) {
                this.mm.o(jOn, jOm, jNanoTime, jM0);
                this.nn.o();
            } else {
                this.nn.m();
            }
        }
        om(jNanoTime);
    }

    public final boolean n() {
        om();
        if (this.onn != -9223372036854775807L) {
            return false;
        }
        this.nn.oo();
        return true;
    }

    public final void o0() {
        om();
        this.n0 = null;
        this.nn = null;
    }

    private void om() {
        this.o0n = 0L;
        this.onm = 0;
        this.ono = 0;
        this.oo0 = 0L;
    }

    public final long o(boolean z) {
        long jM0;
        if (this.n0.getPlayState() == 3) {
            long jM02 = m0();
            if (jM02 != 0) {
                long jNanoTime = System.nanoTime() / 1000;
                if (jNanoTime - this.oo0 >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                    long[] jArr = this.mn;
                    int i = this.ono;
                    jArr[i] = jM02 - jNanoTime;
                    this.ono = (i + 1) % 10;
                    int i2 = this.onm;
                    if (i2 < 10) {
                        this.onm = i2 + 1;
                    }
                    this.oo0 = jNanoTime;
                    this.o0n = 0L;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.onm;
                        if (i3 >= i4) {
                            break;
                        }
                        this.o0n += this.mn[i3] / i4;
                        i3++;
                    }
                }
                if (!this.o0o) {
                    if (this.nn.o(jNanoTime)) {
                        long jOm = this.nn.om();
                        long jOn = this.nn.on();
                        if (Math.abs(jOm - jNanoTime) > 5000000) {
                            this.mm.m(jOn, jOm, jNanoTime, jM02);
                            this.nn.o();
                        } else if (Math.abs(on(jOn) - jM02) > 5000000) {
                            this.mm.o(jOn, jOm, jNanoTime, jM02);
                            this.nn.o();
                        } else {
                            this.nn.m();
                        }
                    }
                    om(jNanoTime);
                }
            }
        }
        long jNanoTime2 = System.nanoTime() / 1000;
        if (this.nn.n()) {
            long jOn2 = on(this.nn.on());
            return !this.nn.o0() ? jOn2 : jOn2 + (jNanoTime2 - this.nn.om());
        }
        if (this.onm == 0) {
            jM0 = m0();
        } else {
            jM0 = jNanoTime2 + this.o0n;
        }
        return !z ? jM0 - this.oom : jM0;
    }

    public final void o() {
        this.nn.oo();
    }

    public final boolean o(long j) {
        o oVar;
        int playState = this.n0.getPlayState();
        if (this.o0o) {
            if (playState == 2) {
                this.oon = false;
                return false;
            }
            if (playState == 1 && mo() == 0) {
                return false;
            }
        }
        boolean z = this.oon;
        boolean zOo = oo(j);
        this.oon = zOo;
        if (z && !zOo && playState != 1 && (oVar = this.mm) != null) {
            oVar.o(this.nm, com.thinkup.basead.exoplayer.m.o(this.o0m));
        }
        return true;
    }

    private void o(long j, long j2) {
        if (this.nn.o(j)) {
            long jOm = this.nn.om();
            long jOn = this.nn.on();
            if (Math.abs(jOm - j) > 5000000) {
                this.mm.m(jOn, jOm, j, j2);
                this.nn.o();
            } else if (Math.abs(on(jOn) - j2) > 5000000) {
                this.mm.o(jOn, jOm, j, j2);
                this.nn.o();
            } else {
                this.nn.m();
            }
        }
    }

    private static boolean o(int i) {
        if (m00.o < 23) {
            return i == 5 || i == 6;
        }
        return false;
    }
}
