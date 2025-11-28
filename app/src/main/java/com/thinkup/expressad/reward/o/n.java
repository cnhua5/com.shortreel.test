package com.thinkup.expressad.reward.o;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.video.bt.module.TUBTContainer;
import com.thinkup.expressad.video.bt.module.TUBTLayout;
import com.thinkup.expressad.video.bt.module.TUBTRootLayout;
import com.thinkup.expressad.videocommon.m.on;
import com.thinkup.expressad.videocommon.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n {
    private static final int mm = 200;
    private static final int mn = 101;
    private static final int mo = 100;
    private static final int n0 = 201;
    private static final int nm = 202;
    private static final int nn = 103;
    private static final int no = 102;
    private static final String o = "RewardCampaignsResourceManager";
    private static Map<String, o> o0 = null;
    private static final int o00 = 203;
    private static final int o0m = 204;
    private static final int o0n = 105;
    private static final int o0o = 104;
    private static final int oo0 = 205;
    private static final int oom = 0;
    private static final int oon = 1;
    private static final int ooo = 106;
    private final m0 m;
    private final String m0;
    private ConcurrentHashMap<String, List<com.thinkup.expressad.foundation.o0.o0>> n;
    private final String om;
    private volatile List<WindVaneWebView> om0;
    private final String on;
    private boolean oo;

    /* renamed from: com.thinkup.expressad.reward.o.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context m;
        final /* synthetic */ String n;
        final /* synthetic */ CopyOnWriteArrayList o;
        final /* synthetic */ int o0;
        final /* synthetic */ String om;
        final /* synthetic */ mo on;
        final /* synthetic */ String oo;

        public AnonymousClass1(CopyOnWriteArrayList copyOnWriteArrayList, Context context, String str, int i, String str2, String str3, mo moVar) {
            copyOnWriteArrayList = copyOnWriteArrayList;
            context = context;
            str = str;
            i = i;
            str = str2;
            str = str3;
            moVar = moVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:324:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:350:0x01bc A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:355:0x0049 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 663
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.reward.o.n.AnonymousClass1.run():void");
        }
    }

    /* renamed from: com.thinkup.expressad.reward.o.n$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ WindVaneWebView m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 n;
        final /* synthetic */ boolean o;
        final /* synthetic */ List o0;
        final /* synthetic */ com.thinkup.expressad.videocommon.oo.o0 om;
        final /* synthetic */ String on;
        final /* synthetic */ String oo;

        public AnonymousClass3(boolean z, WindVaneWebView windVaneWebView, com.thinkup.expressad.foundation.o0.o0 o0Var, List list, String str, com.thinkup.expressad.videocommon.oo.o0 o0Var2, String str2) {
            this.o = z;
            this.m = windVaneWebView;
            this.n = o0Var;
            this.o0 = list;
            this.oo = str;
            this.om = o0Var2;
            this.on = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WindVaneWebView windVaneWebView;
            com.thinkup.expressad.video.signal.o.mm mmVar;
            boolean z = this.o;
            WindVaneWebView windVaneWebView2 = this.m;
            String strOo = this.n.mm0().oo();
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.n;
            List list = this.o0;
            String strM = com.thinkup.expressad.videocommon.m.on.o().m(this.n.mm0().oo());
            String str = this.oo;
            com.thinkup.expressad.videocommon.oo.o0 o0Var2 = this.om;
            String str2 = this.on;
            boolean z2 = n.this.oo;
            try {
                o.C0600o c0600o = new o.C0600o();
                WindVaneWebView windVaneWebView3 = new WindVaneWebView(o0n.m().on());
                if (o0Var != null) {
                    windVaneWebView3.setLocalRequestId(com.thinkup.expressad.foundation.o0.o0.nom());
                }
                windVaneWebView3.setTempTypeForMetrics(2);
                c0600o.o(windVaneWebView3);
                String strNoo = "";
                if (list == null || list.size() <= 0) {
                    windVaneWebView = windVaneWebView2;
                    mmVar = new com.thinkup.expressad.video.signal.o.mm(null, o0Var);
                    if (o0Var != null) {
                        strNoo = o0Var.noo();
                    }
                } else {
                    CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO = com.thinkup.expressad.videocommon.m.n.o().o(str);
                    if (copyOnWriteArrayListO != null && copyOnWriteArrayListO.size() > 0) {
                        for (int i = 0; i < list.size(); i++) {
                            com.thinkup.expressad.foundation.o0.o0 o0Var3 = (com.thinkup.expressad.foundation.o0.o0) list.get(i);
                            for (com.thinkup.expressad.foundation.o0.o0 o0Var4 : copyOnWriteArrayListO) {
                                WindVaneWebView windVaneWebView4 = windVaneWebView2;
                                if (o0Var4.on00().equals(o0Var3.on00()) && o0Var4.noo().equals(o0Var3.noo())) {
                                    o0Var3.o0mn();
                                    list.set(i, o0Var3);
                                }
                                windVaneWebView2 = windVaneWebView4;
                            }
                        }
                    }
                    windVaneWebView = windVaneWebView2;
                    mmVar = new com.thinkup.expressad.video.signal.o.mm(null, o0Var, list);
                    strNoo = ((com.thinkup.expressad.foundation.o0.o0) list.get(0)).noo();
                }
                mmVar.o(0);
                mmVar.o(str);
                mmVar.n(str2);
                mmVar.o(o0Var2);
                mmVar.m(z);
                String str3 = strNoo;
                windVaneWebView3.setWebViewListener(new n0(str2, windVaneWebView, strOo, str, c0600o, o0Var, z2, str3));
                windVaneWebView3.setObject(mmVar);
                windVaneWebView3.loadUrl(strM);
                windVaneWebView3.setRid(str3);
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.getLocalizedMessage();
                }
            }
        }
    }

    public static class m extends com.thinkup.expressad.atsignalcommon.m.o {
        private final Handler m;
        private String m0;
        private String mm;
        private o.C0600o mn;
        private String mo;
        private final Runnable n;
        private com.thinkup.expressad.foundation.o0.o0 n0;
        private com.thinkup.expressad.videocommon.oo.o0 nm;
        private final mm nn;
        private CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> no;
        private final boolean o0;
        private boolean o0m;
        private boolean o0o;
        private int om;
        private String on;
        private final boolean oo;
        private boolean oo0;
        private long ooo;
        private int o0n = 0;
        private boolean o00 = false;

        public m(boolean z, Handler handler, Runnable runnable, boolean z2, boolean z3, int i, String str, String str2, String str3, String str4, o.C0600o c0600o, com.thinkup.expressad.foundation.o0.o0 o0Var, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, com.thinkup.expressad.videocommon.oo.o0 o0Var2, mm mmVar, long j) {
            this.m = handler;
            this.n = runnable;
            this.o0 = z2;
            this.oo = z3;
            this.om = i;
            this.on = str;
            this.mo = str2;
            this.m0 = str3;
            this.mm = str4;
            this.mn = c0600o;
            this.n0 = o0Var;
            this.no = copyOnWriteArrayList;
            this.nm = o0Var2;
            this.nn = mmVar;
            this.oo0 = z;
            this.ooo = j;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.expressad.atsignalcommon.windvane.n
        public final void o(String str, int i, int i2) {
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            super.onPageFinished(webView, str);
            if (this.o0o) {
                return;
            }
            if (!str.contains("wfr=1")) {
                com.thinkup.expressad.videocommon.m.mm.o().n(this.m0 + "_" + this.mm + "_" + this.on, true);
                Handler handler = this.m;
                if (handler != null && (runnable = this.n) != null) {
                    handler.removeCallbacks(runnable);
                }
                o.C0600o c0600o = this.mn;
                if (c0600o != null) {
                    c0600o.o(true);
                }
                mm mmVar = this.nn;
                if (mmVar != null) {
                    mmVar.o();
                }
            }
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(webView);
            this.o0o = true;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            com.thinkup.expressad.videocommon.m.mm.o().n(this.m0 + "_" + this.mm + "_" + this.on, false);
            if (this.nn != null) {
                o.C0600o c0600o = this.mn;
                if (c0600o != null) {
                    c0600o.o(false);
                }
                this.nn.o(n.m(com.thinkup.expressad.foundation.oo.m.mo, "onReceivedError： " + i + "  " + str, null, this.n0));
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.core.express.web.n
        public final void onRenderProcessGone(WebView webView) {
            if (webView != null) {
                try {
                    try {
                        LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.m0, this.mm);
                        if (linkedHashMapM != null && !linkedHashMapM.isEmpty()) {
                            for (View view : linkedHashMapM.values()) {
                                if (view instanceof TUBTContainer) {
                                    ((TUBTContainer) view).addNativeCloseButtonWhenWebViewCrash();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) {
            Runnable runnable;
            if (this.o0m) {
                return;
            }
            boolean z = this.o00;
            if (i == 1) {
                if (z) {
                    com.thinkup.expressad.videocommon.o.oo(this.m0 + "_" + this.mm);
                } else {
                    com.thinkup.expressad.videocommon.o.o0(this.m0 + "_" + this.mm);
                }
                com.thinkup.expressad.videocommon.o.o(this.m0 + "_" + this.mm + "_" + this.on, this.mn, true, this.o00);
                Handler handler = this.m;
                if (handler != null && (runnable = this.n) != null) {
                    handler.removeCallbacks(runnable);
                }
                com.thinkup.expressad.videocommon.m.mm.o().n(this.m0 + "_" + this.mm + "_" + this.on, true);
                o.C0600o c0600o = this.mn;
                if (c0600o != null) {
                    c0600o.o(true);
                }
                mm mmVar = this.nn;
                if (mmVar != null) {
                    mmVar.o();
                }
            } else {
                com.thinkup.expressad.videocommon.m.mm.o().n(this.m0 + "_" + this.mm + "_" + this.on, false);
                o.C0600o c0600o2 = this.mn;
                if (c0600o2 != null) {
                    c0600o2.o(false);
                }
                if (this.nn != null) {
                    this.nn.o(n.m(com.thinkup.expressad.foundation.oo.m.mo, "readyState:".concat(String.valueOf(i)), null, this.n0));
                }
            }
            this.o0m = true;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.expressad.atsignalcommon.windvane.n
        public final String o(String str) {
            return com.thinkup.expressad.videocommon.m.on.o().m(str);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.o, com.thinkup.expressad.atsignalcommon.windvane.n
        public final void o(Object obj, String str) {
            if (obj != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    String strOptString = new JSONObject(str).optString("id");
                    com.thinkup.expressad.video.bt.o.n.o();
                    com.thinkup.expressad.video.bt.o.n.o(obj, strOptString);
                    com.thinkup.expressad.video.bt.o.n.o();
                    String strN = com.thinkup.expressad.video.bt.o.n.n(strOptString);
                    com.thinkup.expressad.video.bt.o.n.o();
                    com.thinkup.expressad.foundation.o0.o0 o0VarO = com.thinkup.expressad.video.bt.o.n.o(strOptString);
                    com.thinkup.expressad.video.bt.o.n.o();
                    com.thinkup.expressad.videocommon.oo.o0 o0VarM = com.thinkup.expressad.video.bt.o.n.m(strOptString);
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    copyOnWriteArrayList.add(o0VarO);
                    WindVaneWebView windVaneWebView = ((com.thinkup.expressad.atsignalcommon.windvane.m) obj).o;
                    if (windVaneWebView != null) {
                        n nVar = no.o;
                        boolean z = this.oo0;
                        int i = this.o0n == 0 ? 3 : 6;
                        if (windVaneWebView != null) {
                            if (o0VarO != null && o0VarM != null && o0VarO.mm0() != null && !TextUtils.isEmpty(strN)) {
                                if (TextUtils.isEmpty(o0VarO.mm0().oo())) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("id", strOptString);
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("result", 1);
                                        jSONObject2.put("error", "data is null");
                                        jSONObject.put("data", jSONObject2);
                                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                                        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                                    } catch (Exception e) {
                                        if (com.thinkup.expressad.m.o) {
                                            e.getLocalizedMessage();
                                        }
                                    }
                                } else if (TextUtils.isEmpty(o0VarO.mm0().oo()) || !o0VarO.mm0().oo().contains("cmpt=1")) {
                                    new Handler(Looper.getMainLooper()).postDelayed(nVar.new AnonymousClass3(z, windVaneWebView, o0VarO, copyOnWriteArrayList, strN, o0VarM, strOptString), i * 1000);
                                }
                            } else {
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    jSONObject3.put("id", strOptString);
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("result", 2);
                                    jSONObject4.put("error", "data is null");
                                    jSONObject3.put("data", jSONObject4);
                                    com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                                    com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                                } catch (Exception e2) {
                                    if (com.thinkup.expressad.m.o) {
                                        e2.getLocalizedMessage();
                                    }
                                }
                            }
                        }
                        this.o0n++;
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
    }

    public static final class m0 extends Handler {
        private InterfaceC0584n m;
        private ConcurrentHashMap<String, InterfaceC0584n> n;
        private Context o;
        private ConcurrentHashMap<String, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0>> o0;

        public m0(Looper looper) {
            super(looper);
            this.n = new ConcurrentHashMap<>();
            this.o0 = new ConcurrentHashMap<>();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean zO;
            Bundle data = message.getData();
            String string = data.getString(com.thinkup.expressad.m.omm);
            String string2 = data.getString("unit_id");
            String string3 = data.getString("request_id");
            String str = string2 + "_" + string3;
            o oVar = (o) n.o0.get(str);
            InterfaceC0584n interfaceC0584n = this.n.get(str);
            CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList = this.o0.get(str);
            int i = message.what;
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                    break;
                default:
                    switch (i) {
                        case 200:
                        case 201:
                        case 203:
                        case 205:
                            if (oVar != null && interfaceC0584n != null) {
                                String string4 = data.getString(PglCryptUtils.KEY_MESSAGE);
                                if (string4 == null) {
                                    string4 = "";
                                }
                                int i2 = message.what;
                                int i3 = i2 != 200 ? i2 != 201 ? i2 != 203 ? i2 != 205 ? com.thinkup.expressad.foundation.oo.m.om0 : com.thinkup.expressad.foundation.oo.m.om : com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.m0 : com.thinkup.expressad.foundation.oo.m.oo;
                                String str2 = "resource download failed " + n.m(message.what) + " " + string4;
                                n.m(message.what);
                                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList2 = oVar.m0;
                                com.thinkup.expressad.foundation.o0.o0 o0Var = (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.size() <= 0) ? null : oVar.m0.get(0);
                                try {
                                    if (oVar.o && oVar.mo != null) {
                                        com.thinkup.expressad.foundation.o0.o0 o0Var2 = o0Var;
                                        if (oVar.n != 1) {
                                            int i4 = 0;
                                            String string5 = data.getString("url");
                                            int i5 = message.what;
                                            if (i5 == 200) {
                                                if (o0Var2 != null && o0Var2.oo0n() != null && o0Var2.oo0n().size() > 0 && o0Var2.oo0n().contains(0)) {
                                                    break;
                                                } else {
                                                    while (i4 < oVar.mo.size()) {
                                                        if (oVar.mo.get(i4).mnm().equals(string5)) {
                                                            oVar.mo.remove(i4);
                                                        }
                                                        i4++;
                                                    }
                                                    n.o0.remove(str);
                                                    n.o0.put(str, oVar);
                                                }
                                            } else if (i5 == 201) {
                                                if (o0Var2 != null && o0Var2.oo0n() != null && o0Var2.oo0n().size() > 0 && o0Var2.oo0n().contains(2)) {
                                                    break;
                                                } else {
                                                    while (i4 < oVar.mo.size()) {
                                                        com.thinkup.expressad.foundation.o0.o0 o0Var3 = oVar.mo.get(i4);
                                                        if (o0Var3.mm0() != null && o0Var3.mm0().o0().equals(string5)) {
                                                            oVar.mo.remove(i4);
                                                        }
                                                        if (!TextUtils.isEmpty(o0Var3.mo0()) && o0Var3.mo0().equals(string5)) {
                                                            oVar.mo.remove(i4);
                                                        }
                                                        i4++;
                                                    }
                                                    n.o0.remove(str);
                                                    n.o0.put(str, oVar);
                                                }
                                            } else if (i5 == 203) {
                                                if (o0Var2 != null && o0Var2.oo0n() != null && o0Var2.oo0n().size() > 0 && o0Var2.oo0n().contains(1)) {
                                                    break;
                                                } else {
                                                    while (i4 < oVar.mo.size()) {
                                                        com.thinkup.expressad.foundation.o0.o0 o0Var4 = oVar.mo.get(i4);
                                                        if (o0Var4.mm0() != null && o0Var4.mm0().oo().equals(string5)) {
                                                            oVar.mo.remove(i4);
                                                        }
                                                        i4++;
                                                    }
                                                    n.o0.remove(str);
                                                    n.o0.put(str, oVar);
                                                }
                                            } else if (i5 == 205) {
                                                if (o0Var2 != null && o0Var2.oo0n() != null && o0Var2.oo0n().size() > 0 && o0Var2.oo0n().contains(3)) {
                                                    break;
                                                } else {
                                                    oVar.mo.clear();
                                                    n.o0.remove(str);
                                                    n.o0.put(str, oVar);
                                                }
                                            }
                                            if (!com.thinkup.expressad.videocommon.m.n.o().o(oVar.oo, oVar.m, oVar.o0, oVar.o, oVar.n, copyOnWriteArrayList)) {
                                                if (oVar.mo.size() == 0) {
                                                    interfaceC0584n.o(oVar.m0, n.m(i3, str2, null, null));
                                                    this.n.remove(str);
                                                    n.o0.remove(str);
                                                    this.o0.remove(str);
                                                    break;
                                                }
                                            } else {
                                                interfaceC0584n.o(string, string2, string3, oVar.m0);
                                                this.n.remove(str);
                                                n.o0.remove(str);
                                                this.o0.remove(str);
                                                break;
                                            }
                                        } else {
                                            if (o0Var2 != null && o0Var2.oo0n() != null && o0Var2.oo0n().size() > 0) {
                                                int i6 = message.what;
                                                if (i6 == 200) {
                                                    if (o0Var2.oo0n().contains(0)) {
                                                        break;
                                                    }
                                                } else if (i6 == 201) {
                                                    if (o0Var2.oo0n().contains(2)) {
                                                        break;
                                                    }
                                                } else if (i6 == 203) {
                                                    if (o0Var2.oo0n().contains(1)) {
                                                        break;
                                                    }
                                                } else if (i6 == 205) {
                                                    if (!o0Var2.oo0n().contains(3)) {
                                                        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList3 = oVar.m0;
                                                        if (copyOnWriteArrayList3 != null && copyOnWriteArrayList3.size() > 0) {
                                                            com.thinkup.expressad.foundation.o0.o0 o0Var5 = oVar.m0.get(0);
                                                            if (o0Var5.o0m0().equals(o0Var5.mo0()) && o0Var2.oo0n().contains(2)) {
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            }
                                            interfaceC0584n.o(oVar.m0, n.m(i3, str2, null, null));
                                            this.n.remove(str);
                                            n.o0.remove(str);
                                            this.o0.remove(str);
                                            break;
                                        }
                                    } else {
                                        com.thinkup.expressad.foundation.o0.o0 o0Var6 = o0Var;
                                        if (com.thinkup.expressad.videocommon.m.n.o().o(oVar.oo, oVar.m, oVar.o0, oVar.o, oVar.n, copyOnWriteArrayList)) {
                                            interfaceC0584n.o(string, string2, string3, oVar.m0);
                                        } else {
                                            if (o0Var6 != null && o0Var6.oo0n() != null && o0Var6.oo0n().size() > 0) {
                                                int i7 = message.what;
                                                if (i7 == 200) {
                                                    if (o0Var6.oo0n().contains(0)) {
                                                        break;
                                                    }
                                                } else if (i7 == 201) {
                                                    if (o0Var6.oo0n().contains(2)) {
                                                        break;
                                                    }
                                                } else if (i7 == 203) {
                                                    if (o0Var6.oo0n().contains(1)) {
                                                        break;
                                                    }
                                                } else if (i7 == 205 && o0Var6.oo0n().contains(3)) {
                                                    break;
                                                }
                                            }
                                            interfaceC0584n.o(oVar.m0, n.m(i3, str2, null, null));
                                        }
                                        this.n.remove(str);
                                        n.o0.remove(str);
                                        this.o0.remove(str);
                                        break;
                                    }
                                } catch (Exception e) {
                                    interfaceC0584n.o(oVar.m0, n.m(i3, str2, e, null));
                                    return;
                                }
                            }
                            break;
                    }
                    return;
            }
            if (oVar == null || interfaceC0584n == null) {
                return;
            }
            try {
                zO = com.thinkup.expressad.videocommon.m.n.o().o(oVar.oo, oVar.m, oVar.o0, oVar.o, oVar.n, copyOnWriteArrayList);
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.getLocalizedMessage();
                }
                zO = false;
            }
            if (zO) {
                interfaceC0584n.o(string, string2, string3, oVar.m0);
                this.n.remove(str);
                n.o0.remove(str);
                this.o0.remove(str);
            }
        }

        public final void o(String str, String str2, InterfaceC0584n interfaceC0584n) {
            this.n.put(str + "_" + str2, interfaceC0584n);
        }

        public final void o(Context context) {
            this.o = context;
        }

        public final void o(String str, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
            this.o0.put(str, copyOnWriteArrayList);
        }
    }

    public interface mm {
        void o();

        void o(com.thinkup.expressad.foundation.oo.n nVar);
    }

    public static class mn extends com.thinkup.expressad.atsignalcommon.m.m {
        private Runnable m;
        private final WindVaneWebView m0;
        private final String mm;
        private final String mn;
        private final String mo;
        private final boolean n;
        private final o.C0600o n0;
        private CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> nm;
        private long nn;
        private final com.thinkup.expressad.foundation.o0.o0 no;
        private Handler o;
        private boolean o00;
        private final Runnable o0m;
        private final Runnable o0n;
        private boolean o0o;
        private String om;
        private final mm on;
        private final boolean oo;

        /* renamed from: com.thinkup.expressad.reward.o.n$mn$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ o.C0600o m;
            final /* synthetic */ String n;
            final /* synthetic */ mm o;
            final /* synthetic */ String o0;
            final /* synthetic */ String om;
            final /* synthetic */ String oo;

            public AnonymousClass1(mm mmVar, o.C0600o c0600o, String str, String str2, String str3, String str4) {
                mmVar = mmVar;
                c0600o = c0600o;
                str = str;
                str = str2;
                str = str3;
                str = str4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WindVaneWebView windVaneWebViewO;
                o.C0600o c0600o;
                if (mmVar != null && (c0600o = c0600o) != null) {
                    c0600o.o(true);
                    com.thinkup.expressad.videocommon.m.mm.o().n(str + "_" + str + "_" + str, true);
                    mmVar.o();
                }
                o.C0600o c0600o2 = c0600o;
                if (c0600o2 == null || (windVaneWebViewO = c0600o2.o()) == null) {
                    return;
                }
                try {
                    windVaneWebViewO.release();
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: com.thinkup.expressad.reward.o.n$mn$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ o.C0600o m;
            final /* synthetic */ String n;
            final /* synthetic */ mm o;
            final /* synthetic */ String o0;
            final /* synthetic */ String om;
            final /* synthetic */ String oo;

            public AnonymousClass2(mm mmVar, o.C0600o c0600o, String str, String str2, String str3, String str4) {
                mmVar = mmVar;
                c0600o = c0600o;
                str = str;
                str = str2;
                str = str3;
                str = str4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WindVaneWebView windVaneWebViewO;
                o.C0600o c0600o;
                if (mmVar != null && (c0600o = c0600o) != null) {
                    c0600o.o(true);
                    com.thinkup.expressad.videocommon.m.mm.o().n(str + "_" + str + "_" + str, true);
                    mmVar.o();
                }
                o.C0600o c0600o2 = c0600o;
                if (c0600o2 == null || (windVaneWebViewO = c0600o2.o()) == null) {
                    return;
                }
                try {
                    windVaneWebViewO.release();
                } catch (Exception unused) {
                }
            }
        }

        public mn(Handler handler, Runnable runnable, boolean z, boolean z2, String str, mm mmVar, WindVaneWebView windVaneWebView, String str2, String str3, String str4, o.C0600o c0600o, com.thinkup.expressad.foundation.o0.o0 o0Var, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, long j) {
            this.o = handler;
            this.m = runnable;
            this.n = z;
            this.oo = z2;
            this.om = str;
            this.on = mmVar;
            this.m0 = windVaneWebView;
            this.mo = str2;
            this.mm = str4;
            this.mn = str3;
            this.n0 = c0600o;
            this.no = o0Var;
            this.nm = copyOnWriteArrayList;
            this.nn = j;
            AnonymousClass1 anonymousClass1 = new Runnable() { // from class: com.thinkup.expressad.reward.o.n.mn.1
                final /* synthetic */ o.C0600o m;
                final /* synthetic */ String n;
                final /* synthetic */ mm o;
                final /* synthetic */ String o0;
                final /* synthetic */ String om;
                final /* synthetic */ String oo;

                public AnonymousClass1(mm mmVar2, o.C0600o c0600o2, String str42, String str5, String str22, String str32) {
                    mmVar = mmVar2;
                    c0600o = c0600o2;
                    str = str42;
                    str = str5;
                    str = str22;
                    str = str32;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView windVaneWebViewO;
                    o.C0600o c0600o2;
                    if (mmVar != null && (c0600o2 = c0600o) != null) {
                        c0600o2.o(true);
                        com.thinkup.expressad.videocommon.m.mm.o().n(str + "_" + str + "_" + str, true);
                        mmVar.o();
                    }
                    o.C0600o c0600o22 = c0600o;
                    if (c0600o22 == null || (windVaneWebViewO = c0600o22.o()) == null) {
                        return;
                    }
                    try {
                        windVaneWebViewO.release();
                    } catch (Exception unused) {
                    }
                }
            };
            this.o0n = anonymousClass1;
            this.o0m = new Runnable() { // from class: com.thinkup.expressad.reward.o.n.mn.2
                final /* synthetic */ o.C0600o m;
                final /* synthetic */ String n;
                final /* synthetic */ mm o;
                final /* synthetic */ String o0;
                final /* synthetic */ String om;
                final /* synthetic */ String oo;

                public AnonymousClass2(mm mmVar2, o.C0600o c0600o2, String str42, String str5, String str22, String str32) {
                    mmVar = mmVar2;
                    c0600o = c0600o2;
                    str = str42;
                    str = str5;
                    str = str22;
                    str = str32;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    WindVaneWebView windVaneWebViewO;
                    o.C0600o c0600o2;
                    if (mmVar != null && (c0600o2 = c0600o) != null) {
                        c0600o2.o(true);
                        com.thinkup.expressad.videocommon.m.mm.o().n(str + "_" + str + "_" + str, true);
                        mmVar.o();
                    }
                    o.C0600o c0600o22 = c0600o;
                    if (c0600o22 == null || (windVaneWebViewO = c0600o22.o()) == null) {
                        return;
                    }
                    try {
                        windVaneWebViewO.release();
                    } catch (Exception unused) {
                    }
                }
            };
            if (handler != null) {
                handler.postDelayed(anonymousClass1, 5000L);
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            Runnable runnable;
            Handler handler;
            Runnable runnable2;
            super.onPageFinished(webView, str);
            Handler handler2 = this.o;
            if (handler2 != null && (runnable2 = this.o0n) != null) {
                handler2.removeCallbacks(runnable2);
            }
            if (this.o00) {
                return;
            }
            if (str.contains("wfr=1")) {
                Handler handler3 = this.o;
                if (handler3 != null && (runnable = this.o0m) != null) {
                    handler3.postDelayed(runnable, 5000L);
                }
            } else {
                com.thinkup.expressad.videocommon.m.mm.o().n(this.mm + "_" + this.om + "_" + this.mo, true);
                Runnable runnable3 = this.m;
                if (runnable3 != null && (handler = this.o) != null) {
                    handler.removeCallbacks(runnable3);
                }
                o.C0600o c0600o = this.n0;
                if (c0600o != null) {
                    c0600o.o(true);
                }
                if (this.n) {
                    if (this.no.on0()) {
                        com.thinkup.expressad.videocommon.o.o(287, this.no.non(), this.n0);
                    } else {
                        com.thinkup.expressad.videocommon.o.m(287, this.no.non(), this.n0);
                    }
                } else if (this.no.on0()) {
                    com.thinkup.expressad.videocommon.o.o(94, this.no.non(), this.n0);
                } else {
                    com.thinkup.expressad.videocommon.o.m(94, this.no.non(), this.n0);
                }
                mm mmVar = this.on;
                if (mmVar != null) {
                    mmVar.o();
                }
            }
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(webView);
            this.o00 = true;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            com.thinkup.expressad.videocommon.m.mm.o().n(this.mm + "_" + this.om + "_" + this.mo, false);
            Handler handler = this.o;
            if (handler != null) {
                if (this.o0m != null) {
                    handler.removeCallbacks(this.o0n);
                }
                Runnable runnable = this.o0m;
                if (runnable != null) {
                    this.o.removeCallbacks(runnable);
                }
            }
            try {
                o.C0600o c0600o = this.n0;
                if (c0600o != null) {
                    c0600o.o(false);
                }
                if (this.on != null) {
                    this.on.o(n.m(com.thinkup.expressad.foundation.oo.m.mm, i + "#" + str, null, this.no));
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.getLocalizedMessage();
                }
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            Object objValueOf = "";
            (sslError == null ? "" : Integer.valueOf(sslError.getPrimaryError())).toString();
            com.thinkup.expressad.videocommon.m.mm.o().n(this.mm + "_" + this.om + "_" + this.mo, false);
            Handler handler = this.o;
            if (handler != null) {
                if (this.o0m != null) {
                    handler.removeCallbacks(this.o0n);
                }
                Runnable runnable = this.o0m;
                if (runnable != null) {
                    this.o.removeCallbacks(runnable);
                }
            }
            try {
                o.C0600o c0600o = this.n0;
                if (c0600o != null) {
                    c0600o.o(false);
                }
                if (this.on != null) {
                    StringBuilder sb = new StringBuilder("onReceivedSslError:");
                    if (sslError != null) {
                        objValueOf = Integer.valueOf(sslError.getPrimaryError());
                    }
                    sb.append(objValueOf);
                    this.on.o(n.m(com.thinkup.expressad.foundation.oo.m.mm, sb.toString(), null, this.no));
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.getLocalizedMessage();
                }
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) {
            Handler handler;
            Runnable runnable;
            Runnable runnable2;
            super.readyState(webView, i);
            Handler handler2 = this.o;
            if (handler2 != null && (runnable2 = this.o0m) != null) {
                handler2.removeCallbacks(runnable2);
            }
            Handler handler3 = this.o;
            if (handler3 != null && (runnable = this.o0n) != null) {
                handler3.removeCallbacks(runnable);
            }
            if (this.o0o) {
                return;
            }
            if (i == 1) {
                Runnable runnable3 = this.m;
                if (runnable3 != null && (handler = this.o) != null) {
                    handler.removeCallbacks(runnable3);
                }
                com.thinkup.expressad.videocommon.m.mm.o().n(this.mm + "_" + this.om + "_" + this.mo, true);
                o.C0600o c0600o = this.n0;
                if (c0600o != null) {
                    c0600o.o(true);
                }
                if (this.n) {
                    if (this.oo) {
                        com.thinkup.expressad.videocommon.o.o(287, this.no.non(), this.n0);
                    } else {
                        com.thinkup.expressad.videocommon.o.m(287, this.no.non(), this.n0);
                    }
                } else if (this.oo) {
                    com.thinkup.expressad.videocommon.o.o(94, this.no.non(), this.n0);
                } else {
                    com.thinkup.expressad.videocommon.o.m(94, this.no.non(), this.n0);
                }
                mm mmVar = this.on;
                if (mmVar != null) {
                    mmVar.o();
                }
            } else if (this.on != null) {
                this.on.o(n.m(com.thinkup.expressad.foundation.oo.m.mm, "readyState:".concat(String.valueOf(i)), null, this.no));
            }
            this.o0o = true;
        }
    }

    public interface mo {
        void o(com.thinkup.expressad.foundation.oo.n nVar);

        void o(String str, String str2, String str3);
    }

    /* renamed from: com.thinkup.expressad.reward.o.n$n */
    public interface InterfaceC0584n {
        void o(String str, String str2, String str3, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList);

        void o(CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, com.thinkup.expressad.foundation.oo.n nVar);
    }

    public static class n0 extends com.thinkup.expressad.atsignalcommon.m.m {
        private final boolean m = false;
        private final com.thinkup.expressad.foundation.o0.o0 m0;
        private String mm;
        private boolean mn;
        private boolean mo;
        private final WindVaneWebView n;
        private boolean n0;
        private String o;
        private final String om;
        private final o.C0600o on;
        private final String oo;

        public n0(String str, WindVaneWebView windVaneWebView, String str2, String str3, o.C0600o c0600o, com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z, String str4) {
            this.n = windVaneWebView;
            this.oo = str2;
            this.om = str3;
            this.on = c0600o;
            this.m0 = o0Var;
            this.o = str;
            this.mo = z;
            this.mm = str4;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) throws JSONException {
            if (this.mn) {
                return;
            }
            if (!str.contains("wfr=1")) {
                if (this.n != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", this.o);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "");
                        jSONObject.put("data", jSONObject2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) this.n, "componentReact", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    } catch (Exception e) {
                        if (com.thinkup.expressad.m.o) {
                            e.getLocalizedMessage();
                        }
                    }
                }
                com.thinkup.expressad.videocommon.m.mm.o().n(this.om + "_" + this.mm + "_" + this.oo, true);
                o.C0600o c0600o = this.on;
                if (c0600o != null) {
                    c0600o.o(true);
                }
                String str2 = this.om + "_" + this.m0.on00() + "_" + this.m0.noo() + "_" + this.oo;
                if (this.m) {
                    if (this.m0.on0()) {
                        com.thinkup.expressad.videocommon.o.o(287, this.m0.non(), this.on);
                    } else {
                        com.thinkup.expressad.videocommon.o.o(str2, this.on, false, this.mo);
                    }
                } else if (this.m0.on0()) {
                    com.thinkup.expressad.videocommon.o.o(94, this.m0.non(), this.on);
                } else {
                    com.thinkup.expressad.videocommon.o.o(str2, this.on, false, this.mo);
                }
            }
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(webView);
            this.mn = true;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
            com.thinkup.expressad.videocommon.m.mm.o().n(this.om + "_" + this.mm + "_" + this.oo, false);
            o.C0600o c0600o = this.on;
            if (c0600o != null) {
                c0600o.o(false);
            }
            if (this.n != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.o);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", 2);
                    jSONObject2.put("error", str);
                    jSONObject.put("data", jSONObject2);
                    com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                    com.thinkup.core.express.o0.o.o((WebView) this.n, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.getLocalizedMessage();
                    }
                }
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) throws JSONException {
            if (this.n0) {
                return;
            }
            if (this.n != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", this.o);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    jSONObject2.put("error", "");
                    jSONObject.put("data", jSONObject2);
                    com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                    com.thinkup.core.express.o0.o.o((WebView) this.n, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.getLocalizedMessage();
                    }
                }
            }
            String str = this.om + "_" + this.m0.on00() + "_" + this.m0.noo() + "_" + this.oo;
            if (i == 1) {
                com.thinkup.expressad.videocommon.m.mm.o().n(this.om + "_" + this.mm + "_" + this.oo, true);
                o.C0600o c0600o = this.on;
                if (c0600o != null) {
                    c0600o.o(true);
                }
                if (this.m) {
                    if (this.m0.on0()) {
                        com.thinkup.expressad.videocommon.o.o(str, this.on, false, this.mo);
                    } else {
                        com.thinkup.expressad.videocommon.o.o(str, this.on, false, this.mo);
                    }
                } else if (this.m0.on0()) {
                    com.thinkup.expressad.videocommon.o.o(str, this.on, false, this.mo);
                } else {
                    com.thinkup.expressad.videocommon.o.o(str, this.on, false, this.mo);
                }
            } else {
                com.thinkup.expressad.videocommon.m.mm.o().n(this.om + "_" + this.mm + "_" + this.oo, false);
                o.C0600o c0600o2 = this.on;
                if (c0600o2 != null) {
                    c0600o2.o(false);
                }
            }
            this.n0 = true;
        }
    }

    public static final class no {
        private static final n o = new n((byte) 0);

        private no() {
        }
    }

    public static class o {
        boolean m;
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> m0;
        CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> mo;
        int n;
        boolean o;
        int o0;
        String om;
        int on;
        String oo;

        public o(boolean z, boolean z2, int i, int i2, String str, String str2, int i3, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
            this.o = z;
            this.m = z2;
            this.n = i;
            this.o0 = i2;
            this.oo = str;
            this.om = str2;
            this.on = i3;
            this.m0 = copyOnWriteArrayList;
            this.mo = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        }
    }

    public static final class o0 implements on.m {
        public static final int m = 313;
        public static final int n = 859;
        public static final int o = 497;
        private final String m0;
        private mo mm;
        private Handler mn;
        private com.thinkup.expressad.foundation.o0.o0 mo;
        private List<com.thinkup.expressad.foundation.o0.o0> n0;
        private final String om;
        private final String on;
        private int oo;
        private boolean o0 = false;
        private final long no = System.currentTimeMillis();

        public o0(int i, String str, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var, mo moVar, Handler handler, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
            this.oo = i;
            this.om = str;
            this.on = str2;
            this.m0 = str3;
            this.mo = o0Var;
            this.mm = moVar;
            this.mn = handler;
            this.n0 = copyOnWriteArrayList;
        }

        public final void o(boolean z) {
            this.o0 = z;
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
            com.thinkup.expressad.videocommon.m.mm.o().m(str, true);
            int i = this.oo;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.on);
                bundle.putString(com.thinkup.expressad.m.omm, this.om);
                bundle.putString("request_id", this.m0);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.mn.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.on);
                bundle2.putString(com.thinkup.expressad.m.omm, this.om);
                bundle2.putString("request_id", this.m0);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.mn.sendMessage(messageObtain2);
                if (this.o0) {
                    System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 105;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.on);
            bundle3.putString(com.thinkup.expressad.m.omm, this.om);
            bundle3.putString("request_id", this.m0);
            messageObtain3.setData(bundle3);
            this.mn.sendMessage(messageObtain3);
            mo moVar = this.mm;
            if (moVar != null) {
                moVar.o(this.om, this.on, this.m0);
            }
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
            com.thinkup.expressad.videocommon.m.mm.o().m(str, false);
            int i = this.oo;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 201;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.on);
                bundle.putString(com.thinkup.expressad.m.omm, this.om);
                bundle.putString("request_id", this.m0);
                bundle.putString("url", str);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str2);
                messageObtain.setData(bundle);
                this.mn.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.on);
                bundle2.putString(com.thinkup.expressad.m.omm, this.om);
                bundle2.putString("request_id", this.m0);
                bundle2.putString("url", str);
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str2);
                messageObtain2.setData(bundle2);
                this.mn.sendMessage(messageObtain2);
                if (this.o0) {
                    System.currentTimeMillis();
                    return;
                }
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 205;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.on);
            bundle3.putString(com.thinkup.expressad.m.omm, this.om);
            bundle3.putString("request_id", this.m0);
            bundle3.putString(PglCryptUtils.KEY_MESSAGE, str2);
            messageObtain3.setData(bundle3);
            this.mn.sendMessage(messageObtain3);
            mo moVar = this.mm;
            if (moVar != null) {
                try {
                    moVar.o(n.m(com.thinkup.expressad.foundation.oo.m.on, str2, null, null));
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }
    }

    public static final class on implements on.o0 {
        public static final int m = 859;
        public static final int n = 313;
        public static final int o = 497;
        public static final int o0 = 502;
        private String m0;
        private com.thinkup.expressad.foundation.o0.o0 mm;
        private int mn;
        private String mo;
        private Handler n0;
        private List<com.thinkup.expressad.foundation.o0.o0> nm;
        private mo no;
        private Context om;
        private String on;
        private boolean oo = false;
        private long nn = System.currentTimeMillis();

        public on(Context context, String str, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var, int i, Handler handler, mo moVar, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
            this.om = context;
            this.m0 = str;
            this.on = str2;
            this.mo = str3;
            this.mm = o0Var;
            this.mn = i;
            this.n0 = handler;
            this.no = moVar;
            this.nm = copyOnWriteArrayList;
        }

        public final void o(boolean z) {
            this.oo = z;
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
            com.thinkup.expressad.videocommon.m.mm.o().m(str, true);
            System.currentTimeMillis();
            int i = this.mn;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.on);
                bundle.putString(com.thinkup.expressad.m.omm, this.m0);
                bundle.putString("request_id", this.mo);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                this.n0.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 101;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.on);
                bundle2.putString(com.thinkup.expressad.m.omm, this.m0);
                bundle2.putString("request_id", this.mo);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                this.n0.sendMessage(messageObtain2);
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 103;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.on);
            bundle3.putString(com.thinkup.expressad.m.omm, this.m0);
            bundle3.putString("request_id", this.mo);
            messageObtain3.setData(bundle3);
            this.n0.sendMessage(messageObtain3);
            mo moVar = this.no;
            if (moVar != null) {
                moVar.o(this.m0, this.on, this.mo);
            }
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
            com.thinkup.expressad.videocommon.m.mm.o().m(str2, false);
            System.currentTimeMillis();
            int i = this.mn;
            if (i == 313) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 101;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", this.on);
                bundle.putString(com.thinkup.expressad.m.omm, this.m0);
                bundle.putString("request_id", this.mo);
                bundle.putString("url", str2);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain.setData(bundle);
                this.n0.sendMessage(messageObtain);
                return;
            }
            if (i == 497) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 201;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", this.on);
                bundle2.putString(com.thinkup.expressad.m.omm, this.m0);
                bundle2.putString("request_id", this.mo);
                bundle2.putString("url", str2);
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain2.setData(bundle2);
                this.n0.sendMessage(messageObtain2);
                return;
            }
            if (i != 859) {
                return;
            }
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 203;
            Bundle bundle3 = new Bundle();
            bundle3.putString("unit_id", this.on);
            bundle3.putString(com.thinkup.expressad.m.omm, this.m0);
            bundle3.putString("request_id", this.mo);
            bundle3.putString("url", str2);
            bundle3.putString(PglCryptUtils.KEY_MESSAGE, str);
            messageObtain3.setData(bundle3);
            this.n0.sendMessage(messageObtain3);
            mo moVar = this.no;
            if (moVar != null) {
                try {
                    moVar.o(n.m(com.thinkup.expressad.foundation.oo.m.on, "", null, null));
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }
    }

    public /* synthetic */ n(byte b) {
        this();
    }

    private static String n(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static int o0(int i) {
        return i != 200 ? i != 201 ? i != 203 ? i != 205 ? com.thinkup.expressad.foundation.oo.m.om0 : com.thinkup.expressad.foundation.oo.m.om : com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.m0 : com.thinkup.expressad.foundation.oo.m.oo;
    }

    private static /* synthetic */ int oo(int i) {
        return i != 200 ? i != 201 ? i != 203 ? i != 205 ? com.thinkup.expressad.foundation.oo.m.om0 : com.thinkup.expressad.foundation.oo.m.om : com.thinkup.expressad.foundation.oo.m.on : com.thinkup.expressad.foundation.oo.m.m0 : com.thinkup.expressad.foundation.oo.m.oo;
    }

    private n() {
        this.om = "local_rid";
        this.on = "down_type";
        this.m0 = com.thinkup.expressad.foundation.on.on.o.m.o0mn;
        this.om0 = new ArrayList(6);
        HandlerThread handlerThread = new HandlerThread("mb-reward-load-thread");
        o0 = new HashMap();
        handlerThread.start();
        this.m = new m0(handlerThread.getLooper());
        this.n = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String m(int i) {
        if (i == 200) {
            return "video";
        }
        if (i == 201) {
            return "zip/html";
        }
        if (i == 203) {
            return "temp";
        }
        if (i != 205) {
            return "unknown";
        }
        return "tpl";
    }

    public static n o() {
        return no.o;
    }

    public final synchronized void o(Context context, boolean z, int i, boolean z2, int i2, String str, String str2, String str3, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, InterfaceC0584n interfaceC0584n, mo moVar) {
        String str4 = str2 + "_" + str3;
        o0.put(str4, new o(z, z2, i, copyOnWriteArrayList.size(), str2, str3, i2, copyOnWriteArrayList));
        this.m.o(str2, str3, interfaceC0584n);
        this.m.o(context);
        this.m.o(str4, copyOnWriteArrayList);
        this.m.post(new Runnable() { // from class: com.thinkup.expressad.reward.o.n.1
            final /* synthetic */ Context m;
            final /* synthetic */ String n;
            final /* synthetic */ CopyOnWriteArrayList o;
            final /* synthetic */ int o0;
            final /* synthetic */ String om;
            final /* synthetic */ mo on;
            final /* synthetic */ String oo;

            public AnonymousClass1(CopyOnWriteArrayList copyOnWriteArrayList2, Context context2, String str22, int i22, String str5, String str32, mo moVar2) {
                copyOnWriteArrayList = copyOnWriteArrayList2;
                context = context2;
                str = str22;
                i = i22;
                str = str5;
                str = str32;
                moVar = moVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                /*
                    Method dump skipped, instructions count: 663
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.reward.o.n.AnonymousClass1.run():void");
            }
        });
    }

    private synchronized void n() {
    }

    public static final class oo implements com.thinkup.expressad.foundation.on.o0.n {
        public static final int m = 1;
        public static final int o = 0;
        private com.thinkup.expressad.foundation.o0.o0 m0;
        private Handler n;
        private int o0;
        private String om;
        private String on;
        private String oo;

        public oo(Handler handler, int i, String str, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.n = handler;
            this.o0 = i;
            this.om = str;
            this.oo = str2;
            this.on = str3;
            this.m0 = o0Var;
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(Bitmap bitmap, String str) {
            com.thinkup.expressad.videocommon.m.mm.o();
            com.thinkup.expressad.videocommon.m.mm.n(str);
            Message messageObtain = Message.obtain();
            messageObtain.what = this.o0 == 0 ? 102 : 104;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.oo);
            bundle.putString(com.thinkup.expressad.m.omm, this.om);
            bundle.putString("request_id", this.on);
            messageObtain.setData(bundle);
            this.n.sendMessage(messageObtain);
        }

        @Override // com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = this.o0 == 0 ? 202 : 204;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.oo);
            bundle.putString(com.thinkup.expressad.m.omm, this.om);
            bundle.putString("request_id", this.on);
            messageObtain.setData(bundle);
            this.n.sendMessage(messageObtain);
        }
    }

    public static com.thinkup.expressad.foundation.oo.n m(int i, String str, Throwable th, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.foundation.oo.n nVar = new com.thinkup.expressad.foundation.oo.n(i);
        nVar.o(th);
        nVar.o(str);
        nVar.o(o0Var);
        return nVar;
    }

    public static final class om implements com.thinkup.expressad.videocommon.o0.n {
        private final String m;
        private final String n;
        private Handler o;
        private final String o0;

        public om(Handler handler, String str, String str2, String str3) {
            this.o = handler;
            this.n = str;
            this.m = str2;
            this.o0 = str3;
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str) {
            com.thinkup.expressad.videocommon.m.mm.o().o(str, true);
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.m);
            bundle.putString(com.thinkup.expressad.m.omm, this.n);
            bundle.putString("request_id", this.o0);
            bundle.putString("url", str);
            messageObtain.setData(bundle);
            this.o.sendMessage(messageObtain);
        }

        @Override // com.thinkup.expressad.videocommon.o0.n
        public final void o(String str, String str2) {
            com.thinkup.expressad.videocommon.m.mm.o().o(str2, false);
            Message messageObtain = Message.obtain();
            messageObtain.what = 200;
            Bundle bundle = new Bundle();
            bundle.putString("unit_id", this.m);
            bundle.putString(com.thinkup.expressad.m.omm, this.n);
            bundle.putString("request_id", this.o0);
            bundle.putString("url", str2);
            bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
            messageObtain.setData(bundle);
            this.o.sendMessage(messageObtain);
        }
    }

    private void o(Context context, String str, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var, String str4, mo moVar, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || o0Var.m0n()) {
            return;
        }
        if (str4.contains(".zip") && str4.contains("md5filename")) {
            boolean zIsEmpty = TextUtils.isEmpty(com.thinkup.expressad.videocommon.m.on.o().m(str4));
            try {
                on onVar = new on(context, str, str2, str3, o0Var, 497, this.m, moVar, copyOnWriteArrayList);
                onVar.o(zIsEmpty);
                com.thinkup.expressad.videocommon.m.on.o().m(str4, (on.o) onVar);
                return;
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.getLocalizedMessage();
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(com.thinkup.expressad.videocommon.m.m0.o().n(str4));
        try {
            o0 o0Var2 = new o0(497, str, str2, str3, o0Var, moVar, this.m, copyOnWriteArrayList);
            o0Var2.o(zIsEmpty2);
            com.thinkup.expressad.videocommon.m.on.o().m(str4, o0Var2);
        } catch (Exception e2) {
            if (com.thinkup.expressad.m.o) {
                e2.getLocalizedMessage();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.reward.o.n$2 */
    public class AnonymousClass2 implements on.o0 {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;
        final /* synthetic */ mo o0;

        public AnonymousClass2(String str, String str2, String str3, mo moVar) {
            str = str;
            str = str2;
            str = str3;
            moVar = moVar;
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
            try {
                com.thinkup.expressad.videocommon.m.mm.o().m(str, true);
                Message messageObtain = Message.obtain();
                messageObtain.what = 105;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", str);
                bundle.putString(com.thinkup.expressad.m.omm, str);
                bundle.putString("request_id", str);
                bundle.putString("url", str);
                messageObtain.setData(bundle);
                n.this.m.sendMessage(messageObtain);
                mo moVar = moVar;
                if (moVar != null) {
                    moVar.o(str, str, str);
                }
            } catch (Exception e) {
                com.thinkup.expressad.videocommon.m.mm.o().m(str, false);
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 205;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", str);
                bundle2.putString(com.thinkup.expressad.m.omm, str);
                bundle2.putString("request_id", str);
                bundle2.putString("url", str);
                messageObtain2.setData(bundle2);
                n.this.m.sendMessage(messageObtain2);
                mo moVar2 = moVar;
                if (moVar2 != null) {
                    moVar2.o(n.m(com.thinkup.expressad.foundation.oo.m.om, "", e, null));
                }
            }
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
            try {
                com.thinkup.expressad.videocommon.m.mm.o().m(str2, false);
                Message messageObtain = Message.obtain();
                messageObtain.what = 205;
                Bundle bundle = new Bundle();
                bundle.putString("unit_id", str);
                bundle.putString(com.thinkup.expressad.m.omm, str);
                bundle.putString("request_id", str);
                bundle.putString("url", str2);
                bundle.putString(PglCryptUtils.KEY_MESSAGE, str);
                messageObtain.setData(bundle);
                n.this.m.sendMessage(messageObtain);
                mo moVar = moVar;
                if (moVar != null) {
                    try {
                        moVar.o(n.m(com.thinkup.expressad.foundation.oo.m.om, "", null, null));
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            } catch (Exception e2) {
                com.thinkup.expressad.videocommon.m.mm.o().m(str2, false);
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 105;
                Bundle bundle2 = new Bundle();
                bundle2.putString("unit_id", str);
                bundle2.putString(com.thinkup.expressad.m.omm, str);
                bundle2.putString("request_id", str);
                bundle2.putString("url", str2);
                bundle2.putString(PglCryptUtils.KEY_MESSAGE, e2.getMessage());
                messageObtain2.setData(bundle2);
                n.this.m.sendMessage(messageObtain2);
                mo moVar2 = moVar;
                if (moVar2 != null) {
                    try {
                        moVar2.o(n.m(com.thinkup.expressad.foundation.oo.m.om, "", e2, null));
                    } catch (Exception e3) {
                        e3.getMessage();
                    }
                }
                if (com.thinkup.expressad.m.o) {
                    e2.getLocalizedMessage();
                }
            }
        }
    }

    public final synchronized void o(Context context, com.thinkup.expressad.foundation.o0.o0 o0Var, String str, String str2, String str3, mo moVar) throws Throwable {
        Throwable th;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.m.o(context);
            if (o0Var != null) {
                try {
                    String strO0m0 = o0Var.o0m0();
                    if (o0Var.mm()) {
                        com.thinkup.expressad.videocommon.m.mm.o().m(strO0m0, true);
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 105;
                        Bundle bundle = new Bundle();
                        bundle.putString("unit_id", str2);
                        bundle.putString(com.thinkup.expressad.m.omm, str);
                        bundle.putString("request_id", str3);
                        bundle.putString("url", strO0m0);
                        messageObtain.setData(bundle);
                        this.m.sendMessage(messageObtain);
                        moVar.o(str, str2, str3);
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
            if (o0Var != null && !TextUtils.isEmpty(o0Var.o0m0())) {
                try {
                    try {
                        com.thinkup.expressad.videocommon.m.on.o().m(o0Var.o0m0(), (on.o) new on.o0() { // from class: com.thinkup.expressad.reward.o.n.2
                            final /* synthetic */ String m;
                            final /* synthetic */ String n;
                            final /* synthetic */ String o;
                            final /* synthetic */ mo o0;

                            public AnonymousClass2(String str22, String str4, String str32, mo moVar2) {
                                str = str22;
                                str = str4;
                                str = str32;
                                moVar = moVar2;
                            }

                            @Override // com.thinkup.expressad.videocommon.m.on.o
                            public final void o(String str4) {
                                try {
                                    com.thinkup.expressad.videocommon.m.mm.o().m(str4, true);
                                    Message messageObtain2 = Message.obtain();
                                    messageObtain2.what = 105;
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("unit_id", str);
                                    bundle2.putString(com.thinkup.expressad.m.omm, str);
                                    bundle2.putString("request_id", str);
                                    bundle2.putString("url", str4);
                                    messageObtain2.setData(bundle2);
                                    n.this.m.sendMessage(messageObtain2);
                                    mo moVar2 = moVar;
                                    if (moVar2 != null) {
                                        moVar2.o(str, str, str);
                                    }
                                } catch (Exception e) {
                                    com.thinkup.expressad.videocommon.m.mm.o().m(str4, false);
                                    Message messageObtain22 = Message.obtain();
                                    messageObtain22.what = 205;
                                    Bundle bundle22 = new Bundle();
                                    bundle22.putString("unit_id", str);
                                    bundle22.putString(com.thinkup.expressad.m.omm, str);
                                    bundle22.putString("request_id", str);
                                    bundle22.putString("url", str4);
                                    messageObtain22.setData(bundle22);
                                    n.this.m.sendMessage(messageObtain22);
                                    mo moVar22 = moVar;
                                    if (moVar22 != null) {
                                        moVar22.o(n.m(com.thinkup.expressad.foundation.oo.m.om, "", e, null));
                                    }
                                }
                            }

                            @Override // com.thinkup.expressad.videocommon.m.on.o
                            public final void o(String str4, String str22) {
                                try {
                                    com.thinkup.expressad.videocommon.m.mm.o().m(str22, false);
                                    Message messageObtain2 = Message.obtain();
                                    messageObtain2.what = 205;
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("unit_id", str);
                                    bundle2.putString(com.thinkup.expressad.m.omm, str);
                                    bundle2.putString("request_id", str);
                                    bundle2.putString("url", str22);
                                    bundle2.putString(PglCryptUtils.KEY_MESSAGE, str4);
                                    messageObtain2.setData(bundle2);
                                    n.this.m.sendMessage(messageObtain2);
                                    mo moVar2 = moVar;
                                    if (moVar2 != null) {
                                        try {
                                            moVar2.o(n.m(com.thinkup.expressad.foundation.oo.m.om, "", null, null));
                                        } catch (Exception e) {
                                            e.getMessage();
                                        }
                                    }
                                } catch (Exception e2) {
                                    com.thinkup.expressad.videocommon.m.mm.o().m(str22, false);
                                    Message messageObtain22 = Message.obtain();
                                    messageObtain22.what = 105;
                                    Bundle bundle22 = new Bundle();
                                    bundle22.putString("unit_id", str);
                                    bundle22.putString(com.thinkup.expressad.m.omm, str);
                                    bundle22.putString("request_id", str);
                                    bundle22.putString("url", str22);
                                    bundle22.putString(PglCryptUtils.KEY_MESSAGE, e2.getMessage());
                                    messageObtain22.setData(bundle22);
                                    n.this.m.sendMessage(messageObtain22);
                                    mo moVar22 = moVar;
                                    if (moVar22 != null) {
                                        try {
                                            moVar22.o(n.m(com.thinkup.expressad.foundation.oo.m.om, "", e2, null));
                                        } catch (Exception e3) {
                                            e3.getMessage();
                                        }
                                    }
                                    if (com.thinkup.expressad.m.o) {
                                        e2.getLocalizedMessage();
                                    }
                                }
                            }
                        });
                    } catch (Exception e) {
                        e = e;
                        Exception exc = e;
                        if (com.thinkup.expressad.m.o) {
                            exc.getLocalizedMessage();
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized void o(boolean z, Handler handler, boolean z2, boolean z3, WindVaneWebView windVaneWebView, String str, int i, com.thinkup.expressad.foundation.o0.o0 o0Var, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, String str2, String str3, String str4, String str5, com.thinkup.expressad.videocommon.oo.o0 o0Var2, mm mmVar) {
        com.thinkup.expressad.video.signal.o.mm mmVar2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (oom.oo(str)) {
                mmVar.o();
                return;
            }
            new HashMap().put("type", "2");
            o.C0600o c0600o = new o.C0600o();
            try {
                WindVaneWebView windVaneWebView2 = new WindVaneWebView(o0n.m().on());
                if (o0Var != null) {
                    windVaneWebView2.setLocalRequestId(com.thinkup.expressad.foundation.o0.o0.nom());
                }
                windVaneWebView2.setTempTypeForMetrics(2);
                c0600o.o(windVaneWebView2);
                if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                    mmVar2 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var, copyOnWriteArrayList);
                } else {
                    mmVar2 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var);
                }
                com.thinkup.expressad.video.signal.o.mm mmVar3 = mmVar2;
                mmVar3.o(i);
                mmVar3.o(str4);
                mmVar3.o(o0Var2);
                mmVar3.m(z);
                windVaneWebView2.setWebViewListener(new mn(handler, null, z2, z3, str5, mmVar, windVaneWebView, str, str3, str4, c0600o, o0Var, copyOnWriteArrayList, jCurrentTimeMillis));
                windVaneWebView2.setObject(mmVar3);
                windVaneWebView2.loadUrl(str2);
                windVaneWebView2.setRid(str5);
            } catch (Exception unused) {
                c0600o.o(true);
                com.thinkup.expressad.videocommon.m.mm.o().n(str4 + "_" + str5 + "_" + str, true);
                mmVar.o();
            } catch (Throwable unused2) {
                c0600o.o(true);
                com.thinkup.expressad.videocommon.m.mm.o().n(str4 + "_" + str5 + "_" + str, true);
                mmVar.o();
            }
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.getLocalizedMessage();
            }
            mmVar.o(m(com.thinkup.expressad.foundation.oo.m.mm, "", e, o0Var));
        }
    }

    public final synchronized void o(boolean z, Handler handler, boolean z2, boolean z3, String str, String str2, String str3, String str4, int i, com.thinkup.expressad.foundation.o0.o0 o0Var, CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayList, String str5, String str6, com.thinkup.expressad.videocommon.oo.o0 o0Var2, mm mmVar) {
        com.thinkup.expressad.video.signal.o.mm mmVar2;
        this.oo = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.oo = false;
        if (oom.oo(str4)) {
            mmVar.o();
            return;
        }
        try {
            o.C0600o c0600o = new o.C0600o();
            WindVaneWebView windVaneWebView = new WindVaneWebView(o0n.m().on());
            if (o0Var != null) {
                windVaneWebView.setLocalRequestId(com.thinkup.expressad.foundation.o0.o0.nom());
            }
            windVaneWebView.setTempTypeForMetrics(1);
            c0600o.o(windVaneWebView);
            com.thinkup.expressad.video.bt.o.n.o();
            String strM = com.thinkup.expressad.video.bt.o.n.m();
            com.thinkup.expressad.video.bt.o.n.o();
            String strM2 = com.thinkup.expressad.video.bt.o.n.m();
            c0600o.o(strM2);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO = com.thinkup.expressad.videocommon.m.n.o().o(str3);
                if (copyOnWriteArrayListO != null && copyOnWriteArrayListO.size() > 0) {
                    for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
                        com.thinkup.expressad.foundation.o0.o0 o0Var3 = copyOnWriteArrayList.get(i2);
                        for (com.thinkup.expressad.foundation.o0.o0 o0Var4 : copyOnWriteArrayListO) {
                            if (o0Var4.on00().equals(o0Var3.on00()) && o0Var4.noo().equals(o0Var3.noo())) {
                                o0Var3.o0mn();
                                copyOnWriteArrayList.set(i2, o0Var3);
                            }
                        }
                    }
                }
                mmVar2 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var, copyOnWriteArrayList);
            } else {
                mmVar2 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var);
            }
            mmVar2.o(i);
            mmVar2.o(str6);
            mmVar2.n(strM2);
            mmVar2.o0(strM);
            mmVar2.o00();
            mmVar2.o(o0Var2);
            mmVar2.m(z);
            windVaneWebView.setWebViewListener(new m(z, handler, null, z2, z3, i, str4, str2, str3, str, c0600o, o0Var, copyOnWriteArrayList, o0Var2, mmVar, jCurrentTimeMillis));
            windVaneWebView.setObject(mmVar2);
            windVaneWebView.loadUrl(str5);
            windVaneWebView.setRid(str);
            TUBTRootLayout tUBTRootLayout = new TUBTRootLayout(o0n.m().on());
            tUBTRootLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            tUBTRootLayout.setInstanceId(strM);
            tUBTRootLayout.setUnitId(str3);
            TUBTLayout tUBTLayout = new TUBTLayout(o0n.m().on());
            tUBTLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            tUBTLayout.setInstanceId(strM2);
            tUBTLayout.setUnitId(str3);
            tUBTLayout.setWebView(windVaneWebView);
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(str3, str);
            linkedHashMapM.put(strM2, tUBTLayout);
            linkedHashMapM.put(strM, tUBTRootLayout);
            tUBTRootLayout.addView(tUBTLayout, new FrameLayout.LayoutParams(-1, -1));
        } catch (Exception e) {
            mmVar.o(m(com.thinkup.expressad.foundation.oo.m.mo, "", e, o0Var));
            if (com.thinkup.expressad.m.o) {
                e.getLocalizedMessage();
            }
        }
    }

    private void o(boolean z, WindVaneWebView windVaneWebView, com.thinkup.expressad.foundation.o0.o0 o0Var, List<com.thinkup.expressad.foundation.o0.o0> list, com.thinkup.expressad.videocommon.oo.o0 o0Var2, String str, String str2, int i) throws JSONException {
        if (windVaneWebView != null) {
            if (o0Var != null && o0Var2 != null && o0Var.mm0() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(o0Var.mm0().oo())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e) {
                        if (com.thinkup.expressad.m.o) {
                            e.getLocalizedMessage();
                            return;
                        }
                        return;
                    }
                }
                if (TextUtils.isEmpty(o0Var.mm0().oo()) || !o0Var.mm0().oo().contains("cmpt=1")) {
                    new Handler(Looper.getMainLooper()).postDelayed(new AnonymousClass3(z, windVaneWebView, o0Var, list, str, o0Var2, str2), i * 1000);
                    return;
                }
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.getLocalizedMessage();
                }
            }
        }
    }

    private static void o(boolean z, WindVaneWebView windVaneWebView, String str, int i, com.thinkup.expressad.foundation.o0.o0 o0Var, List<com.thinkup.expressad.foundation.o0.o0> list, String str2, String str3, com.thinkup.expressad.videocommon.oo.o0 o0Var2, String str4, boolean z2) {
        com.thinkup.expressad.video.signal.o.mm mmVar;
        String strNoo;
        try {
            o.C0600o c0600o = new o.C0600o();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(o0n.m().on());
            if (o0Var != null) {
                windVaneWebView2.setLocalRequestId(com.thinkup.expressad.foundation.o0.o0.nom());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            c0600o.o(windVaneWebView2);
            String strNoo2 = "";
            if (list != null && list.size() > 0) {
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO = com.thinkup.expressad.videocommon.m.n.o().o(str3);
                if (copyOnWriteArrayListO != null && copyOnWriteArrayListO.size() > 0) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        com.thinkup.expressad.foundation.o0.o0 o0Var3 = list.get(i2);
                        for (com.thinkup.expressad.foundation.o0.o0 o0Var4 : copyOnWriteArrayListO) {
                            if (o0Var4.on00().equals(o0Var3.on00()) && o0Var4.noo().equals(o0Var3.noo())) {
                                o0Var3.o0mn();
                                list.set(i2, o0Var3);
                            }
                        }
                    }
                }
                com.thinkup.expressad.video.signal.o.mm mmVar2 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var, list);
                strNoo = list.get(0).noo();
                mmVar = mmVar2;
            } else {
                com.thinkup.expressad.video.signal.o.mm mmVar3 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var);
                if (o0Var != null) {
                    strNoo2 = o0Var.noo();
                }
                mmVar = mmVar3;
                strNoo = strNoo2;
            }
            mmVar.o(i);
            mmVar.o(str3);
            mmVar.n(str4);
            mmVar.o(o0Var2);
            mmVar.m(z);
            windVaneWebView2.setWebViewListener(new n0(str4, windVaneWebView, str, str3, c0600o, o0Var, z2, strNoo));
            windVaneWebView2.setObject(mmVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(strNoo);
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.getLocalizedMessage();
            }
        }
    }

    private static int o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var != null) {
            try {
                if (o0Var.oo0m() != null) {
                    return o0Var.oo0m().o;
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return 0;
    }

    public static /* synthetic */ void o(n nVar, Context context, String str, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var, String str4, mo moVar, CopyOnWriteArrayList copyOnWriteArrayList) {
        if (TextUtils.isEmpty(str4) || o0Var.m0n()) {
            return;
        }
        if (str4.contains(".zip") && str4.contains("md5filename")) {
            boolean zIsEmpty = TextUtils.isEmpty(com.thinkup.expressad.videocommon.m.on.o().m(str4));
            try {
                on onVar = new on(context, str, str2, str3, o0Var, 497, nVar.m, moVar, copyOnWriteArrayList);
                onVar.o(zIsEmpty);
                com.thinkup.expressad.videocommon.m.on.o().m(str4, (on.o) onVar);
                return;
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    e.getLocalizedMessage();
                    return;
                }
                return;
            }
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(com.thinkup.expressad.videocommon.m.m0.o().n(str4));
        try {
            o0 o0Var2 = new o0(497, str, str2, str3, o0Var, moVar, nVar.m, copyOnWriteArrayList);
            o0Var2.o(zIsEmpty2);
            com.thinkup.expressad.videocommon.m.on.o().m(str4, o0Var2);
        } catch (Exception e2) {
            if (com.thinkup.expressad.m.o) {
                e2.getLocalizedMessage();
            }
        }
    }

    private static /* synthetic */ void o(n nVar, boolean z, WindVaneWebView windVaneWebView, com.thinkup.expressad.foundation.o0.o0 o0Var, List list, com.thinkup.expressad.videocommon.oo.o0 o0Var2, String str, String str2, int i) throws JSONException {
        if (windVaneWebView != null) {
            if (o0Var != null && o0Var2 != null && o0Var.mm0() != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(o0Var.mm0().oo())) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", str2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("result", 1);
                        jSONObject2.put("error", "data is null");
                        jSONObject.put("data", jSONObject2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        return;
                    } catch (Exception e) {
                        if (com.thinkup.expressad.m.o) {
                            e.getLocalizedMessage();
                            return;
                        }
                        return;
                    }
                }
                if (TextUtils.isEmpty(o0Var.mm0().oo()) || !o0Var.mm0().oo().contains("cmpt=1")) {
                    new Handler(Looper.getMainLooper()).postDelayed(nVar.new AnonymousClass3(z, windVaneWebView, o0Var, list, str, o0Var2, str2), i * 1000);
                    return;
                }
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", str2);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("result", 2);
                jSONObject4.put("error", "data is null");
                jSONObject3.put("data", jSONObject4);
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, "onSubPlayTemplateViewLoad", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (Exception e2) {
                if (com.thinkup.expressad.m.o) {
                    e2.getLocalizedMessage();
                }
            }
        }
    }

    private static /* synthetic */ void o(boolean z, WindVaneWebView windVaneWebView, String str, com.thinkup.expressad.foundation.o0.o0 o0Var, List list, String str2, String str3, com.thinkup.expressad.videocommon.oo.o0 o0Var2, String str4, boolean z2) {
        com.thinkup.expressad.video.signal.o.mm mmVar;
        String strNoo;
        try {
            o.C0600o c0600o = new o.C0600o();
            WindVaneWebView windVaneWebView2 = new WindVaneWebView(o0n.m().on());
            if (o0Var != null) {
                windVaneWebView2.setLocalRequestId(com.thinkup.expressad.foundation.o0.o0.nom());
            }
            windVaneWebView2.setTempTypeForMetrics(2);
            c0600o.o(windVaneWebView2);
            String strNoo2 = "";
            if (list != null && list.size() > 0) {
                CopyOnWriteArrayList<com.thinkup.expressad.foundation.o0.o0> copyOnWriteArrayListO = com.thinkup.expressad.videocommon.m.n.o().o(str3);
                if (copyOnWriteArrayListO != null && copyOnWriteArrayListO.size() > 0) {
                    for (int i = 0; i < list.size(); i++) {
                        com.thinkup.expressad.foundation.o0.o0 o0Var3 = (com.thinkup.expressad.foundation.o0.o0) list.get(i);
                        for (com.thinkup.expressad.foundation.o0.o0 o0Var4 : copyOnWriteArrayListO) {
                            if (o0Var4.on00().equals(o0Var3.on00()) && o0Var4.noo().equals(o0Var3.noo())) {
                                o0Var3.o0mn();
                                list.set(i, o0Var3);
                            }
                        }
                    }
                }
                com.thinkup.expressad.video.signal.o.mm mmVar2 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var, list);
                strNoo = ((com.thinkup.expressad.foundation.o0.o0) list.get(0)).noo();
                mmVar = mmVar2;
            } else {
                com.thinkup.expressad.video.signal.o.mm mmVar3 = new com.thinkup.expressad.video.signal.o.mm(null, o0Var);
                if (o0Var != null) {
                    strNoo2 = o0Var.noo();
                }
                mmVar = mmVar3;
                strNoo = strNoo2;
            }
            mmVar.o(0);
            mmVar.o(str3);
            mmVar.n(str4);
            mmVar.o(o0Var2);
            mmVar.m(z);
            windVaneWebView2.setWebViewListener(new n0(str4, windVaneWebView, str, str3, c0600o, o0Var, z2, strNoo));
            windVaneWebView2.setObject(mmVar);
            windVaneWebView2.loadUrl(str2);
            windVaneWebView2.setRid(strNoo);
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.getLocalizedMessage();
            }
        }
    }
}
