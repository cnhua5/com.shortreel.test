package sg.bigo.ads.common.l;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.lang.reflect.InvocationTargetException;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes8.dex */
public final class b {
    @NonNull
    @WorkerThread
    public static sg.bigo.ads.common.a a(@NonNull Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long jA = r.a.a(15);
        sg.bigo.ads.common.a aVarA = a.a(context);
        if (aVarA == null) {
            try {
                aVarA = c.a(context, jA);
            } catch (Exception unused) {
            }
        }
        return aVarA == null ? new sg.bigo.ads.common.a("", true) : aVarA;
    }
}
