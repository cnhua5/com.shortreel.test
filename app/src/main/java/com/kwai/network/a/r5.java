package com.kwai.network.a;

import com.kwai.network.a.pj;
import com.kwai.network.feature.reward.model.UserAdDataCenter;

/* loaded from: classes6.dex */
public final class r5 implements pj.c {
    public static final r5 a = new r5();

    @Override // com.kwai.network.a.pj.c
    public final Object get(Object obj) {
        if (obj != null) {
            return Float.valueOf(((UserAdDataCenter.ClickInfo) obj).getPressure());
        }
        throw new NullPointerException("null cannot be cast to non-null type com.kwai.network.feature.reward.model.UserAdDataCenter.ClickInfo");
    }
}
