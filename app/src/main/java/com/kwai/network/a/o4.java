package com.kwai.network.a;

import android.app.Activity;
import com.kwai.network.feature.reward.kwai.KwaiRewardFragment;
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
import p088OOoOOOoO.oOooOoOooO;
import p287oOoooOoo.oOOoooOOoo;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006 "}, d2 = {"Lcom/kwai/network/feature/reward/ad/AllianceRewardAd;", "LOOoOʹOOoO༡ʹ/oOooOęoOooOၑę;", "Lcom/kwai/network/feature/reward/model/KwaiRewardData;", "rewardData", "<init>", "(Lcom/kwai/network/feature/reward/model/KwaiRewardData;)V", "", "isReady", "()Z", "", "getPrice", "()Ljava/lang/String;", "getLlsid", "getTrackId", "LoOooˇoOooхˇ/oOOooşoOOooವş;", "getBidController", "()LoOooˇoOooхˇ/oOOooşoOOooವş;", "Landroid/app/Activity;", "activity", "", "show", "(Landroid/app/Activity;)V", "alreadyShowed", "Z", "Lcom/kwai/network/feature/reward/bid/RewardBidController;", "rewardBidController$delegate", "Lkotlin/Lazy;", "getRewardBidController", "()Lcom/kwai/network/feature/reward/bid/RewardBidController;", "rewardBidController", "Lcom/kwai/network/feature/reward/model/KwaiRewardData;", "Companion", "reward_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class o4 implements oOooOoOooO {
    public boolean a;
    public final Lazy b;
    public final i5 c;

    public static final class a extends Lambda implements Function0<p4> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public p4 invoke() {
            return new p4(o4.this.c);
        }
    }

    public o4(@NotNull i5 rewardData) {
        Intrinsics.checkNotNullParameter(rewardData, "rewardData");
        this.c = rewardData;
        this.b = LazyKt.lazy(new a());
    }

    @Override // p150Ooo0Ooo0.InterfaceC1385oOooooOooo
    @NotNull
    public oOOoooOOoo getBidController() {
        return (p4) this.b.getValue();
    }

    @Nullable
    public String getLlsid() {
        i5 i5Var = this.c;
        if (i5Var.b) {
            return i5Var.e.llsid;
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
            return f.a("alliance_reward", this.c.a());
        }
        h5.a.a(this.c.c, "already show reward ad");
        return false;
    }

    @Override // p150Ooo0Ooo0.InterfaceC1385oOooooOooo
    public void show(@NotNull Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.a) {
            this.c.a = true;
        }
        this.a = true;
        String str = this.c.c;
        h5.a.b(str, "showRewardAd");
        long j = this.c.e.creativeId;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("track_id", str);
        }
        jSONObject.put("creative_id", j);
        if (activity != null) {
            jSONObject.put("activity_orientation", f.a(activity));
            jSONObject.put("display_rotation", f.b(activity));
        }
        ((ja) ia.b).a("alliance_page_show_start", jSONObject);
        x5.a(this.c);
        AllianceEmptyShellActivity.d.m11885oOooOoOooO(activity, KwaiRewardFragment.class, MapsKt.mapOf(TuplesKt.to("key_reward_data", String.valueOf(this.c.hashCode()))));
    }
}
