package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class fp {

    @NonNull
    public final Map<String, String> a = new HashMap();

    public boolean a(@NonNull Map<String, String> map, int i, boolean z, @NonNull i1 i1Var) {
        x0 x0Var = i1Var.a;
        if (x0Var == null) {
            return false;
        }
        boolean zContainsKey = z & map.containsKey(x0Var.a);
        switch (i1Var.b) {
            case 1:
                return (i == 2 || i == 3) ? a(map, x0Var) & zContainsKey : a(map, x0Var) | zContainsKey;
            case 2:
                return (i == 2 || i == 3) ? (!a(map, x0Var)) & zContainsKey : (!a(map, x0Var)) | zContainsKey;
            case 3:
                return (i == 2 || i == 3) ? b(map, x0Var, -1) & zContainsKey : b(map, x0Var, -1) | zContainsKey;
            case 4:
                return (i == 2 || i == 3) ? a(map, x0Var, 1) & zContainsKey : a(map, x0Var, 1) | zContainsKey;
            case 5:
                return (i == 2 || i == 3) ? b(map, x0Var, 0) & zContainsKey : b(map, x0Var, 0) | zContainsKey;
            case 6:
                return (i == 2 || i == 3) ? a(map, x0Var, 0) & zContainsKey : a(map, x0Var, 0) | zContainsKey;
            default:
                return zContainsKey;
        }
    }

    public final boolean b(Map<String, String> map, x0 x0Var, int i) {
        return x0Var.b.compareTo(map.get(x0Var.a)) <= i;
    }

    public final boolean a(Map<String, String> map, x0 x0Var) {
        return TextUtils.equals(x0Var.b, map.get(x0Var.a));
    }

    public final boolean a(Map<String, String> map, x0 x0Var, int i) {
        return x0Var.b.compareTo(map.get(x0Var.a)) >= i;
    }

    public fp a(@Nullable x0[] x0VarArr) {
        this.a.clear();
        if (x0VarArr != null) {
            for (x0 x0Var : x0VarArr) {
                if (x0Var != null) {
                    this.a.put(x0Var.a, x0Var.b);
                }
            }
        }
        return this;
    }
}
