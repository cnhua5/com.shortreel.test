package p186o00o0o00o0;

import android.accounts.Account;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.store.kv.IKVStore;
import com.bytedance.applog.util.HardwareUtils;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: o00o0Ʃo00o0శƩ.oooOOȌoooOOšȌ */
/* loaded from: classes3.dex */
public class C6319oooOOoooOO {

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static String f16885O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static String f16886O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public static volatile String f16887O0OooO0Ooo;

    /* renamed from: O000oŠO000o͗Š */
    public final C6210OOo0OOo0 f16888O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C6322oooooooo f16889O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final List f16890O0O0oO0O0o = Collections.singletonList("DeviceParamsProvider");

    /* renamed from: oOOooşoOOooವş */
    public final String f16891oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C6197O0ooOO0ooO f16892oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Context f16893oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public AbstractC6215OOoOOOoO f16894oOooooOooo;

    public C6319oooOOoooOO(C6210OOo0OOo0 c6210OOo0OOo0, Context context, C6322oooooooo c6322oooooooo, C6197O0ooOO0ooO c6197O0ooOO0ooO) {
        this.f16888O000oO000o = c6210OOo0OOo0;
        this.f16889O00ooO00oo = c6322oooooooo;
        this.f16891oOOoooOOoo = c6322oooooooo.f16918oOoOoOoO.getLocalTest() ? "_local" : "";
        Context applicationContext = context.getApplicationContext();
        this.f16893oOooOoOooO = applicationContext;
        C6310ooOOoooOOo c6310ooOOoooOOo = new C6310ooOOoooOOo();
        this.f16892oOoOoOoO = c6197O0ooOO0ooO;
        InitConfig initConfig = c6322oooooooo.f16918oOoOoOoO;
        C6295oo000oo000 c6295oo000oo000 = new C6295oo000oo000(initConfig, applicationContext, "snssdk_openudid", initConfig.getSpName());
        this.f16894oOooooOooo = c6295oo000oo000;
        c6295oo000oo000.f16588oOooOoOooO = c6197O0ooOO0ooO;
        if (!c6322oooooooo.f16918oOoOoOoO.getAnonymous()) {
            new Thread(new RunnableC6305oo0ooo0o(c6310ooOOoooOOo)).start();
        }
        m16688oOoOoOoO(c6322oooooooo.f16918oOoOoOoO.getAccount());
    }

