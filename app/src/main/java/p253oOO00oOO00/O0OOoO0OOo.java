package p253oOO00oOO00;

import android.app.Application;
import android.os.Handler;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* renamed from: oOO00ʮoOO00ࢣʮ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public class O0OOoO0OOo extends O00ooO00oo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f18040oOoOoOoO;

    public O0OOoO0OOo(Application application) {
        super(application);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m17950oOoOoOoO() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f18040oOoOoOoO) {
            return;
        }
        this.f18040oOoOoOoO = true;
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
            declaredField2.setAccessible(true);
            Handler handler = (Handler) declaredField2.get(obj);
            if (handler instanceof O0O0oO0O0o) {
                return;
            }
            declaredField2.set(obj, new O0O0oO0O0o(handler));
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    @Override // p253oOO00oOO00.O00ooO00oo, android.widget.Toast, p257oOO0oOO0.InterfaceC6518oOooOoOooO
    public void show() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m17950oOoOoOoO();
        super.show();
    }
}
