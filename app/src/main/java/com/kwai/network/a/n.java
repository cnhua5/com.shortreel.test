package com.kwai.network.a;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes6.dex */
public final class n extends Lambda implements Function0<Unit> {
    public final /* synthetic */ o a;
    public final /* synthetic */ sw b;
    public final /* synthetic */ p c;
    public final /* synthetic */ Iterator d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, sw swVar, p pVar, Iterator it) {
        super(0);
        this.a = oVar;
        this.b = swVar;
        this.c = pVar;
        this.d = it;
    }

    @Override // kotlin.jvm.functions.Function0
    public Unit invoke() {
        this.a.a(this.b, this.c, this.d);
        return Unit.INSTANCE;
    }
}
