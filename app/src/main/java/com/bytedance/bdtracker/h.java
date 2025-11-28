package com.bytedance.bdtracker;

import android.content.Context;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.store.kv.IKVStore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.AbstractC6276oO0ooO0o;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/bytedance/applog/alink/ALinkCache;", "", "Lcom/bytedance/applog/InitConfig;", com.thinkup.expressad.foundation.on.on.o.m.nno, "Landroid/content/Context;", "context", "", "spName", "<init>", "(Lcom/bytedance/applog/InitConfig;Landroid/content/Context;Ljava/lang/String;)V", "Lcom/bytedance/applog/alink/model/BaseData;", "T", "key", "Ljava/lang/Class;", "clazz", "getData", "(Ljava/lang/String;Ljava/lang/Class;)Lcom/bytedance/applog/alink/model/BaseData;", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "data", "", "expireTs", "", "putData", "(Ljava/lang/String;Lcom/bytedance/applog/alink/model/BaseData;J)V", "value", "putString", "(Ljava/lang/String;Ljava/lang/String;J)V", "Lcom/bytedance/applog/store/kv/IKVStore;", "aLinkKVStore$delegate", "Lkotlin/Lazy;", "getALinkKVStore", "()Lcom/bytedance/applog/store/kv/IKVStore;", "aLinkKVStore", "Companion", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final /* synthetic */ KProperty[] f8202oOooooOooo = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(h.class), "aLinkKVStore", "getALinkKVStore()Lcom/bytedance/applog/store/kv/IKVStore;"))};

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Lazy f8203oOooOoOooO;

    /* renamed from: com.bytedance.bdtracker.h$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends Lambda implements Function0 {
        public final /* synthetic */ InitConfig a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(InitConfig initConfig, Context context, String str) {
            super(0);
            this.a = initConfig;
            this.b = context;
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return AbstractC6276oO0ooO0o.m16578oOooooOooo(this.a, this.b, this.c);
        }
    }

    public h(InitConfig initConfig, Context context, String str) {
        this.f8203oOooOoOooO = LazyKt.lazy(new oOooOoOooO(initConfig, context, str));
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m6924oOOoooOOoo(String str, String str2, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", str2);
        jSONObject.put("expire_ts", j != -1 ? System.currentTimeMillis() + j : -1L);
        m6926oOooOoOooO().putString(str, jSONObject.toString());
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String m6925oOoOoOoO(String str) {
        try {
            String string = m6926oOooOoOooO().getString(str, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                long jOptLong = jSONObject.optLong("expire_ts");
                if (jOptLong != -1 && (jOptLong <= 0 || System.currentTimeMillis() >= jOptLong)) {
                    m6926oOooOoOooO().remove(str);
                }
                return jSONObject.optString("data");
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final IKVStore m6926oOooOoOooO() {
        Lazy lazy = this.f8203oOooOoOooO;
        KProperty kProperty = f8202oOooooOooo[0];
        return (IKVStore) lazy.getValue();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p m6927oOooooOooo(String str, Class cls) {
        try {
            String string = m6926oOooOoOooO().getString(str, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                long jOptLong = jSONObject.optLong("expire_ts");
                if (jOptLong != -1 && (jOptLong <= 0 || System.currentTimeMillis() >= jOptLong)) {
                    m6926oOooOoOooO().remove(str);
                }
                return p.f8329oOooOoOooO.m6977oOooOoOooO(jSONObject, cls);
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
