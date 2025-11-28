package com.thinkup.expressad.splash.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.mo;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.splash.js.SplashJSBridgeImpl;
import com.thinkup.expressad.splash.js.SplashJsUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUSplashView extends RelativeLayout {
    protected static final String m = "updateCountdown";
    private static String n = "TUSplashView";
    protected static final String o = "webviewshow";
    private View m0;
    private int mm;
    private boolean mn;
    private View mo;
    private boolean n0;
    private boolean nm;
    private View nn;
    private ViewGroup no;
    private int o0;
    private boolean o00;
    private RelativeLayout.LayoutParams o0m;
    private SplashJSBridgeImpl o0n;
    private boolean o0o;
    private m om;
    private ViewGroup on;
    private TUSplashWebview oo;
    private boolean oo0;

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String unused = TUSplashView.n;
                String string = "";
                try {
                    TUSplashView.this.oo.getLocationOnScreen(new int[2]);
                    String unused2 = TUSplashView.n;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("startX", oom.o(o0n.m().on(), r4[0]));
                    jSONObject.put("startY", oom.o(o0n.m().on(), r4[1]));
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    String unused3 = TUSplashView.n;
                    th.getMessage();
                }
                int[] iArr = new int[2];
                TUSplashView.this.oo.getLocationInWindow(iArr);
                TUSplashView.transInfoForMraid(TUSplashView.this.oo, iArr[0], iArr[1], TUSplashView.this.oo.getWidth(), TUSplashView.this.oo.getHeight());
                String strEncodeToString = Base64.encodeToString(string.toString().getBytes(), 2);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) TUSplashView.this.oo, TUSplashView.o, strEncodeToString);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashView$2 */
    public class AnonymousClass2 implements View.OnTouchListener {
        final /* synthetic */ boolean o;

        public AnonymousClass2(boolean z) {
            z = z;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return !z;
        }
    }

    /* renamed from: com.thinkup.expressad.splash.view.TUSplashView$3 */
    public class AnonymousClass3 implements View.OnTouchListener {
        final /* synthetic */ boolean o;

        public AnonymousClass3(boolean z) {
            z = z;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return !z;
        }
    }

    public TUSplashView(Context context) {
        this(context, null);
    }

    private void m() {
        setBackgroundColor(0);
        this.o0 = getResources().getConfiguration().orientation;
        this.oo0 = false;
    }

    private void n() {
        View view;
        View view2;
        View view3;
        if (this.mo != null) {
            if (this.on == null) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                this.on = relativeLayout;
                relativeLayout.setId(2147482647);
            }
            if (this.o0 == 2) {
                this.mm = oom.om(getContext());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(0, this.on.getId());
                if (!this.o00 || (view2 = this.nn) == null) {
                    TUSplashWebview tUSplashWebview = this.oo;
                    if (tUSplashWebview != null && tUSplashWebview.getParent() == null) {
                        addView(this.oo, layoutParams);
                    }
                    o0();
                } else {
                    if (view2.getParent() != null) {
                        mon.o(this.nn);
                    }
                    addView(this.nn, layoutParams);
                }
                ViewGroup viewGroup = this.on;
                if (viewGroup != null && viewGroup.getParent() == null) {
                    int i = this.o0m.width;
                    mon.o(this.mo);
                    int i2 = this.mm;
                    if (i > i2 / 4) {
                        i = i2 / 4;
                    }
                    this.on.addView(this.mo, i, -1);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, -1);
                    layoutParams2.addRule(11);
                    layoutParams2.addRule(13);
                    addView(this.on, layoutParams2);
                }
            } else {
                this.mm = oom.oo(getContext());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(2, this.on.getId());
                if (!this.o00 || (view = this.nn) == null) {
                    TUSplashWebview tUSplashWebview2 = this.oo;
                    if (tUSplashWebview2 != null && tUSplashWebview2.getParent() == null) {
                        addView(this.oo, layoutParams3);
                    }
                    o0();
                } else {
                    if (view.getParent() != null) {
                        mon.o(this.nn);
                    }
                    addView(this.nn, layoutParams3);
                }
                ViewGroup viewGroup2 = this.on;
                if (viewGroup2 != null && viewGroup2.getParent() == null) {
                    int i3 = this.o0m.height;
                    int i4 = this.mm;
                    if (i3 > i4 / 4) {
                        i3 = i4 / 4;
                    }
                    mon.o(this.mo);
                    this.on.addView(this.mo, -1, i3);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, i3);
                    layoutParams4.addRule(12);
                    addView(this.on, layoutParams4);
                }
            }
        } else if (!this.o00 || (view3 = this.nn) == null) {
            TUSplashWebview tUSplashWebview3 = this.oo;
            if (tUSplashWebview3 != null && tUSplashWebview3.getParent() == null) {
                addView(this.oo, new ViewGroup.LayoutParams(-1, -1));
            }
            o0();
        } else {
            if (view3.getParent() != null) {
                mon.o(this.nn);
            }
            addView(this.nn, new ViewGroup.LayoutParams(-1, -1));
        }
        View view4 = this.m0;
        if (view4 != null) {
            if (view4.getParent() != null) {
                bringChildToFront(this.m0);
                return;
            }
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(oom.m(getContext(), 100.0f), oom.m(getContext(), 30.0f));
            layoutParams5.addRule(10);
            layoutParams5.addRule(11);
            layoutParams5.rightMargin = oom.m(getContext(), 10.0f);
            layoutParams5.topMargin = oom.m(getContext(), 10.0f);
            addView(this.m0, layoutParams5);
        }
    }

    private void o0() {
        TUSplashWebview tUSplashWebview = this.oo;
        if (tUSplashWebview != null) {
            tUSplashWebview.setObject(this.o0n);
            this.oo.post(new Runnable() { // from class: com.thinkup.expressad.splash.view.TUSplashView.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        String unused = TUSplashView.n;
                        String string = "";
                        try {
                            TUSplashView.this.oo.getLocationOnScreen(new int[2]);
                            String unused2 = TUSplashView.n;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", oom.o(o0n.m().on(), r4[0]));
                            jSONObject.put("startY", oom.o(o0n.m().on(), r4[1]));
                            string = jSONObject.toString();
                        } catch (Throwable th) {
                            String unused3 = TUSplashView.n;
                            th.getMessage();
                        }
                        int[] iArr = new int[2];
                        TUSplashView.this.oo.getLocationInWindow(iArr);
                        TUSplashView.transInfoForMraid(TUSplashView.this.oo, iArr[0], iArr[1], TUSplashView.this.oo.getWidth(), TUSplashView.this.oo.getHeight());
                        String strEncodeToString = Base64.encodeToString(string.toString().getBytes(), 2);
                        m0.o();
                        com.thinkup.core.express.o0.o.o((WebView) TUSplashView.this.oo, TUSplashView.o, strEncodeToString);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    public static void transInfoForMraid(WebView webView, int i, int i2, int i3, int i4) {
        try {
            int i5 = o0n.m().on().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("orientation", i5 == 2 ? "landscape" : i5 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
            jSONObject.put("locked", "true");
            float fOm = nm.om(o0n.m().on());
            float fOn = nm.on(o0n.m().on());
            HashMap mapM0 = nm.m0(o0n.m().on());
            int iIntValue = ((Integer) mapM0.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM0.get("height")).intValue();
            HashMap map = new HashMap();
            map.put(com.thinkup.core.express.m.o.o, "Interstitial");
            map.put("state", "default");
            map.put(com.thinkup.core.express.m.o.n, "true");
            map.put(com.thinkup.core.express.m.o.o0, jSONObject);
            com.thinkup.core.express.m.o.o();
            float f = i;
            float f2 = i2;
            float f3 = i3;
            float f4 = i4;
            com.thinkup.core.express.m.o.o(webView, f, f2, f3, f4);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(webView, f, f2, f3, f4);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(webView, fOm, fOn);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(webView, iIntValue, iIntValue2);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(webView, map);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(webView);
        } catch (Throwable unused) {
        }
    }

    public void changeCloseBtnState(int i) {
        View view = this.m0;
        if (view != null) {
            if (i == 2) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public void checkSkipViewLocation() {
        if (this.oo0) {
            return;
        }
        try {
            View view = this.m0;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    int i = ((RelativeLayout.LayoutParams) layoutParams).topMargin;
                    int iM = o0o.m(getContext()) + i;
                    if (i > 0) {
                        this.oo0 = true;
                    }
                    int[] iArr = new int[2];
                    this.m0.getLocationOnScreen(iArr);
                    int i2 = iArr[1];
                    if (i2 < iM) {
                        ((RelativeLayout.LayoutParams) layoutParams).topMargin = i + (iM - i2);
                        this.m0.setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void clearResState() {
        this.nm = false;
        this.n0 = false;
        this.mn = false;
    }

    public void destroy() {
        TUSplashWebview tUSplashWebview = this.oo;
        if (tUSplashWebview == null || tUSplashWebview.isDestroyed()) {
            return;
        }
        this.oo.finishAdSession();
        SplashJsUtils.sendEventToH5(this.oo, "onSystemDestory", "");
        this.oo.release();
        this.oo = null;
    }

    public View getCloseView() {
        return this.m0;
    }

    public ViewGroup getDevContainer() {
        return this.no;
    }

    public View getIconVg() {
        return this.mo;
    }

    public SplashJSBridgeImpl getSplashJSBridgeImpl() {
        return this.o0n;
    }

    public TUSplashWebview getSplashWebview() {
        return this.oo;
    }

    public boolean isAttach() {
        return this.o0o;
    }

    public boolean isDynamicView() {
        return this.o00;
    }

    public boolean isH5Ready() {
        return this.mn;
    }

    public boolean isImageReady() {
        return this.nm;
    }

    public boolean isVideoReady() {
        return this.n0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0o = true;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        checkSkipViewLocation();
    }

    public void onPause() {
        View view = this.nn;
        if (view == null || !(view instanceof TUSplashNativeView)) {
            return;
        }
        ((TUSplashNativeView) view).setIsPause(true);
    }

    public void onResume() {
        View view = this.nn;
        if (view == null || !(view instanceof TUSplashNativeView)) {
            return;
        }
        ((TUSplashNativeView) view).setIsPause(false);
    }

    public void resetLoadState() {
        this.n0 = false;
        this.mn = false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setAllowClickSplash(boolean z) {
        TUSplashWebview tUSplashWebview = this.oo;
        if (tUSplashWebview != null) {
            tUSplashWebview.setOnTouchListener(new View.OnTouchListener() { // from class: com.thinkup.expressad.splash.view.TUSplashView.2
                final /* synthetic */ boolean o;

                public AnonymousClass2(boolean z2) {
                    z = z2;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return !z;
                }
            });
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.thinkup.expressad.splash.view.TUSplashView.3
            final /* synthetic */ boolean o;

            public AnonymousClass3(boolean z2) {
                z = z2;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return !z;
            }
        });
    }

    public void setCloseView(View view) {
        this.m0 = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public void setDevContainer(ViewGroup viewGroup) {
        this.no = viewGroup;
    }

    public void setDynamicView(boolean z) {
        this.o00 = z;
    }

    public void setH5Ready(boolean z) {
        this.mn = z;
    }

    public void setIconVg(View view, RelativeLayout.LayoutParams layoutParams) {
        this.mo = view;
        this.o0m = layoutParams;
    }

    public void setImageReady(boolean z) {
        this.nm = z;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4) throws JSONException {
        View view = this.nn;
        if (view != null && (view instanceof TUSplashNativeView)) {
            ((TUSplashNativeView) view).setNotchPadding(i, i2, i3, i4);
        }
        if (this.oo != null) {
            String strO = mo.o(-999, i, i2, i3, i4);
            m0.o();
            com.thinkup.core.express.o0.o.o((WebView) this.oo, "oncutoutfetched", Base64.encodeToString(strO.getBytes(), 0));
        }
    }

    public void setSplashJSBridgeImpl(SplashJSBridgeImpl splashJSBridgeImpl) {
        this.o0n = splashJSBridgeImpl;
        TUSplashWebview tUSplashWebview = this.oo;
        if (tUSplashWebview != null) {
            tUSplashWebview.setObject(splashJSBridgeImpl);
        }
    }

    public void setSplashNativeView(View view) {
        if (view != null) {
            this.nn = view;
        }
    }

    public void setSplashWebview() {
        if (this.oo == null) {
            try {
                TUSplashWebview tUSplashWebview = new TUSplashWebview(getContext());
                this.oo = tUSplashWebview;
                SplashJSBridgeImpl splashJSBridgeImpl = this.o0n;
                if (splashJSBridgeImpl != null) {
                    tUSplashWebview.setObject(splashJSBridgeImpl);
                }
                m mVar = this.om;
                if (mVar != null) {
                    this.oo.setWebViewClient(mVar);
                    return;
                }
                m mVar2 = new m();
                this.om = mVar2;
                this.oo.setWebViewClient(mVar2);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public void setVideoReady(boolean z) {
        this.n0 = z;
    }

    public void show() {
        View view;
        View view2;
        View view3;
        ViewGroup viewGroup;
        com.thinkup.expressad.splash.o0.o splashBridgeListener;
        if (this.o0n != null && (viewGroup = this.no) != null && (viewGroup.getContext() instanceof Activity)) {
            this.o0n.updateContext(this.no.getContext());
            m mVar = this.om;
            if (mVar != null && (splashBridgeListener = this.o0n.getSplashBridgeListener()) != null) {
                mVar.o = splashBridgeListener;
            }
        }
        if (this.mo != null) {
            if (this.on == null) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                this.on = relativeLayout;
                relativeLayout.setId(2147482647);
            }
            if (this.o0 == 2) {
                this.mm = oom.om(getContext());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(0, this.on.getId());
                if (!this.o00 || (view2 = this.nn) == null) {
                    TUSplashWebview tUSplashWebview = this.oo;
                    if (tUSplashWebview != null && tUSplashWebview.getParent() == null) {
                        addView(this.oo, layoutParams);
                    }
                    o0();
                } else {
                    if (view2.getParent() != null) {
                        mon.o(this.nn);
                    }
                    addView(this.nn, layoutParams);
                }
                ViewGroup viewGroup2 = this.on;
                if (viewGroup2 != null && viewGroup2.getParent() == null) {
                    int i = this.o0m.width;
                    mon.o(this.mo);
                    int i2 = this.mm;
                    if (i > i2 / 4) {
                        i = i2 / 4;
                    }
                    this.on.addView(this.mo, i, -1);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, -1);
                    layoutParams2.addRule(11);
                    layoutParams2.addRule(13);
                    addView(this.on, layoutParams2);
                }
            } else {
                this.mm = oom.oo(getContext());
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(2, this.on.getId());
                if (!this.o00 || (view = this.nn) == null) {
                    TUSplashWebview tUSplashWebview2 = this.oo;
                    if (tUSplashWebview2 != null && tUSplashWebview2.getParent() == null) {
                        addView(this.oo, layoutParams3);
                    }
                    o0();
                } else {
                    if (view.getParent() != null) {
                        mon.o(this.nn);
                    }
                    addView(this.nn, layoutParams3);
                }
                ViewGroup viewGroup3 = this.on;
                if (viewGroup3 != null && viewGroup3.getParent() == null) {
                    int i3 = this.o0m.height;
                    int i4 = this.mm;
                    if (i3 > i4 / 4) {
                        i3 = i4 / 4;
                    }
                    mon.o(this.mo);
                    this.on.addView(this.mo, -1, i3);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, i3);
                    layoutParams4.addRule(12);
                    addView(this.on, layoutParams4);
                }
            }
        } else if (!this.o00 || (view3 = this.nn) == null) {
            TUSplashWebview tUSplashWebview3 = this.oo;
            if (tUSplashWebview3 != null && tUSplashWebview3.getParent() == null) {
                addView(this.oo, new ViewGroup.LayoutParams(-1, -1));
            }
            o0();
        } else {
            if (view3.getParent() != null) {
                mon.o(this.nn);
            }
            addView(this.nn, new ViewGroup.LayoutParams(-1, -1));
        }
        View view4 = this.m0;
        if (view4 != null) {
            if (view4.getParent() == null) {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(oom.m(getContext(), 100.0f), oom.m(getContext(), 30.0f));
                layoutParams5.addRule(10);
                layoutParams5.addRule(11);
                layoutParams5.rightMargin = oom.m(getContext(), 10.0f);
                layoutParams5.topMargin = oom.m(getContext(), 10.0f);
                addView(this.m0, layoutParams5);
            } else {
                bringChildToFront(this.m0);
            }
        }
        clearResState();
    }

    public void updateCountdown(int i) throws JSONException {
        View view;
        if (this.oo != null && !this.o00) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.thinkup.expressad.om.o.m.non0, i);
                String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.oo, m, strEncodeToString);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (this.o00 && (view = this.nn) != null && (view instanceof TUSplashNativeView)) {
            ((TUSplashNativeView) view).updateCountDown(i);
        }
    }

    public TUSplashView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TUSplashView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.oo0 = false;
        m();
    }
}
