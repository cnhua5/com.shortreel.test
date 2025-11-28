package com.mbridge.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.video.module.listener.impl.j;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class MBridgeVideoEndCoverView extends MBridgeBaseView {
    private final String m;
    private View n;
    private ImageView o;
    private ImageView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private com.mbridge.msdk.video.signal.factory.b t;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MBridgeVideoEndCoverView.this.notifyListener.a(104, "");
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            MBridgeVideoEndCoverView.this.g();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            MBridgeVideoEndCoverView.this.g();
        }
    }

    public MBridgeVideoEndCoverView(Context context) {
        super(context);
        this.m = "MBridgeVideoEndCoverView";
    }

    private boolean a(View view) {
        if (view == null) {
            return true;
        }
        try {
            this.o = (ImageView) view.findViewById(findID("mbridge_vec_iv_icon"));
            this.p = (ImageView) view.findViewById(findID("mbridge_vec_iv_close"));
            this.q = (TextView) view.findViewById(findID("mbridge_vec_tv_title"));
            this.r = (TextView) view.findViewById(findID("mbridge_vec_tv_desc"));
            this.s = (TextView) view.findViewById(findID("mbridge_vec_btn"));
            return true;
        } catch (Throwable th) {
            p0.b("MBridgeVideoEndCoverView", th.getMessage());
            return false;
        }
    }

    private void e() {
        ImageView imageView;
        CampaignEx campaignEx = this.b;
        if (campaignEx != null) {
            if (!TextUtils.isEmpty(campaignEx.getIconUrl()) && (imageView = this.o) != null) {
                a1.a(imageView, this.b.getLocalRequestId(), this.b.getLocalAllowTrackClick());
                com.mbridge.msdk.foundation.same.image.b.a(this.a.getApplicationContext()).a(this.b.getIconUrl(), new j(this.o, u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 8.0f)));
            }
            TextView textView = this.q;
            if (textView != null) {
                textView.setText(this.b.getAppName());
            }
            TextView textView2 = this.s;
            if (textView2 != null) {
                a1.a(textView2, this.b.getLocalRequestId(), this.b.getLocalAllowTrackClick());
                this.s.setText(this.b.getAdCall());
            }
            TextView textView3 = this.r;
            if (textView3 != null) {
                textView3.setText(this.b.getAppDesc());
            }
        }
    }

    private void f() {
        View view = this.n;
        if (view == null) {
            init(this.a);
            preLoadData(this.t);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.n.getParent()).removeView(this.n);
        }
        addView(this.n);
        a(this.n);
        d();
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void d() {
        super.d();
        this.p.setOnClickListener(new a());
        this.o.setOnClickListener(new b());
        this.s.setOnClickListener(new c());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:36|70|38|(2:64|39)|(5:62|40|66|41|45)|52|68|53|60|61|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x007b, code lost:
    
        r1 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0080, code lost:
    
        r1.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() throws org.json.JSONException {
        /*
            r5 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7d
            r0.<init>()     // Catch: org.json.JSONException -> L7d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L63
            r1.<init>()     // Catch: org.json.JSONException -> L63
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.h     // Catch: org.json.JSONException -> L61
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: org.json.JSONException -> L61
            android.content.Context r2 = r2.d()     // Catch: org.json.JSONException -> L61
            float r3 = r5.f     // Catch: org.json.JSONException -> L61
            int r2 = com.mbridge.msdk.foundation.tools.u0.b(r2, r3)     // Catch: org.json.JSONException -> L61
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L61
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.i     // Catch: org.json.JSONException -> L61
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch: org.json.JSONException -> L61
            android.content.Context r2 = r2.d()     // Catch: org.json.JSONException -> L61
            float r3 = r5.g     // Catch: org.json.JSONException -> L61
            int r2 = com.mbridge.msdk.foundation.tools.u0.b(r2, r3)     // Catch: org.json.JSONException -> L61
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L61
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.m     // Catch: org.json.JSONException -> L61
            r2 = 0
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L61
            android.content.Context r0 = r5.getContext()     // Catch: java.lang.Exception -> L47
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Exception -> L47
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Exception -> L47
            int r0 = r0.orientation     // Catch: java.lang.Exception -> L47
            r5.d = r0     // Catch: java.lang.Exception -> L47
            goto L4b
        L47:
            r0 = move-exception
            r0.printStackTrace()     // Catch: org.json.JSONException -> L61
        L4b:
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.k     // Catch: org.json.JSONException -> L61
            int r2 = r5.d     // Catch: org.json.JSONException -> L61
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L61
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.l     // Catch: org.json.JSONException -> L61
            android.content.Context r2 = r5.getContext()     // Catch: org.json.JSONException -> L61
            float r2 = com.mbridge.msdk.foundation.tools.u0.d(r2)     // Catch: org.json.JSONException -> L61
            double r2 = (double) r2     // Catch: org.json.JSONException -> L61
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L61
            goto L70
        L61:
            r0 = move-exception
            goto L67
        L63:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L67:
            java.lang.String r2 = "MBridgeVideoEndCoverView"
            java.lang.String r0 = r0.getMessage()     // Catch: org.json.JSONException -> L7d
            com.mbridge.msdk.foundation.tools.p0.b(r2, r0)     // Catch: org.json.JSONException -> L7d
        L70:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7d
            r0.<init>()     // Catch: org.json.JSONException -> L7d
            java.lang.String r2 = com.mbridge.msdk.foundation.same.a.j     // Catch: org.json.JSONException -> L7b
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L7b
            goto L83
        L7b:
            r1 = move-exception
            goto L80
        L7d:
            r0 = move-exception
            r1 = r0
            r0 = 0
        L80:
            r1.printStackTrace()
        L83:
            com.mbridge.msdk.video.module.listener.a r1 = r5.notifyListener
            r2 = 105(0x69, float:1.47E-43)
            r1.a(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.module.MBridgeVideoEndCoverView.g():void");
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("mbridge_reward_videoend_cover");
        if (h0.a(iFindLayout)) {
            View viewInflate = this.c.inflate(iFindLayout, (ViewGroup) null);
            this.n = viewInflate;
            if (viewInflate != null) {
                this.e = a(viewInflate);
                addView(this.n, -1, -1);
                d();
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f = motionEvent.getRawX();
        this.g = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.mbridge.msdk.video.module.MBridgeBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.d = configuration.orientation;
        removeView(this.n);
        f();
    }

    public void preLoadData(com.mbridge.msdk.video.signal.factory.b bVar) {
        this.t = bVar;
        try {
            if (this.b == null || !this.e) {
                return;
            }
            e();
        } catch (Throwable th) {
            p0.a("MBridgeVideoEndCoverView", th.getMessage());
        }
    }

    public MBridgeVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = "MBridgeVideoEndCoverView";
    }
}
