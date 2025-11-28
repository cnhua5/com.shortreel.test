package com.thinkup.basead.exoplayer;

import java.util.HashSet;

/* loaded from: classes7.dex */
public final class n0 {
    public static final String m = "2.8.4";
    public static final String n = "ExoPlayerLib/2.8.4";
    public static final String o = "ExoPlayer";
    public static final int o0 = 2008004;
    public static final boolean om = true;
    public static final boolean oo = true;
    private static final HashSet<String> on = new HashSet<>();
    private static String m0 = "goog.exo.core";

    private n0() {
    }

    public static synchronized String o() {
        return m0;
    }

    private static synchronized void o(String str) {
        if (on.add(str)) {
            m0 += ", " + str;
        }
    }
}
