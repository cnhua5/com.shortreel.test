package com.thinkup.expressad.advanced.n;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedView;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedWebview;
import com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.m0.omn;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.on.o.om;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    protected TUNativeAdvancedView m;
    private com.thinkup.expressad.advanced.o0.n m0;
    private ImageView mn;
    private boolean mo;
    protected com.thinkup.expressad.advanced.o0.o0 n;
    private String n0;
    private boolean no;
    protected com.thinkup.expressad.foundation.o0.o0 o;
    protected com.thinkup.expressad.m.o o0;
    protected String oo;
    private String on = "NativeAdvancedShowManager";
    private int mm = -1;
    private View.OnClickListener nm = new View.OnClickListener() { // from class: com.thinkup.expressad.advanced.n.o.1
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (o.this.mo) {
                o.m(o.this);
            }
        }
    };
    public Handler om = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.advanced.n.o.2
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            com.thinkup.expressad.foundation.o0.o0 o0Var;
            TUNativeAdvancedView tUNativeAdvancedView;
            super.handleMessage(message);
            if (message.what == 2 && (o0Var = o.this.o) != null && o0Var.o0nn() && (tUNativeAdvancedView = o.this.m) != null) {
                tUNativeAdvancedView.getAdvancedNativeWebview();
            }
        }
    };
    private com.thinkup.expressad.advanced.o0.o nn = new com.thinkup.expressad.advanced.o0.o() { // from class: com.thinkup.expressad.advanced.n.o.3
        public AnonymousClass3() {
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void n() {
            String unused = o.this.on;
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(int i) {
            o.this.mm = i;
            TUNativeAdvancedView tUNativeAdvancedView = o.this.m;
            if (tUNativeAdvancedView != null) {
                tUNativeAdvancedView.changeCloseBtnState(i);
            }
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o0() {
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void oo() {
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o() {
            TUNativeAdvancedView tUNativeAdvancedView = o.this.m;
            if (tUNativeAdvancedView != null) {
                tUNativeAdvancedView.setVisibility(8);
            }
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            o.this.o(o0Var);
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(boolean z) {
            o oVar = o.this;
            if (oVar.n != null) {
                oVar.no = z;
            }
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(String str) {
            try {
                if (o.this.n != null) {
                    if (TextUtils.isEmpty(str)) {
                        o oVar = o.this;
                        oVar.n.o(oVar.o);
                    } else {
                        com.thinkup.expressad.foundation.o0.o0 o0VarM = com.thinkup.expressad.foundation.o0.o0.m(com.thinkup.expressad.foundation.o0.o0.o(o.this.o));
                        o0VarM.o00(str);
                        o.this.o(o0VarM);
                    }
                }
            } catch (Exception e) {
                String unused = o.this.on;
                e.getMessage();
            }
        }
    };

    /* renamed from: com.thinkup.expressad.advanced.n.o$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (o.this.mo) {
                o.m(o.this);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.o$2 */
    public class AnonymousClass2 extends Handler {
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            com.thinkup.expressad.foundation.o0.o0 o0Var;
            TUNativeAdvancedView tUNativeAdvancedView;
            super.handleMessage(message);
            if (message.what == 2 && (o0Var = o.this.o) != null && o0Var.o0nn() && (tUNativeAdvancedView = o.this.m) != null) {
                tUNativeAdvancedView.getAdvancedNativeWebview();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.o$4 */
    public class AnonymousClass4 implements com.thinkup.expressad.foundation.om.o {
        final /* synthetic */ TUNativeAdvancedView o;

        public AnonymousClass4(TUNativeAdvancedView tUNativeAdvancedView) {
            tUNativeAdvancedView = tUNativeAdvancedView;
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
            String string;
            o.this.o0();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = o.this.on;
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) tUNativeAdvancedView.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
            String string;
            o.this.o0();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = o.this.on;
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) tUNativeAdvancedView.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
            String string;
            o.this.oo();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = o.this.on;
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) tUNativeAdvancedView.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.o$5 */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ TUNativeAdvancedView m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

        public AnonymousClass5(com.thinkup.expressad.foundation.o0.o0 o0Var, TUNativeAdvancedView tUNativeAdvancedView) {
            o0Var = o0Var;
            tUNativeAdvancedView = tUNativeAdvancedView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o.this.o(o0Var, tUNativeAdvancedView, false);
        }
    }

    public o(Context context, String str, String str2) {
        this.oo = str2;
        this.n0 = str;
        if (this.mn == null) {
            ImageView imageView = new ImageView(context);
            this.mn = imageView;
            imageView.setPadding(oom.m(context, 2.0f), oom.m(context, 2.0f), oom.m(context, 2.0f), oom.m(context, 2.0f));
            Context contextOn = o0n.m().on();
            this.mn.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mn.getLayoutParams();
            this.mn.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(oom.m(contextOn, 29.0f), oom.m(contextOn, 16.0f)) : layoutParams);
            this.mn.setImageResource(mn.o(contextOn, "thinkup_native_advanced_close_icon", mn.n));
        }
    }

    private void m0() {
        if (this.o.n0o()) {
            return;
        }
        this.o.n(true);
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.o;
        if (!o0Var.oo0()) {
            Context contextOn = o0n.m().on();
            String str = this.oo;
            com.thinkup.expressad.foundation.m.m.n().m(contextOn);
            if (!TextUtils.isEmpty(o0Var.nno())) {
                com.thinkup.expressad.m.o.o(contextOn, o0Var, str, o0Var.nno(), false, true, com.thinkup.expressad.m.m.o.mo);
            }
            if (!TextUtils.isEmpty(str) && o0Var.mon() != null && o0Var.mon().nn() != null) {
                com.thinkup.expressad.m.o.o(contextOn, o0Var, str, o0Var.mon().nn(), false);
            }
            o0Var.n(true);
            om.o(this.oo, o0Var, om.on);
            m(o0Var, o0n.m().on(), this.oo);
            o(o0Var, o0n.m().on(), this.oo);
        }
        com.thinkup.expressad.advanced.o0.o0 o0Var2 = this.n;
        if (o0Var2 != null) {
            o0Var2.o();
        }
    }

    private void mm() {
        com.thinkup.expressad.advanced.o0.o0 o0Var = this.n;
        if (o0Var != null) {
            o0Var.n();
            this.n = null;
        }
    }

    private static /* synthetic */ void mn() {
    }

    private static void mo() {
    }

    private void om() {
        Context contextOn = o0n.m().on();
        this.mn.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mn.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(oom.m(contextOn, 29.0f), oom.m(contextOn, 16.0f));
        }
        this.mn.setLayoutParams(layoutParams);
        this.mn.setImageResource(mn.o(contextOn, "thinkup_native_advanced_close_icon", mn.n));
    }

    private String on() {
        ArrayList arrayList = new ArrayList();
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.o;
        if (o0Var != null) {
            arrayList.add(o0Var);
        }
        return n0.o(arrayList);
    }

    public final com.thinkup.expressad.advanced.o0.o m() {
        return this.nn;
    }

    public void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
    }

    public final void o0() {
        TUNativeAdvancedWebview advancedNativeWebview;
        if (this.m == null || com.thinkup.expressad.foundation.om.m.n || (advancedNativeWebview = this.m.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestroyed()) {
            return;
        }
        NativeAdvancedJsUtils.sendEventToH5(advancedNativeWebview, NativeAdvancedJsUtils.m, "");
    }

    public final void oo() {
        TUNativeAdvancedWebview advancedNativeWebview;
        TUNativeAdvancedView tUNativeAdvancedView = this.m;
        if (tUNativeAdvancedView == null || (advancedNativeWebview = tUNativeAdvancedView.getAdvancedNativeWebview()) == null || advancedNativeWebview.isDestroyed()) {
            return;
        }
        m0.o();
        com.thinkup.core.express.o0.o.o((WebView) advancedNativeWebview, NativeAdvancedJsUtils.o, "");
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.foundation.o0.o0 o0Var2;
        if (o0Var.oo0()) {
            return;
        }
        Context contextOn = o0n.m().on();
        String str = this.oo;
        com.thinkup.expressad.foundation.m.m.n().m(contextOn);
        if (TextUtils.isEmpty(o0Var.nno())) {
            o0Var2 = o0Var;
        } else {
            o0Var2 = o0Var;
            com.thinkup.expressad.m.o.o(contextOn, o0Var2, str, o0Var.nno(), false, true, com.thinkup.expressad.m.m.o.mo);
        }
        if (!TextUtils.isEmpty(str) && o0Var2.mon() != null && o0Var2.mon().nn() != null) {
            com.thinkup.expressad.m.o.o(contextOn, o0Var2, str, o0Var2.mon().nn(), false);
        }
        o0Var2.n(true);
        om.o(this.oo, o0Var2, om.on);
        m(o0Var2, o0n.m().on(), this.oo);
        o(o0Var2, o0n.m().on(), this.oo);
    }

    private static void n(com.thinkup.expressad.foundation.o0.o0 o0Var, Context context, String str) {
        com.thinkup.expressad.foundation.o0.o0 o0Var2;
        Context context2;
        String str2;
        com.thinkup.expressad.foundation.m.m.n().m(context);
        if (TextUtils.isEmpty(o0Var.nno())) {
            o0Var2 = o0Var;
            context2 = context;
            str2 = str;
        } else {
            o0Var2 = o0Var;
            context2 = context;
            str2 = str;
            com.thinkup.expressad.m.o.o(context2, o0Var2, str2, o0Var.nno(), false, true, com.thinkup.expressad.m.m.o.mo);
        }
        if (TextUtils.isEmpty(str2) || o0Var2.mon() == null || o0Var2.mon().nn() == null) {
            return;
        }
        com.thinkup.expressad.m.o.o(context2, o0Var2, str2, o0Var2.mon().nn(), false);
    }

    /* renamed from: com.thinkup.expressad.advanced.n.o$3 */
    public class AnonymousClass3 implements com.thinkup.expressad.advanced.o0.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void n() {
            String unused = o.this.on;
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(int i) {
            o.this.mm = i;
            TUNativeAdvancedView tUNativeAdvancedView = o.this.m;
            if (tUNativeAdvancedView != null) {
                tUNativeAdvancedView.changeCloseBtnState(i);
            }
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o0() {
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void oo() {
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o() {
            TUNativeAdvancedView tUNativeAdvancedView = o.this.m;
            if (tUNativeAdvancedView != null) {
                tUNativeAdvancedView.setVisibility(8);
            }
            o.m(o.this);
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            o.this.o(o0Var);
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(boolean z) {
            o oVar = o.this;
            if (oVar.n != null) {
                oVar.no = z;
            }
        }

        @Override // com.thinkup.expressad.advanced.o0.o
        public final void o(String str) {
            try {
                if (o.this.n != null) {
                    if (TextUtils.isEmpty(str)) {
                        o oVar = o.this;
                        oVar.n.o(oVar.o);
                    } else {
                        com.thinkup.expressad.foundation.o0.o0 o0VarM = com.thinkup.expressad.foundation.o0.o0.m(com.thinkup.expressad.foundation.o0.o0.o(o.this.o));
                        o0VarM.o00(str);
                        o.this.o(o0VarM);
                    }
                }
            } catch (Exception e) {
                String unused = o.this.on;
                e.getMessage();
            }
        }
    }

    public final void o(com.thinkup.expressad.advanced.o0.n nVar) {
        this.m0 = nVar;
    }

    public final void o(com.thinkup.expressad.advanced.o0.o0 o0Var) {
        this.n = o0Var;
    }

    public final void n() {
        if (this.n != null) {
            this.n = null;
        }
        if (this.nn != null) {
            this.nn = null;
        }
        if (this.nm != null) {
            this.nm = null;
        }
        TUNativeAdvancedView tUNativeAdvancedView = this.m;
        if (tUNativeAdvancedView != null) {
            tUNativeAdvancedView.destroy();
        }
        if (this.m0 != null) {
            this.m0 = null;
        }
        com.thinkup.expressad.foundation.om.m.o().n(this.oo);
    }

    public final String o() {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.o;
        if (o0Var != null && o0Var.noo() != null) {
            return this.o.noo();
        }
        return "";
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, TUNativeAdvancedView tUNativeAdvancedView, boolean z) {
        View viewM;
        RelativeLayout.LayoutParams layoutParams;
        if (tUNativeAdvancedView == null) {
            return;
        }
        com.thinkup.expressad.foundation.om.m.o().o(this.oo, new com.thinkup.expressad.foundation.om.o() { // from class: com.thinkup.expressad.advanced.n.o.4
            final /* synthetic */ TUNativeAdvancedView o;

            public AnonymousClass4(TUNativeAdvancedView tUNativeAdvancedView2) {
                tUNativeAdvancedView = tUNativeAdvancedView2;
            }

            @Override // com.thinkup.expressad.foundation.om.o
            public final void m() {
                String string;
                o.this.o0();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (o0n.m().on() != null) {
                        jSONObject.put("status", 2);
                    }
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    String unused = o.this.on;
                    th.getMessage();
                    string = "";
                }
                String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) tUNativeAdvancedView.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
            }

            @Override // com.thinkup.expressad.foundation.om.o
            public final void n() {
                String string;
                o.this.o0();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (o0n.m().on() != null) {
                        jSONObject.put("status", 2);
                    }
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    String unused = o.this.on;
                    th.getMessage();
                    string = "";
                }
                String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) tUNativeAdvancedView.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
            }

            @Override // com.thinkup.expressad.foundation.om.o
            public final void o() {
                String string;
                o.this.oo();
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (o0n.m().on() != null) {
                        jSONObject.put("status", 1);
                    }
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    String unused = o.this.on;
                    th.getMessage();
                    string = "";
                }
                String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) tUNativeAdvancedView.getAdvancedNativeWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
            }
        });
        if (o0Var.m0n() && com.thinkup.expressad.foundation.om.m.o().m() && (viewM = com.thinkup.expressad.foundation.om.m.o().m(this.oo)) != null) {
            try {
                layoutParams = (RelativeLayout.LayoutParams) viewM.getLayoutParams();
            } catch (Exception e) {
                e.printStackTrace();
                layoutParams = null;
            }
            if (layoutParams == null) {
                layoutParams = new RelativeLayout.LayoutParams(com.thinkup.expressad.foundation.om.m.o, com.thinkup.expressad.foundation.om.m.m);
            }
            layoutParams.addRule(12);
            ViewGroup viewGroup = (ViewGroup) viewM.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(viewM);
            }
            tUNativeAdvancedView2.addView(viewM, layoutParams);
        }
        this.mo = this.mo;
        this.o = o0Var;
        this.m = tUNativeAdvancedView2;
        NativeAdvancedJSBridgeImpl advancedNativeJSBridgeImpl = tUNativeAdvancedView2.getAdvancedNativeJSBridgeImpl();
        if (advancedNativeJSBridgeImpl == null) {
            advancedNativeJSBridgeImpl = new NativeAdvancedJSBridgeImpl(tUNativeAdvancedView2.getContext(), this.n0, this.oo);
            List<com.thinkup.expressad.foundation.o0.o0> arrayList = new ArrayList<>();
            arrayList.add(o0Var);
            advancedNativeJSBridgeImpl.setCampaignList(arrayList);
        }
        advancedNativeJSBridgeImpl.setAllowSkip(this.mo ? 1 : 0);
        advancedNativeJSBridgeImpl.setNativeAdvancedBridgeListener(this.nn);
        tUNativeAdvancedView2.setAdvancedNativeJSBridgeImpl(advancedNativeJSBridgeImpl);
        if (o0Var.oo0() || !this.mo) {
            this.mn.setVisibility(8);
        }
        ImageView imageView = this.mn;
        if (imageView != null) {
            imageView.setOnClickListener(this.nm);
        }
        tUNativeAdvancedView2.setCloseView(this.mn);
        if (tUNativeAdvancedView2.getVisibility() != 0) {
            tUNativeAdvancedView2.setVisibility(0);
        }
        boolean zO = omn.o(tUNativeAdvancedView2.getAdvancedNativeWebview(), 0);
        com.thinkup.expressad.advanced.o0.n nVar = this.m0;
        if (nVar == null || zO || nVar.n() == null || this.m0.n().getAlpha() < 0.5f || this.m0.n().getVisibility() != 0 || this.no) {
            if (z) {
                tUNativeAdvancedView2.postDelayed(new Runnable() { // from class: com.thinkup.expressad.advanced.n.o.5
                    final /* synthetic */ TUNativeAdvancedView m;
                    final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 o;

                    public AnonymousClass5(com.thinkup.expressad.foundation.o0.o0 o0Var2, TUNativeAdvancedView tUNativeAdvancedView2) {
                        o0Var = o0Var2;
                        tUNativeAdvancedView = tUNativeAdvancedView2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.o(o0Var, tUNativeAdvancedView, false);
                    }
                }, 200L);
                return;
            }
            return;
        }
        tUNativeAdvancedView2.show();
        com.thinkup.expressad.foundation.m.m.n().m(tUNativeAdvancedView2.getContext());
        o0Var2.n0(this.oo);
        com.thinkup.expressad.foundation.om.m.o().o(this.oo, o0Var2);
        com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.o;
        if (o0Var2 != null && o0Var2.o0nn()) {
            tUNativeAdvancedView2.getAdvancedNativeWebview();
            try {
                com.thinkup.expressad.advanced.o.o0.n(o0Var2.noo());
            } catch (Throwable th) {
                th.getMessage();
                com.thinkup.expressad.foundation.o0.o0 o0Var3 = this.o;
                if (o0Var3 != null) {
                    o0Var3.noo();
                    this.o.non();
                    this.o.on00();
                }
            }
        }
        if (!this.o.n0o()) {
            this.o.n(true);
            com.thinkup.expressad.foundation.o0.o0 o0Var4 = this.o;
            if (!o0Var4.oo0()) {
                Context contextOn = o0n.m().on();
                String str = this.oo;
                com.thinkup.expressad.foundation.m.m.n().m(contextOn);
                if (!TextUtils.isEmpty(o0Var4.nno())) {
                    com.thinkup.expressad.m.o.o(contextOn, o0Var4, str, o0Var4.nno(), false, true, com.thinkup.expressad.m.m.o.mo);
                }
                if (!TextUtils.isEmpty(str) && o0Var4.mon() != null && o0Var4.mon().nn() != null) {
                    com.thinkup.expressad.m.o.o(contextOn, o0Var4, str, o0Var4.mon().nn(), false);
                }
                o0Var4.n(true);
                om.o(this.oo, o0Var4, om.on);
                m(o0Var4, o0n.m().on(), this.oo);
                o(o0Var4, o0n.m().on(), this.oo);
            }
            com.thinkup.expressad.advanced.o0.o0 o0Var5 = this.n;
            if (o0Var5 != null) {
                o0Var5.o();
            }
        }
        int i = this.mm;
        if (i != -1) {
            tUNativeAdvancedView2.changeCloseBtnState(i);
        }
        com.thinkup.expressad.advanced.o.o0.n(o0Var2.noo());
        this.om.sendEmptyMessageDelayed(2, 1000L);
    }

    private static void m(com.thinkup.expressad.foundation.o0.o0 o0Var, Context context, String str) {
        if (o0Var != null) {
            try {
                if (TextUtils.isEmpty(o0Var.nnn())) {
                    return;
                }
                com.thinkup.expressad.m.o.o(context, o0Var, str, o0Var.nnn(), false, true, com.thinkup.expressad.m.m.o.mm);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static /* synthetic */ void m(o oVar) {
        com.thinkup.expressad.advanced.o0.o0 o0Var = oVar.n;
        if (o0Var != null) {
            o0Var.n();
            oVar.n = null;
        }
    }

    public final void o(boolean z) {
        this.mo = z;
    }

    private void o(View view) {
        if (view != null) {
            view.setOnClickListener(this.nm);
        }
    }

    private static void o(com.thinkup.expressad.foundation.o0.o0 o0Var, Context context, String str) {
        if (o0Var != null) {
            try {
                List<String> listO0 = o0Var.o0();
                if (listO0 == null || listO0.size() <= 0) {
                    return;
                }
                Iterator<String> it = listO0.iterator();
                while (it.hasNext()) {
                    com.thinkup.expressad.m.o.o(context, o0Var, str, it.next(), true);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
