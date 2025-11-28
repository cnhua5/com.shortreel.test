package sg.bigo.ads.ad.interstitial.g;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import sg.bigo.ads.R;
import sg.bigo.ads.ad.interstitial.r;
import sg.bigo.ads.api.a.m;
import sg.bigo.ads.common.p;
import sg.bigo.ads.common.utils.e;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RoundedImageView;

/* loaded from: classes8.dex */
public class c extends a {
    protected View s;
    protected TextView t;
    protected View u;
    protected RoundedImageView v;

    /* renamed from: sg.bigo.ads.ad.interstitial.g.c$1 */
    public class AnonymousClass1 implements u.a {
        final /* synthetic */ r a;

        public AnonymousClass1(r rVar) {
            rVar = rVar;
        }

        @Override // sg.bigo.ads.common.utils.u.a
        public final void a(@NonNull Rect rect) {
            c.this.a(rVar, rect);
        }
    }

    public c(@NonNull sg.bigo.ads.ad.b.c cVar, @NonNull m mVar, @NonNull p pVar) {
        super(cVar, mVar, pVar);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public void a(int i, boolean z, boolean z2) {
        super.a(i, z, z2);
        sg.bigo.ads.ad.b.a.a(this.v, 5);
        RoundedImageView roundedImageView = this.v;
        if (roundedImageView != null) {
            if (z) {
                sg.bigo.ads.ad.b.a.a(this.j, roundedImageView, 10, this.f, i);
            } else {
                sg.bigo.ads.ad.b.a.a(this.j, roundedImageView, 10, r.F, 0);
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public void d(@NonNull r rVar) {
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            return;
        }
        this.s = viewGroup.findViewById(R.id.inter_click_guide_container);
        this.u = this.k.findViewById(R.id.inter_click_guide_image_layout);
        this.v = (RoundedImageView) this.k.findViewById(R.id.inter_click_guide_image_background);
        this.v.setCornerRadius(e.a(this.k.getContext(), 8));
        this.v.setBackgroundColor(654311423);
        u.a(this.u, new u.a() { // from class: sg.bigo.ads.ad.interstitial.g.c.1
            final /* synthetic */ r a;

            public AnonymousClass1(r rVar2) {
                rVar = rVar2;
            }

            @Override // sg.bigo.ads.common.utils.u.a
            public final void a(@NonNull Rect rect) {
                c.this.a(rVar, rect);
            }
        });
        l().a(this.t, null);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final void e(@NonNull r rVar) {
        super.e(rVar);
        RoundedImageView roundedImageView = this.m;
        if (roundedImageView != null) {
            roundedImageView.setCornerRadius(e.a(roundedImageView.getContext(), 8));
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public void f(@NonNull r rVar) {
        super.f(rVar);
        l().a(this.n);
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final boolean g() {
        return false;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public int h() {
        return R.layout.bigo_ad_view_click_guide_2;
    }

    @Override // sg.bigo.ads.ad.interstitial.g.a
    public final void k() {
        super.k();
        l().a(this.l);
    }

    @NonNull
    public sg.bigo.ads.ad.interstitial.b l() {
        return sg.bigo.ads.ad.interstitial.b.d;
    }

    public void a(@NonNull r rVar, @NonNull Rect rect) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.addRule(12, 0);
        layoutParams.addRule(3, this.u.getId());
        this.n.requestLayout();
        p pVarB = b(rVar);
        int iA = e.a(this.u.getContext(), 16);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = iA * 2;
        int i2 = iWidth - i;
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.u.getLayoutParams();
        layoutParams2.addRule(2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.m.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.v.getLayoutParams();
        p pVarA = p.a(pVarB.b, pVarB.c, iWidth, iHeight - i);
        p pVarA2 = p.a(pVarB.b, pVarB.c, i2, iHeight);
        if (pVarA.a(pVarA2)) {
            layoutParams2.width = pVarA.b;
            layoutParams2.height = pVarA.c + i;
            marginLayoutParams.topMargin = iA;
            marginLayoutParams.bottomMargin = iA;
            marginLayoutParams2.leftMargin = iA;
            marginLayoutParams2.rightMargin = iA;
        } else {
            layoutParams2.width = pVarA2.b + i;
            layoutParams2.height = pVarA2.c;
            marginLayoutParams.leftMargin = iA;
            marginLayoutParams.rightMargin = iA;
            marginLayoutParams2.topMargin = iA;
            marginLayoutParams2.bottomMargin = iA;
        }
        this.m.requestLayout();
        this.v.requestLayout();
        this.u.requestLayout();
    }

    @Override // sg.bigo.ads.ad.interstitial.v
    public final boolean d() {
        sg.bigo.ads.core.a.a aVar;
        sg.bigo.ads.ad.b.c cVar = this.f;
        if (cVar == null || (aVar = (sg.bigo.ads.core.a.a) cVar.f()) == null) {
            return true;
        }
        return aVar.aR();
    }
}
