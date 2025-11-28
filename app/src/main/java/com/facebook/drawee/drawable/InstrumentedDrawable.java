package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.RectF;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p242oO0OOoO0OO.oOOoooOOoo;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/facebook/drawee/drawable/InstrumentedDrawable;", "LoO0OOǎoO0OOĚǎ/oOOooşoOOooವş;", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "Lcom/facebook/drawee/drawable/InstrumentedDrawable$Listener;", "O0OOoŨO0OOoચŨ", "Lcom/facebook/drawee/drawable/InstrumentedDrawable$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "O0Oo0ũO0Oo0ಒũ", "Ljava/lang/String;", "_scaleType", "", "O0OooūO0Oooېū", "Z", "isChecked", "Listener", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InstrumentedDrawable extends oOOoooOOoo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final Listener listener;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final String _scaleType;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public boolean isChecked;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/drawee/drawable/InstrumentedDrawable$Listener;", "", "", "viewWidth", "viewHeight", "imageWidth", "imageHeight", "scaledWidth", "scaledHeight", "", "scaleType", "", "oOooOęoOooOၑę", "(IIIIIILjava/lang/String;)V", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface Listener {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void m7229oOooOoOooO(int viewWidth, int viewHeight, int imageWidth, int imageHeight, int scaledWidth, int scaledHeight, String scaleType);
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.isChecked) {
            this.isChecked = true;
            RectF rectF = new RectF();
            mo7246O0O0oO0O0o(rectF);
            int iWidth = (int) rectF.width();
            int iHeight = (int) rectF.height();
            m17897O0oOOO0oOO(rectF);
            int iWidth2 = (int) rectF.width();
            int iHeight2 = (int) rectF.height();
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Listener listener = this.listener;
            if (listener != null) {
                listener.m7229oOooOoOooO(iWidth, iHeight, intrinsicWidth, intrinsicHeight, iWidth2, iHeight2, this._scaleType);
            }
        }
        super.draw(canvas);
    }
}
