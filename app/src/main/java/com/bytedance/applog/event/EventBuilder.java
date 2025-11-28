package com.bytedance.applog.event;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import org.json.JSONException;
import org.json.JSONObject;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.O0O0oO0O0o;

/* loaded from: classes3.dex */
public class EventBuilder {
    public final C6210OOo0OOo0 a;
    public String b;
    public String c;
    public JSONObject d;

    public EventBuilder(@NonNull C6210OOo0OOo0 c6210OOo0OOo0) {
        this.a = c6210OOo0OOo0;
    }

    public EventBuilder addParam(@NonNull String str, @Nullable Object obj) throws JSONException {
        if (this.d == null) {
            this.d = new JSONObject();
        }
        try {
            this.d.put(str, obj);
            return this;
        } catch (JSONException e) {
            e.printStackTrace();
            return this;
        }
    }

    public C2762oOooOoOooO build() {
        String str = this.a.f16547O0o0oO0o0o;
        String str2 = this.b;
        JSONObject jSONObject = this.d;
        C2762oOooOoOooO c2762oOooOoOooO = new C2762oOooOoOooO(str, str2, false, jSONObject != null ? jSONObject.toString() : null, 0);
        c2762oOooOoOooO.f16483O0o0oO0o0o = this.c;
        this.a.f16562OoO0OOoO0O.debug(4, "EventBuilder build: {}", c2762oOooOoOooO);
        return c2762oOooOoOooO;
    }

    public EventBuilder setAbSdkVersion(@Nullable String str) {
        this.c = str;
        return this;
    }

    public EventBuilder setEvent(@NonNull String str) {
        this.b = str;
        return this;
    }

    public void track() {
        C2762oOooOoOooO c2762oOooOoOooOBuild = build();
        IAppLogLogger iAppLogLogger = this.a.f16562OoO0OOoO0O;
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("EventBuilder track: ");
        sbM16348oOooooOooo.append(this.b);
        iAppLogLogger.debug(4, sbM16348oOooooOooo.toString(), new Object[0]);
        this.a.receive(c2762oOooOoOooOBuild);
    }
}
