package p177o000o000;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;

/* renamed from: o000ˊo000ນˊ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOOoooOOoo extends p177o000o000.oOoOoOoO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public float f16169O00ooO00oo;

    /* renamed from: o000ˊo000ນˊ.oOOooşoOOooವş$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static /* synthetic */ class oOoOoOoO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f16170oOooOoOooO;

        static {
            int[] iArr = new int[p305oo0oo0.oOoOoOoO.values().length];
            f16170oOooOoOooO = iArr;
            try {
                iArr[p305oo0oo0.oOoOoOoO.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16170oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16170oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16170oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16170oOooOoOooO[p305oo0oo0.oOoOoOoO.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: o000ˊo000ນˊ.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oOOoooOOoo.this.m16079O0O0oO0O0o();
        }
    }

    /* renamed from: o000ˊo000ນˊ.oOOooşoOOooವş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class RunnableC6153oOooooOooo implements Runnable {
        public RunnableC6153oOooooOooo() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oOOoooOOoo.this.f16175oOoOoOoO.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(oOOoooOOoo.this.f16174oOOoooOOoo).setInterpolator(new OvershootInterpolator(1.0f)).start();
        }
    }

    public oOOoooOOoo(View view, int i, p305oo0oo0.oOoOoOoO oooooooo) {
        super(view, i, oooooooo);
        this.f16169O00ooO00oo = 0.95f;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m16079O0O0oO0O0o() {
        int i = oOoOoOoO.f16170oOooOoOooO[this.f16173O000oO000o.ordinal()];
        if (i == 1) {
            this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth() / 2.0f);
            this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight() / 2.0f);
            return;
        }
        if (i == 2) {
            this.f16175oOoOoOoO.setPivotX(0.0f);
            this.f16175oOoOoOoO.setPivotY(0.0f);
            return;
        }
        if (i == 3) {
            this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth());
            this.f16175oOoOoOoO.setPivotY(0.0f);
        } else if (i == 4) {
            this.f16175oOoOoOoO.setPivotX(0.0f);
            this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight());
        } else {
            if (i != 5) {
                return;
            }
            this.f16175oOoOoOoO.setPivotX(r0.getMeasuredWidth());
            this.f16175oOoOoOoO.setPivotY(r0.getMeasuredHeight());
        }
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo16071oOoOoOoO() {
        this.f16175oOoOoOoO.setScaleX(this.f16169O00ooO00oo);
        this.f16175oOoOoOoO.setScaleY(this.f16169O00ooO00oo);
        this.f16175oOoOoOoO.setAlpha(0.0f);
        this.f16175oOoOoOoO.post(new oOooOoOooO());
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public void mo16072oOooOoOooO() {
        if (this.f16176oOooOoOooO) {
            return;
        }
        m16080O000oO000o(this.f16175oOoOoOoO.animate().scaleX(this.f16169O00ooO00oo).scaleY(this.f16169O00ooO00oo).alpha(0.0f).setDuration(this.f16174oOOoooOOoo).setInterpolator(new FastOutSlowInInterpolator())).start();
    }

    @Override // p177o000o000.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo16073oOooooOooo() {
        this.f16175oOoOoOoO.post(new RunnableC6153oOooooOooo());
    }
}
