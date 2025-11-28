package p186o00o0o00o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.applog.store.kv.KVStoreConfig;
import java.util.HashMap;
import java.util.Map;

/* renamed from: o00o0Ʃo00o0శƩ.oO0oǕoO0oՏǕ */
/* loaded from: classes3.dex */
public abstract class AbstractC6276oO0ooO0o {

    /* renamed from: oOooOęoOooOၑę */
    public static final Map f16758oOooOoOooO = new HashMap();

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m16576oOoOoOoO(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences == null) {
            LoggerImpl.global().debug("[{}][KVStore]kv clear failed, preferences == null: {}", str);
            return;
        }
        for (String str2 : sharedPreferences.getAll().keySet()) {
            sharedPreferences.edit().remove(str2).apply();
            LoggerImpl.global().debug("[{}][KVStore]SecurityKVStore kv change, delete key: {}", str, str2);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static IKVStore m16577oOooOoOooO(Context context, String str) {
        Map map = f16758oOooOoOooO;
        if (map.containsKey(str)) {
            LoggerImpl.global().debug("[{}][KVStore]KVStoreUtil find KVStore cache, sp_name: {}", "global", str);
            return (IKVStore) map.get(str);
        }
        LoggerImpl.global().debug("[{}][KVStore]KVStoreUtil create global default KVStore, sp_name: {}", "global", str);
        C6268oO00OoO00O c6268oO00OoO00O = new C6268oO00OoO00O("global", context, str);
        map.put(str, c6268oO00OoO00O);
        return c6268oO00OoO00O;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static IKVStore m16578oOooooOooo(InitConfig initConfig, Context context, String str) {
        String aid;
        IKVStore c6268oO00OoO00O;
        KVStoreConfig kvStoreConfig = KVStoreConfig.DEFAULT_CONFIG;
        if (initConfig != null) {
            kvStoreConfig = initConfig.getKvStoreConfig();
            aid = initConfig.getAid();
        } else {
            LoggerImpl.global().warn("[{}][KVStore]KVStoreUtil createKVStore init config is null", "");
            aid = "";
        }
        Map map = f16758oOooOoOooO;
        if (map.containsKey(str)) {
            LoggerImpl.global().debug("[{}][KVStore]KVStoreUtil find KVStore cache, sp_name: {}", aid, str);
            return (IKVStore) map.get(str);
        }
        if (kvStoreConfig.isSecurityMode()) {
            String aesKey = kvStoreConfig.getAesKey();
            try {
                LoggerImpl.global().debug("[{}][KVStore]KVStoreUtil createKVStore use SecurityKVStore, sp_name: {}", aid, str);
                c6268oO00OoO00O = TextUtils.isEmpty(aesKey) ? new C6280oOOO0oOOO0(aid, context, str) : new C6280oOOO0oOOO0(aid, context, str, aesKey);
            } catch (Exception e) {
                LoggerImpl.global().error("[{}][KVStore]KVStoreUtil createKVStore use SecurityKVStore failed, use DefaultKVStore, sp_name: {}", e, aid, str);
                m16576oOoOoOoO(C6295oo000oo000.m16609O0Oo0O0Oo0(context, str, 0), aid);
                c6268oO00OoO00O = new C6268oO00OoO00O(aid, context, str);
            }
        } else {
            LoggerImpl.global().debug("[{}][KVStore]KVStoreUtil createKVStore use DefaultKVStore, sp_name: {}", aid, str);
            c6268oO00OoO00O = new C6268oO00OoO00O(aid, context, str);
        }
        f16758oOooOoOooO.put(str, c6268oO00OoO00O);
        return c6268oO00OoO00O;
    }
}
