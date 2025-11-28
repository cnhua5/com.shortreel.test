package p242oO0OOoO0OO;

import android.graphics.Matrix;
import android.graphics.Rect;

/* renamed from: oO0OOǎoO0OOĚǎ.O0o0OŮO0o0OࢎŮ */
/* loaded from: classes4.dex */
public class C6487O0o0OO0o0O extends O0Oo0O0Oo0 {

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static final InterfaceC6486O0OooO0Ooo f17971O0o0OO0o0O = new C6487O0o0OO0o0O();

    @Override // p242oO0OOoO0OO.O0Oo0O0Oo0
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo17895oOooooOooo(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        float fHeight;
        float fWidth;
        if (f4 > f3) {
            fWidth = rect.left + ((rect.width() - (i * f4)) * 0.5f);
            fHeight = rect.top;
            f3 = f4;
        } else {
            float f5 = rect.left;
            fHeight = ((rect.height() - (i2 * f3)) * 0.5f) + rect.top;
            fWidth = f5;
        }
        matrix.setScale(f3, f3);
        matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
    }

    public String toString() {
        return "center_crop";
    }
}
