package com.apm.insight.d;

import android.content.Context;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.b.h;
import com.apm.insight.e;
import com.apm.insight.k.d;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.m;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a {
    public String a;
    public long b;

    /* renamed from: com.apm.insight.d.a$1 */
    public static class AnonymousClass1 implements Runnable {
        private /* synthetic */ long a;
        private /* synthetic */ String b;
        private /* synthetic */ Map c;
        private /* synthetic */ Map d;
        private /* synthetic */ Map e;
        private /* synthetic */ h.a f;

        public AnonymousClass1(long j, String str, Map map, Map map2, Map map3, h.a aVar) {
            j = j;
            str = str;
            map = map;
            map = map2;
            map = map3;
            aVar = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Context contextG = e.g();
                long j = j;
                String str = str;
                com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                aVar.a("is_dart", (Object) 1);
                aVar.a("crash_time", Long.valueOf(j));
                aVar.a("process_name", (Object) com.apm.insight.l.a.b());
                aVar.a("data", (Object) str);
                com.apm.insight.l.a.a(contextG, aVar.c());
                com.apm.insight.entity.a aVarA = f.a().a(CrashType.DART, aVar);
                if (map != null) {
                    JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("custom");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject, (Map<? extends String, ? extends String>) map);
                    aVarA.a("custom", jSONObjectOptJSONObject);
                }
                if (map != null) {
                    JSONObject jSONObjectOptJSONObject2 = aVarA.c().optJSONObject("custom_long");
                    if (jSONObjectOptJSONObject2 == null) {
                        jSONObjectOptJSONObject2 = new JSONObject();
                    }
                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, (Map<? extends String, ? extends String>) map);
                    aVarA.a("custom_long", jSONObjectOptJSONObject2);
                }
                if (map != null) {
                    JSONObject jSONObjectOptJSONObject3 = aVarA.c().optJSONObject("filters");
                    if (jSONObjectOptJSONObject3 == null) {
                        jSONObjectOptJSONObject3 = new JSONObject();
                        aVarA.a("filters", jSONObjectOptJSONObject3);
                    }
                    com.apm.insight.entity.a.a(jSONObjectOptJSONObject3, (Map<? extends String, ? extends String>) map);
                }
                d.a().a(aVarA.c());
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable h.a aVar) {
        a(str, map, map2, null, aVar);
    }

    public static a b(String str) {
        a aVar = new a();
        aVar.a = str;
        aVar.b = System.currentTimeMillis();
        return aVar;
    }

    public static void a(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable h.a aVar) {
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.d.a.1
                private /* synthetic */ long a;
                private /* synthetic */ String b;
                private /* synthetic */ Map c;
                private /* synthetic */ Map d;
                private /* synthetic */ Map e;
                private /* synthetic */ h.a f;

                public AnonymousClass1(long j, String str2, Map map4, Map map22, Map map32, h.a aVar2) {
                    j = j;
                    str = str2;
                    map = map4;
                    map = map22;
                    map = map32;
                    aVar = aVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Context contextG = e.g();
                        long j = j;
                        String str2 = str;
                        com.apm.insight.entity.a aVar2 = new com.apm.insight.entity.a();
                        aVar2.a("is_dart", (Object) 1);
                        aVar2.a("crash_time", Long.valueOf(j));
                        aVar2.a("process_name", (Object) com.apm.insight.l.a.b());
                        aVar2.a("data", (Object) str2);
                        com.apm.insight.l.a.a(contextG, aVar2.c());
                        com.apm.insight.entity.a aVarA = f.a().a(CrashType.DART, aVar2);
                        if (map != null) {
                            JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("custom");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            com.apm.insight.entity.a.a(jSONObjectOptJSONObject, (Map<? extends String, ? extends String>) map);
                            aVarA.a("custom", jSONObjectOptJSONObject);
                        }
                        if (map != null) {
                            JSONObject jSONObjectOptJSONObject2 = aVarA.c().optJSONObject("custom_long");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            com.apm.insight.entity.a.a(jSONObjectOptJSONObject2, (Map<? extends String, ? extends String>) map);
                            aVarA.a("custom_long", jSONObjectOptJSONObject2);
                        }
                        if (map != null) {
                            JSONObject jSONObjectOptJSONObject3 = aVarA.c().optJSONObject("filters");
                            if (jSONObjectOptJSONObject3 == null) {
                                jSONObjectOptJSONObject3 = new JSONObject();
                                aVarA.a("filters", jSONObjectOptJSONObject3);
                            }
                            com.apm.insight.entity.a.a(jSONObjectOptJSONObject3, (Map<? extends String, ? extends String>) map);
                        }
                        d.a().a(aVarA.c());
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        a(str, null, null, null);
    }
}
