package com.bytedance.bdtracker;

import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000e¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/bytedance/applog/alink/model/BaseData;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Lorg/json/JSONObject;", "json", "", "initWithJson", "(Lorg/json/JSONObject;)V", "toJson", "()Lorg/json/JSONObject;", "", "toMap", "()Ljava/util/Map;", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public abstract class p {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOooOoOooO f8329oOooOoOooO = new oOooOoOooO(null);

    /* renamed from: com.bytedance.bdtracker.p$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {
        public /* synthetic */ oOooOoOooO(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final p m6977oOooOoOooO(JSONObject jSONObject, Class cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            if (jSONObject == null) {
                return null;
            }
            Object objNewInstance = cls.getConstructor(null).newInstance(null);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "clazz.getConstructor().newInstance()");
            p pVar = (p) objNewInstance;
            pVar.mo6935oOooooOooo(jSONObject);
            return pVar;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract JSONObject mo6934oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo6935oOooooOooo(JSONObject jSONObject);

    public String toString() {
        String string = mo6934oOooOoOooO().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "toJson().toString()");
        return string;
    }
}
