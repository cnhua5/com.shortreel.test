package p186o00o0o00o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.applog.log.LoggerImpl;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;

/* renamed from: o00o0Ʃo00o0శƩ.oOOO0ǟoOOO0ࠡǟ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6280oOOO0oOOO0 extends AbstractC6261o0oOOo0oOO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final String[] f16767O000oO000o = new String[0];

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean f16768O00ooO00oo = false;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String[] f16769oOOoooOOoo;

    public C6280oOOO0oOOO0(String str, Context context, String str2) throws NoSuchAlgorithmException {
        super(str, context, str2);
        SharedPreferences sharedPreferencesM16609O0Oo0O0Oo0 = C6295oo000oo000.m16609O0Oo0O0Oo0(context, "security_store_" + str, 0);
        if (sharedPreferencesM16609O0Oo0O0Oo0.contains("sks_kv")) {
            this.f16769oOOoooOOoo = sharedPreferencesM16609O0Oo0O0Oo0.getString("sks_kv", "").split("/");
        } else {
            String[] strArrM16403O00ooO00oo = C6199O0oooO0ooo.m16403O00ooO00oo();
            this.f16769oOOoooOOoo = strArrM16403O00ooO00oo;
            sharedPreferencesM16609O0Oo0O0Oo0.edit().putString("sks_kv", strArrM16403O00ooO00oo[0] + "/" + strArrM16403O00ooO00oo[1]).apply();
        }
        m16591O0Oo0O0Oo0(sharedPreferencesM16609O0Oo0O0Oo0, this.f16769oOOoooOOoo);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m16587O0OOoO0OOo(String str, String[] strArr, String str2) {
        if (strArr != null && strArr.length >= 2) {
            String str3 = strArr[0];
            String str4 = strArr[1];
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
                cipher.init(2, new SecretKeySpec(str3.getBytes(), "AES"), new IvParameterSpec(str4.getBytes()));
                return new String(cipher.doFinal(Base64.decode(str, 0)));
            } catch (Throwable th) {
                LoggerImpl.global().error("[{}][KVStore]decrypt aes failed", th, str2);
            }
        }
        return str;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String[] m16588O0OooO0Ooo(Context context, String str) {
        SharedPreferences sharedPreferencesM16609O0Oo0O0Oo0 = C6295oo000oo000.m16609O0Oo0O0Oo0(context, "security_store_" + str, 0);
        if (!sharedPreferencesM16609O0Oo0O0Oo0.contains("sks_kv")) {
            return f16767O000oO000o;
        }
        String string = sharedPreferencesM16609O0Oo0O0Oo0.getString("sks_kv", null);
        return string == null ? f16767O000oO000o : string.split("/");
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static String m16589O0o00O0o00(String str, String[] strArr, String str2) {
        if (strArr != null && strArr.length >= 2) {
            String str3 = strArr[0];
            String str4 = strArr[1];
            try {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
                cipher.init(1, new SecretKeySpec(str3.getBytes(), "AES"), new IvParameterSpec(str4.getBytes()));
                return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
            } catch (Throwable th) {
                LoggerImpl.global().error("[{}][KVStore]encrypt aes failed", th, str2);
            }
        }
        return str;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static HashSet m16590O0o0OO0o0O(String str, String str2) {
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            HashSet hashSet2 = new HashSet();
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        hashSet2.add(string);
                    }
                } catch (Throwable th) {
                    th = th;
                    hashSet = hashSet2;
                    LoggerImpl.global().error("[{}][KVStore]convertToSet failed", th, str2);
                    return hashSet;
                }
            }
            return hashSet2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: O000oŠO000o͗Š */
    public void mo16550O000oO000o(String str, String str2) {
        if (str2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]putStringInner is null, remove key: {}", this.f16723oOooooOooo, str);
            remove(str);
            return;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putStringInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putString(mo16555oOooOoOooO() + str, m16589O0o00O0o00(str2, this.f16769oOOoooOOoo, this.f16723oOooooOooo)).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: O00ooťO00ooӂť */
    public void mo16551O00ooO00oo(String str, Set set) {
        if (set == null) {
            LoggerImpl.global().warn("[{}][KVStore]putStringSetInner is null, remove key: {}", this.f16723oOooooOooo, str);
            remove(str);
            return;
        }
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putStringSetInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putString(mo16555oOooOoOooO() + str, m16589O0o00O0o00(set.toString(), this.f16769oOOoooOOoo, this.f16723oOooooOooo)).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo16552O0O0oO0O0o(String str, boolean z) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putBooleanInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putString(mo16555oOooOoOooO() + str, m16589O0o00O0o00(String.valueOf(z), this.f16769oOOoooOOoo, this.f16723oOooooOooo)).apply();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m16591O0Oo0O0Oo0(SharedPreferences sharedPreferences, String[] strArr) throws NoSuchAlgorithmException {
        if (sharedPreferences.contains("sks_hash")) {
            String string = sharedPreferences.getString("sks_hash", "");
            String strM16350oOooOoOooO = AbstractC6186O0O0oO0O0o.m16350oOooOoOooO(strArr[0]);
            if (f16768O00ooO00oo || !Objects.equals(string, strM16350oOooOoOooO)) {
                if (!Objects.equals(string, strM16350oOooOoOooO)) {
                    f16768O00ooO00oo = true;
                }
                AbstractC6276oO0ooO0o.m16576oOoOoOoO((SharedPreferences) this.f16722oOooOoOooO.get(), this.f16723oOooooOooo);
            }
        }
        sharedPreferences.edit().putString("sks_hash", AbstractC6186O0O0oO0O0o.m16350oOooOoOooO(strArr[0])).apply();
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public boolean getBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getBoolean failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return z;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                boolean z2 = sharedPreferences2.getBoolean(strM16347oOooOoOooO, z);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                mo16552O0O0oO0O0o(str, z2);
                LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore replace raw key: {}", this.f16723oOooooOooo, str);
            }
        }
        String string = sharedPreferences.getString(mo16555oOooOoOooO() + str, null);
        if (TextUtils.isEmpty(string)) {
            return z;
        }
        try {
            return Boolean.parseBoolean(m16587O0OOoO0OOo(string, this.f16769oOOoooOOoo, this.f16723oOooooOooo));
        } catch (Throwable th) {
            LoggerImpl.global().error("[{}][KVStore]SecurityKVStore Boolean.parseBoolean failed, key: {}, ", th, this.f16723oOooooOooo, str);
            remove(str);
            return z;
        }
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public int getInt(String str, int i) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getInt failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return i;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                int i2 = sharedPreferences2.getInt(strM16347oOooOoOooO, i);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                mo16554oOoOoOoO(str, i2);
            }
        }
        String string = sharedPreferences.getString(mo16555oOooOoOooO() + str, null);
        if (TextUtils.isEmpty(string)) {
            return i;
        }
        try {
            return Integer.parseInt(m16587O0OOoO0OOo(string, this.f16769oOOoooOOoo, this.f16723oOooooOooo));
        } catch (Throwable th) {
            LoggerImpl.global().error("[{}][KVStore]SecurityKVStore Integer.parseInt failed, key: {}, ", th, this.f16723oOooooOooo, str);
            remove(str);
            return i;
        }
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public long getLong(String str, long j) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getLong failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return j;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                long j2 = sharedPreferences2.getLong(strM16347oOooOoOooO, j);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                mo16553oOOoooOOoo(str, j2);
                LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore replace raw key: {}", this.f16723oOooooOooo, str);
            }
        }
        String string = sharedPreferences.getString(mo16555oOooOoOooO() + str, null);
        if (TextUtils.isEmpty(string)) {
            return j;
        }
        try {
            return Long.parseLong(m16587O0OOoO0OOo(string, this.f16769oOOoooOOoo, this.f16723oOooooOooo));
        } catch (Throwable th) {
            LoggerImpl.global().error("[{}][KVStore]SecurityKVStore Long.parseLong failed, key: {}, ", th, this.f16723oOooooOooo, str);
            remove(str);
            return j;
        }
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public String getString(String str, String str2) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getString failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return str2;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                String string = sharedPreferences2.getString(strM16347oOooOoOooO, str2);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                mo16550O000oO000o(str, string);
                LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore replace raw key: {}", this.f16723oOooooOooo, str);
            }
        }
        String string2 = sharedPreferences.getString(mo16555oOooOoOooO() + str, null);
        return TextUtils.isEmpty(string2) ? str2 : m16587O0OOoO0OOo(string2, this.f16769oOOoooOOoo, this.f16723oOooooOooo);
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public Set getStringSet(String str, Set set) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getStringSet failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return set;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                Set<String> stringSet = sharedPreferences2.getStringSet(strM16347oOooOoOooO, set);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                if (stringSet == null) {
                    stringSet = new HashSet<>();
                }
                mo16551O00ooO00oo(str, stringSet);
                LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore replace raw key: {}", this.f16723oOooooOooo, str);
            }
        }
        if (TextUtils.isEmpty(sharedPreferences.getString(mo16555oOooOoOooO() + str, null))) {
            return set;
        }
        return m16590O0o0OO0o0O(m16587O0OOoO0OOo(sharedPreferences.getString(mo16555oOooOoOooO() + str, "[]"), this.f16769oOOoooOOoo, this.f16723oOooooOooo), this.f16723oOooooOooo);
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOOooşoOOooವş */
    public void mo16553oOOoooOOoo(String str, long j) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putLongInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putString(mo16555oOooOoOooO() + str, m16589O0o00O0o00(String.valueOf(j), this.f16769oOOoooOOoo, this.f16723oOooooOooo)).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16554oOoOoOoO(String str, int i) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putIntInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putString(mo16555oOooOoOooO() + str, m16589O0o00O0o00(String.valueOf(i), this.f16769oOOoooOOoo, this.f16723oOooooOooo)).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOooOęoOooOၑę */
    public String mo16555oOooOoOooO() {
        return "sks";
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16556oOooooOooo(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkHasKVStoreSwitch failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("", str);
        if (sharedPreferences.contains(strM16347oOooOoOooO)) {
            sharedPreferences.edit().remove(strM16347oOooOoOooO).apply();
            LoggerImpl.global().debug("[{}][KVStore]BaseKVStore remove raw key: {}", this.f16723oOooooOooo, strM16347oOooOoOooO);
        }
    }

    public C6280oOOO0oOOO0(String str, Context context, String str2, String str3) throws NoSuchAlgorithmException {
        super(str, context, str2);
        String[] strArr = {str3, new String(new byte[16])};
        this.f16769oOOoooOOoo = strArr;
        LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore create use custom key", str);
        SharedPreferences sharedPreferencesM16609O0Oo0O0Oo0 = C6295oo000oo000.m16609O0Oo0O0Oo0(context, "security_store_" + str, 0);
        if (sharedPreferencesM16609O0Oo0O0Oo0.contains("sks_kv")) {
            sharedPreferencesM16609O0Oo0O0Oo0.edit().remove("sks_kv").apply();
        }
        m16591O0Oo0O0Oo0(sharedPreferencesM16609O0Oo0O0Oo0, strArr);
    }
}
