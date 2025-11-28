package p264oOOOoOOO;

import android.text.TextUtils;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.shortreel.base.util.MmKvManager;
import java.util.HashMap;
import p228o0oOo0oO.AbstractC6434oOooooOooo;

/* renamed from: oOOO͆oOOOෳ͆.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String f18152O000oO000o = "sdk_splash_show";

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String f18153O00ooO00oo = "sdk_splash_click";

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static String f18154O0O0oO0O0o = "sdk_reward_show";

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String f18155O0OOoO0OOo = "sdk_reward_click";

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String f18156O0Oo0O0Oo0 = "sdk_interstitial_show";

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String f18157O0OooO0Ooo = "sdk_interstitial_click";

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String f18158oOOoooOOoo = "sdk_drama_detail";

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String f18159oOoOoOoO = "sdk_unlock";

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String f18160oOooOoOooO = "sdk_first_active";

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String f18161oOooooOooo = "sdk_first_open";

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m18079oOooOoOooO(String str) {
        HashMap<String, String> map;
        if (TextUtils.isEmpty("zux0xblazri8") || (map = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().eventTokenMap) == null || !map.containsKey(str)) {
            return;
        }
        if (TextUtils.equals(str, f18160oOooOoOooO) || TextUtils.equals(str, f18161oOooooOooo) || TextUtils.equals(str, f18159oOoOoOoO) || TextUtils.equals(str, f18158oOOoooOOoo)) {
            if (MmKvManager.m12201oOooooOooo(str)) {
                return;
            } else {
                MmKvManager.m12192O0o00O0o00(str, true);
            }
        }
        Adjust.trackEvent(new AdjustEvent(map.get(str)));
    }
}
