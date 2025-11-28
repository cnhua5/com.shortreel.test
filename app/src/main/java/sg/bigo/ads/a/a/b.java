package sg.bigo.ads.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.core.common.n.mo;

/* loaded from: classes8.dex */
public final class b {
    private static String a;
    private static a b;

    public static class a {
        public final boolean a;

        @Nullable
        public final String b;

        @Nullable
        public final String c;

        @Nullable
        public final String d;

        @Nullable
        public final String e;

        public a(boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.a = z;
            this.e = str;
            this.d = str2;
            this.c = str3;
            this.b = str4;
        }
    }

    @NonNull
    public static a a(Context context) throws PackageManager.NameNotFoundException {
        String string;
        String str;
        String str2;
        PackageInfo packageInfo;
        String strSubstring;
        String str3;
        String strValueOf;
        int iIndexOf;
        a aVar = b;
        if (aVar != null) {
            return aVar;
        }
        boolean z = false;
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com")), 0);
        String strConcat = null;
        String str4 = resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.android.chrome", 0);
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
        } catch (Exception e2) {
            e = e2;
        }
        if (packageInfo == null || !"com.android.chrome".equals(packageInfo.packageName)) {
            string = "No chrome pkg";
            str = string;
            str2 = strConcat;
            a aVar2 = new a(z, a, str2, str4, str);
            b = aVar2;
            return aVar2;
        }
        a = "com.android.chrome";
        String str5 = packageInfo.versionName;
        try {
            strSubstring = (TextUtils.isEmpty(str5) || (iIndexOf = str5.indexOf(mo.on0)) < 0) ? null : str5.substring(0, iIndexOf);
        } catch (PackageManager.NameNotFoundException e3) {
            e = e3;
            strConcat = str5;
            string = e.toString();
            str = string;
            str2 = strConcat;
            a aVar22 = new a(z, a, str2, str4, str);
            b = aVar22;
            return aVar22;
        } catch (Exception e4) {
            e = e4;
            strConcat = str5;
            string = e.toString();
            str = string;
            str2 = strConcat;
            a aVar222 = new a(z, a, str2, str4, str);
            b = aVar222;
            return aVar222;
        }
        if (TextUtils.isEmpty(strSubstring)) {
            str3 = "Invalid chrome version: ";
            strValueOf = String.valueOf(str5);
        } else {
            if (Integer.parseInt(strSubstring) >= 45) {
                z = true;
                str2 = str5;
                str = strConcat;
                a aVar2222 = new a(z, a, str2, str4, str);
                b = aVar2222;
                return aVar2222;
            }
            str3 = "Chrome version is low: ";
            strValueOf = String.valueOf(str5);
        }
        strConcat = str3.concat(strValueOf);
        str2 = str5;
        str = strConcat;
        a aVar22222 = new a(z, a, str2, str4, str);
        b = aVar22222;
        return aVar22222;
    }
}
