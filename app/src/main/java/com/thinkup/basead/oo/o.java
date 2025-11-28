package com.thinkup.basead.oo;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.thinkup.basead.oo;
import com.thinkup.core.basead.ui.web.BaseWebView;
import com.thinkup.core.basead.ui.web.WebProgressBarView;
import com.thinkup.core.basead.ui.web.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oo0o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.express.o0.o0;
import com.thinkup.expressad.foundation.m0.mn;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes7.dex */
public class o extends Dialog {
    public oom m;
    private ImageView m0;
    private TextView mm;
    private TextView mn;
    private TextView mo;
    String n;
    private TextView n0;
    private TextView nm;
    private TextView nn;
    private TextView no;
    public ooo o;
    private final String o0;
    private TextView o00;
    private TextView o0m;
    private String o0n;
    private TextView o0o;
    private RelativeLayout om;
    private final String om0;
    private final String omm;
    private final String omn;
    private final String omo;
    private EditText on;
    private final String on0;
    private View.OnClickListener ono;
    private oo.o oo;
    private TextView oo0;
    private BaseWebView oom;
    private boolean oon;
    private FrameLayout ooo;

    /* renamed from: com.thinkup.basead.oo.o$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                o.o(o.this, textView, textView.getTag().toString());
            }
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$2 */
    public class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public AnonymousClass2() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            o.this.o();
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$3 */
    public class AnonymousClass3 implements m {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final void callbackClickResult(oo0o oo0oVar) {
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final ooo getBaseAdContent() {
            return null;
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final WebProgressBarView getWebProgressBarView() {
            return null;
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final void onWebFinish() {
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final void onWebPageFinish(WebView webView, String str) {
            String unused = o.this.o0;
            if (o.this.oon) {
                return;
            }
            o.n(o.this);
            o.o0(o.this);
            o oVar = o.this;
            com.thinkup.core.common.oo0.oo.o(oVar.m, oVar.o, "1");
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final void onWebPageLoadError(WebView webView, String str) {
            if (o.this.oon) {
                return;
            }
            o.n(o.this);
            o.this.n();
            o oVar = o.this;
            com.thinkup.core.common.oo0.oo.o(oVar.m, oVar.o, "2");
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final void onWebPageStart(WebView webView, String str) {
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final void recordRedirectUrl(String str) {
        }

        @Override // com.thinkup.core.basead.ui.web.m
        public final boolean supportDeeplinkJump() {
            return true;
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$4 */
    public class AnonymousClass4 extends WebChromeClient {
        public AnonymousClass4() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (consoleMessage == null) {
                return false;
            }
            String unused = o.this.o0;
            Objects.toString(consoleMessage.messageLevel());
            consoleMessage.message();
            if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
                return super.onConsoleMessage(consoleMessage);
            }
            o.this.o(consoleMessage.message());
            return false;
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$5 */
    public class AnonymousClass5 implements View.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o.this.on();
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$6 */
    public class AnonymousClass6 implements TextWatcher {
        public AnonymousClass6() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            o.this.om();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$7 */
    public class AnonymousClass7 implements View.OnClickListener {
        public AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVar = o.this;
            com.thinkup.core.common.oo0.oo.o(oVar.o, oVar.m, TextUtils.isEmpty(oVar.o0n) ? "0" : o.this.o0n, o.this.on.getText().toString());
            if (o.this.oo != null) {
                oo.o unused = o.this.oo;
            }
            o.this.on();
        }
    }

    /* renamed from: com.thinkup.basead.oo.o$8 */
    public class AnonymousClass8 implements Runnable {
        public AnonymousClass8() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                o.this.dismiss();
            } catch (Throwable unused) {
            }
        }
    }

    private o(@NonNull Context context) {
        super(context);
        this.o0 = o.class.getSimpleName();
        this.n = "";
        this.oon = false;
        this.om0 = "HybridInteract";
        this.omo = "HybridInteractCall";
        this.omm = "close";
        this.omn = "showfeedback";
        this.on0 = "browser";
        this.ono = new View.OnClickListener() { // from class: com.thinkup.basead.oo.o.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    o.o(o.this, textView, textView.getTag().toString());
                }
            }
        };
    }

    public static /* synthetic */ boolean n(o oVar) {
        oVar.oon = true;
        return true;
    }

    private void o0() {
        ooo oooVar = this.o;
        String strNnm = oooVar != null ? oooVar.nnm() : "";
        if (TextUtils.isEmpty(strNnm)) {
            return;
        }
        BaseWebView baseWebView = this.oom;
        String strEncodeToString = Base64.encodeToString(strNnm.getBytes(), 2);
        if (baseWebView == null || baseWebView.isDestroyed()) {
            return;
        }
        try {
            baseWebView.loadUrl(TextUtils.isEmpty(strEncodeToString) ? String.format("javascript:window.HybridInteract.fireEvent('%s', '');", "setData") : String.format("javascript:window.HybridInteract.fireEvent('%s','%s');", "setData", o0.n(strEncodeToString)));
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        Context context = getContext();
        setContentView(o0o.o(context, "myoffer_feedback", "layout"));
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (context.getResources().getDisplayMetrics().widthPixels > context.getResources().getDisplayMetrics().heightPixels) {
                window.setGravity(5);
                window.setLayout(o0o.o(context, 376.0f), -1);
            } else {
                window.setGravity(80);
                window.setLayout(-1, -2);
            }
        }
        Context context2 = getContext();
        this.m0 = (ImageView) findViewById(o0o.o(context2, "myoffer_feedback_iv_close", "id"));
        this.om = (RelativeLayout) findViewById(o0o.o(context2, "myoffer_feedback_container", "id"));
        this.ooo = (FrameLayout) findViewById(o0o.o(context2, "myoffer_feedback_privacy_web_container", "id"));
        this.on = (EditText) findViewById(o0o.o(context2, "myoffer_feedback_et", "id"));
        this.mo = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_commit", "id"));
        this.mm = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_1", "id"));
        this.mn = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_2", "id"));
        this.n0 = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_3", "id"));
        this.no = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_4", "id"));
        this.nm = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_5", "id"));
        this.nn = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_6", "id"));
        this.o00 = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_7", "id"));
        this.o0o = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_8", "id"));
        this.o0m = (TextView) findViewById(o0o.o(context2, "myoffer_feedback_tv_9", "id"));
        this.m0.setOnClickListener(new AnonymousClass5());
        this.mm.setOnClickListener(this.ono);
        this.mn.setOnClickListener(this.ono);
        this.n0.setOnClickListener(this.ono);
        this.no.setOnClickListener(this.ono);
        this.nm.setOnClickListener(this.ono);
        this.nn.setOnClickListener(this.ono);
        this.o00.setOnClickListener(this.ono);
        this.o0o.setOnClickListener(this.ono);
        this.o0m.setOnClickListener(this.ono);
        this.on.addTextChangedListener(new AnonymousClass6());
        this.mo.setOnClickListener(new AnonymousClass7());
        if (TextUtils.isEmpty(this.n)) {
            n();
            com.thinkup.core.common.oo0.oo.o(this.m, this.o, "");
        } else {
            this.om.setVisibility(8);
            this.ooo.setVisibility(0);
            BaseWebView baseWebView = new BaseWebView(context2);
            this.oom = baseWebView;
            baseWebView.setBackgroundColor(-1);
            com.thinkup.core.basead.ui.o.o.o(this.oom, context2, new AnonymousClass3());
            com.thinkup.core.basead.ui.o.o.o(this.oom, new AnonymousClass4());
            this.oom.loadUrl(this.n);
            this.ooo.addView(this.oom);
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.thinkup.basead.oo.o.2
            public AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                o.this.o();
            }
        });
    }

    private void m() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Context context = getContext();
        this.m0 = (ImageView) findViewById(o0o.o(context, "myoffer_feedback_iv_close", "id"));
        this.om = (RelativeLayout) findViewById(o0o.o(context, "myoffer_feedback_container", "id"));
        this.ooo = (FrameLayout) findViewById(o0o.o(context, "myoffer_feedback_privacy_web_container", "id"));
        this.on = (EditText) findViewById(o0o.o(context, "myoffer_feedback_et", "id"));
        this.mo = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_commit", "id"));
        this.mm = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_1", "id"));
        this.mn = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_2", "id"));
        this.n0 = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_3", "id"));
        this.no = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_4", "id"));
        this.nm = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_5", "id"));
        this.nn = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_6", "id"));
        this.o00 = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_7", "id"));
        this.o0o = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_8", "id"));
        this.o0m = (TextView) findViewById(o0o.o(context, "myoffer_feedback_tv_9", "id"));
        this.m0.setOnClickListener(new AnonymousClass5());
        this.mm.setOnClickListener(this.ono);
        this.mn.setOnClickListener(this.ono);
        this.n0.setOnClickListener(this.ono);
        this.no.setOnClickListener(this.ono);
        this.nm.setOnClickListener(this.ono);
        this.nn.setOnClickListener(this.ono);
        this.o00.setOnClickListener(this.ono);
        this.o0o.setOnClickListener(this.ono);
        this.o0m.setOnClickListener(this.ono);
        this.on.addTextChangedListener(new AnonymousClass6());
        this.mo.setOnClickListener(new AnonymousClass7());
        if (TextUtils.isEmpty(this.n)) {
            n();
            com.thinkup.core.common.oo0.oo.o(this.m, this.o, "");
            return;
        }
        this.om.setVisibility(8);
        this.ooo.setVisibility(0);
        BaseWebView baseWebView = new BaseWebView(context);
        this.oom = baseWebView;
        baseWebView.setBackgroundColor(-1);
        com.thinkup.core.basead.ui.o.o.o(this.oom, context, new AnonymousClass3());
        com.thinkup.core.basead.ui.o.o.o(this.oom, new AnonymousClass4());
        this.oom.loadUrl(this.n);
        this.ooo.addView(this.oom);
    }

