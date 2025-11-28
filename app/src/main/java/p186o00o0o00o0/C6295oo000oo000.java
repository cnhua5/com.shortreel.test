package p186o00o0o00o0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.applog.util.HardwareUtils;
import java.util.Collections;

/* renamed from: o00o0Ʃo00o0శƩ.oo000ưoo000ວư, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6295oo000oo000 extends AbstractC6215OOoOOOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static C6295oo000oo000 f16813O00ooO00oo;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f16814O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public IKVStore f16815oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final IKVStore f16816oOoOoOoO;

    /* renamed from: o00o0Ʃo00o0శƩ.oo000ưoo000ວư$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
    }

    public C6295oo000oo000(Context context, String str, boolean z) {
        this.f16814O000oO000o = false;
        this.f16816oOoOoOoO = AbstractC6276oO0ooO0o.m16577oOooOoOooO(context, str);
        this.f16814O000oO000o = z;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static SharedPreferences m16609O0Oo0O0Oo0(Context context, String str, int i) {
        Context contextCreateDeviceProtectedStorageContext;
        Throwable th;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            } catch (Throwable th2) {
                contextCreateDeviceProtectedStorageContext = context;
                th = th2;
            }
            try {
                if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                    LoggerImpl.global().warn(Collections.singletonList("SharedPreferenceCacheHelper"), "Failed to migrate shared preferences.", new Object[0]);
                }
            } catch (Throwable th3) {
                th = th3;
                LoggerImpl.global().error(Collections.singletonList("SharedPreferenceCacheHelper"), "Create protected storage context failed", th, new Object[0]);
                context = contextCreateDeviceProtectedStorageContext;
                return context.getSharedPreferences(str, i);
            }
            context = contextCreateDeviceProtectedStorageContext;
        }
        return context.getSharedPreferences(str, i);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static synchronized C6295oo000oo000 m16610O0o00O0o00(Context context) {
        try {
            if (f16813O00ooO00oo == null) {
                f16813O00ooO00oo = new C6295oo000oo000(context, "_global_cache", true);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16813O00ooO00oo;
    }

    @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO
    /* renamed from: O000oŠO000o͗Š */
    public String mo16376O000oO000o(String str) {
        return m16612O0o0OO0o0O(str).getString(str, null);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public synchronized String m16611O0OooO0Ooo(String str, oOooOoOooO oooooooooo) {
        if (m16612O0o0OO0o0O(str).contains(str)) {
            return m16612O0o0OO0o0O(str).getString(str, null);
        }
        String strA = oooooooooo != null ? ((HardwareUtils.a) oooooooooo).a() : null;
        mo16378oOOoooOOoo(str, strA);
        return strA;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public IKVStore m16612O0o0OO0o0O(String str) {
        IKVStore iKVStore;
        return (!"device_id".equals(str) || (iKVStore = this.f16815oOOoooOOoo) == null) ? this.f16816oOoOoOoO : iKVStore;
    }

    @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO
    /* renamed from: oOOooşoOOooವş */
    public void mo16378oOOoooOOoo(String str, String str2) {
        if (this.f16814O000oO000o || !TextUtils.isEmpty(str2)) {
            IKVStore iKVStoreM16612O0o0OO0o0O = m16612O0o0OO0o0O(str);
            if (this.f16814O000oO000o && str2 == null) {
                iKVStoreM16612O0o0OO0o0O.putString(str, "");
            } else {
                iKVStoreM16612O0o0OO0o0O.putString(str, str2);
            }
        }
    }

    @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16379oOoOoOoO(String str) {
        IKVStore iKVStoreM16612O0o0OO0o0O = m16612O0o0OO0o0O(str);
        if (iKVStoreM16612O0o0OO0o0O != null && iKVStoreM16612O0o0OO0o0O.contains(str)) {
            iKVStoreM16612O0o0OO0o0O.remove(str);
        }
        super.mo16379oOoOoOoO(str);
    }

    public C6295oo000oo000(InitConfig initConfig, Context context, String str, String str2) {
        this.f16814O000oO000o = false;
        this.f16816oOoOoOoO = AbstractC6276oO0ooO0o.m16578oOooooOooo(initConfig, context, str);
        this.f16815oOOoooOOoo = AbstractC6276oO0ooO0o.m16578oOooooOooo(initConfig, context, str2);
    }
}
