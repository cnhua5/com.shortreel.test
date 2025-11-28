package p240oO00oO00;

import java.util.concurrent.TimeUnit;
import p134OoOOOoOO.C1271O0oO0O0oO0;

/* renamed from: oO00ʠoO00๋ʠ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f17847oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1271O0oO0O0oO0 f17848oOooOoOooO = C1271O0oO0O0oO0.m3224oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f17849oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final long f17846oOOoooOOoo = TimeUnit.HOURS.toMillis(24);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final long f17845O000oO000o = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m17823oOOoooOOoo(int i) {
        return (i >= 200 && i < 300) || i == 401 || i == 404;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m17824oOoOoOoO(int i) {
        if (i != 429) {
            return i >= 500 && i < 600;
        }
        return true;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final synchronized void m17825O000oO000o() {
        this.f17847oOoOoOoO = 0;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized void m17826O00ooO00oo(int i) {
        if (m17823oOOoooOOoo(i)) {
            m17825O000oO000o();
            return;
        }
        this.f17847oOoOoOoO++;
        this.f17849oOooooOooo = this.f17848oOooOoOooO.m3227oOooOoOooO() + m17827oOooOoOooO(i);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final synchronized long m17827oOooOoOooO(int i) {
        if (m17824oOoOoOoO(i)) {
            return (long) Math.min(Math.pow(2.0d, this.f17847oOoOoOoO) + this.f17848oOooOoOooO.m3225O000oO000o(), f17845O000oO000o);
        }
        return f17846oOOoooOOoo;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m17828oOooooOooo() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.f17847oOoOoOoO     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L16
            OoOOʝOoOOǹʝ.O0oO0űO0oO0ƙű r0 = r4.f17848oOooOoOooO     // Catch: java.lang.Throwable -> L14
            long r0 = r0.m3227oOooOoOooO()     // Catch: java.lang.Throwable -> L14
            long r2 = r4.f17849oOooooOooo     // Catch: java.lang.Throwable -> L14
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L12
            goto L16
        L12:
            r0 = 0
            goto L17
        L14:
            r0 = move-exception
            goto L19
        L16:
            r0 = 1
        L17:
            monitor-exit(r4)
            return r0
        L19:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p240oO00oO00.O000oO000o.m17828oOooooOooo():boolean");
    }
}
