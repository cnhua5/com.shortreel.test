package p211o0Ooo0Oo;

import java.util.Arrays;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6363O0o0OO0o0O implements InterfaceC6376oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f17177O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f17178O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public C6375oOooOoOooO[] f17179O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f17180oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final byte[] f17181oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean f17182oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f17183oOooooOooo;

    public C6363O0o0OO0o0O(boolean z, int i) {
        this(z, i, 0);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized void m16918O000oO000o(int i) {
        boolean z = i < this.f17180oOOoooOOoo;
        this.f17180oOOoooOOoo = i;
        if (z) {
            trim();
        }
    }

    @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo
    public synchronized C6375oOooOoOooO allocate() {
        C6375oOooOoOooO c6375oOooOoOooO;
        try {
            this.f17177O000oO000o++;
            int i = this.f17178O00ooO00oo;
            if (i > 0) {
                C6375oOooOoOooO[] c6375oOooOoOooOArr = this.f17179O0O0oO0O0o;
                int i2 = i - 1;
                this.f17178O00ooO00oo = i2;
                c6375oOooOoOooO = (C6375oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(c6375oOooOoOooOArr[i2]);
                this.f17179O0O0oO0O0o[this.f17178O00ooO00oo] = null;
            } else {
                c6375oOooOoOooO = new C6375oOooOoOooO(new byte[this.f17183oOooooOooo], 0);
                int i3 = this.f17177O000oO000o;
                C6375oOooOoOooO[] c6375oOooOoOooOArr2 = this.f17179O0O0oO0O0o;
                if (i3 > c6375oOooOoOooOArr2.length) {
                    this.f17179O0O0oO0O0o = (C6375oOooOoOooO[]) Arrays.copyOf(c6375oOooOoOooOArr2, c6375oOooOoOooOArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return c6375oOooOoOooO;
    }

    @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo
    public int getIndividualAllocationLength() {
        return this.f17183oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public synchronized void m16919oOOoooOOoo() {
        if (this.f17182oOooOoOooO) {
            m16918O000oO000o(0);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized int m16920oOoOoOoO() {
        return this.f17177O000oO000o * this.f17183oOooooOooo;
    }

    @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void mo16921oOooOoOooO(InterfaceC6376oOooooOooo.oOooOoOooO oooooooooo) {
        while (oooooooooo != null) {
            try {
                C6375oOooOoOooO[] c6375oOooOoOooOArr = this.f17179O0O0oO0O0o;
                int i = this.f17178O00ooO00oo;
                this.f17178O00ooO00oo = i + 1;
                c6375oOooOoOooOArr[i] = oooooooooo.getAllocation();
                this.f17177O000oO000o--;
                oooooooooo = oooooooooo.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void mo16922oOooooOooo(C6375oOooOoOooO c6375oOooOoOooO) {
        C6375oOooOoOooO[] c6375oOooOoOooOArr = this.f17179O0O0oO0O0o;
        int i = this.f17178O00ooO00oo;
        this.f17178O00ooO00oo = i + 1;
        c6375oOooOoOooOArr[i] = c6375oOooOoOooO;
        this.f17177O000oO000o--;
        notifyAll();
    }

    @Override // p211o0Ooo0Oo.InterfaceC6376oOooooOooo
    public synchronized void trim() {
        try {
            int i = 0;
            int iMax = Math.max(0, AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(this.f17180oOOoooOOoo, this.f17183oOooooOooo) - this.f17177O000oO000o);
            int i2 = this.f17178O00ooO00oo;
            if (iMax >= i2) {
                return;
            }
            if (this.f17181oOoOoOoO != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    C6375oOooOoOooO c6375oOooOoOooO = (C6375oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f17179O0O0oO0O0o[i]);
                    if (c6375oOooOoOooO.f17244oOooOoOooO == this.f17181oOoOoOoO) {
                        i++;
                    } else {
                        C6375oOooOoOooO c6375oOooOoOooO2 = (C6375oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f17179O0O0oO0O0o[i3]);
                        if (c6375oOooOoOooO2.f17244oOooOoOooO != this.f17181oOoOoOoO) {
                            i3--;
                        } else {
                            C6375oOooOoOooO[] c6375oOooOoOooOArr = this.f17179O0O0oO0O0o;
                            c6375oOooOoOooOArr[i] = c6375oOooOoOooO2;
                            c6375oOooOoOooOArr[i3] = c6375oOooOoOooO;
                            i3--;
                            i++;
                        }
                    }
                }
                iMax = Math.max(iMax, i);
                if (iMax >= this.f17178O00ooO00oo) {
                    return;
                }
            }
            Arrays.fill(this.f17179O0O0oO0O0o, iMax, this.f17178O00ooO00oo, (Object) null);
            this.f17178O00ooO00oo = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public C6363O0o0OO0o0O(boolean z, int i, int i2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i > 0);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i2 >= 0);
        this.f17182oOooOoOooO = z;
        this.f17183oOooooOooo = i;
        this.f17178O00ooO00oo = i2;
        this.f17179O0O0oO0O0o = new C6375oOooOoOooO[i2 + 100];
        if (i2 <= 0) {
            this.f17181oOoOoOoO = null;
            return;
        }
        this.f17181oOoOoOoO = new byte[i2 * i];
        for (int i3 = 0; i3 < i2; i3++) {
            this.f17179O0O0oO0O0o[i3] = new C6375oOooOoOooO(this.f17181oOoOoOoO, i3 * i);
        }
    }
}
