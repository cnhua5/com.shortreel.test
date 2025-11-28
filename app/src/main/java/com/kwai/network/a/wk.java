package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.xk;

/* loaded from: classes6.dex */
public class wk implements xk.d {

    @NonNull
    public final ul a;

    @NonNull
    public final nl b;

    @Nullable
    public final ln c;

    @Nullable
    public final in d;

    public wk(@NonNull ul ulVar, @NonNull nl nlVar, @Nullable in inVar, @Nullable ln lnVar) {
        this.a = ulVar;
        this.b = nlVar;
        this.d = inVar;
        this.c = lnVar;
    }

    @Override // com.kwai.network.a.xk.d
    public void a() {
        ul ulVar = this.a;
        if (ulVar.b == null || ulVar.a != 3 || this.c == null) {
            return;
        }
        aa.c(this.d, "key =  " + this.b.a + " invalid action =  onUpSlide");
        this.c.a(13, this.b, this.a.b);
    }

    @Override // com.kwai.network.a.xk.d
    public void b() {
        ul ulVar = this.a;
        if (ulVar.b == null || ulVar.a != 2 || this.c == null) {
            return;
        }
        aa.c(this.d, "key =  " + this.b.a + " invalid action =  onLeftSlide");
        this.c.a(12, this.b, this.a.b);
    }

    @Override // com.kwai.network.a.xk.d
    public void c() {
        ul ulVar = this.a;
        if (ulVar.b == null || ulVar.a != 4 || this.c == null) {
            return;
        }
        aa.c(this.d, "key =  " + this.b.a + " invalid action =  onDownSlide");
        this.c.a(15, this.b, this.a.b);
    }

    @Override // com.kwai.network.a.xk.d
    public void d() {
        ul ulVar = this.a;
        if (ulVar.b == null || ulVar.a != 1 || this.c == null) {
            return;
        }
        aa.c(this.d, "key =  " + this.b.a + " invalid action =  onRightSlide");
        this.c.a(14, this.b, this.a.b);
    }
}
