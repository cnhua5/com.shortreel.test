package com.thinkup.basead.ui.animplayerview.scale;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.thinkup.core.common.ooo.o0o;
import java.util.List;

/* loaded from: classes7.dex */
public class AlbumScaleItemView01 extends BaseAlbumScaleItemView {
    private ImageView m0;
    private ImageView mo;
    private ImageView om;
    private ImageView on;

    public AlbumScaleItemView01(Context context) {
        this(context, null);
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView
    public void initView(View view) {
        super.initView(view);
        Context context = getContext();
        this.om = (ImageView) view.findViewById(o0o.o(context, "iv_left_top", "id"));
        this.on = (ImageView) view.findViewById(o0o.o(context, "iv_left_bottom", "id"));
        this.m0 = (ImageView) view.findViewById(o0o.o(context, "iv_right_top", "id"));
        this.mo = (ImageView) view.findViewById(o0o.o(context, "iv_right_bottom", "id"));
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView
    public final int o(Context context) {
        return o0o.o(context, "myoffer_scale_first", "layout");
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView, com.thinkup.basead.ui.animplayerview.m
    public void setBitmapResources(List<Bitmap> list) {
        if (list == null || list.size() < 4) {
            return;
        }
        ImageView imageView = this.m0;
        if (imageView != null) {
            imageView.setImageBitmap(list.get(0));
        }
        ImageView imageView2 = this.mo;
        if (imageView2 != null) {
            imageView2.setImageBitmap(list.get(1));
        }
        ImageView imageView3 = this.on;
        if (imageView3 != null) {
            imageView3.setImageBitmap(list.get(2));
        }
        ImageView imageView4 = this.om;
        if (imageView4 != null) {
            imageView4.setImageBitmap(list.get(3));
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView, com.thinkup.basead.ui.animplayerview.m
    public void start() {
        if (this.m == null) {
            this.m = new AnimatorSet();
            ImageView imageView = this.om;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, -imageView.getX());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.om, "translationY", 0.0f, (float) (-Math.cos(r4.getY())));
            ImageView imageView2 = this.on;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView2, "translationX", 0.0f, -imageView2.getX());
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.on, "translationY", 0.0f, (float) Math.cos(r10.getY()));
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.m0, "translationX", 0.0f, o() - this.m0.getX());
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.m0, "translationY", 0.0f, -((float) Math.cos(r12.getY())));
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.mo, "translationX", 0.0f, o() - this.mo.getX());
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.mo, "translationY", 0.0f, (float) Math.cos(m() - this.mo.getY()));
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 5.0f);
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 5.0f);
            this.m.setDuration(2500L);
            this.m.setInterpolator(new AccelerateDecelerateInterpolator());
            this.m.playTogether(objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat8);
            long j = this.oo;
            if (j > 0) {
                this.m.setStartDelay(j);
            }
        }
        this.m.start();
    }

    public AlbumScaleItemView01(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleItemView01(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
