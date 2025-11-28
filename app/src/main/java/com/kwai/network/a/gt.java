package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.framework.adCommon.model.config.NeoDslConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class gt {
    static {
        new ConcurrentHashMap();
    }

    @JvmStatic
    @NotNull
    public static final HashMap<String, String> a() {
        String str;
        String str2;
        StringBuilder sb;
        String str3;
        HashMap<String, String> map = new HashMap<>();
        x xVar = (x) ServiceManager.get(x.class);
        List<NeoDslConfig> list = xVar != null ? (List) xVar.h() : null;
        if (list != null) {
            for (NeoDslConfig neoDslConfig : list) {
                try {
                    String str4 = neoDslConfig.key;
                    if (str4 != null && str4.length() != 0 && (str = neoDslConfig.value) != null && str.length() != 0 && (str2 = neoDslConfig.min_sdk_version) != null && str2.length() != 0) {
                        String str5 = neoDslConfig.min_sdk_version;
                        Intrinsics.checkNotNullExpressionValue(str5, "neoDslConfig.min_sdk_version");
                        if (f.h(str5)) {
                            Random random = g6.a;
                            if (g6.a.nextFloat() <= neoDslConfig.sampling_rate) {
                                String str6 = neoDslConfig.key;
                                Intrinsics.checkNotNullExpressionValue(str6, "neoDslConfig.key");
                                String str7 = neoDslConfig.value;
                                Intrinsics.checkNotNullExpressionValue(str7, "neoDslConfig.value");
                                map.put(str6, str7);
                                sb = new StringBuilder();
                                sb.append("get NeoTask:");
                                sb.append(neoDslConfig.key);
                                sb.append('=');
                                str3 = neoDslConfig.value;
                            } else {
                                sb = new StringBuilder();
                                sb.append("skip NeoTask by rate: ");
                                str3 = neoDslConfig.key;
                            }
                        } else {
                            sb = new StringBuilder();
                            sb.append("skip NeoTask by version: ");
                            str3 = neoDslConfig.key;
                        }
                        sb.append(str3);
                        nd.a("NeoKSwitchHelper", sb.toString());
                    }
                } catch (Throwable th) {
                    nd.a("NeoKSwitchHelper", "getNeoKSwitchTasks: ", th);
                }
            }
        }
        nd.a("NeoKSwitchHelper", "getNeoKSwitchTasks: " + map.size());
        return map;
    }
}
