package p186o00o0o00o0;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: o00o0Ʃo00o0శƩ.O0ooOȬO0ooOࡈȬ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6197O0ooOO0ooO extends AbstractC6215OOoOOOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ConcurrentHashMap f16436O000oO000o = new ConcurrentHashMap();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final C6210OOo0OOo0 f16437O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Account f16438oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final AccountManager f16439oOoOoOoO;

    /* renamed from: o00o0Ʃo00o0శƩ.O0ooOȬO0ooOࡈȬ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Account f16441oOOoooOOoo;

        public oOooOoOooO(Account account) {
            this.f16441oOOoooOOoo = account;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C6197O0ooOO0ooO.this.f16436O000oO000o.size() > 0) {
                    C6197O0ooOO0ooO c6197O0ooOO0ooO = C6197O0ooOO0ooO.this;
                    if (c6197O0ooOO0ooO.f16439oOoOoOoO == null) {
                        return;
                    }
                    for (Map.Entry entry : c6197O0ooOO0ooO.f16436O000oO000o.entrySet()) {
                        if (entry != null) {
                            C6197O0ooOO0ooO.this.f16439oOoOoOoO.setUserData(this.f16441oOOoooOOoo, (String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    C6197O0ooOO0ooO.this.f16436O000oO000o.clear();
                }
            } catch (Throwable th) {
                C6197O0ooOO0ooO.this.f16437O00ooO00oo.f16562OoO0OOoO0O.error(Collections.singletonList("AccountCacheHelper"), "Set account failed", th, new Object[0]);
            }
        }
    }

    public C6197O0ooOO0ooO(C6210OOo0OOo0 c6210OOo0OOo0, Context context) {
        this.f16437O00ooO00oo = c6210OOo0OOo0;
        this.f16439oOoOoOoO = AccountManager.get(context);
    }

    @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String mo16376O000oO000o(String str) {
        Account account = this.f16438oOOoooOOoo;
        if (account == null) {
            return (String) this.f16436O000oO000o.get(str);
        }
        try {
            return this.f16439oOoOoOoO.getUserData(account, str);
        } catch (Throwable th) {
            this.f16437O00ooO00oo.f16562OoO0OOoO0O.error(Collections.singletonList("AccountCacheHelper"), "Get user data failed", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m16377O0Oo0O0Oo0(Account account) {
        if (account != null) {
            this.f16438oOOoooOOoo = account;
            if (this.f16436O000oO000o.size() <= 0) {
                return;
            }
            this.f16589oOooooOooo.post(new oOooOoOooO(account));
        }
    }

    @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo16378oOOoooOOoo(String str, String str2) {
        Account account = this.f16438oOOoooOOoo;
        if (account == null) {
            this.f16436O000oO000o.put(str, str2);
            return;
        }
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.f16439oOoOoOoO.setUserData(account, str, str2);
        } catch (Throwable th) {
            this.f16437O00ooO00oo.f16562OoO0OOoO0O.error(Collections.singletonList("AccountCacheHelper"), "Set user data failed", th, new Object[0]);
        }
    }

    @Override // p186o00o0o00o0.AbstractC6215OOoOOOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo16379oOoOoOoO(String str) {
        AccountManager accountManager;
        this.f16436O000oO000o.remove(str);
        try {
            Account account = this.f16438oOOoooOOoo;
            if (account != null && (accountManager = this.f16439oOoOoOoO) != null) {
                accountManager.setUserData(account, str, null);
            }
        } catch (Throwable unused) {
        }
        AbstractC6215OOoOOOoO abstractC6215OOoOOOoO = this.f16588oOooOoOooO;
        if (abstractC6215OOoOOOoO != null) {
            abstractC6215OOoOOOoO.mo16379oOoOoOoO(str);
        }
    }
}
