package sg.bigo.ads.ad.interstitial;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.R;
import sg.bigo.ads.api.MediaView;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.view.RoundedFrameLayout;
import sg.bigo.ads.common.view.YandexWarningTextView;

/* loaded from: classes8.dex */
public final class s {

    /* renamed from: sg.bigo.ads.ad.interstitial.s$1 */
    public static class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View a;
        final /* synthetic */ YandexWarningTextView b;
        final /* synthetic */ RoundedFrameLayout c;
        final /* synthetic */ float d;
        final /* synthetic */ ViewGroup e;
        final /* synthetic */ sg.bigo.ads.ad.b.c f;
        final /* synthetic */ MediaView g;
        final /* synthetic */ int h;

        public AnonymousClass1(View view, YandexWarningTextView yandexWarningTextView, RoundedFrameLayout roundedFrameLayout, float f, ViewGroup viewGroup, sg.bigo.ads.ad.b.c cVar, MediaView mediaView, int i) {
            view = view;
            yandexWarningTextView = yandexWarningTextView;
            roundedFrameLayout = roundedFrameLayout;
            f = f;
            viewGroup = viewGroup;
            cVar = cVar;
            mediaView = mediaView;
            i = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int measuredHeight = view.getMeasuredHeight();
            int iC = sg.bigo.ads.common.utils.e.c(view.getContext());
            if (measuredHeight <= 0) {
                measuredHeight = sg.bigo.ads.common.utils.e.a(view.getContext(), 130);
            }
            int paddingTop = yandexWarningTextView.getPaddingTop();
            int paddingBottom = yandexWarningTextView.getPaddingBottom();
            int iA = sg.bigo.ads.common.utils.e.a(yandexWarningTextView.getContext(), 16);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yandexWarningTextView.getLayoutParams();
            int i = marginLayoutParams.topMargin;
            if (iC < 2000) {
                iA *= 2;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) roundedFrameLayout.getLayoutParams();
            int i2 = marginLayoutParams2.topMargin;
            int i3 = marginLayoutParams2.bottomMargin;
            int i4 = marginLayoutParams2.leftMargin;
            int i5 = marginLayoutParams2.rightMargin;
            int iRound = Math.round(f * iC) + paddingBottom + paddingTop;
            int i6 = (((((iC - measuredHeight) - iRound) - i) - iA) - i2) - i3;
            if (iC <= 1000) {
                i6 = iC / 2;
                TextView textView = (TextView) viewGroup.findViewById(R.id.inter_description);
                if (textView != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                    marginLayoutParams3.topMargin = 0;
                    textView.setLayoutParams(marginLayoutParams3);
                }
                ViewGroup viewGroup = (ViewGroup) viewGroup.findViewById(R.id.bigo_ad_btn_class);
                if (viewGroup != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
                    marginLayoutParams4.topMargin = 0;
                    viewGroup.setLayoutParams(marginLayoutParams4);
                }
                TextView textView2 = (TextView) viewGroup.findViewById(R.id.inter_title);
                if (textView2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) textView2.getLayoutParams();
                    marginLayoutParams5.topMargin = 0;
                    textView2.setLayoutParams(marginLayoutParams5);
                }
            }
            int i7 = (view.getContext().getResources().getDisplayMetrics().widthPixels - i4) - i5;
            sg.bigo.ads.common.p pVarA = s.a(cVar);
            sg.bigo.ads.common.p pVarA2 = sg.bigo.ads.common.p.a(pVarA.b, pVarA.c, i7, i6);
            roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(r1.getContext(), 8));
            marginLayoutParams2.setMargins(i4, i2, i5, i3);
            marginLayoutParams2.height = pVarA2.c;
            marginLayoutParams2.width = pVarA2.b;
            sg.bigo.ads.common.utils.u.c(mediaView, -1, -1);
            roundedFrameLayout.setLayoutParams(marginLayoutParams2);
            if (i == 0) {
                yandexWarningTextView.setVisibility(8);
                return;
            }
            marginLayoutParams.height = iRound;
            marginLayoutParams.bottomMargin = iA;
            yandexWarningTextView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.s$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ float b;
        final /* synthetic */ sg.bigo.ads.ad.b.c c;
        final /* synthetic */ RoundedFrameLayout d;
        final /* synthetic */ MediaView e;

        public AnonymousClass2(float f, sg.bigo.ads.ad.b.c cVar, RoundedFrameLayout roundedFrameLayout, MediaView mediaView) {
            f = f;
            cVar = cVar;
            roundedFrameLayout = roundedFrameLayout;
            mediaView = mediaView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iC = sg.bigo.ads.common.utils.e.c(yandexWarningTextView.getContext());
            int i = yandexWarningTextView.getContext().getResources().getDisplayMetrics().widthPixels;
            int iRound = Math.round(f * iC) + yandexWarningTextView.getPaddingBottom() + yandexWarningTextView.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = yandexWarningTextView.getLayoutParams();
            int iA = sg.bigo.ads.common.utils.e.a(yandexWarningTextView.getContext(), 20);
            int i2 = (i / 2) - (iA * 3);
            sg.bigo.ads.common.p pVarA = s.a(cVar);
            roundedFrameLayout.setCornerRadius(sg.bigo.ads.common.utils.e.a(r5.getContext(), 8));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) roundedFrameLayout.getLayoutParams();
            marginLayoutParams.setMargins(iA, iA, iA, iA);
            if (pVarA.getHeight() <= pVarA.getWidth()) {
                marginLayoutParams.width = i2;
                marginLayoutParams.height = (int) (((pVarA.getHeight() * 1.0f) * i2) / pVarA.getWidth());
                sg.bigo.ads.common.utils.u.c(mediaView, -1, -1);
            }
            roundedFrameLayout.setLayoutParams(marginLayoutParams);
            layoutParams.height = iRound;
            yandexWarningTextView.setLayoutParams(layoutParams);
        }
    }

    public static int a(NativeAd nativeAd, int i) {
        Integer numA = a(nativeAd);
        return numA != null ? numA.intValue() : i;
    }

    public static int a(NativeAd nativeAd, int i, boolean[] zArr) {
        int iIntValue;
        boolean z = true;
        if (i == 2) {
            iIntValue = -14972829;
        } else if (i == 3) {
            Integer numA = a(nativeAd);
            if (numA != null) {
                iIntValue = numA.intValue();
            } else {
                z = false;
                iIntValue = -16736769;
            }
        } else {
            iIntValue = -16736769;
        }
        a(zArr, z);
        return iIntValue;
    }

    @LayoutRes
    public static int a(@NonNull sg.bigo.ads.common.p pVar, int i) {
        sg.bigo.ads.common.t.a.a(0, 3, "interNo6", "layoutStyle:" + i + "...materialSize:" + pVar);
        return ((31 == i || 32 == i) && pVar.a()) ? pVar.getWidth() / pVar.getHeight() > 0 ? R.layout.bigo_ad_activity_interstitial_rich_video_land_material_31_32 : 31 == i ? R.layout.bigo_ad_activity_interstitial_rich_video_left_material_31 : R.layout.bigo_ad_activity_interstitial_rich_video_right_material_32 : R.layout.bigo_ad_activity_interstitial_native_center;
    }

    public static Bitmap a(Context context, sg.bigo.ads.ad.b.c cVar, f fVar, @NonNull g gVar) {
        return a(context, cVar, fVar, gVar, false);
    }

    public static Bitmap a(Context context, sg.bigo.ads.ad.b.c cVar, f fVar, @NonNull g gVar, boolean z) {
        if (context == null || gVar == null) {
            return null;
        }
        String creativeId = fVar != null ? fVar.c : "";
        if (cVar != null && sg.bigo.ads.common.utils.q.a((CharSequence) creativeId)) {
            creativeId = cVar.getCreativeId();
        }
        return sg.bigo.ads.common.utils.d.a(context, (sg.bigo.ads.ad.b.f.a(creativeId, 4) * 0.5f) + 3.5f, gVar.f, gVar.d, gVar.e, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static Integer a(NativeAd nativeAd) {
        Integer numF;
        if (!(nativeAd instanceof sg.bigo.ads.ad.b.e) || (numF = ((sg.bigo.ads.ad.b.e) nativeAd).F()) == null) {
            return null;
        }
        return numF;
    }

    @NonNull
    public static sg.bigo.ads.common.p a(sg.bigo.ads.ad.b.c cVar) {
        o.a aVar;
        if (cVar == null) {
            return new sg.bigo.ads.common.p(-1, -1);
        }
        sg.bigo.ads.api.core.n nVarAV = ((sg.bigo.ads.core.a.a) cVar.f()).aV();
        if (nVarAV != null) {
            sg.bigo.ads.common.p pVar = new sg.bigo.ads.common.p(nVarAV.a, nVarAV.b);
            if (pVar.a()) {
                return pVar;
            }
        }
        if (cVar instanceof sg.bigo.ads.ad.b.d) {
            sg.bigo.ads.core.f.a.p pVar2 = ((sg.bigo.ads.ad.b.d) cVar).K;
            if (pVar2 != null) {
                sg.bigo.ads.common.p pVar3 = new sg.bigo.ads.common.p(pVar2.x, pVar2.w);
                if (pVar3.a()) {
                    return pVar3;
                }
            }
            o.c cVarAy = ((sg.bigo.ads.core.a.a) cVar.f()).ay();
            if (cVarAy != null) {
                sg.bigo.ads.common.p pVar4 = new sg.bigo.ads.common.p(cVarAy.a(), cVarAy.b());
                if (pVar4.a()) {
                    return pVar4;
                }
            }
        } else {
            o.a[] aVarArrAx = ((sg.bigo.ads.core.a.a) cVar.f()).ax();
            if (!sg.bigo.ads.common.utils.k.a(aVarArrAx)) {
                for (int i = 0; i < aVarArrAx.length && (aVar = aVarArrAx[i]) != null; i++) {
                    sg.bigo.ads.common.p pVar5 = new sg.bigo.ads.common.p(aVar.a(), aVarArrAx[i].b());
                    if (pVar5.a()) {
                        return pVar5;
                    }
                }
            }
        }
        return new sg.bigo.ads.common.p(-1, -1);
    }

    private static void a(boolean[] zArr, boolean z) {
        if (sg.bigo.ads.common.utils.k.a(zArr)) {
            return;
        }
        zArr[0] = z;
    }
}
