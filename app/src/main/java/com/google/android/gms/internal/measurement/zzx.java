package com.google.android.gms.internal.measurement;

import androidx.camera.video.AudioStats;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.util.List;
import java.util.Objects;

/* loaded from: classes5.dex */
final class zzx extends zzai {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzx(zzy zzyVar, String str) {
        super(MobileAdsBridge.versionMethodName);
        Objects.requireNonNull(zzyVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg zzgVar, List list) {
        return new zzah(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
