package p186o00o0o00o0;

import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IAppLogInstance;
import java.util.Iterator;

/* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ */
/* loaded from: classes3.dex */
public abstract class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę */
    public static O000oO000o f16414oOooOoOooO = new C6187oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ */
    public static O000oO000o f16415oOooooOooo = new C6188oOooooOooo();

    /* renamed from: oOoOŞoOoO๓Ş */
    public static O000oO000o f16413oOoOoOoO = new oOoOoOoO();

    /* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ$O000oŠO000o͗Š */
    public interface O000oO000o {
        boolean a(C6210OOo0OOo0 c6210OOo0OOo0);
    }

    /* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ$O00ooťO00ooӂť */
    public interface O00ooO00oo {
        OO0OOO0O a();
    }

    /* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ$oOOooşoOOooವş */
    public interface oOOoooOOoo {
        void a(C6210OOo0OOo0 c6210OOo0OOo0);
    }

    /* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ$oOoOŞoOoO๓Ş */
    public static class oOoOoOoO implements O000oO000o {
        @Override // p186o00o0o00o0.O0OOoO0OOo.O000oO000o
        public boolean a(C6210OOo0OOo0 c6210OOo0OOo0) {
            return !(c6210OOo0OOo0.getInitConfig() != null && c6210OOo0OOo0.getInitConfig().isPageMetaAnnotationEnable());
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
    public static class C6187oOooOoOooO implements O000oO000o {
        @Override // p186o00o0o00o0.O0OOoO0OOo.O000oO000o
        public boolean a(C6210OOo0OOo0 c6210OOo0OOo0) {
            return c6210OOo0OOo0.isH5CollectEnable();
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ */
    public static class C6188oOooooOooo implements O000oO000o {
        @Override // p186o00o0o00o0.O0OOoO0OOo.O000oO000o
        public boolean a(C6210OOo0OOo0 c6210OOo0OOo0) {
            return c6210OOo0OOo0.getInitConfig() != null && c6210OOo0OOo0.getInitConfig().isHandleLifeCycle();
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static void m16352O000oO000o(OO0OOO0O oo0ooo0o, O000oO000o o000oO000o) {
        for (C6210OOo0OOo0 c6210OOo0OOo0 : C6210OOo0OOo0.f16537Ooo0oOoo0o) {
            if (o000oO000o.a(c6210OOo0OOo0)) {
                c6210OOo0OOo0.receive(oo0ooo0o.clone());
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public static void m16353O00ooO00oo(String[] strArr) {
        Iterator it = C6210OOo0OOo0.f16537Ooo0oOoo0o.iterator();
        while (it.hasNext()) {
            ((C6210OOo0OOo0) it.next()).receive((String[]) strArr.clone());
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static boolean m16354O0O0oO0O0o(O000oO000o o000oO000o) {
        Iterator it = C6210OOo0OOo0.f16537Ooo0oOoo0o.iterator();
        while (it.hasNext()) {
            if (o000oO000o.a((C6210OOo0OOo0) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static boolean m16355O0OOoO0OOo(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator it = C6210OOo0OOo0.f16537Ooo0oOoo0o.iterator();
        while (it.hasNext()) {
            if (str.equals(((C6210OOo0OOo0) it.next()).f16547O0o0oO0o0o)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOOooşoOOooವş */
    public static void m16356oOOoooOOoo(O00ooO00oo o00ooO00oo, O000oO000o o000oO000o) {
        OO0OOO0O oo0ooo0oA = null;
        for (C6210OOo0OOo0 c6210OOo0OOo0 : C6210OOo0OOo0.f16537Ooo0oOoo0o) {
            if (o000oO000o.a(c6210OOo0OOo0)) {
                if (oo0ooo0oA == null) {
                    oo0ooo0oA = o00ooO00oo.a();
                }
                c6210OOo0OOo0.receive(oo0ooo0oA.clone());
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static void m16357oOoOoOoO(oOOoooOOoo oooooooooo) {
        Iterator it = C6210OOo0OOo0.f16537Ooo0oOoo0o.iterator();
        while (it.hasNext()) {
            oooooooooo.a((C6210OOo0OOo0) it.next());
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static String m16358oOooOoOooO(IAppLogInstance iAppLogInstance, String str) {
        if (AppLog.getInstance() == iAppLogInstance) {
            return str;
        }
        return str + "_" + iAppLogInstance.getAppId();
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static C6210OOo0OOo0 m16359oOooooOooo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C6210OOo0OOo0 c6210OOo0OOo0 : C6210OOo0OOo0.f16537Ooo0oOoo0o) {
            if (str.equals(c6210OOo0OOo0.f16547O0o0oO0o0o)) {
                return c6210OOo0OOo0;
            }
        }
        return null;
    }
}
