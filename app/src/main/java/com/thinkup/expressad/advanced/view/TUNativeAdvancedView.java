package com.thinkup.expressad.advanced.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.AdError;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.advanced.o0.n;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUNativeAdvancedView extends RelativeLayout {
    private static String m = "TUNativeAdvancedView";
    protected static final String o = "webviewshow";
    private n m0;
    private Context mm;
    private NativeAdvancedJSBridgeImpl mo;
    private TUNativeAdvancedWebview n;
    private View o0;
    private boolean om;
    private boolean on;
    private boolean oo;

    /* renamed from: com.thinkup.expressad.advanced.view.TUNativeAdvancedView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String unused = TUNativeAdvancedView.m;
                String string = "";
                try {
                    TUNativeAdvancedView.this.n.getLocationOnScreen(new int[2]);
                    String unused2 = TUNativeAdvancedView.m;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("startX", oom.o(o0n.m().on(), r2[0]));
                    jSONObject.put("startY", oom.o(o0n.m().on(), r2[1]));
                    string = jSONObject.toString();
                } catch (Throwable th) {
                    String unused3 = TUNativeAdvancedView.m;
                    th.getMessage();
                }
                String strEncodeToString = Base64.encodeToString(string.toString().getBytes(), 2);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) TUNativeAdvancedView.this.n, TUNativeAdvancedView.o, strEncodeToString);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public TUNativeAdvancedView(Context context) {
        this(context, null);
    }

    private void m() {
        TUNativeAdvancedWebview tUNativeAdvancedWebview = this.n;
        if (tUNativeAdvancedWebview != null && tUNativeAdvancedWebview.getParent() == null) {
            addView(this.n, new ViewGroup.LayoutParams(-1, -1));
        }
        int[] iArr = new int[2];
        this.n.getLocationInWindow(iArr);
        TUNativeAdvancedWebview tUNativeAdvancedWebview2 = this.n;
        transInfoForMraid(tUNativeAdvancedWebview2, iArr[0], iArr[1], tUNativeAdvancedWebview2.getWidth(), this.n.getHeight());
        TUNativeAdvancedWebview tUNativeAdvancedWebview3 = this.n;
        if (tUNativeAdvancedWebview3 != null) {
            tUNativeAdvancedWebview3.setObject(this.mo);
            this.n.post(new AnonymousClass1());
        }
        View view = this.o0;
        if (view != null) {
            if (view.getParent() != null) {
                bringChildToFront(this.o0);
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 28.0f), oom.m(getContext(), 16.0f));
            layoutParams.addRule(10);
            layoutParams.addRule(11);
            layoutParams.rightMargin = oom.m(getContext(), 2.0f);
            layoutParams.topMargin = oom.m(getContext(), 2.0f);
            addView(this.o0, layoutParams);
        }
    }

    private void n() {
        int[] iArr = new int[2];
        this.n.getLocationInWindow(iArr);
        TUNativeAdvancedWebview tUNativeAdvancedWebview = this.n;
        transInfoForMraid(tUNativeAdvancedWebview, iArr[0], iArr[1], tUNativeAdvancedWebview.getWidth(), this.n.getHeight());
        TUNativeAdvancedWebview tUNativeAdvancedWebview2 = this.n;
        if (tUNativeAdvancedWebview2 != null) {
            tUNativeAdvancedWebview2.setObject(this.mo);
            this.n.post(new AnonymousClass1());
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
            map.put(com.thinkup.core.express.m.o.o, com.thinkup.core.express.m.o.mn);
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
        View view = this.o0;
        if (view != null) {
            if (i == 2) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    public void clearResState() {
        this.on = false;
        this.om = false;
        this.oo = false;
    }

    public void clearResStateAndRemoveClose() {
        clearResState();
        View view = this.o0;
        if (view == null || view.getParent() == null) {
            return;
        }
        removeView(this.o0);
    }

    public void destroy() {
        removeAllViews();
        TUNativeAdvancedWebview tUNativeAdvancedWebview = this.n;
        if (tUNativeAdvancedWebview != null && !tUNativeAdvancedWebview.isDestroyed()) {
            this.n.release();
            NativeAdvancedJsUtils.sendEventToH5(this.n, "onSystemDestory", "");
        }
        if (this.mm != null) {
            this.mm = null;
        }
    }

    public NativeAdvancedJSBridgeImpl getAdvancedNativeJSBridgeImpl() {
        return this.mo;
    }

    public TUNativeAdvancedWebview getAdvancedNativeWebview() {
        return this.n;
    }

    public View getCloseView() {
        return this.o0;
    }

    public boolean isEndCardReady() {
        return this.on;
    }

    public boolean isH5Ready() {
        return this.oo;
    }

    public boolean isVideoReady() {
        return this.om;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void resetLoadState() {
        this.on = false;
        this.om = false;
        this.oo = false;
    }

    public void setAdvancedNativeJSBridgeImpl(NativeAdvancedJSBridgeImpl nativeAdvancedJSBridgeImpl) {
        this.mo = nativeAdvancedJSBridgeImpl;
        TUNativeAdvancedWebview tUNativeAdvancedWebview = this.n;
        if (tUNativeAdvancedWebview != null) {
            tUNativeAdvancedWebview.setObject(nativeAdvancedJSBridgeImpl);
        }
    }

    public void setAdvancedNativeWebview(TUNativeAdvancedWebview tUNativeAdvancedWebview) {
        this.n = tUNativeAdvancedWebview;
        NativeAdvancedJSBridgeImpl nativeAdvancedJSBridgeImpl = this.mo;
        if (nativeAdvancedJSBridgeImpl != null) {
            tUNativeAdvancedWebview.setObject(nativeAdvancedJSBridgeImpl);
        }
    }

    public void setCloseView(View view) {
        this.o0 = view;
        if (view != null) {
            view.setContentDescription("closeButton");
        }
    }

    public void setEndCardReady(boolean z) {
        this.on = z;
    }

    public void setH5Ready(boolean z) {
        this.oo = z;
    }

    public void setVideoReady(boolean z) {
        this.om = z;
    }

    public void show() {
        TUNativeAdvancedWebview tUNativeAdvancedWebview = this.n;
        if (tUNativeAdvancedWebview != null && tUNativeAdvancedWebview.getParent() == null) {
            addView(this.n, new ViewGroup.LayoutParams(-1, -1));
        }
        int[] iArr = new int[2];
        this.n.getLocationInWindow(iArr);
        TUNativeAdvancedWebview tUNativeAdvancedWebview2 = this.n;
        transInfoForMraid(tUNativeAdvancedWebview2, iArr[0], iArr[1], tUNativeAdvancedWebview2.getWidth(), this.n.getHeight());
        TUNativeAdvancedWebview tUNativeAdvancedWebview3 = this.n;
        if (tUNativeAdvancedWebview3 != null) {
            tUNativeAdvancedWebview3.setObject(this.mo);
            this.n.post(new AnonymousClass1());
        }
        View view = this.o0;
        if (view != null) {
            if (view.getParent() == null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(oom.m(getContext(), 28.0f), oom.m(getContext(), 16.0f));
                layoutParams.addRule(10);
                layoutParams.addRule(11);
                layoutParams.rightMargin = oom.m(getContext(), 2.0f);
                layoutParams.topMargin = oom.m(getContext(), 2.0f);
                addView(this.o0, layoutParams);
            } else {
                bringChildToFront(this.o0);
            }
        }
        clearResState();
    }

    public TUNativeAdvancedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TUNativeAdvancedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mm = context;
    }
}
