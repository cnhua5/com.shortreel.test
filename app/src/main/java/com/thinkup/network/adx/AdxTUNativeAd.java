package com.thinkup.network.adx;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.video.AudioStats;
import com.thinkup.basead.om.o;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.om;
import com.thinkup.basead.on.oo;
import com.thinkup.basead.ui.BaseMediaTUView;
import com.thinkup.basead.ui.o;
import com.thinkup.core.api.TUShakeViewListener;
import com.thinkup.core.common.on.n0;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.oo.m;
import com.thinkup.core.common.oo.n;
import com.thinkup.nativead.api.TUNativePrepareExInfo;
import com.thinkup.nativead.api.TUNativePrepareInfo;
import com.thinkup.nativead.unitgroup.api.CustomNativeAd;

/* loaded from: classes7.dex */
public class AdxTUNativeAd extends CustomNativeAd {
    oom m;
    Context n;
    o o;
    boolean o0;
    View om;
    oo on;
    boolean oo;

    /* renamed from: com.thinkup.network.adx.AdxTUNativeAd$1 */
    public class AnonymousClass1 extends om {
        final /* synthetic */ Context oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ooo oooVar, n0 n0Var, Context context) {
            super(oooVar, n0Var);
            context = context;
        }

        @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
        public final void onAdClick(mm mmVar) {
            super.onAdClick(mmVar);
            AdxTUNativeAd.this.notifyAdClicked();
            if (AdxTUNativeAd.this.o.o().oo0() == 67) {
                if (AdxTUNativeAd.this.o.o(true, false)) {
                    n.o(context).o(AdxTUNativeAd.this.o.o().oom(), 1, 0);
                }
                if (AdxTUNativeAd.this.o.o(false, false)) {
                    m.o(context).o(AdxTUNativeAd.this.o.o().oom(), 1, 0);
                }
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onAdClosed() {
            AdxTUNativeAd.this.notifyAdDislikeClick();
        }

        @Override // com.thinkup.basead.on.oo, com.thinkup.basead.on.o
        public final void onAdShow(mm mmVar) {
            super.onAdShow(mmVar);
            AdxTUNativeAd.this.notifyAdImpression();
            if (AdxTUNativeAd.this.o.o().oo0() == 67) {
                if (AdxTUNativeAd.this.o.o(true, true)) {
                    n.o(context).o(AdxTUNativeAd.this.o.o().oom(), 0, 1);
                }
                if (AdxTUNativeAd.this.o.o(false, true)) {
                    m.o(context).o(AdxTUNativeAd.this.o.o().oom(), 0, 1);
                }
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onDeeplinkCallback(boolean z) {
            oon oonVar;
            oom oomVar = AdxTUNativeAd.this.m;
            if (oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0mo() <= 0) {
                AdxTUNativeAd.this.notifyDeeplinkCallback(z);
            }
        }

        @Override // com.thinkup.basead.on.o
        public final void onShowFailed(com.thinkup.basead.o0.om omVar) {
        }

        @Override // com.thinkup.basead.on.om
        public final void onTUImproveClickViewRenderFail(int i) {
            if (AdxTUNativeAd.this.o.o() != null && AdxTUNativeAd.this.o.o().m() == 2 && (AdxTUNativeAd.this.o.o() instanceof nn0)) {
                com.thinkup.core.common.oo0.oo.o(AdxTUNativeAd.this.getDetail(), ((nn0) AdxTUNativeAd.this.o.o()).oo0m(), AdxTUNativeAd.this.o.o().oom(), i);
            }
        }
    }

    /* renamed from: com.thinkup.network.adx.AdxTUNativeAd$2 */
    public class AnonymousClass2 implements o.InterfaceC0518o {
        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.ui.o.InterfaceC0518o
        public final void onProgressUpdate(long j, long j2) {
            if (AdxTUNativeAd.this.getVideoDuration() == AudioStats.AUDIO_AMPLITUDE_NONE) {
                AdxTUNativeAd.this.setVideoDuration(j2 / 1000.0d);
            }
            AdxTUNativeAd.this.notifyAdVideoPlayProgress((int) (j / 1000.0d));
        }

        @Override // com.thinkup.basead.ui.o.InterfaceC0518o
        public final void onVideoAdComplete() {
            AdxTUNativeAd.this.notifyAdVideoEnd();
        }

        @Override // com.thinkup.basead.ui.o.InterfaceC0518o
        public final void onVideoAdStartPlay(long j) {
            AdxTUNativeAd.this.setVideoDuration(j / 1000.0d);
            AdxTUNativeAd.this.notifyAdVideoStart();
        }

        @Override // com.thinkup.basead.ui.o.InterfaceC0518o
        public final void onVideoError(String str, String str2) {
            AdxTUNativeAd.this.notifyAdVideoVideoPlayFail(str, str2);
        }
    }

    /* renamed from: com.thinkup.network.adx.AdxTUNativeAd$3 */
    public class AnonymousClass3 implements BaseMediaTUView.o {
        public AnonymousClass3() {
        }

        @Override // com.thinkup.basead.ui.BaseMediaTUView.o
        public final void onClickCloseView() {
            AdxTUNativeAd.this.notifyAdDislikeClick();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AdxTUNativeAd(android.content.Context r2, com.thinkup.basead.om.o r3, com.thinkup.core.common.on.oom r4, boolean r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.network.adx.AdxTUNativeAd.<init>(android.content.Context, com.thinkup.basead.om.o, com.thinkup.core.common.on.oom, boolean, boolean):void");
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void clear(View view) {
        com.thinkup.basead.om.o oVar = this.o;
        if (oVar != null) {
            oVar.o0o();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void destroy() {
        com.thinkup.basead.om.o oVar = this.o;
        if (oVar != null) {
            oVar.o((com.thinkup.basead.on.o) null);
            this.o.o0m();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.om == null) {
            this.om = this.o.o(this.n, this.oo, new BaseMediaTUView.o() { // from class: com.thinkup.network.adx.AdxTUNativeAd.3
                public AnonymousClass3() {
                }

                @Override // com.thinkup.basead.ui.BaseMediaTUView.o
                public final void onClickCloseView() {
                    AdxTUNativeAd.this.notifyAdDislikeClick();
                }
            });
        }
        return this.om;
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public ViewGroup getCustomAdContainer() {
        return this.o.m();
    }

    @Override // com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public int getDownloadStatus() {
        int iOmn;
        com.thinkup.basead.om.o oVar = this.o;
        if (oVar == null || (iOmn = oVar.omn()) < 0) {
            return 0;
        }
        return iOmn;
    }

    @Override // com.thinkup.nativead.unitgroup.o, com.thinkup.core.api.ITUThirdPartyMaterial
    public View getShakeView(int i, int i2, TUShakeViewListener tUShakeViewListener) {
        return this.o.on0();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.ITUThirdPartyMaterial
    public double getVideoProgress() {
        return this.o != null ? r0.ono() / 1000.0d : super.getVideoProgress();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public boolean isNativeExpress() {
        return this.o.o00();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void onPause() {
        com.thinkup.basead.om.o oVar = this.o;
        if (oVar != null) {
            oVar.oo0();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void onResume() {
        com.thinkup.basead.om.o oVar = this.o;
        if (oVar != null) {
            oVar.o0n();
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void pauseVideo() {
        this.o.oom();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.nativead.unitgroup.o
    public void prepare(View view, TUNativePrepareInfo tUNativePrepareInfo) {
        oo ooVar = this.on;
        if (ooVar != null) {
            ooVar.updateTrackingInfo(getDetail());
            AdxTUInitManager.getInstance();
            AdxTUInitManager.o(getDetail(), this.m);
        }
        com.thinkup.basead.om.o oVar = this.o;
        if (oVar != null) {
            oVar.o0n();
        }
        if (this.o != null) {
            this.o.o(view, tUNativePrepareInfo.getClickViewList(), tUNativePrepareInfo instanceof TUNativePrepareExInfo ? ((TUNativePrepareExInfo) tUNativePrepareInfo).getCreativeClickViewList() : null, tUNativePrepareInfo.getChoiceViewLayoutParams(), tUNativePrepareInfo.getCloseView());
            if (this.o0 || this.o.o() == null || this.o.o().m() != 2 || !(this.o.o() instanceof nn0)) {
                return;
            }
            View view2 = this.om;
            com.thinkup.core.common.oo0.oo.o(getDetail(), ((nn0) this.o.o()).oo0m(), this.o.o().oom(), (view2 == null || view2.getParent() == null) ? false : true);
        }
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void resumeVideo() {
        this.o.ooo();
    }

    @Override // com.thinkup.nativead.unitgroup.api.CustomNativeAd, com.thinkup.core.api.BaseAd
    public void setVideoMute(boolean z) {
        this.o.m(z);
    }
}
