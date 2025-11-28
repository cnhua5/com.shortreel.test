package p232o0ooo0oo;

import java.util.Arrays;

/* renamed from: o0ooɜo0ooșɜ.O0ooŵO0ooॷŵ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0ooO0oo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f17597oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long[] f17598oOooooOooo;

    public O0ooO0oo() {
        this(32);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public long[] m17416oOOoooOOoo() {
        return Arrays.copyOf(this.f17598oOooooOooo, this.f17597oOooOoOooO);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m17417oOoOoOoO() {
        return this.f17597oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17418oOooOoOooO(long j) {
        int i = this.f17597oOooOoOooO;
        long[] jArr = this.f17598oOooooOooo;
        if (i == jArr.length) {
            this.f17598oOooooOooo = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f17598oOooooOooo;
        int i2 = this.f17597oOooOoOooO;
        this.f17597oOooOoOooO = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long m17419oOooooOooo(int i) {
        if (i >= 0 && i < this.f17597oOooOoOooO) {
            return this.f17598oOooooOooo[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f17597oOooOoOooO);
    }

    public O0ooO0oo(int i) {
        this.f17598oOooooOooo = new long[i];
    }
}
