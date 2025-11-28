package p232o0ooo0oo;

import androidx.media3.common.util.TimestampAdjuster;

/* renamed from: o0ooɜo0ooșɜ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class Ooo00Ooo00 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ThreadLocal f17684oOOoooOOoo = new ThreadLocal();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public long f17685oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long f17686oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f17687oOooooOooo;

    public Ooo00Ooo00(long j) {
        m17575O0O0oO0O0o(j);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static long m17572O00ooO00oo(long j) {
        return (j * 1000000) / 90000;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static long m17573O0OOoO0OOo(long j) {
        return (j * 90000) / 1000000;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized long m17574O000oO000o() {
        return this.f17687oOooooOooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized void m17575O0O0oO0O0o(long j) {
        this.f17686oOooOoOooO = j;
        this.f17687oOooooOooo = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f17685oOoOoOoO = -9223372036854775807L;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized long m17576oOOoooOOoo() {
        long j;
        try {
            j = this.f17685oOoOoOoO;
        } catch (Throwable th) {
            throw th;
        }
        return j != -9223372036854775807L ? j + this.f17687oOooooOooo : m17577oOoOoOoO();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized long m17577oOoOoOoO() {
        long j;
        j = this.f17686oOooOoOooO;
        if (j == Long.MAX_VALUE || j == TimestampAdjuster.MODE_SHARED) {
            j = -9223372036854775807L;
        }
        return j;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized long m17578oOooOoOooO(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (this.f17687oOooooOooo == -9223372036854775807L) {
                long jLongValue = this.f17686oOooOoOooO;
                if (jLongValue == TimestampAdjuster.MODE_SHARED) {
                    jLongValue = ((Long) AbstractC6466oOooOoOooO.m17693O000oO000o((Long) this.f17684oOOoooOOoo.get())).longValue();
                }
                this.f17687oOooooOooo = jLongValue - j;
                notifyAll();
            }
            this.f17685oOoOoOoO = j;
            return j + this.f17687oOooooOooo;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized long m17579oOooooOooo(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j2 = this.f17685oOoOoOoO;
            if (j2 != -9223372036854775807L) {
                long jM17573O0OOoO0OOo = m17573O0OOoO0OOo(j2);
                long j3 = (4294967296L + jM17573O0OOoO0OOo) / 8589934592L;
                long j4 = ((j3 - 1) * 8589934592L) + j;
                j += j3 * 8589934592L;
                if (Math.abs(j4 - jM17573O0OOoO0OOo) < Math.abs(j - jM17573O0OOoO0OOo)) {
                    j = j4;
                }
            }
            return m17578oOooOoOooO(m17572O00ooO00oo(j));
        } catch (Throwable th) {
            throw th;
        }
    }
}
