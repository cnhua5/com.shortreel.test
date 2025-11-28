package sg.bigo.ads.common.o;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
final class d {
    private final Context a;
    private final long b;

    private d(Context context, long j) {
        this.a = context;
        this.b = j;
    }

    @Nullable
    private synchronized sg.bigo.ads.common.a a() {
        f fVarA;
        e eVarA = a(this.a);
        if (eVarA == null) {
            throw new b();
        }
        fVarA = eVarA.a(this.b, TimeUnit.MILLISECONDS);
        if (fVarA == null) {
            eVarA.a();
            throw new b();
        }
        return new sg.bigo.ads.common.a(fVarA.a(), fVarA.b());
    }

    @Nullable
    public static sg.bigo.ads.common.a a(Context context, long j) {
        try {
            return new d(context, j).a();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private static e a(Context context) {
        boolean zBindService;
        e eVarA = e.a(context);
        if (eVarA.a.isEmpty()) {
            Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
            intent.setPackage("com.huawei.hwid");
            try {
                eVarA.b = true;
                zBindService = context.bindService(intent, eVarA, 1);
            } catch (Exception unused) {
            } catch (Throwable th) {
                eVarA.a();
                throw th;
            }
            if (!zBindService) {
                if (zBindService) {
                    return null;
                }
                eVarA.a();
                return null;
            }
            if (!zBindService) {
                eVarA.a();
            }
        }
        return eVarA;
    }
}
