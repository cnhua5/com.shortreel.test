package com.facebook.imagepipeline.memory;

import android.annotation.TargetApi;
import p215o0o0Oo0o0O.oOoOoOoO;
import p278oOoOOoOoOO.C6536oOooOoOooO;
import p278oOoOOoOoOO.O0Oo0O0Oo0;

@oOoOoOoO
@TargetApi(27)
/* loaded from: classes4.dex */
public class AshmemMemoryChunkPool extends oOooOoOooO {
    @oOoOoOoO
    public AshmemMemoryChunkPool(p224o0oOOo0oOO.oOoOoOoO oooooooo, O0Oo0O0Oo0 o0Oo0O0Oo0, PoolStatsTracker poolStatsTracker) {
        super(oooooooo, o0Oo0O0Oo0, poolStatsTracker);
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C6536oOooOoOooO mo7627oOooOoOooO(int i) {
        return new C6536oOooOoOooO(i);
    }
}
