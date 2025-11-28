package com.thinkup.basead.mn;

import android.content.Context;
import android.webkit.WebView;
import com.iab.omid.library.toponad.Omid;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class n implements com.thinkup.basead.mm.n {
    private final String m = n.class.getSimpleName();
    boolean o = false;

    @Override // com.thinkup.basead.mm.n
    public final String m() {
        try {
            return Omid.getVersion();
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.thinkup.basead.mm.n
    public final com.thinkup.basead.mm.m o(Context context, boolean z, ooo oooVar, oom oomVar) {
        if (o()) {
            return oo.o(context, z, oooVar, oomVar);
        }
        return null;
    }

    @Override // com.thinkup.basead.mm.n
    public final com.thinkup.basead.mm.m o(Context context, WebView webView, ooo oooVar, oom oomVar) {
        if (o()) {
            return oo.o(context, webView, oooVar, oomVar);
        }
        return null;
    }

    @Override // com.thinkup.basead.mm.n
    public final String o(String str, ooo oooVar) {
        return !o() ? str : oo.o(str, oooVar);
    }

    @Override // com.thinkup.basead.mm.n
    public final boolean o() {
        if (this.o) {
            return true;
        }
        try {
            Omid.getVersion();
            this.o = true;
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }
}
