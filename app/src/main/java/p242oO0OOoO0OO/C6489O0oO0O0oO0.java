package p242oO0OOoO0OO;

import android.graphics.Matrix;
import android.graphics.Rect;

/* renamed from: oO0OOǎoO0OOĚǎ.O0oO0űO0oO0ƙű */
/* loaded from: classes4.dex */
public class C6489O0oO0O0oO0 extends O0Oo0O0Oo0 {

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static final InterfaceC6486O0OooO0Ooo f17973O0o0OO0o0O = new C6489O0oO0O0oO0();

    @Override // p242oO0OOoO0OO.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo17895oOooooOooo(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        float fMin = Math.min(f3, f4);
        float f5 = rect.left;
        float fHeight = rect.top + (rect.height() - (i2 * fMin));
        matrix.setScale(fMin, fMin);
        matrix.postTranslate((int) (f5 + 0.5f), (int) (fHeight + 0.5f));
    }

    public String toString() {
        return "fit_bottom_start";
    }
}
