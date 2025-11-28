package com.thinkup.expressad.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.module.o.o;
import com.thinkup.expressad.video.module.o.o.mm;
import com.thinkup.expressad.video.signal.factory.m;
import com.thinkup.expressad.video.signal.om;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class TUVideoEndCoverView extends TUBaseView implements om {
    private final String nm;
    private View nn;
    private ImageView o00;
    private TextView o0m;
    private TextView o0n;
    private ImageView o0o;
    private TextView oo0;
    private m ooo;

    /* renamed from: com.thinkup.expressad.video.module.TUVideoEndCoverView$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            o oVar = TUVideoEndCoverView.this.oo;
            if (oVar != null) {
                oVar.o(104, "");
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoEndCoverView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            TUVideoEndCoverView.this.o();
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUVideoEndCoverView$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            TUVideoEndCoverView.this.o();
        }
    }

    public TUVideoEndCoverView(Context context) {
        super(context);
        this.nm = "TUVideoEndCoverView";
    }

    private void m() {
        View view = this.nn;
        if (view == null) {
            init(this.o);
            preLoadData(this.ooo);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.nn.getParent()).removeView(this.nn);
        }
        addView(this.nn);
        o(this.nn);
        n();
    }

    private boolean o(View view) {
        if (view == null) {
            return true;
        }
        try {
            this.o00 = (ImageView) view.findViewById(findID("thinkup_vec_iv_icon"));
            this.o0o = (ImageView) view.findViewById(findID("thinkup_vec_iv_close"));
            this.o0m = (TextView) view.findViewById(findID("thinkup_vec_tv_title"));
            this.o0n = (TextView) view.findViewById(findID("thinkup_vec_tv_desc"));
            this.oo0 = (TextView) view.findViewById(findID("thinkup_vec_btn"));
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    private void oo() {
        ImageView imageView;
        o0 o0Var = this.m;
        if (o0Var != null) {
            if (!TextUtils.isEmpty(o0Var.ono0()) && (imageView = this.o00) != null) {
                com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.ono0(), new mm(imageView, oom.m(o0n.m().on(), 8.0f)));
            }
            TextView textView = this.o0m;
            if (textView != null) {
                textView.setText(this.m.on0m());
            }
            TextView textView2 = this.oo0;
            if (textView2 != null) {
                textView2.setText(this.m.nomm);
            }
            TextView textView3 = this.o0n;
            if (textView3 != null) {
                textView3.setText(this.m.on0n());
            }
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
        int iFindLayout = findLayout("thinkup_reward_videoend_cover");
        if (iFindLayout >= 0) {
            View viewInflate = this.n.inflate(iFindLayout, (ViewGroup) null);
            this.nn = viewInflate;
            if (viewInflate != null) {
                this.om = o(viewInflate);
                addView(this.nn, -1, -1);
                n();
            }
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public final void n() {
        super.n();
        this.o0o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoEndCoverView.1
            public AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                o oVar = TUVideoEndCoverView.this.oo;
                if (oVar != null) {
                    oVar.o(104, "");
                }
            }
        });
        this.o00.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoEndCoverView.2
            public AnonymousClass2() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                TUVideoEndCoverView.this.o();
            }
        });
        this.oo0.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUVideoEndCoverView.3
            public AnonymousClass3() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                TUVideoEndCoverView.this.o();
            }
        });
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.on = motionEvent.getRawX();
        this.m0 = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.o0 = configuration.orientation;
        removeView(this.nn);
        View view = this.nn;
        if (view == null) {
            init(this.o);
            preLoadData(this.ooo);
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) this.nn.getParent()).removeView(this.nn);
        }
        addView(this.nn);
        o(this.nn);
        n();
    }

    @Override // com.thinkup.expressad.video.signal.om
    public void preLoadData(m mVar) {
        ImageView imageView;
        this.ooo = mVar;
        try {
            o0 o0Var = this.m;
            if (o0Var == null || !this.om || o0Var == null) {
                return;
            }
            if (!TextUtils.isEmpty(o0Var.ono0()) && (imageView = this.o00) != null) {
                com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.ono0(), new mm(imageView, oom.m(o0n.m().on(), 8.0f)));
            }
            TextView textView = this.o0m;
            if (textView != null) {
                textView.setText(this.m.on0m());
            }
            TextView textView2 = this.oo0;
            if (textView2 != null) {
                textView2.setText(this.m.nomm);
            }
            TextView textView3 = this.o0n;
            if (textView3 != null) {
                textView3.setText(this.m.on0n());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public TUVideoEndCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.nm = "TUVideoEndCoverView";
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:40|42|75|43|(2:71|44)|(5:69|45|77|46|50)|57|73|58|65|(2:67|68)(1:79)) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0076, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x007c, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() throws org.json.JSONException {
        /*
            r6 = this;
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L78
            r1.<init>()     // Catch: org.json.JSONException -> L78
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L64
            r2.<init>()     // Catch: org.json.JSONException -> L64
            java.lang.String r1 = com.thinkup.expressad.foundation.on.o.mm0n     // Catch: org.json.JSONException -> L62
            com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()     // Catch: org.json.JSONException -> L62
            android.content.Context r3 = r3.on()     // Catch: org.json.JSONException -> L62
            float r4 = r6.on     // Catch: org.json.JSONException -> L62
            int r3 = com.thinkup.expressad.foundation.m0.oom.o(r3, r4)     // Catch: org.json.JSONException -> L62
            r2.put(r1, r3)     // Catch: org.json.JSONException -> L62
            java.lang.String r1 = com.thinkup.expressad.foundation.on.o.mmo0     // Catch: org.json.JSONException -> L62
            com.thinkup.core.common.n.o0n r3 = com.thinkup.core.common.n.o0n.m()     // Catch: org.json.JSONException -> L62
            android.content.Context r3 = r3.on()     // Catch: org.json.JSONException -> L62
            float r4 = r6.m0     // Catch: org.json.JSONException -> L62
            int r3 = com.thinkup.expressad.foundation.m0.oom.o(r3, r4)     // Catch: org.json.JSONException -> L62
            r2.put(r1, r3)     // Catch: org.json.JSONException -> L62
            java.lang.String r1 = com.thinkup.expressad.foundation.on.o.mmom     // Catch: org.json.JSONException -> L62
            r3 = 0
            r2.put(r1, r3)     // Catch: org.json.JSONException -> L62
            android.content.Context r1 = r6.getContext()     // Catch: java.lang.Exception -> L48
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L48
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Exception -> L48
            int r1 = r1.orientation     // Catch: java.lang.Exception -> L48
            r6.o0 = r1     // Catch: java.lang.Exception -> L48
            goto L4c
        L48:
            r1 = move-exception
            r1.printStackTrace()     // Catch: org.json.JSONException -> L62
        L4c:
            java.lang.String r1 = com.thinkup.expressad.foundation.on.o.mmon     // Catch: org.json.JSONException -> L62
            int r3 = r6.o0     // Catch: org.json.JSONException -> L62
            r2.put(r1, r3)     // Catch: org.json.JSONException -> L62
            java.lang.String r1 = com.thinkup.expressad.foundation.on.o.mmm0     // Catch: org.json.JSONException -> L62
            android.content.Context r3 = r6.getContext()     // Catch: org.json.JSONException -> L62
            float r3 = com.thinkup.expressad.foundation.m0.oom.n(r3)     // Catch: org.json.JSONException -> L62
            double r3 = (double) r3     // Catch: org.json.JSONException -> L62
            r2.put(r1, r3)     // Catch: org.json.JSONException -> L62
            goto L6b
        L62:
            r1 = move-exception
            goto L68
        L64:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L68:
            r1.getMessage()     // Catch: org.json.JSONException -> L78
        L6b:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L78
            r1.<init>()     // Catch: org.json.JSONException -> L78
            java.lang.String r0 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: org.json.JSONException -> L76
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L76
            goto L7f
        L76:
            r0 = move-exception
            goto L7c
        L78:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L7c:
            r0.printStackTrace()
        L7f:
            com.thinkup.expressad.video.module.o.o r0 = r6.oo
            if (r0 == 0) goto L88
            r2 = 105(0x69, float:1.47E-43)
            r0.o(r2, r1)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUVideoEndCoverView.o():void");
    }
}
