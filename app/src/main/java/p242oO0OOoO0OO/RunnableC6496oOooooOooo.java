package p242oO0OOoO0OO;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.drawee.drawable.CloneableDrawable;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO0OOǎoO0OOĚǎ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC6496oOooooOooo extends oOOoooOOoo implements Runnable, CloneableDrawable {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f18009O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f18010O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f18011O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f18012O0o00O0o00;

    public RunnableC6496oOooooOooo(Drawable drawable, int i) {
        this(drawable, i, true);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final void m17913O0oooO0ooo() {
        if (this.f18012O0o00O0o00) {
            return;
        }
        this.f18012O0o00O0o00 = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final int m17914O0ooO0oo() {
        return (int) ((20.0f / this.f18009O0OOoO0OOo) * 360.0f);
    }

    @Override // p242oO0OOoO0OO.oOOoooOOoo, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i = bounds.right - bounds.left;
        int i2 = bounds.bottom - bounds.top;
        float f = this.f18011O0OooO0Ooo;
        if (!this.f18010O0Oo0O0Oo0) {
            f = 360.0f - f;
        }
        canvas.rotate(f, r3 + (i / 2), r1 + (i2 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        m17913O0oooO0ooo();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f18012O0o00O0o00 = false;
        this.f18011O0OooO0Ooo += m17914O0ooO0oo();
        invalidateSelf();
    }

    public RunnableC6496oOooooOooo(Drawable drawable, int i, boolean z) {
        super((Drawable) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(drawable));
        this.f18011O0OooO0Ooo = 0.0f;
        this.f18012O0o00O0o00 = false;
        this.f18009O0OOoO0OOo = i;
        this.f18010O0Oo0O0Oo0 = z;
    }
}
