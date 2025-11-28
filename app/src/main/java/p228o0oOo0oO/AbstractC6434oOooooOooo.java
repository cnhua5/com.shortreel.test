package p228o0oOo0oO;

import android.text.TextUtils;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.gson.Gson;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.work.CoreApplication;
import com.shortreel.drama.work.cg.ConfigsAppModel;
import com.shortreel.drama.work.mainP.TabModel;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p112Oo0OOo0O.O000oO000o;
import p167OoooOooo.InterfaceC1450oOooOoOooO;
import p212o0Ooo0Oo.oOoOoOoO;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: o0oO̽o0oOȣ̽.oOoooĚoOoooюĚ */
/* loaded from: classes6.dex */
public abstract class AbstractC6434oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int f17547oOoOoOoO = 0;

    /* renamed from: oOooOęoOooOၑę */
    public static ConfigsAppModel f17548oOooOoOooO = null;

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean f17549oOooooOooo = false;

    /* renamed from: o0oO̽o0oOȣ̽.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public class oOooOoOooO implements Callback {
        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            BaseLog.m12271oOooooOooo(": config init fail 2" + th.getMessage());
            oOoOoOoO.m16989oOoOoOoO().m17000O0oOOO0oOO(new oOoOoOoO(false));
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (!response.isSuccessful() || response.body() == null) {
                BaseLog.m12271oOooooOooo(": config init fail 1");
                return;
            }
            AbstractC6434oOooooOooo.f17548oOooOoOooO = (ConfigsAppModel) response.body();
            MmKvManager.m12196O0oOOO0oOO("app_config", new Gson().toJson(AbstractC6434oOooooOooo.f17548oOooOoOooO));
            if (!AbstractC6434oOooooOooo.f17549oOooooOooo) {
                AbstractC6434oOooooOooo.f17549oOooooOooo = true;
                oOoOoOoO.m16989oOoOoOoO().m17000O0oOOO0oOO(new oOoOoOoO(true));
                O000oO000o.m2522O0Oo0O0Oo0("Application", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), "initConfig", "", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00(m.nno, AbstractC6434oOooooOooo.f17548oOooOoOooO.toString()));
                BaseLog.m12271oOooooOooo(": config init success");
                p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18160oOooOoOooO);
            }
            if (AbstractC6434oOooooOooo.f17548oOooOoOooO == null || AbstractC6434oOooooOooo.f17548oOooOoOooO.delayConfigTime <= 0 || AbstractC6434oOooooOooo.f17548oOooOoOooO.retryGetConfig <= 0 || AbstractC6434oOooooOooo.f17547oOoOoOoO >= AbstractC6434oOooooOooo.f17548oOooOoOooO.retryGetConfig) {
                return;
            }
            AbstractC6434oOooooOooo.f17547oOoOoOoO++;
            AbstractC6434oOooooOooo.m17321O0Oo0O0Oo0(AbstractC6434oOooooOooo.f17548oOooOoOooO.delayConfigTime);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static void m17321O0Oo0O0Oo0(int i) {
        p113Oo0OOo0O.oOooOoOooO.m2534oOoOoOoO().postDelayed(new Runnable() { // from class: o0oO̽o0oOȣ̽.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6434oOooooOooo.m17331oOooOoOooO();
            }
        }, i * 1000);
    }

    /* renamed from: O0OooūO0Oooېū */
    public static ConfigsAppModel m17322O0OooO0Ooo() {
        if (f17548oOooOoOooO == null) {
            String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("app_config");
            if (!TextUtils.isEmpty(strM12190O0Oo0O0Oo0)) {
                ConfigsAppModel configsAppModel = (ConfigsAppModel) new Gson().fromJson(strM12190O0Oo0O0Oo0, ConfigsAppModel.class);
                f17548oOooOoOooO = configsAppModel;
                configsAppModel.mRewardAd = "n68b9076294ce7";
            }
        }
        if (f17548oOooOoOooO == null) {
            f17548oOooOoOooO = new ConfigsAppModel();
        }
        ConfigsAppModel configsAppModel2 = f17548oOooOoOooO;
        configsAppModel2.configHasComplete = f17549oOooooOooo;
        List<TabModel> list = configsAppModel2.tabsV2;
        if (list == null || list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TabModel("home", true));
            arrayList.add(new TabModel("recommend", false, "#1F1F1F"));
            arrayList.add(new TabModel("my"));
            f17548oOooOoOooO.tabsV2 = arrayList;
        }
        return f17548oOooOoOooO;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static String m17323O0o00O0o00() {
        return MmKvManager.m12190O0Oo0O0Oo0("auth_token");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static String m17324O0o0OO0o0O() {
        return MmKvManager.m12190O0Oo0O0Oo0("auth_uid");
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static boolean m17325O0o0oO0o0o() {
        return !OOo0OOo0.m10724oOooooOooo(m17323O0o00O0o00());
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m17326O0oO0O0oO0() {
        HashMap map = new HashMap();
        map.put("apps", new Gson().toJson(p103Oo00Oo00.oOoOoOoO.m2197oOooooOooo(CoreApplication.get())));
        map.put("bpp", p123Oo0oOo0o.oOooOoOooO.m2799oOooOoOooO(CoreApplication.get()) ? "1" : "0");
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4196O0O0oO0O0o(map).enqueue(new oOooOoOooO());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static void m17327O0oOOO0oOO(Map map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("launch", new Gson().toJson(map));
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4196O0O0oO0O0o(map2).enqueue(new C0694oOooooOooo());
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static void m17328O0oOoO0oOo(String str) {
        MmKvManager.m12196O0oOOO0oOO("auth_token", str);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ void m17331oOooOoOooO() {
        O000oO000o.m2522O0Oo0O0Oo0("Application", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), "delayInitConfig", "", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("retryGetNum", String.valueOf(f17547oOoOoOoO)));
        m17326O0oO0O0oO0();
    }

    /* renamed from: o0oO̽o0oOȣ̽.oOoooĚoOoooюĚ$oOoooĚoOoooюĚ */
    public class C0694oOooooOooo implements Callback {
        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
        }
    }
}
