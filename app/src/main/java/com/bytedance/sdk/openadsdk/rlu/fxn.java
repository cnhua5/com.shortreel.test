package com.bytedance.sdk.openadsdk.rlu;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.jq.bh;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.ud;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.widget.fxn.gff;
import com.bytedance.sdk.openadsdk.core.widget.fxn.rb;
import com.bytedance.sdk.openadsdk.hm.mvp;
import com.bytedance.sdk.openadsdk.sg.kg;
import com.bytedance.sdk.openadsdk.utils.ums;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn {
    private static volatile fxn fxn = null;
    private static int gff = 2;
    private static long hm = 3600000;
    private final Handler kg;
    private LinkedHashMap<Integer, SoftReference<bh>> rb;

    public fxn() {
        gff = com.bytedance.sdk.openadsdk.ums.fxn.fxn("pre_render_count", 2);
        long jFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("pre_render_duration", Constants.ONE_HOUR);
        hm = jFxn;
        if (gff <= 0) {
            gff = 2;
        }
        if (jFxn <= 0) {
            hm = 3600000L;
        }
        this.rb = new LinkedHashMap<>();
        this.kg = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.rlu.fxn.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                SoftReference softReference;
                int i = message.what;
                if (fxn.this.rb == null || (softReference = (SoftReference) fxn.this.rb.get(Integer.valueOf(i))) == null) {
                    return false;
                }
                bh bhVar = (bh) softReference.get();
                fxn.this.fxn(i, 2, new jz(), bhVar == null ? "" : bhVar.getTag());
                return false;
            }
        });
    }

    public static boolean gff(jz jzVar) {
        return dx.tw(jzVar) || dx.kg(jzVar) || dx.gff(jzVar);
    }

    public bh kg(jz jzVar) {
        if (jzVar == null || TextUtils.isEmpty(jzVar.rhk())) {
            return null;
        }
        String strRhk = jzVar.rhk();
        if (TextUtils.isEmpty(strRhk)) {
            return null;
        }
        int iHashCode = strRhk.hashCode();
        SoftReference<bh> softReference = this.rb.get(Integer.valueOf(iHashCode));
        if (softReference == null || softReference.get() == null) {
            return null;
        }
        bh bhVar = softReference.get();
        fxn(jzVar, bhVar.getTag(), Double.valueOf((System.currentTimeMillis() / 1000) - jzVar.rg()).floatValue(), "web_use_pre_render");
        fxn(iHashCode, 3, jzVar, bhVar.getTag());
        return bhVar;
    }

    public static fxn fxn() {
        if (fxn == null) {
            synchronized (fxn.class) {
                try {
                    if (fxn == null) {
                        fxn = new fxn();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return fxn;
    }

    public void fxn(final jz jzVar) {
        final String str;
        if (jzVar == null || !gff(jzVar)) {
            return;
        }
        ud udVarIwp = jzVar.iwp();
        if (udVarIwp == null) {
            udVarIwp = new ud();
        }
        jzVar.lte();
        if (jzVar.lte()) {
            String strRhk = jzVar.rhk();
            if (TextUtils.isEmpty(strRhk)) {
                return;
            }
            final int iHashCode = strRhk.hashCode();
            if (dx.kg(jzVar)) {
                str = "landingpage_split_screen";
            } else if (dx.hm(jzVar)) {
                str = "landingpage_direct";
            } else if (dx.gff(jzVar)) {
                str = "landingpage_split_ceiling";
            } else {
                str = "";
            }
            LinkedHashMap<Integer, SoftReference<bh>> linkedHashMap = this.rb;
            if (linkedHashMap == null || !linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                HashMap map = new HashMap();
                map.put(jzVar.wh(), jzVar);
                if (udVarIwp.kg() == 2) {
                    kg.fxn().fxn((Map<String, jz>) map, new kg.fxn() { // from class: com.bytedance.sdk.openadsdk.rlu.fxn.2
                        @Override // com.bytedance.sdk.openadsdk.sg.kg.fxn
                        public void fxn() {
                            fxn.this.fxn(iHashCode, jzVar, str, true);
                        }
                    }, true);
                    return;
                }
                if (udVarIwp.kg() == 1) {
                    kg.fxn().fxn((Map<String, jz>) map, (kg.fxn) null, true);
                    fxn(iHashCode, jzVar, str, true);
                } else if (udVarIwp.kg() == 0) {
                    fxn(iHashCode, jzVar, str, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final int i, final jz jzVar, final String str, final boolean z) {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rlu.fxn.3
            private rb fxn(@NonNull final bh bhVar, mvp mvpVar) {
                rb rbVar = new rb(rmu.fxn(), null, jzVar.gq(), mvpVar, true) { // from class: com.bytedance.sdk.openadsdk.rlu.fxn.3.3
                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public void onPageFinished(WebView webView, String str2) {
                        bh bhVar2 = bhVar;
                        if (bhVar2 != null) {
                            bhVar2.setPreFinish(true);
                        }
                        super.onPageFinished(webView, str2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        bh bhVar2 = bhVar;
                        if (bhVar2 != null) {
                            bhVar2.setPreStart(true);
                        }
                        super.onPageStarted(webView, str2, bitmap);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                        String strHm = rb.hm(str3);
                        boolean z2 = false;
                        boolean z3 = strHm != null && strHm.startsWith("image");
                        if (strHm != null && strHm.startsWith(TTVideoEngineInterface.FORMAT_TYPE_MP4)) {
                            z2 = true;
                        }
                        if (!z3 && !z2 && !bhVar.gff()) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            fxn.this.fxn(i, 4, jzVar, str);
                        }
                        super.onReceivedError(webView, i2, str2, str3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            fxn.this.fxn(i, 4, jzVar, str);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        try {
                            if (!z) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            bh bhVar2 = bhVar;
                            if (bhVar2 != null) {
                                bhVar2.fxn++;
                            }
                            WebResourceResponseModel webResourceResponseModelFxn = kg.fxn().fxn(kg.fxn().kg(), jzVar.wh(), str2);
                            if (webResourceResponseModelFxn != null && webResourceResponseModelFxn.getWebResourceResponse() != null) {
                                bh bhVar3 = bhVar;
                                if (bhVar3 != null) {
                                    bhVar3.kg++;
                                }
                                return webResourceResponseModelFxn.getWebResourceResponse();
                            }
                            if (bhVar != null && webResourceResponseModelFxn != null && webResourceResponseModelFxn.getMsg() == 2) {
                                bhVar.gff++;
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable unused) {
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.fxn.rb, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        return super.shouldOverrideUrlLoading(webView, str2);
                    }
                };
                rbVar.fxn(jzVar);
                rbVar.fxn(str);
                return rbVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00d2  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 385
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.rlu.fxn.AnonymousClass3.run():void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(int i, int i2, jz jzVar, String str) {
        LinkedHashMap<Integer, SoftReference<bh>> linkedHashMap = this.rb;
        if (linkedHashMap != null && linkedHashMap.containsKey(Integer.valueOf(i))) {
            this.rb.remove(Integer.valueOf(i));
        }
        Handler handler = this.kg;
        if (handler != null) {
            handler.removeMessages(i);
        }
        fxn(jzVar, str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(bh bhVar, String str) {
        if (bhVar == null) {
            return;
        }
        gff.fxn(rmu.fxn()).fxn(false).kg(false).fxn(bhVar.getWebView());
        bhVar.setMixedContentMode(0);
        ums.fxn(bhVar, str);
    }

    public static void fxn(jz jzVar, String str, final float f, String str2) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.rlu.fxn.4
            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject kg() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", f);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void fxn(jz jzVar, final String str, final int i) {
        com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, str, "web_delete_pre_render", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.rlu.fxn.5
            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", i);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }
}
