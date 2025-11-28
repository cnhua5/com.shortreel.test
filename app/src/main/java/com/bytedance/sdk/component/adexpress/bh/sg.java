package com.bytedance.sdk.component.adexpress.bh;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class sg extends iwp {
    private TextView fxn;
    private AnimatorSet gff;
    private View kg;

    public sg(Context context) {
        super(context);
        this.gff = new AnimatorSet();
        kg(context);
    }

    private void hm() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.kg, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.hm.sg.fxn(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.kg, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.gff.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.gff.setDuration(1000L);
        this.gff.start();
    }

    private void kg(Context context) {
        View viewFxn = com.bytedance.sdk.component.adexpress.gff.fxn.fxn(context);
        this.kg = viewFxn;
        addView(viewFxn);
        setClipChildren(false);
        this.fxn = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.bh.iwp
    public void fxn(Context context) {
    }

    public void setButtonText(String str) {
        if (this.fxn == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.fxn.setText(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.bh.iwp
    public void fxn() {
        hm();
    }

    @Override // com.bytedance.sdk.component.adexpress.bh.iwp
    public void kg() {
        this.gff.cancel();
    }
}
