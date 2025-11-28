package com.kwai.network.a;

import com.kwai.network.a.gs;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class fs implements gs.b {
    public final /* synthetic */ Map.Entry a;
    public final /* synthetic */ JSONObject b;

    public fs(gs gsVar, Map.Entry entry, JSONObject jSONObject) {
        this.a = entry;
        this.b = jSONObject;
    }

    public void a() {
        nd.a("Neo-KwaiCollector", "sideload success: " + ((String) this.a.getKey()));
        f.a(this.b, "success", 1);
        JSONObject msg = this.b;
        Intrinsics.checkNotNullParameter("ad_neo_dsl_load_finish", "key");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ja) ia.g).a("ad_neo_dsl_load_finish", msg);
    }
}
