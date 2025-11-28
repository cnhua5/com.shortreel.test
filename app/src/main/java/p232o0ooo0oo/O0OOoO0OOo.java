package p232o0ooo0oo;

/* renamed from: o0ooɜo0ooșɜ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f17566oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean f17567oOooooOooo;

    public O0OOoO0OOo() {
        this(O000oO000o.f17559oOooOoOooO);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized boolean m17371O000oO000o() {
        return this.f17567oOooooOooo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized boolean m17372O00ooO00oo() {
        if (this.f17567oOooooOooo) {
            return false;
        }
        this.f17567oOooooOooo = true;
        notifyAll();
        return true;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized boolean m17373oOOoooOOoo() {
        boolean z;
        z = this.f17567oOooooOooo;
        this.f17567oOooooOooo = false;
        return z;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized void m17374oOoOoOoO() {
        boolean z = false;
        while (!this.f17567oOooooOooo) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m17375oOooOoOooO() {
        while (!this.f17567oOooooOooo) {
            wait();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized boolean m17376oOooooOooo(long j) {
        if (j <= 0) {
            return this.f17567oOooooOooo;
        }
        long jElapsedRealtime = this.f17566oOooOoOooO.elapsedRealtime();
        long j2 = j + jElapsedRealtime;
        if (j2 < jElapsedRealtime) {
            m17375oOooOoOooO();
        } else {
            while (!this.f17567oOooooOooo && jElapsedRealtime < j2) {
                wait(j2 - jElapsedRealtime);
                jElapsedRealtime = this.f17566oOooOoOooO.elapsedRealtime();
            }
        }
        return this.f17567oOooooOooo;
    }

    public O0OOoO0OOo(O000oO000o o000oO000o) {
        this.f17566oOooOoOooO = o000oO000o;
    }
}
