package com.thinkup.core.common.ooo;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.oo0;
import java.io.File;

/* loaded from: classes7.dex */
public class ono {
    private static volatile ono om;
    private volatile String mn;
    private volatile String n0;
    private volatile String nm;
    private volatile String no;
    private File o00;
    private final String oo = ono.class.getSimpleName();
    private final String on = mn.m("aHR0cHM6Ly9kMnExeTd0aXIyODF4Ni5jbG91ZGZyb250Lm5ldC9vbXNkay9vbXNka192MS41LjIuanM=");
    private final String m0 = mn.m("aHR0cHM6Ly9kMnExeTd0aXIyODF4Ni5jbG91ZGZyb250Lm5ldC9vbXNkay9vbXNka193ZWJ2aWV3X2luamVjdGlvbl9jb250ZW50LnR4dA==");
    private final String mo = "omsdk_sdk_js.txt";
    private final String mm = "omsdk_webview_injection_content.txt";
    private final String nn = "thinkup_omsdk/";
    boolean o = false;
    boolean m = false;
    final String n = "omsdk_sdk_js_url";
    final String o0 = "omsdk_webview_injection_content_url";
    private final Object o0o = new Object();
    private String o0m = "";
    private String o0n = "";
    private String oo0 = "";
    private String ooo = "";

    /* renamed from: com.thinkup.core.common.ooo.ono$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ono.this.om(context);
            ono.this.on(context);
            ono onoVar = ono.this;
            onoVar.n0 = onoVar.o("omsdk_sdk_js.txt");
            ono onoVar2 = ono.this;
            onoVar2.nm = onoVar2.o("omsdk_webview_injection_content.txt");
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.ono$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ Context o;

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            ono.this.o = false;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            ono onoVar = ono.this;
            onoVar.o0n = onoVar.mn;
            ono onoVar2 = ono.this;
            onoVar2.o = false;
            com.thinkup.core.common.oo0.oo.o(1, onoVar2.mn, adError != null ? adError.printStackTrace() : "");
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            String string = obj != null ? obj.toString() : "";
            String unused = ono.this.oo;
            String unused2 = ono.this.mn;
            string.length();
            if (!TextUtils.isEmpty(string)) {
                ono onoVar = ono.this;
                onoVar.o(context, onoVar.mn);
                ono.this.n0 = string;
                ono.o(ono.this, string, "omsdk_sdk_js.txt");
            }
            ono.this.o = false;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.ono$3 */
    public class AnonymousClass3 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ Context o;

