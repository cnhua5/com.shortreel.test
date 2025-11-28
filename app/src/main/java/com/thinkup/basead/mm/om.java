package com.thinkup.basead.mm;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class om {
    private static volatile om o;
    private n m;

    private om() {
    }

    public static om o() {
        if (o == null) {
            synchronized (om.class) {
                try {
                    if (o == null) {
                        o = new om();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public final boolean m() {
        n nVar = this.m;
        if (nVar != null) {
            return nVar.o();
        }
        return false;
    }

    public final String n() {
        return m() ? this.m.m() : "";
    }

    private static boolean m(ooo oooVar, oom oomVar) {
        return !com.thinkup.basead.m.oo.o(oooVar, oomVar) && oooVar.nm();
    }

    public final void o(n nVar) {
        this.m = nVar;
    }

    public final String o(String str, ooo oooVar, oom oomVar) {
        return (m() && m(oooVar, oomVar)) ? this.m.o(str, oooVar) : str;
    }

    public final boolean o(ooo oooVar, oom oomVar) {
        return m() && !TextUtils.isEmpty(oooVar.o0mm()) && m(oooVar, oomVar);
    }

    public final m o(Context context, boolean z, ooo oooVar, oom oomVar) {
        if (m()) {
            return this.m.o(context, z, oooVar, oomVar);
        }
        return null;
    }

    public final m o(Context context, WebView webView, ooo oooVar, oom oomVar) {
        if (m()) {
            return this.m.o(context, webView, oooVar, oomVar);
        }
        return null;
    }
}
