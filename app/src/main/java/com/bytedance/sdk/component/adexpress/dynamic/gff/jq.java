package com.bytedance.sdk.component.adexpress.dynamic.gff;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class jq extends FrameLayout implements tw {
    private String bh;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.hie dgx;
    private Context fxn;
    private com.bytedance.sdk.component.adexpress.dynamic.hm.sg gff;
    private boolean hie;
    private View hm;
    private int jq;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb kg;
    private com.bytedance.sdk.component.adexpress.kg.rlu mvp;
    private sg rb;

    /* renamed from: sg, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.bh.je f19969sg;
    private View.OnTouchListener tw;

    public jq(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar) {
        super(context);
        this.fxn = context;
        this.kg = rbVar;
        this.gff = sgVar;
        sg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jq() {
        if (this.tw != null) {
            setOnClickListener((View.OnClickListener) this.kg.getDynamicClickListener());
            performClick();
            if (this.gff.mcr()) {
                return;
            }
            setVisibility(8);
        }
    }

    private void sg() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.bh = this.gff.ei();
        this.jq = this.gff.deg();
        this.hie = this.gff.ln();
        sg sgVarFxn = hie.fxn(this.fxn, this.kg, this.gff, this.dgx, this.mvp);
        this.rb = sgVarFxn;
        if (sgVarFxn != null) {
            this.hm = sgVarFxn.gff();
            if (this.gff.kee()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.bh, "6")) {
                if (!this.gff.kwn() || TextUtils.isEmpty(this.gff.hb())) {
                    this.f19969sg = new com.bytedance.sdk.component.adexpress.bh.je(this.fxn, Color.parseColor("#99000000"));
                } else {
                    this.f19969sg = new com.bytedance.sdk.component.adexpress.bh.je(this.fxn, com.bytedance.sdk.component.adexpress.dynamic.hm.sg.fxn(this.gff.hb()));
                }
                FrameLayout frameLayout = new FrameLayout(this.fxn);
                frameLayout.addView(this.f19969sg, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gff.jq.1
                    @Override // java.lang.Runnable
                    public void run() {
                        jq.this.f19969sg.kg();
                    }
                });
            }
            if (fxn(this.bh) && com.bytedance.sdk.component.adexpress.hm.kg()) {
                int color = Color.parseColor("#99000000");
                if (this.gff.kwn() && !TextUtils.isEmpty(this.gff.hb())) {
                    try {
                        color = com.bytedance.sdk.component.adexpress.dynamic.hm.sg.fxn(this.gff.hb());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.fxn);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.rb.gff());
            fxn(this.rb.gff());
            setVisibility(0);
        }
    }

    private boolean tw() {
        return (this.gff.ln() || TextUtils.equals("9", this.bh) || TextUtils.equals("16", this.bh) || TextUtils.equals("17", this.bh) || TextUtils.equals("18", this.bh) || TextUtils.equals("20", this.bh) || TextUtils.equals("29", this.bh) || TextUtils.equals("10", this.bh)) ? false : true;
    }

    public void bh() {
        if (this.hm != null && TextUtils.equals(this.bh, "2")) {
            View view = this.hm;
            if (view instanceof com.bytedance.sdk.component.adexpress.bh.gff) {
                ((com.bytedance.sdk.component.adexpress.bh.gff) view).hm();
            }
        }
    }

    public void gff() {
        sg sgVar = this.rb;
        if (sgVar != null) {
            sgVar.fxn();
        }
    }

    public void hm() {
        sg sgVar = this.rb;
        if (sgVar != null) {
            sgVar.kg();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            sg sgVar = this.rb;
            if (sgVar != null) {
                sgVar.kg();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.tw instanceof com.bytedance.sdk.component.adexpress.dynamic.gff.fxn.gff) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void rb() {
        if (this.hm != null && TextUtils.equals(this.bh, "2")) {
            View view = this.hm;
            if (view instanceof com.bytedance.sdk.component.adexpress.bh.gff) {
                ((com.bytedance.sdk.component.adexpress.bh.gff) view).gff();
            }
        }
    }

    private boolean fxn(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.tw
    public void kg() {
        if (tw()) {
            setOnClickListener((View.OnClickListener) this.kg.getDynamicClickListener());
            performClick();
            if (this.gff.mcr()) {
                return;
            }
            setVisibility(8);
        }
    }

    public jq(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rb rbVar, com.bytedance.sdk.component.adexpress.dynamic.hm.sg sgVar, com.bytedance.sdk.component.adexpress.dynamic.hm.hie hieVar, com.bytedance.sdk.component.adexpress.kg.rlu rluVar) {
        super(context);
        this.fxn = context;
        this.kg = rbVar;
        this.gff = sgVar;
        this.dgx = hieVar;
        this.mvp = rluVar;
        sg();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void fxn(android.view.ViewGroup r8) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.gff.jq.fxn(android.view.ViewGroup):void");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gff.tw
    public void fxn() {
        if (TextUtils.equals(this.bh, "6")) {
            com.bytedance.sdk.component.adexpress.bh.je jeVar = this.f19969sg;
            if (jeVar != null) {
                jeVar.gff();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gff.jq.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jq.this.jq();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.bh, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.gff.jq.3
                @Override // java.lang.Runnable
                public void run() {
                    jq.this.jq();
                }
            }, 400L);
        } else {
            jq();
        }
    }
}
