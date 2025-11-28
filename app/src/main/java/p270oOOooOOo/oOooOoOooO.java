package p270oOOooOOo;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.IDataObserver;
import com.pandora.common.applog.AppLogWrapper;
import com.pandora.ttlicense2.LicenseManager;
import com.pandora.vod.VodSDK;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;
import p276oOo0oOo0.C6533oOooooOooo;
import p309ooO0ooO0.AbstractC6606oOooooOooo;

/* renamed from: oOOoˣoOOońˣ.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean f18177oOoOoOoO = true;

    /* renamed from: oOooOęoOooOၑę */
    public static p276oOo0oOo0.oOooOoOooO f18178oOooOoOooO = null;

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean f18179oOooooOooo = true;

    /* renamed from: O000oŠO000o͗Š */
    public static String m18095O000oO000o() {
        return m18097O0O0oO0O0o().m18173oOoOoOoO();
    }

    /* renamed from: O00ooťO00ooӂť */
    public static String m18096O00ooO00oo() {
        return m18097O0O0oO0O0o().m18172oOOoooOOoo();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static synchronized p276oOo0oOo0.oOooOoOooO m18097O0O0oO0O0o() {
        return f18178oOooOoOooO;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static String m18098O0OOoO0OOo() {
        if (!p309ooO0ooO0.oOooOoOooO.m18624oOoOoOoO() || AppLogWrapper.getAppLogInstance() == null) {
            return "";
        }
        String did = AppLogWrapper.getDid();
        if (TextUtils.isEmpty(did)) {
            AppLogWrapper.getAppLogInstance().addDataObserver(new C0705oOooOoOooO());
        }
        return did;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static String m18099O0Oo0O0Oo0() {
        return "1.47.200.2";
    }

    /* renamed from: O0OooūO0Oooېū */
    public static void m18100O0OooO0Ooo(p276oOo0oOo0.oOooOoOooO oooooooooo) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        m18110OOOoOOOo(oooooooooo);
        AbstractC6606oOooooOooo.m18630oOooOoOooO("Env", "init TTSDK Version " + m18099O0Oo0O0Oo0() + " " + oooooooooo);
        m18103O0o0oO0o0o(oooooooooo);
        m18101O0o00O0o00(oooooooooo);
        m18108O0oooO0ooo(oooooooooo);
        m18104O0oO0O0oO0();
        m18102O0o0OO0o0O(oooooooooo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static void m18101O0o00O0o00(p276oOo0oOo0.oOooOoOooO oooooooooo) {
        f18177oOoOoOoO = f18177oOoOoOoO || oooooooooo.m18171O0o0oO0o0o();
        if (f18179oOooooOooo && p309ooO0ooO0.oOooOoOooO.m18624oOoOoOoO() && oooooooooo != null) {
            p309ooO0ooO0.oOooOoOooO.m18626oOooooOooo(oooooooooo.m18164O00ooO00oo(), oooooooooo.m18175oOooooOooo(), oooooooooo.m18172oOOoooOOoo(), oooooooooo.m18174oOooOoOooO(), f18177oOoOoOoO, oooooooooo.m18169O0o00O0o00());
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static void m18102O0o0OO0o0O(p276oOo0oOo0.oOooOoOooO oooooooooo) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (oooooooooo.m18170O0o0OO0o0O()) {
            try {
                Class<?> cls = Class.forName("com.ss.bduploader.cloudcontrol.UploadCloudControl");
                cls.getMethod("loadCloudControl", p276oOo0oOo0.oOooOoOooO.class).invoke(cls, oooooooooo);
            } catch (Exception e) {
                AbstractC6606oOooooOooo.m18629oOoOoOoO("Env", "initImageXUploadCloudControl failed:" + e.getMessage());
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static void m18103O0o0oO0o0o(p276oOo0oOo0.oOooOoOooO oooooooooo) {
        Context contextM18164O00ooO00oo = oooooooooo.m18164O00ooO00oo();
        String strM18166O0OOoO0OOo = oooooooooo.m18166O0OOoO0OOo();
        if (contextM18164O00ooO00oo == null) {
            return;
        }
        try {
            LicenseManager.init(contextM18164O00ooO00oo);
            if (TextUtils.isEmpty(strM18166O0OOoO0OOo)) {
                return;
            }
            LicenseManager.getInstance().addLicense(strM18166O0OOoO0OOo, oooooooooo.m18165O0O0oO0O0o());
        } catch (Exception e) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO("Env", "initLicense exception:" + e);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static void m18104O0oO0O0oO0() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (TextUtils.isEmpty(m18098O0OOoO0OOo()) && p309ooO0ooO0.oOooOoOooO.m18624oOoOoOoO()) {
            return;
        }
        m18105O0oOOO0oOO();
        m18106O0oOoO0oOo();
        m18107O0oo0O0oo0();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static void m18105O0oOOO0oOO() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.pandora.ttlivestrategy.TTLiveStrategySDK");
            cls.getMethod("init", C6533oOooooOooo.class).invoke(cls, m18097O0O0oO0O0o().m18167O0Oo0O0Oo0());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static void m18106O0oOoO0oOo() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.pandora.live.player.TTVeLivePlayerSDK");
            cls.getMethod("setLogConfig", C6533oOooooOooo.class).invoke(cls, m18097O0O0oO0O0o().m18167O0Oo0O0Oo0());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static void m18107O0oo0O0oo0() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.pandora.live.TTVeLivePusherSDK");
            cls.getMethod("setLogConfig", C6533oOooooOooo.class).invoke(cls, m18097O0O0oO0O0o().m18167O0Oo0O0Oo0());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static void m18108O0oooO0ooo(p276oOo0oOo0.oOooOoOooO oooooooooo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m18109O0ooO0oo(oooooooooo);
        try {
            VodSDK.class.getMethod("init", p276oOo0oOo0.oOooOoOooO.class).invoke(VodSDK.class, oooooooooo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static void m18109O0ooO0oo(p276oOo0oOo0.oOooOoOooO oooooooooo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            VodSDK.class.getMethod("initLog", Context.class, String.class).invoke(VodSDK.class, oooooooooo.m18164O00ooO00oo(), "");
        } catch (Exception e) {
            AbstractC6606oOooooOooo.m18630oOooOoOooO("Env", "initVodLog " + e);
            e.printStackTrace();
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public static synchronized void m18110OOOoOOOo(p276oOo0oOo0.oOooOoOooO oooooooooo) {
        f18178oOooOoOooO = oooooooooo;
    }

    /* renamed from: oOOooşoOOooವş */
    public static String m18111oOOoooOOoo() {
        return m18097O0O0oO0O0o().m18175oOooooOooo();
    }

    /* renamed from: oOOoˣoOOońˣ.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public static class C0705oOooOoOooO implements IDataObserver {
        @Override // com.bytedance.applog.IDataObserver
        public void onIdLoaded(String str, String str2, String str3) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            AbstractC6606oOooooOooo.m18628oOOoooOOoo("Env", "getDeviceID addDataObserver,onIdLoaded:" + str + ",s1:" + str2 + ",s2:" + str3);
            oOooOoOooO.m18105O0oOOO0oOO();
            oOooOoOooO.m18106O0oOoO0oOo();
            oOooOoOooO.m18107O0oo0O0oo0();
        }

        @Override // com.bytedance.applog.IDataObserver
        public void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            AbstractC6606oOooooOooo.m18628oOOoooOOoo("Env", "getDeviceID addDataObserver,onRemoteIdGet:" + str + ",s1:" + str2 + ",s2:" + str3);
            oOooOoOooO.m18105O0oOOO0oOO();
            oOooOoOooO.m18106O0oOoO0oOo();
            oOooOoOooO.m18107O0oo0O0oo0();
        }

        @Override // com.bytedance.applog.IDataObserver
        public void onAbVidsChange(String str, String str2) {
        }

        @Override // com.bytedance.applog.IDataObserver
        public void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        }

        @Override // com.bytedance.applog.IDataObserver
        public void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        }
    }
}
