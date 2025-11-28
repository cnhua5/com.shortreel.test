package com.thinkup.basead.m.n;

import android.text.TextUtils;
import com.thinkup.basead.o0.mm;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.res.m.o;

/* loaded from: classes7.dex */
public class on {
    long m;
    private int m0;
    private oon mm;
    private oom mn;
    private ooo mo;
    String n;
    private com.thinkup.core.common.res.m.o n0;
    o.C0555o o0;
    private String om;
    private String on;
    private String oo;
    final String o = on.class.getSimpleName();
    private long no = 0;

    public on(String str, final ooo oooVar, oon oonVar, final oom oomVar) {
        this.n = "";
        this.oo = oooVar.onn();
        this.mo = oooVar;
        this.mm = oonVar;
        this.mn = oomVar;
        this.om = str;
        this.on = oooVar.oom();
        this.m0 = oooVar.m();
        if (oooVar instanceof nn0) {
            this.n = ((nn0) oooVar).oo0m();
        }
        this.n0 = com.thinkup.core.common.res.m.n.o().o(this.oo);
        this.m = 0L;
        if (TextUtils.equals(String.valueOf(oonVar.onm()), "4") && oonVar.ooom() != 1 && oonVar.noo() > 0) {
            this.m = oonVar.om0();
        }
        this.n0.o(new com.thinkup.core.common.res.m.m(this.mm.noo(), this.mm.non(), this.m));
        this.n0.o(new o.m() { // from class: com.thinkup.basead.m.n.on.1
            @Override // com.thinkup.core.common.res.m.o.m
            public final boolean o(int i, long j, long j2) {
                if (i < on.this.mm.noo()) {
                    return false;
                }
                if (on.this.o0 != null) {
                    com.thinkup.core.common.oo0.oo.o(oooVar, oomVar, true, "", j2, j, System.currentTimeMillis() - on.this.no, on.this.o0.m(), on.this.o0.n(), on.this.o0.o0());
                } else {
                    com.thinkup.core.common.oo0.oo.o(oooVar, oomVar, j2, j, System.currentTimeMillis() - on.this.no);
                }
                oo.o().o(on.this.oo, i);
                return true;
            }

            @Override // com.thinkup.core.common.res.m.o.m
            public final void o(String str2, String str3) {
                com.thinkup.core.common.oo0.oo.o(oooVar, oomVar, str3);
            }

            @Override // com.thinkup.core.common.res.m.o.m
            public final void o(o.C0555o c0555o) {
                if (c0555o != null) {
                    on onVar = on.this;
                    onVar.o0 = c0555o;
                    long j = onVar.m;
                    if (j <= 0 || j != c0555o.o()) {
                        return;
                    }
                    String unused = on.this.on;
                    String unused2 = on.this.oo;
                    c0555o.m();
                    c0555o.o0();
                    on.this.mm.mmo(on.this.o0.o0());
                }
            }
        });
        this.n0.mn = new o.n() { // from class: com.thinkup.basead.m.n.on.2
            @Override // com.thinkup.core.common.res.m.o.n
            public final void o() {
                com.thinkup.basead.m.m.o(30, oooVar, new mm("", ""));
            }

            @Override // com.thinkup.core.common.res.m.o.n
            public final void o(String str2, String str3) {
                oo.o().o(on.this.oo, com.thinkup.basead.o0.on.o(str2, str3));
            }
        };
    }

    public final void o() {
        this.no = System.currentTimeMillis();
        this.n0.oo();
    }
}
