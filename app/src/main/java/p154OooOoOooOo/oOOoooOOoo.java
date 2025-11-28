package p154OooOoOooOo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* renamed from: OooOoƛOooOo߰ƛ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOOoooOOoo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static volatile boolean f4608oOooOoOooO = true;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Drawable m3976O000oO000o(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, theme);
            contextThemeWrapper.applyOverrideConfiguration(theme.getResources().getConfiguration());
            context = contextThemeWrapper;
        }
        return AppCompatResources.getDrawable(context, i);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Drawable m3977oOOoooOOoo(Context context, int i, Resources.Theme theme) {
        return ResourcesCompat.getDrawable(context.getResources(), i, theme);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Drawable m3978oOoOoOoO(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f4608oOooOoOooO) {
                return m3976O000oO000o(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return ContextCompat.getDrawable(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f4608oOooOoOooO = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m3977oOOoooOOoo(context2, i, theme);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Drawable m3979oOooOoOooO(Context context, int i, Resources.Theme theme) {
        return m3978oOoOoOoO(context, context, i, theme);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Drawable m3980oOooooOooo(Context context, Context context2, int i) {
        return m3978oOoOoOoO(context, context2, i, null);
    }
}
