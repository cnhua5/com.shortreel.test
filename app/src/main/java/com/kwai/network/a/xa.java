package com.kwai.network.a;

import com.kwai.network.a.kb;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import com.kwai.network.library.datamonitor.bean.VersionRule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class xa {
    public final Function3<String, JSONObject, JSONObject, Unit> a;
    public final HashMap<String, CheckPointRuleMap> b;

    /* JADX WARN: Multi-variable type inference failed */
    public xa(@Nullable Function3<? super String, ? super JSONObject, ? super JSONObject, Unit> function3, @Nullable HashMap<String, CheckPointRuleMap> map) {
        this.a = function3;
        this.b = map;
    }

    public final int a(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return 1;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{com.thinkup.core.common.n.mo.on0}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{com.thinkup.core.common.n.mo.on0}, false, 0, 6, (Object) null);
        int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
        int i = 0;
        while (i < iMax) {
            int iJ = i < listSplit$default.size() ? f.j((String) listSplit$default.get(i)) : 0;
            int iJ2 = i < listSplit$default2.size() ? f.j((String) listSplit$default2.get(i)) : 0;
            if (iJ != iJ2) {
                return iJ > iJ2 ? 1 : -1;
            }
            i++;
        }
        return 0;
    }

    public final JSONObject a(List<? extends JSONObject> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JSONObject isNotEmpty = (JSONObject) obj;
            if (isNotEmpty != null) {
                Intrinsics.checkNotNullParameter(isNotEmpty, "$this$isNotEmpty");
                if (isNotEmpty.length() != 0) {
                    jSONObject.put("Object" + i, isNotEmpty);
                }
            }
            i = i2;
        }
        return jSONObject;
    }

    public static /* synthetic */ JSONObject a(xa xaVar, Object obj, CheckPointRuleMap ruleMap, JSONObject jSONObject, int i) {
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        xaVar.getClass();
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
        if (obj == null) {
            return new JSONObject();
        }
        if (obj instanceof Collection) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Collection) obj) {
                nd.a("ConditionDataParser", "start parseDataObject data:" + obj2);
                arrayList.add(xaVar.a(obj2, ruleMap, jSONObject));
                nd.a("ConditionDataParser", "end parseDataObject data:" + obj2);
            }
            return xaVar.a(arrayList);
        }
        return xaVar.a(obj, ruleMap, jSONObject);
    }

    public final JSONObject a(Object obj, CheckPointRuleMap checkPointRuleMap, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        StringBuilder sb;
        if (obj == null) {
            return new JSONObject();
        }
        ArrayList<JSONObject> arrayList = new ArrayList();
        HashMap map = checkPointRuleMap.f13336O00ooO00oo;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = checkPointRuleMap.f13335O000oO000o;
                JSONObject jSONObject3 = null;
                if (str.length() > 0) {
                    jSONObject2 = new hb(obj, null, null).a(str).a;
                    jSONObject2.remove("script");
                    aa.a(jSONObject2, jSONObject);
                } else {
                    jSONObject2 = jSONObject;
                }
                String str2 = (String) entry.getKey();
                ReportCheckDataRule reportCheckDataRule = (ReportCheckDataRule) entry.getValue();
                nd.a("ConditionDataParser", "start verify:" + obj + ", script:" + reportCheckDataRule.f13343oOOoooOOoo);
                Random random = jb.a;
                if (jb.a.nextFloat() <= reportCheckDataRule.f13340O000oO000o) {
                    VersionRule versionRule = reportCheckDataRule.f13342O0O0oO0O0o;
                    if (versionRule == null || (a("", versionRule.f13345oOOoooOOoo) >= 0 && a(versionRule.f13344O000oO000o, "") >= 0)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        kb kbVarA = new hb(obj, this.b, this.a).a(reportCheckDataRule.f13343oOOoooOOoo);
                        if ((kbVarA instanceof kb.b) || reportCheckDataRule.f13341O00ooO00oo) {
                            nd.a("ConditionDataParser", "end verify MisMatch");
                        } else {
                            jSONObject3 = new JSONObject();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                            jSONObject4.put("script_value", kbVarA.a);
                            nd.a("ConditionDataParser", "end verify Match:" + jSONObject4);
                            Function3<String, JSONObject, JSONObject, Unit> function3 = this.a;
                            if (function3 != null) {
                                function3.invoke(str2, jSONObject2, jSONObject4);
                            }
                            Unit unit = Unit.INSTANCE;
                            jSONObject3.put(str2, jSONObject4);
                        }
                        arrayList.add(jSONObject3);
                    } else {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append(" not in version control");
                    }
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(" not hit data monitor");
                }
                nd.a("ConditionDataParser", sb.toString());
                arrayList.add(jSONObject3);
            }
        }
        nd.a("ConditionDataParser", "start mergeResult");
        JSONObject jSONObject5 = new JSONObject();
        for (JSONObject jSONObject6 : arrayList) {
            if (jSONObject6 != null) {
                aa.a(jSONObject5, jSONObject6);
            }
        }
        nd.a("ConditionDataParser", "end mergeResult :" + jSONObject5);
        return jSONObject5;
    }
}
