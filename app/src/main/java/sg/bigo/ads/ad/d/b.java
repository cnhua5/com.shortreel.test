package sg.bigo.ads.ad.d;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.banner.c;
import sg.bigo.ads.ad.interstitial.AdCountDownButton;
import sg.bigo.ads.ad.interstitial.m;
import sg.bigo.ads.ad.interstitial.o;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes8.dex */
public class b extends m implements c.a {

    /* renamed from: sg.bigo.ads.ad.d.b$1 */
    public class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View a;
        final /* synthetic */ View b;

        public AnonymousClass1(View view, View view2) {
            view = view;
            view = view2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            sg.bigo.ads.common.w.b.a(sg.bigo.ads.common.utils.b.a(2), view);
            sg.bigo.ads.common.utils.b.a(view);
        }
    }

    public b(@NonNull Activity activity) {
        super(activity);
        activity.overridePendingTransition(0, 0);
    }

    @Override // sg.bigo.ads.ad.interstitial.m, sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.api.core.BaseAdActivityImpl
    public final void D() {
        super.D();
        ((o) this.y).z.o = null;
    }

    @Override // sg.bigo.ads.ad.interstitial.i
    public final boolean O() {
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.m, sg.bigo.ads.ad.interstitial.i
    public final int R() {
        return R.layout.bigo_ad_activity_popup_banner;
    }

    @Override // sg.bigo.ads.ad.interstitial.i, sg.bigo.ads.controller.e.b, sg.bigo.ads.api.core.BaseAdActivityImpl
    @CallSuper
    public final void X() {
        super.X();
        this.I.overridePendingTransition(0, 0);
    }

    @Override // sg.bigo.ads.ad.banner.c.a
    public final void a(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = i + sg.bigo.ads.common.utils.e.a(this.I, 10);
        layoutParams.leftMargin = Math.max((i2 - this.A.getMeasuredWidth()) - sg.bigo.ads.common.utils.e.a(this.I, 10), 0);
        layoutParams.setMarginStart(Math.max((i2 - this.A.getMeasuredWidth()) - sg.bigo.ads.common.utils.e.a(this.I, 10), 0));
        this.A.setLayoutParams(layoutParams);
    }

    @Override // sg.bigo.ads.ad.interstitial.m, sg.bigo.ads.ad.interstitial.i
    public final void g(@LayoutRes int i) {
        super.g(i);
        T t = this.y;
        if (t != 0) {
            ((o) t).z.o = this;
            AdCountDownButton adCountDownButton = this.A;
            if (adCountDownButton != null) {
                adCountDownButton.setShowCloseButtonInCountdown(false);
                this.A.setTakeoverTickEvent(false);
                this.A.a(((o) this.y).x(), (AdCountDownButton.b) null);
            }
        }
        View viewO = o(R.id.inter_container);
        u.a(viewO, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sg.bigo.ads.ad.d.b.1
            final /* synthetic */ View a;
            final /* synthetic */ View b;

            public AnonymousClass1(View viewO2, View view2) {
                view = viewO2;
                view = view2;
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                sg.bigo.ads.common.w.b.a(sg.bigo.ads.common.utils.b.a(2), view);
                sg.bigo.ads.common.utils.b.a(view);
            }
        });
    }
}
