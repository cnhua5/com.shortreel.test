package p258oOOO0oOOO0;

import android.graphics.Bitmap;
import p229o0oo0o0oo0.O0O0oO0O0o;

/* renamed from: oOOO0ǟoOOO0ࠡǟ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6520oOooooOooo implements O0O0oO0O0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C6520oOooooOooo f18121oOooOoOooO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C6520oOooooOooo m18060oOooOoOooO() {
        if (f18121oOooOoOooO == null) {
            f18121oOooOoOooO = new C6520oOooooOooo();
        }
        return f18121oOooOoOooO;
    }

    @Override // p229o0oo0o0oo0.O0O0oO0O0o
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void release(Bitmap bitmap) {
        bitmap.recycle();
    }
}
