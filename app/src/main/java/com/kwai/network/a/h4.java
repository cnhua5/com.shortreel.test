package com.kwai.network.a;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import p272oOOoOO.oOoOoOoO;

/* loaded from: classes6.dex */
public final class h4 extends Lambda implements Function1<oOoOoOoO, Unit> {
    public final /* synthetic */ i4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(i4 i4Var) {
        super(1);
        this.a = i4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(oOoOoOoO oooooooo) throws JSONException {
        oOoOoOoO it = oooooooo;
        Intrinsics.checkNotNullParameter(it, "it");
        j4.a.b(this.a.a, "reward request failed code = " + it.m18116oOooOoOooO() + " msg = " + it.m18117oOooooOooo());
        n4.a.a(this.a.a, (Long) 0L, false, false, it.m18117oOooooOooo());
        this.a.d.m2773oOooOoOooO().onAdLoadFailed(this.a.a, it);
        return Unit.INSTANCE;
    }
}
