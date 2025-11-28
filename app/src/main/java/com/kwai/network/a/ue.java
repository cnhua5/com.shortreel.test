package com.kwai.network.a;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.kwai.network.a.bh;
import com.kwai.network.a.xe;
import java.util.List;

/* loaded from: classes6.dex */
public class ue implements qe, xe.a {
    public final Path a = new Path();
    public final String b;
    public final wd c;
    public final xe<?, Path> d;
    public boolean e;

    @Nullable
    public we f;

    public ue(wd wdVar, ch chVar, zg zgVar) {
        this.b = zgVar.a();
        this.c = wdVar;
        xe<wg, Path> xeVarA = zgVar.b().a();
        this.d = xeVarA;
        chVar.a(xeVarA);
        xeVarA.a(this);
    }

    @Override // com.kwai.network.a.xe.a
    public void a() {
        this.e = false;
        this.c.invalidateSelf();
    }

    @Override // com.kwai.network.a.qe
    public Path b() {
        if (this.e) {
            return this.a;
        }
        this.a.reset();
        this.a.set(this.d.f());
        this.a.setFillType(Path.FillType.EVEN_ODD);
        ei.a(this.a, this.f);
        this.e = true;
        return this.a;
    }

    @Override // com.kwai.network.a.he
    public String getName() {
        return this.b;
    }

    @Override // com.kwai.network.a.he
    public void a(List<he> list, List<he> list2) {
        for (int i = 0; i < list.size(); i++) {
            he heVar = list.get(i);
            if (heVar instanceof we) {
                we weVar = (we) heVar;
                if (weVar.c == bh.a.Simultaneously) {
                    this.f = weVar;
                    weVar.b.add(this);
                }
            }
        }
    }
}
