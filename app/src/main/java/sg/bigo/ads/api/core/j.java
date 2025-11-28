package sg.bigo.ads.api.core;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.thinkup.basead.n.m;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.e;

/* loaded from: classes8.dex */
public final class j implements sg.bigo.ads.api.a.e {
    public sg.bigo.ads.api.a.f[] e;
    public sg.bigo.ads.api.a.f f;
    public long a = 0;
    public String b = com.thinkup.expressad.video.dynview.o.o.no0;
    public String c = "";
    public String d = "";
    public String g = "";
    public String h = "";
    public int i = 0;
    public int j = 0;

    @NonNull
    public e.b l = new e.b();

    @NonNull
    public e.a m = new e.a();

    @NonNull
    public e.c[] k = new e.c[0];

    @Override // sg.bigo.ads.api.a.e
    public final String a() {
        return this.c;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String b() {
        return this.d;
    }

    @Override // sg.bigo.ads.api.a.e
    public final long c() {
        return this.a;
    }

    @Override // sg.bigo.ads.api.a.e
    public final int d() {
        return this.i;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String e() {
        return this.b;
    }

    @Override // sg.bigo.ads.api.a.e
    public final int f() {
        return this.j;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String g() {
        return this.h;
    }

    @Override // sg.bigo.ads.api.a.e
    public final String h() {
        return this.g;
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.f[] i() {
        return this.e;
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.f j() {
        sg.bigo.ads.api.a.f[] fVarArr = this.e;
        if (fVarArr == null || fVarArr.length <= 0) {
            return null;
        }
        return fVarArr[0];
    }

    @Override // sg.bigo.ads.api.a.e
    public final sg.bigo.ads.api.a.f k() {
        return this.f;
    }

    @Override // sg.bigo.ads.api.a.e
    public final e.b l() {
        return this.l;
    }

    @Override // sg.bigo.ads.api.a.e
    public final e.c[] m() {
        return this.k;
    }

    @Override // sg.bigo.ads.api.a.e
    public final e.a n() {
        return this.m;
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optLong("form_id", 0L);
            this.c = jSONObject.optString("title", "");
            this.b = jSONObject.optString("ad_lang", com.thinkup.expressad.video.dynview.o.o.no0);
            this.d = jSONObject.optString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "");
            this.g = jSONObject.optString("purpose", "");
            this.i = jSONObject.optInt("color", 0);
            this.j = jSONObject.optInt("form_style_id", 0);
            this.h = jSONObject.optString("extra", "");
            a(jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("icon");
            if (jSONObjectOptJSONObject != null) {
                this.f = new k(jSONObjectOptJSONObject);
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("questions");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        arrayList.add(new e.c(jSONObjectOptJSONObject2));
                    }
                }
                e.c[] cVarArr = new e.c[arrayList.size()];
                this.k = cVarArr;
                this.k = (e.c[]) arrayList.toArray(cVarArr);
            }
            e.b bVar = this.l;
            String strOptString = jSONObject.optString("privacy", "");
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    bVar.a = jSONObject2.optString("name", "");
                    bVar.b = jSONObject2.optString("url", "");
                } catch (JSONException unused) {
                }
            }
            e.a aVar = this.m;
            String strOptString2 = jSONObject.optString("feedback", "");
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString2);
            aVar.a = jSONObject3.optString("title", "");
            aVar.b = jSONObject3.optString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "");
            aVar.c = jSONObject3.optString(m.o.mn, "");
            aVar.d = jSONObject3.optString("land_url", "");
        } catch (JSONException unused2) {
        }
    }

    private void a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new k(jSONObjectOptJSONObject));
                }
            }
            k[] kVarArr = new k[arrayList.size()];
            this.e = kVarArr;
            this.e = (sg.bigo.ads.api.a.f[]) arrayList.toArray(kVarArr);
        }
    }
}
