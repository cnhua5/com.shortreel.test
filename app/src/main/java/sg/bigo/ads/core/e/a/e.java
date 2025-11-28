package sg.bigo.ads.core.e.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.k;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes7.dex */
public final class e {
    int a;
    String b;
    int c;
    int d;
    JSONObject e;
    private String f;
    private String g;
    private String[] h;
    private String[] i;
    private String j;
    private int k;
    private final Map<String, String> l;
    private sg.bigo.ads.common.g m;

    public e(JSONObject jSONObject) {
        this(jSONObject, null);
    }

    private boolean f() {
        return this.c == 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x02a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String g() {
        /*
            Method dump skipped, instructions count: 938
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.e.a.e.g():java.lang.String");
    }

    public final void a(@NonNull String str, @NonNull String str2) {
        this.l.put(str, str2);
    }

    public final boolean b() {
        return this.k != 0 && r.a() / 1000 > ((long) this.k);
    }

    public final boolean c() {
        return this.a == 0;
    }

    @NonNull
    public final sg.bigo.ads.common.u.a d() {
        k.b aVar;
        if (TextUtils.isEmpty(this.j)) {
            e();
            sg.bigo.ads.common.t.a.a(0, 3, "ThirdTrack", "getRealUrl url = " + this.j);
        }
        if (c() && f()) {
            k kVar = d.a().d;
            if (kVar != null) {
                aVar = kVar.a(this.j);
                sg.bigo.ads.common.t.a.a(0, 3, "ThirdTrack", "replaceHost new url = " + aVar.a());
            } else {
                sg.bigo.ads.common.t.a.a(0, "ThirdTrack", "replaceHost handle is null, replace failed");
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (aVar == null) {
            aVar = new k.a(this.j);
        }
        return new sg.bigo.ads.core.e.a(aVar);
    }

    public final void e() {
        this.j = g();
        sg.bigo.ads.common.t.a.a(0, 3, "ThirdTrack", "updateRealUrl url = " + this.j);
        JSONObject jSONObject = this.e;
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("real_url", this.j);
            } catch (JSONException unused) {
            }
        }
    }

    public final String toString() {
        return "type=" + this.a + ",name=" + this.b + ",url=" + this.j;
    }

    public e(JSONObject jSONObject, sg.bigo.ads.common.g gVar) {
        this.m = gVar;
        this.e = jSONObject;
        this.l = new HashMap();
        this.a = jSONObject.optInt("type", 0);
        this.f = jSONObject.optString("value", "");
        this.b = jSONObject.optString("name", "");
        this.g = jSONObject.optString("uuid", "");
        this.k = jSONObject.optInt("expired");
        this.c = jSONObject.optInt("replace", 0);
        this.d = jSONObject.optInt("norepeat", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("reg");
        if (jSONArrayOptJSONArray != null) {
            this.h = new String[jSONArrayOptJSONArray.length()];
            this.i = new String[jSONArrayOptJSONArray.length()];
            a(jSONArrayOptJSONArray);
        }
        this.j = jSONObject.optString("real_url");
    }

    private void a(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.optJSONObject(i) != null) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                this.h[i] = jSONObjectOptJSONObject.optString(BidResponsed.KEY_TOKEN, "");
                this.i[i] = jSONObjectOptJSONObject.optString("value", "");
            }
        }
    }

    public final boolean a() {
        return "bigo_tracker".equals(this.g);
    }
}
