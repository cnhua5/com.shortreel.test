package com.kwai.network.a;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.library.base.constants.CleanablePaths;
import com.ss.ttvideoengine.AppInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a7 {

    @NotNull
    public static final a7 c = new a7();
    public static final List<String> a = CollectionsKt.listOf((Object[]) new String[]{"api.mythad.com", "api.adaether.com", "api.funmora.com"});
    public static final List<String> b = CollectionsKt.listOf("https://5rjmpws5csezv.akamaized.net/livelist.json");

    /* JADX WARN: Removed duplicated region for block: B:54:0x001f  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map<java.lang.String, com.kwai.network.framework.adCommon.model.config.AllianceColdConfig.CdnConfigItem> a(@org.jetbrains.annotations.Nullable com.kwai.network.framework.adCommon.model.config.AllianceColdConfig.CdnDomainsConfig r11) {
        /*
            r10 = this;
            com.kwai.network.framework.adRequest.info.DeviceInfo r0 = com.kwai.network.framework.adRequest.info.DeviceInfo.m11888oOooOoOooO()
            java.lang.String r1 = "DeviceInfo.create()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.kwai.network.framework.adRequest.info.GeoInfo r0 = r0.f13282oOOoooOOoo
            java.lang.String r1 = "GLOBAL"
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.f13289O00ooO00oo
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.toUpperCase()
            java.lang.String r2 = "(this as java.lang.String).toUpperCase()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            if (r0 == 0) goto L1f
            goto L20
        L1f:
            r0 = r1
        L20:
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r2.<init>()
            java.lang.String r3 = "NetIdcStore"
            java.lang.String r4 = "api"
            r5 = 0
            if (r11 == 0) goto L7b
            java.util.List<com.kwai.network.framework.adCommon.model.config.AllianceColdConfig$CdnConfigItem> r11 = r11.b
            if (r11 == 0) goto L7b
            java.util.Iterator r11 = r11.iterator()
        L34:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L7b
            java.lang.Object r6 = r11.next()
            com.kwai.network.framework.adCommon.model.config.AllianceColdConfig$CdnConfigItem r6 = (com.kwai.network.framework.adCommon.model.config.AllianceColdConfig.CdnConfigItem) r6
            r7 = 1
            if (r6 == 0) goto L6f
            java.util.List<java.lang.String> r8 = r6.a
            if (r8 == 0) goto L6f
            boolean r8 = r8.contains(r0)
            if (r8 != r7) goto L6f
            java.util.List<java.lang.String> r8 = r6.b
            if (r8 == 0) goto L6f
            boolean r8 = r8.isEmpty()
            r8 = r8 ^ r7
            if (r8 != r7) goto L6f
            r2.put(r4, r6)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "getCurrentCountryConfig use "
            r8.append(r9)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.kwai.network.a.nd.d(r3, r8)
        L6f:
            java.util.List<java.lang.String> r8 = r6.a
            if (r8 == 0) goto L34
            boolean r8 = r8.contains(r1)
            if (r8 != r7) goto L34
            r5 = r6
            goto L34
        L7b:
            boolean r11 = r2.isEmpty()
            if (r11 == 0) goto L8b
            if (r5 == 0) goto L8b
            r2.put(r4, r5)
            java.lang.String r11 = "getCurrentCountryConfig use Global"
            com.kwai.network.a.nd.d(r3, r11)
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.a7.a(com.kwai.network.framework.adCommon.model.config.AllianceColdConfig$CdnDomainsConfig):java.util.Map");
    }

    @NotNull
    public final Map<String, AllianceColdConfig.CdnConfigItem> b() {
        AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig = new AllianceColdConfig.CdnDomainsConfig();
        try {
            JSONObject jSONObject = new JSONObject(o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, AllianceColdConfig.KEY_SP_CONFIG_CDN_DOMAINS, JsonUtils.EMPTY_JSON));
            cdnDomainsConfig.a = jSONObject.optInt("version");
            cdnDomainsConfig.b = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configs");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    AllianceColdConfig.CdnConfigItem cdnConfigItem = new AllianceColdConfig.CdnConfigItem();
                    cdnConfigItem.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                    cdnDomainsConfig.b.add(cdnConfigItem);
                }
            }
        } catch (Exception e) {
            nd.b("NetIdcStore", "readIDCConfig error", e);
        }
        Map<String, AllianceColdConfig.CdnConfigItem> mapA = a(cdnDomainsConfig);
        nd.a("NetIdcStore", "readIDCConfig = " + mapA);
        StringBuilder sb = new StringBuilder();
        sb.append("checkAndUpdateCdnDomainsConfig: API hosts:");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) mapA;
        AllianceColdConfig.CdnConfigItem cdnConfigItem2 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("api");
        sb.append(cdnConfigItem2 != null ? cdnConfigItem2.b : null);
        sb.append(" cdn:");
        AllianceColdConfig.CdnConfigItem cdnConfigItem3 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("api");
        sb.append(cdnConfigItem3 != null ? cdnConfigItem3.c : null);
        nd.d("NetIdcStore", sb.toString());
        if (concurrentHashMap.get("api") == null) {
            AllianceColdConfig.CdnConfigItem cdnConfigItem4 = new AllianceColdConfig.CdnConfigItem();
            ArrayList arrayList = new ArrayList();
            arrayList.add(AppInfo.SDK_REGION_GLOBAL);
            Unit unit = Unit.INSTANCE;
            cdnConfigItem4.a = arrayList;
            concurrentHashMap.put("api", cdnConfigItem4);
        }
        AllianceColdConfig.CdnConfigItem cdnConfigItem5 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("api");
        List<String> list = cdnConfigItem5 != null ? cdnConfigItem5.b : null;
        if (list == null || list.isEmpty()) {
            nd.d("NetIdcStore", "checkAndUpdateCdnDomainsConfig: API hosts using default config");
            AllianceColdConfig.CdnConfigItem cdnConfigItem6 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("api");
            if (cdnConfigItem6 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(a);
                Unit unit2 = Unit.INSTANCE;
                cdnConfigItem6.b = arrayList2;
            }
        }
        AllianceColdConfig.CdnConfigItem cdnConfigItem7 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("api");
        List<String> list2 = cdnConfigItem7 != null ? cdnConfigItem7.c : null;
        if (list2 == null || list2.isEmpty()) {
            nd.d("NetIdcStore", "checkAndUpdateCdnDomainsConfig: API cdn using default config");
            AllianceColdConfig.CdnConfigItem cdnConfigItem8 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("api");
            if (cdnConfigItem8 != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(b);
                Unit unit3 = Unit.INSTANCE;
                cdnConfigItem8.c = arrayList3;
            }
        }
        AllianceColdConfig.CdnConfigItem cdnConfigItem9 = (AllianceColdConfig.CdnConfigItem) concurrentHashMap.get("white");
        List<String> list3 = cdnConfigItem9 != null ? cdnConfigItem9.b : null;
        if (list3 == null || list3.isEmpty()) {
            nd.d("NetIdcStore", "checkAndUpdateCdnDomainsConfig: WHITE_HOST hosts using default config");
            AllianceColdConfig.CdnConfigItem cdnConfigItem10 = new AllianceColdConfig.CdnConfigItem();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(AppInfo.SDK_REGION_GLOBAL);
            Unit unit4 = Unit.INSTANCE;
            cdnConfigItem10.a = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add("ad-intl-web-beta.test.gifshow.com");
            cdnConfigItem10.b = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add("https://5rjmpws5csezv.akamaized.net/livelist.json");
            cdnConfigItem10.c = arrayList6;
            concurrentHashMap.put("white", cdnConfigItem10);
        }
        return mapA;
    }

    @NotNull
    public final Map<String, String> a() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        try {
            String strA = o8.a(CleanablePaths.SharedPreferencePath.SP_CONFIG, "net_idc_key_current_using", "");
            HashMap map = new HashMap();
            try {
                JSONObject jSONObject = new JSONObject(strA);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next, "");
                    if (TextUtils.isEmpty(strOptString) || TextUtils.equals(AbstractJsonLexerKt.NULL, strOptString)) {
                        strOptString = "";
                    }
                    map.put(next, strOptString);
                }
            } catch (JSONException unused) {
            }
            concurrentHashMap = new ConcurrentHashMap(map);
        } catch (Exception e) {
            nd.b("NetIdcStore", "readCurrentUsingHost error", e);
        }
        nd.a("NetIdcStore", "readCurrentUsingHost = " + concurrentHashMap);
        return concurrentHashMap;
    }
}
