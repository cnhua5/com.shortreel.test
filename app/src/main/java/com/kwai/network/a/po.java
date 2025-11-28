package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class po extends eo<w1> {
    public po(@NonNull bo boVar, @NonNull w1 w1Var) {
        super(boVar, w1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        Map<String, String> map = ((w1) this.b).a;
        HashMap map2 = map == null ? null : new HashMap(map);
        Map<String, String> map3 = ((w1) this.b).a;
        if (map3 == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : map3.entrySet()) {
            String strA = aa.a((gn) this.a.h, entry.getValue());
            if (!TextUtils.isEmpty(strA)) {
                entry.setValue(strA);
            }
        }
        this.a.e.a((w1) this.b);
        if (map2 == null || map2.size() <= 0) {
            return true;
        }
        ((w1) this.b).a = map2;
        return true;
    }
}
