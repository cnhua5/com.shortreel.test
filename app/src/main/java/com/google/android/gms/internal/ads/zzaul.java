package com.google.android.gms.internal.ads;

import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.Objects;

/* loaded from: classes5.dex */
final class zzaul implements Runnable {
    final /* synthetic */ zzaum zza;

    public zzaul(zzaum zzaumVar) {
        Objects.requireNonNull(zzaumVar);
        this.zza = zzaumVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaum zzaumVar = this.zza;
        synchronized (zzaumVar.zzp()) {
            if (zzaumVar.zzq()) {
                return;
            }
            zzaumVar.zzr(true);
            try {
                zzaumVar.zzn();
            } catch (Exception e) {
                this.zza.zzo().zzc(DataLoaderHelper.DATALOADER_KEY_INT_OPTIMIZE_RANGE, -1L, e);
            }
            zzaum zzaumVar2 = this.zza;
            synchronized (zzaumVar2.zzp()) {
                zzaumVar2.zzr(false);
            }
        }
    }
}
