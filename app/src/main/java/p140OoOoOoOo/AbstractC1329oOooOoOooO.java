package p140OoOoOoOo;

import android.support.v4.media.session.PlaybackStateCompat;
import p140OoOoOoOo.Oo0o0Oo0o0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1329oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f4153oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO f4154oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C0059oOooOoOooO f4155oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O00ooO00oo f4156oOooooOooo;

    /* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final O000oO000o f4157oOOoooOOoo = new O000oO000o(-3, -9223372036854775807L, -1);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f4158oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f4159oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f4160oOooooOooo;

        public O000oO000o(int i, long j, long j2) {
            this.f4159oOooOoOooO = i;
            this.f4160oOooooOooo = j;
            this.f4158oOoOoOoO = j2;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static O000oO000o m3472O000oO000o(long j) {
            return new O000oO000o(0, -9223372036854775807L, j);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static O000oO000o m3473O00ooO00oo(long j, long j2) {
            return new O000oO000o(-2, j, j2);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static O000oO000o m3474oOOoooOOoo(long j, long j2) {
            return new O000oO000o(-1, j, j2);
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        long timeUsToTargetTime(long j);
    }

    /* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public long f4161O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long f4162O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public long f4163O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public long f4164O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public long f4165oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f4166oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f4167oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f4168oOooooOooo;

        public oOoOoOoO(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f4167oOooOoOooO = j;
            this.f4168oOooooOooo = j2;
            this.f4165oOOoooOOoo = j3;
            this.f4161O000oO000o = j4;
            this.f4162O00ooO00oo = j5;
            this.f4163O0O0oO0O0o = j6;
            this.f4166oOoOoOoO = j7;
            this.f4164O0OOoO0OOo = m3481O0OOoO0OOo(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public static long m3481O0OOoO0OOo(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
            return AbstractC6462OooOoOooOo.m17596O0oo0O0oo0(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final long m3486O0Oo0O0Oo0() {
            return this.f4163O0O0oO0O0o;
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final long m3487O0OooO0Ooo() {
            return this.f4162O00ooO00oo;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final long m3488O0o00O0o00() {
            return this.f4164O0OOoO0OOo;
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final long m3489O0o0OO0o0O() {
            return this.f4167oOooOoOooO;
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public final long m3490O0o0oO0o0o() {
            return this.f4168oOooooOooo;
        }

        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
        public final void m3491O0oO0O0oO0() {
            this.f4164O0OOoO0OOo = m3481O0OOoO0OOo(this.f4168oOooooOooo, this.f4165oOOoooOOoo, this.f4161O000oO000o, this.f4162O00ooO00oo, this.f4163O0O0oO0O0o, this.f4166oOoOoOoO);
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
        public final void m3492O0oOOO0oOO(long j, long j2) {
            this.f4161O000oO000o = j;
            this.f4163O0O0oO0O0o = j2;
            m3491O0oO0O0oO0();
        }

        /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
        public final void m3493O0oOoO0oOo(long j, long j2) {
            this.f4165oOOoooOOoo = j;
            this.f4162O00ooO00oo = j2;
            m3491O0oO0O0oO0();
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0059oOooOoOooO implements Oo0o0Oo0o0 {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final long f4169O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final long f4170O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final long f4171O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f4172oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f4173oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final oOOoooOOoo f4174oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f4175oOooooOooo;

        public C0059oOooOoOooO(oOOoooOOoo oooooooooo, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f4174oOooOoOooO = oooooooooo;
            this.f4175oOooooOooo = j;
            this.f4173oOoOoOoO = j2;
            this.f4172oOOoooOOoo = j3;
            this.f4169O000oO000o = j4;
            this.f4170O00ooO00oo = j5;
            this.f4171O0O0oO0O0o = j6;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long m3499O00ooO00oo(long j) {
            return this.f4174oOooOoOooO.timeUsToTargetTime(j);
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public long getDurationUs() {
            return this.f4175oOooooOooo;
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public Oo0o0Oo0o0.oOooOoOooO getSeekPoints(long j) {
            return new Oo0o0Oo0o0.oOooOoOooO(new C1323Oo0oOOo0oO(j, oOoOoOoO.m3481O0OOoO0OOo(this.f4174oOooOoOooO.timeUsToTargetTime(j), this.f4173oOoOoOoO, this.f4172oOOoooOOoo, this.f4169O000oO000o, this.f4170O00ooO00oo, this.f4171O0O0oO0O0o)));
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public boolean isSeekable() {
            return true;
        }
    }

    public AbstractC1329oOooOoOooO(oOOoooOOoo oooooooooo, O00ooO00oo o00ooO00oo, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f4156oOooooOooo = o00ooO00oo;
        this.f4153oOOoooOOoo = i;
        this.f4155oOooOoOooO = new C0059oOooOoOooO(oooooooooo, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m3463O000oO000o(boolean z, long j) {
        this.f4154oOoOoOoO = null;
        this.f4156oOooooOooo.onSeekFinished();
        m3464O00ooO00oo(z, j);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int m3465O0O0oO0O0o(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        if (j == interfaceC1313O0o0OO0o0O.getPosition()) {
            return 0;
        }
        c1321Oo0OoOo0Oo.f4095oOooOoOooO = j;
        return 1;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m3466O0OOoO0OOo(long j) {
        oOoOoOoO oooooooo = this.f4154oOoOoOoO;
        if (oooooooo == null || oooooooo.m3489O0o0OO0o0O() != j) {
            this.f4154oOoOoOoO = m3470oOooOoOooO(j);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean m3467O0Oo0O0Oo0(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j) {
        long position = j - interfaceC1313O0o0OO0o0O.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        interfaceC1313O0o0OO0o0O.skipFully((int) position);
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m3468oOOoooOOoo() {
        return this.f4154oOoOoOoO != null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m3469oOoOoOoO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo) {
        while (true) {
            oOoOoOoO oooooooo = (oOoOoOoO) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f4154oOoOoOoO);
            long jM3487O0OooO0Ooo = oooooooo.m3487O0OooO0Ooo();
            long jM3486O0Oo0O0Oo0 = oooooooo.m3486O0Oo0O0Oo0();
            long jM3488O0o00O0o00 = oooooooo.m3488O0o00O0o00();
            if (jM3486O0Oo0O0Oo0 - jM3487O0OooO0Ooo <= this.f4153oOOoooOOoo) {
                m3463O000oO000o(false, jM3487O0OooO0Ooo);
                return m3465O0O0oO0O0o(interfaceC1313O0o0OO0o0O, jM3487O0OooO0Ooo, c1321Oo0OoOo0Oo);
            }
            if (!m3467O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O, jM3488O0o00O0o00)) {
                return m3465O0O0oO0O0o(interfaceC1313O0o0OO0o0O, jM3488O0o00O0o00, c1321Oo0OoOo0Oo);
            }
            interfaceC1313O0o0OO0o0O.resetPeekPosition();
            O000oO000o o000oO000oMo1162oOooOoOooO = this.f4156oOooooOooo.mo1162oOooOoOooO(interfaceC1313O0o0OO0o0O, oooooooo.m3490O0o0oO0o0o());
            int i = o000oO000oMo1162oOooOoOooO.f4159oOooOoOooO;
            if (i == -3) {
                m3463O000oO000o(false, jM3488O0o00O0o00);
                return m3465O0O0oO0O0o(interfaceC1313O0o0OO0o0O, jM3488O0o00O0o00, c1321Oo0OoOo0Oo);
            }
            if (i == -2) {
                oooooooo.m3493O0oOoO0oOo(o000oO000oMo1162oOooOoOooO.f4160oOooooOooo, o000oO000oMo1162oOooOoOooO.f4158oOoOoOoO);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    m3467O0Oo0O0Oo0(interfaceC1313O0o0OO0o0O, o000oO000oMo1162oOooOoOooO.f4158oOoOoOoO);
                    m3463O000oO000o(true, o000oO000oMo1162oOooOoOooO.f4158oOoOoOoO);
                    return m3465O0O0oO0O0o(interfaceC1313O0o0OO0o0O, o000oO000oMo1162oOooOoOooO.f4158oOoOoOoO, c1321Oo0OoOo0Oo);
                }
                oooooooo.m3492O0oOOO0oOO(o000oO000oMo1162oOooOoOooO.f4160oOooooOooo, o000oO000oMo1162oOooOoOooO.f4158oOoOoOoO);
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOoOoOoO m3470oOooOoOooO(long j) {
        return new oOoOoOoO(j, this.f4155oOooOoOooO.m3499O00ooO00oo(j), this.f4155oOooOoOooO.f4173oOoOoOoO, this.f4155oOooOoOooO.f4172oOOoooOOoo, this.f4155oOooOoOooO.f4169O000oO000o, this.f4155oOooOoOooO.f4170O00ooO00oo, this.f4155oOooOoOooO.f4171O0O0oO0O0o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Oo0o0Oo0o0 m3471oOooooOooo() {
        return this.f4155oOooOoOooO;
    }

    /* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę$O00ooťO00ooӂť, reason: invalid class name */
    public interface O00ooO00oo {
        /* renamed from: oOooOęoOooOၑę */
        O000oO000o mo1162oOooOoOooO(InterfaceC1313O0o0OO0o0O interfaceC1313O0o0OO0o0O, long j);

        default void onSeekFinished() {
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1330oOooooOooo implements oOOoooOOoo {
        @Override // p140OoOoOoOo.AbstractC1329oOooOoOooO.oOOoooOOoo
        public long timeUsToTargetTime(long j) {
            return j;
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m3464O00ooO00oo(boolean z, long j) {
    }
}
