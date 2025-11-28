package com.kwai.network.a;

import android.os.Vibrator;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class to extends eo<e2> {
    public to(@NonNull bo boVar, @NonNull e2 e2Var) {
        super(boVar, e2Var);
    }

    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        try {
            Vibrator vibrator = (Vibrator) this.a.a.getSystemService("vibrator");
            if (vibrator == null || !vibrator.hasVibrator()) {
                return true;
            }
            vibrator.vibrate(100L);
            return true;
        } catch (Exception e) {
            nd.b("ADBrowserLogger", "ADVibratorAction vibrate err", e);
            return false;
        }
    }

    @Override // com.kwai.network.a.Cdo
    public void b() {
    }
}
