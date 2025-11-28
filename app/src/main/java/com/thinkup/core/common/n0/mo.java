package com.thinkup.core.common.n0;

import android.content.Context;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.oo0m;
import java.util.Map;

/* loaded from: classes7.dex */
public final class mo extends o {
    public static final int n = 1;
    int m;
    String o;
    boolean o0;
    private oo0m oo;

    private mo(String str) {
        this.m = 0;
        this.o0 = false;
        this.o = str;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m() {
        return this.o;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String m0() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final String mm() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, Object> mn() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Context mo() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Map<String, String> n() {
        return null;
    }

    @Override // com.thinkup.core.common.n0.o
    public final int o() {
        return 2;
    }

    @Override // com.thinkup.core.common.n0.o
    public final byte[] o0() {
        return new byte[0];
    }

    @Override // com.thinkup.core.common.n0.o
    public final String on() {
        return "";
    }

    @Override // com.thinkup.core.common.n0.o
    public final void m(AdError adError) {
        oo0m oo0mVar;
        if (1 != this.m || (oo0mVar = this.oo) == null) {
            return;
        }
        int iMn = oo0mVar.mn();
        com.thinkup.core.common.on.n0 n0VarOmo = this.oo.omo();
        o0mm o0mmVarOmm = this.oo.omm();
        if (iMn == 50 && com.thinkup.core.common.ooo.o0.o().o(n0VarOmo, o0mmVarOmm) && !this.o0) {
            this.o0 = true;
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.n0.mo.1
                @Override // java.lang.Runnable
                public final void run() {
                    mo moVar = mo.this;
                    moVar.o(0, moVar.o0m);
                }
            }, 3000L);
        } else {
            this.oo.o(adError.getPlatformCode());
            this.oo.m(adError.getPlatformMSG());
            com.thinkup.core.common.ooo.o0.o().o(n0VarOmo, o0mmVarOmm, com.thinkup.core.common.ooo.o0.n, "1");
            com.thinkup.core.m.o0.n.o(this.oo);
        }
    }

    @Override // com.thinkup.core.common.n0.o
    public final void o(AdError adError) {
    }

    public static mo o(String str) {
        return new mo(str);
    }

    public static mo o(String str, oo0m oo0mVar) {
        return new mo(str, oo0mVar);
    }

    private mo(String str, oo0m oo0mVar) {
        this(str);
        this.m = 1;
        this.oo = oo0mVar;
    }

    @Override // com.thinkup.core.common.n0.o
    public final Object o(Object obj) {
        oo0m oo0mVar;
        if (1 != this.m || (oo0mVar = this.oo) == null) {
            return null;
        }
        oo0mVar.o("200");
        com.thinkup.core.common.ooo.o0.o().o(this.oo.omo(), this.oo.omm(), com.thinkup.core.common.ooo.o0.n, "0");
        com.thinkup.core.m.o0.n.o(this.oo);
        return null;
    }
}
