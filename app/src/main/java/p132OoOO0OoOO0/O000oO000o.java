package p132OoOO0OoOO0;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p108Oo0OoOo0Oo.oOooOoOooO;
import p132OoOO0OoOO0.InterfaceC1262oOooOoOooO;

/* renamed from: OoOO0ƏOoOO0ҞƏ.O000oŠO000o͗Š */
/* loaded from: classes3.dex */
public class O000oO000o implements InterfaceC1262oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š */
    public oOooOoOooO f3704O000oO000o;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final long f3706oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final File f3708oOooooOooo;

    /* renamed from: oOOooşoOOooವş */
    public final oOoOoOoO f3705oOOoooOOoo = new oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę */
    public final C1259O0OooO0Ooo f3707oOooOoOooO = new C1259O0OooO0Ooo();

    public O000oO000o(File file, long j) {
        this.f3708oOooooOooo = file;
        this.f3706oOoOoOoO = j;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static InterfaceC1262oOooOoOooO m3084oOoOoOoO(File file, long j) {
        return new O000oO000o(file, j);
    }

    /* renamed from: oOOooşoOOooವş */
    public final synchronized oOooOoOooO m3085oOOoooOOoo() {
        try {
            if (this.f3704O000oO000o == null) {
                this.f3704O000oO000o = oOooOoOooO.m2232OooOoOooOo(this.f3708oOooooOooo, 1, 1, this.f3706oOoOoOoO);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3704O000oO000o;
    }

    @Override // p132OoOO0OoOO0.InterfaceC1262oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo3086oOooOoOooO(p118Oo0oOOo0oO.O000oO000o o000oO000o, InterfaceC1262oOooOoOooO.oOooooOooo oooooooooo) {
        String strM3108oOooooOooo = this.f3707oOooOoOooO.m3108oOooooOooo(o000oO000o);
        this.f3705oOOoooOOoo.m3110oOooOoOooO(strM3108oOooooOooo);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strM3108oOooooOooo + " for for Key: " + o000oO000o);
            }
            try {
                oOooOoOooO ooooooooooM3085oOOoooOOoo = m3085oOOoooOOoo();
                if (ooooooooooM3085oOOoooOOoo.m2241Ooo0OOoo0O(strM3108oOooooOooo) == null) {
                    oOooOoOooO.oOoOoOoO ooooooooM2239OoOO0OoOO0 = ooooooooooM3085oOOoooOOoo.m2239OoOO0OoOO0(strM3108oOooooOooo);
                    if (ooooooooM2239OoOO0OoOO0 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM3108oOooooOooo);
                    }
                    try {
                        if (oooooooooo.write(ooooooooM2239OoOO0OoOO0.m2267O00ooO00oo(0))) {
                            ooooooooM2239OoOO0OoOO0.m2266O000oO000o();
                        }
                        ooooooooM2239OoOO0OoOO0.m2269oOooooOooo();
                    } catch (Throwable th) {
                        ooooooooM2239OoOO0OoOO0.m2269oOooooOooo();
                        throw th;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } finally {
            this.f3705oOOoooOOoo.m3111oOooooOooo(strM3108oOooooOooo);
        }
    }

    @Override // p132OoOO0OoOO0.InterfaceC1262oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ */
    public File mo3087oOooooOooo(p118Oo0oOOo0oO.O000oO000o o000oO000o) throws Throwable {
        String strM3108oOooooOooo = this.f3707oOooOoOooO.m3108oOooooOooo(o000oO000o);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strM3108oOooooOooo + " for for Key: " + o000oO000o);
        }
        try {
            oOooOoOooO.O000oO000o o000oO000oM2241Ooo0OOoo0O = m3085oOOoooOOoo().m2241Ooo0OOoo0O(strM3108oOooooOooo);
            if (o000oO000oM2241Ooo0OOoo0O != null) {
                return o000oO000oM2241Ooo0OOoo0O.m2249oOooOoOooO(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }
}
