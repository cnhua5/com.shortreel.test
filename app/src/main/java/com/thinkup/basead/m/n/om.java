package com.thinkup.basead.m.n;

import com.thinkup.core.common.on.ooo;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes7.dex */
final class om extends com.thinkup.core.common.res.image.m {
    private boolean m;
    private int mn;
    private String n;
    private ooo n0;
    private String o;

    public om(String str, boolean z, ooo oooVar, String str2) {
        super(str2);
        this.n0 = oooVar;
        this.o = str;
        this.m = z;
        this.n = oooVar.oom();
        this.mn = oooVar.m();
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void m() {
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void n() {
        oo.o().o(this.o0, 100);
    }

    @Override // com.thinkup.core.common.res.image.m
    public final Map<String, String> o() {
        return null;
    }

    @Override // com.thinkup.core.common.res.image.m
    public final boolean o(InputStream inputStream) {
        com.thinkup.basead.m.om.o();
        return com.thinkup.basead.m.om.o(this.o0, inputStream, 1);
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(com.thinkup.core.common.ooo.m.o0 o0Var) {
        if (this.m) {
            com.thinkup.core.common.ooo.m.m.o().o(o0Var, 5);
        } else {
            com.thinkup.core.common.ooo.m.m.o().o(o0Var, 4);
        }
    }

    @Override // com.thinkup.core.common.res.image.m
    public final void o(String str, String str2) {
        oo.o().o(this.o0, com.thinkup.basead.o0.on.o(str, str2));
    }
}
