package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.thinkup.expressad.foundation.on.o;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oOO00ǚoOO00ྰǚ */
/* loaded from: classes3.dex */
public class C6277oOO00oOO00 {

    /* renamed from: O000oŠO000o͗Š */
    public final IKVStore f16759O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final IAppLogLogger f16760O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final Set f16761oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Set f16762oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Set f16763oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Set f16764oOooooOooo;

    public C6277oOO00oOO00(IKVStore iKVStore, IAppLogLogger iAppLogLogger) {
        HashSet hashSet = new HashSet();
        this.f16763oOooOoOooO = hashSet;
        HashSet hashSet2 = new HashSet();
        this.f16764oOooooOooo = hashSet2;
        HashSet hashSet3 = new HashSet();
        this.f16762oOoOoOoO = hashSet3;
        HashSet hashSet4 = new HashSet();
        this.f16761oOOoooOOoo = hashSet4;
        this.f16759O000oO000o = iKVStore;
        this.f16760O00ooO00oo = iAppLogLogger;
        Set<String> stringSet = iKVStore.getStringSet("block_events_v1", null);
        if (stringSet != null) {
            hashSet.addAll(stringSet);
        }
        Set<String> stringSet2 = iKVStore.getStringSet("block_events_v3", null);
        if (stringSet2 != null) {
            hashSet2.addAll(stringSet2);
        }
        Set<String> stringSet3 = iKVStore.getStringSet("white_events_v1", null);
        if (stringSet3 != null) {
            hashSet3.addAll(stringSet3);
        }
        Set<String> stringSet4 = iKVStore.getStringSet("white_events_v3", null);
        if (stringSet4 != null) {
            hashSet4.addAll(stringSet4);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m16579oOoOoOoO(JSONObject jSONObject, String str) {
        Set set;
        Set set2;
        String str2;
        String str3;
        HashSet hashSet;
        HashSet hashSet2;
        C6277oOO00oOO00 c6277oOO00oOO00;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        this.f16760O00ooO00oo.debug(O0O0oO0O0o.m16347oOooOoOooO("[AppLogEventFilterConfig] parseEventList filedKey -> ", str), new Object[0]);
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("v1");
            this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] parseEventList v1 -> " + jSONArrayOptJSONArray, new Object[0]);
            int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
            HashSet hashSet3 = new HashSet(length);
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i, null);
                if (!TextUtils.isEmpty(strOptString)) {
                    hashSet3.add(strOptString);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(o.mn);
            this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] parseEventList v3 -> " + jSONArrayOptJSONArray2, new Object[0]);
            int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
            HashSet hashSet4 = new HashSet(length2);
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString2 = jSONArrayOptJSONArray2.optString(i2, null);
                if (!TextUtils.isEmpty(strOptString2)) {
                    hashSet4.add(strOptString2);
                }
            }
            if ("blocklist".equals(str)) {
                set = this.f16763oOooOoOooO;
                set2 = this.f16764oOooooOooo;
                str2 = "block_events_v1";
                str3 = "block_events_v3";
                c6277oOO00oOO00 = this;
                hashSet2 = hashSet4;
                hashSet = hashSet3;
                c6277oOO00oOO00.m16581oOooooOooo(set, hashSet, set2, hashSet2, str2, str3);
            }
            hashSet2 = hashSet4;
            hashSet = hashSet3;
            if (!"whitelist".equals(str)) {
                return;
            }
            set = this.f16762oOoOoOoO;
            set2 = this.f16761oOOoooOOoo;
            str2 = "white_events_v1";
            str3 = "white_events_v3";
        } else {
            if ("blocklist".equals(str)) {
                set = this.f16763oOooOoOooO;
                set2 = this.f16764oOooooOooo;
                str2 = "block_events_v1";
                str3 = "block_events_v3";
            } else {
                if (!"whitelist".equals(str)) {
                    return;
                }
                set = this.f16762oOoOoOoO;
                set2 = this.f16761oOOoooOOoo;
                str2 = "white_events_v1";
                str3 = "white_events_v3";
            }
            hashSet = null;
            hashSet2 = null;
        }
        c6277oOO00oOO00 = this;
        c6277oOO00oOO00.m16581oOooooOooo(set, hashSet, set2, hashSet2, str2, str3);
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m16580oOooOoOooO(List list, C2763oOooooOooo c2763oOooooOooo) {
        InterfaceC6260o0oO0o0oO0 interfaceC6260o0oO0o0oO0;
        if (list != null && list.size() != 0 && (!this.f16763oOooOoOooO.isEmpty() || !this.f16764oOooooOooo.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OO0OOO0O oo0ooo0o = (OO0OOO0O) it.next();
                if (oo0ooo0o instanceof C2762oOooOoOooO) {
                    if (this.f16764oOooooOooo.contains(((C2762oOooOoOooO) oo0ooo0o).f8289Oo0OOOo0OO)) {
                        it.remove();
                        this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] filterBlock remove v3 -> " + oo0ooo0o, new Object[0]);
                        interfaceC6260o0oO0o0oO0 = c2763oOooooOooo.f8305OOOoOOOo;
                        AbstractC6279oOO0oOO0.m16585oOooOoOooO(interfaceC6260o0oO0o0oO0, 2L, c2763oOooooOooo.m6963O0oo0O0oo0(), 1002);
                    }
                } else if (oo0ooo0o instanceof C6209OOOoOOOo) {
                    JSONObject jSONObjectM16457O0oooO0ooo = oo0ooo0o.m16457O0oooO0ooo();
                    StringBuilder sb = new StringBuilder();
                    sb.append(jSONObjectM16457O0oooO0ooo.optString(ITTVideoEngineEventSource.KEY_TAG));
                    sb.append(!TextUtils.isEmpty(jSONObjectM16457O0oooO0ooo.optString("label")) ? jSONObjectM16457O0oooO0ooo.optString("label") : "");
                    if (this.f16763oOooOoOooO.contains(sb.toString())) {
                        it.remove();
                        this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] filterBlock remove b1 -> " + oo0ooo0o, new Object[0]);
                        interfaceC6260o0oO0o0oO0 = c2763oOooooOooo.f8305OOOoOOOo;
                        AbstractC6279oOO0oOO0.m16585oOooOoOooO(interfaceC6260o0oO0o0oO0, 2L, c2763oOooooOooo.m6963O0oo0O0oo0(), 1002);
                    }
                } else if ((oo0ooo0o instanceof C6227OoO0oOoO0o) && this.f16764oOooooOooo.contains(TTEDPEventConstants.EDP_EVENT_NAME_APP_LAUNCH)) {
                    it.remove();
                    this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] filterBlock remove launch -> " + oo0ooo0o, new Object[0]);
                    interfaceC6260o0oO0o0oO0 = c2763oOooooOooo.f8305OOOoOOOo;
                    AbstractC6279oOO0oOO0.m16585oOooOoOooO(interfaceC6260o0oO0o0oO0, 2L, c2763oOooooOooo.m6963O0oo0O0oo0(), 1002);
                }
            }
        }
        if (list == null || list.size() == 0) {
            return;
        }
        if (this.f16762oOoOoOoO.isEmpty() && this.f16761oOOoooOOoo.isEmpty()) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            OO0OOO0O oo0ooo0o2 = (OO0OOO0O) it2.next();
            if (oo0ooo0o2 instanceof C2762oOooOoOooO) {
                if (!this.f16761oOOoooOOoo.contains(((C2762oOooOoOooO) oo0ooo0o2).f8289Oo0OOOo0OO)) {
                    it2.remove();
                    this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] filterWhite remove v3 -> " + oo0ooo0o2, new Object[0]);
                }
            } else if (oo0ooo0o2 instanceof C6209OOOoOOOo) {
                JSONObject jSONObjectM16457O0oooO0ooo2 = oo0ooo0o2.m16457O0oooO0ooo();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jSONObjectM16457O0oooO0ooo2.optString(ITTVideoEngineEventSource.KEY_TAG));
                sb2.append(!TextUtils.isEmpty(jSONObjectM16457O0oooO0ooo2.optString("label")) ? jSONObjectM16457O0oooO0ooo2.optString("label") : "");
                if (!this.f16762oOoOoOoO.contains(sb2.toString())) {
                    it2.remove();
                    this.f16760O00ooO00oo.debug("[AppLogEventFilterConfig] filterWhite remove b1 -> " + oo0ooo0o2, new Object[0]);
                }
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m16581oOooooOooo(Set set, Set set2, Set set3, Set set4, String str, String str2) {
        set.clear();
        set3.clear();
        if (set2 != null) {
            set.addAll(set2);
        }
        this.f16759O000oO000o.putStringSet(str, set);
        if (set4 != null) {
            set3.addAll(set4);
        }
        this.f16759O000oO000o.putStringSet(str2, set3);
    }
}
