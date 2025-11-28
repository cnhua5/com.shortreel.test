package sg.bigo.ads.ad.interstitial.c;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RoundedImageView;

/* loaded from: classes8.dex */
public class i extends g {
    private View t;
    private RoundedImageView u;

    /* renamed from: sg.bigo.ads.ad.interstitial.c.i$1 */
    public class AnonymousClass1 implements u.a {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.r a;

        public AnonymousClass1(sg.bigo.ads.ad.interstitial.r rVar) {
            rVar = rVar;
        }

        @Override // sg.bigo.ads.common.utils.u.a
        public final void a(@NonNull Rect rect) {
            int iA;
            float fA;
            int i;
            int i2;
            sg.bigo.ads.common.p pVarB = i.this.b(rVar);
            if (pVarB.a(rect.width(), rect.height())) {
                i2 = -1;
                fA = 0.0f;
                iA = 0;
                i = -1;
            } else {
                iA = sg.bigo.ads.common.utils.e.a(i.this.u.getContext(), 20);
                int i3 = iA * 2;
                sg.bigo.ads.common.p pVarA = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, rect.width() - i3, rect.height() - i3);
                int i4 = pVarA.b;
                int i5 = pVarA.c;
                fA = sg.bigo.ads.common.utils.e.a(i.this.u.getContext(), 8);
                i = i5;
                i2 = i4;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i.this.u.getLayoutParams();
            marginLayoutParams.setMargins(iA, iA, iA, iA);
            marginLayoutParams.width = i2;
            marginLayoutParams.height = i;
            i.this.u.requestLayout();
            i.this.u.setCornerRadius(fA);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.i$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Runnable a;

        public AnonymousClass2(Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            }
            i.this.m();
        }
    }

    public i(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    @Override // sg.bigo.ads.ad.interstitial.c.g, sg.bigo.ads.ad.interstitial.c.a
    public final void d(sg.bigo.ads.ad.interstitial.r rVar) {
        super.d(rVar);
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            return;
        }
        this.t = viewGroup.findViewById(R.id.inter_end_page_image_layout);
        this.u = (RoundedImageView) this.k.findViewById(R.id.inter_end_page_image);
        sg.bigo.ads.common.utils.u.a(this.t, new u.a() { // from class: sg.bigo.ads.ad.interstitial.c.i.1
            final /* synthetic */ sg.bigo.ads.ad.interstitial.r a;

            public AnonymousClass1(sg.bigo.ads.ad.interstitial.r rVar2) {
                rVar = rVar2;
            }

            @Override // sg.bigo.ads.common.utils.u.a
            public final void a(@NonNull Rect rect) {
                int iA;
                float fA;
                int i;
                int i2;
                sg.bigo.ads.common.p pVarB = i.this.b(rVar);
                if (pVarB.a(rect.width(), rect.height())) {
                    i2 = -1;
                    fA = 0.0f;
                    iA = 0;
                    i = -1;
                } else {
                    iA = sg.bigo.ads.common.utils.e.a(i.this.u.getContext(), 20);
                    int i3 = iA * 2;
                    sg.bigo.ads.common.p pVarA = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, rect.width() - i3, rect.height() - i3);
                    int i4 = pVarA.b;
                    int i5 = pVarA.c;
                    fA = sg.bigo.ads.common.utils.e.a(i.this.u.getContext(), 8);
                    i = i5;
                    i2 = i4;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) i.this.u.getLayoutParams();
                marginLayoutParams.setMargins(iA, iA, iA, iA);
                marginLayoutParams.width = i2;
                marginLayoutParams.height = i;
                i.this.u.requestLayout();
                i.this.u.setCornerRadius(fA);
            }
        });
        TextView textView = this.l;
        if (textView != null) {
            sg.bigo.ads.ad.interstitial.d.a(textView, -1);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c.g, sg.bigo.ads.ad.interstitial.c.a
    public final int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_16_17;
    }

    @Override // sg.bigo.ads.ad.interstitial.c.g
    public final void l() {
        View view = this.o;
        if (view != null) {
            view.setBackgroundColor(-1);
        }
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

    @Override // sg.bigo.ads.ad.interstitial.c.g, sg.bigo.ads.ad.interstitial.c.a
    public final void a(double d) {
    }

    @Override // sg.bigo.ads.ad.interstitial.c.g, sg.bigo.ads.ad.interstitial.c.a
    public final void a(int i, boolean z, boolean z2) {
        sg.bigo.ads.ad.b.a.a(this.u, 5);
        if (z) {
            sg.bigo.ads.ad.b.a.a(this.j, this.u, 4, this.f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(this.j, this.u, 4, sg.bigo.ads.ad.interstitial.r.F, 0);
        }
        sg.bigo.ads.ad.b.a.a(this.t, 9);
        ViewGroup viewGroup = this.j;
        if (z2) {
            sg.bigo.ads.ad.b.a.a(viewGroup, this.t, 4, this.f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(viewGroup, this.t, 4, sg.bigo.ads.ad.interstitial.r.F, 0);
        }
        sg.bigo.ads.api.a.m mVar = this.g;
        boolean z3 = true;
        if (mVar != null && mVar.a("endpage.ad_component_clickable_switch") != 1) {
            z3 = false;
        }
        View view = this.o;
        if (view != null) {
            sg.bigo.ads.ad.b.a.a(view, 18);
            if (z3) {
                sg.bigo.ads.ad.b.a.a(this.j, this.o, 8, this.f, i);
            } else {
                sg.bigo.ads.ad.b.a.a(this.j, this.o, 8, sg.bigo.ads.ad.interstitial.r.F, 0);
            }
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c.g, sg.bigo.ads.ad.interstitial.c.a
    public final void a(Runnable runnable) {
        b(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.i.2
            final /* synthetic */ Runnable a;

            public AnonymousClass2(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                i.this.m();
            }
        });
    }
}
