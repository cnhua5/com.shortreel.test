package com.kwai.network.a;

import android.view.View;
import com.kwai.network.a.b0;
import com.kwai.network.a.hn;
import com.kwai.network.a.lt;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class ht implements ob {
    public final /* synthetic */ b0.d a;

    public ht(lt.a aVar, b0.d dVar) {
        this.a = dVar;
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public void b(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public boolean a(String str, InputStream inputStream, nb nbVar) {
        return false;
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, nb nbVar) {
        y5 y5Var;
        WeakReference weakReference;
        b0.d dVar = this.a;
        if (dVar == null || (weakReference = (y5Var = (y5) dVar).a) == null || weakReference.get() == null) {
            return;
        }
        ((hn.b) y5Var.a.get()).onSuccess();
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, mb mbVar) {
        b0.d dVar = this.a;
        if (dVar != null) {
            Exception exc = new Exception(mbVar.b);
            y5 y5Var = (y5) dVar;
            WeakReference weakReference = y5Var.a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((hn.b) y5Var.a.get()).a(exc);
        }
    }
}
