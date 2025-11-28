package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* loaded from: classes6.dex */
public class h8 {
    public static String a = "";
    public static volatile boolean b = false;

    public static String a() {
        if (TextUtils.isEmpty(a)) {
            return t8.b("ADVERTISE_ID_FILE", "advertise_id", "");
        }
        nd.a("maple", "google ad :" + a);
        return a;
    }

    public static /* synthetic */ void b() {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(ServiceManager.getContext());
            if (advertisingIdInfo != null) {
                a = advertisingIdInfo.getId();
            }
        } catch (Throwable unused) {
        }
        a(a);
        b = false;
    }

    public static void c() {
        if (!TextUtils.isEmpty(a) || b) {
            return;
        }
        b = true;
        f.a(new Runnable() { // from class: com.kwai.network.a.Oooo0ƜOooo0भƜ
            @Override // java.lang.Runnable
            public final void run() {
                h8.b();
            }
        });
    }

    public static void a(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        t8.a("ADVERTISE_ID_FILE", "advertise_id", str, false);
    }
}
