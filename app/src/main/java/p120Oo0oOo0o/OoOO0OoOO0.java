package p120Oo0oOo0o;

import android.util.SparseArray;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.O0Oo0O0Oo0;

/* renamed from: Oo0oɈOo0oٰɈ.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoOO0OoOO0 {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f3306oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final SparseArray f3308oOooooOooo = new SparseArray();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f3307oOooOoOooO = -1;

    public OoOO0OoOO0(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f3306oOoOoOoO = o0Oo0O0Oo0;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Object m2657O000oO000o(int i) {
        if (this.f3307oOooOoOooO == -1) {
            this.f3307oOooOoOooO = 0;
        }
        while (true) {
            int i2 = this.f3307oOooOoOooO;
            if (i2 <= 0 || i >= this.f3308oOooooOooo.keyAt(i2)) {
                break;
            }
            this.f3307oOooOoOooO--;
        }
        while (this.f3307oOooOoOooO < this.f3308oOooooOooo.size() - 1 && i >= this.f3308oOooooOooo.keyAt(this.f3307oOooOoOooO + 1)) {
            this.f3307oOooOoOooO++;
        }
        return this.f3308oOooooOooo.valueAt(this.f3307oOooOoOooO);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Object m2658O00ooO00oo() {
        return this.f3308oOooooOooo.valueAt(r0.size() - 1);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m2659O0O0oO0O0o() {
        return this.f3308oOooooOooo.size() == 0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m2660oOOoooOOoo(int i) {
        int i2 = 0;
        while (i2 < this.f3308oOooooOooo.size() - 1) {
            int i3 = i2 + 1;
            if (i < this.f3308oOooooOooo.keyAt(i3)) {
                return;
            }
            this.f3306oOoOoOoO.accept(this.f3308oOooooOooo.valueAt(i2));
            this.f3308oOooooOooo.removeAt(i2);
            int i4 = this.f3307oOooOoOooO;
            if (i4 > 0) {
                this.f3307oOooOoOooO = i4 - 1;
            }
            i2 = i3;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m2661oOoOoOoO(int i) {
        for (int size = this.f3308oOooooOooo.size() - 1; size >= 0 && i < this.f3308oOooooOooo.keyAt(size); size--) {
            this.f3306oOoOoOoO.accept(this.f3308oOooooOooo.valueAt(size));
            this.f3308oOooooOooo.removeAt(size);
        }
        this.f3307oOooOoOooO = this.f3308oOooooOooo.size() > 0 ? Math.min(this.f3307oOooOoOooO, this.f3308oOooooOooo.size() - 1) : -1;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m2662oOooOoOooO(int i, Object obj) {
        if (this.f3307oOooOoOooO == -1) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3308oOooooOooo.size() == 0);
            this.f3307oOooOoOooO = 0;
        }
        if (this.f3308oOooooOooo.size() > 0) {
            SparseArray sparseArray = this.f3308oOooooOooo;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= iKeyAt);
            if (iKeyAt == i) {
                O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f3306oOoOoOoO;
                SparseArray sparseArray2 = this.f3308oOooooOooo;
                o0Oo0O0Oo0.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f3308oOooooOooo.append(i, obj);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m2663oOooooOooo() {
        for (int i = 0; i < this.f3308oOooooOooo.size(); i++) {
            this.f3306oOoOoOoO.accept(this.f3308oOooooOooo.valueAt(i));
        }
        this.f3307oOooOoOooO = -1;
        this.f3308oOooooOooo.clear();
    }
}
