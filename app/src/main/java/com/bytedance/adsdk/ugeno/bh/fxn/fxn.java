package com.bytedance.adsdk.ugeno.bh.fxn;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.adsdk.ugeno.bh.hm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class fxn extends LinearLayout {
    private int bh;
    private float dgx;
    protected Context fxn;
    protected int gff;
    private float hie;
    private List<View> hm;
    private int jq;
    protected int kg;
    private String mvp;
    private int rb;

    /* renamed from: sg */
    private int f19911sg;
    private boolean tw;

    /* renamed from: com.bytedance.adsdk.ugeno.bh.fxn.fxn$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fxn.this.hm();
        }
    }

    public fxn(Context context) {
        super(context);
        this.rb = SupportMenu.CATEGORY_MASK;
        this.bh = -16776961;
        this.f19911sg = 5;
        this.kg = 40;
        this.gff = 20;
        this.mvp = "row";
        this.fxn = context;
        this.hm = new ArrayList();
        setOrientation(0);
    }

    public void hm() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        layoutParams.topMargin = (int) (((int) ((height * r5) / 100.0f)) - ((getHeight() * this.dgx) / 100.0f));
        layoutParams.leftMargin = (int) (((int) ((width * r0) / 100.0f)) - ((width2 * this.hie) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public int getSize() {
        return this.hm.size();
    }

    public void gff() {
        this.hm.clear();
        removeAllViews();
    }

    public abstract Drawable kg(int i);

    public void kg() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof kg) {
            this.gff = this.kg;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.kg, this.gff);
        if (getOrientation() == 1) {
            int i = this.f19911sg;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.f19911sg;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(kg(this.bh));
        this.hm.add(view);
    }

    public void setIndicatorDirection(String str) {
        this.mvp = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i) {
        this.gff = i;
    }

    public void setIndicatorWidth(int i) {
        this.kg = i;
    }

    public void setIndicatorX(float f) {
        this.hie = f;
    }

    public void setIndicatorY(float f) {
        this.dgx = f;
    }

    public void setLoop(boolean z) {
        this.tw = z;
    }

    public void setSelectedColor(int i) {
        this.rb = i;
    }

    public void setUnSelectedColor(int i) {
        this.bh = i;
    }

    public void fxn(int i, int i2) {
        Iterator<View> it = this.hm.iterator();
        while (it.hasNext()) {
            it.next().setBackground(kg(this.bh));
        }
        if (i < 0 || i >= this.hm.size()) {
            i = 0;
        }
        if (this.hm.size() > 0) {
            this.hm.get(i).setBackground(kg(this.rb));
            this.jq = i2;
        }
    }

    public void fxn() {
        post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.bh.fxn.fxn.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                fxn.this.hm();
            }
        });
    }

    public void fxn(int i) {
        if (this instanceof kg) {
            this.gff = this.kg;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.kg, this.gff);
        if (getOrientation() == 1) {
            int i2 = this.f19911sg;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.f19911sg;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.kg, this.gff);
        if (getOrientation() == 1) {
            int i4 = this.f19911sg;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.f19911sg;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int iFxn = hm.fxn(this.tw, this.jq, this.hm.size());
        int iFxn2 = hm.fxn(this.tw, i, this.hm.size());
        if (this.hm.size() == 0) {
            iFxn2 = 0;
        }
        if (!this.hm.isEmpty() && hm.fxn(iFxn, this.hm) && hm.fxn(iFxn2, this.hm)) {
            this.hm.get(iFxn).setBackground(kg(this.bh));
            this.hm.get(iFxn).setLayoutParams(layoutParams2);
            this.hm.get(iFxn2).setBackground(kg(this.rb));
            this.hm.get(iFxn2).setLayoutParams(layoutParams);
            this.jq = i;
        }
    }
}
