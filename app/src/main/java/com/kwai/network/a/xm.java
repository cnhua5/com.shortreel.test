package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.fm;
import com.kwai.network.a.wl;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes6.dex */
public class xm extends dn<fm.a, fm> {
    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a() {
        return new fm.a();
    }

    @Override // com.kwai.network.a.pm
    public int b() {
        return 6;
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public wl a(@NonNull wl.b bVar) {
        return new fm(bVar);
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a(@NonNull nl nlVar, @NonNull cl clVar, @NonNull gl glVar, @Nullable j2 j2Var, @NonNull Map map) {
        xm xmVar;
        nl nlVar2;
        cl clVar2;
        j2 j2Var2;
        Map map2;
        n2 n2Var;
        fm.a aVar = (fm.a) glVar;
        if (j2Var == null || (n2Var = j2Var.f) == null) {
            xmVar = this;
            nlVar2 = nlVar;
            clVar2 = clVar;
            j2Var2 = j2Var;
            map2 = map;
        } else {
            clVar2 = clVar;
            map2 = map;
            aVar.f = new ck().a(nlVar.b, clVar, nlVar.c, n2Var.a, map);
            aVar.g = Arrays.asList(n2Var.b);
            xmVar = this;
            nlVar2 = nlVar;
            j2Var2 = j2Var;
        }
        return (fm.a) super.a(nlVar2, clVar2, aVar, j2Var2, map2);
    }
}
