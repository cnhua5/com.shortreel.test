package com.kwai.network.a;

import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ib implements y {
    @Override // com.kwai.network.a.y
    public void a(@Nullable Object obj, @NotNull String dataTypeKey, @Nullable Function1<? super JSONObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(dataTypeKey, "dataTypeKey");
        wa waVar = new wa(obj, dataTypeKey, function1);
        HashMap map = waVar.a.f13338O000oO000o;
        CheckPointRuleMap checkPointRuleMap = map != null ? (CheckPointRuleMap) map.get(waVar.c) : null;
        HashMap map2 = waVar.a.f13339oOOoooOOoo;
        if (checkPointRuleMap == null) {
            nd.a("AdDataMonitor", "unknown dataType");
            return;
        }
        Random random = jb.a;
        if (jb.a.nextFloat() <= checkPointRuleMap.f13337oOOoooOOoo) {
            f.a(new va(waVar, map2, checkPointRuleMap));
            return;
        }
        nd.a("AdDataMonitor", waVar.c + " not hit data monitor");
    }
}
