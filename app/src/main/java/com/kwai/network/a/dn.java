package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwai.network.a.gl;
import com.kwai.network.a.lm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class dn<T extends gl, R extends lm<T>> extends pm<T, R> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.pm
    public void a(@NonNull Context context, @NonNull cl clVar, @NonNull tl tlVar, @NonNull b3 b3Var, @NonNull wl wlVar, @NonNull Map map) {
        lm lmVar = (lm) wlVar;
        b3[] b3VarArr = b3Var.f;
        if (b3VarArr == null || b3VarArr.length <= 0) {
            return;
        }
        om omVar = new om();
        List listAsList = Arrays.asList(b3Var.f);
        ArrayList arrayList = new ArrayList();
        if (aa.a((List<?>) listAsList)) {
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                Context context2 = context;
                cl clVar2 = clVar;
                tl tlVar2 = tlVar;
                Map map2 = map;
                wl<?> wlVarA = omVar.a(context2, clVar2, tlVar2, (b3) it.next(), map2);
                if (wlVarA != null) {
                    arrayList.add(wlVarA);
                } else {
                    aa.d((in) ((fn) clVar2).a(in.class), "当前节点解析无效，为空 null");
                }
                context = context2;
                clVar = clVar2;
                tlVar = tlVar2;
                map = map2;
            }
        }
        if (aa.a((List<?>) arrayList)) {
            lmVar.getClass();
            if (aa.a((List<?>) arrayList)) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    lmVar.a((wl<?>) it2.next());
                }
            }
        }
    }
}