    public void n() {
        this.om.setVisibility(0);
        this.ooo.setVisibility(8);
    }

    private void o(Context context) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        BaseWebView baseWebView = new BaseWebView(context);
        this.oom = baseWebView;
        baseWebView.setBackgroundColor(-1);
        com.thinkup.core.basead.ui.o.o.o(this.oom, context, new AnonymousClass3());
        com.thinkup.core.basead.ui.o.o.o(this.oom, new AnonymousClass4());
        this.oom.loadUrl(this.n);
        this.ooo.addView(this.oom);
    }

    public void om() {
        if (TextUtils.isEmpty(this.o0n) && TextUtils.isEmpty(this.on.getText().toString())) {
            this.mo.setEnabled(false);
        } else {
            this.mo.setEnabled(true);
        }
    }

    public void on() {
        o0n.m().o(new Runnable() { // from class: com.thinkup.basead.oo.o.8
            public AnonymousClass8() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    o.this.dismiss();
                } catch (Throwable unused) {
                }
            }
        }, 30L);
    }

    private void oo() {
        this.m0.setOnClickListener(new AnonymousClass5());
        this.mm.setOnClickListener(this.ono);
        this.mn.setOnClickListener(this.ono);
        this.n0.setOnClickListener(this.ono);
        this.no.setOnClickListener(this.ono);
        this.nm.setOnClickListener(this.ono);
        this.nn.setOnClickListener(this.ono);
        this.o00.setOnClickListener(this.ono);
        this.o0o.setOnClickListener(this.ono);
        this.o0m.setOnClickListener(this.ono);
        this.on.addTextChangedListener(new AnonymousClass6());
        this.mo.setOnClickListener(new AnonymousClass7());
    }

    private static void o(BaseWebView baseWebView, String str, String str2) {
        String str3;
        if (baseWebView == null || baseWebView.isDestroyed()) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str3 = String.format("javascript:window.HybridInteract.fireEvent('%s', '');", str);
        } else {
            str3 = String.format("javascript:window.HybridInteract.fireEvent('%s','%s');", str, o0.n(str2));
        }
        try {
            baseWebView.loadUrl(str3);
        } catch (Throwable unused) {
        }
    }

    public o(@NonNull Context context, int i) {
        super(context, i);
        this.o0 = o.class.getSimpleName();
        this.n = "";
        this.oon = false;
        this.om0 = "HybridInteract";
        this.omo = "HybridInteractCall";
        this.omm = "close";
        this.omn = "showfeedback";
        this.on0 = "browser";
        this.ono = new View.OnClickListener() { // from class: com.thinkup.basead.oo.o.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    o.o(o.this, textView, textView.getTag().toString());
                }
            }
        };
    }

    public static /* synthetic */ void o0(o oVar) {
        String strNnm;
        String str;
        ooo oooVar = oVar.o;
        if (oooVar != null) {
            strNnm = oooVar.nnm();
        } else {
            strNnm = "";
        }
        if (TextUtils.isEmpty(strNnm)) {
            return;
        }
        BaseWebView baseWebView = oVar.oom;
        String strEncodeToString = Base64.encodeToString(strNnm.getBytes(), 2);
        if (baseWebView == null || baseWebView.isDestroyed()) {
            return;
        }
        if (TextUtils.isEmpty(strEncodeToString)) {
            str = String.format("javascript:window.HybridInteract.fireEvent('%s', '');", "setData");
        } else {
            str = String.format("javascript:window.HybridInteract.fireEvent('%s','%s');", "setData", o0.n(strEncodeToString));
        }
        try {
            baseWebView.loadUrl(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:62:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L72
            java.lang.String r0 = "HybridInteractCall"
            boolean r0 = r6.startsWith(r0)
            if (r0 == 0) goto L72
            java.lang.String r0 = "_"
            java.lang.String[] r0 = r6.split(r0)
            int r1 = r0.length
            r2 = 2
            if (r1 < r2) goto L72
            r1 = 1
            r0 = r0[r1]
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L22
            goto L72
        L22:
            r0.getClass()
            int r3 = r0.hashCode()
            r4 = -1
            switch(r3) {
                case -1108117118: goto L43;
                case 94756344: goto L38;
                case 150940456: goto L2f;
                default: goto L2d;
            }
        L2d:
            r2 = r4
            goto L4d
        L2f:
            java.lang.String r1 = "browser"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4d
            goto L2d
        L38:
            java.lang.String r2 = "close"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L41
            goto L2d
        L41:
            r2 = r1
            goto L4d
        L43:
            java.lang.String r1 = "showfeedback"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L2d
        L4c:
            r2 = 0
        L4d:
            switch(r2) {
                case 0: goto L6f;
                case 1: goto L6b;
                case 2: goto L51;
                default: goto L50;
            }
        L50:
            goto L72
        L51:
            r0 = 27
            java.lang.String r6 = r6.substring(r0)     // Catch: java.lang.Throwable -> L72
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L72
            if (r0 != 0) goto L61
            java.lang.String r6 = java.net.URLDecoder.decode(r6)     // Catch: java.lang.Throwable -> L72
        L61:
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L72
            if (r0 != 0) goto L72
            com.thinkup.core.common.ooo.omo.o(r6)     // Catch: java.lang.Throwable -> L72
            return
        L6b:
            r5.on()
            return
        L6f:
            r5.n()
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.oo.o.o(java.lang.String):void");
    }

    private o(@NonNull Context context, boolean z, @Nullable DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.o0 = o.class.getSimpleName();
        this.n = "";
        this.oon = false;
        this.om0 = "HybridInteract";
        this.omo = "HybridInteractCall";
        this.omm = "close";
        this.omn = "showfeedback";
        this.on0 = "browser";
        this.ono = new View.OnClickListener() { // from class: com.thinkup.basead.oo.o.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    o.o(o.this, textView, textView.getTag().toString());
                }
            }
        };
    }

    public final void o(oo.o oVar, ooo oooVar, oom oomVar) {
        this.oo = oVar;
        this.o = oooVar;
        this.m = oomVar;
        if (oooVar != null) {
            this.n = oooVar.nnn();
        }
    }

    private void o(TextView textView, String str) {
        if (TextUtils.isEmpty(this.o0n)) {
            this.o0n = str;
            this.oo0 = textView;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#2265FF"));
                this.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview_pressed", mn.n));
            }
        } else if (TextUtils.equals(this.o0n, str)) {
            TextView textView2 = this.oo0;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#84879D"));
                this.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview", mn.n));
            }
            this.o0n = "";
            this.oo0 = null;
        } else {
            TextView textView3 = this.oo0;
            if (textView3 != null) {
                textView3.setTextColor(Color.parseColor("#84879D"));
                this.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview", mn.n));
            }
            this.o0n = str;
            this.oo0 = textView;
            textView.setTextColor(Color.parseColor("#2265FF"));
            this.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview_pressed", mn.n));
        }
        om();
    }

    public final void o() {
        oo.o oVar = this.oo;
        if (oVar != null) {
            oVar.m();
        }
        this.oo = null;
        this.o = null;
        this.m = null;
        BaseWebView baseWebView = this.oom;
        if (baseWebView != null) {
            baseWebView.destroy();
            this.oom = null;
        }
    }

    public static /* synthetic */ void o(o oVar, TextView textView, String str) {
        if (TextUtils.isEmpty(oVar.o0n)) {
            oVar.o0n = str;
            oVar.oo0 = textView;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#2265FF"));
                oVar.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview_pressed", mn.n));
            }
        } else if (TextUtils.equals(oVar.o0n, str)) {
            TextView textView2 = oVar.oo0;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#84879D"));
                oVar.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview", mn.n));
            }
            oVar.o0n = "";
            oVar.oo0 = null;
        } else {
            TextView textView3 = oVar.oo0;
            if (textView3 != null) {
                textView3.setTextColor(Color.parseColor("#84879D"));
                oVar.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview", mn.n));
            }
            oVar.o0n = str;
            oVar.oo0 = textView;
            textView.setTextColor(Color.parseColor("#2265FF"));
            oVar.oo0.setBackgroundResource(o0o.o(textView.getContext(), "myoffer_bg_feedback_textview_pressed", mn.n));
        }
        oVar.om();
    }
}
