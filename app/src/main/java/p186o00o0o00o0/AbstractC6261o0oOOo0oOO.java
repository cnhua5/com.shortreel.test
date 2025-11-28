package p186o00o0o00o0;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.store.kv.IKVStore;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: o00o0Ʃo00o0శƩ.o0oOOǃo0oOO࣒ǃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6261o0oOOo0oOO implements IKVStore {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Context f16721oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AtomicReference f16722oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f16723oOooooOooo;

    public AbstractC6261o0oOOo0oOO(String str, Context context, String str2) {
        AtomicReference atomicReference = new AtomicReference();
        this.f16722oOooOoOooO = atomicReference;
        this.f16723oOooooOooo = str;
        this.f16721oOoOoOoO = context;
        atomicReference.set(C6295oo000oo000.m16609O0Oo0O0Oo0(context, str2, 0));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract void mo16550O000oO000o(String str, String str2);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public abstract void mo16551O00ooO00oo(String str, Set set);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public abstract void mo16552O0O0oO0O0o(String str, boolean z);

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore clear() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences != null) {
            sharedPreferences.edit().clear().apply();
            return this;
        }
        LoggerImpl.global().warn("[{}][KVStore]clear failed, preferences == null, key: {}", this.f16723oOooooOooo);
        return this;
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public boolean contains(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]contains failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return false;
        }
        return sharedPreferences.contains(mo16555oOooOoOooO() + str);
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public Map getAll() {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences != null) {
            return sharedPreferences.getAll();
        }
        LoggerImpl.global().warn("[{}][KVStore]getAll failed, preferences == null, key: {}", this.f16723oOooooOooo);
        return null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract void mo16553oOOoooOOoo(String str, long j);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public abstract void mo16554oOoOoOoO(String str, int i);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract String mo16555oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract void mo16556oOooooOooo(String str);

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore putBoolean(String str, boolean z) {
        mo16556oOooooOooo(str);
        mo16552O0O0oO0O0o(str, z);
        return this;
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore putInt(String str, int i) {
        mo16556oOooooOooo(str);
        mo16554oOoOoOoO(str, i);
        return this;
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore putLong(String str, long j) {
        mo16556oOooooOooo(str);
        mo16553oOOoooOOoo(str, j);
        return this;
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore putString(String str, String str2) {
        mo16556oOooooOooo(str);
        mo16550O000oO000o(str, str2);
        return this;
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore putStringSet(String str, Set set) {
        mo16556oOooooOooo(str);
        if (set == null) {
            set = new HashSet();
        }
        mo16551O00ooO00oo(str, set);
        return this;
    }

    @Override // com.bytedance.applog.store.kv.IKVStore
    public IKVStore remove(String str) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16722oOooOoOooO.get();
        if (sharedPreferences == null) {
            LoggerImpl.global().warn("[{}][KVStore]remove failed, preferences == null, key: {}", this.f16723oOooooOooo, str);
            return this;
        }
        sharedPreferences.edit().remove(mo16555oOooOoOooO() + str).apply();
        return this;
    }
}
