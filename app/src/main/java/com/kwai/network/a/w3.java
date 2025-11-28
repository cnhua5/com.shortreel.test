package com.kwai.network.a;

import android.os.SystemClock;
import com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077OOOoOOOo.oOooOoOooO;

/* loaded from: classes6.dex */
public final class w3 extends x3 {
    public ao c;
    public long d;
    public long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(@NotNull KwaiInterstitialFragment view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.kwai.network.a.wr, com.kwai.network.a.xr
    public void a() {
        this.d = SystemClock.elapsedRealtime();
    }

    @Override // com.kwai.network.a.wr, com.kwai.network.a.xr
    public void c() {
        ao aoVar = this.c;
        if (aoVar != null) {
            aoVar.c();
        }
        if (this.d > 0) {
            this.e += SystemClock.elapsedRealtime() - this.d;
            this.d = 0L;
        }
    }

    @Override // com.kwai.network.a.wr, com.kwai.network.a.xr
    public void d() {
        ao aoVar = this.c;
        if (aoVar != null) {
            aoVar.b();
        }
        if (this.d <= 0) {
            this.d = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.kwai.network.a.wr, com.kwai.network.a.xr
    public void f() {
        oOooOoOooO ooooooooooI;
        ao aoVar = this.c;
        if (aoVar != null) {
            aoVar.a();
        }
        z3 z3Var = (z3) this.a;
        if (z3Var != null && (ooooooooooI = z3Var.i()) != null) {
            ooooooooooI.onAdClose();
        }
        super.f();
    }

    @Override // com.kwai.network.a.x3
    @Nullable
    public String g() {
        z3 z3Var = (z3) this.a;
        if (z3Var != null) {
            return z3Var.getTrackId();
        }
        return null;
    }

    @Override // com.kwai.network.a.x3
    public void a(int i, @Nullable String str) {
        oOooOoOooO ooooooooooI;
        e3 e3VarH;
        j4 j4Var = j4.a;
        z3 z3Var = (z3) this.a;
        String str2 = null;
        j4Var.a(z3Var != null ? z3Var.getTrackId() : null, str);
        y3 y3Var = (y3) this.b;
        if (y3Var != null) {
            KwaiInterstitialFragment kwaiInterstitialFragment = (KwaiInterstitialFragment) y3Var;
            j4Var.b(kwaiInterstitialFragment.c().g(), "showNoDataView");
            DefaultEmptyView defaultEmptyView = kwaiInterstitialFragment.f13219O000oO000o;
            if (defaultEmptyView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interstitialEmptyView");
            }
            defaultEmptyView.setVisibility(0);
        }
        n4 n4Var = n4.a;
        z3 z3Var2 = (z3) this.a;
        String trackId = z3Var2 != null ? z3Var2.getTrackId() : null;
        z3 z3Var3 = (z3) this.a;
        Long lValueOf = z3Var3 != null ? Long.valueOf(z3Var3.d()) : null;
        z3 z3Var4 = (z3) this.a;
        if (z3Var4 != null && (e3VarH = z3Var4.h()) != null) {
            str2 = e3VarH.i;
        }
        n4Var.a(trackId, lValueOf, str2, false, str);
        z3 z3Var5 = (z3) this.a;
        if (z3Var5 == null || (ooooooooooI = z3Var5.i()) == null) {
            return;
        }
        ooooooooooI.onAdShowFailed(f6.a(i, str));
    }
}
