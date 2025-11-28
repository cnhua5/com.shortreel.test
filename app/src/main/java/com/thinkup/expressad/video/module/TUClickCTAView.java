package com.thinkup.expressad.video.module;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.mm.n;
import com.thinkup.expressad.video.dynview.om.m0;
import com.thinkup.expressad.video.module.o.o.oo;
import com.thinkup.expressad.video.signal.factory.m;
import com.thinkup.expressad.video.signal.om;
import com.thinkup.expressad.widget.o;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class TUClickCTAView extends TUBaseView implements om {
    private static final String nm = "thinkup_reward_clickable_cta";
    private ViewGroup nn;
    private ImageView o00;
    private TextView o0m;
    private TextView o0n;
    private TextView o0o;
    private ObjectAnimator om0;
    private String oo0;
    private float oom;
    private int oon;
    private float ooo;

    /* renamed from: com.thinkup.expressad.video.module.TUClickCTAView$2 */
    public class AnonymousClass2 extends o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.widget.o
        public final void o(View view) throws JSONException {
            TUClickCTAView.m(TUClickCTAView.this);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUClickCTAView$3 */
    public class AnonymousClass3 extends o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.expressad.widget.o
        public final void o(View view) throws JSONException {
            TUClickCTAView.m(TUClickCTAView.this);
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUClickCTAView$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        public AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* renamed from: com.thinkup.expressad.video.module.TUClickCTAView$5 */
    public class AnonymousClass5 extends oo {
        public AnonymousClass5(ImageView imageView, o0 o0Var, String str) {
            super(imageView, o0Var, str);
        }

        @Override // com.thinkup.expressad.video.module.o.o.oo, com.thinkup.expressad.foundation.on.o0.n
        public final void o(String str, String str2) {
            super.o(str, str2);
            TUClickCTAView.this.m();
        }
    }

    public TUClickCTAView(Context context) {
        super(context);
    }

    public void m() {
        ImageView imageView = this.o00;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public boolean om() {
        this.nn = (ViewGroup) findViewById(findID("thinkup_viewgroup_ctaroot"));
        this.o00 = (ImageView) findViewById(findID("thinkup_iv_appicon"));
        this.o0o = (TextView) findViewById(findID("thinkup_tv_title"));
        TextView textView = (TextView) findViewById(findID("thinkup_tv_install"));
        this.o0n = textView;
        return isNotNULL(this.nn, this.o00, this.o0o, textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void on() throws org.json.JSONException {
        /*
            r4 = this;
            com.thinkup.expressad.foundation.o0.o0 r0 = r4.m
            if (r0 == 0) goto L7
            r0.mm()
        L7:
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1a
            r1.<init>()     // Catch: org.json.JSONException -> L1a
            java.lang.String r0 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: org.json.JSONException -> L18
            r2 = 0
            org.json.JSONObject r2 = r4.o(r2)     // Catch: org.json.JSONException -> L18
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L18
            goto L21
        L18:
            r0 = move-exception
            goto L1e
        L1a:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L1e:
            r0.printStackTrace()
        L21:
            com.thinkup.expressad.video.module.o.o r0 = r4.oo
            if (r0 == 0) goto L2a
            r2 = 105(0x69, float:1.47E-43)
            r0.o(r2, r1)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUClickCTAView.on():void");
    }

    private void oo() {
        setWrapContent();
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator objectAnimator = this.om0;
        if (objectAnimator != null) {
            try {
                objectAnimator.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.om0;
        if (objectAnimator != null) {
            try {
                objectAnimator.cancel();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.ooo = motionEvent.getRawX();
        this.oom = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        this.oon = configuration.orientation;
    }

    @Override // com.thinkup.expressad.video.signal.om
    public void preLoadData(m mVar) {
        o0 o0Var = this.m;
        if (o0Var != null) {
            if (o0Var.mm()) {
                o0 o0Var2 = this.m;
                new n();
                com.thinkup.expressad.video.dynview.n nVarM = n.m(this, o0Var2);
                com.thinkup.expressad.video.dynview.m.o();
                com.thinkup.expressad.video.dynview.m.o(nVarM, new AnonymousClass1(this));
            } else {
                int iFindLayout = findLayout(nm);
                if (iFindLayout >= 0) {
                    this.n.inflate(iFindLayout, this);
                    this.om = om();
                    n();
                    setWrapContent();
                }
            }
            if (this.om) {
                if (this.m.oo() == 2) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 95.0f), oom.m(getContext(), 38.0f));
                    layoutParams.addRule(11);
                    this.o0n.setLayoutParams(layoutParams);
                }
                this.o0n.setText(this.m.nomm);
                if (TextUtils.isEmpty(this.m.ono0())) {
                    m();
                } else {
                    com.thinkup.expressad.foundation.on.o0.m.o(this.o.getApplicationContext()).o(this.m.ono0(), new oo(this.o00, this.m, this.oo0) { // from class: com.thinkup.expressad.video.module.TUClickCTAView.5
                        public AnonymousClass5(ImageView imageView, o0 o0Var3, String str) {
                            super(imageView, o0Var3, str);
                        }

                        @Override // com.thinkup.expressad.video.module.o.o.oo, com.thinkup.expressad.foundation.on.o0.n
                        public final void o(String str, String str2) {
                            super.o(str, str2);
                            TUClickCTAView.this.m();
                        }
                    });
                }
                if (this.o0o != null && !TextUtils.isEmpty(this.m.on0m())) {
                    this.o0o.setText(this.m.on0m());
                }
                if (this.o0m == null || TextUtils.isEmpty(this.m.on0n())) {
                    return;
                }
                this.o0m.setText(this.m.on0n());
            }
        }
    }

    public void setObjectAnimator(ObjectAnimator objectAnimator) {
        this.om0 = objectAnimator;
    }

    public void setUnitId(String str) {
        this.oo0 = str;
    }

    public TUClickCTAView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public final void n() {
        super.n();
        if (this.om) {
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.mm()) {
                setOnClickListener(new o() { // from class: com.thinkup.expressad.video.module.TUClickCTAView.2
                    public AnonymousClass2() {
                    }

                    @Override // com.thinkup.expressad.widget.o
                    public final void o(View view) throws JSONException {
                        TUClickCTAView.m(TUClickCTAView.this);
                    }
                });
            }
            this.o0n.setOnClickListener(new o() { // from class: com.thinkup.expressad.video.module.TUClickCTAView.3
                public AnonymousClass3() {
                }

                @Override // com.thinkup.expressad.widget.o
                public final void o(View view) throws JSONException {
                    TUClickCTAView.m(TUClickCTAView.this);
                }
            });
            ImageView imageView = this.o00;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.module.TUClickCTAView.4
                    public AnonymousClass4() {
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m(com.thinkup.expressad.video.module.TUClickCTAView r4) throws org.json.JSONException {
        /*
            com.thinkup.expressad.foundation.o0.o0 r0 = r4.m
            if (r0 == 0) goto L7
            r0.mm()
        L7:
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1a
            r1.<init>()     // Catch: org.json.JSONException -> L1a
            java.lang.String r0 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: org.json.JSONException -> L18
            r2 = 0
            org.json.JSONObject r2 = r4.o(r2)     // Catch: org.json.JSONException -> L18
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L18
            goto L21
        L18:
            r0 = move-exception
            goto L1e
        L1a:
            r1 = move-exception
            r3 = r1
            r1 = r0
            r0 = r3
        L1e:
            r0.printStackTrace()
        L21:
            com.thinkup.expressad.video.module.o.o r4 = r4.oo
            if (r4 == 0) goto L2a
            r0 = 105(0x69, float:1.47E-43)
            r4.o(r0, r1)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.module.TUClickCTAView.m(com.thinkup.expressad.video.module.TUClickCTAView):void");
    }

    private void o(ViewGroup viewGroup, o0 o0Var) {
        new n();
        com.thinkup.expressad.video.dynview.n nVarM = n.m(viewGroup, o0Var);
        com.thinkup.expressad.video.dynview.m.o();
        com.thinkup.expressad.video.dynview.m.o(nVarM, new AnonymousClass1(viewGroup));
    }

    /* renamed from: com.thinkup.expressad.video.module.TUClickCTAView$1 */
    public class AnonymousClass1 implements m0 {
        final /* synthetic */ ViewGroup o;

        public AnonymousClass1(ViewGroup viewGroup) {
            this.o = viewGroup;
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.o oVar) {
            this.o.addView(oVar.o());
            TUClickCTAView tUClickCTAView = TUClickCTAView.this;
            tUClickCTAView.om = tUClickCTAView.om();
            TUClickCTAView tUClickCTAView2 = TUClickCTAView.this;
            tUClickCTAView2.o0m = (TextView) tUClickCTAView2.findViewById(tUClickCTAView2.findID("thinkup_tv_desc"));
            TUClickCTAView.this.n();
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.n.m mVar) {
            mVar.m();
        }
    }

    private void o() {
        int iFindLayout = findLayout(nm);
        if (iFindLayout >= 0) {
            this.n.inflate(iFindLayout, this);
            this.om = om();
            n();
            setWrapContent();
        }
    }
}
