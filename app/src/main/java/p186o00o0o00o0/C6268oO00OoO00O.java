package p186o00o0o00o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import java.util.HashSet;
import java.util.Set;

/* renamed from: o00o0Ʃo00o0శƩ.oO00OǍoO00O߾Ǎ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6268oO00OoO00O extends AbstractC6261o0oOOo0oOO {
    public C6268oO00OoO00O(String str, Context context, String str2) {
        super(str, context, str2);
        Context context2 = this.f16721oOoOoOoO;
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("security_store_");
        sbM16348oOooooOooo.append(this.f16723oOooooOooo);
        SharedPreferences sharedPreferencesM16609O0Oo0O0Oo0 = C6295oo000oo000.m16609O0Oo0O0Oo0(context2, sbM16348oOooooOooo.toString(), 0);
        if (sharedPreferencesM16609O0Oo0O0Oo0.contains("sks_kv") || !sharedPreferencesM16609O0Oo0O0Oo0.contains("sks_hash")) {
            return;
        }
        AbstractC6276oO0ooO0o.m16576oOoOoOoO((SharedPreferences) this.f16722oOooOoOooO.get(), this.f16723oOooooOooo);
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
        sharedPreferences.edit().putString(mo16555oOooOoOooO() + str, str2).apply();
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
        sharedPreferences.edit().putStringSet(mo16555oOooOoOooO() + str, set).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo16552O0O0oO0O0o(String str, boolean z) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putBooleanInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putBoolean(mo16555oOooOoOooO() + str, z).apply();
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public boolean getBoolean(String str, boolean z) {
        boolean z2;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getBoolean failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return z;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("sks", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                String string = sharedPreferences2.getString(strM16347oOooOoOooO, null);
                if (TextUtils.isEmpty(string)) {
                    z2 = z;
                    sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                    mo16556oOooooOooo(str);
                    mo16552O0O0oO0O0o(str, z2);
                    LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                } else {
                    try {
                        z2 = Boolean.parseBoolean(C6280oOOO0oOOO0.m16587O0OOoO0OOo(string, C6280oOOO0oOOO0.m16588O0OooO0Ooo(this.f16721oOoOoOoO, this.f16723oOooooOooo), this.f16723oOooooOooo));
                    } catch (Throwable th) {
                        LoggerImpl.global().error("[{}][KVStore]DefaultKVStore Boolean.parseBoolean failed, key: {}, ", th, this.f16723oOooooOooo, str);
                    }
                    sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                    mo16556oOooooOooo(str);
                    mo16552O0O0oO0O0o(str, z2);
                    LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                }
            }
        }
        return sharedPreferences.getBoolean(mo16555oOooOoOooO() + str, z);
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public int getInt(String str, int i) {
        int i2;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getInt failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return i;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("sks", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                String string = sharedPreferences2.getString(strM16347oOooOoOooO, null);
                if (TextUtils.isEmpty(string)) {
                    i2 = i;
                    sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                    mo16556oOooooOooo(str);
                    mo16554oOoOoOoO(str, i2);
                    LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                } else {
                    try {
                        i2 = Integer.parseInt(C6280oOOO0oOOO0.m16587O0OOoO0OOo(string, C6280oOOO0oOOO0.m16588O0OooO0Ooo(this.f16721oOoOoOoO, this.f16723oOooooOooo), this.f16723oOooooOooo));
                    } catch (Throwable th) {
                        LoggerImpl.global().error("[{}][KVStore]DefaultKVStore Integer.parseInt failed, key: {}, ", th, this.f16723oOooooOooo, str);
                    }
                    sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                    mo16556oOooooOooo(str);
                    mo16554oOoOoOoO(str, i2);
                    LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                }
            }
        }
        return sharedPreferences.getInt(mo16555oOooOoOooO() + str, i);
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public long getLong(String str, long j) {
        long j2;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]getLong failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return j;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences2 == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkNeedMigrateKV failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
        } else {
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("sks", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                String string = sharedPreferences2.getString(strM16347oOooOoOooO, null);
                if (TextUtils.isEmpty(string)) {
                    j2 = j;
                    sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                    mo16556oOooooOooo(str);
                    mo16553oOOoooOOoo(str, j2);
                    LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                } else {
                    try {
                        j2 = Long.parseLong(C6280oOOO0oOOO0.m16587O0OOoO0OOo(string, C6280oOOO0oOOO0.m16588O0OooO0Ooo(this.f16721oOoOoOoO, this.f16723oOooooOooo), this.f16723oOooooOooo));
                    } catch (Throwable th) {
                        LoggerImpl.global().error("[{}][KVStore]DefaultKVStore Long.parseLong failed, key: {}, ", th, this.f16723oOooooOooo, str);
                    }
                    sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                    mo16556oOooooOooo(str);
                    mo16553oOOoooOOoo(str, j2);
                    LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
                }
            }
        }
        return sharedPreferences.getLong(mo16555oOooOoOooO() + str, j);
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
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("sks", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                String string = sharedPreferences2.getString(strM16347oOooOoOooO, null);
                String strM16587O0OOoO0OOo = TextUtils.isEmpty(string) ? str2 : C6280oOOO0oOOO0.m16587O0OOoO0OOo(string, C6280oOOO0oOOO0.m16588O0OooO0Ooo(this.f16721oOoOoOoO, this.f16723oOooooOooo), this.f16723oOooooOooo);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                mo16550O000oO000o(str, strM16587O0OOoO0OOo);
                LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
            }
        }
        return sharedPreferences.getString(mo16555oOooOoOooO() + str, str2);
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
            String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("sks", str);
            if (sharedPreferences2.contains(strM16347oOooOoOooO)) {
                String string = sharedPreferences2.getString(strM16347oOooOoOooO, null);
                Set setM16590O0o0OO0o0O = TextUtils.isEmpty(string) ? set : C6280oOOO0oOOO0.m16590O0o0OO0o0O(C6280oOOO0oOOO0.m16587O0OOoO0OOo(string, C6280oOOO0oOOO0.m16588O0OooO0Ooo(this.f16721oOoOoOoO, this.f16723oOooooOooo), this.f16723oOooooOooo), this.f16723oOooooOooo);
                sharedPreferences2.edit().remove(strM16347oOooOoOooO).apply();
                mo16556oOooooOooo(str);
                if (setM16590O0o0OO0o0O == null) {
                    setM16590O0o0OO0o0O = new HashSet();
                }
                mo16551O00ooO00oo(str, setM16590O0o0OO0o0O);
                LoggerImpl.global().debug("[{}][KVStore]DefaultKVStore replace raw key: {}", this.f16723oOooooOooo, str);
            }
        }
        return sharedPreferences.getStringSet(mo16555oOooOoOooO() + str, set);
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOOooşoOOooವş */
    public void mo16553oOOoooOOoo(String str, long j) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putLongInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putLong(mo16555oOooOoOooO() + str, j).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16554oOoOoOoO(String str, int i) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]putIntInner failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        sharedPreferences.edit().putInt(mo16555oOooOoOooO() + str, i).apply();
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOooOęoOooOၑę */
    public String mo16555oOooOoOooO() {
        return "";
    }

    @Override // p186o00o0o00o0.AbstractC6261o0oOOo0oOO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16556oOooooOooo(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]checkHasKVStoreSwitch failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return;
        }
        String strM16347oOooOoOooO = O0O0oO0O0o.m16347oOooOoOooO("sks", str);
        if (sharedPreferences.contains(strM16347oOooOoOooO)) {
            sharedPreferences.edit().remove(strM16347oOooOoOooO).apply();
            LoggerImpl.global().debug("[{}][KVStore]BaseKVStore remove raw key: {}", this.f16723oOooooOooo, strM16347oOooOoOooO);
        }
    }
}
