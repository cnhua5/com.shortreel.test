package com.thinkup.basead.exoplayer.mm;

import android.content.Context;
import com.thinkup.basead.exoplayer.mm.m0;

/* loaded from: classes7.dex */
public final class nn implements m0.o {
    private final omn<? super m0> m;
    private final m0.o n;
    private final Context o;

    public nn(Context context, String str) {
        this(context, str, (omn<? super m0>) null);
    }

    private nm m() {
        return new nm(this.o, this.m, this.n.o());
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0.o
    public final /* synthetic */ m0 o() {
        return new nm(this.o, this.m, this.n.o());
    }

    private nn(Context context, String str, omn<? super m0> omnVar) {
        this(context, omnVar, new o0o(str, omnVar));
    }

    private nn(Context context, omn<? super m0> omnVar, m0.o oVar) {
        this.o = context.getApplicationContext();
        this.m = omnVar;
        this.n = oVar;
    }
}
