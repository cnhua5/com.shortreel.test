package com.bytedance.adsdk.ugeno.rb;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
class hm {
    static final /* synthetic */ boolean gff = true;
    private long[] bh;
    int[] fxn;
    private final com.bytedance.adsdk.ugeno.rb.fxn hm;
    long[] kg;
    private boolean[] rb;

    public static class fxn {
        List<gff> fxn;
        int kg;

        public void fxn() {
            this.fxn = null;
            this.kg = 0;
        }
    }

    public static class kg implements Comparable<kg> {
        int fxn;
        int kg;

        private kg() {
        }

        @Override // java.lang.Comparable
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public int compareTo(kg kgVar) {
            int i = this.kg;
            int i2 = kgVar.kg;
            return i != i2 ? i - i2 : this.fxn - kgVar.fxn;
        }

        public String toString() {
            return "Order{order=" + this.kg + ", index=" + this.fxn + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public hm(com.bytedance.adsdk.ugeno.rb.fxn fxnVar) {
        this.hm = fxnVar;
    }

    private int bh(com.bytedance.adsdk.ugeno.rb.kg kgVar, boolean z) {
        return z ? kgVar.xdg() : kgVar.ckl();
    }

    private int gff(boolean z) {
        return z ? this.hm.getPaddingTop() : this.hm.getPaddingStart();
    }

    private int hm(boolean z) {
        return z ? this.hm.getPaddingBottom() : this.hm.getPaddingEnd();
    }

    private int rb(com.bytedance.adsdk.ugeno.rb.kg kgVar, boolean z) {
        return z ? kgVar.zu() : kgVar.rlu();
    }

    public int fxn(long j) {
        return (int) j;
    }

    public int kg(long j) {
        return (int) (j >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] fxn(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.hm.getFlexItemCount();
        List<kg> listKg = kg(flexItemCount);
        kg kgVar = new kg();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.rb.kg)) {
            kgVar.kg = 1;
        } else {
            kgVar.kg = ((com.bytedance.adsdk.ugeno.rb.kg) layoutParams).gff();
        }
        if (i == -1 || i == flexItemCount || i >= this.hm.getFlexItemCount()) {
            kgVar.fxn = flexItemCount;
        } else {
            kgVar.fxn = i;
            while (i < flexItemCount) {
                listKg.get(i).fxn++;
                i++;
            }
        }
        listKg.add(kgVar);
        return fxn(flexItemCount + 1, listKg, sparseIntArray);
    }

    public long kg(int i, int i2) {
        return (i & 4294967295L) | (i2 << 32);
    }

    private int gff(com.bytedance.adsdk.ugeno.rb.kg kgVar, boolean z) {
        if (z) {
            return kgVar.rlu();
        }
        return kgVar.zu();
    }

    private int hm(com.bytedance.adsdk.ugeno.rb.kg kgVar, boolean z) {
        if (z) {
            return kgVar.ckl();
        }
        return kgVar.xdg();
    }

