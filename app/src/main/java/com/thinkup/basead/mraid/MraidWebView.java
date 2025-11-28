package com.thinkup.basead.mraid;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.google.android.gms.ads.AdError;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.express.m.n;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class MraidWebView extends MraidBaseWebView {
    public static String TAG = "MraidWebView";
    oo o0;
    com.thinkup.core.express.m.n om;
    boolean on;
    boolean oo;

    /* renamed from: com.thinkup.basead.mraid.MraidWebView$1 */
    public class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public AnonymousClass1() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            try {
                MraidWebView mraidWebView = MraidWebView.this;
                if (!mraidWebView.oo) {
                    mraidWebView.getViewTreeObserver().removeOnPreDrawListener(this);
                    MraidWebView mraidWebView2 = MraidWebView.this;
                    mraidWebView2.oo = true;
                    int[] iArr = new int[2];
                    mraidWebView2.getLocationInWindow(iArr);
                    MraidWebView mraidWebView3 = MraidWebView.this;
                    float f = iArr[0];
                    float f2 = iArr[1];
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("startX", f);
                        jSONObject.put("startY", f2);
                        jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, o0o.m0(o0n.m().on()));
                        String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
                        om.o();
                        com.thinkup.core.express.o0.o.o((WebView) mraidWebView3, "webviewshow", strEncodeToString);
                    } catch (Throwable unused) {
                    }
                    MraidWebView mraidWebView4 = MraidWebView.this;
                    int i = iArr[0];
                    int i2 = iArr[1];
                    int width = mraidWebView4.getWidth();
                    int height = MraidWebView.this.getHeight();
                    try {
                        int i3 = o0n.m().on().getResources().getConfiguration().orientation;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("orientation", i3 == 2 ? "landscape" : i3 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
                        jSONObject2.put("locked", "true");
                        float fOo = o0o.oo(o0n.m().on());
                        float fOm = o0o.om(o0n.m().on());
                        HashMap mapOn = o0o.on(o0n.m().on());
                        int iIntValue = ((Integer) mapOn.get("width")).intValue();
                        int iIntValue2 = ((Integer) mapOn.get("height")).intValue();
                        HashMap map = new HashMap();
                        map.put(com.thinkup.core.express.m.o.o, com.thinkup.core.express.m.o.mn);
                        map.put("state", "default");
                        map.put(com.thinkup.core.express.m.o.n, "true");
                        map.put(com.thinkup.core.express.m.o.o0, jSONObject2);
                        com.thinkup.core.express.m.o.o();
                        float f3 = i;
                        float f4 = i2;
                        float f5 = width;
                        float f6 = height;
                        com.thinkup.core.express.m.o.o(mraidWebView4, f3, f4, f5, f6);
                        com.thinkup.core.express.m.o.o();
                        com.thinkup.core.express.m.o.m(mraidWebView4, f3, f4, f5, f6);
                        com.thinkup.core.express.m.o.o();
                        com.thinkup.core.express.m.o.m(mraidWebView4, fOo, fOm);
                        com.thinkup.core.express.m.o.o();
                        com.thinkup.core.express.m.o.n(mraidWebView4, iIntValue, iIntValue2);
                        com.thinkup.core.express.m.o.o();
                        com.thinkup.core.express.m.o.o(mraidWebView4, map);
                        com.thinkup.core.express.m.o.o();
                        com.thinkup.core.express.m.o.o(mraidWebView4);
                    } catch (Throwable unused2) {
                    }
                    MraidWebView.o(MraidWebView.this);
                    MraidWebView mraidWebView5 = MraidWebView.this;
                    if (mraidWebView5.on) {
                        MraidWebView.m(mraidWebView5);
                    }
                    oo ooVar = MraidWebView.this.o0;
                    if (ooVar != null) {
                        ooVar.o();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return false;
        }
    }

    /* renamed from: com.thinkup.basead.mraid.MraidWebView$2 */
    public class AnonymousClass2 implements n.m {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.core.express.m.n.m
        public final void o(double d) {
            String str = MraidWebView.TAG;
            try {
                com.thinkup.core.express.m.o.o();
                com.thinkup.core.express.m.o.o(MraidWebView.this, d);
            } catch (Exception e) {
                String str2 = MraidWebView.TAG;
                e.getMessage();
            }
        }
    }

    public MraidWebView(Context context) {
        super(context);
        this.oo = false;
    }

    private void m() {
        Object object = getObject();
        com.thinkup.core.express.web.m baseWebViewClient = getBaseWebViewClient();
        if (object instanceof o0) {
            Context context = getContext();
            if (context instanceof Activity) {
                ((o0) object).m = new WeakReference<>((Activity) context);
            }
            ((o0) object).o(this.o0);
        }
        if (baseWebViewClient instanceof mn) {
            ((mn) baseWebViewClient).n = this.o0;
        }
    }

    private void n() {
        com.thinkup.core.express.m.n nVar = new com.thinkup.core.express.m.n(getContext());
        this.om = nVar;
        nVar.n();
        this.om.o();
        this.om.o(new AnonymousClass2());
    }

    public static /* synthetic */ void o(MraidWebView mraidWebView) {
        Object object = mraidWebView.getObject();
        com.thinkup.core.express.web.m baseWebViewClient = mraidWebView.getBaseWebViewClient();
        if (object instanceof o0) {
            Context context = mraidWebView.getContext();
            if (context instanceof Activity) {
                ((o0) object).m = new WeakReference<>((Activity) context);
            }
            ((o0) object).o(mraidWebView.o0);
        }
        if (baseWebViewClient instanceof mn) {
            ((mn) baseWebViewClient).n = mraidWebView.o0;
        }
    }

    public void prepare(Context context, oo ooVar) {
        this.o0 = ooVar;
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.thinkup.basead.mraid.MraidWebView.1
            public AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                try {
                    MraidWebView mraidWebView = MraidWebView.this;
                    if (!mraidWebView.oo) {
                        mraidWebView.getViewTreeObserver().removeOnPreDrawListener(this);
                        MraidWebView mraidWebView2 = MraidWebView.this;
                        mraidWebView2.oo = true;
                        int[] iArr = new int[2];
                        mraidWebView2.getLocationInWindow(iArr);
                        MraidWebView mraidWebView3 = MraidWebView.this;
                        float f = iArr[0];
                        float f2 = iArr[1];
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("startX", f);
                            jSONObject.put("startY", f2);
                            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, o0o.m0(o0n.m().on()));
                            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
                            om.o();
                            com.thinkup.core.express.o0.o.o((WebView) mraidWebView3, "webviewshow", strEncodeToString);
                        } catch (Throwable unused) {
                        }
                        MraidWebView mraidWebView4 = MraidWebView.this;
                        int i = iArr[0];
                        int i2 = iArr[1];
                        int width = mraidWebView4.getWidth();
                        int height = MraidWebView.this.getHeight();
                        try {
                            int i3 = o0n.m().on().getResources().getConfiguration().orientation;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("orientation", i3 == 2 ? "landscape" : i3 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN);
                            jSONObject2.put("locked", "true");
                            float fOo = o0o.oo(o0n.m().on());
                            float fOm = o0o.om(o0n.m().on());
                            HashMap mapOn = o0o.on(o0n.m().on());
                            int iIntValue = ((Integer) mapOn.get("width")).intValue();
                            int iIntValue2 = ((Integer) mapOn.get("height")).intValue();
                            HashMap map = new HashMap();
                            map.put(com.thinkup.core.express.m.o.o, com.thinkup.core.express.m.o.mn);
                            map.put("state", "default");
                            map.put(com.thinkup.core.express.m.o.n, "true");
                            map.put(com.thinkup.core.express.m.o.o0, jSONObject2);
                            com.thinkup.core.express.m.o.o();
                            float f3 = i;
                            float f4 = i2;
                            float f5 = width;
                            float f6 = height;
                            com.thinkup.core.express.m.o.o(mraidWebView4, f3, f4, f5, f6);
                            com.thinkup.core.express.m.o.o();
                            com.thinkup.core.express.m.o.m(mraidWebView4, f3, f4, f5, f6);
                            com.thinkup.core.express.m.o.o();
                            com.thinkup.core.express.m.o.m(mraidWebView4, fOo, fOm);
                            com.thinkup.core.express.m.o.o();
                            com.thinkup.core.express.m.o.n(mraidWebView4, iIntValue, iIntValue2);
                            com.thinkup.core.express.m.o.o();
                            com.thinkup.core.express.m.o.o(mraidWebView4, map);
                            com.thinkup.core.express.m.o.o();
                            com.thinkup.core.express.m.o.o(mraidWebView4);
                        } catch (Throwable unused2) {
                        }
                        MraidWebView.o(MraidWebView.this);
                        MraidWebView mraidWebView5 = MraidWebView.this;
                        if (mraidWebView5.on) {
                            MraidWebView.m(mraidWebView5);
                        }
                        oo ooVar2 = MraidWebView.this.o0;
                        if (ooVar2 != null) {
                            ooVar2.o();
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return false;
            }
        });
    }

    @Override // com.thinkup.basead.mraid.MraidBaseWebView, com.thinkup.core.express.web.BaseWebView
    public void release() {
        super.release();
        setWebViewListener(null);
        com.thinkup.core.express.m.n nVar = this.om;
        if (nVar != null) {
            nVar.o0();
        }
    }

    public void setNeedRegisterVolumeChangeReceiver(boolean z) {
        this.on = z;
    }

    public MraidWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.oo = false;
    }

    public MraidWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.oo = false;
    }

    public static /* synthetic */ void m(MraidWebView mraidWebView) {
        com.thinkup.core.express.m.n nVar = new com.thinkup.core.express.m.n(mraidWebView.getContext());
        mraidWebView.om = nVar;
        nVar.n();
        mraidWebView.om.o();
        mraidWebView.om.o(mraidWebView.new AnonymousClass2());
    }
}
