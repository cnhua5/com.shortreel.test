package com.thinkup.expressad.atsignalcommon.mraid;

import com.thinkup.expressad.foundation.o0.o0;

/* loaded from: classes7.dex */
public interface IMraidSignalCommunication {
    void close();

    void expand(String str, boolean z);

    o0 getMraidCampaign();

    void open(String str);

    void unload();

    void useCustomClose(boolean z);
}
