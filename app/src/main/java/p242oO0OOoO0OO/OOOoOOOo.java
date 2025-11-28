package p242oO0OOoO0OO;

import android.graphics.Matrix;
import android.graphics.Rect;

/* renamed from: oO0OOǎoO0OOĚǎ.OOOoźOOOoօź */
/* loaded from: classes4.dex */
public class OOOoOOOo extends O0Oo0O0Oo0 {

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static final InterfaceC6486O0OooO0Ooo f17979O0o0OO0o0O = new OOOoOOOo();

    @Override // p242oO0OOoO0OO.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo17895oOooooOooo(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        float fWidth = rect.left + ((rect.width() - (i * f4)) * 0.5f);
        float f5 = rect.top;
        matrix.setScale(f4, f4);
        matrix.postTranslate((int) (fWidth + 0.5f), (int) (f5 + 0.5f));
    }

    public String toString() {
        return "fit_y";
    }
}
