package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.thinkup.expressad.foundation.m0.mn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p215o0o0Oo0o0O.O0OOoO0OOo;
import p242oO0OOoO0OO.InterfaceC6486O0OooO0Ooo;
import p242oO0OOoO0OO.oOOoooOOoo;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0015R(\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u0015\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010&\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0018\u0010$\u0012\u0004\b%\u0010\u0015R\u001c\u0010+\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b(\u0010)\u0012\u0004\b*\u0010\u0015R\u001c\u0010.\u001a\u00020'8\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b,\u0010)\u0012\u0004\b-\u0010\u0015R\u001e\u00102\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b/\u00100\u0012\u0004\b1\u0010\u0015R\u0014\u00104\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R(\u00105\u001a\u0004\u0018\u00010#2\b\u00105\u001a\u0004\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/facebook/drawee/drawable/ScaleTypeDrawable;", "LoO0OOǎoO0OOĚǎ/oOOooşoOOooವş;", "Landroid/graphics/drawable/Drawable;", mn.n, "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "scaleType", "<init>", "(Landroid/graphics/drawable/Drawable;LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;)V", "newDelegate", "O0oOoųO0oOoৈų", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", "O0ooŵO0ooॷŵ", "()V", "Landroid/graphics/Matrix;", "transform", "O0Oo0ũO0Oo0ಒũ", "(Landroid/graphics/Matrix;)V", "O0oooŷO0oooـŷ", "O0OOoŨO0OOoચŨ", "LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "getMScaleType", "()LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;", "setMScaleType", "(LoO0OOǎoO0OOĚǎ/O0OooūO0Oooېū;)V", "getMScaleType$annotations", "mScaleType", "Landroid/graphics/PointF;", "Landroid/graphics/PointF;", "getMFocusPoint$annotations", "mFocusPoint", "", "O0OooūO0Oooېū", "I", "getMUnderlyingWidth$annotations", "mUnderlyingWidth", "O0o00ŬO0o00̹Ŭ", "getMUnderlyingHeight$annotations", "mUnderlyingHeight", "O0o0OŮO0o0OࢎŮ", "Landroid/graphics/Matrix;", "getMDrawMatrix$annotations", "mDrawMatrix", "O0o0oůO0o0oͻů", "tempMatrix", "focusPoint", "getFocusPoint", "()Landroid/graphics/PointF;", "OOOoźOOOoօź", "(Landroid/graphics/PointF;)V", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ScaleTypeDrawable extends oOOoooOOoo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public InterfaceC6486O0OooO0Ooo mScaleType;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public PointF mFocusPoint;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public int mUnderlyingWidth;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public int mUnderlyingHeight;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public Matrix mDrawMatrix;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public final Matrix tempMatrix;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleTypeDrawable(Drawable drawable, InterfaceC6486O0OooO0Ooo scaleType) {
        super(drawable);
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.tempMatrix = new Matrix();
        this.mScaleType = scaleType;
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, com.facebook.drawee.drawable.TransformCallback
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo7230O0Oo0O0Oo0(Matrix transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        m17896O0oO0O0oO0(transform);
        m7242O0oooO0ooo();
        Matrix matrix = this.mDrawMatrix;
        if (matrix != null) {
            transform.preConcat(matrix);
        }
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public Drawable mo7241O0oOoO0oOo(Drawable newDelegate) {
        Drawable drawableMo7241O0oOoO0oOo = super.mo7241O0oOoO0oOo(newDelegate);
        m7243O0ooO0oo();
        return drawableMo7241O0oOoO0oOo;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final void m7242O0oooO0ooo() {
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        if (this.mUnderlyingWidth == current.getIntrinsicWidth() && this.mUnderlyingHeight == current.getIntrinsicHeight()) {
            return;
        }
        m7243O0ooO0oo();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m7243O0ooO0oo() {
        float f;
        Drawable current = getCurrent();
        if (current == null) {
            this.mUnderlyingHeight = 0;
            this.mUnderlyingWidth = 0;
            this.mDrawMatrix = null;
            return;
        }
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.mUnderlyingWidth = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.mUnderlyingHeight = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.mDrawMatrix = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.mDrawMatrix = null;
            return;
        }
        if (this.mScaleType == InterfaceC6486O0OooO0Ooo.f17968oOooOoOooO) {
            current.setBounds(bounds);
            this.mDrawMatrix = null;
            return;
        }
        current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        this.tempMatrix.reset();
        InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo = this.mScaleType;
        Matrix matrix = this.tempMatrix;
        PointF pointF = this.mFocusPoint;
        float f2 = 0.5f;
        if (pointF != null) {
            Intrinsics.checkNotNull(pointF);
            f = pointF.x;
        } else {
            f = 0.5f;
        }
        PointF pointF2 = this.mFocusPoint;
        if (pointF2 != null) {
            Intrinsics.checkNotNull(pointF2);
            f2 = pointF2.y;
        }
        interfaceC6486O0OooO0Ooo.mo17894oOooOoOooO(matrix, bounds, intrinsicWidth, intrinsicHeight, f, f2);
        this.mDrawMatrix = this.tempMatrix;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m7244OOOoOOOo(PointF pointF) {
        if (O0OOoO0OOo.m17018oOooOoOooO(this.mFocusPoint, pointF)) {
            return;
        }
        if (pointF == null) {
            this.mFocusPoint = null;
        } else {
            if (this.mFocusPoint == null) {
                this.mFocusPoint = new PointF();
            }
            PointF pointF2 = this.mFocusPoint;
            Intrinsics.checkNotNull(pointF2);
            pointF2.set(pointF);
        }
        m7243O0ooO0oo();
        invalidateSelf();
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        m7242O0oooO0ooo();
        if (this.mDrawMatrix == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.mDrawMatrix);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        m7243O0ooO0oo();
    }
}
