package p132OoOO0OoOO0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* renamed from: OoOO0ƏOoOO0ҞƏ.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0Oo0O0Oo0 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f3712oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Context f3713oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f3714oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int f3715oOooooOooo;

    /* renamed from: OoOO0ƏOoOO0ҞƏ.O0Oo0ũO0Oo0ಒũ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        int mo3104oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        int mo3105oOooooOooo();
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public static final int f3716O0Oo0O0Oo0;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public float f3717O000oO000o;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public oOoOoOoO f3722oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f3723oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public ActivityManager f3724oOooooOooo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public float f3721oOOoooOOoo = 2.0f;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public float f3718O00ooO00oo = 0.4f;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public float f3719O0O0oO0O0o = 0.33f;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f3720O0OOoO0OOo = 4194304;

        static {
            f3716O0Oo0O0Oo0 = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public oOooOoOooO(Context context) {
            this.f3717O000oO000o = f3716O0Oo0O0Oo0;
            this.f3723oOooOoOooO = context;
            this.f3724oOooooOooo = (ActivityManager) context.getSystemService("activity");
            this.f3722oOoOoOoO = new C1258oOooooOooo(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !O0Oo0O0Oo0.m3098O000oO000o(this.f3724oOooooOooo)) {
                return;
            }
            this.f3717O000oO000o = 0.0f;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public O0Oo0O0Oo0 m3106oOooOoOooO() {
            return new O0Oo0O0Oo0(this);
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1258oOooooOooo implements oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final DisplayMetrics f3725oOooOoOooO;

        public C1258oOooooOooo(DisplayMetrics displayMetrics) {
            this.f3725oOooOoOooO = displayMetrics;
        }

        @Override // p132OoOO0OoOO0.O0Oo0O0Oo0.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public int mo3104oOooOoOooO() {
            return this.f3725oOooOoOooO.heightPixels;
        }

        @Override // p132OoOO0OoOO0.O0Oo0O0Oo0.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public int mo3105oOooooOooo() {
            return this.f3725oOooOoOooO.widthPixels;
        }
    }

    public O0Oo0O0Oo0(oOooOoOooO oooooooooo) {
        this.f3713oOoOoOoO = oooooooooo.f3723oOooOoOooO;
        int i = m3098O000oO000o(oooooooooo.f3724oOooooOooo) ? oooooooooo.f3720O0OOoO0OOo / 2 : oooooooooo.f3720O0OOoO0OOo;
        this.f3712oOOoooOOoo = i;
        int iM3099oOoOoOoO = m3099oOoOoOoO(oooooooooo.f3724oOooooOooo, oooooooooo.f3718O00ooO00oo, oooooooooo.f3719O0O0oO0O0o);
        float fMo3105oOooooOooo = oooooooooo.f3722oOoOoOoO.mo3105oOooooOooo() * oooooooooo.f3722oOoOoOoO.mo3104oOooOoOooO() * 4;
        int iRound = Math.round(oooooooooo.f3717O000oO000o * fMo3105oOooooOooo);
        int iRound2 = Math.round(fMo3105oOooooOooo * oooooooooo.f3721oOOoooOOoo);
        int i2 = iM3099oOoOoOoO - i;
        int i3 = iRound2 + iRound;
        if (i3 <= i2) {
            this.f3715oOooooOooo = iRound2;
            this.f3714oOooOoOooO = iRound;
        } else {
            float f = i2;
            float f2 = oooooooooo.f3717O000oO000o;
            float f3 = oooooooooo.f3721oOOoooOOoo;
            float f4 = f / (f2 + f3);
            this.f3715oOooooOooo = Math.round(f3 * f4);
            this.f3714oOooOoOooO = Math.round(f4 * oooooooooo.f3717O000oO000o);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m3100O00ooO00oo(this.f3715oOooooOooo));
            sb.append(", pool size: ");
            sb.append(m3100O00ooO00oo(this.f3714oOooOoOooO));
            sb.append(", byte array size: ");
            sb.append(m3100O00ooO00oo(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iM3099oOoOoOoO);
            sb.append(", max size: ");
            sb.append(m3100O00ooO00oo(iM3099oOoOoOoO));
            sb.append(", memoryClass: ");
            sb.append(oooooooooo.f3724oOooooOooo.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m3098O000oO000o(oooooooooo.f3724oOooooOooo));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3098O000oO000o(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m3099oOoOoOoO(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (m3098O000oO000o(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String m3100O00ooO00oo(int i) {
        return Formatter.formatFileSize(this.f3713oOoOoOoO, i);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m3101oOOoooOOoo() {
        return this.f3715oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int m3102oOooOoOooO() {
        return this.f3712oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m3103oOooooOooo() {
        return this.f3714oOooOoOooO;
    }
}
