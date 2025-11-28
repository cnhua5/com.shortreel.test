package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class hie {
    private int bh;
    Paint fxn;
    private AnimatorSet gff = new AnimatorSet();
    private View hm;
    private fxn kg;
    private int rb;

    /* renamed from: sg, reason: collision with root package name */
    private String f19913sg;

    public hie(View view, fxn fxnVar) {
        this.hm = view;
        this.kg = fxnVar;
        Paint paint = new Paint();
        this.fxn = paint;
        paint.setAntiAlias(true);
    }

    public void kg() {
        AnimatorSet animatorSet = this.gff;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn() {
        /*
            Method dump skipped, instructions count: 536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.hie.fxn():void");
    }

    public void fxn(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.f19913sg)) {
                return;
            }
            this.fxn.setColor(com.bytedance.adsdk.ugeno.sg.fxn.fxn(this.f19913sg));
            this.fxn.setAlpha(90);
            ((ViewGroup) this.hm.getParent()).setClipChildren(true);
            canvas.drawCircle(this.rb, this.bh, Math.min(r0, r2) * 2 * iAnimation.getRipple(), this.fxn);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void fxn(int i, int i2) {
        this.rb = i / 2;
        this.bh = i2 / 2;
    }
}
