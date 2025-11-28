package sg.bigo.ads.common.m;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.vungle.ads.internal.model.Cookie;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes8.dex */
public final class b {
    private static String a = "";
    private static int b = 0;
    private static String c = "";
    private static String d = "";
    private static boolean e = true;
    private static SharedPreferences.OnSharedPreferenceChangeListener f = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: sg.bigo.ads.common.m.b.1
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSharedPreferenceChanged(android.content.SharedPreferences r5, java.lang.String r6) {
            /*
                r4 = this;
                boolean r0 = sg.bigo.ads.common.utils.q.a(r6)
                if (r0 == 0) goto L7
                goto L52
            L7:
                java.lang.String r0 = "Listener SharedPreferenceChanged, key: "
                java.lang.String r1 = java.lang.String.valueOf(r6)
                java.lang.String r0 = r0.concat(r1)
                r1 = 0
                r2 = 3
                java.lang.String r3 = "GdprManager"
                sg.bigo.ads.common.t.a.a(r1, r2, r3, r0)
                r6.getClass()
                int r0 = r6.hashCode()
                r3 = -1
                switch(r0) {
                    case -2004976699: goto L46;
                    case -464306296: goto L3b;
                    case 83641339: goto L30;
                    case 1218895378: goto L25;
                    default: goto L23;
                }
            L23:
                r1 = r3
                goto L4f
            L25:
                java.lang.String r0 = "IABTCF_TCString"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L2e
                goto L23
            L2e:
                r1 = r2
                goto L4f
            L30:
                java.lang.String r0 = "IABTCF_gdprApplies"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L39
                goto L23
            L39:
                r1 = 2
                goto L4f
            L3b:
                java.lang.String r0 = "IABTCF_PurposeLegitimateInterests"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L44
                goto L23
            L44:
                r1 = 1
                goto L4f
            L46:
                java.lang.String r0 = "IABTCF_PurposeConsents"
                boolean r6 = r6.equals(r0)
                if (r6 != 0) goto L4f
                goto L23
            L4f:
                switch(r1) {
                    case 0: goto L62;
                    case 1: goto L5e;
                    case 2: goto L5a;
                    case 3: goto L53;
                    default: goto L52;
                }
            L52:
                return
            L53:
                sg.bigo.ads.common.m.b.d(r5)
            L56:
                sg.bigo.ads.common.m.b.h()
                return
            L5a:
                sg.bigo.ads.common.m.b.b(r5)
                goto L56
            L5e:
                sg.bigo.ads.common.m.b.c(r5)
                goto L56
            L62:
                sg.bigo.ads.common.m.b.a(r5)
                goto L56
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.m.b.AnonymousClass1.onSharedPreferenceChanged(android.content.SharedPreferences, java.lang.String):void");
        }
    };
    private static Context g;

    public static void a(@NonNull Context context) {
        g = context;
        sg.bigo.ads.common.x.a.a(context.getPackageName(), f);
    }

    public static String b() {
        if (q.a((CharSequence) a) && a()) {
            a = sg.bigo.ads.common.x.a.e(g.getPackageName());
        }
        return a;
    }

    public static int c() {
        if (g == null || !sg.bigo.ads.common.x.b.a()) {
            return b;
        }
        b = e(g) ? sg.bigo.ads.common.x.a.g(g.getPackageName()) : -1;
        return b;
    }

    public static String d() {
        if (q.a((CharSequence) c) && a()) {
            c = sg.bigo.ads.common.x.a.h(g.getPackageName());
        }
        return c;
    }

    public static String e() {
        if (q.a((CharSequence) d) && a()) {
            d = sg.bigo.ads.common.x.a.f(g.getPackageName());
        }
        return d;
    }

    public static boolean f() {
        return e;
    }

    public static void g() {
        e = false;
    }

    public static /* synthetic */ boolean h() {
        e = true;
        return true;
    }

    public static void a(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            a = sharedPreferences.getString("IABTCF_PurposeConsents", "");
        } catch (Exception unused) {
            a = "";
        }
    }

    public static String b(Context context) {
        return (context == null || !sg.bigo.ads.common.x.b.a()) ? a : sg.bigo.ads.common.x.a.e(context.getPackageName());
    }

    public static int c(Context context) {
        return (context == null || !sg.bigo.ads.common.x.b.a()) ? b : sg.bigo.ads.common.x.a.g(context.getPackageName());
    }

    public static String d(Context context) {
        return (context == null || !sg.bigo.ads.common.x.b.a()) ? c : sg.bigo.ads.common.x.a.h(context.getPackageName());
    }

    public static boolean e(Context context) {
        if (context == null || !sg.bigo.ads.common.x.b.a()) {
            return false;
        }
        return sg.bigo.ads.common.x.a.a(context.getPackageName() + "_preferences", Cookie.IABTCF_GDPR_APPLIES);
    }

    public static boolean a() {
        return g != null;
    }

    public static void b(SharedPreferences sharedPreferences) {
        int iIntValue;
        if (sharedPreferences == null || sharedPreferences.getAll() == null) {
            return;
        }
        Object obj = sharedPreferences.getAll().get(Cookie.IABTCF_GDPR_APPLIES);
        if (obj instanceof Integer) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            if (!(obj instanceof String)) {
                return;
            }
            try {
                b = Integer.parseInt((String) obj);
                return;
            } catch (Exception unused) {
                iIntValue = 0;
            }
        }
        b = iIntValue;
    }

    public static void c(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            c = sharedPreferences.getString("IABTCF_PurposeLegitimateInterests", "");
        } catch (Exception unused) {
            c = "";
        }
    }

    public static void d(SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            return;
        }
        try {
            d = sharedPreferences.getString("IABTCF_TCString", "");
        } catch (Exception unused) {
            d = "";
        }
    }
}
