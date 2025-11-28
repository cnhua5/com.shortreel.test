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
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class AlbumScaleItemView03 extends BaseAlbumScaleItemView {
    private ImageView m0;
    private ImageView mm;
    private ImageView mn;
    private ImageView mo;
    private ImageView n0;
    private ImageView om;
    private ImageView on;

    public AlbumScaleItemView03(Context context) {
        this(context, null);
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView
    public void initView(View view) {
        super.initView(view);
        Context context = getContext();
        this.om = (ImageView) view.findViewById(o0o.o(context, "iv_left_01", "id"));
        this.on = (ImageView) view.findViewById(o0o.o(context, "iv_left_02", "id"));
        this.m0 = (ImageView) view.findViewById(o0o.o(context, "iv_left_03", "id"));
        this.mo = (ImageView) view.findViewById(o0o.o(context, "iv_left_04", "id"));
        this.mm = (ImageView) view.findViewById(o0o.o(context, "iv_right_01", "id"));
        this.mn = (ImageView) view.findViewById(o0o.o(context, "iv_right_02", "id"));
        this.n0 = (ImageView) view.findViewById(o0o.o(context, "iv_right_03", "id"));
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView
    public final int o(Context context) {
        return o0o.o(context, "myoffer_scale_third", "layout");
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView, com.thinkup.basead.ui.animplayerview.m
    public void setBitmapResources(List<Bitmap> list) {
        if (list == null || list.size() < 4) {
            return;
        }
        ImageView imageView = this.om;
        if (imageView != null) {
            imageView.setImageBitmap(list.get(2));
        }
        ImageView imageView2 = this.on;
        if (imageView2 != null) {
            imageView2.setImageBitmap(list.get(0));
        }
        ImageView imageView3 = this.m0;
        if (imageView3 != null) {
            imageView3.setImageBitmap(list.get(3));
        }
        ImageView imageView4 = this.mo;
        if (imageView4 != null) {
            imageView4.setImageBitmap(list.get(0));
        }
        ImageView imageView5 = this.mm;
        if (imageView5 != null) {
            imageView5.setImageBitmap(list.get(1));
        }
        ImageView imageView6 = this.mn;
        if (imageView6 != null) {
            imageView6.setImageBitmap(list.get(2));
        }
        ImageView imageView7 = this.n0;
        if (imageView7 != null) {
            imageView7.setImageBitmap(list.get(3));
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.scale.BaseAlbumScaleItemView, com.thinkup.basead.ui.animplayerview.m
    public void start() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (this.m == null) {
            this.m = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            if (this.o0) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.m0, "translationX", 0.0f, -dip2px(20.0f));
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.m0, "translationY", 0.0f, dip2px(15.0f));
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mm, "translationX", 0.0f, dip2px(15.0f));
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mm, "translationY", 0.0f, dip2px(15.0f));
            }
            arrayList.add(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, this.n);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, this.n);
            arrayList.add(objectAnimatorOfFloat3);
            arrayList.add(objectAnimatorOfFloat4);
            this.m.setDuration(4000L);
            this.m.setInterpolator(new AccelerateDecelerateInterpolator());
            this.m.playTogether(arrayList);
            long j = this.oo;
            if (j > 0) {
                this.m.setStartDelay(j);
            }
        }
        this.m.start();
    }

    public AlbumScaleItemView03(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleItemView03(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
