package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.bh;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.hm;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.rb;
import com.bytedance.sdk.openadsdk.multipro.aidl.fxn.sg;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class fxn {
    private static final fxn kg = new fxn();
    private IBinderPool fxn;
    private kg gff;
    private long hm = 0;
    private final ServiceConnection rb = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.2

        /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$2$1 */
        public class AnonymousClass1 extends tw {
            final /* synthetic */ IBinder fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, IBinder iBinder) {
                super(str);
                iBinder = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() throws RemoteException {
                fxn.this.fxn = IBinderPool.Stub.asInterface(iBinder);
                try {
                    fxn.this.fxn.asBinder().linkToDeath(fxn.this.bh, 0);
                } catch (RemoteException e) {
                    dx.fxn("TTAD.BinderPool", "onServiceConnected throws :", e);
                }
                System.currentTimeMillis();
                long unused = fxn.this.hm;
                if (fxn.this.gff != null) {
                    fxn.this.gff.onServiceConnected();
                }
            }
        }

        public AnonymousClass2() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            yws.fxn(new tw("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.2.1
                final /* synthetic */ IBinder fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str, IBinder iBinder2) {
                    super(str);
                    iBinder = iBinder2;
                }

                @Override // java.lang.Runnable
                public void run() throws RemoteException {
                    fxn.this.fxn = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        fxn.this.fxn.asBinder().linkToDeath(fxn.this.bh, 0);
                    } catch (RemoteException e) {
                        dx.fxn("TTAD.BinderPool", "onServiceConnected throws :", e);
                    }
                    System.currentTimeMillis();
                    long unused = fxn.this.hm;
                    if (fxn.this.gff != null) {
                        fxn.this.gff.onServiceConnected();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    };
    private final IBinder.DeathRecipient bh = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.3

        /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$3$1 */
        public class AnonymousClass1 extends tw {
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (fxn.this.fxn.asBinder().isBinderAlive()) {
                        fxn.this.fxn.asBinder().unlinkToDeath(fxn.this.bh, 0);
                    }
                } catch (Exception e) {
                    dx.gff("TTAD.BinderPool", e.getMessage());
                }
                fxn.this.fxn = null;
                fxn.this.hm();
            }
        }

        public AnonymousClass3() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            yws.fxn(new tw("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.3.1
                public AnonymousClass1(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (fxn.this.fxn.asBinder().isBinderAlive()) {
                            fxn.this.fxn.asBinder().unlinkToDeath(fxn.this.bh, 0);
                        }
                    } catch (Exception e) {
                        dx.gff("TTAD.BinderPool", e.getMessage());
                    }
                    fxn.this.fxn = null;
                    fxn.this.hm();
                }
            }, 5);
        }
    };

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$1 */
    public class AnonymousClass1 extends tw {
        public AnonymousClass1(String str) {
            super(str);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (fxn.this.gff != null) {
                fxn.this.gff.onServiceConnected();
            }
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$2 */
    public class AnonymousClass2 implements ServiceConnection {

        /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$2$1 */
        public class AnonymousClass1 extends tw {
            final /* synthetic */ IBinder fxn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, IBinder iBinder2) {
                super(str);
                iBinder = iBinder2;
            }

            @Override // java.lang.Runnable
            public void run() throws RemoteException {
                fxn.this.fxn = IBinderPool.Stub.asInterface(iBinder);
                try {
                    fxn.this.fxn.asBinder().linkToDeath(fxn.this.bh, 0);
                } catch (RemoteException e) {
                    dx.fxn("TTAD.BinderPool", "onServiceConnected throws :", e);
                }
                System.currentTimeMillis();
                long unused = fxn.this.hm;
                if (fxn.this.gff != null) {
                    fxn.this.gff.onServiceConnected();
                }
            }
        }

        public AnonymousClass2() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder2) {
            yws.fxn(new tw("onServiceConnected") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.2.1
                final /* synthetic */ IBinder fxn;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(String str, IBinder iBinder22) {
                    super(str);
                    iBinder = iBinder22;
                }

                @Override // java.lang.Runnable
                public void run() throws RemoteException {
                    fxn.this.fxn = IBinderPool.Stub.asInterface(iBinder);
                    try {
                        fxn.this.fxn.asBinder().linkToDeath(fxn.this.bh, 0);
                    } catch (RemoteException e) {
                        dx.fxn("TTAD.BinderPool", "onServiceConnected throws :", e);
                    }
                    System.currentTimeMillis();
                    long unused = fxn.this.hm;
                    if (fxn.this.gff != null) {
                        fxn.this.gff.onServiceConnected();
                    }
                }
            }, 5);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$3 */
    public class AnonymousClass3 implements IBinder.DeathRecipient {

        /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.fxn$3$1 */
        public class AnonymousClass1 extends tw {
            public AnonymousClass1(String str) {
                super(str);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (fxn.this.fxn.asBinder().isBinderAlive()) {
                        fxn.this.fxn.asBinder().unlinkToDeath(fxn.this.bh, 0);
                    }
                } catch (Exception e) {
                    dx.gff("TTAD.BinderPool", e.getMessage());
                }
                fxn.this.fxn = null;
                fxn.this.hm();
            }
        }

        public AnonymousClass3() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            yws.fxn(new tw("binderDied") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.3.1
                public AnonymousClass1(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (fxn.this.fxn.asBinder().isBinderAlive()) {
                            fxn.this.fxn.asBinder().unlinkToDeath(fxn.this.bh, 0);
                        }
                    } catch (Exception e) {
                        dx.gff("TTAD.BinderPool", e.getMessage());
                    }
                    fxn.this.fxn = null;
                    fxn.this.hm();
                }
            }, 5);
        }
    }

    private fxn() {
        hm();
    }

    public void hm() {
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            gff();
        }
    }

    public void gff() {
        try {
            Context contextFxn = rmu.fxn();
            contextFxn.bindService(new Intent(contextFxn, (Class<?>) BinderPoolService.class), this.rb, 1);
            this.hm = System.currentTimeMillis();
        } catch (Throwable unused) {
        }
    }

    public void kg() {
        try {
            Context contextFxn = rmu.fxn();
            contextFxn.startService(new Intent(contextFxn, (Class<?>) BinderPoolService.class));
        } catch (Exception unused) {
        }
    }

    public static fxn fxn() {
        return kg;
    }

    public void fxn(kg kgVar) {
        this.gff = kgVar;
        if (this.fxn != null) {
            yws.fxn(new tw("onServiceConnected2") { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.fxn.1
                public AnonymousClass1(String str) {
                    super(str);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (fxn.this.gff != null) {
                        fxn.this.gff.onServiceConnected();
                    }
                }
            }, 5);
        }
    }

    public IBinder fxn(int i) {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
                try {
                    IBinderPool iBinderPool = this.fxn;
                    if (iBinderPool != null) {
                        return iBinderPool.queryBinder(i);
                    }
                } catch (RemoteException e) {
                    dx.gff("TTAD.BinderPool", e.getMessage());
                    qhf.tw("queryBinder error");
                }
            } else {
                if (i == 0) {
                    return sg.fxn();
                }
                if (i == 1) {
                    return rb.fxn();
                }
                if (i == 5) {
                    return bh.kg();
                }
                if (i == 6) {
                    return hm.fxn();
                }
                if (i == 7) {
                    return com.bytedance.sdk.openadsdk.multipro.aidl.fxn.kg.fxn();
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
