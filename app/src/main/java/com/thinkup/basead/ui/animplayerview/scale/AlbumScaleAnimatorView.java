package com.thinkup.basead.ui.animplayerview.scale;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.thinkup.basead.ui.WrapRoundImageView;
import com.thinkup.basead.ui.animplayerview.n;
import com.thinkup.core.common.ooo.o0o;
import java.util.List;

/* loaded from: classes7.dex */
public class AlbumScaleAnimatorView extends FrameLayout implements n {
    private AlbumScaleMainView m;
    private BaseAlbumScaleItemView n;
    private List<Bitmap> o;
    private BaseAlbumScaleItemView o0;
    private boolean om;
    private BaseAlbumScaleItemView oo;

    public AlbumScaleAnimatorView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean o(AlbumScaleAnimatorView albumScaleAnimatorView) {
        albumScaleAnimatorView.om = true;
        return true;
    }

    @Override // com.thinkup.basead.ui.animplayerview.n
    public void addMainView(Bitmap bitmap, WrapRoundImageView... wrapRoundImageViewArr) {
        if (bitmap == null) {
            return;
        }
        AlbumScaleMainView albumScaleMainView = new AlbumScaleMainView(getContext());
        this.m = albumScaleMainView;
        boolean zN = o0o.n(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(zN ? o(90) : o(42), zN ? o(42) : o(90));
        layoutParams.gravity = 17;
        albumScaleMainView.setLayoutParams(layoutParams);
        addView(this.m);
        this.m.initView(bitmap, true);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView03 albumScaleItemView03 = new AlbumScaleItemView03(getContext());
        albumScaleItemView03.setBitmapResources(this.o);
        albumScaleItemView03.setOrientation(o0o.n(getContext()));
        addView(albumScaleItemView03, layoutParams2);
        this.oo = albumScaleItemView03;
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView02 albumScaleItemView02 = new AlbumScaleItemView02(getContext());
        albumScaleItemView02.setOrientation(o0o.n(getContext()));
        albumScaleItemView02.setBitmapResources(this.o);
        addView(albumScaleItemView02, layoutParams3);
        this.o0 = albumScaleItemView02;
        ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView01 albumScaleItemView01 = new AlbumScaleItemView01(getContext());
        albumScaleItemView01.setBitmapResources(this.o);
        albumScaleItemView01.setOrientation(o0o.n(getContext()));
        addView(albumScaleItemView01, layoutParams4);
        this.n = albumScaleItemView01;
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void pause() {
        AlbumScaleMainView albumScaleMainView = this.m;
        if (albumScaleMainView != null) {
            albumScaleMainView.pause();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView = this.n;
        if (baseAlbumScaleItemView != null) {
            baseAlbumScaleItemView.pause();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView2 = this.o0;
        if (baseAlbumScaleItemView2 != null) {
            baseAlbumScaleItemView2.pause();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView3 = this.oo;
        if (baseAlbumScaleItemView3 != null) {
            baseAlbumScaleItemView3.pause();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.n
    public void release() {
        List<Bitmap> list = this.o;
        if (list != null) {
            for (Bitmap bitmap : list) {
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            this.o.clear();
        }
        AlbumScaleMainView albumScaleMainView = this.m;
        if (albumScaleMainView != null) {
            albumScaleMainView.release();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView = this.n;
        if (baseAlbumScaleItemView != null) {
            baseAlbumScaleItemView.release();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView2 = this.o0;
        if (baseAlbumScaleItemView2 != null) {
            baseAlbumScaleItemView2.release();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView3 = this.oo;
        if (baseAlbumScaleItemView3 != null) {
            baseAlbumScaleItemView3.release();
        }
        removeAllViews();
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void resume() {
        AlbumScaleMainView albumScaleMainView = this.m;
        if (albumScaleMainView != null) {
            albumScaleMainView.resume();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView = this.n;
        if (baseAlbumScaleItemView != null) {
            baseAlbumScaleItemView.resume();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView2 = this.o0;
        if (baseAlbumScaleItemView2 != null) {
            baseAlbumScaleItemView2.resume();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView3 = this.oo;
        if (baseAlbumScaleItemView3 != null) {
            baseAlbumScaleItemView3.resume();
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void setBitmapResources(List<Bitmap> list) {
        this.o = list;
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void start() {
        if (this.m == null || this.n == null || this.o0 == null || this.oo == null) {
            return;
        }
        if (this.om) {
            resume();
        } else {
            post(new Runnable() { // from class: com.thinkup.basead.ui.animplayerview.scale.AlbumScaleAnimatorView.1
                @Override // java.lang.Runnable
                public final void run() {
                    AlbumScaleAnimatorView.o(AlbumScaleAnimatorView.this);
                    AlbumScaleAnimatorView.this.n.start();
                    AlbumScaleAnimatorView.this.o0.setStartDelay(200L);
                    AlbumScaleAnimatorView.this.o0.start();
                    AlbumScaleAnimatorView.this.m.setStartDelay(300L);
                    AlbumScaleAnimatorView.this.m.start();
                    AlbumScaleAnimatorView.this.oo.setMainViewScale(AlbumScaleAnimatorView.this.m.getMainViewScale());
                    AlbumScaleAnimatorView.this.oo.setStartDelay(300L);
                    AlbumScaleAnimatorView.this.oo.start();
                }
            });
        }
    }

    @Override // com.thinkup.basead.ui.animplayerview.m
    public void stop() {
        AlbumScaleMainView albumScaleMainView = this.m;
        if (albumScaleMainView != null) {
            albumScaleMainView.stop();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView = this.n;
        if (baseAlbumScaleItemView != null) {
            baseAlbumScaleItemView.stop();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView2 = this.o0;
        if (baseAlbumScaleItemView2 != null) {
            baseAlbumScaleItemView2.stop();
        }
        BaseAlbumScaleItemView baseAlbumScaleItemView3 = this.oo;
        if (baseAlbumScaleItemView3 != null) {
            baseAlbumScaleItemView3.stop();
        }
        this.om = false;
    }

    public AlbumScaleAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void m() {
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView01 albumScaleItemView01 = new AlbumScaleItemView01(getContext());
        albumScaleItemView01.setBitmapResources(this.o);
        albumScaleItemView01.setOrientation(o0o.n(getContext()));
        addView(albumScaleItemView01, layoutParams);
        this.n = albumScaleItemView01;
    }

    private void n() {
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView02 albumScaleItemView02 = new AlbumScaleItemView02(getContext());
        albumScaleItemView02.setOrientation(o0o.n(getContext()));
        albumScaleItemView02.setBitmapResources(this.o);
        addView(albumScaleItemView02, layoutParams);
        this.o0 = albumScaleItemView02;
    }

    private boolean o() {
        return o0o.n(getContext());
    }

    private void o0() {
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        AlbumScaleItemView03 albumScaleItemView03 = new AlbumScaleItemView03(getContext());
        albumScaleItemView03.setBitmapResources(this.o);
        albumScaleItemView03.setOrientation(o0o.n(getContext()));
        addView(albumScaleItemView03, layoutParams);
        this.oo = albumScaleItemView03;
    }

    public AlbumScaleAnimatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.om = false;
    }

    private void o(Bitmap bitmap) {
        AlbumScaleMainView albumScaleMainView = new AlbumScaleMainView(getContext());
        this.m = albumScaleMainView;
        boolean zN = o0o.n(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(zN ? o(90) : o(42), zN ? o(42) : o(90));
        layoutParams.gravity = 17;
        albumScaleMainView.setLayoutParams(layoutParams);
        addView(this.m);
        this.m.initView(bitmap, true);
    }

    private ViewGroup.LayoutParams o(boolean z) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(z ? o(90) : o(42), z ? o(42) : o(90));
        layoutParams.gravity = 17;
        return layoutParams;
    }

    private int o(int i) {
        return o0o.o(getContext(), i);
    }
}
