package sg.bigo.ads.ad.interstitial.c;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.common.view.RoundedImageView;

/* loaded from: classes8.dex */
public class k extends a {
    protected View o;
    protected RoundedImageView p;
    protected TextView q;
    protected View r;
    protected RoundedImageView s;
    protected RoundedImageView t;
    protected Button u;

    /* renamed from: sg.bigo.ads.ad.interstitial.c.k$1 */
    public class AnonymousClass1 implements u.a {
        final /* synthetic */ sg.bigo.ads.ad.interstitial.r a;

        public AnonymousClass1(sg.bigo.ads.ad.interstitial.r rVar) {
            rVar = rVar;
        }

        @Override // sg.bigo.ads.common.utils.u.a
        public final void a(@NonNull Rect rect) {
            k.this.a(rVar, rect);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.c.k$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Runnable a;

        public AnonymousClass2(Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k.this.m();
            Runnable runnable = runnable;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public k(@NonNull sg.bigo.ads.ad.b.c cVar, int i, @NonNull sg.bigo.ads.api.a.m mVar, @Nullable sg.bigo.ads.ad.interstitial.e.c cVar2) {
        super(cVar, i, mVar, cVar2);
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public final void a(double d) {
        TextView textView;
        int i;
        if (d <= 3.0d) {
            textView = this.l;
            if (textView == null) {
                return;
            } else {
                i = sg.bigo.ads.ad.interstitial.d.b;
            }
        } else {
            textView = this.l;
            if (textView == null) {
                return;
            } else {
                i = sg.bigo.ads.ad.interstitial.d.a;
            }
        }
        textView.setTextColor(sg.bigo.ads.common.w.b.a(i, 0.6f));
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public void d(sg.bigo.ads.ad.interstitial.r rVar) {
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            return;
        }
        this.o = viewGroup.findViewById(R.id.inter_end_page);
        this.p = (RoundedImageView) this.k.findViewById(R.id.inter_icon);
        this.q = (TextView) this.k.findViewById(R.id.inter_title);
        l().a(this.p);
        l().a(this.q, null);
        this.r = this.k.findViewById(R.id.inter_end_page_image_layout);
        this.s = (RoundedImageView) this.k.findViewById(R.id.inter_end_page_image);
        this.t = (RoundedImageView) this.k.findViewById(R.id.inter_end_page_image_background);
        float fA = sg.bigo.ads.common.utils.e.a(this.s.getContext(), 8);
        this.s.setCornerRadius(fA);
        this.t.setCornerRadius(fA);
        this.t.setBackgroundColor(654311423);
        sg.bigo.ads.common.utils.u.a(this.r, new u.a() { // from class: sg.bigo.ads.ad.interstitial.c.k.1
            final /* synthetic */ sg.bigo.ads.ad.interstitial.r a;

            public AnonymousClass1(sg.bigo.ads.ad.interstitial.r rVar2) {
                rVar = rVar2;
            }

            @Override // sg.bigo.ads.common.utils.u.a
            public final void a(@NonNull Rect rect) {
                k.this.a(rVar, rect);
            }
        });
        a(f(rVar2));
    }

    @Override // sg.bigo.ads.ad.interstitial.v
    public final boolean f() {
        return true;
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public int h() {
        return R.layout.bigo_ad_activity_interstitial_rich_video_end_18;
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public final void i() {
        String strI = ((sg.bigo.ads.core.a.a) this.f.f()).i();
        TextView textView = (TextView) this.k.findViewById(R.id.inter_advertiser);
        if (TextUtils.isEmpty(strI)) {
            textView.setVisibility(8);
        } else {
            textView.setText(strI);
        }
    }

    @NonNull
    public sg.bigo.ads.ad.interstitial.b l() {
        return sg.bigo.ads.ad.interstitial.b.d;
    }

    public final void m() {
        if (this.u == null || !j()) {
            return;
        }
        sg.bigo.ads.ad.interstitial.c.e(this.u);
    }

    public void a(int i) {
        Button button = (Button) this.k.findViewById(R.id.inter_btn_cta);
        this.u = button;
        if (button != null) {
            float fA = sg.bigo.ads.common.utils.e.a(this.k.getContext(), 8);
            this.u.setBackground(sg.bigo.ads.common.utils.d.a(fA, fA, fA, fA, (Rect) null, i));
            sg.bigo.ads.ad.interstitial.d.a(this.u, sg.bigo.ads.common.w.b.a(i));
            l().a(this.u);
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

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public void a(int i, boolean z, boolean z2) {
        sg.bigo.ads.ad.b.a.a(this.s, 5);
        sg.bigo.ads.ad.b.a.a(this.t, 5);
        if (z) {
            sg.bigo.ads.ad.b.a.a(this.j, this.s, 4, this.f, i);
            sg.bigo.ads.ad.b.a.a(this.j, this.t, 4, this.f, i);
        } else {
            ViewGroup viewGroup = this.j;
            RoundedImageView roundedImageView = this.s;
            sg.bigo.ads.core.adview.h hVar = sg.bigo.ads.ad.interstitial.r.F;
            sg.bigo.ads.ad.b.a.a(viewGroup, roundedImageView, 4, hVar, 0);
            sg.bigo.ads.ad.b.a.a(this.j, this.t, 4, hVar, 0);
        }
        sg.bigo.ads.ad.b.a.a(this.k, 9);
        if (z2) {
            sg.bigo.ads.ad.b.a.a(this.j, this.k, 4, this.f, i);
        } else {
            sg.bigo.ads.ad.b.a.a(this.j, this.k, 4, sg.bigo.ads.ad.interstitial.r.F, 0);
        }
    }

    @Override // sg.bigo.ads.ad.interstitial.c.a
    public final void a(Runnable runnable) {
        super.a(new Runnable() { // from class: sg.bigo.ads.ad.interstitial.c.k.2
            final /* synthetic */ Runnable a;

            public AnonymousClass2(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                k.this.m();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    public void a(sg.bigo.ads.ad.interstitial.r rVar, @NonNull Rect rect) {
        sg.bigo.ads.common.p pVarB = b(rVar);
        int iA = sg.bigo.ads.common.utils.e.a(this.r.getContext(), 16);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = iA * 2;
        int i2 = iWidth - i;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.s.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
        sg.bigo.ads.common.p pVarA = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, iWidth, iHeight - i);
        sg.bigo.ads.common.p pVarA2 = sg.bigo.ads.common.p.a(pVarB.b, pVarB.c, i2, iHeight);
        if (pVarA.a(pVarA2)) {
            layoutParams.width = pVarA.b;
            layoutParams.height = pVarA.c + i;
            marginLayoutParams.topMargin = iA;
            marginLayoutParams.bottomMargin = iA;
            marginLayoutParams2.leftMargin = iA;
            marginLayoutParams2.rightMargin = iA;
        } else {
            layoutParams.width = pVarA2.b + i;
            layoutParams.height = pVarA2.c;
            marginLayoutParams.leftMargin = iA;
            marginLayoutParams.rightMargin = iA;
            marginLayoutParams2.topMargin = iA;
            marginLayoutParams2.bottomMargin = iA;
        }
        this.r.requestLayout();
        this.s.requestLayout();
        this.t.requestLayout();
    }
}
