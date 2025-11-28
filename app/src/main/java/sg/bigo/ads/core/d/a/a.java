package sg.bigo.ads.core.d.a;

import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes7.dex */
public final class a {
    public int a = 10;
    public int b = 900000;
    public final HashMap<String, C0832a> c;

    /* renamed from: sg.bigo.ads.core.d.a.a$a, reason: collision with other inner class name */
    public static class C0832a {
        String a;
        boolean b;
        public boolean c;
        public int d;

        public static C0832a a(String str) {
            C0832a c0832a = new C0832a();
            c0832a.a = str;
            c0832a.b = true;
            c0832a.c = true;
            c0832a.d = 86400000;
            return c0832a;
        }

        public final void a(JSONObject jSONObject) {
            if (jSONObject == null) {
                sg.bigo.ads.common.t.a.a(0, "Stats", "eventConfig is null.");
                return;
            }
            this.a = jSONObject.optString("event_id");
            this.b = jSONObject.optInt("status") == 1;
            this.c = jSONObject.optInt("delay") == 1;
            int iOptInt = jSONObject.optInt("expired") * 1000;
            this.d = iOptInt;
            if (iOptInt == 0) {
                this.d = 86400000;
            }
        }
    }

    public a() {
        HashMap<String, C0832a> map = new HashMap<>();
        this.c = map;
        b();
        map.put("06002002", C0832a.a("06002002"));
        map.put("06002007", C0832a.a("06002007"));
    }

    private void b() {
        this.a = 10;
        this.b = 900000;
        this.c.clear();
    }

    public final int a() {
        return Math.round(this.a * 0.8f);
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            b();
            return;
        }
        this.a = jSONObject.optInt("delay_num", 10);
        int iOptInt = jSONObject.optInt("delay_interval") * 1000;
        this.b = iOptInt;
        if (iOptInt == 0) {
            this.b = 900000;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("event_config");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            C0832a c0832a = new C0832a();
            c0832a.a(jSONArrayOptJSONArray.optJSONObject(i));
            if (q.b((CharSequence) c0832a.a)) {
                this.c.put(c0832a.a, c0832a);
            }
        }
    }

    public final boolean a(String str) {
        C0832a c0832a = this.c.get(str);
        if (c0832a == null) {
            return false;
        }
        return c0832a.b;
    }
}
