package p281oOoOoOoO;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.expressad.video.dynview.o.o;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import java.util.Locale;
import p219o0o0o0o0.O00ooO00oo;
import p219o0o0o0o0.O0O0oO0O0o;

/* renamed from: oOoO͉oOoO̘͉.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC6540oOooooOooo {
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Locale m18216oOoOoOoO(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.contains("_")) {
            String[] strArrSplit = str.split("_");
            String str3 = strArrSplit[0];
            str2 = strArrSplit[1];
            str = str3;
        }
        return str2 != null ? new Locale(str, str2) : new Locale(str);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m18217oOooOoOooO(Context context) {
        Locale localeM17088oOOoooOOoo = O0O0oO0O0o.m17088oOOoooOOoo(context);
        return !localeM17088oOOoooOOoo.equals(Locale.SIMPLIFIED_CHINESE) ? (TextUtils.equals(localeM17088oOOoooOOoo.getLanguage(), o.mno) && TextUtils.equals(localeM17088oOOoooOOoo.getScript(), "Hans")) ? "zh_hans" : localeM17088oOOoooOOoo.equals(Locale.TRADITIONAL_CHINESE) ? "zh_hant" : TextUtils.equals(localeM17088oOOoooOOoo.getLanguage(), O00ooO00oo.m17077oOooOoOooO().getLanguage()) ? ScarConstants.IN_SIGNAL_KEY : localeM17088oOOoooOOoo.getLanguage() : "zh_hans";
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m18218oOooooOooo(String str) {
        if ("zh_hans".equals(str)) {
            return "简体中文";
        }
        if ("zh_hant".equals(str)) {
            return "繁體中文";
        }
        Locale localeM18216oOoOoOoO = m18216oOoOoOoO(str);
        if (localeM18216oOoOoOoO == null) {
            return "Auto";
        }
        String displayName = localeM18216oOoOoOoO.getDisplayName(localeM18216oOoOoOoO);
        if (displayName.length() < 2 || !Character.isLowerCase(displayName.charAt(0))) {
            return displayName;
        }
        return Character.toUpperCase(displayName.charAt(0)) + displayName.substring(1);
    }
}
