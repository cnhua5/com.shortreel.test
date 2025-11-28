package p186o00o0o00o0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LoggerImpl;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.ooO0OǻooO0O९ǻ */
/* loaded from: classes3.dex */
public abstract class AbstractC6307ooO0OooO0O {

    /* renamed from: oOooOęoOooOၑę */
    public static String f16857oOooOoOooO;

    /* JADX WARN: Removed duplicated region for block: B:263:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x00e9 A[PHI: r6
  0x00e9: PHI (r6v6 java.lang.String) = (r6v5 java.lang.String), (r6v5 java.lang.String), (r6v34 java.lang.String) binds: [B:271:0x00a3, B:273:0x00ab, B:275:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x053f  */
    /* renamed from: O000oŠO000o͗Š */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p186o00o0o00o0.C6206OO0oOO0o m16641O000oO000o(android.view.View r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 1399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16641O000oO000o(android.view.View, boolean):o00o0Ʃo00o0శƩ.OO0oȽOO0oݨȽ");
    }

    /* renamed from: O00ooťO00ooӂť */
    public static JSONObject m16642O00ooO00oo(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            LinkedList linkedList = new LinkedList();
            while (itKeys.hasNext()) {
                linkedList.add(itKeys.next());
            }
            return new JSONObject(jSONObject, (String[]) linkedList.toArray(new String[0]));
        } catch (Throwable th) {
            LoggerImpl.global().error("copy safe json error", th, new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static JSONObject m16643O0O0oO0O0o(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (Throwable th) {
                LoggerImpl.global().error("copy json error", th, new Object[0]);
            }
        }
        return jSONObject;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static void m16644O0OOoO0OOo(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable th) {
                LoggerImpl.global().error("closeSafely error", th, new Object[0]);
            }
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static void m16645O0Oo0O0Oo0(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                LoggerImpl.global().error("endDbTransactionSafely error", th, new Object[0]);
            }
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    public static final void m16646O0OooO0Ooo(View view) {
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() instanceof C6275oO0oooO0oo) {
                Drawable drawable = imageView.getDrawable();
                if (drawable == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
                }
                imageView.setImageDrawable(((C6275oO0oooO0oo) drawable).f16770oOOoooOOoo);
            }
        }
        if (view.getBackground() instanceof C6275oO0oooO0oo) {
            Drawable background = view.getBackground();
            if (background == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
            }
            view.setBackground(((C6275oO0oooO0oo) background).f16770oOOoooOOoo);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static void m16647O0o00O0o00(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                LoggerImpl.global().error("closeSafely error", th, new Object[0]);
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static boolean m16649O0o0oO0o0o(Object obj, Object obj2) {
        if (obj != null || obj2 == null) {
            return obj == null || obj2 != null;
        }
        return false;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static boolean m16650O0oO0O0oO0(Object obj, Object obj2, String str) throws JSONException {
        if (!m16649O0o0oO0o0o(obj, obj2)) {
            return false;
        }
        if (obj instanceof JSONObject) {
            return m16654O0oooO0ooo((JSONObject) obj, (JSONObject) obj2, str);
        }
        if (!(obj instanceof JSONArray)) {
            if (obj.getClass() != obj2.getClass()) {
                return false;
            }
            String string = obj.toString();
            String string2 = obj2.toString();
            return m16649O0o0oO0o0o(string, string2) && string.equals(string2);
        }
        JSONArray jSONArray = (JSONArray) obj;
        JSONArray jSONArray2 = (JSONArray) obj2;
        if (m16649O0o0oO0o0o(jSONArray, jSONArray2)) {
            HashMap map = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                Object obj3 = jSONArray.get(i);
                if (!map.containsKey(obj3) || map.get(obj3) == null) {
                    map.put(obj3, 1);
                } else {
                    map.put(obj3, Integer.valueOf(((Integer) map.get(obj3)).intValue() + 1));
                }
            }
            HashMap map2 = new HashMap();
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                Object obj4 = jSONArray2.get(i2);
                if (!map2.containsKey(obj4) || map2.get(obj4) == null) {
                    map2.put(obj4, 1);
                } else {
                    map2.put(obj4, Integer.valueOf(((Integer) map2.get(obj4)).intValue() + 1));
                }
            }
            if (map.size() == map2.size()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!((Integer) entry.getValue()).equals((Integer) map2.get(entry.getKey()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static boolean m16651O0oOOO0oOO(Object obj, String str) {
        return m16657OOo0OOo0(obj == null, str);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static boolean m16652O0oOoO0oOo(Object obj, String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                Class clsM16659Oo00oOo00o = m16659Oo00oOo00o(str);
                if (clsM16659Oo00oOo00o != null && clsM16659Oo00oOo00o.isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static boolean m16653O0oo0O0oo0(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || "unknown".equalsIgnoreCase(str) || "Null".equalsIgnoreCase(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                z = true;
                break;
            }
            if (str.charAt(i) != '0') {
                break;
            }
            i++;
        }
        return !z;
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static boolean m16654O0oooO0ooo(JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
        if (!m16649O0o0oO0o0o(jSONObject, jSONObject2)) {
            return false;
        }
        if (jSONObject != null && jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        boolean zM16650O0oO0O0oO0 = true;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            zM16650O0oO0O0oO0 = m16650O0oO0O0oO0(jSONObject.get(next), jSONObject2.get(next), next);
            if (!zM16650O0oO0O0oO0) {
                break;
            }
        }
        return zM16650O0oO0O0oO0;
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static boolean m16655O0ooO0oo(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || (str != null && str.equals(str2));
    }

    /* renamed from: OOOoźOOOoօź */
    public static boolean m16656OOOoOOOo(JSONObject jSONObject, Class[] clsArr, Class[] clsArr2) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            Object obj = jSONObject.get(itKeys.next());
            if (obj == null) {
                return false;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj2 = jSONArray.get(i);
                    if (clsArr2 != null && !m16658OOoOOOoO(clsArr2, obj2.getClass())) {
                        return false;
                    }
                }
            } else if (clsArr != null && !m16658OOoOOOoO(clsArr, obj.getClass())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static boolean m16657OOo0OOo0(boolean z, String str) {
        if (!z) {
            return false;
        }
        LoggerImpl.global().ast("[Assert failed] {}", null, str);
        return true;
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static boolean m16658OOoOOOoO(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (obj2 == obj) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static Class m16659Oo00oOo00o(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static String m16660Oo0OOOo0OO() {
        BufferedReader bufferedReader;
        String str = f16857oOooOoOooO;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String string = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i = bufferedReader.read();
                    if (i <= 0) {
                        break;
                    }
                    sb.append((char) i);
                }
                string = sb.toString();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        m16647O0o00O0o00(bufferedReader);
        f16857oOooOoOooO = string;
        IAppLogLogger iAppLogLoggerGlobal = LoggerImpl.global();
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("getProcessName: ");
        sbM16348oOooooOooo.append(f16857oOooOoOooO);
        iAppLogLoggerGlobal.debug(sbM16348oOooooOooo.toString(), new Object[0]);
        return f16857oOooOoOooO;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static String m16661Oo0OoOo0Oo(View view) {
        if (view == null) {
            return null;
        }
        return m16664OoO0OOoO0O(view) + "$$" + view.hashCode();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static JSONObject m16662Oo0o0Oo0o0(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        m16643O0O0oO0O0o(jSONObject2, jSONObject);
        try {
            String strM16572oOooooOooo = AbstractC6271oO0OOoO0OO.m16572oOooooOooo(jSONObject2.optJSONObject("oaid"));
            if (!TextUtils.isEmpty(strM16572oOooooOooo)) {
                jSONObject2.put("oaid", strM16572oOooooOooo);
            }
        } catch (Throwable th) {
            LoggerImpl.global().error("transferHeaderOaid error", th, new Object[0]);
        }
        return jSONObject2;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static final void m16663Oo0oOOo0oO(View view, boolean z) {
        int i = z ? SupportMenu.CATEGORY_MASK : InputDeviceCompat.SOURCE_ANY;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() instanceof C6275oO0oooO0oo) {
                Drawable drawable = imageView.getDrawable();
                if (drawable == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
                }
                ((C6275oO0oooO0oo) drawable).f16757O000oO000o.setColor(i);
            }
        }
        if (view.getBackground() instanceof C6275oO0oooO0oo) {
            Drawable background = view.getBackground();
            if (background == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.applog.exposure.DebugDrawable");
            }
            ((C6275oO0oooO0oo) background).f16757O000oO000o.setColor(i);
        }
        view.invalidate();
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public static String m16664OoO0OOoO0O(View view) {
        if (view == null) {
            return "";
        }
        if (view instanceof CheckBox) {
            return "CheckBox";
        }
        if (view instanceof RadioButton) {
            return "RadioButton";
        }
        if (view instanceof ToggleButton) {
            return "ToggleButton";
        }
        if (view instanceof CompoundButton) {
            return m16652O0oOoO0oOo(view, "android.widget.Switch") ? "Switch" : m16652O0oOoO0oOo(view, "android.support.v7.widget.SwitchCompat", "androidx.appcompat.widget.SwitchCompat") ? "SwitchCompat" : "";
        }
        if (view instanceof Button) {
            return "Button";
        }
        if (view instanceof CheckedTextView) {
            return "CheckedTextView";
        }
        if (view instanceof TextView) {
            return "TextView";
        }
        if (view instanceof ImageView) {
            return "ImageView";
        }
        if (view instanceof RatingBar) {
            return "RatingBar";
        }
        if (view instanceof SeekBar) {
            return "SeekBar";
        }
        if (view instanceof Spinner) {
            return "Spinner";
        }
        try {
            Class clsM16677oOooooOooo = m16677oOooooOooo("android.support.design.widget.TabLayout$TabView", "com.google.android.material.tabs.TabLayout$TabView");
            if (clsM16677oOooooOooo != null) {
                if (clsM16677oOooooOooo.isAssignableFrom(view.getClass())) {
                    return "TabLayout";
                }
            }
        } catch (Throwable th) {
            LoggerImpl.global().error(Collections.singletonList("WidgetUtils"), "Check isTabView failed", th, new Object[0]);
        }
        if (m16652O0oOoO0oOo(view, "android.support.design.widget.NavigationView", "com.google.android.material.navigation.NavigationView")) {
            return "NavigationView";
        }
        if (view instanceof ViewGroup) {
            if (m16652O0oOoO0oOo(view, "android.support.v7.widget.CardView", "androidx.cardview.widget.CardView")) {
                return "CardView";
            }
            if (m16652O0oOoO0oOo(view, "android.support.design.widget.NavigationView", "com.google.android.material.navigation.NavigationView")) {
                return "NavigationView";
            }
        }
        try {
            return view.getClass().getCanonicalName();
        } catch (Throwable th2) {
            LoggerImpl.global().error(Collections.singletonList("WidgetUtils"), "getCanonicalName failed", th2, new Object[0]);
            return "";
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static synchronized String m16665OoO0oOoO0o() {
        return UUID.randomUUID().toString().replace("-", "").toLowerCase() + System.currentTimeMillis();
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static boolean m16666OoO0OoO0(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            return jSONObject.toString().equals(jSONObject2.toString());
        }
        if (jSONObject != jSONObject2) {
            return jSONObject != null && jSONObject.equals(jSONObject2);
        }
        return true;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public static JSONObject m16667OoOO0OoOO0(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    LoggerImpl.global().error(Collections.singletonList("JsonUtils"), "Merge json interrupted.", e, new Object[0]);
                    return jSONObject2;
                }
            }
        }
        return jSONObject2;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public static List m16668OoOoOOoOoO() {
        return CollectionsKt.emptyList();
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public static boolean m16669OoOooOoOoo(View view) {
        if (view == null) {
            return false;
        }
        if (AbstractC6250o0OOOo0OOO.m16541oOooooOooo(view)) {
            return true;
        }
        return view.getWidth() > 0 && view.getHeight() > 0 && view.getAlpha() > 0.0f && view.getLocalVisibleRect(new Rect()) && (!(view.getVisibility() == 0 || view.getAnimation() == null || !view.getAnimation().getFillAfter()) || view.getVisibility() == 0);
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public static boolean m16670OoOoOoOo(String str) {
        return !m16671Ooo00Ooo00(str);
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public static boolean m16671Ooo00Ooo00(String str) {
        return str != null && str.length() > 0;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public static boolean m16672Ooo0OOoo0O(View view) {
        boolean zM16669OoOooOoOoo = m16669OoOooOoOoo(view);
        if (zM16669OoOooOoOoo) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof View) {
                    if (!m16669OoOooOoOoo((View) parent)) {
                        return false;
                    }
                }
            }
            return false;
        }
        return zM16669OoOooOoOoo;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public static boolean m16673Ooo0oOoo0o(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && ((cCharAt < 'A' || cCharAt > 'F') && cCharAt != '-'))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: oOOooşoOOooವş */
    public static List m16674oOOoooOOoo() {
        return CollectionsKt.listOf((Object[]) new String[]{"metrics_category", "metrics_name"});
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static String m16675oOoOoOoO(Object obj) {
        return obj != null ? obj.toString() : "";
    }

    /* renamed from: oOooOęoOooOၑę */
    public static Activity m16676oOooOoOooO(Context context) {
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        do {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper instanceof Activity) {
                return (Activity) contextWrapper;
            }
            context = contextWrapper.getBaseContext();
        } while (context instanceof ContextWrapper);
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static Class m16677oOooooOooo(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                Class clsM16659Oo00oOo00o = m16659Oo00oOo00o(str);
                if (clsM16659Oo00oOo00o != null) {
                    return clsM16659Oo00oOo00o;
                }
            }
        }
        return null;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static void m16648O0o0OO0o0O(InterfaceC6228OoO0OoO0 interfaceC6228OoO0OoO0, JSONObject jSONObject) {
    }
}
