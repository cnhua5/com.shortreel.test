package io.reactivex.rxjava3.internal.util;

/* renamed from: io.reactivex.rxjava3.internal.util.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C5932oOooOoOooO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f15675oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Object[] f15676oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f15677oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object[] f15678oOooooOooo;

    public C5932oOooOoOooO(int i) {
        this.f15677oOooOoOooO = i;
        Object[] objArr = new Object[i + 1];
        this.f15678oOooooOooo = objArr;
        this.f15676oOoOoOoO = objArr;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m13956oOoOoOoO(Object obj) {
        this.f15678oOooooOooo[0] = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m13957oOooOoOooO(p119Oo0oOOo0oO.InterfaceC1197oOooooOooo r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f15678oOooooOooo
            int r1 = r4.f15677oOooOoOooO
        L4:
            r2 = 0
            if (r0 == 0) goto L1e
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = io.reactivex.rxjava3.internal.util.O00ooO00oo.m13938oOooOoOooO(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.util.C5932oOooOoOooO.m13957oOooOoOooO(Oo0oOΨOo0oOȖΨ.oOoooĚoOoooюĚ):boolean");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m13958oOooooOooo(Object obj) {
        int i = this.f15677oOooOoOooO;
        int i2 = this.f15675oOOoooOOoo;
        if (i2 == i) {
            Object[] objArr = new Object[i + 1];
            this.f15676oOoOoOoO[i] = objArr;
            this.f15676oOoOoOoO = objArr;
            i2 = 0;
        }
        this.f15676oOoOoOoO[i2] = obj;
        this.f15675oOOoooOOoo = i2 + 1;
    }
}
