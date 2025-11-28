package com.ss.ttvideoengine.info;

/* loaded from: classes7.dex */
public interface networkRTTLevelListener {
    default int getNetworkRTTMs() {
        return -1;
    }

    default int onNetworkLog() {
        return -1;
    }
}
