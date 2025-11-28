package com.bytedance.bdtracker;

import com.thinkup.core.api.TUAdConst;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b8\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001wB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010s\u001a\u00020t2\b\u0010u\u001a\u0004\u0018\u00010+H\u0016J\b\u0010v\u001a\u00020+H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00102\"\u0004\b6\u00104R\u001c\u00107\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u0010\bR\u001a\u0010:\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0006\"\u0004\bB\u0010\bR\u001c\u0010C\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0006\"\u0004\bE\u0010\bR\u001c\u0010F\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0006\"\u0004\bH\u0010\bR\u001c\u0010I\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0006\"\u0004\bK\u0010\bR\u001c\u0010L\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0006\"\u0004\bN\u0010\bR\u001c\u0010O\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0006\"\u0004\bQ\u0010\bR\u001c\u0010R\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\u0006\"\u0004\bT\u0010\bR\u001c\u0010U\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0006\"\u0004\bW\u0010\bR\u001c\u0010X\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\u0006\"\u0004\bZ\u0010\bR\u001c\u0010[\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0006\"\u0004\b]\u0010\bR\u001c\u0010^\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0006\"\u0004\b`\u0010\bR\u001c\u0010a\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0006\"\u0004\bc\u0010\bR\u001c\u0010d\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0006\"\u0004\bf\u0010\bR\u001c\u0010g\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0006\"\u0004\bi\u0010\bR\u001c\u0010j\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0006\"\u0004\bl\u0010\bR\u001c\u0010m\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0006\"\u0004\bo\u0010\bR\u001c\u0010p\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0006\"\u0004\br\u0010\b¨\u0006x"}, d2 = {"Lcom/bytedance/applog/alink/model/AttributionData;", "Lcom/bytedance/applog/alink/model/BaseData;", "()V", "accountId", "", "getAccountId", "()Ljava/lang/String;", "setAccountId", "(Ljava/lang/String;)V", "accountName", "getAccountName", "setAccountName", "activationTimestamp", "getActivationTimestamp", "setActivationTimestamp", "activationType", "Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;", "getActivationType", "()Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;", "setActivationType", "(Lcom/bytedance/applog/alink/model/AttributionData$ActivationType;)V", "adId", "getAdId", "setAdId", "adName", "getAdName", "setAdName", "campaignId", "getCampaignId", "setCampaignId", "campaignName", "getCampaignName", "setCampaignName", "creativeId", "getCreativeId", "setCreativeId", "creativeName", "getCreativeName", "setCreativeName", "deeplinkValue", "getDeeplinkValue", "setDeeplinkValue", "extra", "Lorg/json/JSONObject;", "getExtra", "()Lorg/json/JSONObject;", "setExtra", "(Lorg/json/JSONObject;)V", "isFirstLaunch", "", "()Z", "setFirstLaunch", "(Z)V", "isRetargeting", "setRetargeting", "name", "getName", "setName", "reengagementWindow", "", "getReengagementWindow", "()I", "setReengagementWindow", "(I)V", "touchTimestamp", "getTouchTimestamp", "setTouchTimestamp", "touchType", "getTouchType", "setTouchType", "trAdmaster", "getTrAdmaster", "setTrAdmaster", "trDp", "getTrDp", "setTrDp", "trInstallType", "getTrInstallType", "setTrInstallType", "trParam1", "getTrParam1", "setTrParam1", "trParam2", "getTrParam2", "setTrParam2", "trParam3", "getTrParam3", "setTrParam3", "trParam4", "getTrParam4", "setTrParam4", "trShareuser", "getTrShareuser", "setTrShareuser", "trSiteId", "getTrSiteId", "setTrSiteId", "trSiteName", "getTrSiteName", "setTrSiteName", "utmCampaign", "getUtmCampaign", "setUtmCampaign", "utmContent", "getUtmContent", "setUtmContent", "utmMedium", "getUtmMedium", "setUtmMedium", "utmSource", "getUtmSource", "setUtmSource", "utmTerm", "getUtmTerm", "setUtmTerm", "initWithJson", "", "json", "toJson", "ActivationType", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class n extends p {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f8228O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String f8229O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f8230O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String f8231O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String f8232O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public String f8233O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public String f8234O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String f8235O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public String f8236O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f8237O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f8238O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public String f8239O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public String f8240O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public String f8241O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public String f8242O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public String f8243OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public String f8244OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public String f8245OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public String f8246Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public String f8247Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public String f8248Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public String f8249Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public String f8250Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public String f8251OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public String f8252OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public String f8253OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public oOooOoOooO f8254OoOO0OoOO0 = oOooOoOooO.PROMOTION;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public boolean f8255OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public JSONObject f8256OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public String f8257OoOoOoOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public String f8258oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String f8259oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String f8260oOooooOooo;

    /* renamed from: com.bytedance.bdtracker.n$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        PROMOTION,
        ORGANIC
    }

    @Override // com.bytedance.bdtracker.p
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public JSONObject mo6934oOooOoOooO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", this.f8260oOooooOooo);
        jSONObject.put("utm_campaign", this.f8259oOoOoOoO);
        jSONObject.put("utm_source", this.f8258oOOoooOOoo);
        jSONObject.put("utm_medium", this.f8228O000oO000o);
        jSONObject.put("utm_content", this.f8229O00ooO00oo);
        jSONObject.put("utm_term", this.f8230O0O0oO0O0o);
        jSONObject.put("tr_shareuser", this.f8231O0OOoO0OOo);
        jSONObject.put("tr_admaster", this.f8232O0Oo0O0Oo0);
        jSONObject.put("tr_param1", this.f8233O0OooO0Ooo);
        jSONObject.put("tr_param2", this.f8234O0o00O0o00);
        jSONObject.put("tr_param3", this.f8235O0o0OO0o0O);
        jSONObject.put("tr_param4", this.f8236O0o0oO0o0o);
        jSONObject.put("is_retargeting", this.f8237O0oO0O0oO0);
        jSONObject.put("reengagement_window", this.f8238O0oOOO0oOO);
        jSONObject.put("tr_dp", this.f8239O0oOoO0oOo);
        jSONObject.put("deeplink_value", this.f8240O0oo0O0oo0);
        jSONObject.put("tr_site_id", this.f8242O0ooO0oo);
        jSONObject.put("tr_site_name", this.f8241O0oooO0ooo);
        jSONObject.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ACCOUNT_ID, this.f8243OOOoOOOo);
        jSONObject.put("account_name", this.f8244OOo0OOo0);
        jSONObject.put("campaign_id", this.f8245OOoOOOoO);
        jSONObject.put("campaign_name", this.f8246Oo00oOo00o);
        jSONObject.put("ad_id", this.f8247Oo0OOOo0OO);
        jSONObject.put("ad_name", this.f8248Oo0OoOo0Oo);
        jSONObject.put("creative_id", this.f8249Oo0o0Oo0o0);
        jSONObject.put("creative_name", this.f8250Oo0oOOo0oO);
        jSONObject.put("tr_install_type", this.f8253OoO0OoO0);
        jSONObject.put("touch_type", this.f8252OoO0oOoO0o);
        jSONObject.put("touch_timestamp", this.f8251OoO0OOoO0O);
        String strName = this.f8254OoOO0OoOO0.name();
        Locale locale = Locale.ROOT;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
        if (strName == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        jSONObject.put("activation_type", lowerCase);
        jSONObject.put("activation_timestamp", this.f8257OoOoOoOo);
        jSONObject.put("is_first_launch", this.f8255OoOoOOoOoO);
        jSONObject.put("extra", this.f8256OoOooOoOoo);
        return jSONObject;
    }

    @Override // com.bytedance.bdtracker.p
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo6935oOooooOooo(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f8260oOooooOooo = jSONObject.optString("name", null);
            this.f8259oOoOoOoO = jSONObject.optString("utm_campaign", null);
            this.f8258oOOoooOOoo = jSONObject.optString("utm_source", null);
            this.f8228O000oO000o = jSONObject.optString("utm_medium", null);
            this.f8229O00ooO00oo = jSONObject.optString("utm_content", null);
            this.f8230O0O0oO0O0o = jSONObject.optString("utm_term", null);
            this.f8231O0OOoO0OOo = jSONObject.optString("tr_shareuser", null);
            this.f8232O0Oo0O0Oo0 = jSONObject.optString("tr_admaster", null);
            this.f8233O0OooO0Ooo = jSONObject.optString("tr_param1", null);
            this.f8234O0o00O0o00 = jSONObject.optString("tr_param2", null);
            this.f8235O0o0OO0o0O = jSONObject.optString("tr_param3", null);
            this.f8236O0o0oO0o0o = jSONObject.optString("tr_param4", null);
            this.f8237O0oO0O0oO0 = jSONObject.optBoolean("is_retargeting");
            this.f8238O0oOOO0oOO = jSONObject.optInt("reengagement_window");
            this.f8239O0oOoO0oOo = jSONObject.optString("tr_dp", null);
            this.f8240O0oo0O0oo0 = jSONObject.optString("deeplink_value", null);
            this.f8242O0ooO0oo = jSONObject.optString("tr_site_id", null);
            this.f8241O0oooO0ooo = jSONObject.optString("tr_site_name", null);
            this.f8243OOOoOOOo = jSONObject.optString(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ACCOUNT_ID, null);
            this.f8244OOo0OOo0 = jSONObject.optString("account_name", null);
            this.f8245OOoOOOoO = jSONObject.optString("campaign_id", null);
            this.f8246Oo00oOo00o = jSONObject.optString("campaign_name", null);
            this.f8247Oo0OOOo0OO = jSONObject.optString("ad_id", null);
            this.f8248Oo0OoOo0Oo = jSONObject.optString("ad_name", null);
            this.f8249Oo0o0Oo0o0 = jSONObject.optString("creative_id", null);
            this.f8250Oo0oOOo0oO = jSONObject.optString("creative_name", null);
            this.f8253OoO0OoO0 = jSONObject.optString("tr_install_type", null);
            this.f8252OoO0oOoO0o = jSONObject.optString("touch_type", null);
            this.f8251OoO0OOoO0O = jSONObject.optString("touch_timestamp", null);
            this.f8254OoOO0OoOO0 = Intrinsics.areEqual(jSONObject.optString("activation_type"), "promotion") ? oOooOoOooO.PROMOTION : oOooOoOooO.ORGANIC;
            this.f8257OoOoOoOo = jSONObject.optString("activation_timestamp", null);
            this.f8255OoOoOOoOoO = jSONObject.optBoolean("is_first_launch");
            this.f8256OoOooOoOoo = jSONObject.optJSONObject("extra");
        }
    }
}
