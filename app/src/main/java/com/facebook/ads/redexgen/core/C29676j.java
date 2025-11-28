package com.facebook.ads.redexgen.core;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C29676j extends AbstractC4080g0 {
    public static TimeInterpolator A0B;
    public static String[] A0C = {"5", "w4FteHoxEZNBcBknXysU1QdwgOlgu", "XTfmSewcFvVIPqcU8HiF2JwhBroc2", "gTOT0dcLAsFp3JXaujmr6eSvv", "MioH3rC6822UBFONR3LUPujrkCbYq", "9Rk7JcSITmrZ17kamSQ7i6v9RKdnt", "plmSW6Ql", "PR6dCqey"};
    public ArrayList<AbstractC3464Qg> A0A = new ArrayList<>();
    public ArrayList<AbstractC3464Qg> A07 = new ArrayList<>();
    public ArrayList<C3454Pw> A09 = new ArrayList<>();
    public ArrayList<C3453Pv> A08 = new ArrayList<>();
    public ArrayList<ArrayList<AbstractC3464Qg>> A01 = new ArrayList<>();
    public ArrayList<ArrayList<C3454Pw>> A05 = new ArrayList<>();
    public ArrayList<ArrayList<C3453Pv>> A03 = new ArrayList<>();
    public ArrayList<AbstractC3464Qg> A00 = new ArrayList<>();
    public ArrayList<AbstractC3464Qg> A04 = new ArrayList<>();
    public ArrayList<AbstractC3464Qg> A06 = new ArrayList<>();
    public ArrayList<AbstractC3464Qg> A02 = new ArrayList<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:638)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.QK
    public final void A0H() {
        int size;
        for (int size2 = this.A09.size() - 1; size2 >= 0; size2--) {
            C3454Pw c3454Pw = this.A09.get(size2);
            View view = c3454Pw.A04.A0H;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            A0U(c3454Pw.A04);
            this.A09.remove(size2);
        }
        for (int size3 = this.A0A.size() - 1; size3 >= 0; size3--) {
            A0V(this.A0A.get(size3));
            this.A0A.remove(size3);
        }
        for (int size4 = this.A07.size() - 1; size4 >= 0; size4--) {
            AbstractC3464Qg abstractC3464Qg = this.A07.get(size4);
            abstractC3464Qg.A0H.setAlpha(1.0f);
            A0T(abstractC3464Qg);
            this.A07.remove(size4);
        }
        for (int size5 = this.A08.size() - 1; size5 >= 0; size5--) {
            ArrayList<C3453Pv> arrayList = this.A08;
            String[] strArr = A0C;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "IUveBZzBDFrSzC13ImzzVKkvQDdr2";
            strArr2[5] = "sCoWws78k8eiD0jPt8s7ggXNZv987";
            A00(arrayList.get(size5));
        }
        this.A08.clear();
        if (A0M()) {
            for (int size6 = this.A05.size() - 1; size6 >= 0; size6--) {
                ArrayList<C3454Pw> arrayList2 = this.A05.get(size6);
                for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                    C3454Pw c3454Pw2 = arrayList2.get(size7);
                    View view2 = c3454Pw2.A04.A0H;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    A0U(c3454Pw2.A04);
                    arrayList2.remove(size7);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(arrayList2);
                    }
                }
            }
            for (int size8 = this.A01.size() - 1; size8 >= 0; size8--) {
                ArrayList<AbstractC3464Qg> arrayList3 = this.A01.get(size8);
                for (int size9 = arrayList3.size() - 1; size9 >= 0; size9--) {
                    AbstractC3464Qg abstractC3464Qg2 = arrayList3.get(size9);
                    abstractC3464Qg2.A0H.setAlpha(1.0f);
                    A0T(abstractC3464Qg2);
                    arrayList3.remove(size9);
                    if (arrayList3.isEmpty()) {
                        ArrayList<ArrayList<AbstractC3464Qg>> arrayList4 = this.A01;
                        String[] strArr3 = A0C;
                        if (strArr3[0].length() != strArr3[3].length()) {
                            String[] strArr4 = A0C;
                            strArr4[7] = "VBPMrKBD";
                            strArr4[6] = "WZFlfD4M";
                            arrayList4.remove(arrayList3);
                        } else {
                            arrayList4.remove(arrayList3);
                        }
                    }
                }
            }
            ArrayList<ArrayList<C3453Pv>> arrayList5 = this.A03;
            String[] strArr5 = A0C;
            if (strArr5[7].length() != strArr5[6].length()) {
                size = arrayList5.size() - 1;
            } else {
                String[] strArr6 = A0C;
                strArr6[2] = "1rfkrkAxI3SWkdgenr27gUX73o6p1";
                strArr6[1] = "SSeA7srmTqf1oxxrlzMYS1BTDHSjo";
                size = arrayList5.size() - 1;
            }
            while (size >= 0) {
                ArrayList<C3453Pv> arrayList6 = this.A03.get(size);
                for (int size10 = arrayList6.size() - 1; size10 >= 0; size10--) {
                    A00(arrayList6.get(size10));
                    if (arrayList6.isEmpty()) {
                        this.A03.remove(arrayList6);
                    }
                }
                size--;
            }
            A03(this.A06);
            A03(this.A04);
            A03(this.A00);
            A03(this.A02);
            A0G();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.AbstractC4080g0
    public final boolean A0Z(AbstractC3464Qg abstractC3464Qg, int i, int i2, int i3, int i4) {
        View view = abstractC3464Qg.A0H;
        int translationX = i + ((int) abstractC3464Qg.A0H.getTranslationX());
        int translationY = i2 + ((int) abstractC3464Qg.A0H.getTranslationY());
        A02(abstractC3464Qg);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            A0U(abstractC3464Qg);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.A09.add(new C3454Pw(abstractC3464Qg, translationX, translationY, i3, i4));
        return true;
    }

    private void A00(C3453Pv c3453Pv) {
        if (c3453Pv.A05 != null) {
            A05(c3453Pv, c3453Pv.A05);
        }
        if (c3453Pv.A04 != null) {
            A05(c3453Pv, c3453Pv.A04);
        }
    }

    private void A01(AbstractC3464Qg abstractC3464Qg) {
        View view = abstractC3464Qg.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A06.add(abstractC3464Qg);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.setDuration(A0D());
        animation.alpha(0.0f).setListener(new C3448Pq(this, abstractC3464Qg, viewPropertyAnimatorAnimate, view)).start();
    }

    private void A02(AbstractC3464Qg abstractC3464Qg) {
        if (A0B == null) {
            A0B = new ValueAnimator().getInterpolator();
        }
        abstractC3464Qg.A0H.animate().setInterpolator(A0B);
        A0L(abstractC3464Qg);
    }

    private final void A03(List<AbstractC3464Qg> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).A0H.animate().cancel();
        }
    }

    private void A04(List<C3453Pv> list, AbstractC3464Qg abstractC3464Qg) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C3453Pv changeInfo = list.get(size);
            if (A05(changeInfo, abstractC3464Qg) && changeInfo.A05 == null && changeInfo.A04 == null) {
                list.remove(changeInfo);
            }
        }
    }

    private boolean A05(C3453Pv c3453Pv, AbstractC3464Qg abstractC3464Qg) {
        boolean z = false;
        if (c3453Pv.A04 == abstractC3464Qg) {
            c3453Pv.A04 = null;
        } else {
            AbstractC3464Qg abstractC3464Qg2 = c3453Pv.A05;
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[0] = "F";
            strArr2[3] = "q2hYYatvKRTsdUwOPBYP5pb4s";
            if (abstractC3464Qg2 == abstractC3464Qg) {
                c3453Pv.A05 = null;
                z = true;
            } else {
                return false;
            }
        }
        abstractC3464Qg.A0H.setAlpha(1.0f);
        abstractC3464Qg.A0H.setTranslationX(0.0f);
        abstractC3464Qg.A0H.setTranslationY(0.0f);
        A0W(abstractC3464Qg, z);
        return true;
    }

    /* JADX WARN: Incorrect condition in loop: B:10:0x0033 */
    @Override // com.facebook.ads.redexgen.core.QK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A0I() {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C29676j.A0I():void");
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final void A0L(AbstractC3464Qg abstractC3464Qg) {
        View view = abstractC3464Qg.A0H;
        view.animate().cancel();
        for (int i = this.A09.size() - 1; i >= 0; i--) {
            if (this.A09.get(i).A04 == abstractC3464Qg) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                A0U(abstractC3464Qg);
                this.A09.remove(i);
            }
        }
        A04(this.A08, abstractC3464Qg);
        if (this.A0A.remove(abstractC3464Qg)) {
            view.setAlpha(1.0f);
            A0V(abstractC3464Qg);
        }
        if (this.A07.remove(abstractC3464Qg)) {
            view.setAlpha(1.0f);
            String[] strArr = A0C;
            if (strArr[2].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[4] = "yxRUaByjpu2evyevZXzo5CX3I8dRP";
            strArr2[5] = "IuT2zeZcrCaCkdpAEhiSgQgKuQzMH";
            A0T(abstractC3464Qg);
        }
        for (int i2 = this.A03.size() - 1; i2 >= 0; i2--) {
            ArrayList<C3453Pv> arrayList = this.A03.get(i2);
            A04(arrayList, abstractC3464Qg);
            if (arrayList.isEmpty()) {
                this.A03.remove(i2);
            }
        }
        for (int size = this.A05.size() - 1; size >= 0; size--) {
            ArrayList<C3454Pw> arrayList2 = this.A05.get(size);
            int i3 = arrayList2.size() - 1;
            while (true) {
                if (i3 < 0) {
                    break;
                }
                if (arrayList2.get(i3).A04 == abstractC3464Qg) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    A0U(abstractC3464Qg);
                    arrayList2.remove(i3);
                    if (arrayList2.isEmpty()) {
                        this.A05.remove(size);
                    }
                } else {
                    i3--;
                }
            }
        }
        for (int size2 = this.A01.size() - 1; size2 >= 0; size2--) {
            ArrayList<AbstractC3464Qg> arrayList3 = this.A01.get(size2);
            if (arrayList3.remove(abstractC3464Qg)) {
                view.setAlpha(1.0f);
                A0T(abstractC3464Qg);
                if (arrayList3.isEmpty()) {
                    this.A01.remove(size2);
                }
            }
        }
        this.A06.remove(abstractC3464Qg);
        this.A00.remove(abstractC3464Qg);
        this.A02.remove(abstractC3464Qg);
        this.A04.remove(abstractC3464Qg);
        A0b();
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0M() {
        return (this.A07.isEmpty() && this.A08.isEmpty() && this.A09.isEmpty() && this.A0A.isEmpty() && this.A04.isEmpty() && this.A06.isEmpty() && this.A00.isEmpty() && this.A02.isEmpty() && this.A05.isEmpty() && this.A01.isEmpty() && this.A03.isEmpty()) ? false : true;
    }

    @Override // com.facebook.ads.redexgen.core.QK
    public final boolean A0S(AbstractC3464Qg abstractC3464Qg, List<Object> payloads) {
        return !payloads.isEmpty() || super.A0S(abstractC3464Qg, payloads);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4080g0
    public final boolean A0X(AbstractC3464Qg abstractC3464Qg) {
        A02(abstractC3464Qg);
        abstractC3464Qg.A0H.setAlpha(0.0f);
        this.A07.add(abstractC3464Qg);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4080g0
    public final boolean A0Y(AbstractC3464Qg abstractC3464Qg) {
        A02(abstractC3464Qg);
        this.A0A.add(abstractC3464Qg);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4080g0
    public final boolean A0a(AbstractC3464Qg abstractC3464Qg, AbstractC3464Qg abstractC3464Qg2, int i, int i2, int i3, int i4) {
        if (abstractC3464Qg == abstractC3464Qg2) {
            return A0Z(abstractC3464Qg, i, i2, i3, i4);
        }
        float translationX = abstractC3464Qg.A0H.getTranslationX();
        float translationY = abstractC3464Qg.A0H.getTranslationY();
        float prevTranslationY = abstractC3464Qg.A0H.getAlpha();
        A02(abstractC3464Qg);
        float prevTranslationX = i3 - i;
        int deltaY = (int) (prevTranslationX - translationX);
        float prevTranslationX2 = i4 - i2;
        int deltaX = (int) (prevTranslationX2 - translationY);
        abstractC3464Qg.A0H.setTranslationX(translationX);
        abstractC3464Qg.A0H.setTranslationY(translationY);
        abstractC3464Qg.A0H.setAlpha(prevTranslationY);
        if (abstractC3464Qg2 != null) {
            A02(abstractC3464Qg2);
            float prevTranslationX3 = -deltaY;
            abstractC3464Qg2.A0H.setTranslationX(prevTranslationX3);
            float prevTranslationX4 = -deltaX;
            abstractC3464Qg2.A0H.setTranslationY(prevTranslationX4);
            abstractC3464Qg2.A0H.setAlpha(0.0f);
        }
        this.A08.add(new C3453Pv(abstractC3464Qg, abstractC3464Qg2, i, i2, i3, i4));
        return true;
    }

    public final void A0b() {
        if (!A0M()) {
            A0G();
        }
    }

    public final void A0c(C3453Pv c3453Pv) {
        View view;
        AbstractC3464Qg holder = c3453Pv.A05;
        if (holder == null) {
            view = null;
        } else {
            view = holder.A0H;
        }
        AbstractC3464Qg holder2 = c3453Pv.A04;
        View view2 = holder2 != null ? holder2.A0H : null;
        if (view != null) {
            ViewPropertyAnimator oldViewAnim = view.animate().setDuration(A0B());
            this.A02.add(c3453Pv.A05);
            oldViewAnim.translationX(c3453Pv.A02 - c3453Pv.A00);
            oldViewAnim.translationY(c3453Pv.A03 - c3453Pv.A01);
            oldViewAnim.alpha(0.0f).setListener(new C3451Pt(this, c3453Pv, oldViewAnim, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.A02.add(c3453Pv.A04);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(A0B()).alpha(1.0f).setListener(new C3452Pu(this, c3453Pv, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    public final void A0d(AbstractC3464Qg abstractC3464Qg) {
        View view = abstractC3464Qg.A0H;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A00.add(abstractC3464Qg);
        ViewPropertyAnimator animation = viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(A0A());
        animation.setListener(new C3449Pr(this, abstractC3464Qg, view, viewPropertyAnimatorAnimate)).start();
    }

    public final void A0e(AbstractC3464Qg abstractC3464Qg, int i, int i2, int i3, int i4) {
        View view = abstractC3464Qg.A0H;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.A04.add(abstractC3464Qg);
        viewPropertyAnimatorAnimate.setDuration(A0C()).setListener(new C3450Ps(this, abstractC3464Qg, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }
}
