package p198o0O0o0O0;

import android.app.Activity;
import android.text.TextUtils;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.drama.work.Info.HomeInfoModel;
import java.util.HashMap;
import java.util.Map;
import p112Oo0OOo0O.O000oO000o;
import p167OoooOooo.InterfaceC1450oOooOoOooO;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: o0O0̸o0O0ဂ̸.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: o0O0̸o0O0ဂ̸.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public class C0686oOooOoOooO implements Callback {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final /* synthetic */ Activity f17082oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ Callback f17083oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ String f17084oOooooOooo;

        public C0686oOooOoOooO(Callback callback, String str, Activity activity) {
            this.f17083oOooOoOooO = callback;
            this.f17084oOooooOooo = str;
            this.f17082oOoOoOoO = activity;
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
            Callback callback = this.f17083oOooOoOooO;
            if (callback != null) {
                callback.onFailure(call, th);
            }
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            Callback callback = this.f17083oOooOoOooO;
            if (callback != null) {
                callback.onResponse(call, response);
            }
            if (!response.isSuccessful() || response.body() == null) {
                return;
            }
            HomeInfoModel homeInfoModel = (HomeInfoModel) response.body();
            oOooOoOooO.m16867oOooooOooo(this.f17084oOooooOooo, "autoAction", "timerInfo", AbstractC5188Oo0OoOo0Oo.m10907O0oOOO0oOO("autoAction", OOo0OOo0.m10720O000oO000o(homeInfoModel.autoAction), "autoParam0", OOo0OOo0.m10720O000oO000o(homeInfoModel.autoParam0), "autoParam1", OOo0OOo0.m10720O000oO000o(homeInfoModel.autoParam1), "autoParam2", OOo0OOo0.m10720O000oO000o(homeInfoModel.autoParam2), "scene", OOo0OOo0.m10720O000oO000o(this.f17084oOooooOooo)));
            if (TextUtils.isEmpty(homeInfoModel.autoAction)) {
                return;
            }
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this.f17082oOoOoOoO, homeInfoModel.autoAction, homeInfoModel.autoParam0, homeInfoModel.autoParam1, homeInfoModel.autoParam2, this.f17084oOooooOooo);
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m16864oOOoooOOoo(Activity activity, String str, String str2, Callback callback) {
        m16865oOoOoOoO(activity, str, str2, "", callback);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m16865oOoOoOoO(Activity activity, String str, String str2, String str3, Callback callback) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            str = "video_home";
        }
        map.put("scene", str);
        if (!TextUtils.isEmpty(str2)) {
            map.put("action", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put("launch", str3);
        }
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4195O00ooO00oo(map).enqueue(new C0686oOooOoOooO(callback, str, activity));
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static void m16867oOooooOooo(String str, String str2, String str3, Map map) {
        O000oO000o.m2522O0Oo0O0Oo0(str, "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), str2, str3, map);
    }
}
