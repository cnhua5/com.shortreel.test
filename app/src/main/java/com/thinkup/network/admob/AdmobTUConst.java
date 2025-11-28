package com.thinkup.network.admob;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.core.common.on.oon;
import java.util.Map;

/* loaded from: classes7.dex */
public class AdmobTUConst {
    public static final int ADAPTIVE_ANCHORED = 0;
    public static final int ADAPTIVE_INLINE = 1;
    public static final String ADAPTIVE_ORIENTATION = "adaptive_orientation";
    public static final String ADAPTIVE_TYPE = "adaptive_type";
    public static final String ADAPTIVE_WIDTH = "adaptive_width";
    public static final String ADMOB_IS_COLLAPSIBLE = "admob_is_collapsible";
    public static final String CONTENT_KEYWORDS = "admob_keywords";
    public static final String CONTENT_URLS = "admob_content_urls";
    public static final long IMPRESSION_DEALY = 500;
    public static final int NETWORK_FIRM_ID = 2;
    public static final int ORIENTATION_CURRENT = 0;
    public static final int ORIENTATION_LANDSCAPE = 2;
    public static final int ORIENTATION_PORTRAIT = 1;
    public static String TAG = "AdmobTUConst";
    private static boolean m = false;
    private static String o;

    public static class DEBUGGER_CONFIG {
        public static final int Admob_INTERSTITIAL_IMAGE = 1;
        public static final int Admob_INTERSTITIAL_VIDEO = 2;
        public static final int Admob_NATIVE_IMAGE = 1;
        public static final int Admob_NATIVE_VIDEO = 2;
        public static final int Admob_NETWORK = 2;
    }

    public static class ORIENTATION {
        public static final int LANDSCAPE = 2;
        public static final int PORTRAIT = 1;
    }

    public static class REWARD_EXTRA {
        public static final String REWARD_EXTRA_KEY_REWARD_AMOUNT = "admob_reward_amount";
        public static final String REWARD_EXTRA_KEY_REWARD_TYPE = "admob_reward_type";
    }

    public static String getNetworkVersion() {
        String str = o;
        if (str != null) {
            return str;
        }
        try {
            String string = MobileAds.getVersion().toString();
            o = string;
            return string;
        } catch (Throwable unused) {
            o = "";
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:3:0x0007, B:6:0x0013, B:8:0x0019, B:10:0x0023, B:11:0x0029, B:14:0x0033, B:17:0x004c, B:39:0x00d4, B:41:0x00de, B:18:0x006a, B:19:0x006f, B:20:0x0073, B:38:0x00d2, B:22:0x0077, B:24:0x007f, B:25:0x0082, B:27:0x008a, B:28:0x008d, B:29:0x0094, B:31:0x009c, B:32:0x009f, B:34:0x00a5, B:35:0x00a8, B:37:0x00b0), top: B:46:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2 A[Catch: all -> 0x00e1, TryCatch #0 {all -> 0x00e1, blocks: (B:3:0x0007, B:6:0x0013, B:8:0x0019, B:10:0x0023, B:11:0x0029, B:14:0x0033, B:17:0x004c, B:39:0x00d4, B:41:0x00de, B:18:0x006a, B:19:0x006f, B:20:0x0073, B:38:0x00d2, B:22:0x0077, B:24:0x007f, B:25:0x0082, B:27:0x008a, B:28:0x008d, B:29:0x0094, B:31:0x009c, B:32:0x009f, B:34:0x00a5, B:35:0x00a8, B:37:0x00b0), top: B:46:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.ads.AdSize o(android.content.Context r5, java.util.Map<java.lang.String, java.lang.Object> r6, java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.admob.AdmobTUConst.o(android.content.Context, java.util.Map, java.util.Map):com.google.android.gms.ads.AdSize");
    }

    public static void setDisableAutoUseAdaptiveBanner(boolean z) {
        Log.e(TAG, "setDisableAutoUseAdaptiveBanner: ".concat(String.valueOf(z)));
        m = z;
    }

    private static AdSize o(Context context, Map<String, Object> map, int i) {
        int intFromMap = TUInitMediation.getIntFromMap(map, ADAPTIVE_TYPE, 0);
        int intFromMap2 = TUInitMediation.getIntFromMap(map, ADAPTIVE_ORIENTATION, 0);
        int iO = o(context, i);
        if (intFromMap2 == 1) {
            if (intFromMap == 1) {
                return AdSize.getPortraitInlineAdaptiveBannerAdSize(context, iO);
            }
            return AdSize.getPortraitAnchoredAdaptiveBannerAdSize(context, iO);
        }
        if (intFromMap2 != 2) {
            if (intFromMap == 1) {
                return AdSize.getCurrentOrientationInlineAdaptiveBannerAdSize(context, iO);
            }
            return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, iO);
        }
        if (intFromMap == 1) {
            return AdSize.getLandscapeInlineAdaptiveBannerAdSize(context, iO);
        }
        return AdSize.getLandscapeAnchoredAdaptiveBannerAdSize(context, iO);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    private static AdSize o(Context context, String str) {
        switch (str.hashCode()) {
            case -1306012042:
                if (str.equals(sg.bigo.ads.api.AdSize.ADAPTIVE)) {
                    return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, o(context, Math.min(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels)));
                }
                break;
            case -559799608:
                if (str.equals(oon.n)) {
                    return AdSize.MEDIUM_RECTANGLE;
                }
                break;
            case -502542422:
                if (str.equals("320x100")) {
                    return AdSize.LARGE_BANNER;
                }
                break;
            case 1507809730:
                str.equals(oon.o);
                break;
            case 1540371324:
                if (str.equals("468x60")) {
                    return AdSize.FULL_BANNER;
                }
                break;
            case 1622564786:
                if (str.equals(oon.o0)) {
                    return AdSize.LEADERBOARD;
                }
                break;
        }
        return AdSize.BANNER;
    }

    private static int o(Context context, float f) {
        float f2 = context.getResources().getDisplayMetrics().density;
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        return (int) ((f / f2) + 0.5f);
    }

    private static int o(Context context) {
        return (int) ((context.getResources().getDisplayMetrics().density * 300.0f) + 0.5f);
    }
}
