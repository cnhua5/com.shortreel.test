package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.e0;
import com.kwai.network.framework.adCommon.model.config.AllianceColdConfig;
import com.kwai.network.library.base.constants.CleanablePaths;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class fr {
    public static final fr b = new fr();

    @NonNull
    public Map<String, AllianceSwitchModel.SwitchItemModel> a = new HashMap();

    public /* synthetic */ void d(AllianceSwitchModel allianceSwitchModel) {
        AllianceColdConfig allianceColdConfig;
        List<AllianceColdConfig.CdnConfigItem> list;
        nd.a("AllianceSwitchConfigManager", "writeConfigToSP");
        if (allianceSwitchModel == null || (allianceColdConfig = allianceSwitchModel.a) == null) {
            nd.a("AllianceSwitchConfigManager", "allianceSwitchModel.config is empty");
            return;
        }
        try {
            nd.a("AllianceSwitchConfigManager", "NetIdcStore saveWholeConfig :" + allianceColdConfig.toJson().toString());
            o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, AllianceColdConfig.KEY_SP_CONFIG, allianceColdConfig.toJson().toString());
            nd.a("AllianceSwitchConfigManager", "NetIdcStore saveWholeConfig success");
        } catch (Exception e) {
            nd.b("AllianceSwitchConfigManager", "NetIdcStore saveWholeConfig error", e);
        }
        AllianceColdConfig.CdnDomainsConfig cdnDomainsConfig = allianceSwitchModel.a.cdn_domains_config;
        if (cdnDomainsConfig == null || (list = cdnDomainsConfig.b) == null || list.isEmpty()) {
            nd.a("AllianceSwitchConfigManager", "NetIdcStore updateCdnDomainsConfig cdnDomainsConfig is empty");
            return;
        }
        try {
            nd.a("AllianceSwitchConfigManager", "NetIdcStore updateCdnDomainsConfig :" + cdnDomainsConfig.toJson().toString());
            o8.b(CleanablePaths.SharedPreferencePath.SP_CONFIG, AllianceColdConfig.KEY_SP_CONFIG_CDN_DOMAINS, cdnDomainsConfig.toJson().toString());
            nd.a("AllianceSwitchConfigManager", "NetIdcStore updateCdnDomainsConfig success");
        } catch (Exception e2) {
            nd.b("AllianceSwitchConfigManager", "NetIdcStore updateCdnDomainsConfig error", e2);
        }
    }

    public static /* synthetic */ void e(AllianceSwitchModel allianceSwitchModel) {
        nd.a("AllianceSwitchConfigManager", "writeSwitchToSP");
        if (allianceSwitchModel != null) {
            try {
                if (allianceSwitchModel.b != null) {
                    ArrayList arrayList = new ArrayList();
                    for (AllianceSwitchModel.SwitchItemWrap switchItemWrap : allianceSwitchModel.b) {
                        if (switchItemWrap == null || TextUtils.isEmpty(switchItemWrap.a)) {
                            nd.c("AllianceSwitchConfigManager", "saveAll: itemWrap为空，或者biz为空");
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            String str = switchItemWrap.a;
                            if (str != null && !str.equals("")) {
                                f.b(jSONObject, "biz", switchItemWrap.a);
                            }
                            f.a(jSONObject, "values", (List<?>) switchItemWrap.b);
                            String string = jSONObject.toString();
                            arrayList.add(switchItemWrap.a);
                            o8.b(CleanablePaths.SharedPreferencePath.SP_SWITCH, switchItemWrap.a, string);
                        }
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    o8.b(CleanablePaths.SharedPreferencePath.SP_SWITCH, "key_alliance_sp_switch_biz", jSONArray.toString());
                    return;
                }
            } catch (Exception e) {
                nd.b("AllianceSwitchConfigManager", "writeSwitchToSP error", e);
                return;
            }
        }
        nd.a("AllianceSwitchConfigManager", "allianceSwitchModel is empty");
    }

    public final void a(AllianceSwitchModel.SwitchItemWrap switchItemWrap) {
        if (switchItemWrap == null || switchItemWrap.b == null) {
            return;
        }
        try {
            nd.a("AllianceSwitchConfigManager", "updateCacheMap");
            for (AllianceSwitchModel.SwitchItemModel switchItemModel : switchItemWrap.b) {
                this.a.put(switchItemModel.a, switchItemModel);
            }
        } catch (Exception e) {
            nd.b("AllianceSwitchConfigManager", "updateCacheMap error", e);
        }
    }

    public final void b(@Nullable final AllianceSwitchModel allianceSwitchModel) {
        f.a(new Runnable() { // from class: com.kwai.network.a.OoO0OƌOoO0Oҏƌ
            @Override // java.lang.Runnable
            public final void run() {
                this.f13176oOOoooOOoo.d(allianceSwitchModel);
            }
        });
    }

    public final void c(@Nullable final AllianceSwitchModel allianceSwitchModel) {
        f.a(new Runnable() { // from class: com.kwai.network.a.OoOO0ƏOoOO0ҞƏ
            @Override // java.lang.Runnable
            public final void run() {
                fr.e(allianceSwitchModel);
            }
        });
    }

    public /* synthetic */ void b() {
        ir irVar = new ir();
        e8 requestCallback = new e8() { // from class: com.kwai.network.a.OoO0ƊOoO0јƊ
            @Override // com.kwai.network.a.e8
            public final void a(Object obj) {
                this.f13178oOooOoOooO.a((AllianceSwitchModel) obj);
            }
        };
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        nd.a("SwitchDataFetcher", "sendRequest");
        e0.c cVarA = irVar.a();
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        if (e0Var != null) {
            e0Var.a(cVarA, new hr(requestCallback, AllianceSwitchModel.class));
        }
    }

    @WorkerThread
    public synchronized void a(@Nullable AllianceSwitchModel allianceSwitchModel) {
        c(allianceSwitchModel);
        b(allianceSwitchModel);
    }

    public final void a() {
        nd.a("AllianceSwitchConfigManager", "refreshFromNetWork");
        Runnable runnable = new Runnable() { // from class: com.kwai.network.a.OoO0oƋOoO0oǯƋ
            @Override // java.lang.Runnable
            public final void run() {
                this.f13177oOOoooOOoo.b();
            }
        };
        g0 g0Var = (g0) ServiceManager.get(g0.class);
        Long lValueOf = g0Var != null ? Long.valueOf(g0Var.a((j0) v5.SWITCH_UPDATE_DELAY_TIME, 5000L)) : null;
        nd.a("SwitchKeyHelper", "getSwitchUpdateDelayTime:" + lValueOf);
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 5000L;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        h0 h0Var = (h0) ServiceManager.get(h0.class);
        if (h0Var != null) {
            h0Var.a(runnable, jLongValue);
        }
    }
}
