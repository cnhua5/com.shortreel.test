package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class go extends eo<u0> {

    @NonNull
    public final Map<Integer, sp> c;

    public go(@NonNull bo boVar, @NonNull Map<Integer, sp> map, @NonNull u0 u0Var) {
        super(boVar, u0Var);
        this.c = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        Pair pair;
        Object obj;
        bl blVarC;
        if (!qp.b(((u0) this.b).a)) {
            nd.f("ADBrowserLogger", "ADClickableAction viewKey不合法:" + ((u0) this.b).a);
            return false;
        }
        Map<Integer, sp> map = this.c;
        int i = ((u0) this.b).a;
        Iterator<Map.Entry<Integer, sp>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                pair = null;
                break;
            }
            sp value = it.next().getValue();
            if (value != null && value.j() != null && (blVarC = value.c(i)) != null) {
                pair = new Pair(value, blVarC);
                break;
            }
        }
        if (pair == null || (obj = pair.second) == null) {
            nd.f("ADBrowserLogger", "ADClickableAction 没有找到的对应的view:" + ((u0) this.b).a);
            return false;
        }
        View viewA = ((bl) obj).a();
        if (viewA == null) {
            nd.f("ADBrowserLogger", "ADClickableAction 没有找到的对应的可点击的view:" + ((u0) this.b).a);
            return false;
        }
        nd.a("ADBrowserLogger", "ADClickableAction setClickable:" + ((u0) this.b).b + " viewKey: " + ((u0) this.b).a);
        viewA.setClickable(((u0) this.b).b);
        return true;
    }
}
