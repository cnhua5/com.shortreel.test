package com.thinkup.core.common.ooo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.util.SparseBooleanArray;
import com.thinkup.core.common.ooo.onm;
import java.util.List;

/* loaded from: classes7.dex */
public class m0o {
    private static final int m = 2;
    private static final int n = 3;
    private static final int o = 1;
    private static volatile m0o oo;
    private final SparseBooleanArray o0 = new SparseBooleanArray(3);

    public static m0o o() {
        if (oo == null) {
            synchronized (m0o.class) {
                try {
                    if (oo == null) {
                        oo = new m0o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    public final synchronized boolean m(Context context) {
        if (this.o0.indexOfKey(2) >= 0) {
            return this.o0.get(2);
        }
        boolean z = false;
        try {
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            if (listQueryIntentServices != null) {
                if (listQueryIntentServices.size() > 0) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        this.o0.put(2, z);
        return z;
    }

    public final synchronized boolean o(Context context) {
        if (this.o0.indexOfKey(1) >= 0) {
            return this.o0.get(1);
        }
        boolean z = false;
        try {
            onm onmVar = new onm(context);
            onm.o oVarO = onmVar.o("com.huawei.hwid");
            String strM = onmVar.m("com.huawei.hwid");
            if (oVarO == onm.o.ENABLED) {
                if ("B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05".equalsIgnoreCase(strM)) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        this.o0.put(1, z);
        return z;
    }

    public final synchronized boolean m() {
        boolean z;
        if (this.o0.indexOfKey(3) >= 0) {
            return this.o0.get(3);
        }
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        this.o0.put(3, z);
        return z;
    }
}
