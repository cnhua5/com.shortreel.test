package com.kwai.network.a;

import android.content.Context;
import android.os.ConditionVariable;
import com.kuaishou.security.kste.export.KSTEApi;
import com.kuaishou.security.kste.logic.base.InitCommonKSTEParams;
import com.yxcorp.kuaishou.addfp.android.Orange;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class ux {
    public static boolean e = false;
    public volatile boolean b;
    public ConditionVariable d = new ConditionVariable();
    public volatile boolean a = false;
    public ConditionVariable c = new ConditionVariable();

    public ux() {
        new ReentrantLock();
    }

    public void a(Context context) {
        if (this.a) {
            return;
        }
        this.c.open();
        InitCommonKSTEParams.Builder builder = InitCommonKSTEParams.builder();
        builder.appkey("adsense").context(context).did("").userId("17373383838111").appKPN("ad").appVer("1.0.0").initCallback(new vx(this));
        KSTEApi.registerBizId("adsense", "ad", "1e785005-09c5-42fb-9b5d-f66da1b3640d");
        KSTEApi.registerBizId("adsense", "ad", "fad53b68-1781-4fc7-968e-d93582d35cce");
        KSTEApi.initialize(builder);
        e = true;
    }

    public synchronized byte[] b(Context context, byte[] bArr) {
        try {
            byte[] magicWrapper = new byte[0];
            if (context != null && bArr.length != 0) {
                if (e) {
                    magicWrapper = KSTEApi.invoke("adsense", "ad", "fad53b68-1781-4fc7-968e-d93582d35cce", bArr, bArr.length + 200).getResult();
                }
                if (magicWrapper.length == 0) {
                    magicWrapper = Orange.getInstance().getMagicWrapper(context, bArr, 0, 0);
                }
                return magicWrapper;
            }
            return magicWrapper;
        } finally {
        }
    }

    public synchronized byte[] a(Context context, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (context != null && bArr.length != 0) {
            return Orange.getInstance().getMagicWrapper(context, bArr, 0, 1);
        }
        return bArr2;
    }
}
