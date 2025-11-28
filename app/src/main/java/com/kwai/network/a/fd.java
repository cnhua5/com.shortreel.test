package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public abstract class fd implements cd {
    public Reference<View> a;
    public boolean b;

    public fd(View view) {
        this(view, true);
    }

    @Override // com.kwai.network.a.cd
    public boolean a() {
        return this.a.get() == null;
    }

    @Override // com.kwai.network.a.cd
    public int b() {
        View view = this.a.get();
        return view == null ? super.hashCode() : view.hashCode();
    }

    @Override // com.kwai.network.a.cd
    public View d() {
        return this.a.get();
    }

    @Override // com.kwai.network.a.cd
    public int e() {
        View view = this.a.get();
        int width = 0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (this.b && layoutParams != null && layoutParams.width != -2) {
                width = view.getWidth();
            }
            if (width <= 0 && layoutParams != null) {
                return layoutParams.width;
            }
        }
        return width;
    }

    @Override // com.kwai.network.a.cd
    public int f() {
        View view = this.a.get();
        int height = 0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (this.b && layoutParams != null && layoutParams.height != -2) {
                height = view.getHeight();
            }
            if (height <= 0 && layoutParams != null) {
                return layoutParams.height;
            }
        }
        return height;
    }

    public fd(View view, boolean z) {
        if (view == null) {
            throw new IllegalArgumentException("view must not be null");
        }
        this.a = new WeakReference(view);
        this.b = z;
    }

    @Override // com.kwai.network.a.cd
    public boolean a(Bitmap bitmap) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            View view = this.a.get();
            if (view != null) {
                ((ImageView) view).setImageBitmap(bitmap);
                return true;
            }
        } else {
            jd.c("Can't set a bitmap into view. You should call ImageLoader on UI thread for it.", new Object[0]);
        }
        return false;
    }

    @Override // com.kwai.network.a.cd
    public boolean a(Drawable drawable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            View view = this.a.get();
            if (view != null) {
                ((ImageView) view).setImageDrawable(drawable);
                if (!(drawable instanceof AnimationDrawable)) {
                    return true;
                }
                ((AnimationDrawable) drawable).start();
                return true;
            }
        } else {
            jd.c("Can't set a drawable into view. You should call ImageLoader on UI thread for it.", new Object[0]);
        }
        return false;
    }
}
