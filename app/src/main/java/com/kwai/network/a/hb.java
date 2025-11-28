package com.kwai.network.a;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.kwai.network.a.kb;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00016Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012$\b\u0002\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0019\u0010 \u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J!\u0010'\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010*R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010,\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R0\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010/R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/kwai/network/library/datamonitor/ConditionScript;", "", "mOriginData", "Ljava/util/HashMap;", "", "Lcom/kwai/network/library/datamonitor/bean/CheckPointRuleMap;", "Lkotlin/collections/HashMap;", "mCommonRules", "Lkotlin/Function3;", "Lorg/json/JSONObject;", "", "mOnErrorDetected", "<init>", "(Ljava/lang/Object;Ljava/util/HashMap;Lkotlin/jvm/functions/Function3;)V", "fieldChain", "ruleName", "", "checkByRule", "(Ljava/lang/Object;Ljava/lang/Object;)I", "", "checkContains", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "script", "Lcom/kwai/network/library/datamonitor/ScriptResult;", "executeScript", "(Ljava/lang/String;)Lcom/kwai/network/library/datamonitor/ScriptResult;", TypedValues.AttributesType.S_TARGET, "isNullOrEmpty", "(Ljava/lang/Object;)Z", "timeStart", "timeEnd", "isTimeNotValid", "isUrlNotValid", "log", "(Ljava/lang/String;)V", "key", "value", "record", "(Ljava/lang/String;Ljava/lang/String;)V", "visit", "(Ljava/lang/String;Z)Ljava/lang/Object;", "recordName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Ljava/util/HashMap;", "mJson", "Lorg/json/JSONObject;", "Lkotlin/jvm/functions/Function3;", "Ljava/lang/Object;", "Lcom/kwai/network/library/neo/TokenFactory;", "mTokenFactory$delegate", "Lkotlin/Lazy;", "getMTokenFactory", "()Lcom/kwai/network/library/neo/TokenFactory;", "mTokenFactory", "Companion", "dataMonitor_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class hb {
    public final JSONObject a = new JSONObject();
    public final Lazy b = LazyKt.lazy(new a());
    public final Object c;
    public final HashMap<String, CheckPointRuleMap> d;
    public final Function3<String, JSONObject, JSONObject, Unit> e;

    public static final class a extends Lambda implements Function0<qi> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public qi invoke() {
            qi qiVar = new qi(qi.d);
            qiVar.a(new ya("log", 1, this));
            qiVar.a(new za("visit", 1, this));
            qiVar.a(new ab("callOn", 2, this));
            qiVar.a(new bb("isNullOrEmpty", 1, this));
            qiVar.a(new cb("record", 2, this));
            qiVar.a(new db("checkByRule", 2, this));
            qiVar.a(new eb("isTimeNotValid", 2, this));
            qiVar.a(new fb("contains", 2, this));
            qiVar.a(new gb("isUrlNotValid", 1, this));
            return qiVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hb(@Nullable Object obj, @Nullable HashMap<String, CheckPointRuleMap> map, @Nullable Function3<? super String, ? super JSONObject, ? super JSONObject, Unit> function3) {
        this.c = obj;
        this.d = map;
        this.e = function3;
    }

    public static /* synthetic */ Object a(hb hbVar, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        return hbVar.a(str, z);
    }

    public static final /* synthetic */ boolean b(hb hbVar, Object obj, Object obj2) {
        hbVar.getClass();
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        String str3 = str2 != null ? str2 : "";
        Object objA = hbVar.a(str, true);
        if (!(objA instanceof Long)) {
            objA = null;
        }
        Long l = (Long) objA;
        if (l != null) {
            long jLongValue = l.longValue();
            Object objA2 = hbVar.a(str3, true);
            Long l2 = (Long) (objA2 instanceof Long ? objA2 : null);
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jLongValue <= jCurrentTimeMillis && jLongValue2 >= jCurrentTimeMillis) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final /* synthetic */ boolean a(hb hbVar, Object obj, Object obj2) throws JSONException {
        HashMap<String, CheckPointRuleMap> map;
        CheckPointRuleMap checkPointRuleMap;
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
        Object objA = hbVar.a(str2 != null ? str2 : "", true);
        if (hbVar.a(objA) || (map = hbVar.d) == null || (checkPointRuleMap = map.get(str)) == null) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(checkPointRuleMap, "mCommonRules?.get(rule) ?: return false");
        JSONObject isNotEmpty = xa.a(new xa(null, hbVar.d), objA, checkPointRuleMap, null, 4);
        Intrinsics.checkNotNullParameter(isNotEmpty, "$this$isNotEmpty");
        if (isNotEmpty.length() == 0) {
            return false;
        }
        aa.a(hbVar.a, isNotEmpty);
        return true;
    }

    public final boolean b(Object obj) {
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        Object objA = a(str, true);
        String str2 = (String) (objA instanceof String ? objA : null);
        if (str2 != null) {
            return !(str2.length() != 0 && (aa.b(str2) || aa.c(str2)));
        }
        return true;
    }

    @NotNull
    public final kb a(@Nullable String str) {
        this.a.put("script", str);
        if (str != null && str.length() != 0) {
            li liVar = new li();
            liVar.a = this.c;
            try {
                Object objA = ki.b.a(new ri(str, 0, str.length(), (qi) this.b.getValue()), "eval").a(liVar, "eval");
                if (!Intrinsics.areEqual(objA, (Object) 1) && !Intrinsics.areEqual(objA, Boolean.TRUE)) {
                    nd.a("ConditionScript", "script:" + str + " misMatch");
                    return new kb.b(this.a);
                }
                nd.a("ConditionScript", "script:" + str + " result match");
                return new kb.a(this.a);
            } catch (Exception e) {
                e.printStackTrace();
                nd.c("ConditionScript", "executeNeoDsl " + e);
                return new kb.a(this.a);
            }
        }
        nd.a("ConditionScript", "not set jsScript so as success");
        return new kb.a(this.a);
    }

    public final boolean a(Object obj) {
        if ((obj instanceof String) && StringsKt.contains$default((CharSequence) obj, (CharSequence) com.thinkup.core.common.n.mo.on0, false, 2, (Object) null)) {
            obj = a((String) obj, true);
        }
        if (obj != null) {
            if (obj instanceof String) {
                if (((CharSequence) obj).length() == 0) {
                }
            } else {
                if (obj instanceof List) {
                    return ((List) obj).isEmpty();
                }
                if (obj instanceof Map) {
                    return ((Map) obj).isEmpty();
                }
                if (obj instanceof Set) {
                    return ((Set) obj).isEmpty();
                }
                if (obj instanceof Long) {
                    return Intrinsics.areEqual(obj, (Object) 0L);
                }
                if (obj instanceof Integer) {
                    return Intrinsics.areEqual(obj, (Object) 0);
                }
            }
            return false;
        }
        return true;
    }

    public final Object a(String str, boolean z) {
        nd.a("ConditionScript", str + " find value is start");
        Object obj = this.c;
        Object objB = obj != null ? aa.b(obj, str) : null;
        if (z) {
            String string = objB != null ? objB.toString() : null;
            JSONObject jSONObject = this.a;
            if (string == null) {
                string = "";
            }
            jSONObject.put(str, string);
        }
        nd.a("ConditionScript", str + " find value is " + objB);
        return objB;
    }
}
