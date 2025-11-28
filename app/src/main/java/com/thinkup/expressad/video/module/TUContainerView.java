package com.thinkup.expressad.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.thinkup.expressad.foundation.m0.omm;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.mo.n;
import com.thinkup.expressad.video.dynview.widget.TUOrderCampView;
import com.thinkup.expressad.video.module.o.o;
import com.thinkup.expressad.video.module.o.o.mn;
import com.thinkup.expressad.video.module.o.o.mo;
import com.thinkup.expressad.video.module.o.o.n0;
import com.thinkup.expressad.video.module.o.o.on;
import com.thinkup.expressad.video.signal.factory.m;
import com.thinkup.expressad.video.signal.m0;
import com.thinkup.expressad.video.signal.oo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class TUContainerView extends TUBaseView implements m0, oo {
    private boolean m00;
    private int m0m;
    private boolean m0n;
    private boolean m0o;
    private int mm0;
    private String mmm;
    private m mmn;
    private int mmo;
    private TUOrderCampView mn0;
    private boolean mnm;
    private List<o0> mnn;
    private boolean mno;
    private boolean mo0;
    private int mom;
    private int mon;
    private int moo;
    private TUPlayableView nm;
    private TUClickCTAView nn;
    private TUClickMiniCardView o00;
    private TUH5EndCardView o0m;
    private TUVideoEndCoverView o0n;
    private TUNativeEndCardView o0o;
    private int om0;
    private int omm;
    private int omn;
    private int omo;
    private boolean on0;
    private boolean onm;
    private boolean onn;
    private boolean ono;
    private TUVastEndCardView oo0;
    private TUAlertWebview oom;
    private String oon;
    private TULandingPageView ooo;

    /* renamed from: com.thinkup.expressad.video.module.TUContainerView$4, reason: invalid class name */
    public class AnonymousClass4 extends mo {
        public AnonymousClass4(o oVar) {
            super(oVar);
        }

        @Override // com.thinkup.expressad.video.module.o.o.mo, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
        public final void o(int i, Object obj) {
            super.o(i, obj);
            if (i == 100) {
                TUContainerView.this.webviewshow();
                TUContainerView tUContainerView = TUContainerView.this;
                tUContainerView.onConfigurationChanged(tUContainerView.getResources().getConfiguration());
            }
        }
    }

    public TUContainerView(Context context) {
        super(context);
        this.omo = 1;
        this.omm = 1;
        this.omn = 1;
        this.on0 = false;
        this.ono = false;
        this.onm = false;
        this.onn = false;
        this.m00 = true;
        this.m0o = false;
        this.m0n = false;
        this.mo0 = false;
        this.mno = false;
        this.mnm = false;
        this.mnn = new ArrayList();
    }

    private void m() {
        setWrapContent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
        }
    }

    private void m0() {
        if (this.o0m == null) {
            o(this.mmn, (Integer) 2);
        }
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView == null || !tUH5EndCardView.isLoadSuccess()) {
            mo();
            TUH5EndCardView tUH5EndCardView2 = this.o0m;
            if (tUH5EndCardView2 != null) {
                tUH5EndCardView2.reportRenderResult("timeout", 3);
                this.o0m.setError(true);
            }
        } else {
            this.m0n = true;
            addView(this.o0m);
            webviewshow();
            onConfigurationChanged(getResources().getConfiguration());
            this.o0m.excuteTask();
            this.o0m.setNotchValue(this.mmm, this.moo, this.mom, this.mon, this.mm0);
        }
        TUH5EndCardView tUH5EndCardView3 = this.o0m;
        if (tUH5EndCardView3 != null) {
            tUH5EndCardView3.setUnitId(this.oon);
        }
    }

    private void mm() {
        TUVideoEndCoverView tUVideoEndCoverView = this.o0n;
        if (tUVideoEndCoverView == null) {
            m mVar = this.mmn;
            this.mmn = mVar;
            if (tUVideoEndCoverView == null) {
                TUVideoEndCoverView tUVideoEndCoverView2 = new TUVideoEndCoverView(this.o);
                this.o0n = tUVideoEndCoverView2;
                tUVideoEndCoverView2.setCampaign(this.m);
                this.o0n.setNotifyListener(new mo(this.oo));
                this.o0n.preLoadData(mVar);
            }
        }
        addView(this.o0n);
        onConfigurationChanged(getResources().getConfiguration());
        this.mnm = true;
        bringToFront();
    }

    private void mn() {
        if (this.nm == null) {
            preLoadData(this.mmn);
        }
        addView(this.nm);
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            tUPlayableView.setUnitId(this.oon);
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.m0n() && this.m.moo() == 2) {
                this.nm.setCloseVisible(0);
            }
            this.nm.setNotchValue(this.mmm, this.moo, this.mom, this.mon, this.mm0);
        }
    }

    private void mo() {
        this.omo = 1;
        if (this.o0o == null) {
            o(this.mmn, (Integer) 2);
        }
        addView(this.o0o);
        onConfigurationChanged(getResources().getConfiguration());
        this.o0o.notifyShowListener();
        this.mnm = true;
        bringToFront();
    }

    private void n0() {
        if (this.nn == null) {
            m(-1);
        }
        if (this.nn != null) {
            o0 o0Var = this.m;
            if (o0Var == null || !o0Var.mm()) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(12, -1);
                addView(this.nn, 0, layoutParams);
            }
        }
    }

    private void nm() {
        if (this.oom == null) {
            nn();
        }
        TUAlertWebview tUAlertWebview = this.oom;
        if (tUAlertWebview != null && tUAlertWebview.getParent() != null) {
            removeView(this.oom);
        }
        addView(this.oom);
    }

    private void nn() {
        if (this.oom == null) {
            TUAlertWebview tUAlertWebview = new TUAlertWebview(this.o);
            this.oom = tUAlertWebview;
            tUAlertWebview.setUnitId(this.oon);
            this.oom.setCampaign(this.m);
        }
        this.oom.preLoadData(this.mmn);
    }

    private void no() {
        if (this.o00 == null) {
            m(-2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        if (this.onm && this.m00) {
            this.m00 = false;
            layoutParams.width = 1;
            layoutParams.height = 1;
        }
        addView(this.o00, layoutParams);
    }

    private void o00() {
        this.ono = false;
        this.mnm = false;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            int i = 0;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof TUContainerView) {
                    i++;
                } else {
                    viewGroup.bringChildToFront(childAt);
                }
            }
        }
    }

    private void o0o() {
        o0 o0Var = this.m;
        if (o0Var == null) {
            return;
        }
        String strMo0 = o0Var.mo0();
        int i = 404;
        if (!TextUtils.isEmpty(strMo0)) {
            try {
                i = Integer.parseInt(omm.o(strMo0, "ecid"));
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        this.o0o = new TUNativeEndCardView(this.o, null, true, i, this.m.oo() == 2, this.n0, this.m.o0mo());
        if (this.m.mn() != 5) {
            this.o0o.setCampaign(this.m);
            return;
        }
        o oVar = this.oo;
        if (oVar != null && (oVar instanceof mn)) {
            ((mn) oVar).o(this.m);
        }
        this.o0o.setCampaign(this.m);
    }

    private void om() {
        if (this.oo0 == null) {
            o(this.mmn, (Integer) 3);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        addView(this.oo0, layoutParams);
        this.oo0.notifyShowListener();
    }

    private void on() {
        if (this.ooo == null) {
            o(this.mmn, (Integer) 4);
        }
        this.ooo.setUnitId(this.oon);
        this.ooo.preLoadData(this.mmn);
        addView(this.ooo);
    }

    private void oo() {
        o0 o0Var = this.m;
        if (o0Var != null) {
            boolean zMm = o0Var.mm();
            boolean zOm = oom.om(this.m.mo0());
            if (zMm && !zOm) {
                mo();
                return;
            }
        }
        if (this.omo != 2 || this.m0n) {
            mo();
        } else {
            m0();
        }
    }

    public void addOrderViewData(List<o0> list) {
        if (list == null) {
            return;
        }
        this.mnn = list;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (view != null) {
            o(view);
            super.addView(view);
        }
    }

    public boolean canBackPress() {
        if (this.o0o != null) {
            return false;
        }
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            return tUH5EndCardView.canBackPress();
        }
        TULandingPageView tULandingPageView = this.ooo;
        if (tULandingPageView != null) {
            return tULandingPageView.canBackPress();
        }
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            return tUPlayableView.canBackPress();
        }
        return false;
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void configurationChanged(int i, int i2, int i3) {
        TUClickMiniCardView tUClickMiniCardView = this.o00;
        if (tUClickMiniCardView == null || tUClickMiniCardView.getVisibility() != 0) {
            return;
        }
        this.o00.resizeMiniCard(i, i2);
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void defaultShow() {
        super.defaultShow();
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public boolean endCardShowing() {
        return this.on0;
    }

    public boolean endcardIsPlayable() {
        TUH5EndCardView tUH5EndCardView = this.o0m;
        return tUH5EndCardView != null && tUH5EndCardView.isPlayable();
    }

    public TUH5EndCardView getH5EndCardView() {
        TUH5EndCardView tUH5EndCardView = this.o0m;
        return tUH5EndCardView == null ? this.nm : tUH5EndCardView;
    }

    public o0 getReSetCampaign() {
        if (!this.m.mm() || !TextUtils.isEmpty(this.m.mo0())) {
            return null;
        }
        int size = this.mnn.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (this.mnn.get(i2) != null && this.mnn.get(i2).on00() == this.m.on00()) {
                    i = i2 - 1;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (i < 0 || i >= size || this.mnn.get(i) == null) {
            return null;
        }
        return this.mnn.get(i);
    }

    public boolean getShowingTransparent() {
        return this.onm;
    }

    public String getUnitID() {
        return this.oon;
    }

    public int getVideoInteractiveType() {
        return this.om0;
    }

    public int getVideoSkipTime() {
        return this.m0m;
    }

    @Override // com.thinkup.expressad.video.signal.m0, com.thinkup.expressad.video.signal.oo
    public void handlerPlayableException(String str) {
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            tUH5EndCardView.handlerPlayableException(str);
            if (!this.m0n) {
                return;
            }
        }
        oo();
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void hideAlertWebview() {
        if (isLast()) {
            return;
        }
        if (this.mno && !this.mnm) {
            o00();
            this.mno = false;
        }
        TUAlertWebview tUAlertWebview = this.oom;
        if (tUAlertWebview == null || tUAlertWebview.getParent() == null) {
            return;
        }
        removeView(this.oom);
        TUClickCTAView tUClickCTAView = this.nn;
        if (tUClickCTAView == null || tUClickCTAView.getParent() == null) {
            return;
        }
        setWrapContent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void init(Context context) {
        setVisibility(0);
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void install(o0 o0Var) {
        this.oo.o(105, o0Var);
    }

    public boolean isLast() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup != null && viewGroup.indexOfChild(this) == 0;
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void ivRewardAdsWithoutVideo(String str) {
        this.oo.o(103, str);
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public boolean miniCardLoaded() {
        TUClickMiniCardView tUClickMiniCardView = this.o00;
        return tUClickMiniCardView != null && tUClickMiniCardView.isLoadSuccess();
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public boolean miniCardShowing() {
        return this.ono;
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void notifyCloseBtn(int i) {
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            tUPlayableView.notifyCloseBtn(i);
        }
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            tUH5EndCardView.notifyCloseBtn(i);
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TUBaseView[] tUBaseViewArr = {this.nm, this.nn, this.o00, this.o0o, this.o0m, this.oo0, this.ooo, this.o0n};
        for (int i = 0; i < 8; i++) {
            TUBaseView tUBaseView = tUBaseViewArr[i];
            if (tUBaseView != null && (tUBaseView instanceof TUClickMiniCardView)) {
                tUBaseView.onSelfConfigurationChanged(configuration);
            } else if (tUBaseView != null && tUBaseView.getVisibility() == 0 && tUBaseView.getParent() != null && !isLast()) {
                tUBaseView.onSelfConfigurationChanged(configuration);
            }
        }
    }

    public void onEndcardBackPress() {
        if (this.o0o != null || this.oo0 != null) {
            this.oo.o(104, "");
            return;
        }
        if (this.ooo != null) {
            this.oo.o(103, "");
            return;
        }
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            tUH5EndCardView.onBackPress();
        }
    }

    public void onMiniEndcardBackPress() {
        if (this.ono) {
            this.oo.o(107, "");
        }
    }

    public void onPlayableBackPress() {
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            tUPlayableView.onBackPress();
        }
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void orientation(Configuration configuration) throws JSONException {
        TUH5EndCardView[] tUH5EndCardViewArr = {this.nm, this.o00, this.o0m, this.oom};
        for (int i = 0; i < 4; i++) {
            TUH5EndCardView tUH5EndCardView = tUH5EndCardViewArr[i];
            if (tUH5EndCardView != null && tUH5EndCardView.getVisibility() == 0) {
                tUH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.om
    public void preLoadData(final m mVar) {
        this.mmn = mVar;
        o0 o0Var = this.m;
        if (o0Var != null) {
            if (o0Var.moo() == 2) {
                if (this.nm == null) {
                    this.nm = new TUPlayableView(this.o);
                }
                this.nm.setCloseDelayShowTime(this.omm);
                this.nm.setPlayCloseBtnTm(this.omn);
                this.nm.setCampaign(this.m);
                this.nm.setNotifyListener(new AnonymousClass4(this.oo));
                this.nm.preLoadData(mVar);
            } else {
                m(this.om0);
                if (this.m.mm()) {
                    try {
                        o(mVar, Integer.valueOf(this.m.m0o()));
                    } catch (Throwable th) {
                        th.getMessage();
                        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: com.thinkup.expressad.video.module.TUContainerView.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                TUContainerView tUContainerView = TUContainerView.this;
                                tUContainerView.o(mVar, Integer.valueOf(tUContainerView.m.m0o()));
                            }
                        });
                    }
                    oom.om(this.m.mo0());
                } else {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.module.TUContainerView.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            TUContainerView tUContainerView = TUContainerView.this;
                            tUContainerView.o(mVar, Integer.valueOf(tUContainerView.m.m0o()));
                        }
                    }, getVideoSkipTime());
                }
            }
            nn();
        }
    }

    @Override // com.thinkup.expressad.video.signal.m0, com.thinkup.expressad.video.signal.oo
    public void readyStatus(int i) {
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            tUH5EndCardView.readyStatus(i);
        }
    }

    public void release() {
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            tUH5EndCardView.release();
            this.o0m = null;
        }
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            tUPlayableView.release();
        }
        TULandingPageView tULandingPageView = this.ooo;
        if (tULandingPageView != null) {
            tULandingPageView.release();
        }
        TUNativeEndCardView tUNativeEndCardView = this.o0o;
        if (tUNativeEndCardView != null) {
            tUNativeEndCardView.clearMoreOfferBitmap();
            this.o0o.release();
        }
        if (this.oo != null) {
            this.oo = null;
        }
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void resizeMiniCard(int i, int i2, int i3) {
        TUClickMiniCardView tUClickMiniCardView = this.o00;
        if (tUClickMiniCardView != null) {
            tUClickMiniCardView.resizeMiniCard(i, i2);
            this.o00.setRadius(i3);
            removeAllViews();
            setMatchParent();
            this.mnm = true;
            bringToFront();
            no();
        }
    }

    public void setCloseDelayTime(int i) {
        this.omm = i;
    }

    public void setEndscreenType(int i) {
        this.omo = i;
    }

    public void setJSFactory(m mVar) {
        this.mmn = mVar;
    }

    public void setNotchPadding(int i, int i2, int i3, int i4, int i5) {
        String.format("%1s-%2s-%3s-%4s-%5s", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i));
        this.mmo = i;
        this.moo = i2;
        this.mom = i3;
        this.mon = i4;
        this.mm0 = i5;
        this.mmm = com.thinkup.expressad.foundation.m0.mo.o(i, i2, i3, i4, i5);
        TUNativeEndCardView tUNativeEndCardView = this.o0o;
        if (tUNativeEndCardView != null) {
            tUNativeEndCardView.setNotchPadding(i2, i3, i4, i5);
        }
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null && tUH5EndCardView.o0n != null) {
            tUH5EndCardView.setNotchValue(this.mmm, i2, i3, i4, i5);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) this.o0m.o0n, "oncutoutfetched", Base64.encodeToString(this.mmm.getBytes(), 0));
        }
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null && tUPlayableView.o0n != null) {
            tUPlayableView.setNotchValue(this.mmm, i2, i3, i4, i5);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) this.nm.o0n, "oncutoutfetched", Base64.encodeToString(this.mmm.getBytes(), 0));
        }
        TUOrderCampView tUOrderCampView = this.mn0;
        if (tUOrderCampView != null) {
            tUOrderCampView.setNotchPadding(i2, i3, i4, i5);
        }
    }

    @Override // com.thinkup.expressad.video.module.TUBaseView
    public void setNotifyListener(o oVar) {
        super.setNotifyListener(oVar);
        TUBaseView[] tUBaseViewArr = {this.nm, this.nn, this.o00, this.o0o, this.o0m, this.oo0, this.ooo, this.o0n};
        for (int i = 0; i < 8; i++) {
            TUBaseView tUBaseView = tUBaseViewArr[i];
            if (tUBaseView != null) {
                if (tUBaseView instanceof TUClickMiniCardView) {
                    tUBaseView.setNotifyListener(new on(this.o00, oVar));
                } else {
                    tUBaseView.setNotifyListener(new mo(oVar));
                }
            }
        }
    }

    public void setOnPause() {
        TUNativeEndCardView tUNativeEndCardView = this.o0o;
        if (tUNativeEndCardView != null) {
            tUNativeEndCardView.setOnPause();
        }
    }

    public void setOnResume() {
        TUNativeEndCardView tUNativeEndCardView = this.o0o;
        if (tUNativeEndCardView != null) {
            tUNativeEndCardView.setOnResume();
        }
    }

    public void setPlayCloseBtnTm(int i) {
        this.omn = i;
    }

    public void setRewardStatus(boolean z) {
        this.mo0 = z;
    }

    public void setShowingTransparent(boolean z) {
        this.onm = z;
    }

    public void setTUClickMiniCardViewTransparent() {
        TUClickMiniCardView tUClickMiniCardView = this.o00;
        if (tUClickMiniCardView != null) {
            tUClickMiniCardView.setTUClickMiniCardViewTransparent();
            this.o00.setTUClickMiniCardViewClickable(false);
        }
    }

    public void setUnitID(String str) {
        this.oon = str;
    }

    public void setVideoInteractiveType(int i) {
        o0 o0Var = this.m;
        if (o0Var == null || !o0Var.mm()) {
            this.om0 = i;
            return;
        }
        int iO = n.o(this.m);
        if (iO == 100) {
            this.om0 = i;
        } else {
            this.om0 = iO;
        }
    }

    public void setVideoSkipTime(int i) {
        this.m0m = i;
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public boolean showAlertWebView() {
        TUAlertWebview tUAlertWebview = this.oom;
        if (tUAlertWebview == null || !tUAlertWebview.isLoadSuccess()) {
            return false;
        }
        setMatchParent();
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup.indexOfChild(this) != viewGroup.getChildCount() - 1 && !this.mnm) {
            removeAllViews();
            bringToFront();
            this.mno = true;
        }
        TUClickMiniCardView tUClickMiniCardView = this.o00;
        if (tUClickMiniCardView != null && tUClickMiniCardView.getParent() != null) {
            return false;
        }
        if (this.oom == null) {
            nn();
        }
        TUAlertWebview tUAlertWebview2 = this.oom;
        if (tUAlertWebview2 != null && tUAlertWebview2.getParent() != null) {
            removeView(this.oom);
        }
        addView(this.oom);
        setBackgroundColor(0);
        this.oom.webviewshow();
        return true;
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void showEndcard(int i) {
        o0 o0Var = this.m;
        if (o0Var != null) {
            if (i == 1) {
                o oVar = this.oo;
                if (oVar != null) {
                    oVar.o(104, "");
                }
            } else if (i == 100) {
                if (o0Var.moo() == 2) {
                    this.onn = true;
                }
                o(this.nm);
                setMatchParent();
                mo();
            } else if (i == 3) {
                removeAllViews();
                setMatchParent();
                if (this.oo0 == null) {
                    o(this.mmn, (Integer) 3);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.addRule(13, -1);
                addView(this.oo0, layoutParams);
                this.oo0.notifyShowListener();
                this.mnm = true;
                bringToFront();
            } else if (i == 4) {
                o oVar2 = this.oo;
                if (oVar2 != null) {
                    oVar2.o(113, "");
                }
                removeAllViews();
                setMatchParent();
                if (this.ooo == null) {
                    o(this.mmn, (Integer) 4);
                }
                this.ooo.setUnitId(this.oon);
                this.ooo.preLoadData(this.mmn);
                addView(this.ooo);
                this.mnm = true;
                bringToFront();
            } else if (i != 5) {
                removeAllViews();
                setMatchParent();
                this.mnm = true;
                bringToFront();
                oo();
                o oVar3 = this.oo;
                if (oVar3 != null) {
                    oVar3.o(117, "");
                }
            } else {
                o oVar4 = this.oo;
                if (oVar4 != null) {
                    oVar4.o(106, "");
                }
            }
        }
        this.on0 = true;
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void showMiniCard(int i, int i2, int i3, int i4, int i5) {
        TUClickMiniCardView tUClickMiniCardView = this.o00;
        if (tUClickMiniCardView != null) {
            tUClickMiniCardView.setMiniCardLocation(i, i2, i3, i4);
            this.o00.setRadius(i5);
            this.o00.setCloseVisible(8);
            this.o00.setClickable(false);
            removeAllViews();
            setMatchParent();
            this.mnm = true;
            bringToFront();
            no();
            if (this.m0o) {
                return;
            }
            this.m0o = true;
            this.oo.o(109, "");
            this.oo.o(117, "");
        }
    }

    public void showOrderCampView() {
        TUOrderCampView tUOrderCampView = new TUOrderCampView(this.o);
        this.mn0 = tUOrderCampView;
        tUOrderCampView.setCampaignExes(this.mnn);
        o oVar = this.oo;
        if (oVar != null && (oVar instanceof mn)) {
            ((mn) oVar).o(this.mnn);
        }
        this.mn0.setNotifyListener(new mo(this.oo));
        this.mn0.setRewarded(this.mo0);
        this.mn0.setNotchPadding(this.moo, this.mom, this.mon, this.mm0);
        this.mn0.setCampOrderViewBuildCallback(new com.thinkup.expressad.video.dynview.om.m() { // from class: com.thinkup.expressad.video.module.TUContainerView.3
            @Override // com.thinkup.expressad.video.dynview.om.m
            public final void m() {
                if (TUContainerView.this.m.oo() == 2) {
                    TUContainerView.this.showVideoEndCover();
                } else {
                    TUContainerView tUContainerView = TUContainerView.this;
                    tUContainerView.showEndcard(tUContainerView.m.m0o());
                }
            }

            @Override // com.thinkup.expressad.video.dynview.om.m
            public final void o() {
                o oVar2 = TUContainerView.this.oo;
                if (oVar2 != null) {
                    oVar2.o(117, "");
                }
            }
        });
        this.mn0.createView(this);
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void showPlayableView() {
        if (this.m == null || this.onn) {
            return;
        }
        removeAllViews();
        setMatchParent();
        if (this.nm == null) {
            preLoadData(this.mmn);
        }
        addView(this.nm);
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            tUPlayableView.setUnitId(this.oon);
            o0 o0Var = this.m;
            if (o0Var != null && o0Var.m0n() && this.m.moo() == 2) {
                this.nm.setCloseVisible(0);
            }
            this.nm.setNotchValue(this.mmm, this.moo, this.mom, this.mon, this.mm0);
        }
        this.mnm = true;
        bringToFront();
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void showVideoClickView(int i) {
        o0 o0Var;
        if (this.m != null) {
            if (i == -1) {
                if (isLast() || endCardShowing()) {
                    return;
                }
                o00();
                return;
            }
            if (i == 1) {
                if (this.on0) {
                    return;
                }
                TUH5EndCardView tUH5EndCardView = this.o0m;
                if (tUH5EndCardView != null && tUH5EndCardView.getParent() != null) {
                    removeView(this.o0m);
                }
                TUClickMiniCardView tUClickMiniCardView = this.o00;
                if (tUClickMiniCardView != null && tUClickMiniCardView.getParent() != null) {
                    removeView(this.o00);
                }
                TUClickCTAView tUClickCTAView = this.nn;
                if (tUClickCTAView == null || tUClickCTAView.getParent() == null) {
                    try {
                        o0 o0Var2 = this.m;
                        if (o0Var2 != null && o0Var2.moo() == 1) {
                            this.mnm = true;
                            if (this.nn == null) {
                                m(-1);
                            }
                            if (this.nn != null && ((o0Var = this.m) == null || !o0Var.mm())) {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                                layoutParams.addRule(12, -1);
                                addView(this.nn, 0, layoutParams);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (isLast()) {
                    bringToFront();
                    return;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            TUClickCTAView tUClickCTAView2 = this.nn;
            if (tUClickCTAView2 != null && tUClickCTAView2.getParent() != null) {
                removeView(this.nn);
            }
            TUAlertWebview tUAlertWebview = this.oom;
            if (tUAlertWebview == null || tUAlertWebview.getParent() == null) {
                TUClickMiniCardView tUClickMiniCardView2 = this.o00;
                if (tUClickMiniCardView2 == null || tUClickMiniCardView2.getParent() == null) {
                    try {
                        o0 o0Var3 = this.m;
                        if (o0Var3 != null && o0Var3.moo() == 1) {
                            setMatchParent();
                            no();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (!miniCardLoaded()) {
                    o00();
                    return;
                }
                TUH5EndCardView tUH5EndCardView2 = this.o0m;
                if (tUH5EndCardView2 != null && tUH5EndCardView2.getParent() != null) {
                    removeView(this.o0m);
                }
                o oVar = this.oo;
                if (oVar != null) {
                    oVar.o(112, "");
                }
                o0 o0Var4 = this.m;
                if (o0Var4 != null && !o0Var4.o0no()) {
                    this.m.o0nm();
                    com.thinkup.expressad.video.module.m.o.oo(this.o, this.m);
                }
                if (this.onm) {
                    o oVar2 = this.oo;
                    if (oVar2 != null) {
                        oVar2.o(115, "");
                    }
                } else {
                    this.mnm = true;
                    bringToFront();
                    webviewshow();
                    onConfigurationChanged(getResources().getConfiguration());
                }
                this.ono = true;
            }
        }
    }

    @Override // com.thinkup.expressad.video.signal.oo
    public void showVideoEndCover() {
        removeAllViews();
        setMatchParent();
        TUVideoEndCoverView tUVideoEndCoverView = this.o0n;
        if (tUVideoEndCoverView == null) {
            m mVar = this.mmn;
            this.mmn = mVar;
            if (tUVideoEndCoverView == null) {
                TUVideoEndCoverView tUVideoEndCoverView2 = new TUVideoEndCoverView(this.o);
                this.o0n = tUVideoEndCoverView2;
                tUVideoEndCoverView2.setCampaign(this.m);
                this.o0n.setNotifyListener(new mo(this.oo));
                this.o0n.preLoadData(mVar);
            }
        }
        addView(this.o0n);
        onConfigurationChanged(getResources().getConfiguration());
        this.mnm = true;
        bringToFront();
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void toggleCloseBtn(int i) {
        TUPlayableView tUPlayableView = this.nm;
        if (tUPlayableView != null) {
            tUPlayableView.toggleCloseBtn(i);
        }
        TUH5EndCardView tUH5EndCardView = this.o0m;
        if (tUH5EndCardView != null) {
            tUH5EndCardView.toggleCloseBtn(i);
        }
    }

    public void triggerCloseBtn(String str) {
        o oVar;
        if (this.m == null || (oVar = this.oo) == null) {
            return;
        }
        oVar.o(122, "");
        this.oo.o(104, "");
    }

    @Override // com.thinkup.expressad.video.signal.m0
    public void webviewshow() {
        TUH5EndCardView[] tUH5EndCardViewArr = {this.nm, this.o00, this.o0m, this.oom};
        for (int i = 0; i < 4; i++) {
            TUH5EndCardView tUH5EndCardView = tUH5EndCardViewArr[i];
            if (tUH5EndCardView != null && tUH5EndCardView.getVisibility() == 0 && tUH5EndCardView.getParent() != null && !isLast()) {
                tUH5EndCardView.webviewshow();
            }
        }
    }

    private boolean o() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup.indexOfChild(this) == viewGroup.getChildCount() - 1;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (view != null) {
            o(view);
            super.addView(view, layoutParams);
        }
    }

    private static void o(View view) {
        if (view != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    private void m(m mVar) {
        this.mmn = mVar;
        if (this.o0n == null) {
            TUVideoEndCoverView tUVideoEndCoverView = new TUVideoEndCoverView(this.o);
            this.o0n = tUVideoEndCoverView;
            tUVideoEndCoverView.setCampaign(this.m);
            this.o0n.setNotifyListener(new mo(this.oo));
            this.o0n.preLoadData(mVar);
        }
    }

    private void o(m mVar) {
        if (this.nm == null) {
            this.nm = new TUPlayableView(this.o);
        }
        this.nm.setCloseDelayShowTime(this.omm);
        this.nm.setPlayCloseBtnTm(this.omn);
        this.nm.setCampaign(this.m);
        this.nm.setNotifyListener(new AnonymousClass4(this.oo));
        this.nm.preLoadData(mVar);
    }

    private void m(int i) {
        if (i != -3) {
            if (i != -2) {
                if (this.nn == null) {
                    TUClickCTAView tUClickCTAView = new TUClickCTAView(this.o);
                    this.nn = tUClickCTAView;
                    tUClickCTAView.setCampaign(this.m);
                    this.nn.setUnitId(this.oon);
                    this.nn.setNotifyListener(new mo(this.oo));
                    this.nn.preLoadData(this.mmn);
                    return;
                }
                return;
            }
            o0 o0Var = this.m;
            if (o0Var == null || o0Var.m0o() != 2) {
                return;
            }
            if (this.o00 == null) {
                this.o00 = new TUClickMiniCardView(this.o);
            }
            this.o00.setCampaign(this.m);
            TUClickMiniCardView tUClickMiniCardView = this.o00;
            tUClickMiniCardView.setNotifyListener(new on(tUClickMiniCardView, this.oo));
            this.o00.preLoadData(this.mmn);
            setMatchParent();
            no();
            o00();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(m mVar, Integer num) {
        o oVar;
        o0 o0Var;
        this.mmn = mVar;
        o0 o0Var2 = this.m;
        if (o0Var2 != null) {
            if (num == null) {
                num = Integer.valueOf(o0Var2.m0o());
            }
            if (!isLast()) {
                o00();
            }
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue == 3) {
                    if (this.oo0 == null) {
                        this.oo0 = new TUVastEndCardView(this.o);
                    }
                    this.oo0.setCampaign(this.m);
                    this.oo0.setNotifyListener(new n0(this.oo));
                    this.oo0.preLoadData(mVar);
                    return;
                }
                if (iIntValue == 4) {
                    if (this.ooo == null) {
                        this.ooo = new TULandingPageView(this.o);
                    }
                    this.ooo.setCampaign(this.m);
                    this.ooo.setNotifyListener(new mo(this.oo));
                    return;
                }
                if (iIntValue != 5) {
                    if (this.omo == 2) {
                        boolean zMm = this.m.mm();
                        boolean zOm = oom.om(this.m.mo0());
                        if ((!zMm || zOm || (o0Var = this.m) == null || o0Var.m0n()) && this.m.oo() != 2) {
                            if (this.o0m == null) {
                                this.o0m = new TUH5EndCardView(this.o);
                            }
                            if (this.m.mn() == 5 && (oVar = this.oo) != null && (oVar instanceof mn)) {
                                ((mn) oVar).o(this.m);
                            }
                            this.o0m.setCampaign(this.m);
                            this.o0m.setCloseDelayShowTime(this.omm);
                            this.o0m.setNotifyListener(new mo(this.oo));
                            this.o0m.setUnitId(this.oon);
                            this.o0m.setNotchValue(this.mmm, this.moo, this.mom, this.mon, this.mm0);
                            this.o0m.preLoadData(mVar);
                            if (this.onm) {
                                return;
                            }
                            addView(this.o0m);
                            return;
                        }
                        return;
                    }
                    o0 o0Var3 = this.m;
                    int iN = (o0Var3 == null || o0Var3.mm0() == null) ? 0 : this.m.mm0().n();
                    TUNativeEndCardView tUNativeEndCardView = this.o0o;
                    if (tUNativeEndCardView == null && tUNativeEndCardView == null) {
                        if (this.m.mm()) {
                            o0o();
                        } else {
                            TUNativeEndCardView tUNativeEndCardView2 = new TUNativeEndCardView(this.o, null, false, -1, this.m.oo() == 2, iN, this.m.o0mo());
                            this.o0o = tUNativeEndCardView2;
                            tUNativeEndCardView2.setCampaign(this.m);
                        }
                    }
                    this.o0o.setLayout();
                    this.o0o.setCampaign(this.m);
                    this.o0o.setUnitId(this.oon);
                    this.o0o.setCloseBtnDelay(this.omm);
                    this.o0o.setNotifyListener(new mo(this.oo));
                    this.o0o.preLoadData(mVar);
                    this.o0o.setNotchPadding(this.moo, this.mom, this.mon, this.mm0);
                }
            }
        }
    }

    public TUContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.omo = 1;
        this.omm = 1;
        this.omn = 1;
        this.on0 = false;
        this.ono = false;
        this.onm = false;
        this.onn = false;
        this.m00 = true;
        this.m0o = false;
        this.m0n = false;
        this.mo0 = false;
        this.mno = false;
        this.mnm = false;
        this.mnn = new ArrayList();
    }

    private void m(TUH5EndCardView... tUH5EndCardViewArr) throws JSONException {
        for (int i = 0; i < 4; i++) {
            TUH5EndCardView tUH5EndCardView = tUH5EndCardViewArr[i];
            if (tUH5EndCardView != null && tUH5EndCardView.getVisibility() == 0) {
                tUH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }

    private void o(o oVar, TUBaseView... tUBaseViewArr) {
        for (int i = 0; i < 8; i++) {
            TUBaseView tUBaseView = tUBaseViewArr[i];
            if (tUBaseView != null) {
                if (tUBaseView instanceof TUClickMiniCardView) {
                    tUBaseView.setNotifyListener(new on(this.o00, oVar));
                } else {
                    tUBaseView.setNotifyListener(new mo(oVar));
                }
            }
        }
    }

    private void o(Configuration configuration, TUBaseView... tUBaseViewArr) {
        for (int i = 0; i < 8; i++) {
            TUBaseView tUBaseView = tUBaseViewArr[i];
            if (tUBaseView != null && (tUBaseView instanceof TUClickMiniCardView)) {
                tUBaseView.onSelfConfigurationChanged(configuration);
            } else if (tUBaseView != null && tUBaseView.getVisibility() == 0 && tUBaseView.getParent() != null && !isLast()) {
                tUBaseView.onSelfConfigurationChanged(configuration);
            }
        }
    }

    private void o(TUH5EndCardView... tUH5EndCardViewArr) {
        for (int i = 0; i < 4; i++) {
            TUH5EndCardView tUH5EndCardView = tUH5EndCardViewArr[i];
            if (tUH5EndCardView != null && tUH5EndCardView.getVisibility() == 0 && tUH5EndCardView.getParent() != null && !isLast()) {
                tUH5EndCardView.webviewshow();
            }
        }
    }
}
