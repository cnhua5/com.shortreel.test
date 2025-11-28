package com.kwai.network.a;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public enum d9 implements j0 {
    SWITCH_CRASH_RATE("crash_ration", "crash采样率");

    public final String a;

    d9(String str, String str2) {
        this.a = str;
    }

    @Override // com.kwai.network.a.j0
    @NonNull
    public String a() {
        return this.a;
    }
}