        public AnonymousClass3(Context context) {
            context = context;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            ono.this.m = false;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            ono onoVar = ono.this;
            onoVar.ooo = onoVar.no;
            ono onoVar2 = ono.this;
            onoVar2.m = false;
            com.thinkup.core.common.oo0.oo.o(2, onoVar2.no, adError != null ? adError.printStackTrace() : "");
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            String string = obj != null ? obj.toString() : "";
            String unused = ono.this.oo;
            String unused2 = ono.this.no;
            string.length();
            if (!TextUtils.isEmpty(string)) {
                ono onoVar = ono.this;
                onoVar.m(context, onoVar.no);
                ono.this.nm = string;
                ono.o(ono.this, string, "omsdk_webview_injection_content.txt");
            }
            ono.this.m = false;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.ono$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String o;

        public AnonymousClass4(String str, String str2) {
            this.o = str;
            this.m = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (ono.this.o0o) {
                try {
                    if (!ono.this.o00.exists()) {
                        ono.this.o00.mkdirs();
                    }
                    File file = new File(ono.this.o00, this.o);
                    if (file.exists()) {
                        file.delete();
                    }
                    oon.o(this.m.getBytes(), file);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public synchronized void om(Context context) {
        if (context == null) {
            try {
                context = com.thinkup.core.common.n.o0n.m().on();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.o0m = m00.n(context, oo0.m.o, "omsdk_sdk_js_url", "");
    }

    public synchronized void on(Context context) {
        if (context == null) {
            try {
                context = com.thinkup.core.common.n.o0n.m().on();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.oo0 = m00.n(context, oo0.m.o, "omsdk_webview_injection_content_url", "");
    }

    public final void n(Context context) {
        if (m(context)) {
            this.o = true;
            try {
                new com.thinkup.core.common.n0.m0(this.mn).o(1, (com.thinkup.core.common.n0.o0o) new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.ooo.ono.2
                    final /* synthetic */ Context o;

                    public AnonymousClass2(Context context2) {
                        context = context2;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadCanceled(int i) {
                        ono.this.o = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadError(int i, String str, AdError adError) {
                        ono onoVar = ono.this;
                        onoVar.o0n = onoVar.mn;
                        ono onoVar2 = ono.this;
                        onoVar2.o = false;
                        com.thinkup.core.common.oo0.oo.o(1, onoVar2.mn, adError != null ? adError.printStackTrace() : "");
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadFinish(int i, Object obj) {
                        String string = obj != null ? obj.toString() : "";
                        String unused = ono.this.oo;
                        String unused2 = ono.this.mn;
                        string.length();
                        if (!TextUtils.isEmpty(string)) {
                            ono onoVar = ono.this;
                            onoVar.o(context, onoVar.mn);
                            ono.this.n0 = string;
                            ono.o(ono.this, string, "omsdk_sdk_js.txt");
                        }
                        ono.this.o = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadStart(int i) {
                    }
                });
            } catch (Throwable unused) {
                this.o = false;
            }
        }
    }

    public final boolean o0(Context context) {
        boolean zO0;
        String strOomm;
        if (this.m) {
            return false;
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(context).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null && !mVarM.mno()) {
            zO0 = o0();
        } else {
            com.thinkup.core.common.n.o0n.m();
            zO0 = true;
        }
        if (!zO0) {
            return false;
        }
        if (mVarM != null && !mVarM.mno()) {
            strOomm = mVarM.oomm();
        } else {
            strOomm = "";
        }
        if (TextUtils.isEmpty(strOomm)) {
            strOomm = this.m0;
        }
        if (TextUtils.isEmpty(strOomm) || TextUtils.equals(this.ooo, strOomm)) {
            return false;
        }
        String strOm = om();
        if (!TextUtils.isEmpty(strOm) && TextUtils.equals(strOm, strOomm)) {
            if (TextUtils.isEmpty(this.nm)) {
                this.nm = o("omsdk_webview_injection_content.txt");
            }
            return false;
        }
        this.no = strOomm;
        return true;
    }

    public final void oo(Context context) {
        if (o0(context)) {
            this.m = true;
            try {
                new com.thinkup.core.common.n0.m0(this.no).o(1, (com.thinkup.core.common.n0.o0o) new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.ooo.ono.3
                    final /* synthetic */ Context o;

                    public AnonymousClass3(Context context2) {
                        context = context2;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadCanceled(int i) {
                        ono.this.m = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadError(int i, String str, AdError adError) {
                        ono onoVar = ono.this;
                        onoVar.ooo = onoVar.no;
                        ono onoVar2 = ono.this;
                        onoVar2.m = false;
                        com.thinkup.core.common.oo0.oo.o(2, onoVar2.no, adError != null ? adError.printStackTrace() : "");
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadFinish(int i, Object obj) {
                        String string = obj != null ? obj.toString() : "";
                        String unused = ono.this.oo;
                        String unused2 = ono.this.no;
                        string.length();
                        if (!TextUtils.isEmpty(string)) {
                            ono onoVar = ono.this;
                            onoVar.m(context, onoVar.no);
                            ono.this.nm = string;
                            ono.o(ono.this, string, "omsdk_webview_injection_content.txt");
                        }
                        ono.this.m = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadStart(int i) {
                    }
                });
            } catch (Throwable unused) {
                this.m = false;
            }
        }
    }

    private synchronized String om() {
        return this.oo0;
    }

    public static ono o() {
        if (om == null) {
            synchronized (ono.class) {
                try {
                    if (om == null) {
                        om = new ono();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return om;
    }

    public final boolean m(Context context) {
        boolean zO0;
        String strOomn;
        if (this.o) {
            return false;
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(context).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null && !mVarM.mno()) {
            zO0 = o0();
        } else {
            com.thinkup.core.common.n.o0n.m();
            zO0 = true;
        }
        if (!zO0) {
            return false;
        }
        if (mVarM != null && !mVarM.mno()) {
            strOomn = mVarM.oomn();
        } else {
            strOomn = "";
        }
        if (TextUtils.isEmpty(strOomn)) {
            strOomn = this.on;
        }
        if (TextUtils.isEmpty(strOomn) || TextUtils.equals(this.o0n, strOomn)) {
            return false;
        }
        String strOo = oo();
        if (!TextUtils.isEmpty(strOo) && TextUtils.equals(strOo, strOomn)) {
            if (TextUtils.isEmpty(this.n0)) {
                this.n0 = o("omsdk_sdk_js.txt");
            }
            return false;
        }
        this.mn = strOomn;
        return true;
    }

    private synchronized String oo() {
        return this.o0m;
    }

    public final String n() {
        if (!o0()) {
            return "";
        }
        return this.nm;
    }

    public final void o(Context context) {
        try {
            this.o00 = new File(com.thinkup.core.common.n.o0n.m().on().getFilesDir().getAbsoluteFile().getAbsolutePath() + "/thinkup_omsdk/");
        } catch (Throwable unused) {
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.ooo.ono.1
            final /* synthetic */ Context o;

            public AnonymousClass1(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ono.this.om(context);
                ono.this.on(context);
                ono onoVar = ono.this;
                onoVar.n0 = onoVar.o("omsdk_sdk_js.txt");
                ono onoVar2 = ono.this;
                onoVar2.nm = onoVar2.o("omsdk_webview_injection_content.txt");
            }
        }, 2);
    }

    public synchronized String o(String str) {
        String strO;
        synchronized (this.o0o) {
            strO = "";
            try {
                File file = new File(this.o00, str);
                if (file.exists() && file.canRead()) {
                    strO = oon.o(file);
                }
            } catch (Throwable unused) {
            }
        }
        return strO;
    }

    public static boolean o0() {
        return com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00()).oomo() == 1;
    }

    private void o(String str, String str2) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass4(str2, str), 2);
    }

    public final String m() {
        if (!o0()) {
            return "";
        }
        return this.n0;
    }

    public synchronized void o(Context context, String str) {
        this.o0m = str;
        m00.m(context, oo0.m.o, "omsdk_sdk_js_url", str);
    }

    public synchronized void m(Context context, String str) {
        this.oo0 = str;
        m00.m(context, oo0.m.o, "omsdk_webview_injection_content_url", str);
    }

    public static /* synthetic */ void o(ono onoVar, String str, String str2) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) onoVar.new AnonymousClass4(str2, str), 2);
    }
}
