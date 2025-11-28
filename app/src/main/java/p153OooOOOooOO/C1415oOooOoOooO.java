package p153OooOOOooOO;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.processing.util.GLUtils;
import java.util.List;
import p303oo0ooo0o.O000oO000o;

/* renamed from: OooOOɲOooOOҍɲ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1415oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f4594O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f4595O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f4596O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final O000oO000o f4597O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f4598oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List f4599oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f4600oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f4601oOooooOooo;

    public C1415oOooOoOooO(String str, String str2, List list, String str3, String str4, String str5, String str6, O000oO000o o000oO000o) {
        this.f4600oOooOoOooO = str;
        this.f4601oOooooOooo = str2;
        this.f4599oOoOoOoO = list;
        this.f4598oOOoooOOoo = str3;
        this.f4594O000oO000o = str4;
        this.f4595O00ooO00oo = str5;
        this.f4596O0O0oO0O0o = str6;
        this.f4597O0OOoO0OOo = o000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C1415oOooOoOooO m3964oOooOoOooO(Context context, Ooo00Ooo00 ooo00Ooo00, String str, String str2, List list, O000oO000o o000oO000o) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strM3913O0O0oO0O0o = ooo00Ooo00.m3913O0O0oO0O0o();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strM3965oOooooOooo = m3965oOooooOooo(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = GLUtils.VERSION_UNKNOWN;
        }
        return new C1415oOooOoOooO(str, str2, list, strM3913O0O0oO0O0o, packageName, strM3965oOooooOooo, str3, o000oO000o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m3965oOooooOooo(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}
