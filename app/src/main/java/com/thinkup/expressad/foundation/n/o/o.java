package com.thinkup.expressad.foundation.n.o;

import com.thinkup.expressad.foundation.on.o.o0;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private o0 o;

    /* renamed from: com.thinkup.expressad.foundation.n.o.o$o, reason: collision with other inner class name */
    public static class C0569o {
        private static o o = new o(0);

        private C0569o() {
        }
    }

    public /* synthetic */ o(byte b) {
        this();
    }

    private JSONArray m() {
        return new JSONArray((Collection) this.o.o());
    }

    public static o o() {
        return C0569o.o;
    }

    private o() {
        this.o = new o0();
    }

    public final JSONObject o(String str) {
        JSONObject jSONObjectM = this.o.m(str);
        if (jSONObjectM != null) {
            return jSONObjectM;
        }
        return null;
    }

    public final void o(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.o.o(next, jSONObject.optJSONObject(next));
            }
        }
    }
}
