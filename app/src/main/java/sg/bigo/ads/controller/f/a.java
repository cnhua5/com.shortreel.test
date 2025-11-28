package sg.bigo.ads.controller.f;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.ads.common.d.c;

/* loaded from: classes6.dex */
public final class a implements c {
    private static volatile a a;
    private final List<InterfaceC0825a> b = new ArrayList();

    /* renamed from: sg.bigo.ads.controller.f.a$a, reason: collision with other inner class name */
    public interface InterfaceC0825a {
        void a(boolean z);
    }

    @Override // sg.bigo.ads.common.d.b
    public final void a(Context context, Intent intent) {
        boolean zB = sg.bigo.ads.common.aa.c.b(context);
        sg.bigo.ads.common.t.a.a(0, 3, "NetworkStateReceiver", "Network state changed, available: ".concat(String.valueOf(zB)));
        synchronized (this.b) {
            try {
                for (InterfaceC0825a interfaceC0825a : this.b) {
                    if (interfaceC0825a != null) {
                        interfaceC0825a.a(zB);
                    } else {
                        sg.bigo.ads.common.t.a.a(0, 3, "NetworkStateReceiver", "OnNetworkStateChangeListener is null object reference");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void a(Context context, @Nullable InterfaceC0825a interfaceC0825a) {
        try {
            if (a == null) {
                a = new a();
                sg.bigo.ads.common.d.a.a().a(context, a);
            }
            synchronized (a.b) {
                if (interfaceC0825a != null) {
                    try {
                        a.b.add(interfaceC0825a);
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
