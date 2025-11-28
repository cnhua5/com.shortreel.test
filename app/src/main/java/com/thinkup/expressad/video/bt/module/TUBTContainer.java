package com.thinkup.expressad.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.mo;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.on.o.om;
import com.thinkup.expressad.out.oo;
import com.thinkup.expressad.video.bt.module.m.m0;
import com.thinkup.expressad.video.signal.container.AbstractJSContainer;
import com.thinkup.expressad.video.signal.m;
import com.thinkup.expressad.video.signal.o.mm;
import com.thinkup.expressad.video.signal.o.n;
import com.thinkup.expressad.videocommon.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUBTContainer extends AbstractJSContainer implements m {
    private static final String oo = "TUBTContainer";
    private FrameLayout m0;
    private boolean m00;
    private boolean m0m;
    private List<o0> m0n;
    private String m0o;
    private WindVaneWebView mm;
    private com.thinkup.expressad.video.bt.module.o.m mm0;
    private String mmm;
    private boolean mmn;
    private String mmo;
    private int mn0;
    private int mnm;
    private String mnn;
    private boolean mno;
    private TUBTLayout mo;
    private List<com.thinkup.expressad.videocommon.m.o> mo0;
    private m0 mom;
    private m0 mon;
    private com.thinkup.expressad.video.bt.module.o.o moo;
    private com.thinkup.expressad.video.dynview.om.o0 n00;
    private com.thinkup.expressad.video.o.o n0o;
    o0 o;
    private int om;
    private LayoutInflater omn;
    private int on;
    private Context on0;
    private ImageView onm;
    private boolean onn;
    private TextView ono;

    public class o extends n.o {
        private o() {
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.out.mn.n
        public final void m(oo ooVar, String str) {
            super.m(ooVar, str);
            ooo.m();
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o() {
            super.o();
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o0() {
            super.o0();
        }

        public /* synthetic */ o(TUBTContainer tUBTContainer, byte b) {
            this();
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.out.mn.n
        public final void o(o0 o0Var, String str) {
            super.o(o0Var, str);
            FrameLayout unused = TUBTContainer.this.m0;
            ooo.o();
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.out.mn.n
        public final void o(oo ooVar, String str) {
            super.o(ooVar, str);
            ooo.m();
            if (ooVar == null || !(ooVar instanceof o0)) {
                return;
            }
            try {
                o0 o0Var = (o0) ooVar;
                String strOptString = new JSONObject(TUBTContainer.this.getJSVideoModule().getCurrentProgress()).optString("progress", "");
                if (o0Var.mn0() == 3 && o0Var.onm() == 2 && strOptString.equals("1.0") && ((AbstractJSContainer) TUBTContainer.this).n0 != null) {
                    if (!TUBTContainer.this.m00) {
                        ((AbstractJSContainer) TUBTContainer.this).n0.finish();
                    } else {
                        TUBTContainer.this.onAdClose();
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o(o0 o0Var, boolean z) {
            super.o(o0Var, z);
            TUBTContainer.this.mon.o(o0Var);
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o(int i, String str) {
            super.o(i, str);
        }
    }

    public TUBTContainer(Context context) {
        super(context);
        this.om = 0;
        this.on = 1;
        this.onn = false;
        this.m00 = true;
        this.m0m = false;
        this.mn0 = 1;
        init(context);
    }

    private static boolean om() {
        return true;
    }

    private static int on() {
        return 1;
    }

    private static void oo() {
    }

    public void addNativeCloseButtonWhenWebViewCrash() {
        try {
            ImageView imageView = new ImageView(o0n.m().on());
            int iM = oom.m(o0n.m().on(), 48.0f);
            int iM2 = oom.m(o0n.m().on(), 20.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iM, iM);
            layoutParams.setMargins(iM2, iM2, iM2, iM2);
            layoutParams.gravity = 5;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(mn.o(o0n.m().on(), "thinkup_reward_close", mn.n));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.expressad.video.bt.module.TUBTContainer.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TUBTContainer.this.onAdClose();
                }
            });
            addView(imageView);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void appendSubView(TUBTContainer tUBTContainer, TUTempContainer tUTempContainer, JSONObject jSONObject) {
        try {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (jSONObject != null) {
                Context contextOn = o0n.m().on();
                int iOptInt = jSONObject.optInt("left", -999);
                int iOptInt2 = jSONObject.optInt("top", -999);
                int iOptInt3 = jSONObject.optInt("right", -999);
                int iOptInt4 = jSONObject.optInt("bottom", -999);
                if (iOptInt != -999 && contextOn != null) {
                    layoutParams.leftMargin = oom.m(contextOn, iOptInt);
                }
                if (iOptInt2 != -999 && contextOn != null) {
                    layoutParams.topMargin = oom.m(contextOn, iOptInt2);
                }
                if (iOptInt3 != -999 && contextOn != null) {
                    layoutParams.rightMargin = oom.m(contextOn, iOptInt3);
                }
                if (iOptInt4 != -999 && contextOn != null) {
                    layoutParams.bottomMargin = oom.m(contextOn, iOptInt4);
                }
                int iOptInt5 = jSONObject.optInt("width");
                int iOptInt6 = jSONObject.optInt("height");
                if (iOptInt5 > 0) {
                    layoutParams.width = iOptInt5;
                }
                if (iOptInt6 > 0) {
                    layoutParams.height = iOptInt6;
                }
            }
            tUBTContainer.addView(tUTempContainer, layoutParams);
            tUTempContainer.setActivity(this.n0);
            tUTempContainer.setMute(this.o0n);
            tUTempContainer.setBidCampaign(this.onn);
            tUTempContainer.setIV(this.oo0);
            tUTempContainer.setBigOffer(this.m00);
            tUTempContainer.setIVRewardEnable(this.oom, this.oon, this.om0);
            tUTempContainer.setShowRewardListener(this.mon);
            tUTempContainer.setCampaignDownLoadTask(o0(tUTempContainer.getCampaign()));
            tUTempContainer.setTUTempCallback(o0());
            tUTempContainer.setH5Cbp(getJSCommon().oo());
            tUTempContainer.setWebViewFront(getJSCommon().om());
            tUTempContainer.init(this.on0);
            tUTempContainer.onCreate();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void broadcast(String str, JSONObject jSONObject) throws JSONException {
        if (this.mm != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", this.om);
                jSONObject2.put("id", this.m0o);
                jSONObject2.put("eventName", str);
                jSONObject2.put("data", jSONObject);
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.mm, "broadcast", Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.thinkup.expressad.video.bt.o.n.o();
                com.thinkup.expressad.video.bt.o.n.o((WebView) this.mm, "broadcast", this.m0o);
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.o0
    public void click(int i, String str) {
    }

    public int findID(String str) {
        return mn.o(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return mn.o(getContext(), str, "layout");
    }

    @Override // com.thinkup.expressad.video.signal.o0
    public void handlerH5Exception(int i, String str) {
    }

    public void init(Context context) {
        this.on0 = context;
        this.omn = LayoutInflater.from(context);
    }

    public boolean isNativeKilledCallback(o0 o0Var) {
        if (getJSCommon().oo() != 1 && o0Var != null) {
            if (o0Var.nm() == 1) {
                com.thinkup.expressad.videocommon.oo.o0 o0Var2 = this.nn;
                if (o0Var2 != null) {
                    if (o0Var2.mon() == 1) {
                        o0Var.nn(1);
                        return true;
                    }
                    o0Var.nn(0);
                    return false;
                }
            } else {
                if (o0Var.on0()) {
                    o0Var.nn(0);
                    return false;
                }
                int iO = this.nn.o();
                o0Var.nn(iO);
                if (iO == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public void onAdClose() {
        Activity activity = this.n0;
        if (activity != null) {
            activity.finish();
        }
    }

    public void onBackPressed() {
        try {
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUTempContainer) {
                    ((TUTempContainer) view).onBackPressed();
                } else if (view instanceof TUBTWebView) {
                    ((TUBTWebView) view).onBackPressed();
                } else if (view instanceof TUBTLayout) {
                    ((TUBTLayout) view).onBackPressed();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        try {
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUTempContainer) {
                    ((TUTempContainer) view).onConfigurationChanged(configuration);
                } else if (view instanceof TUBTWebView) {
                    ((TUBTWebView) view).onConfigurationChanged(configuration);
                } else if (view instanceof TUBTLayout) {
                    ((TUBTLayout) view).onConfigurationChanged(configuration);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void onCreate() {
        String strO0m0;
        WindVaneWebView windVaneWebViewO;
        o0 o0Var;
        try {
            int iFindLayout = findLayout("thinkup_bt_container");
            if (iFindLayout < 0) {
                o("thinkup_bt_container layout null");
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.omn.inflate(iFindLayout, this);
            this.m0 = frameLayout;
            if (frameLayout == null) {
                o("ViewIds null");
                return;
            }
            this.mmm = "";
            List<o0> list = this.m0n;
            byte b = 0;
            if (list == null || list.size() <= 0) {
                strO0m0 = "";
            } else {
                o0 o0Var2 = this.m0n.get(0);
                strO0m0 = o0Var2.o0m0();
                this.mmm = o0Var2.noo();
            }
            o.C0600o c0600oO = com.thinkup.expressad.videocommon.o.o(this.no + "_" + this.mmm + "_" + strO0m0);
            RelativeLayout.LayoutParams layoutParams = null;
            if (c0600oO != null) {
                this.m0o = c0600oO.m();
                c0600oO.o("");
                windVaneWebViewO = c0600oO.o();
            } else {
                windVaneWebViewO = null;
            }
            this.mm = windVaneWebViewO;
            com.thinkup.expressad.videocommon.o.m(this.no + "_" + this.mmm + "_" + strO0m0);
            WindVaneWebView windVaneWebView = this.mm;
            if (windVaneWebView == null) {
                List<o0> list2 = this.m0n;
                if (list2 == null || list2.size() <= 0 || (o0Var = this.m0n.get(0)) == null || !o0Var.mm()) {
                    o("big template webview is null");
                    return;
                }
                Context context = this.on0;
                if (this.n00 == null) {
                    o("ChoiceOneCallback is null");
                    return;
                }
                HashMap map = new HashMap();
                map.put(com.thinkup.expressad.video.dynview.o.o.m00, this.n00);
                com.thinkup.expressad.video.dynview.m.o();
                com.thinkup.expressad.video.dynview.m.o(context, this.m0n, new AnonymousClass2(), map);
                return;
            }
            com.thinkup.expressad.video.signal.factory.m mVar = new com.thinkup.expressad.video.signal.factory.m(this.n0, this, windVaneWebView);
            registerJsFactory(mVar);
            this.mm.setApiManagerJSFactory(mVar);
            if (this.mm.getParent() != null) {
                o("preload template webview is null or load error");
                return;
            }
            if (this.mm.getObject() instanceof mm) {
                mVar.o((mm) this.mm.getObject());
                if (this.mm != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.thinkup.expressad.foundation.on.o.mmm0, oom.n(getContext()));
                    try {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", this.o0o.o());
                            jSONObject2.put("amount", this.o0o.m());
                            jSONObject2.put("id", this.o0m);
                            jSONObject.put("userId", this.o00);
                            jSONObject.put("reward", jSONObject2);
                            jSONObject.put("playVideoMute", this.o0n);
                            jSONObject.put("extra", this.mnn);
                        } catch (Exception e) {
                            e.getMessage();
                        }
                    } catch (JSONException e2) {
                        e2.getMessage();
                    }
                    this.mon = new com.thinkup.expressad.video.bt.module.m.o0(o0(), "");
                    getJSNotifyProxy().o(jSONObject.toString());
                    getJSCommon().m0();
                    getJSCommon().o(new o(this, b));
                }
                ((n) getJSCommon()).o0n.o();
            }
            this.mm.setBackgroundColor(0);
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || !linkedHashMapM.containsKey(this.m0o)) {
                o("big template webviewLayout is null");
                return;
            }
            View view = linkedHashMapM.get(this.m0o);
            if (view instanceof TUBTLayout) {
                TUBTLayout tUBTLayout = (TUBTLayout) view;
                this.mo = tUBTLayout;
                tUBTLayout.addView(this.mm, 0, new FrameLayout.LayoutParams(-1, -1));
                com.thinkup.expressad.foundation.om.m.o().o(this.no + "_1", new com.thinkup.expressad.foundation.om.o() { // from class: com.thinkup.expressad.video.bt.module.TUBTContainer.1
                    @Override // com.thinkup.expressad.foundation.om.o
                    public final void m() {
                        String string;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (o0n.m().on() != null) {
                                jSONObject3.put("status", 2);
                            }
                            string = jSONObject3.toString();
                        } catch (Throwable th) {
                            String unused = TUBTContainer.oo;
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, BaseAbsFeedBackForH5.m, strEncodeToString);
                    }

                    @Override // com.thinkup.expressad.foundation.om.o
                    public final void n() {
                        String string;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (o0n.m().on() != null) {
                                jSONObject3.put("status", 2);
                            }
                            string = jSONObject3.toString();
                        } catch (Throwable th) {
                            String unused = TUBTContainer.oo;
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, BaseAbsFeedBackForH5.m, strEncodeToString);
                    }

                    @Override // com.thinkup.expressad.foundation.om.o
                    public final void o() {
                        String string;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (o0n.m().on() != null) {
                                jSONObject3.put("status", 1);
                            }
                            string = jSONObject3.toString();
                        } catch (Throwable th) {
                            String unused = TUBTContainer.oo;
                            th.getMessage();
                            string = "";
                        }
                        String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, BaseAbsFeedBackForH5.m, strEncodeToString);
                    }
                });
                com.thinkup.expressad.foundation.om.m.o().n(this.no + "_2");
                View viewM = com.thinkup.expressad.foundation.om.m.o().m(this.no + "_1");
                if (com.thinkup.expressad.foundation.om.m.o().m() && viewM != null) {
                    try {
                        layoutParams = (RelativeLayout.LayoutParams) viewM.getLayoutParams();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (layoutParams == null) {
                        layoutParams = new RelativeLayout.LayoutParams(com.thinkup.expressad.foundation.om.m.o, com.thinkup.expressad.foundation.om.m.m);
                    }
                    layoutParams.topMargin = oom.m(o0n.m().on(), 10.0f);
                    layoutParams.leftMargin = oom.m(o0n.m().on(), 10.0f);
                    viewM.setLayoutParams(layoutParams);
                    ViewGroup viewGroup = (ViewGroup) viewM.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(viewM);
                    }
                    this.mo.addView(viewM);
                }
                this.mo.setTag(this.m0o);
                linkedHashMapM.put(this.m0o, this.mo);
                Iterator<View> it = linkedHashMapM.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    View next = it.next();
                    if (next instanceof TUBTRootLayout) {
                        TUBTRootLayout tUBTRootLayout = (TUBTRootLayout) next;
                        this.mmo = tUBTRootLayout.getInstanceId();
                        this.m0.addView(tUBTRootLayout, new FrameLayout.LayoutParams(-1, -1));
                        break;
                    }
                }
                linkedHashMapM.remove(this.mmo);
                linkedHashMapM.put(this.mmo, this);
            }
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.o(this.no, this.o0n);
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.o(this.m0o, this.mmm);
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.o(this.mmo, this.mmm);
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.o(this.no + "_" + this.mmm, this.n0);
            List<o0> list3 = this.m0n;
            if (list3 == null || list3.size() <= 0) {
                return;
            }
            o(this.nn, this.m0n.get(0));
        } catch (Throwable th) {
            o("onCreate exception ".concat(String.valueOf(th)));
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        if (this.m0m) {
            return;
        }
        this.m0m = true;
        super.onDestroy();
        com.thinkup.expressad.video.bt.o.n.o();
        com.thinkup.expressad.video.bt.o.n.o0(this.no + "_" + this.mmm);
        try {
            WindVaneWebView windVaneWebView = this.mm;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.mm.clearWebView();
                this.mm.release();
            }
            if (this.mm0 != null) {
                this.mm0 = null;
            }
            if (this.moo != null) {
                this.moo = null;
            }
            if (this.on0 != null) {
                this.on0 = null;
            }
            List<o0> list = this.m0n;
            if (list != null && list.size() > 0) {
                for (o0 o0Var : this.m0n) {
                    if (o0Var != null && o0Var.mm0() != null) {
                        com.thinkup.expressad.videocommon.o.m(this.no + "_" + o0Var.noo() + "_" + o0Var.mm0().oo());
                    }
                }
                com.thinkup.expressad.video.dynview.m.o.o().m();
            }
            com.thinkup.expressad.video.bt.o.n.o().n(this.no, this.mmm);
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.om(this.m0o);
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.on(this.no);
            com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm).remove(this.m0o);
            com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm).remove(this.mmo);
            com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm).clear();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onPause() {
        o0 o0Var;
        com.thinkup.expressad.video.dynview.oo.o oVar;
        super.onPause();
        List<o0> list = this.m0n;
        if (list != null && list.size() > 0 && (o0Var = this.m0n.get(0)) != null && o0Var.mm() && (oVar = com.thinkup.expressad.video.dynview.m.o.o().o) != null) {
            oVar.m();
        }
        try {
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUBTVideoView) {
                    ((TUBTVideoView) view).onPause();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onResume() {
        o0 o0Var;
        com.thinkup.expressad.video.dynview.oo.o oVar;
        super.onResume();
        List<o0> list = this.m0n;
        if (list != null && list.size() > 0 && (o0Var = this.m0n.get(0)) != null && o0Var.mm() && (oVar = com.thinkup.expressad.video.dynview.m.o.o().o) != null) {
            oVar.o();
        }
        if (com.thinkup.expressad.foundation.om.m.n) {
            return;
        }
        try {
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUBTVideoView) {
                    ((TUBTVideoView) view).onResume(this.n0o);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onStop() {
        o0 o0Var;
        super.onStop();
        List<o0> list = this.m0n;
        if (list != null && list.size() > 0 && (o0Var = this.m0n.get(0)) != null && o0Var.mm()) {
            com.thinkup.expressad.video.dynview.m.o.o().m();
        }
        try {
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUBTVideoView) {
                    ((TUBTVideoView) view).onStop();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.m
    public void reactDeveloper(Object obj, String str) {
        int i;
        if (this.moo == null || TextUtils.isEmpty(str)) {
            AbstractJSContainer.o(obj, "listener is null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            int iOptInt2 = jSONObject.optInt("hit");
            String strOptString = jSONObject.optString("unitId", getUnitId());
            jSONObject.optString(com.thinkup.expressad.m.omm, getPlacementId());
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            o0 o0Var = this.m0n.get(0);
            boolean z = true;
            if (iOptInt == 1) {
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("expired");
                if (o0Var != null) {
                    if (zOptBoolean) {
                        o0Var.on(1);
                    } else {
                        o0Var.on(0);
                    }
                }
                this.mmn = isNativeKilledCallback(o0Var);
            }
            switch (iOptInt) {
                case 1:
                    this.moo.o();
                    break;
                case 2:
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("error");
                    String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("msg") : "";
                    if (TextUtils.isEmpty(strOptString2)) {
                        strOptString2 = jSONObjectOptJSONObject.optString("error");
                    }
                    if (!this.mmn && iOptInt2 != this.mn0) {
                        this.moo.o(strOptString2);
                        break;
                    }
                    break;
                case 3:
                    this.moo.m();
                    break;
                case 4:
                    this.moo.n();
                    break;
                case 5:
                    com.thinkup.expressad.video.bt.module.o.o oVar = this.moo;
                    o0 o0Var2 = this.o;
                    if (o0Var2 != null) {
                        o0Var = o0Var2;
                    }
                    oVar.o(o0Var);
                    break;
                case 6:
                    if (jSONObjectOptJSONObject.optInt("convert") != 1) {
                        z = false;
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("reward");
                    o0 o0VarM = o0.m(jSONObjectOptJSONObject.optJSONObject(MBInterstitialActivity.INTENT_CAMAPIGN));
                    com.thinkup.expressad.videocommon.n.n nVarO = com.thinkup.expressad.videocommon.n.n.o(jSONObjectOptJSONObject3);
                    if (nVarO == null) {
                        nVarO = this.o0o;
                    }
                    String strOptString3 = jSONObjectOptJSONObject.optString("extra");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        this.mnn = strOptString3;
                    }
                    if (!this.mmn && iOptInt2 != this.mn0) {
                        if (this.oo0 && ((i = this.oom) == com.thinkup.expressad.foundation.on.o.mn0m || i == com.thinkup.expressad.foundation.on.o.mn0n)) {
                            this.moo.o(this.mno, this.mnm);
                        }
                        if (!z) {
                            nVarO.o(0);
                        }
                        this.moo.o(z, nVarO);
                        if (!this.oo0 && z) {
                            if (o0VarM == null) {
                                com.thinkup.expressad.video.module.m.o.o(o0Var, nVarO, strOptString, this.o00, this.mnn);
                                break;
                            } else {
                                com.thinkup.expressad.video.module.m.o.o(o0VarM, nVarO, strOptString, this.o00, this.mnn);
                                break;
                            }
                        }
                    }
                    break;
            }
            o(obj);
        } catch (JSONException e) {
            AbstractJSContainer.o(obj, e.getMessage());
            e.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.m
    public void reportUrls(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                int iOptInt = jSONObject.optInt("type");
                String strOptString = jSONObject.optString("url");
                StringBuilder sb = new StringBuilder();
                sb.append(nm.mn());
                String strO = oom.o(strOptString, "&tun=", sb.toString());
                int iOptInt2 = jSONObject.optInt("report");
                boolean z = true;
                if (iOptInt2 == 0) {
                    Context contextOn = o0n.m().on();
                    List<o0> list = this.m0n;
                    o0 o0Var = list != null ? list.get(0) : null;
                    if (iOptInt == 0) {
                        z = false;
                    }
                    com.thinkup.expressad.m.o.o(contextOn, o0Var, "", strO, z);
                } else {
                    Context contextOn2 = o0n.m().on();
                    List<o0> list2 = this.m0n;
                    com.thinkup.expressad.m.o.o(contextOn2, list2 != null ? list2.get(0) : null, "", strO, false, iOptInt != 0, iOptInt2);
                }
            }
            com.thinkup.expressad.atsignalcommon.windvane.m0.o().o(obj, Base64.encodeToString("".getBytes(), 2));
        } catch (Throwable unused) {
        }
    }

    public void setBTContainerCallback(com.thinkup.expressad.video.bt.module.o.o oVar) {
        this.moo = oVar;
    }

    public void setCampaignDownLoadTasks(List<com.thinkup.expressad.videocommon.m.o> list) {
        this.mo0 = list;
    }

    public void setCampaigns(List<o0> list) {
        this.m0n = list;
    }

    public void setChoiceOneCallback(com.thinkup.expressad.video.dynview.om.o0 o0Var) {
        this.n00 = o0Var;
    }

    public void setDeveloperExtraData(String str) {
        this.mnn = str;
    }

    public void setJSFactory(com.thinkup.expressad.video.signal.factory.m mVar) {
        this.omm = mVar;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4, int i5) {
        TextView textView;
        FrameLayout.LayoutParams layoutParams;
        int i6 = i5;
        try {
            String strO = mo.o(i, i2, i3, i4, i5);
            WindVaneWebView windVaneWebView = this.mm;
            if (windVaneWebView != null && (windVaneWebView.getObject() instanceof mm) && !TextUtils.isEmpty(strO)) {
                ((mm) this.mm.getObject()).m(strO);
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.mm, "oncutoutfetched", Base64.encodeToString(strO.getBytes(), 0));
            }
            List<o0> list = this.m0n;
            if (list != null && list.size() > 0) {
                try {
                    if (this.m0n.get(0).mm() && (textView = this.ono) != null && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                        if (i2 > 0) {
                            layoutParams.leftMargin = i2;
                        }
                        if (i3 > 0) {
                            layoutParams.rightMargin = i3;
                        }
                        if (i4 > 0) {
                            layoutParams.topMargin = i4;
                        }
                        if (i6 > 0) {
                            layoutParams.bottomMargin = i6;
                        }
                        this.ono.setLayoutParams(layoutParams);
                        if (this.onm != null) {
                            try {
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.onm.getLayoutParams());
                                layoutParams2.leftMargin = layoutParams.rightMargin;
                                layoutParams2.topMargin = layoutParams.topMargin;
                                this.onm.setLayoutParams(layoutParams2);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.o(i, i2, i3, i4, i5);
            LinkedHashMap<String, View> linkedHashMapM = com.thinkup.expressad.video.bt.o.n.o().m(this.no, this.mmm);
            if (linkedHashMapM == null || linkedHashMapM.size() <= 0) {
                return;
            }
            for (View view : linkedHashMapM.values()) {
                if (view instanceof TUBTVideoView) {
                    ((TUBTVideoView) view).setNotchPadding(i2, i3, i4, i6);
                }
                if (view instanceof TUTempContainer) {
                    ((TUTempContainer) view).setNotchPadding(i, i2, i3, i4, i6);
                }
                if ((view instanceof WindVaneWebView) && !TextUtils.isEmpty(strO)) {
                    com.thinkup.expressad.atsignalcommon.windvane.m0.o().o(view, "oncutoutfetched", Base64.encodeToString(strO.getBytes(), 0));
                }
                i6 = i5;
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public void setShowRewardVideoListener(m0 m0Var) {
        this.mom = m0Var;
    }

    public void setSoundListener(com.thinkup.expressad.video.o.o oVar) {
        this.n0o = oVar;
    }

    private WindVaneWebView m(String str) {
        o.C0600o c0600oO = com.thinkup.expressad.videocommon.o.o(str);
        if (c0600oO == null) {
            return null;
        }
        this.m0o = c0600oO.m();
        c0600oO.o("");
        return c0600oO.o();
    }

    private boolean m0() {
        try {
            com.thinkup.expressad.videocommon.oo.o0 o0Var = this.nn;
            if (o0Var == null) {
                return false;
            }
            double dMom = o0Var.mom();
            if (dMom == 1.0d) {
                return false;
            }
            return new Random().nextDouble() > dMom;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static void mo() {
        ooo.m();
    }

    private com.thinkup.expressad.video.bt.module.o.m o0() {
        if (this.mm0 == null) {
            this.mm0 = new com.thinkup.expressad.video.bt.module.o.m() { // from class: com.thinkup.expressad.video.bt.module.TUBTContainer.3
                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void m(String str) throws JSONException {
                    if (TUBTContainer.this.mm != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("convert", true);
                            jSONObject2.put(com.thinkup.expressad.m.omm, ((AbstractJSContainer) TUBTContainer.this).nm);
                            jSONObject2.put("unitId", ((AbstractJSContainer) TUBTContainer.this).no);
                            jSONObject.put("data", jSONObject2);
                            String unused = TUBTContainer.oo;
                            jSONObject.toString();
                        } catch (JSONException e) {
                            String unused2 = TUBTContainer.oo;
                            e.getMessage();
                        }
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewPlayCompleted", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void n(String str) throws JSONException {
                    if (TUBTContainer.this.mm != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.thinkup.expressad.m.omm, ((AbstractJSContainer) TUBTContainer.this).nm);
                            jSONObject2.put("unitId", ((AbstractJSContainer) TUBTContainer.this).no);
                            jSONObject.put("data", jSONObject2);
                            String unused = TUBTContainer.oo;
                            jSONObject.toString();
                        } catch (JSONException e) {
                            String unused2 = TUBTContainer.oo;
                            e.getMessage();
                        }
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewEndcardShowSuccess", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void o() {
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void o(String str) throws JSONException {
                    if (TUBTContainer.this.mm != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.thinkup.expressad.m.omm, ((AbstractJSContainer) TUBTContainer.this).nm);
                            jSONObject2.put("unitId", ((AbstractJSContainer) TUBTContainer.this).no);
                            jSONObject.put("data", jSONObject2);
                            String unused = TUBTContainer.oo;
                            jSONObject.toString();
                        } catch (JSONException e) {
                            String unused2 = TUBTContainer.oo;
                            e.getMessage();
                        }
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewPlayStart", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void o(String str, boolean z, com.thinkup.expressad.videocommon.n.n nVar) throws JSONException {
                    if (TUBTContainer.this.mm != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            if (nVar != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("name", nVar.o());
                                jSONObject3.put("amount", nVar.m());
                                jSONObject2.put("reward", jSONObject3);
                            }
                            jSONObject2.put("isComplete", z);
                            jSONObject2.put("convert", z ? 1 : 2);
                            jSONObject.put("data", jSONObject2);
                            String unused = TUBTContainer.oo;
                            jSONObject.toString();
                        } catch (JSONException e) {
                            String unused2 = TUBTContainer.oo;
                            e.getMessage();
                        }
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewDismissed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void o(boolean z, int i) {
                    TUBTContainer.this.mno = z;
                    TUBTContainer.this.mnm = i;
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void o(String str, String str2) throws JSONException {
                    if (TUBTContainer.this.mm != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.thinkup.expressad.m.omm, ((AbstractJSContainer) TUBTContainer.this).nm);
                            jSONObject2.put("unitId", ((AbstractJSContainer) TUBTContainer.this).no);
                            jSONObject2.put("error", str2);
                            jSONObject.put("data", jSONObject2);
                            String unused = TUBTContainer.oo;
                            jSONObject.toString();
                        } catch (JSONException e) {
                            String unused2 = TUBTContainer.oo;
                            e.getMessage();
                        }
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewPlayFailed", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }

                @Override // com.thinkup.expressad.video.bt.module.o.m
                public final void o(String str, o0 o0Var) throws JSONException {
                    TUBTContainer tUBTContainer = TUBTContainer.this;
                    tUBTContainer.o = o0Var;
                    if (tUBTContainer.mm != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("id", str);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(com.thinkup.expressad.m.omm, ((AbstractJSContainer) TUBTContainer.this).nm);
                            jSONObject2.put("unitId", ((AbstractJSContainer) TUBTContainer.this).no);
                            jSONObject.put("data", jSONObject2);
                            String unused = TUBTContainer.oo;
                            jSONObject.toString();
                        } catch (JSONException e) {
                            String unused2 = TUBTContainer.oo;
                            e.getMessage();
                        }
                        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUBTContainer.this.mm, "onSubPlayTemplateViewClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                    }
                }
            };
        }
        return this.mm0;
    }

    private com.thinkup.expressad.videocommon.m.o o0(o0 o0Var) {
        List<com.thinkup.expressad.videocommon.m.o> list = this.mo0;
        if (list == null || o0Var == null) {
            return null;
        }
        for (com.thinkup.expressad.videocommon.m.o oVar : list) {
            if (oVar.nm().on00().equals(o0Var.on00())) {
                return oVar;
            }
        }
        return null;
    }

    private void o(Context context) {
        if (this.n00 == null) {
            o("ChoiceOneCallback is null");
            return;
        }
        HashMap map = new HashMap();
        map.put(com.thinkup.expressad.video.dynview.o.o.m00, this.n00);
        com.thinkup.expressad.video.dynview.m.o();
        com.thinkup.expressad.video.dynview.m.o(context, this.m0n, new AnonymousClass2(), map);
    }

    public TUBTContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.om = 0;
        this.on = 1;
        this.onn = false;
        this.m00 = true;
        this.m0m = false;
        this.mn0 = 1;
        init(context);
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public final void o(String str) {
        m0 m0Var = this.mom;
        if (m0Var != null) {
            m0Var.o(str);
        }
        super.o(str);
    }

    public final void o(o0 o0Var) {
        if (o0Var != null) {
            try {
                List<String> listO0 = o0Var.o0();
                if (listO0 == null || listO0.size() <= 0) {
                    return;
                }
                Iterator<String> it = listO0.iterator();
                while (it.hasNext()) {
                    com.thinkup.expressad.m.o.o(o0n.m().on(), o0Var, this.no, it.next(), true);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.module.TUBTContainer$2, reason: invalid class name */
    public class AnonymousClass2 implements com.thinkup.expressad.video.dynview.om.m0 {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.o oVar) {
            o0 o0Var;
            String str;
            if (TUBTContainer.this.m0 == null || oVar.o() == null) {
                TUBTContainer.this.o("nativeview is null");
                return;
            }
            TUBTContainer.this.m0.removeAllViews();
            TUBTContainer.this.m0.addView(oVar.o());
            TUBTContainer tUBTContainer = TUBTContainer.this;
            tUBTContainer.ono = (TextView) tUBTContainer.findViewById(tUBTContainer.findID("thinkup_choice_one_countdown_tv"));
            TUBTContainer tUBTContainer2 = TUBTContainer.this;
            tUBTContainer2.onm = (ImageView) tUBTContainer2.findViewById(tUBTContainer2.findID("thinkup_iv_link"));
            if (TUBTContainer.this.moo != null) {
                TUBTContainer.this.moo.o();
            }
            if (TUBTContainer.this.m0n == null || TUBTContainer.this.m0n.size() <= 0 || (o0Var = (o0) TUBTContainer.this.m0n.get(0)) == null) {
                return;
            }
            String strNnn = o0Var.nnn();
            com.thinkup.expressad.videocommon.oo.o0 o0VarO = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), ((AbstractJSContainer) TUBTContainer.this).no);
            int iMon = o0VarO != null ? o0VarO.mon() : 1;
            if (o0Var.nm() == 1) {
                str = strNnn + "&to=1&cbt=" + o0Var.oo00() + "&tmorl=" + iMon;
            } else {
                str = strNnn + "&to=0&cbt=" + o0Var.oo00() + "&tmorl=" + iMon;
            }
            com.thinkup.expressad.m.o.o(o0n.m().on(), o0Var, ((AbstractJSContainer) TUBTContainer.this).no, str, false, true, com.thinkup.expressad.m.m.o.mm);
            om.m0.put(o0Var.nnn(), Long.valueOf(System.currentTimeMillis()));
            TUBTContainer.this.o(o0Var);
        }

        @Override // com.thinkup.expressad.video.dynview.om.m0
        public final void o(com.thinkup.expressad.video.dynview.n.m mVar) {
            String str;
            if (mVar != null) {
                str = "errorCode:" + mVar.o() + "Msg:" + mVar.m();
            } else {
                str = "";
            }
            TUBTContainer.this.o("nativeview is null".concat(String.valueOf(str)));
        }
    }

    private boolean o(boolean z) {
        com.thinkup.expressad.videocommon.oo.o0 o0Var;
        try {
            o0Var = this.nn;
        } catch (Throwable unused) {
        }
        if (o0Var == null) {
            return false;
        }
        int iMoo = o0Var.moo();
        if (iMoo == 1) {
            return z;
        }
        if (iMoo == 2) {
            return z && m0();
        }
        if (iMoo != 3) {
            return false;
        }
        return m0();
    }

    private void o(int i, int i2, int i3, int i4) {
        TextView textView;
        FrameLayout.LayoutParams layoutParams;
        List<o0> list = this.m0n;
        if (list == null || list.size() <= 0) {
            return;
        }
        try {
            if (this.m0n.get(0).mm() && (textView = this.ono) != null && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                if (i > 0) {
                    layoutParams.leftMargin = i;
                }
                if (i3 > 0) {
                    layoutParams.rightMargin = i3;
                }
                if (i2 > 0) {
                    layoutParams.topMargin = i2;
                }
                if (i4 > 0) {
                    layoutParams.bottomMargin = i4;
                }
                this.ono.setLayoutParams(layoutParams);
                if (this.onm != null) {
                    try {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.onm.getLayoutParams());
                        layoutParams2.leftMargin = layoutParams.rightMargin;
                        layoutParams2.topMargin = layoutParams.topMargin;
                        this.onm.setLayoutParams(layoutParams2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
