package com.kwai.network.a;

import com.kwai.network.a.e0;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public final class hr extends e0.a<AllianceSwitchModel> {
    public final /* synthetic */ e8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr(e8 e8Var, Class cls) {
        super(cls);
        this.b = e8Var;
    }

    @Override // com.kwai.network.a.e0.b
    public void a(@Nullable e0.c cVar, @Nullable Exception exc, @NotNull e0.b.a httpResponse) {
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        nd.a("SwitchDataFetcher", "onFailure httpResponse:" + httpResponse);
    }

    @Override // com.kwai.network.a.e0.b
    public void a(e0.c cVar, Object obj, e0.b.a httpResponse) {
        AllianceSwitchModel allianceSwitchModel = (AllianceSwitchModel) obj;
        Intrinsics.checkNotNullParameter(httpResponse, "httpResponse");
        if (allianceSwitchModel != null) {
            this.b.a(allianceSwitchModel);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("onResponse response:");
        sb.append(String.valueOf(allianceSwitchModel != null ? allianceSwitchModel.toJson() : null));
        nd.a("SwitchDataFetcher", sb.toString());
    }
}
