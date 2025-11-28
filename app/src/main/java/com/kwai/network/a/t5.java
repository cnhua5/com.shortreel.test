package com.kwai.network.a;

import com.kwai.network.a.pj;
import com.kwai.network.feature.reward.model.UserAdDataCenter;

/* loaded from: classes6.dex */
public final class t5 implements pj.c {
    public static final t5 a = new t5();

    @Override // com.kwai.network.a.pj.c
    public final Object get(Object obj) {
        if (obj != null) {
            return ((UserAdDataCenter.ClickInfo) obj).getExtInfo();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.kwai.network.feature.reward.model.UserAdDataCenter.ClickInfo");
    }
}
