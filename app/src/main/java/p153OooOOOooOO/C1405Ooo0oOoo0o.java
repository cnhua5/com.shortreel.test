package p153OooOOOooOO;

import android.content.Context;

/* renamed from: OooOOɲOooOOҍɲ.Ooo0oƘOoo0oฑƘ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1405Ooo0oOoo0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f4574oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m3928oOooooOooo(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized String m3929oOooOoOooO(Context context) {
        try {
            if (this.f4574oOooOoOooO == null) {
                this.f4574oOooOoOooO = m3928oOooooOooo(context);
            }
        } finally {
        }
        return "".equals(this.f4574oOooOoOooO) ? null : this.f4574oOooOoOooO;
    }
}
