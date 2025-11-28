package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes3.dex */
public class dn {
    public static final String a = "plc001_t_re";
    public static final String b = "wlpauct2";
    public static final String c = "plc001_pd_ptip_pi";
    public static final String d = "wiipaot";
    public static final int e = 1;
    public static final String f = "a1_p_s_p_s";
    public static final String g = "a1_p_s_p_s_c_b";
    public static dn j;
    public SharedPreferences h;
    public SharedPreferences.Editor i;

    public dn(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(bg.r, 4);
            this.h = sharedPreferences;
            this.i = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    public int a(String str, int i) {
        try {
            return this.h.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public void b(String str, String str2) {
        try {
            this.i.putString(str, str2);
            this.i.apply();
        } catch (Exception unused) {
        }
    }

    public long a(String str) {
        return this.h.getLong(str, 0L);
    }

    public boolean b(String str) {
        return this.h.getBoolean(str, false);
    }

    public static dn a() {
        return j;
    }

    public static synchronized dn a(Context context) {
        try {
            if (j == null) {
                j = new dn(context);
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    public String a(String str, String str2) {
        return this.h.getString(str, str2);
    }

    public void a(String str, int i, boolean z) {
        try {
            this.i.putInt(str, i);
            if (z) {
                this.i.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str, long j2, boolean z) {
        try {
            this.i.putLong(str, j2);
            if (z) {
                this.i.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(String str, Boolean bool, boolean z) {
        try {
            SharedPreferences.Editor editor = this.i;
            if (editor != null) {
                editor.putBoolean(str, bool.booleanValue());
                if (z) {
                    this.i.apply();
                }
            }
        } catch (Exception unused) {
        }
    }
}
