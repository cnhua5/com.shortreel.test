package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.xk;

/* loaded from: classes6.dex */
public class uk implements xk.c {

    @Nullable
    public final xk.c a;

    @NonNull
    public final nl b;

    @Nullable
    public final in c;

    public uk(@Nullable in inVar, @NonNull nl nlVar, @Nullable xk.c cVar) {
        this.b = nlVar;
        this.c = inVar;
        this.a = cVar;
    }

    @Override // com.kwai.network.a.xk.c
    public void a(boolean z) {
        if (this.a != null) {
            aa.c(this.c, "key = " + this.b.a + " invalid onPressStart");
            this.a.a(z);
        }
    }

    @Override // com.kwai.network.a.xk.c
    public void b(boolean z) {
        if (this.a != null) {
            aa.c(this.c, "key = " + this.b.a + " invalid onPressEnd");
            this.a.b(z);
        }
    }
}
