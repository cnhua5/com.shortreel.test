package com.kwai.network.library.crash.config;

import androidx.annotation.Keep;
import com.kwai.network.a.z8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class BlockConfig extends z8 {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f13306O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f13307O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public double f13308O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f13309O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List f13310oOOoooOOoo = new ArrayList();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public List f13301O000oO000o = new ArrayList();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public List f13302O00ooO00oo = new ArrayList();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public List f13303O0O0oO0O0o = new ArrayList();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public List f13304O0OOoO0OOo = new ArrayList();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Map f13305O0Oo0O0Oo0 = new HashMap();

    @Keep
    public BlockConfig() {
    }

    @Override // com.kwai.network.a.z8
    public void afterParseJson(JSONObject jSONObject) {
        super.afterParseJson(jSONObject);
        List<FeatureConfig> list = this.f13304O0OOoO0OOo;
        if (list != null) {
            for (FeatureConfig featureConfig : list) {
                this.f13305O0Oo0O0Oo0.put(featureConfig.f13317oOOoooOOoo, featureConfig);
            }
            this.f13304O0OOoO0OOo.clear();
        }
    }
}
