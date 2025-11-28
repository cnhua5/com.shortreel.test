package p186o00o0o00o0;

import android.view.View;
import com.bytedance.applog.log.LoggerImpl;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: o00o0Ʃo00o0శƩ.o0OOOƶo0OOOདƶ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6250o0OOOo0OOO {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Class f16700oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Class f16701oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Field f16703oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final List f16702oOooOoOooO = Collections.singletonList("WindowHelper");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean f16699O000oO000o = false;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m16540oOooOoOooO() {
        if (f16699O000oO000o) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            f16703oOooooOooo = cls.getDeclaredField("mViews");
            Field declaredField = cls.getDeclaredField("sDefaultWindowManager");
            f16703oOooooOooo.setAccessible(true);
            if (f16703oOooooOooo.getType() != ArrayList.class) {
                f16703oOooooOooo.getType();
            }
            declaredField.setAccessible(true);
            declaredField.get(null);
        } catch (Throwable th) {
            LoggerImpl.global().error(f16702oOooOoOooO, "Get window manager views failed", th, new Object[0]);
        }
        try {
            try {
                f16701oOoOoOoO = Class.forName("com.android.internal.policy.PhoneWindow$DecorView");
            } catch (ClassNotFoundException unused) {
                f16701oOoOoOoO = Class.forName("com.android.internal.policy.DecorView");
            }
        } catch (Throwable th2) {
            LoggerImpl.global().error(f16702oOooOoOooO, "Get DecorView failed", th2, new Object[0]);
        }
        try {
            f16700oOOoooOOoo = Class.forName("android.widget.PopupWindow$PopupDecorView");
        } catch (Throwable th3) {
            LoggerImpl.global().error(f16702oOooOoOooO, "Get popup view failed", th3, new Object[0]);
        }
        f16699O000oO000o = true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m16541oOooooOooo(View view) {
        if (!f16699O000oO000o) {
            m16540oOooOoOooO();
        }
        Class<?> cls = view.getClass();
        return cls == f16701oOoOoOoO || cls == f16700oOOoooOOoo;
    }
}
