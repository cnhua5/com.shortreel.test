package com.tramini.plugin.api;

/* loaded from: classes7.dex */
public class TraminiConfig {
    private static TraminiInfoListener traminiInfoListener;

    public static synchronized TraminiInfoListener getTraminiInfoListener() {
        return traminiInfoListener;
    }

    public static synchronized void setTraminiInfoListener(TraminiInfoListener traminiInfoListener2) {
        traminiInfoListener = traminiInfoListener2;
    }
}
