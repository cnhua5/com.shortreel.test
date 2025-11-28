package p123Oo0oOo0o;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.common.base.OOo0OOo0;
import com.kuaishou.weapon.p0.am;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.utils.GUidManager;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.work.CoreApplication;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.basead.n.m;
import com.thinkup.core.api.TUCountryCode;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import p219o0o0o0o0.O0O0oO0O0o;
import p228o0oOo0oO.AbstractC6434oOooooOooo;

/* renamed from: Oo0ǫOo0oࢨ̨.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public static String f3388O000oO000o = null;

    /* renamed from: O00ooťO00ooӂť */
    public static String f3389O00ooO00oo = null;

    /* renamed from: oOOooşoOOooವş */
    public static int f3390oOOoooOOoo = -1;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static String f3391oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public static String f3392oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public static String f3393oOooooOooo;

    /* renamed from: Oo0ǫOo0oࢨ̨.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public enum EnumC0034oOooOoOooO {
        TYPE_UNKNOWN("unknown"),
        TYPE_WIFI("wifi"),
        TYPE_2G("2g"),
        TYPE_3G("3g"),
        TYPE_4G("4g");

        private String str;

        EnumC0034oOooOoOooO(String str) {
            this.str = str;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public String m2802oOooooOooo() {
            return this.str;
        }
    }

    /* renamed from: Oo0ǫOo0oࢨ̨.oOooOęoOooOၑę$oOoooĚoOoooюĚ */
    public enum oOooooOooo {
        TYPE_UNKNOWN("", null),
        TYPE_MOBILE("mobile", new String[]{"46000", "46002", "46004", "46007"}),
        TYPE_TELECOM("telecom", new String[]{"46003", "46005", "46011"}),
        TYPE_CUGSM("unicom", new String[]{"46001", "46006", "46009"});

        private String mName;
        private String[] mOperatorIds;

        oOooooOooo(String str, String[] strArr) {
            this.mName = str;
            this.mOperatorIds = strArr;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean m2804oOoOoOoO(String str) {
            String[] strArr;
            if (!TextUtils.isEmpty(str) && (strArr = this.mOperatorIds) != null && strArr.length != 0) {
                int i = 0;
                while (true) {
                    String[] strArr2 = this.mOperatorIds;
                    if (i >= strArr2.length) {
                        break;
                    }
                    if (str.startsWith(strArr2[i])) {
                        return true;
                    }
                    i++;
                }
            }
            return false;
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public String m2805oOooooOooo() {
            return this.mName;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static String m2775O000oO000o(Context context) {
        if (!TextUtils.isEmpty(f3392oOooOoOooO)) {
            return f3392oOooOoOooO;
        }
        String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_android_id");
        f3392oOooOoOooO = strM12190O0Oo0O0Oo0;
        if (TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
            try {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                f3392oOooOoOooO = string;
                if (!TextUtils.isEmpty(string)) {
                    MmKvManager.m12196O0oOOO0oOO("key_android_id", f3392oOooOoOooO);
                }
            } catch (Exception unused) {
            }
        }
        return f3392oOooOoOooO;
    }

    /* renamed from: O00ooťO00ooӂť */
    public static String m2776O00ooO00oo(Context context) {
        return m2788O0oooO0ooo(context);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static String m2777O0O0oO0O0o(Context context) {
        if (TextUtils.isEmpty(f3389O00ooO00oo)) {
            f3389O00ooO00oo = O0O0oO0O0o.m17088oOOoooOOoo(context).getCountry();
        }
        if (TextUtils.equals(f3389O00ooO00oo, "PT")) {
            f3389O00ooO00oo = "BR";
        } else if (TextUtils.equals(f3389O00ooO00oo, TUCountryCode.INDIA)) {
            f3389O00ooO00oo = "ID";
        }
        return f3389O00ooO00oo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static String m2778O0OOoO0OOo(Context context) {
        String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_deviceCode");
        if (TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
            strM12190O0Oo0O0Oo0 = "";
            if (!TextUtils.isEmpty("")) {
                MmKvManager.m12196O0oOOO0oOO("key_deviceCode", "");
            }
        }
        return m2795Oo0OoOo0Oo(strM12190O0Oo0O0Oo0);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static String m2779O0Oo0O0Oo0(Context context) {
        return "" + context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static HashMap m2780O0OooO0Ooo(Context context) {
        HashMap map = new HashMap();
        map.put("os", "android");
        map.put("device", m2795Oo0OoOo0Oo(m2778O0OOoO0OOo(context)));
        map.put("id", m2795Oo0OoOo0Oo(m2775O000oO000o(context)));
        map.put("uuid", m2795Oo0OoOo0Oo(m2790OOOoOOOo(context)));
        map.put("uuid2", m2795Oo0OoOo0Oo(m2791OOo0OOo0(context)));
        map.put("ver", m2795Oo0OoOo0Oo("1.1.2.9.251112"));
        map.put("os-ver", m2795Oo0OoOo0Oo(Build.VERSION.RELEASE));
        map.put("mode", m2795Oo0OoOo0Oo(Build.MODEL));
        map.put("manu", m2795Oo0OoOo0Oo(Build.MANUFACTURER));
        map.put("os-code", "" + Build.VERSION.SDK_INT);
        map.put("brand", m2795Oo0OoOo0Oo(Build.BRAND));
        map.put("carrier", m2795Oo0OoOo0Oo(m2789O0ooO0oo(context)));
        map.put(SRStrategy.MEDIAINFO_KEY_WIDTH, Integer.toString(PhoneUtils.m12274O00ooO00oo(context)));
        map.put(CmcdData.STREAMING_FORMAT_HLS, Integer.toString(PhoneUtils.m12273O000oO000o(context)));
        map.put("channel", m2776O00ooO00oo(context));
        map.put("net", m2795Oo0OoOo0Oo(m2787O0oo0O0oo0(context).m2802oOooooOooo()));
        map.put("clock", Long.toString(ProcessTimeUtils.m12250oOooOoOooO()));
        map.put("imsi", m2783O0o0oO0o0o(context));
        map.put("mac", m2785O0oOOO0oOO(context));
        map.put("density", m2779O0Oo0O0Oo0(context));
        map.put("imei", m2782O0o0OO0o0O(context));
        map.put("cuid", AbstractC6434oOooooOooo.m17324O0o0OO0o0O());
        map.put(m.o.omn, "com.shortreel.reelact");
        map.put("tsz", m2792OOoOOOoO() ? "1" : "0");
        map.put("aaid", m2800oOooooOooo());
        map.put("adjustId", m2797oOOoooOOoo());
        map.put("language", m2784O0oO0O0oO0(context));
        map.put("sub", m2777O0O0oO0O0o(context));
        map.put("abi", m2798oOoOoOoO() + "");
        return map;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static String m2781O0o00O0o00() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static String m2782O0o0OO0o0O(Context context) {
        return "";
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static String m2783O0o0oO0o0o(Context context) {
        return m2795Oo0OoOo0Oo("");
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static String m2784O0oO0O0oO0(Context context) {
        if (TextUtils.isEmpty(f3388O000oO000o)) {
            f3388O000oO000o = O0O0oO0O0o.m17088oOOoooOOoo(context).getLanguage();
        }
        return f3388O000oO000o;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static String m2785O0oOOO0oOO(Context context) {
        return m2795Oo0OoOo0Oo("");
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static String m2786O0oOoO0oOo(Context context, String str) {
        try {
            Object obj = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
            if (!(obj instanceof Integer)) {
                return String.valueOf(obj);
            }
            return obj + "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static EnumC0034oOooOoOooO m2787O0oo0O0oo0(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return EnumC0034oOooOoOooO.TYPE_UNKNOWN;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return EnumC0034oOooOoOooO.TYPE_UNKNOWN;
        }
        if (activeNetworkInfo.getType() == 1) {
            return EnumC0034oOooOoOooO.TYPE_WIFI;
        }
        NetworkInfo.State state = activeNetworkInfo.getState();
        String subtypeName = activeNetworkInfo.getSubtypeName();
        if (state == null) {
            return EnumC0034oOooOoOooO.TYPE_UNKNOWN;
        }
        if (state != NetworkInfo.State.CONNECTED && state != NetworkInfo.State.CONNECTING) {
            return EnumC0034oOooOoOooO.TYPE_UNKNOWN;
        }
        if (!TextUtils.isEmpty(subtypeName) && subtypeName.toUpperCase().contains("LTE")) {
            return EnumC0034oOooOoOooO.TYPE_4G;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return EnumC0034oOooOoOooO.TYPE_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return EnumC0034oOooOoOooO.TYPE_3G;
            case 13:
                return EnumC0034oOooOoOooO.TYPE_4G;
            default:
                return ("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName)) ? EnumC0034oOooOoOooO.TYPE_3G : EnumC0034oOooOoOooO.TYPE_UNKNOWN;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static String m2788O0oooO0ooo(Context context) {
        return m2795Oo0OoOo0Oo(m2786O0oOoO0oOo(context, "APP_CHANNEL"));
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static String m2789O0ooO0oo(Context context) {
        String strM2783O0o0oO0o0o = m2783O0o0oO0o0o(context);
        if (TextUtils.isEmpty(strM2783O0o0oO0o0o)) {
            return "unknown";
        }
        for (oOooooOooo oooooooooo : oOooooOooo.values()) {
            if (oooooooooo != null && oooooooooo.m2804oOoOoOoO(strM2783O0o0oO0o0o)) {
                return oooooooooo.m2805oOooooOooo();
            }
        }
        return "unknown";
    }

    /* renamed from: OOOoźOOOoօź */
    public static String m2790OOOoOOOo(Context context) {
        String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_uuid");
        f3391oOoOoOoO = strM12190O0Oo0O0Oo0;
        if (TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
            String uUid = GUidManager.m12231oOoOoOoO().getUUid();
            f3391oOoOoOoO = uUid;
            MmKvManager.m12196O0oOOO0oOO("key_uuid", uUid);
        }
        return OOo0OOo0.m10720O000oO000o(f3391oOoOoOoO);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static String m2791OOo0OOo0(Context context) {
        String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_uuid2");
        f3393oOooooOooo = strM12190O0Oo0O0Oo0;
        if (OOo0OOo0.m10724oOooooOooo(strM12190O0Oo0O0Oo0)) {
            String uuid2 = GUidManager.m12231oOoOoOoO().getUuid2();
            f3393oOooooOooo = uuid2;
            MmKvManager.m12196O0oOOO0oOO("key_uuid2", uuid2);
        }
        return OOo0OOo0.m10720O000oO000o(f3393oOooooOooo);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static boolean m2792OOoOOOoO() {
        return Settings.Secure.getInt(CoreApplication.get().getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static void m2793Oo00oOo00o(Context context, String str) {
        MmKvManager.m12196O0oOOO0oOO("key_aaid", str);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static void m2794Oo0OOOo0OO(String str) {
        MmKvManager.m12196O0oOOO0oOO("key_adjustId", str);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static String m2795Oo0OoOo0Oo(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static void m2796Oo0o0Oo0o0(Context context) {
        f3388O000oO000o = O0O0oO0O0o.m17088oOOoooOOoo(context).getLanguage();
        f3389O00ooO00oo = O0O0oO0O0o.m17088oOOoooOOoo(context).getCountry();
    }

    /* renamed from: oOOooşoOOooವş */
    public static String m2797oOOoooOOoo() {
        return MmKvManager.m12190O0Oo0O0Oo0("key_adjustId");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m2798oOoOoOoO() {
        int i = f3390oOOoooOOoo;
        if (i != -1) {
            return i;
        }
        String[] strArr = Build.SUPPORTED_ABIS;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            if (strArr[i2].contains("64")) {
                f3390oOOoooOOoo = 64;
                break;
            }
            i2++;
        }
        if (f3390oOOoooOOoo == -1) {
            f3390oOOoooOOoo = 32;
        }
        return f3390oOOoooOOoo;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m2799oOooOoOooO(Context context) throws SocketException {
        NetworkCapabilities networkCapabilities;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                Iterator it = Collections.list(networkInterfaces).iterator();
                while (it.hasNext()) {
                    String lowerCase = ((NetworkInterface) it.next()).getName().toLowerCase();
                    if (lowerCase.contains(am.a) || lowerCase.contains("tap") || lowerCase.contains("vpn")) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null && networkCapabilities.hasTransport(4)) {
            return true;
        }
        String property = System.getProperty("http.proxyPort");
        String property2 = System.getProperty("http.proxyHost");
        if (property2 == null || property2.isEmpty() || property == null || property.isEmpty()) {
            return false;
        }
        try {
            return Integer.parseInt(property) > 0;
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static String m2800oOooooOooo() {
        return MmKvManager.m12190O0Oo0O0Oo0("key_aaid");
    }
}
