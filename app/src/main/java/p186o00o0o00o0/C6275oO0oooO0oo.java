package p186o00o0o00o0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.view.InputDeviceCompat;

/* renamed from: o00o0Ʃo00o0శƩ.oO0ooǗoO0ooԍǗ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6275oO0oooO0oo extends AbstractC6281oOOOOoOOOO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Paint f16757O000oO000o;

    public C6275oO0oooO0oo(Drawable drawable) {
        super(drawable);
        Paint paint = new Paint();
        this.f16757O000oO000o = paint;
        paint.setColor(InputDeviceCompat.SOURCE_ANY);
        paint.setStrokeWidth(8.0f);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f16770oOOoooOOoo;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        canvas.drawRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), this.f16757O000oO000o);
    }
}
