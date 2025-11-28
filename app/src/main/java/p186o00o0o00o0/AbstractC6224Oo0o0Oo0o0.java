package p186o00o0o00o0;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.store.kv.IKVStore;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.Oo0o0ƄOo0o0కƄ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6224Oo0o0Oo0o0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public HashSet f16607oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public HashMap f16608oOooooOooo;

    public AbstractC6224Oo0o0Oo0o0(HashSet hashSet, HashMap map) {
        this.f16607oOooOoOooO = hashSet;
        this.f16608oOooooOooo = map;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static AbstractC6224Oo0o0Oo0o0 m16493oOooOoOooO(Context context, String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            IKVStore iKVStoreM16577oOooOoOooO = AbstractC6276oO0ooO0o.m16577oOooOoOooO(context, str);
            iKVStoreM16577oOooOoOooO.clear();
            if (jSONObject == null || !jSONObject.has("event_list") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("event_list")) == null) {
                return null;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("is_block", 0);
            iKVStoreM16577oOooOoOooO.putInt("is_block", iOptInt);
            HashSet hashSet = new HashSet();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("events");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
            }
            if (hashSet.size() > 0) {
                iKVStoreM16577oOooOoOooO.putStringSet("events", hashSet);
            }
            HashMap map = new HashMap();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        HashSet hashSet2 = new HashSet();
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(next);
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    hashSet2.add(strOptString2);
                                }
                            }
                        }
                        if (hashSet2.size() > 0) {
                            map.put(next, hashSet2);
                        }
                    }
                }
            }
            if (map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    iKVStoreM16577oOooOoOooO.putStringSet((String) entry.getKey(), (Set) entry.getValue());
                }
            }
            return iOptInt > 0 ? new C6239OoooOooo(hashSet, map) : new C6229OoOoOOoOoO(hashSet, map);
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract boolean mo16494oOOoooOOoo(HashSet hashSet, String str);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m16495oOoOoOoO(String str, String str2) {
        JSONObject jSONObject;
        HashMap map;
        HashSet hashSet;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HashSet hashSet2 = this.f16607oOooOoOooO;
        if (hashSet2 != null && hashSet2.size() > 0) {
            if (mo16496oOooooOooo(str)) {
                return false;
            }
            if (TextUtils.isEmpty(str2)) {
                return true;
            }
            try {
                jSONObject = new JSONObject(str2);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            if (jSONObject != null && (map = this.f16608oOooooOooo) != null && map.size() > 0 && this.f16608oOooooOooo.containsKey(str) && (hashSet = (HashSet) this.f16608oOooooOooo.get(str)) != null && hashSet.size() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    if (mo16494oOOoooOOoo(hashSet, itKeys.next())) {
                        try {
                            itKeys.remove();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract boolean mo16496oOooooOooo(String str);
}
