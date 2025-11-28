package com.facebook.ads.redexgen.core;

import android.os.Build;

/* renamed from: com.facebook.ads.redexgen.X.0h */
/* loaded from: assets/audience_network.dex */
public class C28110h extends C29646g {
    public static String[] A00 = {"4mrgyhu5NuMSfoRJ7wvth", "0QrbVGKHuGc2eSGsbm7N10peHve4GVgP", "Meba3O6SWeMBrZzPyfP10SBJe7jX", "3Oa5wanHMWuCrkjHvXNfwyLB0ZtCKHr4", "YOQh7xYBrfW2123ECT3lDkRgUFpenV07", "JuO7BKBrPjkMVs4", "5m", "UWhmaXdvjdchgK72Wd2HML9QO634NCpp"};

    public C28110h(C3917dL c3917dL) {
        super(c3917dL);
        setCarouselLayoutManager(c3917dL);
    }

    public FG getFullscreenCarouselRecyclerViewAdapter() {
        getAdapter();
        if (0 != 0) {
            getAdapter();
            return null;
        }
        if (A00[6].length() != 2) {
            throw new RuntimeException();
        }
        A00[2] = "XAsjP5XwQSgGjSaOGRXjEIyXW47w";
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.C29646g
    public C4097gI getLayoutManager() {
        return (C4097gI) super.getLayoutManager();
    }

    public QT getOnScrollListener() {
        return new OC(this);
    }

    private void setCarouselLayoutManager(C3917dL c3917dL) {
        C4097gI c4097gI = new C4097gI(c3917dL, 0, false);
        if (Build.VERSION.SDK_INT >= 24) {
            c4097gI.A1T(true);
        }
        super.setLayoutManager(c4097gI);
    }

    @Override // com.facebook.ads.redexgen.core.C29646g
    public void setLayoutManager(QO qo) {
    }
}
