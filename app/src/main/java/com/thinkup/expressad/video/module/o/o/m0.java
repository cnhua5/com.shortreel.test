package com.thinkup.expressad.video.module.o.o;

/* loaded from: classes7.dex */
public final class m0 extends mn {
    public m0(com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.videocommon.m.o oVar, com.thinkup.expressad.videocommon.n.n nVar, String str, String str2, com.thinkup.expressad.video.module.o.o oVar2, int i, boolean z) {
        super(o0Var, oVar, nVar, str, str2, oVar2, i, z);
    }

    @Override // com.thinkup.expressad.video.module.o.o.mn, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public final void o(int i, Object obj) {
        if (i == 100) {
            oo();
            o0();
            n();
            o(2);
        } else if (i == 109) {
            m(2);
        } else if (i == 122) {
            o();
        } else if (i != 129) {
            String str = "";
            if (i == 118) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                o(3, str);
            } else if (i == 119) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                o(4, str);
            }
        } else {
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.no0;
            if (o0Var != null && o0Var.moo() == 2) {
                oo();
                o0();
                n();
                o(1);
            }
        }
        super.o(i, obj);
    }
}
