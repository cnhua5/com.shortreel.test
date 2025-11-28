package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: Ooo0OƗOoo0OઘƗ.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Oo0o0Oo0o0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final boolean f4288O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final boolean f4289O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final File f4290O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static volatile Oo0o0Oo0o0 f4291O0OOoO0OOo;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f4295oOooooOooo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f4293oOoOoOoO = true;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AtomicBoolean f4292oOOoooOOoo = new AtomicBoolean(false);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f4294oOooOoOooO = 20000;

    static {
        int i = Build.VERSION.SDK_INT;
        f4288O000oO000o = i < 29;
        f4289O00ooO00oo = i >= 28;
        f4290O0O0oO0O0o = new File("/proc/self/fd");
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static boolean m3600O000oO000o() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Oo0o0Oo0o0 m3601oOooooOooo() {
        if (f4291O0OOoO0OOo == null) {
            synchronized (Oo0o0Oo0o0.class) {
                try {
                    if (f4291O0OOoO0OOo == null) {
                        f4291O0OOoO0OOo = new Oo0o0Oo0o0();
                    }
                } finally {
                }
            }
        }
        return f4291O0OOoO0OOo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m3602O00ooO00oo(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!f4289O00ooO00oo) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m3607oOooOoOooO()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if (i < 0 || i2 < 0) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        }
        if (m3605oOOoooOOoo()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m3603O0O0oO0O0o(int i, int i2, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zM3602O00ooO00oo = m3602O00ooO00oo(i, i2, z, z2);
        if (zM3602O00ooO00oo) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM3602O00ooO00oo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m3604O0OOoO0OOo() {
        O0o00O0o00.m16129oOooOoOooO();
        this.f4292oOOoooOOoo.set(true);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final synchronized boolean m3605oOOoooOOoo() {
        try {
            boolean z = true;
            int i = this.f4295oOooooOooo + 1;
            this.f4295oOooooOooo = i;
            if (i >= 50) {
                this.f4295oOooooOooo = 0;
                int length = f4290O0O0oO0O0o.list().length;
                long jM3606oOoOoOoO = m3606oOoOoOoO();
                if (length >= jM3606oOoOoOoO) {
                    z = false;
                }
                this.f4293oOoOoOoO = z;
                if (!z && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM3606oOoOoOoO);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4293oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m3606oOoOoOoO() {
        if (m3600O000oO000o()) {
            return 500;
        }
        return this.f4294oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m3607oOooOoOooO() {
        return f4288O000oO000o && !this.f4292oOOoooOOoo.get();
    }
}
