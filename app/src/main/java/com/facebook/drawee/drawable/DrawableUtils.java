package com.facebook.drawee.drawable;

import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.expressad.foundation.m0.mn;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0013\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/facebook/drawee/drawable/DrawableUtils;", "", "<init>", "()V", "Landroid/graphics/drawable/Drawable;", TypedValues.TransitionType.S_TO, "from", "", "oOooOęoOooOၑę", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", mn.n, "Lcom/facebook/drawee/drawable/DrawableProperties;", "properties", "O000oŠO000o͗Š", "(Landroid/graphics/drawable/Drawable;Lcom/facebook/drawee/drawable/DrawableProperties;)V", "Landroid/graphics/drawable/Drawable$Callback;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/facebook/drawee/drawable/TransformCallback;", "transformCallback", "oOOooşoOOooವş", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable$Callback;Lcom/facebook/drawee/drawable/TransformCallback;)V", "", "color", "alpha", "oOoOŞoOoO๓Ş", "(II)I", "oOoooĚoOoooюĚ", "(I)I", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DrawableUtils {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final DrawableUtils f8554oOooOoOooO = new DrawableUtils();

    private DrawableUtils() {
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final void m7224O000oO000o(Drawable drawable, DrawableProperties properties) {
        if (drawable == null || properties == null) {
            return;
        }
        properties.m7222oOooOoOooO(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final void m7225oOOoooOOoo(Drawable drawable, Drawable.Callback callback, TransformCallback transformCallback) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        TransformAwareDrawable transformAwareDrawable = drawable instanceof TransformAwareDrawable ? (TransformAwareDrawable) drawable : null;
        if (transformAwareDrawable != null) {
            transformAwareDrawable.mo7245O000oO000o(transformCallback);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final int m7226oOoOoOoO(int color, int alpha) {
        if (alpha == 255) {
            return color;
        }
        if (alpha == 0) {
            return color & ViewCompat.MEASURED_SIZE_MASK;
        }
        return (color & ViewCompat.MEASURED_SIZE_MASK) | ((((color >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final void m7227oOooOoOooO(Drawable to, Drawable from) {
        if (from == null || to == null || to == from) {
            return;
        }
        to.setBounds(from.getBounds());
        to.setChangingConfigurations(from.getChangingConfigurations());
        to.setLevel(from.getLevel());
        to.setVisible(from.isVisible(), false);
        to.setState(from.getState());
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int m7228oOooooOooo(int color) {
        int i = color >>> 24;
        if (i != 0) {
            return i != 255 ? -3 : -1;
        }
        return -2;
    }
}
