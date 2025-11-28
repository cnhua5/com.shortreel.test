package p029O0o0O0o0;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: O0o0̔O0o0ސ̔.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO extends Drawable {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Paint f616oOOoooOOoo;

    public oOooOoOooO() {
        Paint paint = new Paint();
        this.f616oOOoooOOoo = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f616oOOoooOOoo.setAntiAlias(true);
        this.f616oOOoooOOoo.setColor(-5592406);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m523oOooOoOooO(int i) {
        this.f616oOOoooOOoo.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f616oOOoooOOoo.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f616oOOoooOOoo.setColorFilter(colorFilter);
    }
}
