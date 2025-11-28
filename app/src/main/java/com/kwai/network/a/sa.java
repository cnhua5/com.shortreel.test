package com.kwai.network.a;

import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public enum sa implements j0 {
    CUSTOM_EVENT_RATION_SWITCH_KEY("android_custom_event_ration", "custom event 采样率");

    public final String a;

    sa(String str, String str2) {
        this.a = str;
    }

    @Override // com.kwai.network.a.j0
    @NotNull
    public String a() {
        return this.a;
    }
}
