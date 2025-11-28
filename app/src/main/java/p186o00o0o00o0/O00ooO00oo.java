package p186o00o0o00o0;

import android.app.ActionBar;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.applog.IPageMeta;
import com.bytedance.applog.annotation.PageMeta;
import com.bytedance.applog.log.LoggerImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O00ooO00oo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final List f16400O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final List f16401oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final List f16402oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final List f16403oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final List f16404oOooooOooo;

    static {
        List listSingletonList = Collections.singletonList("android.app.Activity");
        f16403oOooOoOooO = listSingletonList;
        f16404oOooooOooo = Arrays.asList("android.app.Fragment", "androidx.fragment.app.Fragment", "android.support.v4.app.Fragment");
        f16402oOoOoOoO = new ArrayList();
        f16401oOOoooOOoo = new ArrayList();
        f16400O000oO000o = Collections.singletonList("PageUtils");
        Iterator it = listSingletonList.iterator();
        while (it.hasNext()) {
            Class clsM16659Oo00oOo00o = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o((String) it.next());
            if (clsM16659Oo00oOo00o != null) {
                f16402oOoOoOoO.add(clsM16659Oo00oOo00o);
            }
        }
        Iterator it2 = f16404oOooooOooo.iterator();
        while (it2.hasNext()) {
            Class clsM16659Oo00oOo00o2 = AbstractC6307ooO0OooO0O.m16659Oo00oOo00o((String) it2.next());
            if (clsM16659Oo00oOo00o2 != null) {
                f16401oOOoooOOoo.add(clsM16659Oo00oOo00o2);
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static JSONObject m16343oOoOoOoO(Object obj) {
        if (!(obj instanceof IPageMeta)) {
            return null;
        }
        try {
            return ((IPageMeta) obj).pageProperties();
        } catch (Throwable th) {
            LoggerImpl.global().error(f16400O000oO000o, "Cannot get track properties from activity", th, new Object[0]);
            return null;
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m16344oOooOoOooO(Object obj) {
        PageMeta pageMeta;
        if (obj == null) {
            return "";
        }
        if (obj instanceof IPageMeta) {
            try {
                return ((IPageMeta) obj).path();
            } catch (Throwable th) {
                LoggerImpl.global().error(f16400O000oO000o, "Cannot get path from IPageMeta", th, new Object[0]);
            }
        }
        return (O0OOoO0OOo.m16354O0O0oO0O0o(O0OOoO0OOo.f16413oOoOoOoO) || !obj.getClass().isAnnotationPresent(PageMeta.class) || (pageMeta = (PageMeta) obj.getClass().getAnnotation(PageMeta.class)) == null || TextUtils.isEmpty(pageMeta.path())) ? obj.getClass().getCanonicalName() : pageMeta.path();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m16345oOooooOooo(Object obj) {
        Object objInvoke;
        CharSequence charSequence;
        PageMeta pageMeta;
        if (obj == null) {
            return "";
        }
        if (obj instanceof IPageMeta) {
            try {
                return ((IPageMeta) obj).title();
            } catch (Throwable th) {
                LoggerImpl.global().error(f16400O000oO000o, "Cannot get title from IPageMeta", th, new Object[0]);
            }
        }
        if (!O0OOoO0OOo.m16354O0O0oO0O0o(O0OOoO0OOo.f16413oOoOoOoO) && obj.getClass().isAnnotationPresent(PageMeta.class) && (pageMeta = (PageMeta) obj.getClass().getAnnotation(PageMeta.class)) != null && !TextUtils.isEmpty(pageMeta.title())) {
            return pageMeta.title();
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (!TextUtils.isEmpty(activity.getTitle())) {
                return activity.getTitle().toString();
            }
            ActionBar actionBar = activity.getActionBar();
            String string = null;
            if (actionBar == null) {
                try {
                    Class clsM16677oOooooOooo = AbstractC6307ooO0OooO0O.m16677oOooooOooo("android.support.v7.app.AppCompatActivity", "androidx.appcompat.app.AppCompatActivity");
                    if (clsM16677oOooooOooo != null && clsM16677oOooooOooo.isInstance(activity) && (objInvoke = activity.getClass().getMethod("getSupportActionBar", null).invoke(activity, null)) != null && (charSequence = (CharSequence) objInvoke.getClass().getMethod("getTitle", null).invoke(objInvoke, null)) != null) {
                        string = charSequence.toString();
                    }
                } catch (Exception unused) {
                }
            } else if (!TextUtils.isEmpty(actionBar.getTitle())) {
                string = actionBar.getTitle().toString();
            }
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            try {
                PackageManager packageManager = ((Activity) obj).getPackageManager();
                if (packageManager != null) {
                    CharSequence charSequenceLoadLabel = packageManager.getActivityInfo(((Activity) obj).getComponentName(), 0).loadLabel(packageManager);
                    if (!TextUtils.isEmpty(charSequenceLoadLabel)) {
                        return charSequenceLoadLabel.toString();
                    }
                }
            } catch (Exception e) {
                LoggerImpl.global().error(f16400O000oO000o, "Cannot get title from activity label", e, new Object[0]);
            }
        }
        return obj.getClass().getName();
    }
}
