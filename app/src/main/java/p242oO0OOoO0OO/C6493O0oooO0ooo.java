package p242oO0OOoO0OO;

import android.graphics.Matrix;
import android.graphics.Rect;

/* renamed from: oO0OOǎoO0OOĚǎ.O0oooŷO0oooـŷ */
/* loaded from: classes4.dex */
public class C6493O0oooO0ooo extends O0Oo0O0Oo0 {

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static final InterfaceC6486O0OooO0Ooo f17977O0o0OO0o0O = new C6493O0oooO0ooo();

    @Override // p242oO0OOoO0OO.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo17895oOooooOooo(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = rect.left;
        float f6 = rect.top;
        matrix.setScale(f3, f4);
        matrix.postTranslate((int) (f5 + 0.5f), (int) (f6 + 0.5f));
    }

    public String toString() {
        return "fit_xy";
    }
}
