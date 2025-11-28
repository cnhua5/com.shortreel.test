package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;
import com.kwai.network.a.xl;
import java.util.Map;

/* loaded from: classes6.dex */
public class qm extends vm<xl.a, xl> {
    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a() {
        return new xl.a();
    }

    @Override // com.kwai.network.a.pm
    public int b() {
        return 1;
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public wl a(@NonNull wl.b bVar) {
        return new xl(bVar);
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a(@NonNull nl nlVar, @NonNull cl clVar, @NonNull gl glVar, @Nullable j2 j2Var, @NonNull Map map) {
        w2 w2Var;
        xl.a aVar = (xl.a) glVar;
        if (j2Var != null && (w2Var = j2Var.c) != null) {
            Context context = nlVar.b;
            if (clVar != null) {
                gn gnVar = (gn) ((fn) clVar).a(gn.class);
                boolean zD = aa.d();
                String strA = aa.a(gnVar, w2Var.a);
                String strA2 = aa.a(gnVar, w2Var.d);
                String strA3 = aa.a(gnVar, w2Var.b);
                String strA4 = aa.a(gnVar, w2Var.e);
                aVar.h = aa.a(w2Var.c);
                if (!TextUtils.isEmpty(strA2) && zD) {
                    strA = strA2;
                }
                aVar.f = strA;
                aVar.i = aa.a(clVar, w2Var.f, 0);
                if (!TextUtils.isEmpty(strA4) && zD) {
                    strA3 = strA4;
                }
                aVar.g = strA3;
            }
        }
        return (xl.a) super.a(nlVar, clVar, aVar, j2Var, map);
    }
}
