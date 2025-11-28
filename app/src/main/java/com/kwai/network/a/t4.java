package com.kwai.network.a;

import android.os.SystemClock;
import com.kwai.network.feature.reward.kwai.KwaiRewardFragment;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p275oOo0oOo0.oOooOoOooO;

/* loaded from: classes6.dex */
public final class t4 extends u4 {
    public ao c;
    public long d;
    public long e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(@NotNull KwaiRewardFragment view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.kwai.network.a.wr, com.kwai.network.a.xr
    public void a() {
        this.d = SystemClock.elapsedRealtime();
    }

    @Override // com.kwai.network.a.wr, com.kwai.network.a.xr
    public void c() {
        h5.a.b(g(), "onPause");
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
        h5.a.b(g(), "onResume");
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
        oOooOoOooO ooooooooooG;
        h5.a.b(g(), "onDestroy");
        ao aoVar = this.c;
        if (aoVar != null) {
            aoVar.a();
        }
        w4 w4Var = (w4) this.a;
        if (w4Var != null && (ooooooooooG = w4Var.g()) != null) {
            ooooooooooG.onAdClose();
        }
        super.f();
    }

    @Override // com.kwai.network.a.u4
    @Nullable
    public String g() {
        w4 w4Var = (w4) this.a;
        if (w4Var != null) {
            return w4Var.getTrackId();
        }
        return null;
    }

    @Override // com.kwai.network.a.u4
    public void a(int i, @NotNull String message) {
        oOooOoOooO ooooooooooG;
        Intrinsics.checkNotNullParameter(message, "message");
        v4 v4Var = (v4) this.b;
        if (v4Var != null) {
            DefaultEmptyView defaultEmptyView = ((KwaiRewardFragment) v4Var).f13222O000oO000o;
            if (defaultEmptyView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardEmptyView");
            }
            defaultEmptyView.setVisibility(0);
        }
        h5 h5Var = h5.a;
        w4 w4Var = (w4) this.a;
        h5Var.a(w4Var != null ? w4Var.getTrackId() : null, message);
        w4 w4Var2 = (w4) this.a;
        Long lValueOf = w4Var2 != null ? Long.valueOf(w4Var2.d()) : null;
        w4 w4Var3 = (w4) this.a;
        String trackId = w4Var3 != null ? w4Var3.getTrackId() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 0);
        if (message != null) {
            jSONObject.put("msg", message);
        }
        if (trackId != null) {
            jSONObject.put("track_id", trackId);
        }
        if (lValueOf != null) {
            jSONObject.put("creative_id", lValueOf.longValue());
        }
        ((ja) ia.b).a("alliance_page_show_finish", jSONObject);
        w4 w4Var4 = (w4) this.a;
        if (w4Var4 == null || (ooooooooooG = w4Var4.g()) == null) {
            return;
        }
        ooooooooooG.onAdShowFailed(f6.a(i, message));
    }
}
