package sg.bigo.ads.common.l;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
final class a {
    @Nullable
    public static sg.bigo.ads.common.a a(@NonNull Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            int i = AdvertisingIdClient.f12192oOooOoOooO;
            Object objInvoke = AdvertisingIdClient.class.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
            Boolean bool = (Boolean) objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", null).invoke(objInvoke, null);
            String str = (String) objInvoke.getClass().getMethod("getId", null).invoke(objInvoke, null);
            if (str != null && bool != null) {
                return new sg.bigo.ads.common.a(str, bool.booleanValue());
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
