package com.kwai.network.feature.interstitial.kwai;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.kwai.network.a.a4;
import com.kwai.network.a.ao;
import com.kwai.network.a.b4;
import com.kwai.network.a.c4;
import com.kwai.network.a.d4;
import com.kwai.network.a.e3;
import com.kwai.network.a.e4;
import com.kwai.network.a.f;
import com.kwai.network.a.j4;
import com.kwai.network.a.k4;
import com.kwai.network.a.n4;
import com.kwai.network.a.nd;
import com.kwai.network.a.u3;
import com.kwai.network.a.v3;
import com.kwai.network.a.w3;
import com.kwai.network.a.x5;
import com.kwai.network.a.xr;
import com.kwai.network.a.y3;
import com.kwai.network.a.z3;
import com.kwai.network.a.zq;
import com.kwai.network.feature.interstitial.kwai.view.KwaiInterstitialBrowserCanvas;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import com.kwai.network.sdk.impl.R$id;
import com.kwai.network.sdk.impl.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import p067OOO0OOO0.oOoOoOoO;
import p272oOOoOO.AbstractC6527oOooooOooo;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u0003R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/kwai/network/feature/interstitial/kwai/KwaiInterstitialFragment;", "Lcom/kwai/network/feature/interstitial/kwai/mvp/AbsKwaiInterstitialView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "adFinishProcess", "Lcom/kwai/network/feature/interstitial/kwai/mvp/AbsKwaiInterstitialPresenter;", "createPresenterInstance", "()Lcom/kwai/network/feature/interstitial/kwai/mvp/AbsKwaiInterstitialPresenter;", "finishAdPage", "Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "getAdCanvasView", "()Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "Landroid/content/Context;", "getAdContext", "()Landroid/content/Context;", "getAdRootView", "()Landroid/view/View;", "onAdFirstFrameStarted", "", "onBackPressed", "()Z", "showNoDataView", "firstFrameStarted", "Z", "Lcom/kwai/network/feature/interstitial/kwai/view/KwaiInterstitialBrowserCanvas;", "interstitialBrowserCanvas", "Lcom/kwai/network/feature/interstitial/kwai/view/KwaiInterstitialBrowserCanvas;", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "interstitialEmptyView", "Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "Companion", "interstitial_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class KwaiInterstitialFragment extends y3 {

    /* renamed from: O000oŠO000o͗Š */
    public DefaultEmptyView f13219O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public KwaiInterstitialBrowserCanvas f13220O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public boolean f13221oOOoooOOoo;

    /* renamed from: com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment$oOooOęoOooOၑę */
    public static final class oOooOoOooO extends Lambda implements Function0 {
        public oOooOoOooO() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            KwaiInterstitialFragment kwaiInterstitialFragment = KwaiInterstitialFragment.this;
            kwaiInterstitialFragment.getClass();
            nd.a("KwaiInterstitialFragment", "finishAdPage");
            kwaiInterstitialFragment.m11878O00ooO00oo();
            return Unit.INSTANCE;
        }
    }

    @Keep
    public KwaiInterstitialFragment() {
    }

    /* renamed from: O00ooťO00ooӂť */
    public final void m11878O00ooO00oo() {
        j4.a.b(c().g(), "adFinishProcess");
        w3 w3Var = (w3) c();
        w3Var.getClass();
        nd.d("AllianceRewardPresenter", "onFinished");
        ao aoVar = w3Var.c;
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

    @Override // com.kwai.network.framework.adCommon.interf.AbsCommonFragment
    public boolean a() {
        zq zqVarB;
        j4 j4Var = j4.a;
        j4Var.b(c().g(), "KwaiInterstitialFragmentonBackPressed");
        if (((w3) c()).c == null || !this.f13221oOOoooOOoo) {
            m11878O00ooO00oo();
            return true;
        }
        w3 w3Var = (w3) c();
        w3Var.getClass();
        z3 z3Var = (z3) w3Var.a;
        j4Var.b(z3Var != null ? z3Var.getTrackId() : null, "executeTrigger triggerKey = 108004");
        ao aoVar = w3Var.c;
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
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_interstitial_data")) == null) {
            stringExtra = "";
        }
        k4 k4Var = (k4) x5.a(stringExtra, k4.class);
        w3 w3Var = new w3(this);
        w3Var.a = new u3(k4Var);
        return w3Var;
    }

    @Override // com.kwai.network.a.y3
    public void d() {
        nd.a("KwaiInterstitialFragment", "finishAdPage");
        m11878O00ooO00oo();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.kwai_network_fragment_interstitial_kwai_ad, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws JSONException {
        KwaiInterstitialBrowserCanvas kwaiInterstitialBrowserCanvas;
        e3 e3VarH;
        oOoOoOoO ooooooooE;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j4 j4Var = j4.a;
        j4Var.b(c().g(), "KwaiInterstitialFragmentonViewCreated");
        View viewFindViewById = view.findViewById(R$id.kwai_network_interstitial_empty);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.k…twork_interstitial_empty)");
        this.f13219O000oO000o = (DefaultEmptyView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.kwai_network_interstitial_canvas);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.k…work_interstitial_canvas)");
        this.f13220O00ooO00oo = (KwaiInterstitialBrowserCanvas) viewFindViewById2;
        DefaultEmptyView defaultEmptyView = this.f13219O000oO000o;
        if (defaultEmptyView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interstitialEmptyView");
        }
        defaultEmptyView.setOnCloseInvoke(new oOooOoOooO());
        z3 z3Var = (z3) ((w3) c()).a;
        if (!(z3Var != null ? z3Var.b() : false)) {
            c().a(p272oOOoOO.oOoOoOoO.INTERNAL_ERROR.m18116oOooOoOooO(), AbstractC6527oOooooOooo.f18199oOooOoOooO);
            return;
        }
        w3 w3Var = (w3) c();
        w3Var.getClass();
        z3 z3Var2 = (z3) w3Var.a;
        String str = null;
        j4Var.b(z3Var2 != null ? z3Var2.getTrackId() : null, "initBrowser");
        y3 y3Var = (y3) w3Var.b;
        Context context = y3Var != null ? ((KwaiInterstitialFragment) y3Var).getContext() : null;
        y3 y3Var2 = (y3) w3Var.b;
        View view2 = y3Var2 != null ? ((KwaiInterstitialFragment) y3Var2).getView() : null;
        y3 y3Var3 = (y3) w3Var.b;
        if (y3Var3 != null) {
            KwaiInterstitialBrowserCanvas kwaiInterstitialBrowserCanvas2 = ((KwaiInterstitialFragment) y3Var3).f13220O00ooO00oo;
            if (kwaiInterstitialBrowserCanvas2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interstitialBrowserCanvas");
            }
            kwaiInterstitialBrowserCanvas = kwaiInterstitialBrowserCanvas2;
        } else {
            kwaiInterstitialBrowserCanvas = null;
        }
        z3 z3Var3 = (z3) w3Var.a;
        e3 e3VarH2 = z3Var3 != null ? z3Var3.h() : null;
        z3 z3Var4 = (z3) w3Var.a;
        KNAdInfo kNAdInfoF = z3Var4 != null ? z3Var4.f() : null;
        z3 z3Var5 = (z3) w3Var.a;
        if (z3Var5 != null && z3Var5.a()) {
            w3Var.a(p272oOOoOO.oOoOoOoO.OPERATION_ERROR.m18116oOooOoOooO(), AbstractC6527oOooooOooo.f18197oOOoooOOoo);
            return;
        }
        if (context == null || view2 == null || kwaiInterstitialBrowserCanvas == null) {
            w3Var.a(p272oOOoOO.oOoOoOoO.INTERNAL_ERROR.m18116oOooOoOooO(), AbstractC6527oOooooOooo.f18200oOooooOooo);
            return;
        }
        if (e3VarH2 == null) {
            w3Var.a(p272oOOoOO.oOoOoOoO.INTERNAL_ERROR.m18116oOooOoOooO(), AbstractC6527oOooooOooo.f18198oOoOoOoO);
            return;
        }
        if (!f.a("alliance_interstitial", e3VarH2)) {
            w3Var.a(p272oOOoOO.oOoOoOoO.INTERNAL_ERROR.m18116oOooOoOooO(), AbstractC6527oOooooOooo.f18196O000oO000o);
            return;
        }
        z3 z3Var6 = (z3) w3Var.a;
        j4Var.b(z3Var6 != null ? z3Var6.getTrackId() : null, "real init browser template key = " + e3VarH2.i);
        ao aoVar = new ao(context, e3VarH2, kwaiInterstitialBrowserCanvas, new e4((z3) w3Var.a), null);
        e3 e3Var = e3VarH2;
        w3Var.c = aoVar;
        z3 z3Var7 = (z3) w3Var.a;
        String trackId = z3Var7 != null ? z3Var7.getTrackId() : null;
        z3 z3Var8 = (z3) w3Var.a;
        long jD = z3Var8 != null ? z3Var8.d() : 0L;
        z3 z3Var9 = (z3) w3Var.a;
        aoVar.a(new a4(context, trackId, jD, z3Var9 != null ? z3Var9.i() : null));
        ao aoVar2 = w3Var.c;
        if (aoVar2 != null) {
            z3 z3Var10 = (z3) w3Var.a;
            String trackId2 = z3Var10 != null ? z3Var10.getTrackId() : null;
            z3 z3Var11 = (z3) w3Var.a;
            aoVar2.a(new d4(z3Var10, kNAdInfoF, trackId2, z3Var11 != null ? z3Var11.i() : null, new v3(w3Var)));
        }
        ao aoVar3 = w3Var.c;
        if (aoVar3 != null) {
            aoVar3.a(new c4());
        }
        ao aoVar4 = w3Var.c;
        if (aoVar4 != null) {
            z3 z3Var12 = (z3) w3Var.a;
            String trackId3 = z3Var12 != null ? z3Var12.getTrackId() : null;
            z3 z3Var13 = (z3) w3Var.a;
            String str2 = (z3Var13 == null || (ooooooooE = z3Var13.e()) == null) ? null : ooooooooE.f3386oOooOoOooO;
            String str3 = e3Var.i;
            z3 z3Var14 = (z3) w3Var.a;
            aoVar4.a(new b4(trackId3, str2, str3, z3Var14 != null ? Long.valueOf(z3Var14.d()) : null, (y3) w3Var.b));
        }
        ao aoVar5 = w3Var.c;
        if (aoVar5 != null) {
            aoVar5.d();
        }
        n4 n4Var = n4.a;
        z3 z3Var15 = (z3) w3Var.a;
        String trackId4 = z3Var15 != null ? z3Var15.getTrackId() : null;
        z3 z3Var16 = (z3) w3Var.a;
        Long lValueOf = z3Var16 != null ? Long.valueOf(z3Var16.d()) : null;
        z3 z3Var17 = (z3) w3Var.a;
        if (z3Var17 != null && (e3VarH = z3Var17.h()) != null) {
            str = e3VarH.i;
        }
        n4Var.a(trackId4, lValueOf, str, true, (String) null);
    }
}
