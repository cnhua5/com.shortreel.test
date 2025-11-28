package p103Oo00Oo00;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* renamed from: Oo00̥Oo00ழ̥.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC1154oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Typeface f2782oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Typeface f2783oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Typeface f2784oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m2198oOooOoOooO(Context context, TextView textView, int i) {
        Typeface typeface;
        if (textView == null || context == null) {
            return;
        }
        if (i == 0) {
            if (f2784oOooooOooo == null) {
                f2784oOooooOooo = Typeface.createFromAsset(context.getApplicationContext().getAssets(), "fonts/regular.ttf");
            }
            typeface = f2784oOooooOooo;
        } else if (i == 1) {
            if (f2783oOooOoOooO == null) {
                f2783oOooOoOooO = Typeface.createFromAsset(context.getApplicationContext().getAssets(), "fonts/medium.ttf");
            }
            typeface = f2783oOooOoOooO;
        } else if (i != 2) {
            typeface = null;
        } else {
            if (f2782oOoOoOoO == null) {
                f2782oOoOoOoO = Typeface.createFromAsset(context.getApplicationContext().getAssets(), "fonts/semiBold.ttf");
            }
            typeface = f2782oOoOoOoO;
        }
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
    }
}
