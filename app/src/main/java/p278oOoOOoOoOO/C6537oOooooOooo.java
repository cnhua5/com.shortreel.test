package p278oOoOOoOoOO;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p229o0oo0o0oo0.O0O0oO0O0o;

/* renamed from: oOoOOǫoOoOOͧǫ.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public class C6537oOooooOooo {

    /* renamed from: O000oŠO000o͗Š */
    public final O0O0oO0O0o f18298O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final int f18299oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final int f18300oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public int f18301oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public long f18302oOooooOooo;

    /* renamed from: oOoOOǫoOoOOͧǫ.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public class oOooOoOooO implements O0O0oO0O0o {
        public oOooOoOooO() {
        }

        @Override // p229o0oo0o0oo0.O0O0oO0O0o
        /* renamed from: oOooOęoOooOၑę */
        public void release(Bitmap bitmap) {
            try {
                C6537oOooooOooo.this.m18214oOooOoOooO(bitmap);
            } finally {
                bitmap.recycle();
            }
        }
    }

    public C6537oOooooOooo(int i, int i2) {
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(i > 0));
        AbstractC6389O0OooO0Ooo.m17031oOooOoOooO(Boolean.valueOf(i2 > 0));
        this.f18300oOoOoOoO = i;
        this.f18299oOOoooOOoo = i2;
        this.f18298O000oO000o = new oOooOoOooO();
    }

    /* renamed from: oOooOęoOooOၑę */
    public synchronized void m18214oOooOoOooO(Bitmap bitmap) {
        int iM7859O0Oo0O0Oo0 = BitmapUtil.m7859O0Oo0O0Oo0(bitmap);
        AbstractC6389O0OooO0Ooo.m17032oOooooOooo(this.f18301oOooOoOooO > 0, "No bitmaps registered.");
        long j = iM7859O0Oo0O0Oo0;
        AbstractC6389O0OooO0Ooo.m17030oOoOoOoO(j <= this.f18302oOooooOooo, "Bitmap size bigger than the total registered size: %d, %d", Integer.valueOf(iM7859O0Oo0O0Oo0), Long.valueOf(this.f18302oOooooOooo));
        this.f18302oOooooOooo -= j;
        this.f18301oOooOoOooO--;
    }
}
