package com.bytedance.bdtracker;

import com.bytedance.applog.log.LoggerImpl;
import kotlin.Metadata;
import org.json.JSONObject;
import p186o00o0o00o0.InterfaceC6311ooOOooOO;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0010J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/bytedance/applog/monitor/model/BaseTrace;", "Lcom/bytedance/applog/monitor/model/BaseAggregation;", "", "category", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "getTraceParams", "()Lorg/json/JSONObject;", "params", "", "loadParams", "(Lorg/json/JSONObject;)V", "name", "", "value", "()Ljava/lang/Object;", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public interface t2 extends InterfaceC6311ooOOooOO {

    /* renamed from: com.bytedance.bdtracker.t2$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static JSONObject m6978oOooOoOooO(t2 t2Var) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("metrics_category", t2Var.e());
                jSONObject.put("metrics_name", t2Var.b());
                jSONObject.put("metrics_value", t2Var.g());
                t2Var.a(jSONObject);
                return jSONObject;
            } catch (Throwable th) {
                LoggerImpl.global().error("JSON handle failed", th, new Object[0]);
                return jSONObject;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static void m6979oOooooOooo(JSONObject jSONObject) {
        }
    }

    void a(JSONObject jSONObject);

    String b();

    JSONObject d();

    String e();

    Object g();
}
