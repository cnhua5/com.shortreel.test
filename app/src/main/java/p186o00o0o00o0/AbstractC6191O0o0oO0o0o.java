package p186o00o0o00o0;

import android.content.Context;
import com.bytedance.applog.store.kv.IKVStore;

/* renamed from: o00o0Ʃo00o0శƩ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6191O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final AbstractC6287oOo00oOo00 f16424oOooOoOooO = new oOooOoOooO();

    /* renamed from: o00o0Ʃo00o0శƩ.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends AbstractC6287oOo00oOo00 {
        @Override // p186o00o0o00o0.AbstractC6287oOo00oOo00
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Object mo16373oOooOoOooO(Object[] objArr) {
            return AbstractC6276oO0ooO0o.m16577oOooOoOooO((Context) objArr[0], "ug_install_settings_pref");
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class RunnableC6192oOooooOooo implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Context f16425oOOoooOOoo;

        public RunnableC6192oOooooOooo(Context context) {
            this.f16425oOOoooOOoo = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((IKVStore) AbstractC6191O0o0oO0o0o.f16424oOooOoOooO.m16602oOooooOooo(this.f16425oOOoooOOoo)).putBoolean("_install_started_v2", true);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m16371oOooOoOooO(Context context) {
        OO0oOOO0oO.f16512oOooOoOooO.submit(new RunnableC6192oOooooOooo(context));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m16372oOooooOooo() {
        return true;
    }
}
