package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p3 {
    public final String a;
    public final o3 b;
    public final r3 c;
    public final String d;
    public final q3 e;
    public final JSONObject f;
    public final JSONObject g;
    public final String h;
    public final long i = System.currentTimeMillis();
    public final long j;
    public final float k;

    public static class a {
        public static long k;
        public static long l;
        public final String a;
        public o3 b;
        public r3 c;
        public String d;
        public q3 e;
        public JSONObject f;
        public JSONObject g;
        public String h;
        public long i;
        public float j = 1.0f;

        public a(@NonNull String str) {
            this.a = str;
        }

        public p3 a() {
            if (n3.a().d) {
                if (TextUtils.isEmpty(this.a) || TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.h)) {
                    throw new IllegalArgumentException("param is error, please check it");
                }
                if (n3.a().e) {
                    String str = this.h;
                    if (!(TextUtils.isEmpty(str) ? false : Pattern.matches("^[a-zA-Z0-9_]{1,64}$", str))) {
                        throw new IllegalArgumentException("event_id format error, please check it");
                    }
                }
            } else {
                if (TextUtils.isEmpty(this.a) || TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.h)) {
                    return null;
                }
                if (n3.a().e) {
                    String str2 = this.h;
                    if (!(TextUtils.isEmpty(str2) ? false : Pattern.matches("^[a-zA-Z0-9_]{1,64}$", str2))) {
                        return null;
                    }
                }
            }
            if (n3.a().c != null) {
                this.g = n3.a().c;
            }
            return new p3(this);
        }
    }

    public p3(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.j = aVar.i;
        this.k = aVar.j;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "index", this.j);
        f.b(jSONObject, "event_id", this.h);
        try {
            jSONObject.put("ratio", this.k);
        } catch (Throwable unused) {
        }
        f.a(jSONObject, "client_time", this.i);
        o3 o3Var = this.b;
        if (o3Var != null) {
            f.b(jSONObject, "biz", o3Var.a);
        }
        r3 r3Var = this.c;
        if (r3Var != null) {
            f.b(jSONObject, "sub_biz", r3Var.a);
        }
        f.b(jSONObject, ITTVideoEngineEventSource.KEY_TAG, this.d);
        q3 q3Var = this.e;
        if (q3Var != null) {
            f.b(jSONObject, "type", q3Var.a);
        }
        JSONObject jSONObject2 = this.f;
        if (jSONObject2 != null) {
            f.a(jSONObject, "msg", jSONObject2);
        }
        JSONObject jSONObject3 = this.g;
        if (jSONObject3 != null) {
            f.a(jSONObject, "extra_param", jSONObject3);
        }
        return jSONObject.toString();
    }
}
