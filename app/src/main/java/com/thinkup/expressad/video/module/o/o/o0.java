package com.thinkup.expressad.video.module.o.o;

/* loaded from: classes7.dex */
public class o0 extends mn {
    public o0(com.thinkup.expressad.foundation.o0.o0 o0Var, com.thinkup.expressad.videocommon.m.o oVar, com.thinkup.expressad.videocommon.n.n nVar, String str, String str2, com.thinkup.expressad.video.module.o.o oVar2, int i, boolean z) {
        super(o0Var, oVar, nVar, str, str2, oVar2, i, z);
    }

    @Override // com.thinkup.expressad.video.module.o.o.mn, com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
    public void o(int i, Object obj) {
        super.o(i, obj);
        if (this.n0n) {
            try {
                com.thinkup.expressad.foundation.o0.o0 o0Var = this.no0;
                if (o0Var != null && o0Var.mn() == 5) {
                    o(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i == 122) {
                o();
            }
            switch (i) {
                case 109:
                    m(2);
                    o(2);
                    break;
                case 110:
                    m(1);
                    o(1);
                    break;
                case 111:
                    o(1);
                    break;
            }
        }
    }
}
