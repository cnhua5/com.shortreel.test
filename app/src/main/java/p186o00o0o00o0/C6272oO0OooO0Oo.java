package p186o00o0o00o0;

import com.bytedance.applog.InitConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* renamed from: o00o0Ʃo00o0శƩ.oO0OoǓoO0Oo̯Ǔ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6272oO0OooO0Oo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final C6272oO0OooO0Oo f16746oOooooOooo = new C6272oO0OooO0Oo();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Map f16745oOooOoOooO = new LinkedHashMap();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final boolean m16573oOooOoOooO(InitConfig initConfig) {
        Boolean bool = (Boolean) f16745oOooOoOooO.get(initConfig);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Object m16574oOooooOooo(InitConfig initConfig) {
        Map map = f16745oOooOoOooO;
        Boolean bool = (Boolean) map.get(initConfig);
        if (bool != null) {
            return bool;
        }
        map.put(initConfig, Boolean.TRUE);
        return Unit.INSTANCE;
    }
}
