package com.thinkup.basead.mraid;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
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
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.omm;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class on extends Dialog {
    private String m;
    private com.thinkup.core.express.m.m m0;
    private boolean n;
    private final String o;
    private FrameLayout o0;
    private TextView om;
    private oo on;
    private MraidBaseWebView oo;

    /* renamed from: com.thinkup.basead.mraid.on$1, reason: invalid class name */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            on.this.dismiss();
        }
    }

    /* renamed from: com.thinkup.basead.mraid.on$2, reason: invalid class name */
    public class AnonymousClass2 extends m {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + omm.o().m(), new ValueCallback<String>() { // from class: com.thinkup.basead.mraid.on.2.1
                private static void o() {
                }

                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
            on.o(on.this);
        }
    }

    /* renamed from: com.thinkup.basead.mraid.on$3, reason: invalid class name */
    public class AnonymousClass3 implements DialogInterface.OnDismissListener {
        public AnonymousClass3() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            on.this.oo.loadDataWithBaseURL(null, "", "text/html", com.thinkup.expressad.foundation.on.o.moo0, null);
            on.this.o0.removeView(on.this.oo);
            on.this.oo.release();
            on.this.oo = null;
            on.this.on = null;
        }
    }

    public on(Context context, Bundle bundle, oo ooVar) {
        super(context);
        this.o = "BannerExpandDialog";
        this.m0 = new com.thinkup.core.express.m.m() { // from class: com.thinkup.basead.mraid.on.4
            @Override // com.thinkup.core.express.m.m
            public final void close() {
                on.this.dismiss();
            }

            @Override // com.thinkup.core.express.m.m
            public final void expand(String str, boolean z) {
            }

            @Override // com.thinkup.core.express.m.m
            public final void open(String str) {
                try {
                    if (on.this.on != null) {
                        on.this.on.open(str);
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
                    on.this.om.setVisibility(z ? 4 : 0);
                } catch (Throwable unused) {
                }
            }
        };
        this.m = bundle.getString("url");
        this.n = bundle.getBoolean("shouldUseCustomClose");
        this.on = ooVar;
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
        MraidBaseWebView mraidBaseWebView = new MraidBaseWebView(getContext().getApplicationContext());
        this.oo = mraidBaseWebView;
        mraidBaseWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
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
        this.oo.setObject(this.m0);
        this.oo.loadUrl(this.m);
        setOnDismissListener(new AnonymousClass3());
    }

    private void m() {
        try {
            int i = o0n.m().on().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i == 2 ? "landscape" : i == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fOo = o0o.oo(o0n.m().on());
            float fOm = o0o.om(o0n.m().on());
            HashMap mapOn = o0o.on(o0n.m().on());
            int iIntValue = ((Integer) mapOn.get("width")).intValue();
            int iIntValue2 = ((Integer) mapOn.get("height")).intValue();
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
            com.thinkup.core.express.m.o.m(this.oo, fOo, fOm);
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
        MraidBaseWebView mraidBaseWebView = new MraidBaseWebView(getContext().getApplicationContext());
        this.oo = mraidBaseWebView;
        mraidBaseWebView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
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
        this.oo.setObject(this.m0);
        this.oo.loadUrl(this.m);
        setOnDismissListener(new AnonymousClass3());
    }

    public static /* synthetic */ void o(on onVar) {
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
            float fOo = o0o.oo(o0n.m().on());
            float fOm = o0o.om(o0n.m().on());
            HashMap mapOn = o0o.on(o0n.m().on());
            int iIntValue = ((Integer) mapOn.get("width")).intValue();
            int iIntValue2 = ((Integer) mapOn.get("height")).intValue();
            HashMap map = new HashMap();
            map.put(com.thinkup.core.express.m.o.o, "Interstitial");
            map.put("state", com.thinkup.core.express.m.o.on);
            map.put(com.thinkup.core.express.m.o.n, "true");
            map.put(com.thinkup.core.express.m.o.o0, jSONObject);
            onVar.oo.getLocationInWindow(new int[2]);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(onVar.oo, r0[0], r0[1], r2.getWidth(), onVar.oo.getHeight());
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(onVar.oo, r0[0], r0[1], r2.getWidth(), onVar.oo.getHeight());
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(onVar.oo, fOo, fOm);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(onVar.oo, iIntValue, iIntValue2);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(onVar.oo, map);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(onVar.oo);
        } catch (Throwable unused) {
        }
    }
}
