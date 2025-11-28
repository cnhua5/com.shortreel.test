package p186o00o0o00o0;

import android.os.SystemProperties;
import com.bytedance.applog.log.LoggerImpl;
import java.util.Collections;
import java.util.List;

/* renamed from: o00o0Ʃo00o0శƩ.OoO0OƌOoO0Oҏƌ, reason: invalid class name */
/* loaded from: classes3.dex */
public class OoO0OOoO0O {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static volatile Object f16615oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f16616oOooOoOooO = Collections.singletonList("SystemPropertiesProxy");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Object m16499oOooOoOooO() {
        if (f16615oOooooOooo == null) {
            synchronized (OoO0OOoO0O.class) {
                try {
                    if (f16615oOooooOooo == null) {
                        f16615oOooooOooo = Class.forName("android.os.SystemProperties").newInstance();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                } finally {
                }
            }
        }
        return f16615oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public String m16500oOooooOooo(String str) {
        try {
            return SystemProperties.get(str);
        } catch (Throwable th) {
            LoggerImpl.global().error(this.f16616oOooOoOooO, "Get key:{} value failed", th, str);
            try {
                Object objM16499oOooOoOooO = m16499oOooOoOooO();
                return (String) objM16499oOooOoOooO.getClass().getMethod("get", String.class).invoke(objM16499oOooOoOooO, str);
            } catch (Throwable th2) {
                LoggerImpl.global().error(this.f16616oOooOoOooO, "Get key:{} value by reflection failed", th2, str);
                return "";
            }
        }
    }
}
