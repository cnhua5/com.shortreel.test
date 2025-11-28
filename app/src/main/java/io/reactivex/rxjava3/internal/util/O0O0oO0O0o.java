package io.reactivex.rxjava3.internal.util;

/* renamed from: io.reactivex.rxjava3.internal.util.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0O0oO0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Object[] f15669O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f15670oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f15671oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final float f15672oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f15673oOooooOooo;

    public O0O0oO0O0o() {
        this(16, 0.75f);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m13940oOoOoOoO(int i) {
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean m13941O000oO000o(Object obj) {
        Object obj2;
        Object[] objArr = this.f15669O000oO000o;
        int i = this.f15673oOooooOooo;
        int iM13940oOoOoOoO = m13940oOoOoOoO(obj.hashCode()) & i;
        Object obj3 = objArr[iM13940oOoOoOoO];
        if (obj3 == null) {
            return false;
        }
        if (obj3.equals(obj)) {
            return m13942O00ooO00oo(iM13940oOoOoOoO, objArr, i);
        }
        do {
            iM13940oOoOoOoO = (iM13940oOoOoOoO + 1) & i;
            obj2 = objArr[iM13940oOoOoOoO];
            if (obj2 == null) {
                return false;
            }
        } while (!obj2.equals(obj));
        return m13942O00ooO00oo(iM13940oOoOoOoO, objArr, i);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m13942O00ooO00oo(int i, Object[] objArr, int i2) {
        int i3;
        Object obj;
        this.f15671oOoOoOoO--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                obj = objArr[i3];
                if (obj == null) {
                    objArr[i] = null;
                    return true;
                }
                int iM13940oOoOoOoO = m13940oOoOoOoO(obj.hashCode()) & i2;
                if (i <= i3) {
                    if (i >= iM13940oOoOoOoO || iM13940oOoOoOoO > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else if (i < iM13940oOoOoOoO || iM13940oOoOoOoO <= i3) {
                    i4 = i3 + 1;
                }
            }
            objArr[i] = obj;
            i = i3;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m13943oOOoooOOoo() {
        Object obj;
        Object[] objArr = this.f15669O000oO000o;
        int length = objArr.length;
        int i = length << 1;
        int i2 = i - 1;
        Object[] objArr2 = new Object[i];
        int i3 = this.f15671oOoOoOoO;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.f15673oOooooOooo = i2;
                this.f15670oOOoooOOoo = (int) (i * this.f15672oOooOoOooO);
                this.f15669O000oO000o = objArr2;
                return;
            }
            do {
                length--;
                obj = objArr[length];
            } while (obj == null);
            int iM13940oOoOoOoO = m13940oOoOoOoO(obj.hashCode()) & i2;
            if (objArr2[iM13940oOoOoOoO] != null) {
                do {
                    iM13940oOoOoOoO = (iM13940oOoOoOoO + 1) & i2;
                } while (objArr2[iM13940oOoOoOoO] != null);
            }
            objArr2[iM13940oOoOoOoO] = objArr[length];
            i3 = i4;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m13944oOooOoOooO(Object obj) {
        Object obj2;
        Object[] objArr = this.f15669O000oO000o;
        int i = this.f15673oOooooOooo;
        int iM13940oOoOoOoO = m13940oOoOoOoO(obj.hashCode()) & i;
        Object obj3 = objArr[iM13940oOoOoOoO];
        if (obj3 != null) {
            if (obj3.equals(obj)) {
                return false;
            }
            do {
                iM13940oOoOoOoO = (iM13940oOoOoOoO + 1) & i;
                obj2 = objArr[iM13940oOoOoOoO];
                if (obj2 == null) {
                }
            } while (!obj2.equals(obj));
            return false;
        }
        objArr[iM13940oOoOoOoO] = obj;
        int i2 = this.f15671oOoOoOoO + 1;
        this.f15671oOoOoOoO = i2;
        if (i2 >= this.f15670oOOoooOOoo) {
            m13943oOOoooOOoo();
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Object[] m13945oOooooOooo() {
        return this.f15669O000oO000o;
    }

    public O0O0oO0O0o(int i, float f) {
        this.f15672oOooOoOooO = f;
        int iM13946oOooOoOooO = O0OOoO0OOo.m13946oOooOoOooO(i);
        this.f15673oOooooOooo = iM13946oOooOoOooO - 1;
        this.f15670oOOoooOOoo = (int) (f * iM13946oOooOoOooO);
        this.f15669O000oO000o = new Object[iM13946oOooOoOooO];
    }
}
