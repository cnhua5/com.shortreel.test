package p186o00o0o00o0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.airbnb.lottie.O0ooO0oo;
import com.bytedance.applog.log.LoggerImpl;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.OO0o0ȵOO0o0ڰȵ, reason: invalid class name */
/* loaded from: classes3.dex */
public class OO0o0OO0o0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int f16495O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static o0000o0000 f16496O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static o0000o0000 f16497O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static long f16498O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String f16499O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Map f16500O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final Map f16501O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static o0000o0000 f16502O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final HashSet f16503O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static volatile OO0o0OO0o0 f16504O0oOOO0oOO;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final C6251o0OOoo0OOo f16505oOOoooOOoo = new C6251o0OOoo0OOo(null, "@APPLOG_APP_USE");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean f16494O000oO000o = false;

    static {
        Arrays.asList("android.arch.lifecycle.ReportFragment", "androidx.lifecycle.ReportFragment");
        Collections.singletonList("com.bumptech.glide.manager.SupportRequestManagerFragment");
        f16495O00ooO00oo = 0;
        f16500O0o00O0o00 = new HashMap();
        f16501O0o0OO0o0O = new ConcurrentHashMap();
        f16503O0oO0O0oO0 = new HashSet(8);
        f16504O0oOOO0oOO = null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static synchronized OO0o0OO0o0 m16462oOOoooOOoo(Application application) {
        try {
            if (f16504O0oOOO0oOO == null) {
                f16504O0oOOO0oOO = new OO0o0OO0o0();
                application.registerActivityLifecycleCallbacks(f16504O0oOOO0oOO);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16504O0oOOO0oOO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static o0000o0000 m16463oOoOoOoO(boolean z, o0000o0000 o0000o0000Var, long j) {
        o0000o0000 o0000o0000Var2 = (o0000o0000) o0000o0000Var.clone();
        o0000o0000Var2.m16452O00ooO00oo(j);
        long j2 = j - o0000o0000Var.f16476O00ooO00oo;
        if (j2 <= 0) {
            j2 = 1000;
        }
        o0000o0000Var2.f16653OOoOOOoO = j2;
        o0000o0000Var2.f16663OoOoOOoOoO = z;
        O0OOoO0OOo.m16352O000oO000o(o0000o0000Var2, new C6232OoOoOoOo(o0000o0000Var2));
        LoggerImpl.global().debug("[Navigator] pausePage page.name：{}, duration：{}", o0000o0000Var2.f16655Oo0OOOo0OO, Long.valueOf(o0000o0000Var2.f16653OOoOOOoO));
        O0OOoO0OOo.m16356oOOoooOOoo(new C6321oooooooo(o0000o0000Var2), new O0o0O0o0());
        return o0000o0000Var2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static o0000o0000 m16464oOooOoOooO() {
        o0000o0000 o0000o0000Var = f16496O0O0oO0O0o;
        o0000o0000 o0000o0000Var2 = f16497O0OOoO0OOo;
        if (o0000o0000Var2 != null) {
            return o0000o0000Var2;
        }
        if (o0000o0000Var != null) {
            return o0000o0000Var;
        }
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static o0000o0000 m16465oOooooOooo(Class cls, boolean z, String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
        o0000o0000 o0000o0000Var = new o0000o0000();
        o0000o0000Var.f16664OoOooOoOoo = cls;
        if (TextUtils.isEmpty(str2)) {
            o0000o0000Var.f16655Oo0OOOo0OO = str;
        } else {
            o0000o0000Var.f16655Oo0OOOo0OO = str + ":" + str2;
        }
        o0000o0000Var.m16452O00ooO00oo(j);
        o0000o0000Var.f16660OoO0oOoO0o = j;
        o0000o0000Var.f16653OOoOOOoO = -1L;
        o0000o0000 o0000o0000Var2 = f16502O0o0oO0o0o;
        o0000o0000Var.f16654Oo00oOo00o = o0000o0000Var2 != null ? o0000o0000Var2.f16655Oo0OOOo0OO : "";
        if (str3 == null) {
            str3 = "";
        }
        o0000o0000Var.f16656Oo0OoOo0Oo = str3;
        o0000o0000Var.f16657Oo0o0Oo0o0 = o0000o0000Var2 != null ? o0000o0000Var2.f16656Oo0OoOo0Oo : "";
        if (str4 == null) {
            str4 = "";
        }
        o0000o0000Var.f16658Oo0oOOo0oO = str4;
        o0000o0000Var.f16661OoO0OoO0 = o0000o0000Var2 != null ? o0000o0000Var2.f16658Oo0oOOo0oO : "";
        o0000o0000Var.f16489O0ooO0oo = jSONObject;
        o0000o0000Var.f16663OoOoOOoOoO = z;
        O0OOoO0OOo.m16352O000oO000o(o0000o0000Var, new C6232OoOoOoOo(o0000o0000Var));
        f16502O0o0oO0o0o = o0000o0000Var;
        LoggerImpl.global().debug("[Navigator] resumePage page.name：{}", o0000o0000Var.f16655Oo0OOOo0OO);
        return o0000o0000Var;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m16466O000oO000o(Activity activity, int i) {
        o0000o0000 o0000o0000VarM16465oOooooOooo = m16465oOooooOooo(activity.getClass(), false, activity.getClass().getName(), "", O00ooO00oo.m16345oOooooOooo(activity), O00ooO00oo.m16344oOooOoOooO(activity), System.currentTimeMillis(), O00ooO00oo.m16343oOoOoOoO(activity));
        f16496O0O0oO0O0o = o0000o0000VarM16465oOooooOooo;
        o0000o0000VarM16465oOooooOooo.f16659OoO0OOoO0O = !f16503O0oO0O0oO0.remove(Integer.valueOf(i)) ? 1 : 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        f16503O0oO0O0oO0.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        f16503O0oO0O0oO0.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f16505oOOoooOOoo.m16543oOooOoOooO(jCurrentTimeMillis);
        f16494O000oO000o = false;
        LoggerImpl.global().debug("[Navigator] onActivityPaused:{}", activity != null ? activity.getClass().getName() : "");
        Iterator it = f16501O0o0OO0o0O.values().iterator();
        while (it.hasNext()) {
            O0ooO0oo.m6003oOooOoOooO(it.next());
        }
        f16501O0o0OO0o0O.clear();
        o0000o0000 o0000o0000Var = f16496O0O0oO0O0o;
        if (o0000o0000Var != null) {
            f16499O0OooO0Ooo = o0000o0000Var.f16655Oo0OOOo0OO;
            f16498O0Oo0O0Oo0 = jCurrentTimeMillis;
            m16463oOoOoOoO(false, o0000o0000Var, jCurrentTimeMillis);
            f16496O0O0oO0O0o = null;
            if (activity != null) {
                activity.isChild();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        f16505oOOoooOOoo.m16542oOoOoOoO(jCurrentTimeMillis);
        f16494O000oO000o = true;
        String strM16345oOooooOooo = O00ooO00oo.m16345oOooooOooo(activity);
        LoggerImpl.global().debug("[Navigator] onActivityResumed:{} {}", strM16345oOooooOooo, activity.getClass().getName());
        o0000o0000 o0000o0000VarM16465oOooooOooo = m16465oOooooOooo(activity.getClass(), false, activity.getClass().getName(), "", strM16345oOooooOooo, O00ooO00oo.m16344oOooOoOooO(activity), jCurrentTimeMillis, O00ooO00oo.m16343oOoOoOoO(activity));
        f16496O0O0oO0O0o = o0000o0000VarM16465oOooooOooo;
        o0000o0000VarM16465oOooooOooo.f16659OoO0OOoO0O = !f16503O0oO0O0oO0.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        activity.isChild();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        f16495O00ooO00oo++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (f16499O0OooO0Ooo != null) {
            int i = f16495O00ooO00oo - 1;
            f16495O00ooO00oo = i;
            if (i <= 0) {
                f16499O0OooO0Ooo = null;
                f16498O0Oo0O0Oo0 = 0L;
                O0OOoO0OOo.m16357oOoOoOoO(new C6193O0oO0O0oO0());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
