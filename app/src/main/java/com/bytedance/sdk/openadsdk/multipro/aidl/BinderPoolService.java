package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.jq;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rlu;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.bh;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.hm;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.rb;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.sg;

/* loaded from: classes4.dex */
public class BinderPoolService extends Service {
    public static volatile boolean fxn;
    private static boolean gff;
    private final Binder kg = new fxn();

    public static class fxn extends IBinderPool.Stub {
        @Override // com.bytedance.sdk.openadsdk.IBinderPool
        public IBinder queryBinder(int i) throws RemoteException {
            if (i == 0) {
                return sg.fxn();
            }
            if (i == 1) {
                return rb.fxn();
            }
            if (i == 4) {
                return com.bytedance.sdk.openadsdk.multipro.aidl.fxn.gff.fxn();
            }
            if (i == 5) {
                return bh.kg();
            }
            if (i == 6) {
                return hm.fxn();
            }
            if (i != 7) {
                return null;
            }
            return com.bytedance.sdk.openadsdk.multipro.aidl.fxn.kg.fxn();
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.kg;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        rmu.kg(getApplicationContext());
        fxn = true;
        if (!gff) {
            jq.kg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService.1
                @Override // java.lang.Runnable
                public void run() {
                    rlu.jt().fxn(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        gff = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