    private List<kg> kg(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) this.hm.fxn(i2).getLayoutParams();
            kg kgVar2 = new kg();
            kgVar2.kg = kgVar.gff();
            kgVar2.fxn = i2;
            arrayList.add(kgVar2);
        }
        return arrayList;
    }

    private void gff(int i) {
        boolean[] zArr = this.rb;
        if (zArr == null) {
            this.rb = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.rb = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean kg(SparseIntArray sparseIntArray) {
        int flexItemCount = this.hm.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewFxn = this.hm.fxn(i);
            if (viewFxn != null && ((com.bytedance.adsdk.ugeno.rb.kg) viewFxn.getLayoutParams()).gff() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public void kg(fxn fxnVar, int i, int i2) {
        fxn(fxnVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<gff>) null);
    }

    private int kg(boolean z) {
        if (z) {
            return this.hm.getPaddingEnd();
        }
        return this.hm.getPaddingBottom();
    }

    public int[] fxn(SparseIntArray sparseIntArray) {
        int flexItemCount = this.hm.getFlexItemCount();
        return fxn(flexItemCount, kg(flexItemCount), sparseIntArray);
    }

    private int kg(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] fxn(int i, List<kg> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (kg kgVar : list) {
            int i3 = kgVar.fxn;
            iArr[i2] = i3;
            sparseIntArray.append(i3, kgVar.kg);
            i2++;
        }
        return iArr;
    }

    private int kg(com.bytedance.adsdk.ugeno.rb.kg kgVar, boolean z) {
        if (z) {
            return kgVar.kg();
        }
        return kgVar.fxn();
    }

    private void kg(int i, int i2, gff gffVar, int i3, int i4, boolean z) {
        float f;
        float f2;
        int iMax;
        int iSg;
        int i5 = gffVar.rb;
        float f3 = gffVar.dgx;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 > i5) {
            return;
        }
        float f5 = (i5 - i3) / f3;
        gffVar.rb = i4 + gffVar.bh;
        if (!z) {
            gffVar.f19937sg = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < gffVar.tw) {
            int i8 = gffVar.ckl + i6;
            View viewKg = this.hm.kg(i8);
            if (viewKg == null || viewKg.getVisibility() == 8) {
                f = f4;
                f2 = f5;
            } else {
                com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) viewKg.getLayoutParams();
                int flexDirection = this.hm.getFlexDirection();
                f = f4;
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewKg.getMeasuredHeight();
                    long[] jArr = this.bh;
                    if (jArr != null) {
                        measuredHeight = kg(jArr[i8]);
                    }
                    int measuredWidth = viewKg.getMeasuredWidth();
                    long[] jArr2 = this.bh;
                    if (jArr2 != null) {
                        measuredWidth = fxn(jArr2[i8]);
                    }
                    if (!this.rb[i8] && kgVar.rb() > f) {
                        float fRb = measuredHeight - (kgVar.rb() * f5);
                        if (i6 == gffVar.tw - 1) {
                            fRb += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fRb);
                        if (iRound < kgVar.tw()) {
                            iRound = kgVar.tw();
                            this.rb[i8] = true;
                            gffVar.dgx -= kgVar.rb();
                            z2 = true;
                        } else {
                            f6 += fRb - iRound;
                            double d = f6;
                            if (d > 1.0d) {
                                iRound++;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f6 += 1.0f;
                            }
                        }
                        int iFxn = fxn(i, kgVar, gffVar.rlu);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewKg.measure(iFxn, iMakeMeasureSpec);
                        int measuredWidth2 = viewKg.getMeasuredWidth();
                        int measuredHeight2 = viewKg.getMeasuredHeight();
                        fxn(i8, iFxn, iMakeMeasureSpec, viewKg);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i7, measuredWidth + kgVar.rlu() + kgVar.ckl() + this.hm.fxn(viewKg));
                    gffVar.rb += measuredHeight + kgVar.zu() + kgVar.xdg();
                    f2 = f5;
                } else {
                    int measuredWidth3 = viewKg.getMeasuredWidth();
                    long[] jArr3 = this.bh;
                    if (jArr3 != null) {
                        measuredWidth3 = fxn(jArr3[i8]);
                    }
                    int measuredHeight3 = viewKg.getMeasuredHeight();
                    long[] jArr4 = this.bh;
                    f2 = f5;
                    if (jArr4 != null) {
                        measuredHeight3 = kg(jArr4[i8]);
                    }
                    if (!this.rb[i8] && kgVar.rb() > f) {
                        float fRb2 = measuredWidth3 - (f2 * kgVar.rb());
                        if (i6 == gffVar.tw - 1) {
                            fRb2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fRb2);
                        if (iRound2 < kgVar.sg()) {
                            iSg = kgVar.sg();
                            this.rb[i8] = true;
                            gffVar.dgx -= kgVar.rb();
                            z2 = true;
                        } else {
                            f6 += fRb2 - iRound2;
                            double d2 = f6;
                            if (d2 > 1.0d) {
                                iSg = iRound2 + 1;
                                f6 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iSg = iRound2 - 1;
                                f6 += 1.0f;
                            } else {
                                iSg = iRound2;
                            }
                        }
                        int iKg = kg(i2, kgVar, gffVar.rlu);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iSg, 1073741824);
                        viewKg.measure(iMakeMeasureSpec2, iKg);
                        int measuredWidth4 = viewKg.getMeasuredWidth();
                        int measuredHeight4 = viewKg.getMeasuredHeight();
                        fxn(i8, iMakeMeasureSpec2, iKg, viewKg);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i7, measuredHeight3 + kgVar.zu() + kgVar.xdg() + this.hm.fxn(viewKg));
                    gffVar.rb += measuredWidth3 + kgVar.rlu() + kgVar.ckl();
                    iMax = iMax2;
                }
                gffVar.f19937sg = Math.max(gffVar.f19937sg, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == gffVar.rb) {
            return;
        }
        kg(i, i2, gffVar, i3, i4, true);
    }

    public void fxn(fxn fxnVar, int i, int i2) {
        fxn(fxnVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<gff>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void fxn(fxn fxnVar, int i, int i2, int i3, int i4, int i5, List<gff> list) {
        int i6;
        fxn fxnVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iFxn;
        int i12;
        int i13;
        int i14;
        gff gffVar;
        int i15;
        int i16;
        boolean z;
        int i17;
        boolean z2;
        int i18;
        int i19 = i;
        boolean zFxn = this.hm.fxn();
        int mode = View.MeasureSpec.getMode(i19);
        int size = View.MeasureSpec.getSize(i19);
        List<gff> arrayList = list == null ? new ArrayList() : list;
        fxnVar.fxn = arrayList;
        boolean z3 = i5 == -1;
        int iFxn2 = fxn(zFxn);
        int iKg = kg(zFxn);
        int iGff = gff(zFxn);
        int iHm = hm(zFxn);
        gff gffVar2 = new gff();
        int i20 = i4;
        gffVar2.ckl = i20;
        int i21 = iFxn2 + iKg;
        gffVar2.rb = i21;
        int flexItemCount = this.hm.getFlexItemCount();
        boolean z4 = z3;
        gff gffVar3 = gffVar2;
        int i22 = Integer.MIN_VALUE;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (true) {
            if (i20 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                fxnVar2 = fxnVar;
                break;
            }
            View viewKg = this.hm.kg(i20);
            if (viewKg == null) {
                if (fxn(i20, flexItemCount, gffVar3)) {
                    fxn(arrayList, gffVar3, i20, i23);
                }
                i7 = i21;
            } else {
                i7 = i21;
                if (viewKg.getVisibility() == 8) {
                    gffVar3.jq++;
                    gffVar3.tw++;
                    if (fxn(i20, flexItemCount, gffVar3)) {
                        fxn(arrayList, gffVar3, i20, i23);
                    }
                } else {
                    if (viewKg instanceof CompoundButton) {
                        fxn((CompoundButton) viewKg);
                    }
                    com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) viewKg.getLayoutParams();
                    int i25 = flexItemCount;
                    if (kgVar.bh() == 4) {
                        gffVar3.zu.add(Integer.valueOf(i20));
                    }
                    int iFxn3 = fxn(kgVar, zFxn);
                    if (kgVar.mvp() != -1.0f && mode == 1073741824) {
                        iFxn3 = Math.round(size * kgVar.mvp());
                    }
                    if (zFxn) {
                        i9 = mode;
                        iFxn = this.hm.fxn(i19, i7 + gff(kgVar, true) + hm(kgVar, true), iFxn3);
                        i8 = size;
                        i10 = i23;
                        int iKg2 = this.hm.kg(i2, iGff + iHm + rb(kgVar, true) + bh(kgVar, true) + i23, kg(kgVar, true));
                        viewKg.measure(iFxn, iKg2);
                        fxn(i20, iFxn, iKg2, viewKg);
                        i11 = 0;
                    } else {
                        i8 = size;
                        i9 = mode;
                        i10 = i23;
                        i11 = 0;
                        int iFxn4 = this.hm.fxn(i2, iGff + iHm + rb(kgVar, false) + bh(kgVar, false) + i10, kg(kgVar, false));
                        int iKg3 = this.hm.kg(i19, i7 + gff(kgVar, false) + hm(kgVar, false), iFxn3);
                        viewKg.measure(iFxn4, iKg3);
                        fxn(i20, iFxn4, iKg3, viewKg);
                        iFxn = iKg3;
                    }
                    fxn(viewKg, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewKg.getMeasuredState());
                    int i26 = i11;
                    i12 = i20;
                    int i27 = iFxn;
                    gff gffVar4 = gffVar3;
                    int i28 = i24;
                    i13 = i7;
                    i14 = i10;
                    boolean z5 = zFxn;
                    size = i8;
                    if (fxn(viewKg, i9, size, gffVar3.rb, fxn(viewKg, zFxn) + gff(kgVar, zFxn) + hm(kgVar, zFxn), kgVar, i12, i28, arrayList.size())) {
                        if (gffVar4.kg() > 0) {
                            fxn(arrayList, gffVar4, i12 > 0 ? i12 - 1 : i26, i14);
                            i18 = i14 + gffVar4.f19937sg;
                        } else {
                            i18 = i14;
                        }
                        if (z5) {
                            if (kgVar.kg() == -1) {
                                com.bytedance.adsdk.ugeno.rb.fxn fxnVar3 = this.hm;
                                viewKg.measure(i27, fxnVar3.kg(i2, fxnVar3.getPaddingTop() + this.hm.getPaddingBottom() + kgVar.zu() + kgVar.xdg() + i18, kgVar.kg()));
                                fxn(viewKg, i12);
                            }
                        } else if (kgVar.fxn() == -1) {
                            com.bytedance.adsdk.ugeno.rb.fxn fxnVar4 = this.hm;
                            viewKg.measure(fxnVar4.fxn(i2, fxnVar4.getPaddingLeft() + this.hm.getPaddingRight() + kgVar.rlu() + kgVar.ckl() + i18, kgVar.fxn()), i27);
                            fxn(viewKg, i12);
                        }
                        gff gffVar5 = new gff();
                        gffVar5.tw = 1;
                        gffVar5.rb = i13;
                        gffVar5.ckl = i12;
                        i14 = i18;
                        i15 = i26;
                        gffVar = gffVar5;
                        i16 = Integer.MIN_VALUE;
                    } else {
                        gffVar = gffVar4;
                        gffVar.tw++;
                        i15 = i28 + 1;
                        i16 = i22;
                    }
                    gffVar.rmu = (gffVar.rmu ? 1 : 0) | (kgVar.hm() != 0.0f ? 1 : i26);
                    gffVar.je = (gffVar.je ? 1 : 0) | (kgVar.rb() != 0.0f ? 1 : i26);
                    int[] iArr = this.fxn;
                    if (iArr != null) {
                        iArr[i12] = arrayList.size();
                    }
                    z = z5;
                    gffVar.rb += fxn(viewKg, z) + gff(kgVar, z) + hm(kgVar, z);
                    gffVar.hie += kgVar.hm();
                    gffVar.dgx += kgVar.rb();
                    this.hm.fxn(viewKg, i12, i15, gffVar);
                    int iMax = Math.max(i16, kg(viewKg, z) + rb(kgVar, z) + bh(kgVar, z) + this.hm.fxn(viewKg));
                    gffVar.f19937sg = Math.max(gffVar.f19937sg, iMax);
                    if (z) {
                        if (this.hm.getFlexWrap() != 2) {
                            gffVar.mvp = Math.max(gffVar.mvp, viewKg.getBaseline() + kgVar.zu());
                        } else {
                            gffVar.mvp = Math.max(gffVar.mvp, (viewKg.getMeasuredHeight() - viewKg.getBaseline()) + kgVar.xdg());
                        }
                    }
                    i17 = i25;
                    if (fxn(i12, i17, gffVar)) {
                        fxn(arrayList, gffVar, i12, i14);
                        i14 += gffVar.f19937sg;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).xdg >= i5 && i12 >= i5 && !z4) {
                            i14 = -gffVar.fxn();
                            z2 = true;
                        }
                        if (i14 <= i3 && z2) {
                            fxnVar2 = fxnVar;
                            i6 = iCombineMeasuredStates;
                            break;
                        }
                        i22 = iMax;
                        z4 = z2;
                        i24 = i15;
                        int i29 = i12 + 1;
                        zFxn = z;
                        gffVar3 = gffVar;
                        i21 = i13;
                        i23 = i14;
                        i19 = i;
                        flexItemCount = i17;
                        i20 = i29;
                        mode = i9;
                    }
                    z2 = z4;
                    if (i14 <= i3) {
                    }
                    i22 = iMax;
                    z4 = z2;
                    i24 = i15;
                    int i292 = i12 + 1;
                    zFxn = z;
                    gffVar3 = gffVar;
                    i21 = i13;
                    i23 = i14;
                    i19 = i;
                    flexItemCount = i17;
                    i20 = i292;
                    mode = i9;
                }
            }
            i12 = i20;
            i9 = mode;
            i17 = flexItemCount;
            i14 = i23;
            z = zFxn;
            i13 = i7;
            gffVar = gffVar3;
            int i2922 = i12 + 1;
            zFxn = z;
            gffVar3 = gffVar;
            i21 = i13;
            i23 = i14;
            i19 = i;
            flexItemCount = i17;
            i20 = i2922;
            mode = i9;
        }
        fxnVar2.kg = i6;
    }

    private int kg(int i, com.bytedance.adsdk.ugeno.rb.kg kgVar, int i2) {
        com.bytedance.adsdk.ugeno.rb.fxn fxnVar = this.hm;
        int iKg = fxnVar.kg(i, fxnVar.getPaddingTop() + this.hm.getPaddingBottom() + kgVar.zu() + kgVar.xdg() + i2, kgVar.kg());
        int size = View.MeasureSpec.getSize(iKg);
        if (size > kgVar.hie()) {
            return View.MeasureSpec.makeMeasureSpec(kgVar.hie(), View.MeasureSpec.getMode(iKg));
        }
        return size < kgVar.tw() ? View.MeasureSpec.makeMeasureSpec(kgVar.tw(), View.MeasureSpec.getMode(iKg)) : iKg;
    }

    public void kg(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.hm.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        }
        List<gff> flexLinesInternal = this.hm.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.hm.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f19937sg = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.hm.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    gff gffVar = new gff();
                    gffVar.f19937sg = i5;
                    flexLinesInternal.add(0, gffVar);
                    return;
                }
                if (alignContent == 2) {
                    this.hm.setFlexLines(fxn(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                gff gffVar2 = new gff();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    gffVar2.f19937sg = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    gffVar2.f19937sg = Math.round(size3);
                                }
                                int i6 = gffVar2.f19937sg;
                                f += size3 - i6;
                                if (f > 1.0f) {
                                    gffVar2.f19937sg = i6 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    gffVar2.f19937sg = i6 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(gffVar2);
                            }
                            i4++;
                        }
                        this.hm.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.hm.setFlexLines(fxn(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    gff gffVar3 = new gff();
                    gffVar3.f19937sg = size5;
                    for (gff gffVar4 : flexLinesInternal) {
                        arrayList2.add(gffVar3);
                        arrayList2.add(gffVar4);
                        arrayList2.add(gffVar3);
                    }
                    this.hm.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        gff gffVar5 = flexLinesInternal.get(i4);
                        float f3 = gffVar5.f19937sg + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        gffVar5.f19937sg = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    private void fxn(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) compoundButton.getLayoutParams();
        int iSg = kgVar.sg();
        int iTw = kgVar.tw();
        Drawable drawableFxn = com.bytedance.adsdk.ugeno.sg.rb.fxn(compoundButton);
        int minimumWidth = drawableFxn == null ? 0 : drawableFxn.getMinimumWidth();
        int minimumHeight = drawableFxn != null ? drawableFxn.getMinimumHeight() : 0;
        if (iSg == -1) {
            iSg = minimumWidth;
        }
        kgVar.fxn(iSg);
        if (iTw == -1) {
            iTw = minimumHeight;
        }
        kgVar.kg(iTw);
    }

    private int fxn(boolean z) {
        if (z) {
            return this.hm.getPaddingStart();
        }
        return this.hm.getPaddingTop();
    }

    private int fxn(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void kg(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - kgVar.rlu()) - kgVar.ckl()) - this.hm.fxn(view), kgVar.sg()), kgVar.jq());
        long[] jArr = this.bh;
        if (jArr != null) {
            measuredHeight = kg(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        fxn(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int fxn(com.bytedance.adsdk.ugeno.rb.kg kgVar, boolean z) {
        if (z) {
            return kgVar.fxn();
        }
        return kgVar.kg();
    }

    private boolean fxn(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.rb.kg kgVar, int i5, int i6, int i7) {
        if (this.hm.getFlexWrap() == 0) {
            return false;
        }
        if (kgVar.dgx()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.hm.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iFxn = this.hm.fxn(view, i5, i6);
        if (iFxn > 0) {
            i4 += iFxn;
        }
        return i2 < i3 + i4;
    }

    private boolean fxn(int i, int i2, gff gffVar) {
        return i == i2 - 1 && gffVar.kg() != 0;
    }

    private void fxn(List<gff> list, gff gffVar, int i, int i2) {
        gffVar.rlu = i2;
        this.hm.fxn(gffVar);
        gffVar.xdg = i;
        list.add(gffVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.rb.kg r0 = (com.bytedance.adsdk.ugeno.rb.kg) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.sg()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.sg()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.jq()
            if (r1 <= r3) goto L26
            int r1 = r0.jq()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.tw()
            if (r2 >= r5) goto L32
            int r2 = r0.tw()
            goto L3e
        L32:
            int r5 = r0.hie()
            if (r2 <= r5) goto L3d
            int r2 = r0.hie()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.fxn(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.rb.hm.fxn(android.view.View, int):void");
    }

    public void fxn(int i, int i2) {
        fxn(i, i2, 0);
    }

    public void fxn(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        gff(this.hm.getFlexItemCount());
        if (i3 >= this.hm.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.hm.getFlexDirection();
        int flexDirection2 = this.hm.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.hm.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.hm.getPaddingLeft();
            paddingRight = this.hm.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.hm.getLargestMainSize();
            }
            paddingLeft = this.hm.getPaddingTop();
            paddingRight = this.hm.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = size;
        int[] iArr = this.fxn;
        int i8 = iArr != null ? iArr[i3] : 0;
        List<gff> flexLinesInternal = this.hm.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            gff gffVar = flexLinesInternal.get(i8);
            int i9 = gffVar.rb;
            if (i9 < i7 && gffVar.rmu) {
                i4 = i;
                i5 = i2;
                fxn(i4, i5, gffVar, i7, i6, false);
            } else {
                i4 = i;
                i5 = i2;
                if (i9 > i7 && gffVar.je) {
                    kg(i4, i5, gffVar, i7, i6, false);
                }
            }
            i8++;
            i = i4;
            i2 = i5;
        }
    }

    private void fxn(int i, int i2, gff gffVar, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        float f3 = gffVar.hie;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = gffVar.rb)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        gffVar.rb = i4 + gffVar.bh;
        if (!z) {
            gffVar.f19937sg = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < gffVar.tw) {
            int i8 = gffVar.ckl + i6;
            View viewKg = this.hm.kg(i8);
            if (viewKg == null || viewKg.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) viewKg.getLayoutParams();
                int flexDirection = this.hm.getFlexDirection();
                f = f4;
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewKg.getMeasuredHeight();
                    long[] jArr = this.bh;
                    if (jArr != null) {
                        measuredHeight = kg(jArr[i8]);
                    }
                    int measuredWidth = viewKg.getMeasuredWidth();
                    long[] jArr2 = this.bh;
                    f2 = f5;
                    boolean z3 = z2;
                    if (jArr2 != null) {
                        measuredWidth = fxn(jArr2[i8]);
                    }
                    if (this.rb[i8] || kgVar.hm() <= f) {
                        z2 = z3;
                    } else {
                        float fHm = measuredHeight + (kgVar.hm() * f2);
                        if (i6 == gffVar.tw - 1) {
                            fHm += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fHm);
                        if (iRound > kgVar.hie()) {
                            iRound = kgVar.hie();
                            this.rb[i8] = true;
                            gffVar.hie -= kgVar.hm();
                            z2 = true;
                        } else {
                            f6 += fHm - iRound;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                d2 = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d2 = d3 + 1.0d;
                                }
                                z2 = z3;
                            }
                            f6 = (float) d2;
                            z2 = z3;
                        }
                        int iFxn = fxn(i, kgVar, gffVar.rlu);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewKg.measure(iFxn, iMakeMeasureSpec);
                        int measuredWidth2 = viewKg.getMeasuredWidth();
                        int measuredHeight2 = viewKg.getMeasuredHeight();
                        fxn(i8, iFxn, iMakeMeasureSpec, viewKg);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i7, measuredWidth + kgVar.rlu() + kgVar.ckl() + this.hm.fxn(viewKg));
                    gffVar.rb += measuredHeight + kgVar.zu() + kgVar.xdg();
                } else {
                    f2 = f5;
                    boolean z4 = z2;
                    int measuredWidth3 = viewKg.getMeasuredWidth();
                    long[] jArr3 = this.bh;
                    if (jArr3 != null) {
                        measuredWidth3 = fxn(jArr3[i8]);
                    }
                    int measuredHeight3 = viewKg.getMeasuredHeight();
                    long[] jArr4 = this.bh;
                    if (jArr4 != null) {
                        measuredHeight3 = kg(jArr4[i8]);
                    }
                    if (this.rb[i8] || kgVar.hm() <= f) {
                        z2 = z4;
                    } else {
                        float fHm2 = measuredWidth3 + (kgVar.hm() * f2);
                        if (i6 == gffVar.tw - 1) {
                            fHm2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fHm2);
                        if (iRound2 > kgVar.jq()) {
                            iRound2 = kgVar.jq();
                            this.rb[i8] = true;
                            gffVar.hie -= kgVar.hm();
                            z2 = true;
                        } else {
                            f6 += fHm2 - iRound2;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d = d4 + 1.0d;
                                }
                                z2 = z4;
                            }
                            f6 = (float) d;
                            z2 = z4;
                        }
                        int iKg = kg(i2, kgVar, gffVar.rlu);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewKg.measure(iMakeMeasureSpec2, iKg);
                        int measuredWidth4 = viewKg.getMeasuredWidth();
                        int measuredHeight4 = viewKg.getMeasuredHeight();
                        fxn(i8, iMakeMeasureSpec2, iKg, viewKg);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i7, measuredHeight3 + kgVar.zu() + kgVar.xdg() + this.hm.fxn(viewKg));
                    gffVar.rb += measuredWidth3 + kgVar.rlu() + kgVar.ckl();
                    iMax = iMax2;
                }
                gffVar.f19937sg = Math.max(gffVar.f19937sg, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == gffVar.rb) {
            return;
        }
        fxn(i, i2, gffVar, i3, i4, true);
    }

    private int fxn(int i, com.bytedance.adsdk.ugeno.rb.kg kgVar, int i2) {
        com.bytedance.adsdk.ugeno.rb.fxn fxnVar = this.hm;
        int iFxn = fxnVar.fxn(i, fxnVar.getPaddingLeft() + this.hm.getPaddingRight() + kgVar.rlu() + kgVar.ckl() + i2, kgVar.fxn());
        int size = View.MeasureSpec.getSize(iFxn);
        if (size > kgVar.jq()) {
            return View.MeasureSpec.makeMeasureSpec(kgVar.jq(), View.MeasureSpec.getMode(iFxn));
        }
        return size < kgVar.sg() ? View.MeasureSpec.makeMeasureSpec(kgVar.sg(), View.MeasureSpec.getMode(iFxn)) : iFxn;
    }

    private List<gff> fxn(List<gff> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        gff gffVar = new gff();
        gffVar.f19937sg = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(gffVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(gffVar);
            }
        }
        return arrayList;
    }

    public void fxn() {
        fxn(0);
    }

    public void fxn(int i) {
        View viewKg;
        if (i >= this.hm.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.hm.getFlexDirection();
        if (this.hm.getAlignItems() == 4) {
            int[] iArr = this.fxn;
            List<gff> flexLinesInternal = this.hm.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                gff gffVar = flexLinesInternal.get(i2);
                int i3 = gffVar.tw;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = gffVar.ckl + i4;
                    if (i4 < this.hm.getFlexItemCount() && (viewKg = this.hm.kg(i5)) != null && viewKg.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) viewKg.getLayoutParams();
                        if (kgVar.bh() == -1 || kgVar.bh() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                kg(viewKg, gffVar.f19937sg, i5);
                            } else {
                                fxn(viewKg, gffVar.f19937sg, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (gff gffVar2 : this.hm.getFlexLinesInternal()) {
            for (Integer num : gffVar2.zu) {
                View viewKg2 = this.hm.kg(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    kg(viewKg2, gffVar2.f19937sg, num.intValue());
                } else {
                    fxn(viewKg2, gffVar2.f19937sg, num.intValue());
                }
            }
        }
    }

    private void fxn(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - kgVar.zu()) - kgVar.xdg()) - this.hm.fxn(view), kgVar.tw()), kgVar.hie());
        long[] jArr = this.bh;
        if (jArr != null) {
            measuredWidth = fxn(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        fxn(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    public void fxn(View view, gff gffVar, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) view.getLayoutParams();
        int alignItems = this.hm.getAlignItems();
        if (kgVar.bh() != -1) {
            alignItems = kgVar.bh();
        }
        int i5 = gffVar.f19937sg;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.hm.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - kgVar.xdg(), i3, i6 - kgVar.xdg());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + kgVar.zu(), i3, (i4 - i5) + view.getMeasuredHeight() + kgVar.zu());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + kgVar.zu()) - kgVar.xdg()) / 2;
                if (this.hm.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.hm.getFlexWrap() != 2) {
                    int iMax = Math.max(gffVar.mvp - view.getBaseline(), kgVar.zu());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((gffVar.mvp - view.getMeasuredHeight()) + view.getBaseline(), kgVar.xdg());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.hm.getFlexWrap() != 2) {
            view.layout(i, i2 + kgVar.zu(), i3, i4 + kgVar.zu());
        } else {
            view.layout(i, i2 - kgVar.xdg(), i3, i4 - kgVar.xdg());
        }
    }

    public void fxn(View view, gff gffVar, boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.rb.kg kgVar = (com.bytedance.adsdk.ugeno.rb.kg) view.getLayoutParams();
        int alignItems = this.hm.getAlignItems();
        if (kgVar.bh() != -1) {
            alignItems = kgVar.bh();
        }
        int i5 = gffVar.f19937sg;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - kgVar.ckl(), i2, ((i3 + i5) - view.getMeasuredWidth()) - kgVar.ckl(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + kgVar.rlu(), i2, (i3 - i5) + view.getMeasuredWidth() + kgVar.rlu(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.sg.bh.fxn(marginLayoutParams)) - com.bytedance.adsdk.ugeno.sg.bh.kg(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + kgVar.rlu(), i2, i3 + kgVar.rlu(), i4);
        } else {
            view.layout(i - kgVar.ckl(), i2, i3 - kgVar.ckl(), i4);
        }
    }

    private void fxn(int i, int i2, int i3, View view) {
        long[] jArr = this.kg;
        if (jArr != null) {
            jArr[i] = kg(i2, i3);
        }
        long[] jArr2 = this.bh;
        if (jArr2 != null) {
            jArr2[i] = kg(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
