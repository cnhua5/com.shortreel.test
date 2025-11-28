package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.e0;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public abstract class dv {
    public final JSONArray a = new JSONArray();
    public final String b;

    public class a extends e0.a<String> {
        public a(Class cls) {
            super(cls);
        }

        @Override // com.kwai.network.a.e0.b
        public void a(e0.c cVar, Exception exc, @NonNull e0.b.a aVar) {
            nd.b("ReportNetwork", "自定义埋点上报失败 errCode：" + aVar.a, exc);
            dv.this.a(aVar.a, "自定义埋点上报失败");
        }

        @Override // com.kwai.network.a.e0.b
        public void a(e0.c cVar, Object obj, @NonNull e0.b.a aVar) {
            nd.a("ReportNetwork", "定义埋点上报成功" + dv.this.a);
            dv.this.a();
        }
    }

    public dv(String str) {
        this.b = str;
    }

    public abstract void a();

    public abstract void a(int i, String str);

    public void a(@NonNull List<yu> list) {
        if (list.isEmpty()) {
            return;
        }
        for (yu yuVar : list) {
            if (yuVar != null && !yuVar.a()) {
                this.a.put(yuVar.b);
            }
        }
        b();
    }

    public final void b() {
        n6 n6Var = new n6();
        n6Var.d = this.b;
        n6Var.c.put("eventList", this.a);
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        if (e0Var != null) {
            e0Var.a(n6Var, new a(String.class));
        } else {
            nd.c("ReportNetwork", "自定义埋点上报失败  INetworkService 未注册");
            a(0, "INetworkService 未注册");
        }
    }
}
