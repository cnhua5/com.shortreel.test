package com.kwai.network.a;

import android.text.TextUtils;
import com.kwai.network.a.e0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ir {
    public final e0.c a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> mapA = l6.a(CollectionsKt.emptyList(), i6.a.a(""), null);
        Intrinsics.checkNotNullExpressionValue(mapA, "ParamsHelper.buildCommon…ackId.generate(\"\"), null)");
        linkedHashMap.putAll(mapA);
        n6 rewardRequest = new n6();
        rewardRequest.d = r6.b;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey())) {
                rewardRequest.c.put((String) entry.getKey(), entry.getValue());
            }
        }
        Intrinsics.checkNotNullExpressionValue(rewardRequest, "rewardRequest");
        return rewardRequest;
    }
}
