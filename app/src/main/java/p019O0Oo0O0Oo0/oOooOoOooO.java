package p019O0Oo0O0Oo0;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.view.ViewCompat;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;

/* renamed from: O0Oo0ũO0Oo0ಒũ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOooOoOooO extends Paint {
    public oOooOoOooO() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(AbstractC1100O0OooO0Ooo.m1666oOoOoOoO(i, 0, 255));
        } else {
            setColor((AbstractC1100O0OooO0Ooo.m1666oOoOoOoO(i, 0, 255) << 24) | (getColor() & ViewCompat.MEASURED_SIZE_MASK));
        }
    }

    public oOooOoOooO(int i) {
        super(i);
    }

    public oOooOoOooO(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public oOooOoOooO(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
