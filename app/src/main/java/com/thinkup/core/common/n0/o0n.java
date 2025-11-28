package com.thinkup.core.common.n0;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.alex.AlexMaxConst;
import com.ss.ttm.player.MediaPlayer;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.basead.adx.api.TUAdxSetting;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.nnn;
import com.thinkup.core.common.oon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0n extends o {
    public static final String m = "sdk_custom";
    private static final String o = "o0n";
    private static final String om = "YXBpdjQ=";
    private String m0;
    private final nnn m00;
    private Context mm;
    private String mn;
    private String mo;
    Map<String, Object> n;
    private String n0;
    long o0;
    private int om0;
    private String omm;
    private JSONObject omn;
    private JSONObject omo;
    private String on;
    private final AtomicInteger on0 = new AtomicInteger(0);
    private String onm;
    private boolean onn;
    private TUAdRequest ono;
    long oo;
    private Map<String, Object> oom;
    private Map<String, String> oon;
    private String ooo;

    public o0n(Context context, nnn nnnVar) {
        this.omo = null;
        this.m00 = nnnVar;
        if (nnnVar != null) {
            this.mn = nnnVar.m();
            this.n0 = nnnVar.n();
            this.mm = context;
            this.mo = nnnVar.o0();
            this.on = com.thinkup.core.common.n.o0n.m().o0m();
            this.m0 = com.thinkup.core.common.n.o0n.m().on(this.mo);
            this.ooo = nnnVar.oo();
            this.n = nnnVar.om();
            this.oom = nnnVar.on();
            this.om0 = nnnVar.m0();
            this.oon = nnnVar.mo();
            this.omo = nnnVar.mn();
            this.omm = nnnVar.n0();
            this.omn = nnnVar.no();
            this.ono = nnnVar.mm();
        }
    }

    private synchronized void oo0() {
        try {
            m();
            ooo();
        } catch (Throwable unused) {
        }
    }

    private static boolean ooo() {
        try {
            com.thinkup.core.common.n.o0n.m();
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.thinkup.core.common.n0.o
    public final boolean d_() {
        return true;
    }

    @Override // com.thinkup.core.common.n0.o
    public String m() {
        if (!TextUtils.isEmpty(this.onm)) {
            return this.onm;
        }
        com.thinkup.core.common.mo.o();
        return com.thinkup.core.common.mo.n();
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return this.mn;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return this.n0;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return this.mm;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        map.put("Content-Type", "application/json;charset=utf-8");
        return map;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int n0() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED;
    }

    @Override // com.thinkup.core.common.n0.o
    public final com.thinkup.core.common.n0.m.o0 no() {
        return com.thinkup.core.common.n0.m.o0.o(com.thinkup.core.common.n0.m.on.o, this.mo);
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 1;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        try {
            return on().getBytes(com.thinkup.expressad.foundation.on.o.moo0);
        } catch (Exception unused) {
            return on().getBytes();
        }
    }

    public final o0n o0n() {
        this.onn = true;
        return this;
    }

    @Override // com.thinkup.core.common.n0.o
    public final List<String> o0o() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mo.omn.o);
        arrayList.add("http_type");
        return arrayList;
    }

    @Override // com.thinkup.core.common.n0.o
    public final JSONObject om() {
        return super.om();
    }

    @Override // com.thinkup.core.common.n0.o
    public JSONObject oo() throws JSONException {
        Object obj;
        Object obj2;
        JSONObject jSONObjectOo = super.oo();
        try {
            jSONObjectOo.put("app_id", this.mn);
            jSONObjectOo.put(oo.onoo, this.mo);
            jSONObjectOo.put("session_id", this.m0);
            jSONObjectOo.put("nw_ver", com.thinkup.core.common.ooo.no.on());
            jSONObjectOo.put("exclude_myofferid", com.thinkup.core.common.o0m.o().o(this.mm));
            if (com.thinkup.core.common.n.o0n.m().n0() != null) {
                jSONObjectOo.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.EXCLUDE_OFFER, com.thinkup.core.common.n.o0n.m().n0());
            }
            String strOno = com.thinkup.core.common.n.o0n.m().ono();
            if (!TextUtils.isEmpty(strOno)) {
                jSONObjectOo.put("sy_id", strOno);
            }
            String strOnm = com.thinkup.core.common.n.o0n.m().onm();
            if (TextUtils.isEmpty(strOnm)) {
                com.thinkup.core.common.n.o0n.m().mn(com.thinkup.core.common.n.o0n.m().on0());
                jSONObjectOo.put("bk_id", com.thinkup.core.common.n.o0n.m().on0());
            } else {
                jSONObjectOo.put("bk_id", strOnm);
            }
            JSONObject jSONObjectO = oo.o(this.n);
            if (jSONObjectO != null) {
                jSONObjectOo.put("custom", jSONObjectO);
            }
            jSONObjectOo.put("deny", com.thinkup.core.common.ooo.no.o0o(com.thinkup.core.common.n.o0n.m().on()));
            if (com.thinkup.core.common.n.o0n.m().omm()) {
                com.thinkup.core.common.n.o0n.m().omn().fillRequestParam(jSONObjectOo);
            }
            Map<String, Object> map = this.oom;
            if (map != null && (obj2 = map.get(TUAdConst.KEY.CP_PLACEMENT_ID)) != null) {
                jSONObjectOo.put(oo.nno, obj2.toString());
            }
            Map<String, String> map2 = this.oon;
            if (map2 != null && map2.size() != 0) {
                try {
                    jSONObjectOo.put("cached", new JSONObject(this.oon));
                } catch (Throwable unused) {
                }
            }
            jSONObjectOo.put(oo.o0oo, this.om0);
            JSONObject jSONObjectO2 = com.thinkup.core.n.m.o().o(this.mo);
            if (jSONObjectO2 != null) {
                jSONObjectOo.put(oo.o0om, jSONObjectO2);
            }
            if (oon.o().o(this.mo)) {
                jSONObjectOo.put(oo.o0on, 2);
            } else {
                jSONObjectOo.put(oo.o0on, 1);
            }
            if (TUAdxSetting.getInstance().isAdxNetworkMode(this.mo)) {
                jSONObjectOo.put(oo.omnn, 1);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = this.omo;
                if (jSONObject2 != null && jSONObject2.length() > 0) {
                    Iterator<String> itKeys = this.omo.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, this.omo.get(next));
                    }
                }
                if (jSONObject.length() > 0) {
                    jSONObjectOo.put(oo.on0o, jSONObject.toString());
                }
            } catch (Throwable unused2) {
            }
            jSONObjectOo.put(oo.ono0, new JSONArray(TUAdConst.AD_SUPPORT_SDK_DSP_ID_ARRAY));
            if (!TextUtils.isEmpty(this.omm)) {
                jSONObjectOo.put(oo.onon, this.omm);
                JSONObject jSONObject3 = this.omn;
                if (jSONObject3 != null) {
                    jSONObjectOo.put(oo.onm0, jSONObject3);
                }
            }
            TUAdRequest tUAdRequest = this.ono;
            if (tUAdRequest != null) {
                jSONObjectOo.put(oo.onmm, tUAdRequest.getChannelSource());
            } else {
                jSONObjectOo.put(oo.onmm, com.thinkup.core.common.n.o0n.m().onn());
            }
            Pair<Integer, List<String>> pairM0n = com.thinkup.core.common.n.o0n.m().m0n();
            if (pairM0n != null && (obj = pairM0n.first) != null) {
                jSONObjectOo.put(oo.onmn, ((Integer) obj).intValue());
            }
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
            if (mVarM != null) {
                String strOm = mVarM.om();
                if (!TextUtils.isEmpty(strOm)) {
                    jSONObjectOo.put(oo.onn0, strOm);
                }
            }
        } catch (JSONException unused3) {
        }
        return jSONObjectOo;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, o0o o0oVar) {
        this.o0 = System.currentTimeMillis();
        this.oo = SystemClock.elapsedRealtime();
        super.o(i, o0oVar);
    }

    @Override // com.thinkup.core.common.n0.o
    public void m(AdError adError) {
        com.thinkup.core.common.oo0.oo.o(AlexMaxConst.KEY_PLACEMENT, adError.getPlatformCode(), adError.getPlatformMSG(), m(), this.mo, "", "", this.ono);
    }

    private void o(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectO = com.thinkup.core.n.m.o().o(this.mo);
        if (jSONObjectO != null) {
            jSONObject.put(oo.o0om, jSONObjectO);
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public Object o(Object obj) {
        try {
            nnn nnnVar = this.m00;
            if (nnnVar != null) {
                nnnVar.m(this.onn);
            }
            com.thinkup.core.common.oo0.oo.o(AlexMaxConst.KEY_PLACEMENT, this.mo, this.o0, System.currentTimeMillis(), SystemClock.elapsedRealtime() - this.oo, this.ono);
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (this.n != null) {
                    jSONObject.put(m, new JSONObject(this.n));
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return obj;
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i, int i2, String str, AdError adError) {
        if (this.o0m != null) {
            ooo();
            this.o0m.onLoadError(i, str, adError);
        }
        m(adError);
        o(i2);
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(int i) {
        try {
            oo0();
            super.o(i);
        } catch (Throwable unused) {
        }
    }

    public final o0n o(String str) {
        this.onm = str;
        return this;
    }
}
