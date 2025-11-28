package sg.bigo.ads.common.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class a {
    private static String a = "";
    private static boolean b = true;

    @NonNull
    public static String a(@NonNull Context context) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (!TextUtils.isEmpty(a) || !b) {
            return a;
        }
        try {
            Class<?> cls = Class.forName("com.appsflyer.AppsFlyerLib");
            Object objInvoke = cls.getMethod("getAppsFlyerUID", Context.class).invoke(cls.getMethod(Constants.GET_INSTANCE, null).invoke(null, null), context);
            if (objInvoke instanceof String) {
                a = (String) objInvoke;
            }
        } catch (Exception unused) {
            b = false;
        }
        return a;
    }
}
