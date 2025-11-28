package p065OO0OO0;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: OO0ͺOO0घͺ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C1056oOooooOooo extends ViewOutlineProvider {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final float f1707oOooOoOooO;

    public C1056oOooooOooo(float f) {
        this.f1707oOooOoOooO = f;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), this.f1707oOooOoOooO);
    }
}
