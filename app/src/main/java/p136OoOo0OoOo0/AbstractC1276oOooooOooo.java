package p136OoOo0OoOo0;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.zzjo;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import com.google.common.collect.Oo00oOo00o;

/* renamed from: OoOo0ɨOoOo0ഌɨ.oOoooĚoOoooюĚ */
/* loaded from: classes5.dex */
public abstract class AbstractC1276oOooooOooo {

    /* renamed from: oOooOęoOooOၑę */
    public static final AbstractC5192Oo0oOOo0oO f3881oOooOoOooO = AbstractC5192Oo0oOOo0oO.m10954OOo0OOo0("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* renamed from: oOoooĚoOoooюĚ */
    public static final Oo00oOo00o f3882oOooooOooo = Oo00oOo00o.m10887Oo0OOOo0OO("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final Oo00oOo00o f3880oOoOoOoO = Oo00oOo00o.m10885OOoOOOoO("auto", "app", "am");

    /* renamed from: oOOooşoOOooವş */
    public static final Oo00oOo00o f3879oOOoooOOoo = Oo00oOo00o.m10884OOo0OOo0("_r", "_dbg");

    /* renamed from: O000oŠO000o͗Š */
    public static final Oo00oOo00o f3877O000oO000o = new Oo00oOo00o.C5186oOooOoOooO().m10895O0OooO0Ooo(zzjo.zza).m10895O0OooO0Ooo(zzjo.zzb).m10898O0o0oO0o0o();

    /* renamed from: O00ooťO00ooӂť */
    public static final Oo00oOo00o f3878O00ooO00oo = Oo00oOo00o.m10884OOo0OOo0("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* renamed from: oOOooşoOOooವş */
    public static boolean m3239oOOoooOOoo(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m3241oOooOoOooO(str) || bundle == null) {
            return false;
        }
        Oo00oOo00o oo00oOo00o = f3879oOOoooOOoo;
        int size = oo00oOo00o.size();
        int i = 0;
        while (i < size) {
            boolean zContainsKey = bundle.containsKey((String) oo00oOo00o.get(i));
            i++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals(AppMeasurement.FIAM_ORIGIN)) {
                    bundle.putString("_cis", "fiam_integration");
                    return true;
                }
            } else if (str.equals("fdl")) {
                bundle.putString("_cis", "fdl_integration");
                return true;
            }
        } else if (str.equals(AppMeasurement.FCM_ORIGIN)) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m3240oOoOoOoO(String str) {
        return !f3881oOooOoOooO.contains(str);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static boolean m3241oOooOoOooO(String str) {
        return !f3880oOoOoOoO.contains(str);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean m3242oOooooOooo(String str, Bundle bundle) {
        if (f3882oOooooOooo.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        Oo00oOo00o oo00oOo00o = f3879oOOoooOOoo;
        int size = oo00oOo00o.size();
        int i = 0;
        while (i < size) {
            boolean zContainsKey = bundle.containsKey((String) oo00oOo00o.get(i));
            i++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }
}
