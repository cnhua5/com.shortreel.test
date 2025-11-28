package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.drawee.view.oOooOoOooO;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import p215o0o0Oo0o0O.O0OOoO0OOo;
import p243oO0OooO0Oo.oOooOoOooO;
import p306ooO00ooO00.InterfaceC6604oOooooOooo;

@Deprecated
/* loaded from: classes4.dex */
public class DraweeView<DH extends InterfaceC6604oOooooOooo> extends ImageView {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean f8580O0OooO0Ooo = false;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float f8581O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public oOooOoOooO f8582O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f8583O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f8584O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Object f8585O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO.C0257oOooOoOooO f8586oOOoooOOoo;

    public DraweeView(Context context) {
        super(context);
        this.f8586oOOoooOOoo = new oOooOoOooO.C0257oOooOoOooO();
        this.f8581O000oO000o = 0.0f;
        this.f8583O0O0oO0O0o = false;
        this.f8584O0OOoO0OOo = false;
        this.f8585O0Oo0O0Oo0 = null;
        m7252oOoOoOoO(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        f8580O0OooO0Ooo = z;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m7249O000oO000o() {
        m7253oOooOoOooO();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m7250O00ooO00oo() {
        m7254oOooooOooo();
    }

    public float getAspectRatio() {
        return this.f8581O000oO000o;
    }

    public p306ooO00ooO00.oOooOoOooO getController() {
        this.f8582O00ooO00oo.m17917O00ooO00oo();
        return null;
    }

    public Object getExtraData() {
        return this.f8585O0Oo0O0Oo0;
    }

    public DH getHierarchy() {
        return (DH) this.f8582O00ooO00oo.m17918O0O0oO0O0o();
    }

    public Drawable getTopLevelDrawable() {
        return this.f8582O00ooO00oo.m17919O0OOoO0OOo();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m7251oOOoooOOoo() {
        Drawable drawable;
        if (!this.f8584O0OOoO0OOo || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m7252oOoOoOoO(Context context) {
        try {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7846oOooOoOooO("DraweeView#init");
            }
            if (this.f8583O0O0oO0O0o) {
                if (FrescoSystrace.m7845oOOoooOOoo()) {
                    FrescoSystrace.m7847oOooooOooo();
                    return;
                }
                return;
            }
            boolean z = true;
            this.f8583O0O0oO0O0o = true;
            this.f8582O00ooO00oo = p243oO0OooO0Oo.oOooOoOooO.m17915oOOoooOOoo(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (FrescoSystrace.m7845oOOoooOOoo()) {
                    FrescoSystrace.m7847oOooooOooo();
                    return;
                }
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!f8580O0OooO0Ooo || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.f8584O0OOoO0OOo = z;
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
        } catch (Throwable th) {
            if (FrescoSystrace.m7845oOOoooOOoo()) {
                FrescoSystrace.m7847oOooooOooo();
            }
            throw th;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m7253oOooOoOooO() {
        this.f8582O00ooO00oo.m17921O0OooO0Ooo();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m7254oOooooOooo() {
        this.f8582O00ooO00oo.m17922O0o00O0o00();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m7251oOOoooOOoo();
        m7249O000oO000o();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m7251oOOoooOOoo();
        m7250O00ooO00oo();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m7251oOOoooOOoo();
        m7249O000oO000o();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        oOooOoOooO.C0257oOooOoOooO c0257oOooOoOooO = this.f8586oOOoooOOoo;
        c0257oOooOoOooO.f8588oOooOoOooO = i;
        c0257oOooOoOooO.f8589oOooooOooo = i2;
        oOooOoOooO.m7261oOooooOooo(c0257oOooOoOooO, this.f8581O000oO000o, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        oOooOoOooO.C0257oOooOoOooO c0257oOooOoOooO2 = this.f8586oOOoooOOoo;
        super.onMeasure(c0257oOooOoOooO2.f8588oOooOoOooO, c0257oOooOoOooO2.f8589oOooooOooo);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m7251oOOoooOOoo();
        m7250O00ooO00oo();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f8582O00ooO00oo.m17923O0o0OO0o0O(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m7251oOOoooOOoo();
    }

    public void setAspectRatio(float f) {
        if (f == this.f8581O000oO000o) {
            return;
        }
        this.f8581O000oO000o = f;
        requestLayout();
    }

    public void setController(p306ooO00ooO00.oOooOoOooO oooooooooo) {
        this.f8582O00ooO00oo.m17926O0oOOO0oOO(oooooooooo);
        super.setImageDrawable(this.f8582O00ooO00oo.m17919O0OOoO0OOo());
    }

    public void setExtraData(Object obj) {
        this.f8585O0Oo0O0Oo0 = obj;
    }

    public void setHierarchy(DH dh) {
        this.f8582O00ooO00oo.m17927O0oOoO0oOo(dh);
        super.setImageDrawable(this.f8582O00ooO00oo.m17919O0OOoO0OOo());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        m7252oOoOoOoO(getContext());
        this.f8582O00ooO00oo.m17925O0oO0O0oO0();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        m7252oOoOoOoO(getContext());
        this.f8582O00ooO00oo.m17925O0oO0O0oO0();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        m7252oOoOoOoO(getContext());
        this.f8582O00ooO00oo.m17925O0oO0O0oO0();
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        m7252oOoOoOoO(getContext());
        this.f8582O00ooO00oo.m17925O0oO0O0oO0();
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.f8584O0OOoO0OOo = z;
    }

    @Override // android.view.View
    public String toString() {
        O0OOoO0OOo.oOooOoOooO ooooooooooM17019oOooooOooo = O0OOoO0OOo.m17019oOooooOooo(this);
        p243oO0OooO0Oo.oOooOoOooO oooooooooo = this.f8582O00ooO00oo;
        return ooooooooooM17019oOooooOooo.m17024oOooooOooo("holder", oooooooooo != null ? oooooooooo.toString() : "<no holder set>").toString();
    }

    public DraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8586oOOoooOOoo = new oOooOoOooO.C0257oOooOoOooO();
        this.f8581O000oO000o = 0.0f;
        this.f8583O0O0oO0O0o = false;
        this.f8584O0OOoO0OOo = false;
        this.f8585O0Oo0O0Oo0 = null;
        m7252oOoOoOoO(context);
    }

    public DraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8586oOOoooOOoo = new oOooOoOooO.C0257oOooOoOooO();
        this.f8581O000oO000o = 0.0f;
        this.f8583O0O0oO0O0o = false;
        this.f8584O0OOoO0OOo = false;
        this.f8585O0Oo0O0Oo0 = null;
        m7252oOoOoOoO(context);
    }
}
