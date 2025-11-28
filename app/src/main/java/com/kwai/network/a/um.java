package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.cm;
import com.kwai.network.a.wl;
import java.util.Map;

/* loaded from: classes6.dex */
public class um extends vm<cm.a, cm> {
    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a() {
        return new cm.a();
    }

    @Override // com.kwai.network.a.pm
    public int b() {
        return 12;
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public wl a(@NonNull wl.b bVar) {
        return new cm(bVar);
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a(@NonNull nl nlVar, @NonNull cl clVar, @NonNull gl glVar, @Nullable j2 j2Var, @NonNull Map map) {
        cm.a aVar = (cm.a) glVar;
        if (j2Var != null && j2Var.g != null) {
            gn gnVar = (gn) ((fn) clVar).a(gn.class);
            Context context = nlVar.b;
            k3 k3Var = j2Var.g;
            m2 m2Var = k3Var.i;
            boolean z = false;
            aVar.n = m2Var != null && m2Var.a;
            m2 m2Var2 = k3Var.a;
            aVar.f = m2Var2 != null && m2Var2.a;
            m2 m2Var3 = k3Var.b;
            aVar.g = m2Var3 != null && m2Var3.a;
            m2 m2Var4 = k3Var.d;
            if (m2Var4 != null && m2Var4.a) {
                z = true;
            }
            aVar.i = z;
            aVar.h = k3Var.c;
            aVar.l = aa.a(gnVar, k3Var.f);
            aVar.j = aa.a(gnVar, k3Var.e);
            aVar.k = aa.a(gnVar, k3Var.g);
            aVar.m = on.f(k3Var.h);
        }
        return (cm.a) super.a(nlVar, clVar, aVar, j2Var, map);
    }
}
