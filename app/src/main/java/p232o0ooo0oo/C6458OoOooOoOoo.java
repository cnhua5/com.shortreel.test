package p232o0ooo0oo;

import java.util.Arrays;

/* renamed from: o0ooɜo0ooșɜ.OoOooƔOoOooғƔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6458OoOooOoOoo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17680oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f17681oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public long[] f17682oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Object[] f17683oOooooOooo;

    public C6458OoOooOoOoo() {
        this(10);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static Object[] m17560O00ooO00oo(int i) {
        return new Object[i];
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m17561O000oO000o() {
        int length = this.f17683oOooooOooo.length;
        if (this.f17680oOOoooOOoo < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArrM17560O00ooO00oo = m17560O00ooO00oo(i);
        int i2 = this.f17681oOoOoOoO;
        int i3 = length - i2;
        System.arraycopy(this.f17682oOooOoOooO, i2, jArr, 0, i3);
        System.arraycopy(this.f17683oOooooOooo, this.f17681oOoOoOoO, objArrM17560O00ooO00oo, 0, i3);
        int i4 = this.f17681oOoOoOoO;
        if (i4 > 0) {
            System.arraycopy(this.f17682oOooOoOooO, 0, jArr, i3, i4);
            System.arraycopy(this.f17683oOooooOooo, 0, objArrM17560O00ooO00oo, i3, this.f17681oOoOoOoO);
        }
        this.f17682oOooOoOooO = jArr;
        this.f17683oOooooOooo = objArrM17560O00ooO00oo;
        this.f17681oOoOoOoO = 0;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public synchronized Object m17562O0O0oO0O0o(long j) {
        return m17563O0OOoO0OOo(j, false);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Object m17563O0OOoO0OOo(long j, boolean z) {
        Object objM17566O0o00O0o00 = null;
        long j2 = Long.MAX_VALUE;
        while (this.f17680oOOoooOOoo > 0) {
            long j3 = j - this.f17682oOooOoOooO[this.f17681oOoOoOoO];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            objM17566O0o00O0o00 = m17566O0o00O0o00();
            j2 = j3;
        }
        return objM17566O0o00O0o00;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public synchronized Object m17564O0Oo0O0Oo0() {
        return this.f17680oOOoooOOoo == 0 ? null : m17566O0o00O0o00();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized Object m17565O0OooO0Ooo(long j) {
        return m17563O0OOoO0OOo(j, true);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Object m17566O0o00O0o00() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f17680oOOoooOOoo > 0);
        Object[] objArr = this.f17683oOooooOooo;
        int i = this.f17681oOoOoOoO;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f17681oOoOoOoO = (i + 1) % objArr.length;
        this.f17680oOOoooOOoo--;
        return obj;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public synchronized int m17567O0o0OO0o0O() {
        return this.f17680oOOoooOOoo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m17568oOOoooOOoo(long j) {
        if (this.f17680oOOoooOOoo > 0) {
            if (j <= this.f17682oOooOoOooO[((this.f17681oOoOoOoO + r0) - 1) % this.f17683oOooooOooo.length]) {
                m17569oOoOoOoO();
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized void m17569oOoOoOoO() {
        this.f17681oOoOoOoO = 0;
        this.f17680oOOoooOOoo = 0;
        Arrays.fill(this.f17683oOooooOooo, (Object) null);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void m17570oOooOoOooO(long j, Object obj) {
        m17568oOOoooOOoo(j);
        m17561O000oO000o();
        m17571oOooooOooo(j, obj);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m17571oOooooOooo(long j, Object obj) {
        int i = this.f17681oOoOoOoO;
        int i2 = this.f17680oOOoooOOoo;
        Object[] objArr = this.f17683oOooooOooo;
        int length = (i + i2) % objArr.length;
        this.f17682oOooOoOooO[length] = j;
        objArr[length] = obj;
        this.f17680oOOoooOOoo = i2 + 1;
    }

    public C6458OoOooOoOoo(int i) {
        this.f17682oOooOoOooO = new long[i];
        this.f17683oOooooOooo = m17560O00ooO00oo(i);
    }
}
