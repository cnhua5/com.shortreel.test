package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.camera.video.AudioStats;
import com.thinkup.expressad.foundation.o0.o0;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class oom extends on {
    static List<String> m = null;
    public static final String o = "SameTools";
    private static char[] n = {'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};
    private static char[] o0 = {'.', 'X'};
    private static int oo = 0;
    private static int om = 1;
    private static int on = 2;
    private static int m0 = 3;
    private static int mo = 0;
    private static int mm = 7;
    private static int mn = 14;
    private static int n0 = 19;
    private static int no = 16;
    private static int nm = 26;
    private static int nn = 1;

    /* renamed from: com.thinkup.expressad.foundation.m0.oom$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ String m;
        final /* synthetic */ Context o;

        public AnonymousClass1(Context context, String str) {
            context = context;
            str = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                com.thinkup.core.common.ooo.omo.o(context, str);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public static boolean m(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static <T extends String> boolean m0(T t) {
        return t != null && t.length() > 0;
    }

    public static int mm(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            PackageInfo currentWebViewPackage = Build.VERSION.SDK_INT >= 26 ? WebView.getCurrentWebViewPackage() : context.getPackageManager().getPackageInfo("com.google.android.webview", 1);
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
            if (oVarM == null) {
                com.thinkup.expressad.om.m.o();
                oVarM = com.thinkup.expressad.om.m.n();
            }
            if (currentWebViewPackage == null || TextUtils.isEmpty(currentWebViewPackage.versionName) || !currentWebViewPackage.versionName.equals("77.0.3865.92")) {
                return oVarM.mmo();
            }
            return 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean mn(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            boolean z = com.thinkup.expressad.m.o;
            return false;
        }
    }

    public static int mo(Context context) {
        if (context != null) {
            return 0;
        }
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", "android") != 0) {
                return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static float n(Context context) {
        if (context != null) {
            try {
                float f = context.getResources().getDisplayMetrics().density;
                if (f == 0.0f) {
                    return 2.5f;
                }
                return f;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 2.5f;
    }

    private static DisplayMetrics n0(Context context) {
        if (context == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (Throwable th) {
            th.printStackTrace();
            return context.getResources().getDisplayMetrics();
        }
    }

    public static int o(int i) {
        if ((i > 100 && i < 199) || i == 2) {
            return 1;
        }
        if ((i <= 200 || i >= 299) && i != 4) {
            return (i <= 500 || i >= 599) ? -1 : 5;
        }
        return 2;
    }

    public static int o0(Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException, NumberFormatException {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int om(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return n0(context).widthPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int on(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int oo(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return n0(context).heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int m0(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static <T extends String> boolean o(T t) {
        return t == null || t.length() == 0;
    }

    public static String n(String str) {
        try {
            if (omo.m(str)) {
                return URLEncoder.encode(str, com.thinkup.expressad.foundation.on.o.moo0);
            }
            return "";
        } catch (Throwable th) {
            th.getMessage();
            return "";
        }
    }

    private static boolean o(List list) {
        return list == null || list.isEmpty();
    }

    private static <T> boolean o(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    public static boolean om(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("isplayableec");
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter.equals("0");
                }
            }
            return false;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public static int on(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("dyview");
                if (TextUtils.isEmpty(queryParameter)) {
                    queryParameter = uri.getQueryParameter("view");
                }
                if (!TextUtils.isEmpty(queryParameter)) {
                    try {
                        return Integer.parseInt(queryParameter);
                    } catch (Exception unused) {
                    }
                }
            }
            return -1;
        } catch (Exception e) {
            e.getMessage();
            return -1;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:75:0x0049
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean oo(java.lang.String r4) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L4f
            if (r4 == 0) goto L4b
            java.lang.String r0 = "dyview"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L4f
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L4f
            if (r2 == 0) goto L24
            java.lang.String r0 = "view"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L4f
            goto L24
        L21:
            r4 = move-exception
            r0 = r1
            goto L4c
        L24:
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L21 java.lang.Throwable -> L4f
            r3 = 1
            if (r2 != 0) goto L37
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L30 java.lang.Throwable -> L4f
            goto L31
        L30:
            r0 = -1
        L31:
            int r0 = r0 % 2
            if (r0 != 0) goto L37
            r0 = r3
            goto L38
        L37:
            r0 = r1
        L38:
            java.lang.String r2 = "natmp"
            java.lang.String r4 = r4.getQueryParameter(r2)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L49
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L49
            if (r4 != 0) goto L45
            goto L46
        L45:
            r3 = r0
        L46:
            return r3
        L47:
            r4 = move-exception
            goto L4c
        L49:
            r1 = r0
            goto L4f
        L4b:
            return r1
        L4c:
            r4.getMessage()     // Catch: java.lang.Throwable -> L49
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.oom.oo(java.lang.String):boolean");
    }

    public static int m(Context context, float f) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return (int) ((f * resources.getDisplayMetrics().density) + 0.5f);
    }

    public static int o(Context context, float f) {
        float f2 = 2.5f;
        if (context != null) {
            try {
                float f3 = context.getResources().getDisplayMetrics().density;
                if (f3 != 0.0f) {
                    f2 = f3;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return (int) ((f / f2) + 0.5f);
    }

    private static boolean mo(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("wx_miniprogram");
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (queryParameter.equals("1")) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return false;
    }

    public static double m(String str) {
        try {
            return !TextUtils.isEmpty(str) ? Double.parseDouble(str) : AudioStats.AUDIO_AMPLITUDE_NONE;
        } catch (Exception e) {
            e.printStackTrace();
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
    }

    public static int o() {
        int i = nn;
        nn = i + 1;
        return i;
    }

    public static boolean o0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("nativecananim");
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter.equals("1");
                }
            }
            return false;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public static boolean o(String str, Context context) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    private static int mm(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("reqwxurl");
                if (TextUtils.isEmpty(queryParameter)) {
                    return 0;
                }
                return Integer.parseInt(queryParameter);
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return 0;
    }

    public static boolean m() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static boolean o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var != null) {
            try {
                return o0Var.mmo() == 1;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized int m(android.content.Context r2, java.lang.String r3) {
        /*
            java.lang.Class<com.thinkup.expressad.foundation.m0.oom> r0 = com.thinkup.expressad.foundation.m0.oom.class
            monitor-enter(r0)
            if (r2 == 0) goto L19
            boolean r1 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L19
            java.lang.Object r2 = m(r3, r2)     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L17
            if (r2 == 0) goto L13
            r2 = 1
            goto L26
        L13:
            r2 = 0
            goto L26
        L15:
            r2 = move-exception
            goto L28
        L17:
            r2 = 3
            goto L26
        L19:
            if (r2 != 0) goto L1d
            r2 = 5
            goto L26
        L1d:
            boolean r2 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L15
            if (r2 == 0) goto L25
            r2 = 2
            goto L26
        L25:
            r2 = 4
        L26:
            monitor-exit(r0)
            return r2
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.oom.m(android.content.Context, java.lang.String):int");
    }

    public static int o(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Integer.parseInt((String) obj);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return 0;
    }

    private static Object m(String str, Context context) {
        try {
            return Class.forName(String.valueOf(m(oo))).getMethod(String.valueOf(m(on)), String.class, Integer.TYPE).invoke(Class.forName(String.valueOf(m(om))).getMethod(String.valueOf(m(m0)), null).invoke(context, null), str, 8192);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static double o(Double d) {
        try {
            String str = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(d);
            return omo.m(str) ? Double.parseDouble(str) : AudioStats.AUDIO_AMPLITUDE_NONE;
        } catch (Exception e) {
            e.printStackTrace();
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
    }

    private static final char[] m(int i) {
        StringBuilder sb;
        if (i == 0) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(ooo.m, mm)));
            sb.append(o0[mo]);
            sb.append(String.valueOf(Arrays.copyOfRange(ooo.m, mm, mn)));
            sb.append(o0[mo]);
            sb.append(String.valueOf(Arrays.copyOfRange(ooo.m, mn, no)));
            sb.append(o0[mo]);
            sb.append(String.valueOf(oo0.n));
        } else if (i == 1) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(ooo.m, mm)));
            sb.append(o0[mo]);
            sb.append(String.valueOf(Arrays.copyOfRange(ooo.m, mm, mn)));
            sb.append(o0[mo]);
            sb.append(String.valueOf(Arrays.copyOfRange(ooo.m, n0, nm)));
        } else if (i == 2) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(ooo.m, no, n0)));
            sb.append(String.valueOf(n));
        } else if (i != 3) {
            sb = null;
        } else {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(ooo.m, no, n0)));
            sb.append(String.valueOf(oo0.n));
        }
        return sb.toString().toCharArray();
    }

    public static void o(View view) {
        if (view == null) {
            return;
        }
        try {
            view.setSystemUiVisibility(4102);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static List<String> o(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strOptString = jSONArray.optString(i);
                        if (omo.m(strOptString)) {
                            arrayList.add(strOptString);
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    public static int m(String str, String str2) {
        return o(str, str2, 0);
    }

    public static String m(String str, String str2, String str3) throws JSONException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject("device");
                if (jSONObject2 != null) {
                    if (jSONObject2.has(str2)) {
                        if (str3.equals("0")) {
                            jSONObject2.remove(str2);
                        } else {
                            jSONObject2.put(str2, str3);
                        }
                    } else if (!str3.equals("0")) {
                        jSONObject2.put(str2, str3);
                    }
                    return jSONObject.toString();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return str;
    }

    public static synchronized boolean o(Context context, String str) {
        boolean z;
        z = false;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (m(str, context) != null) {
                        z = true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return z;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:46:0x0025
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    private static synchronized java.lang.String o(java.lang.String r2, android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.Class<com.thinkup.expressad.foundation.m0.oom> r0 = com.thinkup.expressad.foundation.m0.oom.class
            monitor-enter(r0)
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            java.util.Set r2 = r2.getQueryParameterNames()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            if (r2 == 0) goto L1d
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            if (r2 <= 0) goto L1d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            java.lang.String r1 = "&rtins_type="
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            goto L2c
        L1b:
            r2 = move-exception
            goto L46
        L1d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            java.lang.String r1 = "?rtins_type="
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            goto L2c
        L25:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "&rtins_type="
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1b
        L2c:
            java.lang.Object r3 = m(r4, r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L3c
            if (r3 == 0) goto L37
            r3 = 1
            r2.append(r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L3c
            goto L40
        L37:
            r3 = 2
            r2.append(r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L3c
            goto L40
        L3c:
            r3 = 0
            r2.append(r3)     // Catch: java.lang.Throwable -> L1b
        L40:
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            return r2
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.oom.o(java.lang.String, android.content.Context, java.lang.String):java.lang.String");
    }

    private static String m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        o0.o oVarOon;
        String strM0 = "";
        if (o0Var != null) {
            try {
                strM0 = o0Var.m0();
            } catch (Exception e) {
                e.getMessage();
                return strM0;
            }
        }
        if (TextUtils.isEmpty(strM0) && o0Var != null && (oVarOon = o0Var.oon()) != null) {
            strM0 = oVarOon.m();
        }
        if (TextUtils.isEmpty(strM0)) {
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
            if (oVarM != null) {
                return oVarM.mo0();
            }
        }
        return strM0;
    }

    public static synchronized String o(Context context, String str, String str2) {
        StringBuilder sb;
        sb = new StringBuilder(str2);
        try {
            sb.append(o(str2, context, str));
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public static boolean o(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                try {
                    Uri uri = Uri.parse(str2);
                    if (uri != null) {
                        if (!TextUtils.isEmpty(uri.getQueryParameter(str))) {
                            return true;
                        }
                    }
                    return false;
                } catch (Exception e) {
                    e.getMessage();
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static boolean m(List list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    private static <T> boolean m(T[] tArr) {
        return (tArr == null || tArr.length == 0) ? false : true;
    }

    public static int o(String str, String str2, int i) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    String queryParameter = uri.getQueryParameter(str2);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        return (int) Math.round(Double.valueOf(String.valueOf(queryParameter)).doubleValue());
                    }
                }
            } catch (Exception e) {
                e.getMessage();
                return i;
            }
        }
        return i;
    }

    public static String o(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                HashMap map = new HashMap();
                map.put(str2, str3);
                return o(str, map);
            }
            return str;
        } catch (Exception e) {
            e.getMessage();
            return str;
        }
    }

    private static String o(String str, Map<String, String> map) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            StringBuilder sb = new StringBuilder(str);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    String value = entry.getValue();
                    if (str.contains(entry.getKey())) {
                        if (value.equals("0")) {
                            sb = new StringBuilder(str.replaceAll("(" + entry.getKey() + "[^&]*)", ""));
                        } else {
                            sb = new StringBuilder(str.replaceAll("(" + entry.getKey() + "[^&]*)", entry.getKey() + entry.getValue()));
                        }
                    } else if (!value.equals("0")) {
                        sb.append(entry.getKey() + entry.getValue());
                    }
                }
            }
            return sb.toString();
        } catch (Exception e) {
            e.getMessage();
            return str;
        }
    }

    public static final void o(ImageView imageView, com.thinkup.expressad.foundation.o0.o0 o0Var, Context context, boolean z) {
        if (imageView == null || o0Var == null) {
            return;
        }
        boolean z2 = o0Var.o() == 0;
        if (!z && z2) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e) {
                e.getMessage();
                return;
            }
        }
        String strM = m(o0Var);
        if (TextUtils.isEmpty(strM)) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e2) {
                e2.getMessage();
                return;
            }
        }
        try {
            imageView.setVisibility(0);
        } catch (Exception e3) {
            e3.getMessage();
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.foundation.m0.oom.1
            final /* synthetic */ String m;
            final /* synthetic */ Context o;

            public AnonymousClass1(Context context2, String strM2) {
                context = context2;
                str = strM2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    com.thinkup.core.common.ooo.omo.o(context, str);
                } catch (Exception e4) {
                    e4.getMessage();
                }
            }
        });
    }
}
