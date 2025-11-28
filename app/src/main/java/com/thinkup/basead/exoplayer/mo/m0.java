package com.thinkup.basead.exoplayer.mo;

import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.m00;
import com.thinkup.basead.exoplayer.omm;

/* loaded from: classes7.dex */
public abstract class m0 {

    @Nullable
    private o o;

    public interface o {
        void n();
    }

    public final void m() {
        o oVar = this.o;
        if (oVar != null) {
            oVar.n();
        }
    }

    public abstract mo o(omm[] ommVarArr, m00 m00Var);

    public final void o(o oVar) {
        this.o = oVar;
    }

    public abstract void o(Object obj);
}
