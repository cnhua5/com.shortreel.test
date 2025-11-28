package p126OoO0OOoO0O;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: OoO0OƌOoO0Oҏƌ.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0o00O0o00 implements oOOoooOOoo {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Bitmap.Config f3434O0o00O0o00 = Bitmap.Config.ARGB_8888;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f3435O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f3436O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int f3437O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f3438O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f3439O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f3440O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOooOoOooO f3441oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f3442oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1227O0o0OO0o0O f3443oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Set f3444oOooooOooo;

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo2885oOooOoOooO(Bitmap bitmap);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void mo2886oOooooOooo(Bitmap bitmap);
    }

    public O0o00O0o00(long j, InterfaceC1227O0o0OO0o0O interfaceC1227O0o0OO0o0O, Set set) {
        this.f3442oOoOoOoO = j;
        this.f3435O000oO000o = j;
        this.f3443oOooOoOooO = interfaceC1227O0o0OO0o0O;
        this.f3444oOooooOooo = set;
        this.f3441oOOoooOOoo = new C1226oOooooOooo();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m2873O00ooO00oo(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static Bitmap m2874O0O0oO0O0o(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = f3434O0o00O0o00;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static Set m2875O0o00O0o00() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i = Build.VERSION.SDK_INT;
        hashSet.add(null);
        if (i >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static InterfaceC1227O0o0OO0o0O m2876O0o0OO0o0O() {
        return new C1230O0oOOO0oOO();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static void m2877O0oOOO0oOO(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static void m2878O0oOoO0oOo(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m2877O0oOOO0oOO(bitmap);
    }

    @Override // p126OoO0OOoO0O.oOOoooOOoo
    /* renamed from: O000oŠO000o͗Š */
    public Bitmap mo2831O000oO000o(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM2882O0o0oO0o0o = m2882O0o0oO0o0o(i, i2, config);
        return bitmapM2882O0o0oO0o0o == null ? m2874O0O0oO0O0o(i, i2, config) : bitmapM2882O0o0oO0o0o;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m2879O0OOoO0OOo() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m2880O0Oo0O0Oo0();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m2880O0Oo0O0Oo0() {
        Log.v("LruBitmapPool", "Hits=" + this.f3437O0O0oO0O0o + ", misses=" + this.f3438O0OOoO0OOo + ", puts=" + this.f3439O0Oo0O0Oo0 + ", evictions=" + this.f3440O0OooO0Ooo + ", currentSize=" + this.f3436O00ooO00oo + ", maxSize=" + this.f3435O000oO000o + "\nStrategy=" + this.f3443oOooOoOooO);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m2881O0OooO0Ooo() {
        m2884O0oo0O0oo0(this.f3435O000oO000o);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final synchronized Bitmap m2882O0o0oO0o0o(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapMo2888oOOoooOOoo;
        try {
            m2873O00ooO00oo(config);
            bitmapMo2888oOOoooOOoo = this.f3443oOooOoOooO.mo2888oOOoooOOoo(i, i2, config != null ? config : f3434O0o00O0o00);
            if (bitmapMo2888oOOoooOOoo == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f3443oOooOoOooO.mo2890oOooOoOooO(i, i2, config));
                }
                this.f3438O0OOoO0OOo++;
            } else {
                this.f3437O0O0oO0O0o++;
                this.f3436O00ooO00oo -= this.f3443oOooOoOooO.mo2891oOooooOooo(bitmapMo2888oOOoooOOoo);
                this.f3441oOOoooOOoo.mo2886oOooooOooo(bitmapMo2888oOOoooOOoo);
                m2878O0oOoO0oOo(bitmapMo2888oOOoooOOoo);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f3443oOooOoOooO.mo2890oOooOoOooO(i, i2, config));
            }
            m2879O0OOoO0OOo();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapMo2888oOOoooOOoo;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public long m2883O0oO0O0oO0() {
        return this.f3435O000oO000o;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final synchronized void m2884O0oo0O0oo0(long j) {
        while (this.f3436O00ooO00oo > j) {
            try {
                Bitmap bitmapRemoveLast = this.f3443oOooOoOooO.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        m2880O0Oo0O0Oo0();
                    }
                    this.f3436O00ooO00oo = 0L;
                    return;
                }
                this.f3441oOOoooOOoo.mo2886oOooooOooo(bitmapRemoveLast);
                this.f3436O00ooO00oo -= this.f3443oOooOoOooO.mo2891oOooooOooo(bitmapRemoveLast);
                this.f3440O0OooO0Ooo++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f3443oOooOoOooO.mo2887O000oO000o(bitmapRemoveLast));
                }
                m2879O0OOoO0OOo();
                bitmapRemoveLast.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p126OoO0OOoO0O.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public Bitmap mo2832oOOoooOOoo(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapM2882O0o0oO0o0o = m2882O0o0oO0o0o(i, i2, config);
        if (bitmapM2882O0o0oO0o0o == null) {
            return m2874O0O0oO0O0o(i, i2, config);
        }
        bitmapM2882O0o0oO0o0o.eraseColor(0);
        return bitmapM2882O0o0oO0o0o;
    }

    @Override // p126OoO0OOoO0O.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public synchronized void mo2833oOoOoOoO(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f3443oOooOoOooO.mo2891oOooooOooo(bitmap) <= this.f3435O000oO000o && this.f3444oOooooOooo.contains(bitmap.getConfig())) {
                int iMo2891oOooooOooo = this.f3443oOooOoOooO.mo2891oOooooOooo(bitmap);
                this.f3443oOooOoOooO.mo2889oOoOoOoO(bitmap);
                this.f3441oOOoooOOoo.mo2885oOooOoOooO(bitmap);
                this.f3439O0Oo0O0Oo0++;
                this.f3436O00ooO00oo += iMo2891oOooooOooo;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f3443oOooOoOooO.mo2887O000oO000o(bitmap));
                }
                m2879O0OOoO0OOo();
                m2881O0OooO0Ooo();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f3443oOooOoOooO.mo2887O000oO000o(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f3444oOooooOooo.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p126OoO0OOoO0O.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public void mo2834oOooOoOooO(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            mo2835oOooooOooo();
        } else if (i >= 20 || i == 15) {
            m2884O0oo0O0oo0(m2883O0oO0O0oO0() / 2);
        }
    }

    @Override // p126OoO0OOoO0O.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2835oOooooOooo() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m2884O0oo0O0oo0(0L);
    }

    public O0o00O0o00(long j) {
        this(j, m2876O0o0OO0o0O(), m2875O0o00O0o00());
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1226oOooooOooo implements oOooOoOooO {
        @Override // p126OoO0OOoO0O.O0o00O0o00.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public void mo2885oOooOoOooO(Bitmap bitmap) {
        }

        @Override // p126OoO0OOoO0O.O0o00O0o00.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo2886oOooooOooo(Bitmap bitmap) {
        }
    }
}
