package com.bytedance.sdk.openadsdk.multipro.aidl.kg;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.hm.sg;
import com.bytedance.sdk.openadsdk.gff.hie;
import com.bytedance.sdk.openadsdk.utils.yws;

/* loaded from: classes4.dex */
public class kg extends IDislikeClosedListener.Stub {
    private final sg.fxn fxn;
    private final String kg;

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.aidl.kg.kg$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (kg.this.fxn != null) {
                kg.this.fxn.fxn();
                hie.fxn(6, kg.this.kg);
            }
        }
    }

    public kg(String str, sg.fxn fxnVar) {
        this.kg = str;
        this.fxn = fxnVar;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        yws.fxn(new Runnable() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.kg.kg.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (kg.this.fxn != null) {
                    kg.this.fxn.fxn();
                    hie.fxn(6, kg.this.kg);
                }
            }
        });
    }
}
