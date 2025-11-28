package com.thinkup.basead.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class AppRatingView extends LinearLayout {
    private List<StarLevelView> m;
    private int n;
    private Context o;
    private int o0;

    public AppRatingView(Context context) {
        this(context, null, 0);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setRating(int i) {
        for (int i2 = 0; i2 < this.m.size(); i2++) {
            StarLevelView starLevelView = this.m.get(i2);
            if (i2 < i) {
                starLevelView.setState(true);
            } else {
                starLevelView.setState(false);
            }
        }
    }

    public void setStarMargin(int i) {
        this.o0 = i;
    }

    public void setStarNum(int i) {
        if (this.m == null) {
            this.m = new ArrayList();
        }
        this.m.clear();
        removeAllViews();
        setOrientation(0);
        for (int i2 = 0; i2 < i; i2++) {
            StarLevelView starLevelView = new StarLevelView(getContext());
            int i3 = this.n;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
            if (i2 != i - 1) {
                layoutParams.setMargins(0, 0, dip2px(getContext(), this.o0), 0);
            }
            starLevelView.setLayoutParams(layoutParams);
            addView(starLevelView);
            this.m.add(starLevelView);
        }
    }

    public void setStarSizeInDp(int i) {
        this.n = dip2px(this.o, i);
    }

    public AppRatingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppRatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = context;
        setStarSizeInDp(17);
        setStarMargin(8);
    }
}
