package com.thinkup.expressad.video.signal.o;

import android.util.Base64;
import android.webkit.WebView;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.video.module.TUVideoView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n0 extends oo {
    private static final String nm = "onVideoStatusNotify";
    private static final String nn = "onJSClick";
    private static final String o00 = "onVideoProgressNotify";
    private static final String o0m = "showDataInfo";
    private static final String o0n = "portrait";
    private static final String o0o = "webviewshow";
    private static final String oo0 = "landscape";
    private WebView ooo;

    public n0(WebView webView) {
        this.ooo = webView;
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o() {
        super.o();
        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
        com.thinkup.core.express.o0.o.o(this.ooo);
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o(int i) throws JSONException {
        super.o(i);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(this.ooo, nm, strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o(int i, String str) throws JSONException {
        super.o(i, str);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            jSONObject.put("pt", str);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(this.ooo, nn, strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o(TUVideoView.o oVar) throws JSONException {
        super.o(oVar);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", o(oVar.o, oVar.m));
            jSONObject.put("time", String.valueOf(oVar.o));
            jSONObject.put("duration", String.valueOf(oVar.m));
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(this.ooo, o00, strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String o(int i, int i2) {
        if (i2 != 0) {
            double d = i / i2;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(oom.o(Double.valueOf(d)));
                return sb.toString();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return String.valueOf(i2);
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o(Object obj) {
        String strEncodeToString;
        super.o(obj);
        if (obj != null && (obj instanceof String)) {
            strEncodeToString = Base64.encodeToString(obj.toString().getBytes(), 2);
        } else {
            strEncodeToString = "";
        }
        com.thinkup.expressad.atsignalcommon.windvane.m0.o();
        com.thinkup.core.express.o0.o.o(this.ooo, o0o, strEncodeToString);
    }

    @Override // com.thinkup.expressad.video.signal.o.oo, com.thinkup.expressad.video.signal.on
    public final void o(int i, int i2, int i3, int i4) throws JSONException {
        super.o(i, i2, i3, i4);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str = oo0;
            if (i != 2 ? i2 != 2 : i2 == 1) {
                str = o0n;
            }
            jSONObject2.put("orientation", str);
            jSONObject2.put("screen_width", i3);
            jSONObject2.put("screen_height", i4);
            jSONObject.put("data", jSONObject2);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o(this.ooo, o0m, strEncodeToString);
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }
}
