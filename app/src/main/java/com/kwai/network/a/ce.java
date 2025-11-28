package com.kwai.network.a;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class ce implements Runnable {
    public final /* synthetic */ de a;

    public ce(de deVar) {
        this.a = deVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        if (this.a.f == null || this.a.e.isCancelled()) {
            return;
        }
        be<T> beVar = this.a.f;
        V v = beVar.a;
        if (v != 0) {
            de deVar = this.a;
            deVar.getClass();
            Iterator it = new ArrayList(deVar.b).iterator();
            while (it.hasNext()) {
                ((yd) it.next()).a(v);
            }
            return;
        }
        de deVar2 = this.a;
        Throwable th = beVar.b;
        deVar2.getClass();
        ArrayList arrayList = new ArrayList(deVar2.c);
        if (arrayList.isEmpty()) {
            Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added.", th);
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((yd) it2.next()).a(th);
        }
    }
}