    /* renamed from: O000oŠO000o͗Š */
    public String m16684O000oO000o() {
        if (!TextUtils.isEmpty(f16887O0OooO0Ooo)) {
            return f16887O0OooO0Ooo;
        }
        f16887O0OooO0Ooo = this.f16894oOooooOooo.m16477O0O0oO0O0o("", "");
        return f16887O0OooO0Ooo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public void m16685O00ooO00oo(String str) {
        if (!AbstractC6307ooO0OooO0O.m16653O0oo0O0oo0(str) || AbstractC6307ooO0OooO0O.m16655O0ooO0oo(str, f16887O0OooO0Ooo)) {
            return;
        }
        f16887O0OooO0Ooo = this.f16894oOooooOooo.m16477O0O0oO0O0o(str, f16887O0OooO0Ooo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String m16686O0O0oO0O0o() {
        String secureAndroidId;
        boolean z;
        if (!TextUtils.isEmpty(f16885O0OOoO0OOo)) {
            return f16885O0OOoO0OOo;
        }
        C6322oooooooo c6322oooooooo = this.f16889O00ooO00oo;
        if (!c6322oooooooo.f16918oOoOoOoO.isAndroidIdEnabled() || c6322oooooooo.m16692O00ooO00oo("openudid")) {
            secureAndroidId = "";
            z = false;
        } else {
            secureAndroidId = HardwareUtils.getSecureAndroidId(this.f16893oOooOoOooO);
            z = true;
        }
        String strM16690oOooooOooo = m16690oOooooOooo(secureAndroidId, z);
        if (!TextUtils.isEmpty(strM16690oOooooOooo)) {
            StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo(strM16690oOooooOooo);
            sbM16348oOooooOooo.append(this.f16891oOOoooOOoo);
            strM16690oOooooOooo = sbM16348oOooooOooo.toString();
        }
        if (!TextUtils.isEmpty(strM16690oOooooOooo)) {
            f16885O0OOoO0OOo = strM16690oOooooOooo;
        }
        return strM16690oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş */
    public void m16687oOOoooOOoo(String str) {
        this.f16894oOooooOooo.mo16379oOoOoOoO(str);
        this.f16888O000oO000o.f16562OoO0OOoO0O.debug(this.f16890O0O0oO0O0o, "DeviceParamsProvider#clear clearKey=" + str + " sDeviceId=" + f16887O0OooO0Ooo, new Object[0]);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void m16688oOoOoOoO(Account account) {
        C6197O0ooOO0ooO c6197O0ooOO0ooO = this.f16892oOoOoOoO;
        if (c6197O0ooOO0ooO != null) {
            c6197O0ooOO0ooO.m16377O0Oo0O0Oo0(account);
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public String m16689oOooOoOooO() {
        if (!TextUtils.isEmpty(f16886O0Oo0O0Oo0)) {
            return f16886O0Oo0O0Oo0;
        }
        try {
            IKVStore iKVStoreM16578oOooooOooo = AbstractC6276oO0ooO0o.m16578oOooooOooo(this.f16889O00ooO00oo.f16918oOoOoOoO, this.f16893oOooOoOooO, "snssdk_openudid");
            String string = iKVStoreM16578oOooooOooo.getString("clientudid", null);
            if (AbstractC6307ooO0OooO0O.m16673Ooo0oOoo0o(string)) {
                this.f16892oOoOoOoO.m16476O00ooO00oo(string, null);
            } else {
                string = UUID.randomUUID().toString();
                iKVStoreM16578oOooooOooo.putString("clientudid", string);
            }
            if (!TextUtils.isEmpty(string)) {
                string = string + this.f16891oOOoooOOoo;
            }
            f16886O0Oo0O0Oo0 = string;
            return string;
        } catch (Throwable th) {
            this.f16888O000oO000o.f16562OoO0OOoO0O.error(this.f16890O0O0oO0O0o, "getClientUDID failed", th, new Object[0]);
            return "";
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final String m16690oOooooOooo(String str, boolean z) {
        try {
            if (AbstractC6307ooO0OooO0O.m16673Ooo0oOoo0o(str) && !"9774d56d682e549c".equals(str)) {
                return this.f16894oOooooOooo.m16478O0OOoO0OOo(null, str);
            }
            IKVStore iKVStoreM16578oOooooOooo = AbstractC6276oO0ooO0o.m16578oOooooOooo(this.f16889O00ooO00oo.f16918oOoOoOoO, this.f16893oOooOoOooO, "snssdk_openudid");
            String string = iKVStoreM16578oOooooOooo.getString(z ? "openudid" : "openudid_uuid", null);
            if (AbstractC6307ooO0OooO0O.m16673Ooo0oOoo0o(string)) {
                this.f16892oOoOoOoO.m16478O0OOoO0OOo(string, null);
                return string;
            }
            String string2 = new BigInteger(80, new SecureRandom()).toString(16);
            if (string2.charAt(0) == '-') {
                string2 = string2.substring(1);
            }
            int length = 13 - string2.length();
            if (length > 0) {
                StringBuilder sb = new StringBuilder();
                while (length > 0) {
                    sb.append('F');
                    length--;
                }
                sb.append(string2);
                string2 = sb.toString();
            }
            iKVStoreM16578oOooooOooo.putString(z ? "openudid" : "openudid_uuid", string2);
            return string2;
        } catch (Throwable th) {
            this.f16888O000oO000o.f16562OoO0OOoO0O.error(this.f16890O0O0oO0O0o, "getOpenUdid failed", th, new Object[0]);
            return str;
        }
    }
}
