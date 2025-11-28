package p238oO00ooO00o;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.VisibilityAwareDrawable;
import com.facebook.drawee.drawable.VisibilityCallback;

/* renamed from: oO00oǏoO00oӊǏ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo extends p242oO0OOoO0OO.oOOoooOOoo implements VisibilityAwareDrawable {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Drawable f17763O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public VisibilityCallback f17764O0Oo0O0Oo0;

    public oOOoooOOoo(Drawable drawable) {
        super(drawable);
        this.f17763O0OOoO0OOo = null;
    }

    @Override // com.facebook.drawee.drawable.VisibilityAwareDrawable
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo7247O0o0OO0o0O(VisibilityCallback visibilityCallback) {
        this.f17764O0Oo0O0Oo0 = visibilityCallback;
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            VisibilityCallback visibilityCallback = this.f17764O0Oo0O0Oo0;
            if (visibilityCallback != null) {
                visibilityCallback.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.f17763O0OOoO0OOo;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f17763O0OOoO0OOo.draw(canvas);
            }
        }
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        VisibilityCallback visibilityCallback = this.f17764O0Oo0O0Oo0;
        if (visibilityCallback != null) {
            visibilityCallback.mo7248oOooOoOooO(z);
        }
        return super.setVisible(z, z2);
    }
}
