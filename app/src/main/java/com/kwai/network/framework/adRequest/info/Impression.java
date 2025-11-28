package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import com.kwai.network.a.a9;
import com.kwai.network.a.f;
import com.kwai.network.sdk.event.AllianceConstants;
import com.thinkup.network.kwai.KwaiTUInitManager;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class Impression implements a9 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public double f13291O000oO000o = AudioStats.AUDIO_AMPLITUDE_NONE;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String f13292O00ooO00oo = "USD";

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f13293oOOoooOOoo;

    @Keep
    public Impression() {
    }

    @Override // com.kwai.network.a.a9
    public void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.a9
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        f.b(jSONObject, KwaiTUInitManager.TAG_ID_KEY, this.f13293oOOoooOOoo);
        f.a(jSONObject, "video", new JSONObject());
        f.b(jSONObject, AllianceConstants.Request.BID_FLOOR_CURRENCY, this.f13292O00ooO00oo);
        f.a(jSONObject, "bidfloor", this.f13291O000oO000o);
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
