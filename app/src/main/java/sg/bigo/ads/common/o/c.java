package sg.bigo.ads.common.o;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes8.dex */
public final class c {
    private static boolean a = true;

    @NonNull
    @WorkerThread
    public static sg.bigo.ads.common.a a(@NonNull Context context) throws InterruptedException {
        sg.bigo.ads.common.a aVarA;
        boolean z;
        if (!a) {
            return new sg.bigo.ads.common.a("", true);
        }
        long jA = r.a.a(15);
        try {
            aVarA = d.a(context, jA);
            z = true;
        } catch (b unused) {
            aVarA = null;
            z = false;
        }
        if (aVarA != null) {
            return aVarA;
        }
        try {
            aVarA = a.a(context, jA);
        } catch (b unused2) {
            if (!z) {
                a = false;
            }
        }
        return aVarA != null ? aVarA : new sg.bigo.ads.common.a("", true);
    }
}
