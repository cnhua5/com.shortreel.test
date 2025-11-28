package p164OoooOooo;

import android.text.Spannable;

/* renamed from: OoooɏOoooಅɏ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m4092oOooOoOooO(Spannable spannable, Object obj, int i, int i2, int i3) {
        for (Object obj2 : spannable.getSpans(i, i2, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i && spannable.getSpanEnd(obj2) == i2 && spannable.getSpanFlags(obj2) == i3) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i, i2, i3);
    }
}
