package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p088OOoOOOoO.C1123oOooooOooo;
import p088OOoOOOoO.oOoOoOoO;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010&\u001a\u0004\u0018\u00010!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/kwai/network/feature/reward/model/KwaiRewardData;", "", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "rewardResponse", "LOOoOʹOOoO༡ʹ/oOoooĚoOoooюĚ;", "rewardConfig", "LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;", "rewardRequest", "<init>", "(Lcom/kwai/network/framework/adCommon/model/KNAdInfo;LOOoOʹOOoO༡ʹ/oOoooĚoOoooюĚ;LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;)V", "", "alreadyImpression", "Z", "getAlreadyImpression", "()Z", "setAlreadyImpression", "(Z)V", "alreadyShowed", "getAlreadyShowed", "setAlreadyShowed", "LOOoOʹOOoO༡ʹ/oOoooĚoOoooюĚ;", "getRewardConfig", "()LOOoOʹOOoO༡ʹ/oOoooĚoOoooюĚ;", "setRewardConfig", "(LOOoOʹOOoO༡ʹ/oOoooĚoOoooюĚ;)V", "LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;", "getRewardRequest", "()LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;", "setRewardRequest", "(LOOoOʹOOoO༡ʹ/oOoOŞoOoO๓Ş;)V", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "getRewardResponse", "()Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "Lcom/kuaishou/riaid/proto/nano/RiaidModel;", "riaidModel$delegate", "Lkotlin/Lazy;", "getRiaidModel", "()Lcom/kuaishou/riaid/proto/nano/RiaidModel;", "riaidModel", "", "trackId", "Ljava/lang/String;", "getTrackId", "()Ljava/lang/String;", "reward_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class i5 {
    public boolean a;
    public boolean b;

    @NotNull
    public final String c;

    @Nullable
    public final Lazy d;

    @NotNull
    public final KNAdInfo e;

    @NotNull
    public C1123oOooooOooo f;

    @NotNull
    public oOoOoOoO g;

    public static final class a extends Lambda implements Function0<e3> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public e3 invoke() {
            KNPackInfo kNPackInfo = i5.this.e.knPackInfo;
            return f.i(kNPackInfo != null ? kNPackInfo.riaidBase64Str : null);
        }
    }

    public i5(@NotNull KNAdInfo rewardResponse, @NotNull C1123oOooooOooo rewardConfig, @NotNull oOoOoOoO adRequest) {
        Intrinsics.checkNotNullParameter(rewardResponse, "rewardResponse");
        Intrinsics.checkNotNullParameter(rewardConfig, "rewardConfig");
        Intrinsics.checkNotNullParameter(adRequest, "rewardRequest");
        this.e = rewardResponse;
        this.f = rewardConfig;
        this.g = adRequest;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = (String) adRequest.f3387oOooooOooo.get(String.valueOf(adRequest.hashCode()));
        this.c = str == null ? "" : str;
        this.d = LazyKt.lazy(new a());
    }

    @Nullable
    public final e3 a() {
        return (e3) this.d.getValue();
    }
}
