package com.chartboost.sdk.impl;

import androidx.camera.video.AudioStats;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.InfoIcon;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.foundation.o0.oo0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\"\u001a\u00020 ¢\u0006\u0004\b-\u0010.J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0005\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0005\u0010\u0011J+\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00130\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0005\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u0016\u0010(\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010#¨\u0006/"}, d2 = {"Lcom/chartboost/sdk/impl/e0;", "", "Lorg/json/JSONObject;", "response", "Lcom/chartboost/sdk/impl/v;", "a", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/v;", "Lorg/json/JSONArray;", "elements", "", "", "Lcom/chartboost/sdk/impl/c1;", "assets", "parameters", "", "(Lorg/json/JSONArray;Ljava/util/Map;Ljava/util/Map;)V", "value", "(Ljava/lang/String;)V", "eventsJson", "", "b", "(Lorg/json/JSONObject;)Ljava/util/Map;", "infoIconJsonObject", "Lcom/chartboost/sdk/impl/s6;", "c", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/s6;", "scriptsJsonArray", "(Lorg/json/JSONArray;)Ljava/util/List;", "sizeJsonObject", "Lcom/chartboost/sdk/impl/s6$a;", "d", "(Lorg/json/JSONObject;)Lcom/chartboost/sdk/impl/s6$a;", "Lcom/chartboost/sdk/impl/n1;", "Lcom/chartboost/sdk/impl/n1;", "base64Wrapper", "Ljava/lang/String;", "videoUrl", "", "I", "rewardAmount", "rewardCurrency", "e", "impressionId", "f", "decodedAdm", "<init>", "(Lcom/chartboost/sdk/impl/n1;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAdUnitParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdUnitParser.kt\ncom/chartboost/sdk/internal/AdUnitManager/parsers/AdUnitParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,242:1\n1855#2,2:243\n32#3,2:245\n*S KotlinDebug\n*F\n+ 1 AdUnitParser.kt\ncom/chartboost/sdk/internal/AdUnitManager/parsers/AdUnitParser\n*L\n133#1:243,2\n180#1:245,2\n*E\n"})
/* loaded from: classes4.dex */
public final class e0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final n1 base64Wrapper;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String videoUrl;

    /* renamed from: c, reason: from kotlin metadata */
    public int rewardAmount;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String rewardCurrency;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String impressionId;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String decodedAdm;

    public e0(@NotNull n1 base64Wrapper) {
        Intrinsics.checkNotNullParameter(base64Wrapper, "base64Wrapper");
        this.base64Wrapper = base64Wrapper;
        this.videoUrl = "";
        this.rewardCurrency = "";
        this.impressionId = "";
        this.decodedAdm = "";
    }

    @NotNull
    public final AdUnit a(@Nullable JSONObject response) throws JSONException, NumberFormatException {
        if (response == null) {
            throw new JSONException("Missing response");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JSONObject jSONObject = response.getJSONObject("webview");
        JSONArray jSONArray = jSONObject.getJSONArray("elements");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "it.getJSONArray(ELEMENTS_JSON_FIELD)");
        a(jSONArray, linkedHashMap, linkedHashMap2);
        String string = jSONObject.getString("template");
        Intrinsics.checkNotNullExpressionValue(string, "it.getString(TEMPLATE_ELEMENT)");
        String strOptString = response.optString("name");
        String string2 = response.getString("ad_id");
        String str = this.impressionId;
        String strOptString2 = response.optString("baseurl");
        InfoIcon infoIconC = c(response.optJSONObject("infoicon"));
        String string3 = response.getString("cgn");
        String string4 = response.getString(oo0.oo0m);
        String strOptString3 = response.optString("media-type");
        String str2 = this.videoUrl;
        String strA = f0.a(str2);
        String string5 = response.getString("link");
        String strOptString4 = response.optString("deep-link");
        String string6 = response.getString(TypedValues.TransitionType.S_TO);
        int i = this.rewardAmount;
        String str3 = this.rewardCurrency;
        c1 c1Var = linkedHashMap.get("body");
        if (c1Var == null) {
            throw new IllegalStateException("WebView AdUnit does not have a template html body asset");
        }
        b9 b9VarA = b9.INSTANCE.a(response.optString("renderingengine"));
        List<String> listA = a(response.optJSONArray("scripts"));
        Map<String, List<String>> mapB = b(response.optJSONObject("events"));
        d7 d7VarA = f0.a(response.optInt(GearStrategyConsts.EV_MEDIA_TYPE));
        b3 b3VarA = b3.INSTANCE.a(response.optInt("clkp"));
        String str4 = this.decodedAdm;
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(NAME_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(ADID_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(BASE_URL_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(CGN_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(CREATIVE_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(MEDIA_TYPE_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(LINK_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(DEEP_LINK_JSON_FIELD)");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(TO_JSON_FIELD)");
        return new AdUnit(strOptString, string2, strOptString2, str, infoIconC, string3, string4, strOptString3, linkedHashMap, str2, strA, string5, strOptString4, string6, i, str3, string, c1Var, linkedHashMap2, b9VarA, listA, mapB, null, null, d7VarA, b3VarA, str4, 12582912, null);
    }

    public final Map<String, List<String>> b(JSONObject eventsJson) throws JSONException {
        Iterator<String> itKeys;
        HashMap map = new HashMap();
        if (eventsJson != null && (itKeys = eventsJson.keys()) != null) {
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                JSONArray jSONArray = eventsJson.getJSONArray(it);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = jSONArray.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "urlArray.getString(i)");
                    arrayList.add(string);
                }
                Intrinsics.checkNotNullExpressionValue(it, "it");
                map.put(it, arrayList);
            }
        }
        return map;
    }

    public final InfoIcon c(JSONObject infoIconJsonObject) {
        if (infoIconJsonObject == null) {
            return new InfoIcon(null, null, null, null, null, null, 63, null);
        }
        String strOptString = infoIconJsonObject.optString("imageurl");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(INF…CON_IMAGE_URL_JSON_FIELD)");
        String strOptString2 = infoIconJsonObject.optString("clickthroughUrl");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(INF…CKTHROUGH_URL_JSON_FIELD)");
        return new InfoIcon(strOptString, strOptString2, InfoIcon.b.INSTANCE.a(infoIconJsonObject.optInt(com.thinkup.expressad.foundation.on.on.o.m.nom)), d(infoIconJsonObject.optJSONObject("margin")), d(infoIconJsonObject.optJSONObject("padding")), d(infoIconJsonObject.optJSONObject("size")));
    }

    public final InfoIcon.DoubleSize d(JSONObject sizeJsonObject) {
        return sizeJsonObject != null ? new InfoIcon.DoubleSize(sizeJsonObject.optDouble(SRStrategy.MEDIAINFO_KEY_WIDTH), sizeJsonObject.optDouble(CmcdData.STREAMING_FORMAT_HLS)) : new InfoIcon.DoubleSize(AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 3, null);
    }

    public final void a(JSONArray elements, Map<String, c1> assets, Map<String, String> parameters) throws JSONException, NumberFormatException {
        for (JSONObject jSONObject : b5.asList(elements)) {
            String string = jSONObject.getString("name");
            String string2 = jSONObject.getString("type");
            String value = jSONObject.getString("value");
            String param = jSONObject.optString("param");
            if (string2 != null) {
                int iHashCode = string2.hashCode();
                if (iHashCode != -1333900842) {
                    if (iHashCode != 3213227) {
                        if (iHashCode == 106436749 && string2.equals("param")) {
                            Intrinsics.checkNotNullExpressionValue(param, "param");
                            Intrinsics.checkNotNullExpressionValue(value, "value");
                            parameters.put(param, value);
                            if (string != null) {
                                int iHashCode2 = string.hashCode();
                                if (iHashCode2 != -1422292723) {
                                    if (iHashCode2 != -1389119727) {
                                        if (iHashCode2 != -878282975) {
                                            if (iHashCode2 == -315925656 && string.equals("reward_amount")) {
                                                a(value);
                                            }
                                        } else if (string.equals("reward_currency")) {
                                            this.rewardCurrency = value;
                                        }
                                    } else if (string.equals("impression_id")) {
                                        this.impressionId = value;
                                    }
                                } else if (string.equals("adm.js")) {
                                    this.decodedAdm = this.base64Wrapper.b(value);
                                }
                            }
                        }
                    } else if (string2.equals("html")) {
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        if (param.length() == 0) {
                            param = "body";
                        }
                    }
                } else if (string2.equals("preCachedVideo")) {
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    this.videoUrl = value;
                }
                Intrinsics.checkNotNullExpressionValue(param, "param");
                assets.put(param, new c1(string2, string, value));
            }
            Intrinsics.checkNotNullExpressionValue(param, "param");
            if (param.length() == 0) {
                param = string;
            }
            Intrinsics.checkNotNullExpressionValue(param, "param");
            assets.put(param, new c1(string2, string, value));
        }
    }

    public final void a(String value) throws NumberFormatException {
        int i;
        try {
            i = Integer.parseInt(value);
        } catch (NumberFormatException unused) {
            i = 0;
        }
        this.rewardAmount = i;
    }

    public final List<String> a(JSONArray scriptsJsonArray) {
        List<String> listAsList;
        return (scriptsJsonArray == null || (listAsList = b5.asList(scriptsJsonArray)) == null) ? CollectionsKt.emptyList() : listAsList;
    }
}
