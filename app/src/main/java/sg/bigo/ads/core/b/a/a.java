package sg.bigo.ads.core.b.a;

import com.thinkup.expressad.foundation.o0.nm;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class a {
    public int a = 10;
    public int b = 900000;
    public int c = 259200000;

    public a() {
        b();
    }

    private void b() {
        this.a = 10;
        this.b = 900000;
        this.c = 259200000;
    }

    public final int a() {
        return Math.round(this.a * 0.8f);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            b();
            return;
        }
        this.a = jSONObject.optInt(nm.o0, 10);
        int iOptInt = jSONObject.optInt("interval") * 1000;
        this.b = iOptInt;
        if (iOptInt == 0) {
            this.b = 900000;
        }
        this.c = jSONObject.optInt("expired") * 1000;
    }
}
