package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.store.kv.IKVStore;
import java.util.UUID;

/* renamed from: o00o0Ʃo00o0శƩ.o0oo0ǅo0oo0࣪ǅ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6263o0oo0o0oo0 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static AbstractC6255o0Oooo0Ooo f16726oOooOoOooO = new oOooOoOooO();

    /* renamed from: o00o0Ʃo00o0శƩ.o0oo0ǅo0oo0࣪ǅ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO extends AbstractC6255o0Oooo0Ooo {
        @Override // p186o00o0o00o0.AbstractC6255o0Oooo0Ooo
        /* renamed from: oOooOęoOooOၑę */
        public Object mo16545oOooOoOooO(Object[] objArr) {
            IKVStore iKVStore = (IKVStore) objArr[0];
            String string = iKVStore.getString("cdid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            iKVStore.putString("cdid", string2);
            return string2;
        }
    }
}
