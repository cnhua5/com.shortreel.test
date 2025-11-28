package com.thinkup.basead.exoplayer.m;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes7.dex */
final class mo {
    private static final int m = 1;
    private static final int m0 = 500000;
    private static final int mo = 500000;
    private static final int n = 2;
    private static final int o = 0;
    private static final int o0 = 3;
    private static final int om = 5000;
    private static final int on = 10000000;
    private static final int oo = 4;

    @Nullable
    private final o mm;
    private int mn;
    private long n0;
    private long nm;
    private long nn;
    private long no;

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    @TargetApi(19)
    public static final class o {
        private final AudioTimestamp m = new AudioTimestamp();
        private long n;
        private final AudioTrack o;
        private long o0;
        private long oo;

        public o(AudioTrack audioTrack) {
            this.o = audioTrack;
        }

        public final long m() {
            return this.m.nanoTime / 1000;
        }

        public final long n() {
            return this.oo;
        }

        public final boolean o() {
            boolean timestamp = this.o.getTimestamp(this.m);
            if (timestamp) {
                long j = this.m.framePosition;
                if (this.o0 > j) {
                    this.n++;
                }
                this.o0 = j;
                this.oo = j + (this.n << 32);
            }
            return timestamp;
        }
    }

    public mo(AudioTrack audioTrack) {
        if (m00.o >= 19) {
            this.mm = new o(audioTrack);
            oo();
        } else {
            this.mm = null;
            o(3);
        }
    }

    public final void m() {
        if (this.mn == 4) {
            oo();
        }
    }

    public final boolean n() {
        int i = this.mn;
        return i == 1 || i == 2;
    }

    public final boolean o(long j) {
        o oVar = this.mm;
        if (oVar == null || j - this.nm < this.no) {
            return false;
        }
        this.nm = j;
        boolean zO = oVar.o();
        int i = this.mn;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zO) {
                        oo();
                        return zO;
                    }
                } else if (!zO) {
                    oo();
                    return zO;
                }
            } else {
                if (!zO) {
                    oo();
                    return zO;
                }
                if (this.mm.n() > this.nn) {
                    o(2);
                    return zO;
                }
            }
        } else {
            if (zO) {
                if (this.mm.m() < this.n0) {
                    return false;
                }
                this.nn = this.mm.n();
                o(1);
                return zO;
            }
            if (j - this.n0 > 500000) {
                o(3);
            }
        }
        return zO;
    }

    public final boolean o0() {
        return this.mn == 2;
    }

    public final long om() {
        o oVar = this.mm;
        if (oVar != null) {
            return oVar.m();
        }
        return -9223372036854775807L;
    }

    public final long on() {
        o oVar = this.mm;
        if (oVar != null) {
            return oVar.n();
        }
        return -1L;
    }

    public final void oo() {
        if (this.mm != null) {
            o(0);
        }
    }

    public final void o() {
        o(4);
    }

    private void o(int i) {
        this.mn = i;
        if (i == 0) {
            this.nm = 0L;
            this.nn = -1L;
            this.n0 = System.nanoTime() / 1000;
            this.no = 5000L;
            return;
        }
        if (i == 1) {
            this.no = 5000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.no = 10000000L;
        } else {
            if (i == 4) {
                this.no = 500000L;
                return;
            }
            throw new IllegalStateException();
        }
    }
}
