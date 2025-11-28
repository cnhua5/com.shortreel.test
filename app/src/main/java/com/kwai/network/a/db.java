package com.kwai.network.a;

import com.kwai.network.a.hb;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class db extends ni {
    public final /* synthetic */ hb.a g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(String str, int i, hb.a aVar) {
        super(str, i, 0, 4);
        this.g0 = aVar;
    }

    @Override // com.kwai.network.a.ni, com.kwai.network.a.oi
    @NotNull
    public Object a(@Nullable li liVar, @Nullable Object obj, @Nullable Object obj2) throws JSONException {
        CheckPointRuleMap checkPointRuleMap;
        hb hbVar = hb.this;
        hbVar.getClass();
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str = (String) obj2;
        if (str == null) {
            str = "";
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str2 = (String) obj;
        String str3 = str2 != null ? str2 : "";
        int i = 1;
        Object objA = hbVar.a(str3, true);
        if (!hbVar.a(objA)) {
            HashMap<String, CheckPointRuleMap> map = hbVar.d;
            if (map != null && (checkPointRuleMap = map.get(str)) != null) {
                Intrinsics.checkNotNullExpressionValue(checkPointRuleMap, "mCommonRules?.get(rule) ?: return RESULT_MISMATCH");
                nd.a("ConditionScript", "start parseData");
                aa.a(hbVar.a, xa.a(new xa(hbVar.e, hbVar.d), objA, checkPointRuleMap, null, 4));
                nd.a("ConditionScript", "end parseData");
            }
            i = 0;
        }
        return Integer.valueOf(i);
    }
}
