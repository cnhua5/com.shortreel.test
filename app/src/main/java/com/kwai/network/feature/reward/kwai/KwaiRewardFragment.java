package com.kwai.network.feature.reward.kwai;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.kwai.network.a.ao;
import com.kwai.network.a.h5;
import com.kwai.network.a.i5;
import com.kwai.network.a.r4;
import com.kwai.network.a.t4;
import com.kwai.network.a.v4;
import com.kwai.network.a.x5;
import com.kwai.network.a.xr;
import com.kwai.network.a.zq;
import com.kwai.network.feature.reward.kwai.view.AdGestureLayout;
import com.kwai.network.feature.reward.kwai.view.KwaiRewardBrowserCanvas;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import com.kwai.network.sdk.impl.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001/B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u0003R\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/kwai/network/feature/reward/kwai/KwaiRewardFragment;", "Lcom/kwai/network/feature/reward/kwai/mvp/AbsKwaiRewardView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kwai/network/feature/reward/kwai/mvp/AbsKwaiRewardPresenter;", "createPresenterInstance", "()Lcom/kwai/network/feature/reward/kwai/mvp/AbsKwaiRewardPresenter;", "Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "getRewardCanvasView", "()Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "Landroid/content/Context;", "getRewardContext", "()Landroid/content/Context;", "getRewardRootView", "()Landroid/view/View;", "initGesture", "", "onBackPressed", "()Z", "onFirstFrameStarted", "rewardFinish", "rewardFinishProcess", "showRewardNodeData", "firstFrameStarted", "Z", "Lcom/kwai/network/feature/reward/kwai/view/AdGestureLayout;", "mGestureLayout", "Lcom/kwai/network/feature/reward/kwai/view/AdGestureLayout;", "Lcom/kwai/network/feature/reward/kwai/view/KwaiRewardBrowserCanvas;", "rewardBrowserCanvas", "Lcom/kwai/network/feature/reward/kwai/view/KwaiRewardBrowserCanvas;", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "rewardEmptyView", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "Companion", "reward_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class KwaiRewardFragment extends v4 {

    /* renamed from: O000oŠO000o͗Š */
    public DefaultEmptyView f13222O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public KwaiRewardBrowserCanvas f13223O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public AdGestureLayout f13224O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public boolean f13225oOOoooOOoo;

    /* renamed from: com.kwai.network.feature.reward.kwai.KwaiRewardFragment$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends Lambda implements Function0 {
        public oOooOoOooO() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            KwaiRewardFragment.this.d();
            return Unit.INSTANCE;
        }
    }

    @Keep
    public KwaiRewardFragment() {
    }

    @Override // com.kwai.network.framework.adCommon.interf.AbsCommonFragment
    public boolean a() {
        zq zqVarB;
        h5.a.b(c().g(), "onBackPressed firstFrameStarted = " + this.f13225oOOoooOOoo);
        if (((t4) c()).c == null || !this.f13225oOOoooOOoo) {
            d();
            return true;
        }
        ao aoVar = ((t4) c()).c;
        if (aoVar == null || (zqVarB = aoVar.a.e.b(108004)) == null) {
            return true;
        }
        zqVarB.a();
        return true;
    }

    @Override // com.kwai.network.a.vr
    public xr b() {
        String stringExtra;
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_reward_data")) == null) {
            stringExtra = "";
        }
        i5 i5Var = (i5) x5.a(stringExtra, i5.class);
        t4 t4Var = new t4(this);
        t4Var.a = new r4(i5Var);
        return t4Var;
    }

    public final void d() {
        h5.a.b(c().g(), "rewardFinishProcess");
        ao aoVar = ((t4) c()).c;
        if (aoVar != null) {
            aoVar.e();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.overridePendingTransition(0, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.kwai_network_fragment_reward_kwai_ad, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0217  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r19, android.os.Bundle r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.feature.reward.kwai.KwaiRewardFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
