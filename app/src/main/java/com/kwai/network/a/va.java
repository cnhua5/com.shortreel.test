package com.kwai.network.a;

import android.util.Log;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class va implements Runnable {
    public final /* synthetic */ wa a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ CheckPointRuleMap c;

    public static final /* synthetic */ class a extends FunctionReferenceImpl implements Function3<String, JSONObject, JSONObject, Unit> {
        public a(wa waVar) {
            super(3, waVar, wa.class, "onErrorDetected", "onErrorDetected(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit invoke(String str, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            String p1 = str;
            JSONObject p3 = jSONObject2;
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p3, "p3");
            wa.a((wa) this.receiver, p1, jSONObject, p3);
            return Unit.INSTANCE;
        }
    }

    public va(wa waVar, HashMap map, CheckPointRuleMap checkPointRuleMap) {
        this.a = waVar;
        this.b = map;
        this.c = checkPointRuleMap;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Object objM14000constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            nd.a("AdDataMonitor", "result:" + xa.a(new xa(new a(this.a), this.b), this.a.b, this.c, null, 4));
            objM14000constructorimpl = Result.m14000constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM14000constructorimpl = Result.m14000constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM14003exceptionOrNullimpl = Result.m14003exceptionOrNullimpl(objM14000constructorimpl);
        if (thM14003exceptionOrNullimpl != null) {
            wa waVar = this.a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.thinkup.expressad.foundation.o0.on.mo, String.valueOf(thM14003exceptionOrNullimpl));
            jSONObject.put("stack_trace", Log.getStackTraceString(thM14003exceptionOrNullimpl));
            Unit unit = Unit.INSTANCE;
            wa.a(waVar, "catch_exception", null, jSONObject);
        }
    }
}
