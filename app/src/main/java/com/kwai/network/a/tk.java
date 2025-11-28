package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.xk;

/* loaded from: classes6.dex */
public class tk implements xk.b {

    @NonNull
    public final kl a;

    @NonNull
    public final nl b;

    @Nullable
    public final ln c;

    @Nullable
    public final in d;

    public tk(@NonNull kl klVar, @NonNull nl nlVar, @Nullable in inVar, @Nullable ln lnVar) {
        this.a = klVar;
        this.b = nlVar;
        this.d = inVar;
        this.c = lnVar;
    }

    public void a() {
        if (this.a.a == null || this.c == null) {
            return;
        }
        aa.c(this.d, "key =  " + this.b.a + " invalid action =  onClick");
        this.c.a(0, this.b, this.a.a);
    }
}
