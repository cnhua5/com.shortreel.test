package p048O0oO0o;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: O0oȥO0oࡐȥ.O0oo0ŴO0oo0ဉŴ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1021O0oo0O0oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f1217O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f1218O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long f1219oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long f1220oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f1221oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f1222oOooooOooo;

    /* renamed from: O0oȥO0oࡐȥ.O0oo0ŴO0oo0ဉŴ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public long f1223O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public long f1224oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f1225oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AudioTrack f1226oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final AudioTimestamp f1227oOooooOooo = new AudioTimestamp();

        public oOooOoOooO(AudioTrack audioTrack) {
            this.f1226oOooOoOooO = audioTrack;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean m993oOoOoOoO() {
            boolean timestamp = this.f1226oOooOoOooO.getTimestamp(this.f1227oOooooOooo);
            if (timestamp) {
                long j = this.f1227oOooooOooo.framePosition;
                if (this.f1224oOOoooOOoo > j) {
                    this.f1225oOoOoOoO++;
                }
                this.f1224oOOoooOOoo = j;
                this.f1223O000oO000o = j + (this.f1225oOoOoOoO << 32);
            }
            return timestamp;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public long m994oOooOoOooO() {
            return this.f1223O000oO000o;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public long m995oOooooOooo() {
            return this.f1227oOooooOooo.nanoTime / 1000;
        }
    }

    public C1021O0oo0O0oo0(AudioTrack audioTrack) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 19) {
            this.f1221oOooOoOooO = new oOooOoOooO(audioTrack);
            m987O0O0oO0O0o();
        } else {
            this.f1221oOooOoOooO = null;
            m988O0OOoO0OOo(3);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m985O000oO000o(long j) {
        oOooOoOooO oooooooooo = this.f1221oOooOoOooO;
        if (oooooooooo == null || j - this.f1217O000oO000o < this.f1219oOOoooOOoo) {
            return false;
        }
        this.f1217O000oO000o = j;
        boolean zM993oOoOoOoO = oooooooooo.m993oOoOoOoO();
        int i = this.f1222oOooooOooo;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zM993oOoOoOoO) {
                        m987O0O0oO0O0o();
                        return zM993oOoOoOoO;
                    }
                } else if (!zM993oOoOoOoO) {
                    m987O0O0oO0O0o();
                    return zM993oOoOoOoO;
                }
            } else {
                if (!zM993oOoOoOoO) {
                    m987O0O0oO0O0o();
                    return zM993oOoOoOoO;
                }
                if (this.f1221oOooOoOooO.m994oOooOoOooO() > this.f1218O00ooO00oo) {
                    m988O0OOoO0OOo(2);
                    return zM993oOoOoOoO;
                }
            }
        } else {
            if (zM993oOoOoOoO) {
                if (this.f1221oOooOoOooO.m995oOooooOooo() < this.f1220oOoOoOoO) {
                    return false;
                }
                this.f1218O00ooO00oo = this.f1221oOooOoOooO.m994oOooOoOooO();
                m988O0OOoO0OOo(1);
                return zM993oOoOoOoO;
            }
            if (j - this.f1220oOoOoOoO > 500000) {
                m988O0OOoO0OOo(3);
            }
        }
        return zM993oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m986O00ooO00oo() {
        m988O0OOoO0OOo(4);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m987O0O0oO0O0o() {
        if (this.f1221oOooOoOooO != null) {
            m988O0OOoO0OOo(0);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m988O0OOoO0OOo(int i) {
        this.f1222oOooooOooo = i;
        if (i == 0) {
            this.f1217O000oO000o = 0L;
            this.f1218O00ooO00oo = -1L;
            this.f1220oOoOoOoO = System.nanoTime() / 1000;
            this.f1219oOOoooOOoo = 10000L;
            return;
        }
        if (i == 1) {
            this.f1219oOOoooOOoo = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f1219oOOoooOOoo = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.f1219oOOoooOOoo = 500000L;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m989oOOoooOOoo() {
        return this.f1222oOooooOooo == 2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long m990oOoOoOoO() {
        oOooOoOooO oooooooooo = this.f1221oOooOoOooO;
        if (oooooooooo != null) {
            return oooooooooo.m995oOooooOooo();
        }
        return -9223372036854775807L;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m991oOooOoOooO() {
        if (this.f1222oOooooOooo == 4) {
            m987O0O0oO0O0o();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m992oOooooOooo() {
        oOooOoOooO oooooooooo = this.f1221oOooOoOooO;
        if (oooooooooo != null) {
            return oooooooooo.m994oOooOoOooO();
        }
        return -1L;
    }
}
