package com.thinkup.core.common.mo;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ss.ttm.player.MediaPlayer;
import com.thinkup.core.api.NetTrafficeCallback;
import com.thinkup.core.api.TUGDPRAuthCallback;
import com.thinkup.core.api.TUGDPRConsentDismissListener;
import com.thinkup.core.api.TUSDK;
import com.thinkup.core.common.mo.o0;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    private static volatile n mm = null;
    private static final String mo = "tpn_thinkup_ump";
    private Map<Integer, m> mn;
    private Map<Integer, m> n0;
    private List<Integer> o0o;
    final int o = -1;
    final int m = 100;
    final int n = 101;
    final int o0 = 102;
    final int oo = 103;
    final int om = 104;
    final int on = 105;
    final int m0 = 106;
    private String nm = "";
    private String nn = "";
    private String o00 = "";
    private boolean no = false;

    /* renamed from: com.thinkup.core.common.mo.n$2 */
    public class AnonymousClass2 implements NetTrafficeCallback {
        final /* synthetic */ Context m;
        final /* synthetic */ TUGDPRConsentDismissListener o;

        /* renamed from: com.thinkup.core.common.mo.n$2$1 */
        public class AnonymousClass1 implements TUGDPRAuthCallback {
            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.api.TUGDPRAuthCallback
            public final void onAuthResult(int i) {
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                n.this.o(tUGDPRConsentDismissListener, "", 100);
            }

            @Override // com.thinkup.core.api.TUGDPRAuthCallback
            public final void onPageLoadFail() {
                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                n.this.o(tUGDPRConsentDismissListener, "showUploadDataNotifyDialog onPageLoadFail", -1);
            }
        }

        public AnonymousClass2(TUGDPRConsentDismissListener tUGDPRConsentDismissListener, Context context) {
            tUGDPRConsentDismissListener = tUGDPRConsentDismissListener;
            context = context;
        }

        @Override // com.thinkup.core.api.NetTrafficeCallback
        public final void onErrorCallback(String str) {
            n.this.o(tUGDPRConsentDismissListener, str, -1);
        }

        @Override // com.thinkup.core.api.NetTrafficeCallback
        public final void onResultCallback(boolean z) {
            if (z) {
                oom.o(context).o(context, new TUGDPRAuthCallback() { // from class: com.thinkup.core.common.mo.n.2.1
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.core.api.TUGDPRAuthCallback
                    public final void onAuthResult(int i) {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        n.this.o(tUGDPRConsentDismissListener, "", 100);
                    }

                    @Override // com.thinkup.core.api.TUGDPRAuthCallback
                    public final void onPageLoadFail() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        n.this.o(tUGDPRConsentDismissListener, "showUploadDataNotifyDialog onPageLoadFail", -1);
                    }
                });
            } else {
                n.this.o(tUGDPRConsentDismissListener, "", 102);
            }
        }
    }

    /* renamed from: com.thinkup.core.common.mo.n$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ int n;
        final /* synthetic */ TUGDPRConsentDismissListener o;

        public AnonymousClass3(TUGDPRConsentDismissListener tUGDPRConsentDismissListener, String str, int i) {
            tUGDPRConsentDismissListener = tUGDPRConsentDismissListener;
            str = str;
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (tUGDPRConsentDismissListener == null || n.this.o0o.contains(Integer.valueOf(tUGDPRConsentDismissListener.hashCode()))) {
                return;
            }
            n.this.o0o.add(Integer.valueOf(tUGDPRConsentDismissListener.hashCode()));
            tUGDPRConsentDismissListener.onDismiss(new TUGDPRConsentDismissListener.ConsentDismissInfo(str, i));
        }
    }

    private n() {
        HashMap map = new HashMap();
        this.mn = map;
        map.put(2, new m(2, 755, 1));
        this.mn.put(33, new m(33, 755, 1));
        this.mn.put(6, new m(6, 867, 1));
        this.mn.put(3, new m(3, 333, 1));
        this.mn.put(37, new m(37, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC, 1));
        this.mn.put(13, new m(13, 667, 1));
        this.mn.put(36, new m(36, 31, 1));
        this.mn.put(58, new m(58, 512, 1));
        this.mn.put(75, new m(75, 793, 1));
        this.mn.put(1, new m(1, 89, 2));
        this.mn.put(12, new m(12, 3234, 2));
        this.mn.put(5, new m(5, 1301, 2));
        this.mn.put(9, new m(9, 2898, 2));
        this.mn.put(11, new m(11, 2878, 2));
        this.mn.put(23, new m(23, 1782, 2));
        this.mn.put(59, new m(59, 16831, 2));
        this.mn.put(45, new m(45, 3183, 2));
        this.mn.put(14, new m(14, 2710, 2));
        this.mn.put(10, new m(10, 1985, 2));
        this.mn.put(25, new m(25, 2312, 2));
        this.n0 = new HashMap();
        this.o0o = new ArrayList();
    }

    public final String n() {
        return this.nm;
    }

    public static void n(Context context) {
        String strO = o.o(context).o();
        if (TextUtils.isEmpty(strO) || strO.contains("1")) {
            oom.o(context).o(0);
        } else {
            oom.o(context).o(1);
        }
    }

    public final synchronized boolean m() {
        return this.no;
    }

    /* renamed from: com.thinkup.core.common.mo.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ boolean m;
        final /* synthetic */ Activity n;
        final /* synthetic */ Context o;
        final /* synthetic */ TUGDPRConsentDismissListener o0;

        /* renamed from: com.thinkup.core.common.mo.n$1$1 */
        public class C05311 implements o0.o {
            public C05311() {
            }

            @Override // com.thinkup.core.common.mo.o0.o
            public final void o(boolean z) {
                n.m("(UMP Update)UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
            }

            @Override // com.thinkup.core.common.mo.o0.o
            public final void o(String str) {
                n.m("(UMP Update)UMP onConsentFail:".concat(String.valueOf(str)));
            }
        }

        public AnonymousClass1(Context context, boolean z, Activity activity, TUGDPRConsentDismissListener tUGDPRConsentDismissListener) {
            context = context;
            z = z;
            activity = activity;
            tUGDPRConsentDismissListener = tUGDPRConsentDismissListener;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!TextUtils.isEmpty(o.o(context).m())) {
                if (z) {
                    o0.o(context).o(activity, new o0.o() { // from class: com.thinkup.core.common.mo.n.1.1
                        public C05311() {
                        }

                        @Override // com.thinkup.core.common.mo.o0.o
                        public final void o(boolean z) {
                            n.m("(UMP Update)UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
                        }

                        @Override // com.thinkup.core.common.mo.o0.o
                        public final void o(String str) {
                            n.m("(UMP Update)UMP onConsentFail:".concat(String.valueOf(str)));
                        }
                    });
                }
                n.this.o(tUGDPRConsentDismissListener, "", 101);
            } else {
                if (!z) {
                    n.this.o(context, tUGDPRConsentDismissListener);
                    return;
                }
                o0.o(context).o(activity, new o0.o() { // from class: com.thinkup.core.common.mo.n.1.2
                    public AnonymousClass2() {
                    }

                    @Override // com.thinkup.core.common.mo.o0.o
                    public final void o(boolean z) {
                        if (o0n.m().m00()) {
                            n.m("UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
                        }
                        if (z) {
                            n.n(context);
                        }
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        n.this.o(tUGDPRConsentDismissListener, "", z ? 105 : 103);
                    }

                    @Override // com.thinkup.core.common.mo.o0.o
                    public final void o(String str) {
                        if (o0n.m().m00()) {
                            n.m("UMP onConsentFail:".concat(String.valueOf(str)));
                        }
                        if (o0.o(context).o()) {
                            n.m("UMP canRequestAd:true after onConsentFail");
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            n.this.o(tUGDPRConsentDismissListener, "", 106);
                        } else {
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            n.this.o(context, tUGDPRConsentDismissListener);
                        }
                    }
                });
                if (o0.o(context).o()) {
                    n.m("UMP canRequestAd:true");
                    n.this.o(tUGDPRConsentDismissListener, "", 104);
                }
            }
        }

        /* renamed from: com.thinkup.core.common.mo.n$1$2 */
        public class AnonymousClass2 implements o0.o {
            public AnonymousClass2() {
            }

            @Override // com.thinkup.core.common.mo.o0.o
            public final void o(boolean z) {
                if (o0n.m().m00()) {
                    n.m("UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
                }
                if (z) {
                    n.n(context);
                }
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                n.this.o(tUGDPRConsentDismissListener, "", z ? 105 : 103);
            }

            @Override // com.thinkup.core.common.mo.o0.o
            public final void o(String str) {
                if (o0n.m().m00()) {
                    n.m("UMP onConsentFail:".concat(String.valueOf(str)));
                }
                if (o0.o(context).o()) {
                    n.m("UMP canRequestAd:true after onConsentFail");
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    n.this.o(tUGDPRConsentDismissListener, "", 106);
                } else {
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    n.this.o(context, tUGDPRConsentDismissListener);
                }
            }
        }
    }

    public static void m(String str) {
        if (TUSDK.isNetworkLogDebug()) {
            Log.d(mo, str);
        }
    }

    public static n o() {
        if (mm == null) {
            synchronized (n.class) {
                try {
                    if (mm == null) {
                        mm = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mm;
    }

    public final void o(Activity activity, TUGDPRConsentDismissListener tUGDPRConsentDismissListener) {
        boolean z;
        o0n.m();
        if (activity == null) {
            if (o0n.m().m00()) {
                m("showGDPRConsentDialog fail:activity is null!");
            }
            o(tUGDPRConsentDismissListener, "activity is null!", -1);
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        try {
            o0.o(applicationContext);
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        boolean z2 = z;
        if (o0n.m().m00()) {
            m("Has UMP SDK:".concat(String.valueOf(z2)));
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.mo.n.1
            final /* synthetic */ boolean m;
            final /* synthetic */ Activity n;
            final /* synthetic */ Context o;
            final /* synthetic */ TUGDPRConsentDismissListener o0;

            /* renamed from: com.thinkup.core.common.mo.n$1$1 */
            public class C05311 implements o0.o {
                public C05311() {
                }

                @Override // com.thinkup.core.common.mo.o0.o
                public final void o(boolean z) {
                    n.m("(UMP Update)UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z)));
                }

                @Override // com.thinkup.core.common.mo.o0.o
                public final void o(String str) {
                    n.m("(UMP Update)UMP onConsentFail:".concat(String.valueOf(str)));
                }
            }

            public AnonymousClass1(Context applicationContext2, boolean z22, Activity activity2, TUGDPRConsentDismissListener tUGDPRConsentDismissListener2) {
                context = applicationContext2;
                z = z22;
                activity = activity2;
                tUGDPRConsentDismissListener = tUGDPRConsentDismissListener2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (!TextUtils.isEmpty(o.o(context).m())) {
                    if (z) {
                        o0.o(context).o(activity, new o0.o() { // from class: com.thinkup.core.common.mo.n.1.1
                            public C05311() {
                            }

                            @Override // com.thinkup.core.common.mo.o0.o
                            public final void o(boolean z3) {
                                n.m("(UMP Update)UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z3)));
                            }

                            @Override // com.thinkup.core.common.mo.o0.o
                            public final void o(String str) {
                                n.m("(UMP Update)UMP onConsentFail:".concat(String.valueOf(str)));
                            }
                        });
                    }
                    n.this.o(tUGDPRConsentDismissListener, "", 101);
                } else {
                    if (!z) {
                        n.this.o(context, tUGDPRConsentDismissListener);
                        return;
                    }
                    o0.o(context).o(activity, new o0.o() { // from class: com.thinkup.core.common.mo.n.1.2
                        public AnonymousClass2() {
                        }

                        @Override // com.thinkup.core.common.mo.o0.o
                        public final void o(boolean z3) {
                            if (o0n.m().m00()) {
                                n.m("UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z3)));
                            }
                            if (z3) {
                                n.n(context);
                            }
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            n.this.o(tUGDPRConsentDismissListener, "", z3 ? 105 : 103);
                        }

                        @Override // com.thinkup.core.common.mo.o0.o
                        public final void o(String str) {
                            if (o0n.m().m00()) {
                                n.m("UMP onConsentFail:".concat(String.valueOf(str)));
                            }
                            if (o0.o(context).o()) {
                                n.m("UMP canRequestAd:true after onConsentFail");
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                n.this.o(tUGDPRConsentDismissListener, "", 106);
                            } else {
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                n.this.o(context, tUGDPRConsentDismissListener);
                            }
                        }
                    });
                    if (o0.o(context).o()) {
                        n.m("UMP canRequestAd:true");
                        n.this.o(tUGDPRConsentDismissListener, "", 104);
                    }
                }
            }

            /* renamed from: com.thinkup.core.common.mo.n$1$2 */
            public class AnonymousClass2 implements o0.o {
                public AnonymousClass2() {
                }

                @Override // com.thinkup.core.common.mo.o0.o
                public final void o(boolean z3) {
                    if (o0n.m().m00()) {
                        n.m("UMP onConsentSuccess isRealTimeDialogDismiss:".concat(String.valueOf(z3)));
                    }
                    if (z3) {
                        n.n(context);
                    }
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    n.this.o(tUGDPRConsentDismissListener, "", z3 ? 105 : 103);
                }

                @Override // com.thinkup.core.common.mo.o0.o
                public final void o(String str) {
                    if (o0n.m().m00()) {
                        n.m("UMP onConsentFail:".concat(String.valueOf(str)));
                    }
                    if (o0.o(context).o()) {
                        n.m("UMP canRequestAd:true after onConsentFail");
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        n.this.o(tUGDPRConsentDismissListener, "", 106);
                    } else {
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        n.this.o(context, tUGDPRConsentDismissListener);
                    }
                }
            }
        }, 2);
    }

    public final void o(Context context, TUGDPRConsentDismissListener tUGDPRConsentDismissListener) {
        if (oom.o(context).o() != 2) {
            o(tUGDPRConsentDismissListener, "", 101);
        } else {
            TUSDK.checkIsEuTraffic(context, new NetTrafficeCallback() { // from class: com.thinkup.core.common.mo.n.2
                final /* synthetic */ Context m;
                final /* synthetic */ TUGDPRConsentDismissListener o;

                /* renamed from: com.thinkup.core.common.mo.n$2$1 */
                public class AnonymousClass1 implements TUGDPRAuthCallback {
                    public AnonymousClass1() {
                    }

                    @Override // com.thinkup.core.api.TUGDPRAuthCallback
                    public final void onAuthResult(int i) {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        n.this.o(tUGDPRConsentDismissListener, "", 100);
                    }

                    @Override // com.thinkup.core.api.TUGDPRAuthCallback
                    public final void onPageLoadFail() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        n.this.o(tUGDPRConsentDismissListener, "showUploadDataNotifyDialog onPageLoadFail", -1);
                    }
                }

                public AnonymousClass2(TUGDPRConsentDismissListener tUGDPRConsentDismissListener2, Context context2) {
                    tUGDPRConsentDismissListener = tUGDPRConsentDismissListener2;
                    context = context2;
                }

                @Override // com.thinkup.core.api.NetTrafficeCallback
                public final void onErrorCallback(String str) {
                    n.this.o(tUGDPRConsentDismissListener, str, -1);
                }

                @Override // com.thinkup.core.api.NetTrafficeCallback
                public final void onResultCallback(boolean z) {
                    if (z) {
                        oom.o(context).o(context, new TUGDPRAuthCallback() { // from class: com.thinkup.core.common.mo.n.2.1
                            public AnonymousClass1() {
                            }

                            @Override // com.thinkup.core.api.TUGDPRAuthCallback
                            public final void onAuthResult(int i) {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                n.this.o(tUGDPRConsentDismissListener, "", 100);
                            }

                            @Override // com.thinkup.core.api.TUGDPRAuthCallback
                            public final void onPageLoadFail() {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                n.this.o(tUGDPRConsentDismissListener, "showUploadDataNotifyDialog onPageLoadFail", -1);
                            }
                        });
                    } else {
                        n.this.o(tUGDPRConsentDismissListener, "", 102);
                    }
                }
            });
        }
    }

    public void o(TUGDPRConsentDismissListener tUGDPRConsentDismissListener, String str, int i) {
        o0n.m().m(new Runnable() { // from class: com.thinkup.core.common.mo.n.3
            final /* synthetic */ String m;
            final /* synthetic */ int n;
            final /* synthetic */ TUGDPRConsentDismissListener o;

            public AnonymousClass3(TUGDPRConsentDismissListener tUGDPRConsentDismissListener2, String str2, int i2) {
                tUGDPRConsentDismissListener = tUGDPRConsentDismissListener2;
                str = str2;
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (tUGDPRConsentDismissListener == null || n.this.o0o.contains(Integer.valueOf(tUGDPRConsentDismissListener.hashCode()))) {
                    return;
                }
                n.this.o0o.add(Integer.valueOf(tUGDPRConsentDismissListener.hashCode()));
                tUGDPRConsentDismissListener.onDismiss(new TUGDPRConsentDismissListener.ConsentDismissInfo(str, i));
            }
        });
    }

    public final synchronized void o(Context context) {
        boolean zO;
        try {
            if (TextUtils.isEmpty(this.nm)) {
                this.nm = o.o(context).m();
                this.o00 = o.o(context).o0();
                this.nn = o.o(context).n();
            }
            m("IABTCF_TCString:" + this.nm);
            m("IABTCF_VendorConsents:" + this.o00);
            m("IABTCF_AddtlConsent:" + this.nn);
            if (TextUtils.isEmpty(this.nm)) {
                this.no = true;
                return;
            }
            this.no = false;
            this.n0.clear();
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.nn)) {
                try {
                    String[] strArrSplit = this.nn.split("~");
                    if (strArrSplit.length >= 2) {
                        for (String str : strArrSplit[1].split("\\.")) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            for (Map.Entry<Integer, m> entry : this.mn.entrySet()) {
                Integer key = entry.getKey();
                m value = entry.getValue();
                int iN = value.n();
                if (iN == 1) {
                    zO = o(this.o00, value.m());
                } else if (iN == 2) {
                    zO = arrayList.size() == 0 ? false : arrayList.contains(Integer.valueOf(value.m()));
                } else {
                    this.n0.put(key, value);
                    m("initNetworkConsentMap " + value.o() + ":" + value.o0());
                }
                value.o(zO);
                this.n0.put(key, value);
                m("initNetworkConsentMap " + value.o() + ":" + value.o0());
            }
            n(context);
            StringBuilder sb = new StringBuilder("initNetworkConsentMap others:");
            sb.append(oom.o(context).o() == 0);
            m(sb.toString());
            this.no = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean o(Context context, int i) {
        m mVar;
        if (this.n0.size() > 0 && (mVar = this.n0.get(Integer.valueOf(i))) != null) {
            return mVar.o0();
        }
        return oom.o(context).n();
    }

    private static boolean o(String str, int i) {
        if (!TextUtils.isEmpty(str) && i > 0) {
            try {
                if (str.length() >= i) {
                    if (str.charAt(i - 1) == '1') {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static boolean o(List<Integer> list, int i) {
        if (list.size() == 0) {
            return false;
        }
        return list.contains(Integer.valueOf(i));
    }

    public final synchronized JSONObject o(JSONObject jSONObject) {
        if (!m() && TextUtils.isEmpty(this.nm)) {
            this.nm = o.o(o0n.m().on()).m();
            this.o00 = o.o(o0n.m().on()).o0();
            this.nn = o.o(o0n.m().on()).n();
        }
        try {
            if (!TextUtils.isEmpty(this.nm)) {
                jSONObject.put("tc_string", this.nm);
            }
            if (!TextUtils.isEmpty(this.nn)) {
                jSONObject.put("addtl_consent", this.nn);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
