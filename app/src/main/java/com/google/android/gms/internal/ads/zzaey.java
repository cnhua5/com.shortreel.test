package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Objects;

/* loaded from: classes5.dex */
final class zzaey extends zzacg {
    public zzaey(final zzadh zzadhVar, int i, long j, long j2) {
        long j3;
        Objects.requireNonNull(zzadhVar);
        zzacd zzacdVar = new zzacd() { // from class: com.google.android.gms.internal.ads.zzaew
            @Override // com.google.android.gms.internal.ads.zzacd
            public final /* synthetic */ long zza(long j4) {
                return zzadhVar.zzb(j4);
            }
        };
        zzaex zzaexVar = new zzaex(zzadhVar, i, null);
        long jZza = zzadhVar.zza();
        long j4 = zzadhVar.zzj;
        int i2 = zzadhVar.zzd;
        if (i2 > 0) {
            j3 = ((i2 + zzadhVar.zzc) / 2) + 1;
        } else {
            int i3 = zzadhVar.zza;
            int i4 = zzadhVar.zzb;
            long j5 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            if (i3 == i4 && i3 > 0) {
                j5 = i3;
            }
            j3 = 64 + (((j5 * zzadhVar.zzg) * zzadhVar.zzh) / 8);
        }
        super(zzacdVar, zzaexVar, jZza, 0L, j4, j, j2, j3, Math.max(6, zzadhVar.zzc));
    }
}
