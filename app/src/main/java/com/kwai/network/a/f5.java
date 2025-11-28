package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;
import p272oOOoOO.oOoOoOoO;

/* loaded from: classes6.dex */
public final class f5 extends Lambda implements Function1<oOoOoOoO, Unit> {
    public final /* synthetic */ g5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(g5 g5Var) {
        super(1);
        this.a = g5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(oOoOoOoO oooooooo) throws JSONException {
        oOoOoOoO it = oooooooo;
        Intrinsics.checkNotNullParameter(it, "it");
        h5.a.b(this.a.b, "reward request failed code = " + it.m18116oOooOoOooO() + " msg = " + it.m18117oOooooOooo());
        String str = this.a.b;
        String strM18117oOooooOooo = it.m18117oOooooOooo();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 0);
        jSONObject.put("has_riaid", 0);
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        jSONObject.put("original_host", e0Var != null ? e0Var.a() : null);
        if (strM18117oOooooOooo != null) {
            jSONObject.put("msg", strM18117oOooooOooo);
        }
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        jSONObject.put("creative_id", 0L);
        ((ja) ia.b).a("alliance_request_finish", jSONObject);
        this.a.d.m2773oOooOoOooO().onAdLoadFailed(this.a.b, it);
        return Unit.INSTANCE;
    }
}
