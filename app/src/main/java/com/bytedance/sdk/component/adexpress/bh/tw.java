package com.bytedance.sdk.component.adexpress.bh;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes3.dex */
public class tw extends iwp {
    private AnimatorSet bh;
    private TextView fxn;
    private ImageView gff;
    private ImageView hm;
    private ImageView kg;
    private int rb;

    public tw(Context context) {
        super(context);
        this.bh = new AnimatorSet();
        kg(context);
    }

    private void hm() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    private void kg(Context context) {
        addView(com.bytedance.sdk.component.adexpress.gff.fxn.kg(context));
        this.kg = (ImageView) findViewById(2097610751);
        this.gff = (ImageView) findViewById(2097610750);
        this.hm = (ImageView) findViewById(2097610749);
        this.fxn = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.bh.iwp
    public void fxn(Context context) {
    }

    public float getAlphaColor() {
        return this.rb;
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        ImageView imageView = this.hm;
        int iRgb = Color.rgb(i2, i2, i2);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iRgb, mode);
        int i3 = ((i + 20) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.gff.setColorFilter(Color.rgb(i3, i3, i3), mode);
        int i4 = ((i + 40) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.kg.setColorFilter(Color.rgb(i4, i4, i4), mode);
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
        this.bh.cancel();
    }
}
