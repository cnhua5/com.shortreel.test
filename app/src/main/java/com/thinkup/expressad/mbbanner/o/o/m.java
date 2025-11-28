package com.thinkup.expressad.mbbanner.o.o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.applog.util.WebViewJsUtil;
import com.google.android.gms.ads.AdError;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omm;
import com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.o0.o0;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m extends Dialog {
    private String m;
    private List<o0> m0;
    private IMraidJSBridge mm;
    private com.thinkup.expressad.mbbanner.o.n.o mo;
    private boolean n;
    private final String o;
    private FrameLayout o0;
    private TextView om;
    private String on;
    private WindVaneWebView oo;

    /* renamed from: com.thinkup.expressad.mbbanner.o.o.m$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.this.dismiss();
        }
    }

    /* renamed from: com.thinkup.expressad.mbbanner.o.o.m$2, reason: invalid class name */
    public class AnonymousClass2 extends com.thinkup.expressad.atsignalcommon.m.m {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + omm.o().m(), new ValueCallback<String>() { // from class: com.thinkup.expressad.mbbanner.o.o.m.2.1
                private static void o() {
                }

                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
            m.o(m.this);
        }
    }

    /* renamed from: com.thinkup.expressad.mbbanner.o.o.m$3, reason: invalid class name */
    public class AnonymousClass3 implements DialogInterface.OnDismissListener {
        public AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            if (m.this.mo != null) {
                m.this.mo.o(false);
            }
            m.this.oo.loadDataWithBaseURL(null, "", "text/html", com.thinkup.expressad.foundation.on.o.moo0, null);
            m.this.o0.removeView(m.this.oo);
            m.this.oo.release();
            m.this.oo = null;
            m.this.mo = null;
        }
    }

    public m(Context context, Bundle bundle, com.thinkup.expressad.mbbanner.o.n.o oVar) {
        super(context);
        this.o = "BannerExpandDialog";
        this.mm = new IMraidJSBridge() { // from class: com.thinkup.expressad.mbbanner.o.o.m.4
            @Override // com.thinkup.core.express.m.m
            public final void close() {
                m.this.dismiss();
            }

            @Override // com.thinkup.core.express.m.m
            public final void expand(String str, boolean z) {
            }

            @Override // com.thinkup.expressad.atsignalcommon.mraid.IMraidJSBridge
            public final o0 getMraidCampaign() {
                return null;
            }

            @Override // com.thinkup.core.express.m.m
            public final void open(String str) {
                try {
                    if (m.this.oo != null && System.currentTimeMillis() - m.this.oo.lastTouchTime > com.thinkup.expressad.m.n.o.n) {
                        o0 o0Var = (o0) m.this.m0.get(0);
                        m.this.oo.getUrl();
                        com.thinkup.expressad.m.n.o.o(o0Var);
                    } else {
                        if (m.this.m0.size() > 1) {
                            o0n.m().on().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                            str = null;
                        }
                        if (m.this.mo != null) {
                            m.this.mo.o(true, str);
                        }
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.thinkup.core.express.m.m
            public final void unload() {
                close();
            }

            @Override // com.thinkup.core.express.m.m
            public final void useCustomClose(boolean z) {
                try {
                    m.this.om.setVisibility(z ? 4 : 0);
                } catch (Throwable unused) {
                }
            }
        };
        this.m = bundle.getString("url");
        this.n = bundle.getBoolean("shouldUseCustomClose");
        this.mo = oVar;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.o0 = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.oo = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.o0.addView(this.oo);
        TextView textView = new TextView(getContext());
        this.om = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = 8388661;
        layoutParams.setMargins(30, 30, 30, 30);
        this.om.setLayoutParams(layoutParams);
        this.om.setVisibility(this.n ? 4 : 0);
        this.om.setOnClickListener(new AnonymousClass1());
        this.o0.addView(this.om);
        setContentView(this.o0);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
        this.oo.setWebViewListener(new AnonymousClass2());
        this.oo.setObject(this.mm);
        this.oo.loadUrl(this.m);
        setOnDismissListener(new AnonymousClass3());
    }

    private void m() {
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
    }

    private void n() {
        try {
            int i = o0n.m().on().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i == 2 ? "landscape" : i == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fOm = nm.om(o0n.m().on());
            float fOn = nm.on(o0n.m().on());
            HashMap mapM0 = nm.m0(o0n.m().on());
            int iIntValue = ((Integer) mapM0.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM0.get("height")).intValue();
            HashMap map = new HashMap();
            map.put(com.thinkup.core.express.m.o.o, "Interstitial");
            map.put("state", com.thinkup.core.express.m.o.on);
            map.put(com.thinkup.core.express.m.o.n, "true");
            map.put(com.thinkup.core.express.m.o.o0, jSONObject);
            this.oo.getLocationInWindow(new int[2]);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(this.oo, r0[0], r0[1], r2.getWidth(), this.oo.getHeight());
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(this.oo, r0[0], r0[1], r2.getWidth(), this.oo.getHeight());
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(this.oo, fOm, fOn);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(this.oo, iIntValue, iIntValue2);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(this.oo, map);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(this.oo);
        } catch (Throwable unused) {
        }
    }

    private void o() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.o0 = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WindVaneWebView windVaneWebView = new WindVaneWebView(getContext().getApplicationContext());
        this.oo = windVaneWebView;
        windVaneWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.o0.addView(this.oo);
        TextView textView = new TextView(getContext());
        this.om = textView;
        textView.setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(96, 96);
        layoutParams.gravity = 8388661;
        layoutParams.setMargins(30, 30, 30, 30);
        this.om.setLayoutParams(layoutParams);
        this.om.setVisibility(this.n ? 4 : 0);
        this.om.setOnClickListener(new AnonymousClass1());
        this.o0.addView(this.om);
        setContentView(this.o0);
        if (getWindow() != null) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            getWindow().getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            getWindow().setAttributes(attributes);
            getWindow().getDecorView().setSystemUiVisibility(4615);
        }
        this.oo.setWebViewListener(new AnonymousClass2());
        this.oo.setObject(this.mm);
        this.oo.loadUrl(this.m);
        setOnDismissListener(new AnonymousClass3());
    }

    public final void o(String str, List<o0> list) {
        this.on = str;
        this.m0 = list;
    }

    public static /* synthetic */ void o(m mVar) {
        String str;
        try {
            int i = o0n.m().on().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            if (i == 2) {
                str = "landscape";
            } else {
                str = i == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN;
            }
            jSONObject.put("orientation", str);
            jSONObject.put("locked", "true");
            float fOm = nm.om(o0n.m().on());
            float fOn = nm.on(o0n.m().on());
            HashMap mapM0 = nm.m0(o0n.m().on());
            int iIntValue = ((Integer) mapM0.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM0.get("height")).intValue();
            HashMap map = new HashMap();
            map.put(com.thinkup.core.express.m.o.o, "Interstitial");
            map.put("state", com.thinkup.core.express.m.o.on);
            map.put(com.thinkup.core.express.m.o.n, "true");
            map.put(com.thinkup.core.express.m.o.o0, jSONObject);
            mVar.oo.getLocationInWindow(new int[2]);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(mVar.oo, r0[0], r0[1], r2.getWidth(), mVar.oo.getHeight());
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(mVar.oo, r0[0], r0[1], r2.getWidth(), mVar.oo.getHeight());
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(mVar.oo, fOm, fOn);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(mVar.oo, iIntValue, iIntValue2);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(mVar.oo, map);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(mVar.oo);
        } catch (Throwable unused) {
        }
    }
}
