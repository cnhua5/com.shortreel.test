package com.kwai.network.a;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.sdk.api.SdkConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p062OO0oOO0o.EnumC1054oOooooOooo;

/* loaded from: classes6.dex */
public abstract class uw extends s<rw, Object, Object> {
    public sw b;

    public Boolean a(sw swVar) {
        return Boolean.TRUE;
    }

    public abstract void a(List<bx> list);

    public abstract int b();

    public abstract void b(sw swVar, r rVar);

    @Override // com.kwai.network.a.s
    public void a(@Nullable Throwable th) {
        sw swVar = this.b;
        if (swVar != null) {
            rw rwVar = swVar.a;
            rwVar.d = false;
            SdkConfig sdkConfig = rwVar.b;
            if (sdkConfig != null) {
                sdkConfig.ksInitCallback.onFail(b(), th != null ? th.toString() : null);
            }
        }
        nd.b(th);
    }

    public void a(bx bxVar, int i, String str) {
        sw swVar = this.b;
        if (swVar != null) {
            rw rwVar = swVar.a;
            rwVar.d = false;
            SdkConfig sdkConfig = rwVar.b;
            if (sdkConfig != null) {
                sdkConfig.ksInitCallback.onFail(i, str);
            }
        }
    }

    @Override // com.kwai.network.a.s
    public void a(@NonNull sw swVar, @NonNull r rVar) {
        if (!a(swVar).booleanValue()) {
            rVar.a();
            return;
        }
        this.b = swVar;
        ArrayList arrayList = new ArrayList();
        a(arrayList);
        EnumC1054oOooooOooo enumC1054oOooooOooo = swVar.a.c;
        if (enumC1054oOooooOooo != EnumC1054oOooooOooo.NORMAL) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bx bxVar = (bx) it.next();
                try {
                    tw twVar = (tw) bxVar.getClass().getAnnotation(tw.class);
                    EnumC1054oOooooOooo[] enumC1054oOooooOoooArrValue = twVar != null ? twVar.value() : null;
                    if (enumC1054oOooooOoooArrValue != null) {
                        for (EnumC1054oOooooOooo enumC1054oOooooOooo2 : enumC1054oOooooOoooArrValue) {
                            if (enumC1054oOooooOooo2 == enumC1054oOooooOooo) {
                                break;
                            }
                        }
                    }
                    nd.a("BaseInitProcess", "initMode:" + enumC1054oOooooOooo + " ,filter task:" + bxVar.getClass().getSimpleName());
                    arrayList2.add(bxVar);
                } catch (Exception e) {
                    nd.b("BaseInitProcess", "filter Task error:", e);
                }
            }
            arrayList.removeAll(arrayList2);
        }
        nd.a("BaseInitProcess", "init task size:" + arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            bx bxVar2 = (bx) it2.next();
            Context context = swVar.a.a;
            bxVar2.getClass();
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                bxVar2.a(context);
                nd.d("init", bxVar2.b() + ": " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
            } catch (Throwable th) {
                try {
                    String strA = bxVar2.a(th);
                    a(bxVar2, bxVar2.a(), strA);
                    aa.a(th, strA);
                } catch (Throwable th2) {
                    nd.b(th2);
                }
                nd.b(th);
            }
        }
        b(swVar, rVar);
        this.b = null;
    }
}
