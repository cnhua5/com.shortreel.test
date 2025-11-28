package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;
import java.util.Map;

/* loaded from: classes6.dex */
public class bn extends dn<rl, jm> {
    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a() {
        return new rl();
    }

    @Override // com.kwai.network.a.pm
    public int b() {
        return 11;
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public wl a(@NonNull wl.b bVar) {
        return new jm(bVar);
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a(@NonNull nl nlVar, @NonNull cl clVar, @NonNull gl glVar, @Nullable j2 j2Var, @NonNull Map map) {
        f3 f3Var;
        rl rlVar = (rl) glVar;
        if (j2Var != null && (f3Var = j2Var.e) != null) {
            Context context = nlVar.b;
            m2 m2Var = f3Var.a;
            rlVar.f = m2Var != null && m2Var.a;
        }
        return (rl) super.a(nlVar, clVar, rlVar, j2Var, map);
    }
}
