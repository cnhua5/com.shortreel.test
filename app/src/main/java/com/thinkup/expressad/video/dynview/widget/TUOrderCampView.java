package com.thinkup.expressad.video.dynview.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.omo;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.om.m;
import com.thinkup.expressad.video.dynview.om.m0;
import com.thinkup.expressad.video.dynview.om.n;
import com.thinkup.expressad.video.module.TUBaseView;
import com.thinkup.expressad.widget.FeedBackButton;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class TUOrderCampView extends TUBaseView {
    private TUOrderCampView nm;
    private List<o0> nn;
    private int o00;
    private int o0m;
    private int o0n;
    private int o0o;
    private n om0;
    private boolean omm;
    private m omo;
    private String oo0;
    private ImageView oom;
    private boolean oon;
    private FeedBackButton ooo;

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUOrderCampView$3 */
    public class AnonymousClass3 implements com.thinkup.expressad.foundation.om.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
        }
    }

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUOrderCampView$4 */
    public class AnonymousClass4 implements View.OnClickListener {
        final /* synthetic */ String o;

        public AnonymousClass4(String str) {
            this.o = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            omo.o(this.o);
        }
    }

    public TUOrderCampView(Context context) {
        super(context);
        this.oon = false;
        this.om0 = new n() { // from class: com.thinkup.expressad.video.dynview.widget.TUOrderCampView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.expressad.video.dynview.om.n
            public final void o(o0 o0Var, int i) {
                if (o0Var != null) {
                    try {
                        TUOrderCampView.this.setCampaign(o0Var);
                        TUOrderCampView.o(TUOrderCampView.this, o0Var, i);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }

            @Override // com.thinkup.expressad.video.dynview.om.n
            public final void o() {
                TUOrderCampView.o(TUOrderCampView.this);
            }
        };
        this.omm = false;
    }

    private void om() {
        if (this.oom == null) {
            return;
        }
        com.thinkup.expressad.foundation.m.m.n().om();
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        if (oVarM == null) {
            this.oom.setVisibility(8);
            return;
        }
        String strMo0 = oVarM.mo0();
        if (TextUtils.isEmpty(strMo0)) {
            this.oom.setVisibility(8);
        }
        this.oom.setOnClickListener(new AnonymousClass4(strMo0));
    }

    private void oo() {
        FeedBackButton feedBackButton = this.ooo;
        if (feedBackButton == null) {
            return;
        }
        List<o0> list = this.nn;
        if (list == null) {
            feedBackButton.setVisibility(8);
            return;
        }
        if (list.get(0) == null) {
            this.ooo.setVisibility(8);
            return;
        }
        if (!com.thinkup.expressad.foundation.om.m.o().m()) {
            this.ooo.setVisibility(8);
            return;
        }
        this.oo0 = this.nn.get(0).mom();
        this.m = this.nn.get(0);
        com.thinkup.expressad.foundation.om.m.o().o(this.oo0 + "_2", new AnonymousClass3());
        com.thinkup.expressad.foundation.om.m.o().o(this.oo0 + "_2", this.m);
        com.thinkup.expressad.foundation.om.m.o().o(this.oo0 + "_2", this.ooo);
    }

    public void createView(ViewGroup viewGroup) {
        if (this.nn == null) {
            m mVar = this.omo;
            if (mVar != null) {
                mVar.m();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put(com.thinkup.expressad.video.dynview.o.o.m0o, this.om0);
        new com.thinkup.expressad.video.dynview.mm.n();
        com.thinkup.expressad.video.dynview.n nVarM = com.thinkup.expressad.video.dynview.mm.n.m(o0n.m().on(), this.nn);
        com.thinkup.expressad.video.dynview.m.o();
        com.thinkup.expressad.video.dynview.m.o(nVarM, new m0() { // from class: com.thinkup.expressad.video.dynview.widget.TUOrderCampView.2
            final /* synthetic */ ViewGroup o;

            public AnonymousClass2(ViewGroup viewGroup2) {
                viewGroup = viewGroup2;
            }

            @Override // com.thinkup.expressad.video.dynview.om.m0
            public final void o(com.thinkup.expressad.video.dynview.o oVar) {
                try {
                    TUOrderCampView.this.nm.addView(oVar.o());
                    TUOrderCampView.this.oon = oVar.n();
                    viewGroup.removeAllViews();
                    viewGroup.addView(TUOrderCampView.this.nm);
                    TUOrderCampView.this.setViewStatus();
                    if (TUOrderCampView.this.omo != null) {
                        TUOrderCampView.this.omo.o();
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }

            @Override // com.thinkup.expressad.video.dynview.om.m0
            public final void o(com.thinkup.expressad.video.dynview.n.m mVar2) {
                try {
                    if (TUOrderCampView.this.omo != null) {
                        TUOrderCampView.this.omo.m();
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }, map);
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
        this.nm = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x002f A[SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() throws org.json.JSONException {
        /*
            r5 = this;
            super.onAttachedToWindow()
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r0 = r5.nn
            if (r0 != 0) goto L8
            goto L32
        L8:
            r0 = 0
        L9:
            java.util.List<com.thinkup.expressad.foundation.o0.o0> r1 = r5.nn
            int r1 = r1.size()
            if (r0 >= r1) goto L32
            r1 = 0
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1f
            r2.<init>()     // Catch: org.json.JSONException -> L1f
            java.lang.String r1 = "camp_position"
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L1d
            goto L26
        L1d:
            r1 = move-exception
            goto L23
        L1f:
            r2 = move-exception
            r4 = r2
            r2 = r1
            r1 = r4
        L23:
            r1.printStackTrace()
        L26:
            com.thinkup.expressad.video.module.o.o r1 = r5.oo
            if (r1 == 0) goto L2f
            r3 = 110(0x6e, float:1.54E-43)
            r1.o(r3, r2)
        L2f:
            int r0 = r0 + 1
            goto L9
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.dynview.widget.TUOrderCampView.onAttachedToWindow():void");
    }

    public void setCampOrderViewBuildCallback(m mVar) {
        this.omo = mVar;
    }

    public void setCampaignExes(List<o0> list) {
        this.nn = list;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) {
        this.o00 = i;
        this.o0o = i2;
        this.o0m = i3;
        this.o0n = i4;
        setViewStatus();
    }

    public void setRewarded(boolean z) {
        this.omm = z;
    }

    public void setViewStatus() {
        TUOrderCampView tUOrderCampView = this.nm;
        if (tUOrderCampView == null || !this.omm) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) tUOrderCampView.findViewById(filterFindViewId(this.oon, "thinkup_native_order_camp_controller"));
        this.ooo = (FeedBackButton) this.nm.findViewById(filterFindViewId(this.oon, "thinkup_native_order_camp_feed_btn"));
        this.oom = (ImageView) this.nm.findViewById(filterFindViewId(this.oon, "thinkup_iv_link"));
        if (relativeLayout != null) {
            relativeLayout.setPadding(this.o00, this.o0m, this.o0o, this.o0n);
        }
        FeedBackButton feedBackButton = this.ooo;
        if (feedBackButton != null && feedBackButton != null) {
            try {
                List<o0> list = this.nn;
                if (list == null) {
                    feedBackButton.setVisibility(8);
                } else if (list.get(0) != null && com.thinkup.expressad.foundation.om.m.o().m()) {
                    this.oo0 = this.nn.get(0).mom();
                    this.m = this.nn.get(0);
                    com.thinkup.expressad.foundation.om.m.o().o(this.oo0 + "_2", new AnonymousClass3());
                    com.thinkup.expressad.foundation.om.m.o().o(this.oo0 + "_2", this.m);
                    com.thinkup.expressad.foundation.om.m.o().o(this.oo0 + "_2", this.ooo);
                } else {
                    this.ooo.setVisibility(8);
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        ImageView imageView = this.oom;
        if (imageView == null || imageView == null) {
            return;
        }
        try {
            com.thinkup.expressad.foundation.m.m.n().om();
            com.thinkup.expressad.om.m.o();
            com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
            if (oVarM == null) {
                this.oom.setVisibility(8);
                return;
            }
            String strMo0 = oVarM.mo0();
            if (TextUtils.isEmpty(strMo0)) {
                this.oom.setVisibility(8);
            }
            this.oom.setOnClickListener(new AnonymousClass4(strMo0));
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    public void startAlphaAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(500L);
        this.nm.startAnimation(alphaAnimation);
    }

    public void startTranslateAnimation() {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
        translateAnimation.setDuration(500L);
        this.nm.startAnimation(translateAnimation);
    }

    private void m() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 2, 0.5f, 2, 0.5f);
        scaleAnimation.setDuration(500L);
        this.nm.startAnimation(scaleAnimation);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o(com.thinkup.expressad.foundation.o0.o0 r2, int r3, int r4) throws org.json.JSONException {
        /*
            r1 = this;
            if (r2 == 0) goto L16
            boolean r0 = r2.mm()
            if (r0 == 0) goto L16
            com.thinkup.expressad.foundation.o0.o0$n r2 = r2.mm0()     // Catch: java.lang.Exception -> L12
            if (r2 == 0) goto L16
            r2.m()     // Catch: java.lang.Exception -> L12
            goto L16
        L12:
            r2 = move-exception
            r2.getMessage()
        L16:
            r2 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2d
            r0.<init>()     // Catch: org.json.JSONException -> L2d
            java.lang.String r2 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: org.json.JSONException -> L2b
            org.json.JSONObject r3 = r1.o(r3)     // Catch: org.json.JSONException -> L2b
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L2b
            java.lang.String r2 = "camp_position"
            r0.put(r2, r4)     // Catch: org.json.JSONException -> L2b
            goto L33
        L2b:
            r2 = move-exception
            goto L30
        L2d:
            r3 = move-exception
            r0 = r2
            r2 = r3
        L30:
            r2.printStackTrace()
        L33:
            com.thinkup.expressad.video.module.o.o r2 = r1.oo
            if (r2 == 0) goto L3c
            r3 = 105(0x69, float:1.47E-43)
            r2.o(r3, r0)
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.dynview.widget.TUOrderCampView.o(com.thinkup.expressad.foundation.o0.o0, int, int):void");
    }

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUOrderCampView$1 */
    public class AnonymousClass1 implements n {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.video.dynview.om.n
        public final void o(o0 o0Var, int i) {
            if (o0Var != null) {
                try {
                    TUOrderCampView.this.setCampaign(o0Var);
                    TUOrderCampView.o(TUOrderCampView.this, o0Var, i);
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }

        @Override // com.thinkup.expressad.video.dynview.om.n
        public final void o() {
            TUOrderCampView.o(TUOrderCampView.this);
        }
    }

    public TUOrderCampView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.oon = false;
        this.om0 = new n() { // from class: com.thinkup.expressad.video.dynview.widget.TUOrderCampView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.expressad.video.dynview.om.n
            public final void o(o0 o0Var, int i) {
                if (o0Var != null) {
                    try {
                        TUOrderCampView.this.setCampaign(o0Var);
                        TUOrderCampView.o(TUOrderCampView.this, o0Var, i);
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            }

            @Override // com.thinkup.expressad.video.dynview.om.n
            public final void o() {
                TUOrderCampView.o(TUOrderCampView.this);
            }
        };
        this.omm = false;
    }

    /* renamed from: com.thinkup.expressad.video.dynview.widget.TUOrderCampView$2 */
    public class AnonymousClass2 implements m0 {
        final /* synthetic */ ViewGroup o;

        public AnonymousClass2(ViewGroup viewGroup2) {
            viewGroup = viewGroup2;
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.o oVar) {
            try {
                TUOrderCampView.this.nm.addView(oVar.o());
                TUOrderCampView.this.oon = oVar.n();
                viewGroup.removeAllViews();
                viewGroup.addView(TUOrderCampView.this.nm);
                TUOrderCampView.this.setViewStatus();
                if (TUOrderCampView.this.omo != null) {
                    TUOrderCampView.this.omo.o();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.n.m mVar2) {
            try {
                if (TUOrderCampView.this.omo != null) {
                    TUOrderCampView.this.omo.m();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    private void o() {
        com.thinkup.expressad.video.module.o.o oVar = this.oo;
        if (oVar != null) {
            oVar.o(104, "");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void o(com.thinkup.expressad.video.dynview.widget.TUOrderCampView r2, com.thinkup.expressad.foundation.o0.o0 r3, int r4) throws org.json.JSONException {
        /*
            if (r3 == 0) goto L16
            boolean r0 = r3.mm()
            if (r0 == 0) goto L16
            com.thinkup.expressad.foundation.o0.o0$n r3 = r3.mm0()     // Catch: java.lang.Exception -> L12
            if (r3 == 0) goto L16
            r3.m()     // Catch: java.lang.Exception -> L12
            goto L16
        L12:
            r3 = move-exception
            r3.getMessage()
        L16:
            r3 = 0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2e
            r0.<init>()     // Catch: org.json.JSONException -> L2e
            java.lang.String r3 = com.thinkup.expressad.foundation.on.o.mmoo     // Catch: org.json.JSONException -> L2c
            r1 = 0
            org.json.JSONObject r1 = r2.o(r1)     // Catch: org.json.JSONException -> L2c
            r0.put(r3, r1)     // Catch: org.json.JSONException -> L2c
            java.lang.String r3 = "camp_position"
            r0.put(r3, r4)     // Catch: org.json.JSONException -> L2c
            goto L34
        L2c:
            r3 = move-exception
            goto L31
        L2e:
            r4 = move-exception
            r0 = r3
            r3 = r4
        L31:
            r3.printStackTrace()
        L34:
            com.thinkup.expressad.video.module.o.o r2 = r2.oo
            if (r2 == 0) goto L3d
            r3 = 105(0x69, float:1.47E-43)
            r2.o(r3, r0)
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.video.dynview.widget.TUOrderCampView.o(com.thinkup.expressad.video.dynview.widget.TUOrderCampView, com.thinkup.expressad.foundation.o0.o0, int):void");
    }

    public static /* synthetic */ void o(TUOrderCampView tUOrderCampView) {
        com.thinkup.expressad.video.module.o.o oVar = tUOrderCampView.oo;
        if (oVar != null) {
            oVar.o(104, "");
        }
    }
}
