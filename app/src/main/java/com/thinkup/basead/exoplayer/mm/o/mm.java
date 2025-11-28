package com.thinkup.basead.exoplayer.mm.o;

import android.net.Uri;
import androidx.annotation.Nullable;

/* loaded from: classes7.dex */
final class mm {
    private static final String m = "exo_redir";
    private static final String n = "exo_len";
    private static final String o = "exo_";

    private mm() {
    }

    @Nullable
    private static Uri m(mo moVar) {
        String strO = moVar.o("exo_redir", (String) null);
        if (strO == null) {
            return null;
        }
        return Uri.parse(strO);
    }

    public static long o(mo moVar) {
        return moVar.o("exo_len");
    }

    public static void o(mn mnVar, long j) {
        mnVar.o("exo_len", j);
    }

    private static void m(mn mnVar) {
        mnVar.o("exo_redir");
    }

    private static void o(mn mnVar) {
        mnVar.o("exo_len");
    }

    public static void o(mn mnVar, Uri uri) {
        mnVar.o("exo_redir", uri.toString());
    }
}
