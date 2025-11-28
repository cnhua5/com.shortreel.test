package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import p126OoO0OOoO0O.O000oO000o;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;

/* renamed from: Ooo0OƗOoo0OઘƗ.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1348O0oooO0ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOOoooOOoo f4268oOooOoOooO = new oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static OOo0OOo0 m3549oOooOoOooO(oOOoooOOoo oooooooooo, Drawable drawable, int i, int i2) {
        Bitmap bitmapM3550oOooooOooo;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmapM3550oOooooOooo = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapM3550oOooooOooo = null;
        } else {
            bitmapM3550oOooooOooo = m3550oOooooOooo(oooooooooo, current, i, i2);
            z = true;
        }
        if (!z) {
            oooooooooo = f4268oOooOoOooO;
        }
        return O00ooO00oo.m3534oOoOoOoO(bitmapM3550oOooooOooo, oooooooooo);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Bitmap m3550oOooooOooo(oOOoooOOoo oooooooooo, Drawable drawable, int i, int i2) {
        if (i == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i2 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        Lock lockM3631O0OOoO0OOo = Ooo00Ooo00.m3631O0OOoO0OOo();
        lockM3631O0OOoO0OOo.lock();
        Bitmap bitmapMo2832oOOoooOOoo = oooooooooo.mo2832oOOoooOOoo(i, i2, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo2832oOOoooOOoo);
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo2832oOOoooOOoo;
        } finally {
            lockM3631O0OOoO0OOo.unlock();
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0oooŷO0oooـŷ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends O000oO000o {
        @Override // p126OoO0OOoO0O.O000oO000o, p126OoO0OOoO0O.oOOoooOOoo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo2833oOoOoOoO(Bitmap bitmap) {
        }
    }
}
