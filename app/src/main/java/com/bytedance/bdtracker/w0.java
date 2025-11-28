package com.bytedance.bdtracker;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function3;

/* loaded from: classes3.dex */
public final class w0 extends RecyclerView.OnScrollListener {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Function3 f8344oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f8345oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f8346oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f8347oOooooOooo;

    public w0(int i, Function3 function3) {
        this.f8345oOoOoOoO = i;
        this.f8344oOOoooOOoo = function3;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r6, int r7) {
        /*
            r5 = this;
            super.onScrollStateChanged(r6, r7)
            if (r7 != 0) goto L6d
            int r7 = r5.f8346oOooOoOooO
            int r7 = java.lang.Math.abs(r7)
            int r0 = r5.f8345oOoOoOoO
            if (r7 >= r0) goto L19
            int r7 = r5.f8347oOooooOooo
            int r7 = java.lang.Math.abs(r7)
            int r0 = r5.f8345oOoOoOoO
            if (r7 < r0) goto L6d
        L19:
            kotlin.jvm.functions.Function3 r7 = r5.f8344oOOoooOOoo
            int r0 = r5.f8346oOooOoOooO
            float r0 = (float) r0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            int r1 = r5.f8347oOooooOooo
            float r1 = (float) r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r6.getLayoutManager()
            boolean r3 = r2 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r4 = 1
            if (r3 == 0) goto L58
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r6.getLayoutManager()
            if (r6 == 0) goto L50
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            int r6 = r6.getOrientation()
            if (r6 == 0) goto L48
            if (r6 == r4) goto L43
            goto L60
        L43:
            int r6 = r5.f8347oOooooOooo
            if (r6 <= 0) goto L61
            goto L60
        L48:
            int r6 = r5.f8346oOooOoOooO
            if (r6 <= 0) goto L4e
            r4 = 4
            goto L61
        L4e:
            r4 = 3
            goto L61
        L50:
            kotlin.TypeCastException r6 = new kotlin.TypeCastException
            java.lang.String r7 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            r6.<init>(r7)
            throw r6
        L58:
            boolean r6 = r2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r6 == 0) goto L60
            int r6 = r5.f8347oOooooOooo
            if (r6 <= 0) goto L61
        L60:
            r4 = 2
        L61:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r7.invoke(r0, r1, r6)
            r6 = 0
            r5.f8346oOooOoOooO = r6
            r5.f8347oOooooOooo = r6
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.w0.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if (Math.abs(i) > this.f8345oOoOoOoO || Math.abs(i2) > this.f8345oOoOoOoO) {
            int i3 = this.f8346oOooOoOooO;
            this.f8346oOooOoOooO = i > 0 ? Math.max(i3, i) : Math.min(i3, i);
            int i4 = this.f8347oOooooOooo;
            this.f8347oOooooOooo = i2 > 0 ? Math.max(i4, i2) : Math.min(i4, i2);
        }
    }
}
