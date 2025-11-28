package com.thinkup.expressad.splash.n;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o.om;
import com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.n0;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.splash.js.SplashJSBridgeImpl;
import com.thinkup.expressad.splash.js.SplashJsUtils;
import com.thinkup.expressad.splash.view.TUSplashView;
import com.thinkup.expressad.splash.view.TUSplashWebview;
import com.thinkup.expressad.widget.FeedBackButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class m {
    protected TUSplashView m;
    protected Context m0;
    protected com.thinkup.expressad.splash.o0.o0 n;
    private com.thinkup.expressad.foundation.o0.o0 n0;
    private TextView nm;
    private View nn;
    private boolean no;
    protected com.thinkup.expressad.m.o o0;
    private String o00;
    private String o0m;
    private String o0n;
    private o omo;
    protected boolean on;
    protected String oo;
    private String oo0;
    private String oom;
    private boolean oon;
    private String ooo;
    protected String o = "SplashShowManager";
    protected int om = 5;
    private int o0o = 1;
    private boolean om0 = false;
    protected boolean mo = true;
    private View.OnClickListener omm = new View.OnClickListener() { // from class: com.thinkup.expressad.splash.n.m.1
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (m.this.no) {
                m.this.o0(1);
                m.m(m.this, -1);
            }
        }
    };
    private om.m omn = new om.m(1);
    public Handler mm = new Handler(Looper.getMainLooper()) { // from class: com.thinkup.expressad.splash.n.m.2
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) throws JSONException {
            TUSplashView tUSplashView;
            super.handleMessage(message);
            int i = message.what;
            if (i != 1) {
                if (i == 2 && m.this.n0 != null && m.this.n0.o0nn() && (tUSplashView = m.this.m) != null) {
                    tUSplashView.getSplashWebview();
                    return;
                }
                return;
            }
            if (m.this.om0) {
                return;
            }
            m mVar = m.this;
            TUSplashView tUSplashView2 = mVar.m;
            if (tUSplashView2 == null || !mon.o(tUSplashView2, mVar.omn)) {
                m.this.mm.removeMessages(1);
                sendEmptyMessageDelayed(1, 1000L);
                return;
            }
            m mVar2 = m.this;
            int i2 = mVar2.om;
            if (i2 <= 0) {
                if (mVar2.o0o == 1) {
                    m.this.o0(2);
                    return;
                } else {
                    m.this.mn();
                    return;
                }
            }
            int i3 = i2 - 1;
            mVar2.om = i3;
            m.m(mVar2, i3);
            m.this.mm.removeMessages(1);
            sendEmptyMessageDelayed(1, 1000L);
        }
    };
    Rect mn = new Rect();

    /* renamed from: com.thinkup.expressad.splash.n.m$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            if (m.this.no) {
                m.this.o0(1);
                m.m(m.this, -1);
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.m$2 */
    public class AnonymousClass2 extends Handler {
        public AnonymousClass2(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) throws JSONException {
            TUSplashView tUSplashView;
            super.handleMessage(message);
            int i = message.what;
            if (i != 1) {
                if (i == 2 && m.this.n0 != null && m.this.n0.o0nn() && (tUSplashView = m.this.m) != null) {
                    tUSplashView.getSplashWebview();
                    return;
                }
                return;
            }
            if (m.this.om0) {
                return;
            }
            m mVar = m.this;
            TUSplashView tUSplashView2 = mVar.m;
            if (tUSplashView2 == null || !mon.o(tUSplashView2, mVar.omn)) {
                m.this.mm.removeMessages(1);
                sendEmptyMessageDelayed(1, 1000L);
                return;
            }
            m mVar2 = m.this;
            int i2 = mVar2.om;
            if (i2 <= 0) {
                if (mVar2.o0o == 1) {
                    m.this.o0(2);
                    return;
                } else {
                    m.this.mn();
                    return;
                }
            }
            int i3 = i2 - 1;
            mVar2.om = i3;
            m.m(mVar2, i3);
            m.this.mm.removeMessages(1);
            sendEmptyMessageDelayed(1, 1000L);
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.m$3 */
    public class AnonymousClass3 implements View.OnAttachStateChangeListener {

        /* renamed from: com.thinkup.expressad.splash.n.m$3$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                if (m.o(mVar, mVar.m)) {
                    m.this.mo();
                }
            }
        }

        public AnonymousClass3() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            o0n.m().o(new Runnable() { // from class: com.thinkup.expressad.splash.n.m.3.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m mVar = m.this;
                    if (m.o(mVar, mVar.m)) {
                        m.this.mo();
                    }
                }
            }, 30L);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            m.this.o0();
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.m$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m mVar = m.this;
            if (m.o(mVar, mVar.m)) {
                m.this.mo();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.n.m$5 */
    public class AnonymousClass5 implements com.thinkup.expressad.foundation.om.o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
            String string;
            m.this.oo();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) m.this.m.getSplashWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
            String string;
            m.this.oo();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) m.this.m.getSplashWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
            String string;
            m.this.om();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) m.this.m.getSplashWebview(), BaseAbsFeedBackForH5.m, strEncodeToString);
        }
    }

    public class o implements com.thinkup.expressad.splash.o0.o {
        private o() {
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void n() {
            m.this.o0(1);
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void o(int i) {
            TUSplashView tUSplashView = m.this.m;
            if (tUSplashView != null) {
                tUSplashView.changeCloseBtnState(i);
            }
        }

        public /* synthetic */ o(m mVar, byte b) {
            this();
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void m(int i) {
            m mVar = m.this;
            mVar.om = i;
            mVar.mm.removeMessages(1);
            m.this.mm.sendEmptyMessageDelayed(1, 1000L);
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void o() {
            m.this.o0(1);
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            m.this.o(o0Var);
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void m(String str) {
            try {
                if (m.this.n != null) {
                    if (TextUtils.isEmpty(str)) {
                        m mVar = m.this;
                        mVar.n.o(mVar.n0);
                    } else {
                        com.thinkup.expressad.foundation.o0.o0 o0VarM = com.thinkup.expressad.foundation.o0.o0.m(com.thinkup.expressad.foundation.o0.o0.o(m.this.n0));
                        o0VarM.o00(str);
                        m.this.o(o0VarM);
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void o(int i, int i2) {
            if (i == 1) {
                m.this.mm.removeMessages(1);
            }
            if (i == 2) {
                m mVar = m.this;
                mVar.om = i2;
                mVar.mm.removeMessages(1);
                m.this.mm.sendEmptyMessageDelayed(1, 1000L);
            }
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void o(String str) {
            m.o(m.this, str);
        }

        @Override // com.thinkup.expressad.splash.o0.o
        public final void o(boolean z) {
            if (z) {
                m.this.mm.removeMessages(1);
            }
        }
    }

    public m(Context context, String str, String str2) throws Resources.NotFoundException {
        this.o0m = "";
        this.o0n = "";
        this.oo0 = "";
        this.ooo = "";
        this.oom = "";
        this.oo = str2;
        this.o00 = str;
        this.m0 = context;
        int iO = mn.o(context.getApplicationContext(), "thinkup_splash_count_time_can_skip", "string");
        int iO2 = mn.o(this.m0.getApplicationContext(), "thinkup_splash_count_time_can_skip_not", "string");
        int iO3 = mn.o(this.m0.getApplicationContext(), "thinkup_splash_count_time_can_skip_s", "string");
        int iO4 = mn.o(this.m0.getApplicationContext(), "thinkup_splash_count_time_can_skip_action", "string");
        this.o0n = this.m0.getResources().getString(iO);
        this.ooo = this.m0.getResources().getString(iO2);
        this.oo0 = this.m0.getResources().getString(iO3);
        this.oom = this.m0.getResources().getString(iO4);
        if (this.nm == null) {
            TextView textView = new TextView(context);
            this.nm = textView;
            textView.setGravity(1);
            this.nm.setTextIsSelectable(false);
            this.nm.setPadding(oom.m(context, 5.0f), oom.m(context, 5.0f), oom.m(context, 5.0f), oom.m(context, 5.0f));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.nm.getLayoutParams();
            this.nm.setLayoutParams(layoutParams == null ? new RelativeLayout.LayoutParams(oom.m(context, 100.0f), oom.m(context, 50.0f)) : layoutParams);
            Context contextOn = o0n.m().on();
            if (contextOn != null) {
                int iO5 = mn.o(contextOn, "thinkup_splash_count_time_can_skip", "string");
                int iO6 = mn.o(contextOn, "thinkup_splash_count_time_can_skip_not", "string");
                int iO7 = mn.o(contextOn, "thinkup_splash_count_time_can_skip_s", "string");
                int iO8 = mn.o(this.m0.getApplicationContext(), "thinkup_splash_count_time_can_skip_action", "string");
                this.o0n = contextOn.getResources().getString(iO5);
                String string = contextOn.getResources().getString(iO6);
                this.ooo = string;
                this.o0m = string;
                this.oo0 = contextOn.getResources().getString(iO7);
                this.oom = this.m0.getResources().getString(iO8);
                this.nm.setBackgroundResource(mn.o(contextOn, "thinkup_splash_close_bg", mn.n));
                this.nm.setTextColor(contextOn.getResources().getColor(mn.o(contextOn, "thinkup_splash_count_time_skip_text_color", "color")));
            }
        }
    }

    private com.thinkup.expressad.splash.o0.o m0() {
        return this.omo;
    }

    private void mm() {
        RelativeLayout.LayoutParams layoutParams;
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.n0;
        if (o0Var != null) {
            o0Var.n0(this.oo);
            com.thinkup.expressad.foundation.om.m.o().o(this.oo, this.n0);
        }
        if (com.thinkup.expressad.foundation.om.m.o().m()) {
            TUSplashView tUSplashView = this.m;
            if (tUSplashView == null || !tUSplashView.isDynamicView()) {
                com.thinkup.expressad.foundation.om.m.o().o(this.oo, new AnonymousClass5());
                FeedBackButton feedBackButtonM = com.thinkup.expressad.foundation.om.m.o().m(this.oo);
                if (feedBackButtonM != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonM.getLayoutParams();
                    } catch (Exception e) {
                        e.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.thinkup.expressad.foundation.om.m.o, com.thinkup.expressad.foundation.om.m.m);
                    }
                    layoutParams.topMargin = oom.m(o0n.m().on(), 10.0f);
                    layoutParams.leftMargin = oom.m(o0n.m().on(), 10.0f);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonM.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonM);
                    }
                    TUSplashView tUSplashView2 = this.m;
                    if (tUSplashView2 != null) {
                        tUSplashView2.addView(feedBackButtonM, layoutParams);
                    }
                }
                this.n0.n0(this.oo);
                com.thinkup.expressad.foundation.om.m.o().o(this.oo, this.n0);
            }
        }
    }

    public void mn() {
        String str;
        if (this.om <= 0) {
            str = this.oom;
        } else if (this.no) {
            str = this.o0n + this.om + this.oo0;
        } else {
            str = this.om + this.ooo;
        }
        this.nm.setText(str);
    }

    public synchronized void mo() {
        if (this.n0 != null && !this.oon) {
            this.oon = true;
            if (this.n != null && this.m != null) {
                Context context = this.m0;
                if (context != null && (context instanceof Activity) && ((Activity) context).isFinishing()) {
                    this.n.o("Activity is finishing");
                    return;
                }
                this.n.o();
            }
            if (!this.n0.n0o()) {
                TUSplashView tUSplashView = this.m;
                if (tUSplashView != null && !tUSplashView.isDynamicView()) {
                    com.thinkup.expressad.foundation.o0.o0 o0Var = this.n0;
                    if (!o0Var.oo0()) {
                        n(o0Var, o0n.m().on(), this.oo);
                        o0Var.n(true);
                        com.thinkup.expressad.foundation.on.o.om.o(this.oo, o0Var, com.thinkup.expressad.foundation.on.o.om.om);
                        m(o0Var, o0n.m().on(), this.oo);
                        o(o0Var, o0n.m().on(), this.oo);
                    }
                    return;
                }
                com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.n0;
                m(o0Var2, o0n.m().on(), this.oo);
                n(o0Var2, o0n.m().on(), this.oo);
                o(o0Var2, o0n.m().on(), this.oo);
                o0Var2.n(true);
                com.thinkup.expressad.foundation.on.o.om.o(this.oo, o0Var2, com.thinkup.expressad.foundation.on.o.om.om);
            }
        }
    }

    public void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
    }

    private void n(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var.oo0()) {
            return;
        }
        n(o0Var, o0n.m().on(), this.oo);
        o0Var.n(true);
        com.thinkup.expressad.foundation.on.o.om.o(this.oo, o0Var, com.thinkup.expressad.foundation.on.o.om.om);
        m(o0Var, o0n.m().on(), this.oo);
        o(o0Var, o0n.m().on(), this.oo);
    }

    private void o0(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        m(o0Var, o0n.m().on(), this.oo);
        n(o0Var, o0n.m().on(), this.oo);
        o(o0Var, o0n.m().on(), this.oo);
        o0Var.n(true);
        com.thinkup.expressad.foundation.on.o.om.o(this.oo, o0Var, com.thinkup.expressad.foundation.on.o.om.om);
    }

    private void on() throws Resources.NotFoundException {
        Context contextOn = o0n.m().on();
        if (contextOn != null) {
            int iO = mn.o(contextOn, "thinkup_splash_count_time_can_skip", "string");
            int iO2 = mn.o(contextOn, "thinkup_splash_count_time_can_skip_not", "string");
            int iO3 = mn.o(contextOn, "thinkup_splash_count_time_can_skip_s", "string");
            int iO4 = mn.o(this.m0.getApplicationContext(), "thinkup_splash_count_time_can_skip_action", "string");
            this.o0n = contextOn.getResources().getString(iO);
            String string = contextOn.getResources().getString(iO2);
            this.ooo = string;
            this.o0m = string;
            this.oo0 = contextOn.getResources().getString(iO3);
            this.oom = this.m0.getResources().getString(iO4);
            this.nm.setBackgroundResource(mn.o(contextOn, "thinkup_splash_close_bg", mn.n));
            this.nm.setTextColor(contextOn.getResources().getColor(mn.o(contextOn, "thinkup_splash_count_time_skip_text_color", "color")));
        }
    }

    public final void m(int i) {
        this.o0o = i;
    }

    public final void om() {
        Handler handler;
        if (this.om > 0 && (handler = this.mm) != null) {
            handler.removeMessages(1);
        }
        TUSplashView tUSplashView = this.m;
        if (tUSplashView != null) {
            tUSplashView.onPause();
            TUSplashWebview splashWebview = this.m.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestroyed()) {
                return;
            }
            SplashJsUtils.sendEventToH5(splashWebview, SplashJsUtils.o, "");
        }
    }

    public final void oo() {
        Handler handler;
        if (this.on || com.thinkup.expressad.foundation.om.m.n) {
            return;
        }
        if (this.om > 0 && (handler = this.mm) != null) {
            handler.removeMessages(1);
            this.mm.sendEmptyMessageDelayed(1, 1000L);
        }
        TUSplashView tUSplashView = this.m;
        if (tUSplashView != null) {
            tUSplashView.onResume();
            TUSplashWebview splashWebview = this.m.getSplashWebview();
            if (splashWebview == null || splashWebview.isDestroyed()) {
                return;
            }
            SplashJsUtils.sendEventToH5(splashWebview, SplashJsUtils.m, "");
        }
    }

    public final String m() {
        ArrayList arrayList = new ArrayList();
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.n0;
        if (o0Var != null) {
            arrayList.add(o0Var);
        }
        return n0.o(arrayList);
    }

    public final void o(com.thinkup.expressad.splash.o0.o0 o0Var) {
        this.n = o0Var;
    }

    public final void o(int i) {
        this.om = i;
    }

    public final void o(ViewGroup viewGroup) {
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this.omm);
        }
        this.nn = viewGroup;
    }

    public void o0(int i) {
        if (this.om0) {
            return;
        }
        if (i == 1 && this.om <= 0 && this.o0o != 1) {
            i = 11;
        }
        try {
            this.om0 = true;
            com.thinkup.expressad.splash.o0.o0 o0Var = this.n;
            if (o0Var != null) {
                o0Var.o(i);
                this.n = null;
            }
            this.oon = false;
            TUSplashView tUSplashView = this.m;
            if (tUSplashView != null) {
                tUSplashView.getSplashWebview();
            }
            Handler handler = this.mm;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused) {
        }
    }

    public final void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.splash.o0.o0 o0Var2 = this.n;
        if (o0Var2 != null) {
            o0Var2.o(o0Var);
        }
    }

    public final void n() {
        o0(6);
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, TUSplashView tUSplashView) {
        RelativeLayout.LayoutParams layoutParams;
        o(this.no);
        this.n0 = o0Var;
        this.m = tUSplashView;
        SplashJSBridgeImpl splashJSBridgeImpl = tUSplashView.getSplashJSBridgeImpl();
        if (splashJSBridgeImpl == null) {
            splashJSBridgeImpl = new SplashJSBridgeImpl(tUSplashView.getContext(), this.o00, this.oo);
            ArrayList arrayList = new ArrayList();
            arrayList.add(o0Var);
            splashJSBridgeImpl.setCampaignList(arrayList);
        }
        splashJSBridgeImpl.setCountdownS(this.om);
        splashJSBridgeImpl.setAllowSkip(this.no ? 1 : 0);
        if (this.omo == null) {
            this.omo = new o(this, (byte) 0);
        }
        splashJSBridgeImpl.setSplashBridgeListener(this.omo);
        tUSplashView.setSplashJSBridgeImpl(splashJSBridgeImpl);
        boolean zOo0 = o0Var.oo0();
        View view = this.nn;
        if (view == null) {
            if (zOo0) {
                this.nm.setVisibility(8);
            }
            mn();
            m(this.nm);
            tUSplashView.setCloseView(this.nm);
        } else {
            if (zOo0) {
                view.setVisibility(8);
            }
            m(this.nn);
            tUSplashView.setCloseView(this.nn);
        }
        tUSplashView.show();
        com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.n0;
        if (o0Var2 != null && o0Var2.o0nn()) {
            tUSplashView.getSplashWebview();
        }
        tUSplashView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.thinkup.expressad.splash.n.m.3

            /* renamed from: com.thinkup.expressad.splash.n.m$3$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    m mVar = m.this;
                    if (m.o(mVar, mVar.m)) {
                        m.this.mo();
                    }
                }
            }

            public AnonymousClass3() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                o0n.m().o(new Runnable() { // from class: com.thinkup.expressad.splash.n.m.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        m mVar = m.this;
                        if (m.o(mVar, mVar.m)) {
                            m.this.mo();
                        }
                    }
                }, 30L);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                m.this.o0();
            }
        });
        o0n.m().o(new Runnable() { // from class: com.thinkup.expressad.splash.n.m.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                if (m.o(mVar, mVar.m)) {
                    m.this.mo();
                }
            }
        }, 30L);
        this.mm.removeMessages(1);
        this.mm.sendEmptyMessageDelayed(1, 1000L);
        this.mm.sendEmptyMessageDelayed(2, 1000L);
        com.thinkup.expressad.foundation.o0.o0 o0Var3 = this.n0;
        if (o0Var3 != null) {
            o0Var3.n0(this.oo);
            com.thinkup.expressad.foundation.om.m.o().o(this.oo, this.n0);
        }
        if (com.thinkup.expressad.foundation.om.m.o().m()) {
            TUSplashView tUSplashView2 = this.m;
            if (tUSplashView2 == null || !tUSplashView2.isDynamicView()) {
                com.thinkup.expressad.foundation.om.m.o().o(this.oo, new AnonymousClass5());
                FeedBackButton feedBackButtonM = com.thinkup.expressad.foundation.om.m.o().m(this.oo);
                if (feedBackButtonM != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) feedBackButtonM.getLayoutParams();
                    } catch (Exception e) {
                        e.printStackTrace();
                        layoutParams = null;
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.thinkup.expressad.foundation.om.m.o, com.thinkup.expressad.foundation.om.m.m);
                    }
                    layoutParams.topMargin = oom.m(o0n.m().on(), 10.0f);
                    layoutParams.leftMargin = oom.m(o0n.m().on(), 10.0f);
                    ViewGroup viewGroup = (ViewGroup) feedBackButtonM.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(feedBackButtonM);
                    }
                    TUSplashView tUSplashView3 = this.m;
                    if (tUSplashView3 != null) {
                        tUSplashView3.addView(feedBackButtonM, layoutParams);
                    }
                }
                this.n0.n0(this.oo);
                com.thinkup.expressad.foundation.om.m.o().o(this.oo, this.n0);
            }
        }
    }

    private void m(View view) {
        if (view != null) {
            view.setOnClickListener(this.omm);
        }
    }

    private void n(int i) throws JSONException {
        TUSplashView tUSplashView = this.m;
        if (tUSplashView != null) {
            tUSplashView.updateCountdown(i);
            if (this.m.getSplashJSBridgeImpl() != null) {
                this.m.getSplashJSBridgeImpl().updateCountDown(i);
            }
        }
        if (i < 0) {
            this.om = i;
        } else if (this.nn == null) {
            mn();
        }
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

    public static /* synthetic */ void m(m mVar, int i) throws JSONException {
        TUSplashView tUSplashView = mVar.m;
        if (tUSplashView != null) {
            tUSplashView.updateCountdown(i);
            if (mVar.m.getSplashJSBridgeImpl() != null) {
                mVar.m.getSplashJSBridgeImpl().updateCountDown(i);
            }
        }
        if (i < 0) {
            mVar.om = i;
        } else if (mVar.nn == null) {
            mVar.mn();
        }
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

    public final void o0() {
        Handler handler = this.mm;
        if (handler != null) {
            handler.removeMessages(1);
            this.mm.removeMessages(2);
        }
        if (this.n != null) {
            this.n = null;
        }
        if (this.omo != null) {
            this.omo = null;
        }
        if (this.omm != null) {
            this.omm = null;
        }
        TUSplashView tUSplashView = this.m;
        if (tUSplashView != null) {
            tUSplashView.destroy();
        }
        com.thinkup.expressad.foundation.om.m.o().n(this.oo);
    }

    private boolean o(View view) {
        return view != null && view.getVisibility() == 0 && view.getParent() != null && view.getWindowVisibility() == 0 && view.getGlobalVisibleRect(this.mn) && ((long) this.mn.height()) * ((long) this.mn.width()) > 0;
    }

    public final String o() {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.n0;
        if (o0Var != null && o0Var.noo() != null) {
            return this.n0.noo();
        }
        return "";
    }

    private void o(String str) {
        com.thinkup.expressad.splash.o0.o0 o0Var = this.n;
        if (o0Var != null) {
            o0Var.o("web show failed:".concat(String.valueOf(str)));
        }
    }

    public final void o(boolean z) {
        this.no = z;
        if (z) {
            this.o0m = this.o0n;
        } else {
            this.o0m = this.ooo;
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

    public static /* synthetic */ void o(m mVar, String str) {
        com.thinkup.expressad.splash.o0.o0 o0Var = mVar.n;
        if (o0Var != null) {
            o0Var.o("web show failed:".concat(String.valueOf(str)));
        }
    }

    public static /* synthetic */ boolean o(m mVar, View view) {
        return view != null && view.getVisibility() == 0 && view.getParent() != null && view.getWindowVisibility() == 0 && view.getGlobalVisibleRect(mVar.mn) && ((long) mVar.mn.height()) * ((long) mVar.mn.width()) > 0;
    }
}
