package com.thinkup.basead.m.m;

import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class om {
    oom m;
    String n;
    ooo o;
    com.thinkup.basead.o0.o o0;
    private List<Boolean> oo = new ArrayList();

    public om(ooo oooVar, oom oomVar, String str, com.thinkup.basead.o0.o oVar) {
        this.o = oooVar;
        this.m = oomVar;
        this.n = str;
        this.o0 = oVar;
    }

    private void m() {
        String scheme;
        if (TextUtils.isEmpty(this.n)) {
            scheme = "";
        } else {
            try {
                scheme = Uri.parse(this.n).getScheme();
            } catch (Throwable unused) {
            }
        }
        String str = scheme;
        com.thinkup.basead.o0.o oVar = this.o0;
        com.thinkup.core.common.oo0.oo.o(this.o, this.m, this.n, str, this.oo, oVar != null ? oVar.nm : -1, com.thinkup.basead.n.o().on());
    }

    public final void o() {
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.m.m.om.1
            @Override // java.lang.Runnable
            public final void run() {
                om.this.oo.add(Boolean.valueOf(com.thinkup.basead.n.o().o0()));
                if (om.this.oo.size() < 5) {
                    om.this.o();
                } else {
                    om.m(om.this);
                }
            }
        }, 1000L);
    }

    public static /* synthetic */ void m(om omVar) {
        String scheme;
        if (!TextUtils.isEmpty(omVar.n)) {
            try {
                scheme = Uri.parse(omVar.n).getScheme();
            } catch (Throwable unused) {
            }
        } else {
            scheme = "";
        }
        String str = scheme;
        com.thinkup.basead.o0.o oVar = omVar.o0;
        com.thinkup.core.common.oo0.oo.o(omVar.o, omVar.m, omVar.n, str, omVar.oo, oVar != null ? oVar.nm : -1, com.thinkup.basead.n.o().on());
    }
}
