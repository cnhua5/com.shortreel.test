package com.bytedance.sdk.component.kg.fxn.kg;

import java.util.Arrays;

/* loaded from: classes3.dex */
final class sg extends hm {

    /* renamed from: sg, reason: collision with root package name */
    final transient byte[][] f20014sg;
    final transient int[] tw;

    public sg(fxn fxnVar, int i) {
        super(null);
        jq.fxn(fxnVar.kg, 0L, i);
        rb rbVar = fxnVar.fxn;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = rbVar.gff;
            int i6 = rbVar.kg;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            rbVar = rbVar.bh;
        }
        this.f20014sg = new byte[i4][];
        this.tw = new int[i4 * 2];
        rb rbVar2 = fxnVar.fxn;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f20014sg;
            bArr[i7] = rbVar2.fxn;
            int i8 = rbVar2.gff;
            int i9 = rbVar2.kg;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.tw;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            rbVar2.hm = true;
            i7++;
            rbVar2 = rbVar2.bh;
        }
    }

    private hm rb() {
        return new hm(hm());
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hm) {
            hm hmVar = (hm) obj;
            if (hmVar.gff() == gff() && fxn(0, hmVar, 0, gff())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public String fxn() {
        return rb().fxn();
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public int gff() {
        return this.tw[this.f20014sg.length - 1];
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public int hashCode() {
        int i = this.rb;
        if (i != 0) {
            return i;
        }
        int length = this.f20014sg.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.f20014sg[i2];
            int[] iArr = this.tw;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.rb = i3;
        return i3;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public byte[] hm() {
        int[] iArr = this.tw;
        byte[][] bArr = this.f20014sg;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.tw;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f20014sg[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public String kg() {
        return rb().kg();
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public String toString() {
        return rb().toString();
    }

    private int kg(int i) {
        int iBinarySearch = Arrays.binarySearch(this.tw, 0, this.f20014sg.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public hm fxn(int i, int i2) {
        return rb().fxn(i, i2);
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public byte fxn(int i) {
        jq.fxn(this.tw[this.f20014sg.length - 1], i, 1L);
        int iKg = kg(i);
        int i2 = iKg == 0 ? 0 : this.tw[iKg - 1];
        int[] iArr = this.tw;
        byte[][] bArr = this.f20014sg;
        return bArr[iKg][(i - i2) + iArr[bArr.length + iKg]];
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public boolean fxn(int i, hm hmVar, int i2, int i3) {
        if (i < 0 || i > gff() - i3) {
            return false;
        }
        int iKg = kg(i);
        while (i3 > 0) {
            int i4 = iKg == 0 ? 0 : this.tw[iKg - 1];
            int iMin = Math.min(i3, ((this.tw[iKg] - i4) + i4) - i);
            int[] iArr = this.tw;
            byte[][] bArr = this.f20014sg;
            if (!hmVar.fxn(i2, bArr[iKg], (i - i4) + iArr[bArr.length + iKg], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iKg++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.kg.fxn.kg.hm
    public boolean fxn(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > gff() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iKg = kg(i);
        while (i3 > 0) {
            int i4 = iKg == 0 ? 0 : this.tw[iKg - 1];
            int iMin = Math.min(i3, ((this.tw[iKg] - i4) + i4) - i);
            int[] iArr = this.tw;
            byte[][] bArr2 = this.f20014sg;
            if (!jq.fxn(bArr2[iKg], (i - i4) + iArr[bArr2.length + iKg], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iKg++;
        }
        return true;
    }
}
