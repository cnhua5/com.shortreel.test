package p153OooOOOooOO;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.texturerender.TextureRenderKeys;
import p303oo0ooo0o.O00ooO00oo;

/* renamed from: OooOOɲOooOOҍɲ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Float f4424oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean f4425oOooooOooo;

    public O000oO000o(Float f, boolean z) {
        this.f4425oOooooOooo = z;
        this.f4424oOooOoOooO = f;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3714O000oO000o(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static Float m3715oOOoooOOoo(Intent intent) {
        int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intent.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O000oO000o m3716oOooOoOooO(Context context) {
        boolean zM3714O000oO000o = false;
        Float fM3715oOOoooOOoo = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zM3714O000oO000o = m3714O000oO000o(intentRegisterReceiver);
                fM3715oOOoooOOoo = m3715oOOoooOOoo(intentRegisterReceiver);
            }
        } catch (IllegalStateException e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("An error occurred getting battery state.", e);
        }
        return new O000oO000o(fM3715oOOoooOOoo, zM3714O000oO000o);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m3717oOoOoOoO() {
        Float f;
        if (!this.f4425oOooooOooo || (f = this.f4424oOooOoOooO) == null) {
            return 1;
        }
        return ((double) f.floatValue()) < 0.99d ? 2 : 3;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Float m3718oOooooOooo() {
        return this.f4424oOooOoOooO;
    }
}
