package sg.bigo.ads.ad.interstitial;

import android.app.Activity;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.k;

/* loaded from: classes8.dex */
public abstract class i<T extends k<?>> extends sg.bigo.ads.controller.e.b<T> implements k.b {
    public AdCountDownButton A;
    final AtomicBoolean B;
    private final AtomicBoolean a;
    private long b;
    private long c;
    public T y;
    protected ViewGroup z;

    /* renamed from: sg.bigo.ads.ad.interstitial.i$1 */
    public class AnonymousClass1 implements AdCountDownButton.a {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
        public final void a() {
            i.this.d(true);
        }

        @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
        public final void a(Rect rect) {
            i.this.y.y = rect;
        }
    }

    public i(@NonNull Activity activity) {
        super(activity);
        this.a = new AtomicBoolean(false);
        this.B = new AtomicBoolean(true);
        this.b = 0L;
        this.c = 0L;
    }

    private void b() {
        AdCountDownButton adCountDownButton = (AdCountDownButton) o(R.id.inter_btn_close);
        this.A = adCountDownButton;
        if (adCountDownButton != null) {
            adCountDownButton.setOnCloseListener(new AdCountDownButton.a() { // from class: sg.bigo.ads.ad.interstitial.i.1
                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
                public final void a() {
                    i.this.d(true);
                }

                @Override // sg.bigo.ads.ad.interstitial.AdCountDownButton.a
                public final void a(Rect rect) {
                    i.this.y.y = rect;
                }
            });
        }
    }

    public int B() {
        return 1;
    }

    public void C() {
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public void D() {
        sg.bigo.ads.common.utils.n nVar;
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null && (nVar = adCountDownButton.b) != null) {
            nVar.b();
        }
        if (this.y != null && this.a.compareAndSet(false, true)) {
            this.y.a(B(), 2);
        }
        T t = this.y;
        if (t != null) {
            t.destroy();
        }
    }

    @Override // sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void N() {
        super.N();
        try {
            T t = (T) this.K;
            this.y = t;
            if (t == null) {
                ap();
                return;
            }
            ao();
            if (O()) {
                int i = R.layout.bigo_ad_activity_popup;
                int i2 = this.I.getResources().getDisplayMetrics().widthPixels;
                int iC = sg.bigo.ads.common.utils.e.c(this.I);
                this.I.setContentView(sg.bigo.ads.common.utils.a.a(this.I, i, null, false), new ViewGroup.LayoutParams(i2, iC));
            } else {
                n(R.layout.bigo_ad_activity_interstitial);
            }
            if (f()) {
                return;
            }
            Q();
        } catch (Exception unused) {
            a("Illegal InterstitialAd.");
        }
    }

    public boolean O() {
        return false;
    }

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final boolean P() {
        return O();
    }

    public final void Q() {
        m();
        this.z = (ViewGroup) o(R.id.inter_main);
        int iR = R();
        Activity activity = this.I;
        ViewGroup viewGroup = this.z;
        sg.bigo.ads.common.utils.a.a(activity, iR, viewGroup, viewGroup != null);
        b();
        g(iR);
        this.y.a(this);
        this.y.z();
    }

    @LayoutRes
    public abstract int R();

    public abstract boolean S();

    public final void T() {
        if (this.y != null && !this.a.get()) {
            this.b += SystemClock.elapsedRealtime() - this.c;
            this.y.a(B(), this.b);
            this.b = 0L;
        }
        ap();
    }

    @Override // sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void U() {
        if (g() && this.B.compareAndSet(true, false)) {
            h();
        }
    }

    @Override // sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void V() {
        if (i() && this.B.compareAndSet(false, true)) {
            j();
        }
    }

    @Override // sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void W() {
    }

    @Override // sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    public void X() {
    }

    public final void a(String str) {
        T t = this.y;
        if (t != null) {
            t.e(str);
        }
        ap();
    }

    public void d(boolean z) {
        T();
    }

    public abstract boolean f();

    public abstract void g(@LayoutRes int i);

    @Override // sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void g(boolean z) {
        if (z) {
            ao();
        }
    }

    @CallSuper
    public void h() {
        h(false);
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.c();
    }

    public boolean i() {
        return true;
    }

    @CallSuper
    public void j() {
        h(true);
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton == null || adCountDownButton.c) {
            return;
        }
        adCountDownButton.b();
    }

    public abstract void m();

    public void b(String str) {
    }

    public boolean g() {
        return true;
    }

    public final void h(boolean z) {
        this.B.set(z);
        if (z) {
            this.b += SystemClock.elapsedRealtime() - this.c;
        } else {
            this.c = SystemClock.elapsedRealtime();
        }
    }

    public final void j(@DrawableRes int i) {
        AdCountDownButton adCountDownButton = this.A;
        if (adCountDownButton != null) {
            adCountDownButton.setCloseImageResource(i);
        }
    }
}
