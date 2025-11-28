package p186o00o0o00o0;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOo0OǨoOo0OకǨ */
/* loaded from: classes3.dex */
public final class C6288oOo0OoOo0O {

    /* renamed from: O000oŠO000o͗Š */
    public final Long f16792O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final Integer f16793O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Long f16794O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public final Long f16795oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Boolean f16796oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f16797oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f16798oOooooOooo;

    public C6288oOo0OoOo0O(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.f16797oOooOoOooO = str;
        this.f16798oOooooOooo = str2;
        this.f16796oOoOoOoO = bool;
        this.f16795oOOoooOOoo = l;
        this.f16792O000oO000o = l2;
        this.f16793O00ooO00oo = num;
        this.f16794O0O0oO0O0o = l3;
    }

    /* renamed from: oOooOęoOooOၑę */
    public Map m16603oOooOoOooO() {
        HashMap map = new HashMap();
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "id", this.f16797oOooOoOooO);
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "req_id", this.f16798oOooooOooo);
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "is_track_limited", String.valueOf(this.f16796oOoOoOoO));
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "take_ms", String.valueOf(this.f16795oOOoooOOoo));
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "time", String.valueOf(this.f16792O000oO000o));
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "query_times", String.valueOf(this.f16793O00ooO00oo));
        C6283oOOOoOOO.m16596oOOoooOOoo(map, "hw_id_version_code", String.valueOf(this.f16794O0O0oO0O0o));
        return map;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public JSONObject m16604oOooooOooo() {
        JSONObject jSONObject = new JSONObject();
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "id", this.f16797oOooOoOooO);
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "req_id", this.f16798oOooooOooo);
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "is_track_limited", this.f16796oOoOoOoO);
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "take_ms", this.f16795oOOoooOOoo);
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "time", this.f16792O000oO000o);
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "query_times", this.f16793O00ooO00oo);
        C6283oOOOoOOO.m16593O00ooO00oo(jSONObject, "hw_id_version_code", this.f16794O0O0oO0O0o);
        return jSONObject;
    }

    public String toString() {
        return m16604oOooooOooo().toString();
    }
}
