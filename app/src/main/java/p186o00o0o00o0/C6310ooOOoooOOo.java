package p186o00o0o00o0;

import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;

/* renamed from: o00o0Ʃo00o0శƩ.ooOOoȂooOOoྔȂ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6310ooOOoooOOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ArrayList f16865oOooOoOooO = new ArrayList();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m16678oOooOoOooO(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo(str);
        sbM16348oOooooOooo.append(File.separator);
        sbM16348oOooooOooo.append(str2);
        sbM16348oOooooOooo.append(".dat");
        File file = new File(sbM16348oOooooOooo.toString());
        if (file.exists()) {
            file.delete();
        }
    }
}
