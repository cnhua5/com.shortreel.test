package p015O0O0oO0O0o;

import android.util.SparseArray;
import java.util.HashMap;
import p317ooOo0ooOo0.O000oO000o;

/* renamed from: O0O0oȘO0O0oಌȘ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static SparseArray f93oOooOoOooO = new SparseArray();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static HashMap f94oOooooOooo;

    static {
        HashMap map = new HashMap();
        f94oOooooOooo = map;
        map.put(O000oO000o.DEFAULT, 0);
        f94oOooooOooo.put(O000oO000o.VERY_LOW, 1);
        f94oOooooOooo.put(O000oO000o.HIGHEST, 2);
        for (O000oO000o o000oO000o : f94oOooooOooo.keySet()) {
            f93oOooOoOooO.append(((Integer) f94oOooooOooo.get(o000oO000o)).intValue(), o000oO000o);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m112oOooOoOooO(O000oO000o o000oO000o) {
        Integer num = (Integer) f94oOooooOooo.get(o000oO000o);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + o000oO000o);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static O000oO000o m113oOooooOooo(int i) {
        O000oO000o o000oO000o = (O000oO000o) f93oOooOoOooO.get(i);
        if (o000oO000o != null) {
            return o000oO000o;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
