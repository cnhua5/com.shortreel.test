package com.thinkup.basead.mo;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.on.mmo;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.oo0;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m extends com.thinkup.core.common.n0.o {
    JSONObject m;
    String o;

    public m(int i, n0o n0oVar, String str) throws JSONException {
        String strOm = "";
        try {
            switch (i) {
                case 1:
                    strOm = n0oVar.om();
                    break;
                case 2:
                    strOm = n0oVar.on();
                    break;
                case 3:
                    strOm = n0oVar.o0no();
                    break;
                case 4:
                    strOm = n0oVar.o0nm();
                    break;
                case 5:
                    strOm = n0oVar.o0nn();
                    break;
                case 6:
                    strOm = n0oVar.oo00();
                    break;
                case 7:
                    strOm = n0oVar.oo0o();
                    break;
                case 8:
                    strOm = n0oVar.oo0m();
                    break;
                case 9:
                    strOm = n0oVar.oo0n();
                    break;
            }
            if (TextUtils.isEmpty(strOm)) {
                return;
            }
            Uri uri = Uri.parse(n0oVar.nnn(strOm));
            this.o = uri.getScheme() + "://" + uri.getAuthority() + uri.getPath();
            this.m = new JSONObject();
            for (String str2 : uri.getQueryParameterNames()) {
                this.m.put(str2, URLEncoder.encode(uri.getQueryParameter(str2)));
            }
            this.m.put("req_id", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Content-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    public final String nm() {
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() throws JSONException {
        JSONObject jSONObject = this.m;
        if (jSONObject == null) {
            return new byte[0];
        }
        try {
            jSONObject.put(IVideoEventLogger.LOG_CALLBACK_TIME, String.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
        return com.thinkup.core.common.n0.o.m(this.m.toString());
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        return "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        return null;
    }

    public final void o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.m.put("scenario", str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, String> mapN = n();
        if (mapN != null) {
            try {
                for (String str : mapN.keySet()) {
                    jSONObject.put(str, mapN.get(str));
                }
            } catch (Exception unused) {
            }
        }
        String string = jSONObject.toString();
        JSONObject jSONObject2 = this.m;
        oo0.o().o(1, m(), string, jSONObject2 != null ? jSONObject2.toString() : "", mmo.o(1000));
        com.thinkup.core.common.oo0.oo.o("tk", adError.getPlatformCode(), adError.getPlatformMSG(), this.o, "", "1", "", (TUAdRequest) null);
    }
}
