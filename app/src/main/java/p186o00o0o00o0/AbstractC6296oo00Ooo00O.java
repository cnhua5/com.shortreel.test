package p186o00o0o00o0;

import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Method;

/* renamed from: o00o0Ʃo00o0శƩ.oo00Oǯoo00Oڻǯ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6296oo00Ooo00O {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean f16820O0OOoO0OOo = false;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean f16821O0Oo0O0Oo0 = false;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean f16822O0OooO0Ooo = false;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Method f16824oOoOoOoO = null;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean f16825oOooOoOooO = false;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Class f16826oOooooOooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean f16823oOOoooOOoo = m16616oOOoooOOoo("com.tencent.smtt.sdk.WebView");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean f16817O000oO000o = m16616oOOoooOOoo("android.support.v7.widget.RecyclerView");

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean f16818O00ooO00oo = m16616oOOoooOOoo("android.support.v4.view.ViewPager");

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean f16819O0O0oO0O0o = m16616oOOoooOOoo("android.support.v4.widget.SwipeRefreshLayout");

    static {
        m16616oOOoooOOoo("android.support.v4.app.Fragment");
        m16616oOOoooOOoo("android.support.v4.app.FragmentActivity");
        m16616oOOoooOOoo("android.support.v7.app.AlertDialog");
        m16616oOOoooOOoo("android.support.v7.view.menu.ListMenuItemView");
        f16820O0OOoO0OOo = m16616oOOoooOOoo("androidx.recyclerview.widget.RecyclerView");
        f16821O0Oo0O0Oo0 = m16616oOOoooOOoo("androidx.viewpager.widget.ViewPager");
        f16822O0OooO0Ooo = m16616oOOoooOOoo("androidx.swiperefreshlayout.widget.SwipeRefreshLayout");
        m16616oOOoooOOoo("androidx.fragment.app.Fragment");
        m16616oOOoooOOoo("androidx.fragment.app.FragmentActivity");
        m16616oOOoooOOoo("androidx.appcompat.app.AlertDialog");
        m16616oOOoooOOoo("androidx.appcompat.view.menu.ListMenuItemView");
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m16613O000oO000o(View view) {
        return false;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m16614O00ooO00oo(Object obj) {
        return f16817O000oO000o && AbstractC6307ooO0OooO0O.m16652O0oOoO0oOo(obj, "android.support.v7.widget.RecyclerView");
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m16615O0O0oO0O0o(Object obj) {
        return f16818O00ooO00oo && AbstractC6307ooO0OooO0O.m16652O0oOoO0oOo(obj, "android.support.v4.view.ViewPager");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m16616oOOoooOOoo(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m16617oOoOoOoO(Object obj) {
        return f16820O0OOoO0OOo && (obj instanceof RecyclerView);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Class m16618oOooOoOooO(Class cls) {
        while (cls != null && !cls.equals(ViewGroup.class)) {
            try {
                f16824oOoOoOoO = cls.getDeclaredMethod("getChildAdapterPosition", View.class);
            } catch (NoSuchMethodException unused) {
            }
            if (f16824oOoOoOoO == null) {
                try {
                    f16824oOoOoOoO = cls.getDeclaredMethod("getChildPosition", View.class);
                } catch (NoSuchMethodException unused2) {
                }
            }
            if (f16824oOoOoOoO != null) {
                return cls;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m16619oOooooOooo(View view) {
        return (view instanceof WebView) || m16613O000oO000o(view);
    }
}
