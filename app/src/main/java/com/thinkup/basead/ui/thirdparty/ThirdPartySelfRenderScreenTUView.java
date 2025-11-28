package com.thinkup.basead.ui.thirdparty;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mo;
import com.thinkup.basead.ui.BaseScreenTUView;
import com.thinkup.basead.ui.CloseImageView;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUNativeAdInfo;
import com.thinkup.core.api.TUNetworkConfirmInfo;
import com.thinkup.core.common.mn.oo.o.oo;
import com.thinkup.core.common.n.nn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class ThirdPartySelfRenderScreenTUView extends BaseScreenTUView implements oo {
    private static final int nmm = 0;
    private static final String nmo = "ThirdPartySelfRenderScreenTUView";
    private View nmn;
    private View nn0;
    private TUNativeAdInfo.AdPrepareInfo nnm;
    private com.thinkup.core.common.mn.oo.o.m nnn;
    private BaseAd nno;
    private boolean o000;
    private FrameLayout o00m;
    private boolean o00o;

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartySelfRenderScreenTUView$1 */
    public class AnonymousClass1 implements nn {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.n.nn
        public final void o(String str, String str2) {
            ThirdPartySelfRenderScreenTUView.this.o(on.o(str, str2));
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onVideoError(str, str2);
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdClicked(View view) {
            if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.m(new mm().o(1, com.thinkup.basead.mixad.om.m.o));
            }
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onAdClicked(view);
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdDislikeButtonClick() {
            String unused = ThirdPartySelfRenderScreenTUView.nmo;
            if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o0();
            }
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onClose();
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdImpressed() {
            if (ThirdPartySelfRenderScreenTUView.this.o00o) {
                return;
            }
            ThirdPartySelfRenderScreenTUView.m(ThirdPartySelfRenderScreenTUView.this);
            if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o(new mm());
            }
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onAdImpressed();
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoEnd() {
            if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.m();
            }
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onAdVideoEnd();
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoProgress(int i) {
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onAdVideoStart() {
            if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o();
            }
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onAdVideoStart();
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onDeeplinkCallback(boolean z) {
            if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o(z);
            }
            if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                ThirdPartySelfRenderScreenTUView.this.nnn.onDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.core.common.n.nm
        public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
        }
    }

    /* renamed from: com.thinkup.basead.ui.thirdparty.ThirdPartySelfRenderScreenTUView$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ThirdPartySelfRenderScreenTUView.this.ono();
        }
    }

    public ThirdPartySelfRenderScreenTUView(Context context) {
        super(context);
        this.o000 = true;
        this.o00o = false;
    }

    public static /* synthetic */ boolean m(ThirdPartySelfRenderScreenTUView thirdPartySelfRenderScreenTUView) {
        thirdPartySelfRenderScreenTUView.o00o = true;
        return true;
    }

    private View nmn() {
        try {
            Context context = getContext();
            CloseImageView closeImageView = new CloseImageView(context, null);
            closeImageView.setBackgroundResource(o0o.o(context, "myoffer_base_close_icon", mn.n));
            int iO = o0o.o(getContext(), 24.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iO, iO);
            layoutParams.gravity = 5;
            int iO2 = o0o.o(context, 5.0f);
            if (nno()) {
                layoutParams.topMargin = iO2;
            } else {
                layoutParams.topMargin = o0o.m(context) + iO2;
            }
            layoutParams.rightMargin = iO2;
            this.o00m.addView(closeImageView, layoutParams);
            return closeImageView;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private void nn0() {
        mon.o(this.nmn);
        BaseAd baseAd = this.nno;
        ViewGroup customAdContainer = baseAd != null ? baseAd.getCustomAdContainer() : null;
        try {
            if (this.nmn.getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 17;
                if (customAdContainer != null) {
                    mon.o((View) customAdContainer);
                    customAdContainer.addView(this.nmn);
                    this.o00m.addView(customAdContainer, layoutParams);
                } else {
                    this.o00m.addView(this.nmn, layoutParams);
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.nmn.getLayoutParams();
                if (customAdContainer != null) {
                    mon.o((View) customAdContainer);
                    customAdContainer.addView(this.nmn);
                    this.o00m.addView(customAdContainer, layoutParams2);
                } else {
                    this.o00m.addView(this.nmn, layoutParams2);
                }
            }
            if (customAdContainer != null) {
                customAdContainer.setBackgroundColor(0);
            }
        } catch (Throwable th) {
            Log.e(nmo, "addAdView() >>> failed: " + th.getMessage());
        }
    }

    private boolean nno() {
        oom oomVar = this.mo0;
        return oomVar != null && oomVar.mm == Integer.parseInt("2");
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView, com.thinkup.basead.ui.BaseTUView
    public void destroy() {
        super.destroy();
        BaseAd baseAd = this.nno;
        if (baseAd != null) {
            baseAd.setNativeEventListener(null);
            this.nno.clear(this);
            this.nno.destroy();
        }
        RelativeLayout relativeLayout = this.o0o;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        removeAllViews();
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public void init() {
        BaseAd baseAd = this.nno;
        if (baseAd == null) {
            return;
        }
        baseAd.setNativeEventListener(new nn() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartySelfRenderScreenTUView.1
            public AnonymousClass1() {
            }

            @Override // com.thinkup.core.common.n.nn
            public final void o(String str, String str2) {
                ThirdPartySelfRenderScreenTUView.this.o(on.o(str, str2));
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onVideoError(str, str2);
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onAdClicked(View view) {
                if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                    ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.m(new mm().o(1, com.thinkup.basead.mixad.om.m.o));
                }
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onAdClicked(view);
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onAdDislikeButtonClick() {
                String unused = ThirdPartySelfRenderScreenTUView.nmo;
                if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                    ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o0();
                }
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onClose();
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onAdImpressed() {
                if (ThirdPartySelfRenderScreenTUView.this.o00o) {
                    return;
                }
                ThirdPartySelfRenderScreenTUView.m(ThirdPartySelfRenderScreenTUView.this);
                if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                    ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o(new mm());
                }
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onAdImpressed();
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onAdVideoEnd() {
                if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                    ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.m();
                }
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onAdVideoEnd();
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onAdVideoProgress(int i) {
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onAdVideoStart() {
                if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                    ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o();
                }
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onAdVideoStart();
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onDeeplinkCallback(boolean z) {
                if (((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn != null) {
                    ((BaseScreenTUView) ThirdPartySelfRenderScreenTUView.this).omn.o(z);
                }
                if (ThirdPartySelfRenderScreenTUView.this.nnn != null) {
                    ThirdPartySelfRenderScreenTUView.this.nnn.onDeeplinkCallback(z);
                }
            }

            @Override // com.thinkup.core.common.n.nm
            public final void onDownloadConfirmCallback(Context context, View view, TUNetworkConfirmInfo tUNetworkConfirmInfo) {
            }
        });
        this.nno.registerListener(this.o00m, this.nnm);
        View view = this.nn0;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.thirdparty.ThirdPartySelfRenderScreenTUView.2
                public AnonymousClass2() {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ThirdPartySelfRenderScreenTUView.this.ono();
                }
            });
        }
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void mo0() {
        TUNativeAdInfo.AdPrepareInfo adPrepareInfo = this.nnm;
        if (adPrepareInfo == null) {
            return;
        }
        View closeView = adPrepareInfo.getCloseView();
        if (closeView == null && (!nno() || this.o000)) {
            closeView = nmn();
        }
        this.nn0 = closeView;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void moo() {
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final int no() {
        return 0;
    }

    @Override // com.thinkup.basead.ui.BaseTUView
    public final void o() {
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final void ono() {
        mo moVar = this.omn;
        if (moVar != null) {
            moVar.o0();
        }
        com.thinkup.core.common.mn.oo.o.m mVar = this.nnn;
        if (mVar != null) {
            mVar.onClose();
        }
    }

    public void setMixNativeAdEventListener(com.thinkup.core.common.mn.oo.o.m mVar) {
        this.nnn = mVar;
    }

    @Override // com.thinkup.basead.ui.BaseScreenTUView
    public final boolean o(int i) {
        return false;
    }

    public ThirdPartySelfRenderScreenTUView(Context context, oom oomVar, ooo oooVar, String str, int i, int i2, BaseAd baseAd, View view, TUNativeAdInfo.AdPrepareInfo adPrepareInfo) {
        super(context, oomVar, oooVar, str, i, i2);
        this.o000 = true;
        this.o00o = false;
        this.o00m = new FrameLayout(getContext());
        this.o00m.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        if (adPrepareInfo != null) {
            this.nnm = adPrepareInfo;
        } else {
            this.nnm = new TUNativeAdInfo.AdPrepareInfo();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(o0o.o(context, 32.0f), o0o.o(context, 8.0f));
            layoutParams.gravity = 85;
            this.nnm.setChoiceViewLayoutParams(layoutParams);
        }
        if (oomVar != null) {
            oon oonVar = oomVar.nn;
            if (oonVar instanceof com.thinkup.basead.mixad.oo.n) {
                this.o000 = ((com.thinkup.basead.mixad.oo.n) oonVar).o0();
            }
        }
        this.nmn = view;
        this.nno = baseAd;
        mon.o(view);
        BaseAd baseAd2 = this.nno;
        ViewGroup customAdContainer = baseAd2 != null ? baseAd2.getCustomAdContainer() : null;
        try {
            if (this.nmn.getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.gravity = 17;
                if (customAdContainer != null) {
                    mon.o((View) customAdContainer);
                    customAdContainer.addView(this.nmn);
                    this.o00m.addView(customAdContainer, layoutParams2);
                } else {
                    this.o00m.addView(this.nmn, layoutParams2);
                }
            } else {
                ViewGroup.LayoutParams layoutParams3 = this.nmn.getLayoutParams();
                if (customAdContainer != null) {
                    mon.o((View) customAdContainer);
                    customAdContainer.addView(this.nmn);
                    this.o00m.addView(customAdContainer, layoutParams3);
                } else {
                    this.o00m.addView(this.nmn, layoutParams3);
                }
            }
            if (customAdContainer != null) {
                customAdContainer.setBackgroundColor(0);
            }
        } catch (Throwable th) {
            Log.e(nmo, "addAdView() >>> failed: " + th.getMessage());
        }
        mo0();
        setBackgroundColor(0);
        addView(this.o00m);
    }

    private void o(Context context, oom oomVar, TUNativeAdInfo.AdPrepareInfo adPrepareInfo) {
        if (adPrepareInfo != null) {
            this.nnm = adPrepareInfo;
        } else {
            this.nnm = new TUNativeAdInfo.AdPrepareInfo();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(o0o.o(context, 32.0f), o0o.o(context, 8.0f));
            layoutParams.gravity = 85;
            this.nnm.setChoiceViewLayoutParams(layoutParams);
        }
        if (oomVar != null) {
            oon oonVar = oomVar.nn;
            if (oonVar instanceof com.thinkup.basead.mixad.oo.n) {
                this.o000 = ((com.thinkup.basead.mixad.oo.n) oonVar).o0();
            }
        }
    }
}
