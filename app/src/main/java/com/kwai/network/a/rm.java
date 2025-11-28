package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;
import com.kwai.network.a.yl;
import com.kwai.network.a.z2;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes6.dex */
public class rm extends vm<yl.a, yl> {
    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a() {
        return new yl.a();
    }

    @Override // com.kwai.network.a.pm
    public int b() {
        return 2;
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public wl a(@NonNull wl.b bVar) {
        return new yl(bVar);
    }

    @Override // com.kwai.network.a.pm
    @NonNull
    public gl a(@NonNull nl nlVar, @NonNull cl clVar, @NonNull gl glVar, @Nullable j2 j2Var, @NonNull Map map) {
        ArrayList arrayList;
        ArrayList arrayList2;
        yl.a aVar = (yl.a) glVar;
        if (j2Var != null && j2Var.d != null) {
            gn gnVar = (gn) ((fn) clVar).a(gn.class);
            Context context = nlVar.b;
            z2 z2Var = j2Var.d;
            s2 s2Var = z2Var.b;
            aVar.g = s2Var != null ? s2Var.a : 1.0f;
            s2 s2Var2 = z2Var.c;
            aVar.j = s2Var2 != null ? s2Var2.a : 0.0f;
            m2 m2Var = z2Var.f;
            aVar.k = m2Var != null && m2Var.a;
            m2 m2Var2 = z2Var.d;
            aVar.h = m2Var2 != null && m2Var2.a;
            aVar.i = on.b(z2Var.e) == 2 ? 2 : 1;
            aVar.f = aa.a(gnVar, z2Var.a);
            z2.c[] cVarArr = z2Var.g;
            ArrayList arrayList3 = null;
            if (aa.a((Object[]) cVarArr)) {
                arrayList = new ArrayList();
                for (z2.c cVar : cVarArr) {
                    if (!TextUtils.isEmpty(cVar.b) && !TextUtils.isEmpty(cVar.a)) {
                        arrayList.add(cVar);
                    }
                }
            } else {
                arrayList = null;
            }
            aVar.l = arrayList;
            z2.a[] aVarArr = z2Var.h;
            if (aa.a((Object[]) aVarArr)) {
                arrayList2 = new ArrayList();
                for (z2.a aVar2 : aVarArr) {
                    if (!TextUtils.isEmpty(aVar2.b) && !TextUtils.isEmpty(aVar2.a)) {
                        arrayList2.add(aVar2);
                    }
                }
            } else {
                arrayList2 = null;
            }
            aVar.m = arrayList2;
            z2.b[] bVarArr = z2Var.k;
            if (aa.a((Object[]) bVarArr)) {
                arrayList3 = new ArrayList();
                for (z2.b bVar : bVarArr) {
                    if (aa.a((Object[]) bVar.a) && !TextUtils.isEmpty(bVar.b)) {
                        arrayList3.add(bVar);
                    }
                }
            }
            aVar.n = arrayList3;
            int iD = on.d(z2Var.i);
            aVar.o = iD != 1 ? iD != 2 ? iD != 3 ? iD != 4 ? iD != 5 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.CENTER : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_XY;
        }
        return (yl.a) super.a(nlVar, clVar, aVar, j2Var, map);
    }
}
