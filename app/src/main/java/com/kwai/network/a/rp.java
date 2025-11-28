package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class rp {

    @NonNull
    public final Map<Integer, k2> a = new HashMap();

    public static boolean b(@Nullable k2 k2Var) {
        return (k2Var == null || k2Var.b == null || !qp.b(k2Var.a)) ? false : true;
    }

    @Nullable
    public k2 a(int i) {
        if (this.a.containsKey(Integer.valueOf(i))) {
            return this.a.get(Integer.valueOf(i));
        }
        return null;
    }

    public final boolean a(@NonNull k2 k2Var, @NonNull k2 k2Var2) {
        l2 l2Var = k2Var.b;
        if (l2Var == null) {
            return false;
        }
        l2 l2Var2 = k2Var2.b;
        int i = l2Var2.a;
        if (i == 1) {
            return l2Var2.b == l2Var.b;
        }
        if (i == 2) {
            return l2Var2.c == l2Var.c;
        }
        if (i == 3) {
            return l2Var2.d == l2Var.d;
        }
        if (i != 4) {
            return false;
        }
        return TextUtils.equals(l2Var2.e, l2Var.e);
    }

    public final boolean b(@NonNull k2 k2Var, @NonNull k2 k2Var2, int i) {
        String str;
        String str2;
        l2 l2Var = k2Var.b;
        if (l2Var == null) {
            return false;
        }
        l2 l2Var2 = k2Var2.b;
        int i2 = l2Var2.a;
        if (i2 != 1) {
            return i2 != 2 ? i2 != 3 ? i2 == 4 && (str = l2Var2.e) != null && (str2 = l2Var.e) != null && str.compareTo(str2) <= i : l2Var2.d - l2Var.d <= ((double) i) : l2Var2.c - l2Var.c <= ((long) i);
        }
        nd.c("ADBrowserLogger", "bool 类型无法做小于或小于等于的比较，variable: " + aa.a((e) k2Var2) + " datum:" + i);
        return false;
    }

    public boolean a(@NonNull Map<Integer, k2> map, int i, boolean z, @NonNull i1 i1Var) {
        k2 k2Var = i1Var.c;
        if (!b(k2Var) || !map.containsKey(Integer.valueOf(k2Var.a))) {
            return false;
        }
        k2 k2Var2 = map.get(Integer.valueOf(k2Var.a));
        boolean zContainsKey = map.containsKey(Integer.valueOf(k2Var.a)) & z;
        switch (i1Var.b) {
            case 1:
                if (i != 2 && i != 3) {
                    break;
                } else {
                    break;
                }
            case 2:
                if (i != 2 && i != 3) {
                    break;
                } else {
                    break;
                }
            case 3:
                if (i != 2 && i != 3) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (i != 2 && i != 3) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (i != 2 && i != 3) {
                    break;
                } else {
                    break;
                }
            case 6:
                if (i != 2 && i != 3) {
                    break;
                } else {
                    break;
                }
        }
        return false;
    }

    public rp a(@Nullable k2[] k2VarArr) {
        this.a.clear();
        if (k2VarArr != null) {
            for (k2 k2Var : k2VarArr) {
                if (b(k2Var)) {
                    a(k2Var);
                }
            }
        }
        return this;
    }

    public final boolean a(@NonNull k2 k2Var, @NonNull k2 k2Var2, int i) {
        String str;
        String str2;
        l2 l2Var = k2Var.b;
        if (l2Var == null) {
            return false;
        }
        l2 l2Var2 = k2Var2.b;
        int i2 = l2Var2.a;
        if (i2 != 1) {
            return i2 != 2 ? i2 != 3 ? i2 == 4 && (str = l2Var2.e) != null && (str2 = l2Var.e) != null && str.compareTo(str2) >= i : l2Var2.d - l2Var.d >= ((double) i) : l2Var2.c - l2Var.c >= ((long) i);
        }
        nd.c("ADBrowserLogger", "bool 类型无法做大于或大于等于的比较，variable: " + aa.a((e) k2Var2) + " datum:" + i);
        return false;
    }

    public final void a(@Nullable k2 k2Var) {
        k2 k2Var2;
        k2 k2Var3;
        if (b(k2Var)) {
            l2 l2Var = k2Var.b;
            int i = l2Var.a;
            if (i != 1) {
                if (i == 2) {
                    int i2 = k2Var.a;
                    long j = l2Var.c;
                    k2Var3 = new k2();
                    k2Var3.a = i2;
                    l2 l2Var2 = new l2();
                    k2Var3.b = l2Var2;
                    l2Var2.a = 2;
                    l2Var2.c = j;
                } else if (i == 3) {
                    int i3 = k2Var.a;
                    double d = l2Var.d;
                    k2Var3 = new k2();
                    k2Var3.a = i3;
                    l2 l2Var3 = new l2();
                    k2Var3.b = l2Var3;
                    l2Var3.a = 3;
                    l2Var3.d = d;
                } else if (i != 4) {
                    nd.f("ADBrowserLogger", "putCopyValue 不支持的变量类型：" + k2Var.b.a);
                    k2Var2 = null;
                } else {
                    int i4 = k2Var.a;
                    String str = l2Var.e;
                    k2Var2 = new k2();
                    k2Var2.a = i4;
                    l2 l2Var4 = new l2();
                    k2Var2.b = l2Var4;
                    l2Var4.a = 4;
                    l2Var4.e = str;
                }
                k2Var2 = k2Var3;
            } else {
                int i5 = k2Var.a;
                boolean z = l2Var.b;
                k2Var2 = new k2();
                k2Var2.a = i5;
                l2 l2Var5 = new l2();
                k2Var2.b = l2Var5;
                l2Var5.a = 1;
                l2Var5.b = z;
            }
        } else {
            k2Var2 = null;
        }
        if (k2Var2 != null) {
            this.a.put(Integer.valueOf(k2Var2.a), k2Var2);
        }
    }
}
