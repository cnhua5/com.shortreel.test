package p103Oo00Oo00;

import android.content.Context;
import android.media.SoundPool;
import com.shortreel.drama.R$raw;
import com.shortreel.drama.work.CoreApplication;

/* renamed from: Oo00̥Oo00ழ̥.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes6.dex */
public class O0Oo0O0Oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int f2776O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static O0Oo0O0Oo0 f2777O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int f2778oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f2779oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Context f2780oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public SoundPool f2781oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m2187oOooOoOooO() {
        if (f2777O00ooO00oo == null) {
            synchronized (O0Oo0O0Oo0.class) {
                try {
                    if (f2777O00ooO00oo == null) {
                        f2777O00ooO00oo = new O0Oo0O0Oo0();
                    }
                } finally {
                }
            }
        }
        return f2777O00ooO00oo;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m2188O000oO000o() {
        m2191oOoOoOoO(f2778oOOoooOOoo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m2189O00ooO00oo() {
        m2191oOoOoOoO(f2776O000oO000o);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int m2190oOOoooOOoo(int i, float f, float f2, int i2, int i3, float f3) {
        SoundPool soundPool = this.f2781oOooooOooo;
        if (soundPool == null) {
            return 0;
        }
        return soundPool.play(i, f, f2, i2, i3, f3);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m2191oOoOoOoO(int i) {
        if (!this.f2779oOoOoOoO) {
            m2192oOooooOooo(CoreApplication.get());
        }
        return m2190oOOoooOOoo(i, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m2192oOooooOooo(Context context) {
        if (this.f2779oOoOoOoO) {
            return;
        }
        this.f2779oOoOoOoO = true;
        this.f2780oOooOoOooO = context.getApplicationContext();
        SoundPool soundPool = new SoundPool(5, 3, 0);
        this.f2781oOooooOooo = soundPool;
        f2778oOOoooOOoo = soundPool.load(context, R$raw.reelact_gold_move, 1);
        f2776O000oO000o = this.f2781oOooooOooo.load(context, R$raw.reelact_red_open, 1);
        this.f2781oOooooOooo.setOnLoadCompleteListener(null);
    }
}
