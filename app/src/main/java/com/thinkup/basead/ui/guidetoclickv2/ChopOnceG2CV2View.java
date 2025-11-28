package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.res.m;
import com.thinkup.core.common.res.oo;

/* loaded from: classes7.dex */
public class ChopOnceG2CV2View extends BaseLifecycleG2CV2View {
    ImageView m0;
    ImageView o0;
    Animation om;
    Animation on;
    ImageView oo;

    public ChopOnceG2CV2View(Context context) {
        super(context);
    }

    private void om() {
        if (this.om == null && this.o0 != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.om = rotateAnimation;
            rotateAnimation.setDuration(2000L);
            this.om.setInterpolator(new LinearInterpolator());
            this.om.setRepeatCount(-1);
            this.o0.startAnimation(this.om);
        }
        if (this.on != null || this.oo == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, o0o.o(getContext(), 10.0f));
        this.on = translateAnimation;
        translateAnimation.setDuration(500L);
        this.on.setRepeatCount(-1);
        this.on.setRepeatMode(2);
        this.oo.startAnimation(this.on);
    }

    private void on() {
        Animation animation = this.om;
        if (animation != null) {
            animation.cancel();
            this.om = null;
        }
        Animation animation2 = this.on;
        if (animation2 != null) {
            animation2.cancel();
            this.on = null;
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View, com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void m() {
        super.m();
        Animation animation = this.om;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.on;
        if (animation2 != null) {
            animation2.cancel();
        }
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_chop_once", "layout"), this);
        setBackgroundColor(Color.parseColor("#80000000"));
        this.o0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_gift_group", "id"));
        this.oo = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_gift_chop", "id"));
        this.m0 = (ImageView) findViewById(o0o.o(getContext(), "myoffer_g2c_item_close_iv", "id"));
        String strO = on.o().o(m.o0.om);
        if (!TextUtils.isEmpty(strO)) {
            com.thinkup.core.common.res.m.o(o0n.m().on()).o(new oo(3, strO), new m.o() { // from class: com.thinkup.basead.ui.guidetoclickv2.ChopOnceG2CV2View.1
                @Override // com.thinkup.core.common.res.m.o
                public final void onFail(String str, String str2) {
                }

                @Override // com.thinkup.core.common.res.m.o
                public final void onSuccess(String str, Bitmap bitmap) {
                    ImageView imageView = ChopOnceG2CV2View.this.o0;
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            });
        }
        ImageView imageView = this.o0;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.ChopOnceG2CV2View.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    ChopOnceG2CV2View.this.removeAllViews();
                    ChopOnceG2CV2View.this.o0();
                }
            });
        }
        ImageView imageView2 = this.oo;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.ChopOnceG2CV2View.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    ChopOnceG2CV2View.this.removeAllViews();
                    ChopOnceG2CV2View.this.o0();
                }
            });
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.ChopOnceG2CV2View.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
        ImageView imageView3 = this.m0;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.ChopOnceG2CV2View.5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChopOnceG2CV2View.this.n();
                }
            });
        }
        setClipChildren(false);
        if (this.om == null && this.o0 != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.om = rotateAnimation;
            rotateAnimation.setDuration(2000L);
            this.om.setInterpolator(new LinearInterpolator());
            this.om.setRepeatCount(-1);
            this.o0.startAnimation(this.om);
        }
        if (this.on != null || this.oo == null) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, o0o.o(getContext(), 10.0f));
        this.on = translateAnimation;
        translateAnimation.setDuration(500L);
        this.on.setRepeatCount(-1);
        this.on.setRepeatMode(2);
        this.oo.startAnimation(this.on);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View
    public final int oo() {
        return 44;
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View, com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        Animation animation = this.om;
        if (animation != null) {
            animation.cancel();
            this.om = null;
        }
        Animation animation2 = this.on;
        if (animation2 != null) {
            animation2.cancel();
            this.on = null;
        }
    }

    public ChopOnceG2CV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ChopOnceG2CV2View(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseLifecycleG2CV2View, com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o() throws Throwable {
        super.o();
        Animation animation = this.om;
        if (animation != null) {
            animation.start();
        }
        Animation animation2 = this.on;
        if (animation2 != null) {
            animation2.start();
        }
    }
}
