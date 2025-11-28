package com.kwai.network.a;

import android.app.Activity;
import com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment;
import com.kwai.network.framework.adCommon.activity.AllianceEmptyShellActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p067OOO0OOO0.oOooOoOooO;
import p287oOoooOoo.oOOoooOOoo;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/kwai/network/feature/interstitial/ad/AllianceInterstitialAd;", "LOOO0ʴOOO0३ʴ/oOooOęoOooOၑę;", "Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;", "interstitialData", "<init>", "(Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;)V", "", "isReady", "()Z", "", "getLlsid", "()Ljava/lang/String;", "getTrackId", "getPrice", "LoOooˇoOooхˇ/oOOooşoOOooವş;", "getBidController", "()LoOooˇoOooхˇ/oOOooşoOOooವş;", "Landroid/app/Activity;", "activity", "", "show", "(Landroid/app/Activity;)V", "alreadyShowed", "Z", "Lcom/kwai/network/feature/interstitial/bid/InterstitialBidController;", "bidController$delegate", "Lkotlin/Lazy;", "()Lcom/kwai/network/feature/interstitial/bid/InterstitialBidController;", "bidController", "Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;", "Companion", "interstitial_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class s3 implements oOooOoOooO {
    public boolean a;
    public final Lazy b;
    public final k4 c;

    public static final class a extends Lambda implements Function0<t3> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public t3 invoke() {
            return new t3(s3.this.c);
        }
    }

    public s3(@NotNull k4 interstitialData) {
        Intrinsics.checkNotNullParameter(interstitialData, "interstitialData");
        this.c = interstitialData;
        this.b = LazyKt.lazy(new a());
    }

    @Override // p150Ooo0Ooo0.InterfaceC1385oOooooOooo
    @NotNull
    public oOOoooOOoo getBidController() {
        return (t3) this.b.getValue();
    }

    @Nullable
    public String getLlsid() {
        k4 k4Var = this.c;
        if (k4Var.b) {
            return k4Var.e.llsid;
        }
        return null;
    }

    @Override // p150Ooo0Ooo0.InterfaceC1385oOooooOooo
    @NotNull
    public String getPrice() {
        String str = this.c.e.price;
        return str != null ? str : "";
    }

    @NotNull
    public String getTrackId() {
        return this.c.c;
    }

    @Override // p150Ooo0Ooo0.InterfaceC1385oOooooOooo
    public boolean isReady() {
        if (!this.a) {
            return f.a("alliance_interstitial", this.c.a());
        }
        j4.a.a(this.c.c, "already show interstitial ad");
        return false;
    }

    @Override // p150Ooo0Ooo0.InterfaceC1385oOooooOooo
    public void show(@NotNull Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.a) {
            this.c.a = true;
        }
        this.a = true;
        j4.a.b(this.c.c, "show");
        k4 k4Var = this.c;
        String str = k4Var.c;
        Long lValueOf = Long.valueOf(k4Var.e.creativeId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("track_id", str);
        jSONObject.put("creative_id", lValueOf);
        jSONObject.put("activity_orientation", f.a(activity));
        jSONObject.put("display_rotation", f.b(activity));
        ((ja) ia.c).a("alliance_page_show_start", jSONObject);
        x5.a(this.c);
        AllianceEmptyShellActivity.d.m11885oOooOoOooO(activity, KwaiInterstitialFragment.class, MapsKt.mapOf(TuplesKt.to("key_interstitial_data", String.valueOf(this.c.hashCode()))));
    }
}
