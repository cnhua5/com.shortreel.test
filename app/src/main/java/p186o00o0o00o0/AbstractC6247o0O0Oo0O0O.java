package p186o00o0o00o0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.applog.R;
import com.bytedance.applog.log.LoggerImpl;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: o00o0Ʃo00o0శƩ.o0O0OƱo0O0OĦƱ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6247o0O0Oo0O0O {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final SparseArray f16694oOooOoOooO = new SparseArray(4);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Set f16695oOooooOooo = new HashSet(4);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final LruCache f16693oOoOoOoO = new LruCache(100);

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c6, code lost:
    
        if (r0.getText() != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        if (r0.getText() != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0103, code lost:
    
        if (r0.getText() != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0105, code lost:
    
        r0 = r0.getText();
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013e  */
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList m16530O000oO000o(android.view.View r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.AbstractC6247o0O0Oo0O0O.m16530O000oO000o(android.view.View, java.lang.String):java.util.ArrayList");
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean m16531O00ooO00oo(Context context, int i) {
        try {
            return ((DisplayManager) context.getSystemService("display")).getDisplays()[0].getDisplayId() == i;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static boolean m16532O0O0oO0O0o(WebView webView) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        try {
            Field declaredField = WebView.class.getDeclaredField("mProvider");
            declaredField.setAccessible(true);
            obj = declaredField.get(webView);
        } catch (Exception e) {
            LoggerImpl.global().error(Collections.singletonList("ViewUtils"), "Check isDestroyed failed", e, new Object[0]);
        }
        if ("android.webkit.WebViewClassic".equals(obj)) {
            Field declaredField2 = obj.getClass().getDeclaredField("mWebViewCore");
            declaredField2.setAccessible(true);
            return declaredField2.get(obj) == null;
        }
        Field declaredField3 = obj.getClass().getDeclaredField("mAwContents");
        declaredField3.setAccessible(true);
        Object obj2 = declaredField3.get(obj);
        Method declaredMethod = obj2.getClass().getDeclaredMethod("isDestroyed", Integer.TYPE);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(obj2, 0);
        if (objInvoke instanceof Boolean) {
            return ((Boolean) objInvoke).booleanValue();
        }
        return false;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean m16533O0OOoO0OOo(View view) {
        return view == null || view.getTag(R.id.applog_tag_ignore) != null;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m16534oOOoooOOoo(String str) {
        return str == null ? "" : (TextUtils.isEmpty(str) || str.length() <= 20) ? str : str.substring(0, 20);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static String m16535oOoOoOoO(Class cls) {
        LruCache lruCache = f16693oOoOoOoO;
        String simpleName = (String) lruCache.get(cls);
        if (TextUtils.isEmpty(simpleName)) {
            simpleName = cls.getSimpleName();
            if (TextUtils.isEmpty(simpleName)) {
                simpleName = "Anonymous";
            }
            lruCache.put(cls, simpleName);
            if (!AbstractC6296oo00Ooo00O.f16820O0OOoO0OOo && !AbstractC6296oo00Ooo00O.f16817O000oO000o && !AbstractC6296oo00Ooo00O.f16825oOooOoOooO && simpleName.contains("RecyclerView")) {
                try {
                    if (AbstractC6296oo00Ooo00O.m16618oOooOoOooO(cls) != null && AbstractC6296oo00Ooo00O.f16824oOoOoOoO != null) {
                        AbstractC6296oo00Ooo00O.f16826oOooooOooo = cls;
                        AbstractC6296oo00Ooo00O.f16825oOooOoOooO = true;
                    }
                } catch (Exception e) {
                    LoggerImpl.global().error("checkCustomRecyclerView failed", e, new Object[0]);
                }
            }
        }
        return simpleName;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m16536oOooOoOooO(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return 0;
        }
        return display.getDisplayId();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m16537oOooooOooo(View view, boolean z) {
        int id;
        Object tag = view.getTag(84159242);
        if (tag != null && (tag instanceof String)) {
            return (String) tag;
        }
        if (!z && (id = view.getId()) > 2130706432 && !f16695oOooooOooo.contains(Integer.valueOf(id))) {
            SparseArray sparseArray = f16694oOooOoOooO;
            String str = (String) sparseArray.get(id);
            if (str != null) {
                return str;
            }
            try {
                String resourceEntryName = view.getResources().getResourceEntryName(id);
                sparseArray.put(id, resourceEntryName);
                return resourceEntryName;
            } catch (Exception unused) {
                f16695oOooooOooo.add(Integer.valueOf(id));
            }
        }
        return null;
    }
}
