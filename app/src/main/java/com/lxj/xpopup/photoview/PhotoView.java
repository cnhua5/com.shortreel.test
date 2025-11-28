package com.lxj.xpopup.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import p315ooOOooOO.InterfaceC6663O0OooO0Ooo;
import p315ooOOooOO.O000oO000o;
import p315ooOOooOO.O00ooO00oo;
import p315ooOOooOO.O0O0oO0O0o;
import p315ooOOooOO.O0OOoO0OOo;
import p315ooOOooOO.O0Oo0O0Oo0;
import p315ooOOooOO.O0o00O0o00;
import p315ooOOooOO.oOOoooOOoo;

/* loaded from: classes6.dex */
public class PhotoView extends AppCompatImageView {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ImageView.ScaleType f13592O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public O0o00O0o00 f13593oOOoooOOoo;

    public PhotoView(Context context) {
        this(context, null);
    }

    private void init() {
        this.f13593oOOoooOOoo = new O0o00O0o00(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f13592O000oO000o;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f13592O000oO000o = null;
        }
    }

    public O0o00O0o00 getAttacher() {
        return this.f13593oOOoooOOoo;
    }

    public RectF getDisplayRect() {
        return this.f13593oOOoooOOoo.m18919OoO0oOoO0o();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f13593oOOoooOOoo.m18924OoOoOoOo();
    }

    public float getMaximumScale() {
        return this.f13593oOOoooOOoo.m18925Ooo00Ooo00();
    }

    public float getMediumScale() {
        return this.f13593oOOoooOOoo.m18926Ooo0OOoo0O();
    }

    public float getMinimumScale() {
        return this.f13593oOOoooOOoo.m18927Ooo0oOoo0o();
    }

    public float getScale() {
        return this.f13593oOOoooOOoo.m18928OooOoOooOo();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f13593oOOoooOOoo.m18929Oooo0Oooo0();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.f13593oOOoooOOoo.m18930OoooOOoooO(z);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.f13593oOOoooOOoo.m18955o0o0o0o0();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        O0o00O0o00 o0o00O0o00 = this.f13593oOOoooOOoo;
        if (o0o00O0o00 != null) {
            o0o00O0o00.m18955o0o0o0o0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        O0o00O0o00 o0o00O0o00 = this.f13593oOOoooOOoo;
        if (o0o00O0o00 != null) {
            o0o00O0o00.m18955o0o0o0o0();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        O0o00O0o00 o0o00O0o00 = this.f13593oOOoooOOoo;
        if (o0o00O0o00 != null) {
            o0o00O0o00.m18955o0o0o0o0();
        }
    }

    public void setMaximumScale(float f) {
        this.f13593oOOoooOOoo.m18936o000o000(f);
    }

    public void setMediumScale(float f) {
        this.f13593oOOoooOOoo.m18934o000Oo000O(f);
    }

    public void setMinimumScale(float f) {
        this.f13593oOOoooOOoo.m18935o000oo000o(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f13593oOOoooOOoo.m18937o00O0o00O0(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f13593oOOoooOOoo.m18940o00Oo00O(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f13593oOOoooOOoo.m18938o00OOo00OO(onLongClickListener);
    }

    public void setOnMatrixChangeListener(oOOoooOOoo oooooooooo) {
        this.f13593oOOoooOOoo.m18939o00Ooo00Oo(oooooooooo);
    }

    public void setOnOutsidePhotoTapListener(O000oO000o o000oO000o) {
        this.f13593oOOoooOOoo.m18941o00o0o00o0(o000oO000o);
    }

    public void setOnPhotoTapListener(O00ooO00oo o00ooO00oo) {
        this.f13593oOOoooOOoo.m18942o00ooo00oo(o00ooO00oo);
    }

    public void setOnScaleChangeListener(O0O0oO0O0o o0O0oO0O0o) {
        this.f13593oOOoooOOoo.m18956oo000oo000(o0O0oO0O0o);
    }

    public void setOnSingleFlingListener(O0OOoO0OOo o0OOoO0OOo) {
        this.f13593oOOoooOOoo.m18943o0O0Oo0O0O(o0OOoO0OOo);
    }

    public void setOnViewDragListener(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f13593oOOoooOOoo.m18944o0O0oo0O0o(o0Oo0O0Oo0);
    }

    public void setOnViewTapListener(InterfaceC6663O0OooO0Ooo interfaceC6663O0OooO0Ooo) {
        this.f13593oOOoooOOoo.m18945o0OO0o0OO0(interfaceC6663O0OooO0Ooo);
    }

    public void setRotationBy(float f) {
        this.f13593oOOoooOOoo.m18948o0OOo0OO(f);
    }

    public void setRotationTo(float f) {
        this.f13593oOOoooOOoo.m18946o0OOOo0OOO(f);
    }

    public void setScale(float f) {
        this.f13593oOOoooOOoo.m18947o0OOoo0OOo(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        O0o00O0o00 o0o00O0o00 = this.f13593oOOoooOOoo;
        if (o0o00O0o00 == null) {
            this.f13592O000oO000o = scaleType;
        } else {
            o0o00O0o00.m18950o0OoOo0OoO(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.f13593oOOoooOOoo.m18951o0Oooo0Ooo(i);
    }

    public void setZoomable(boolean z) {
        this.f13593oOOoooOOoo.m18953o0o00o0o00(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
