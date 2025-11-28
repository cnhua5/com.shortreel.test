package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class zzafu implements zzan {
    public final int zza;
    public final String zzb;
    public final String zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final byte[] zzh;

    public zzafu(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i2;
        this.zze = i3;
        this.zzf = i4;
        this.zzg = i5;
        this.zzh = bArr;
    }

    public static zzafu zzb(zzef zzefVar) {
        int iZzB = zzefVar.zzB();
        String strZzi = zzar.zzi(zzefVar.zzK(zzefVar.zzB(), StandardCharsets.US_ASCII));
        String strZzK = zzefVar.zzK(zzefVar.zzB(), StandardCharsets.UTF_8);
        int iZzB2 = zzefVar.zzB();
        int iZzB3 = zzefVar.zzB();
        int iZzB4 = zzefVar.zzB();
        int iZzB5 = zzefVar.zzB();
        int iZzB6 = zzefVar.zzB();
        byte[] bArr = new byte[iZzB6];
        zzefVar.zzm(bArr, 0, iZzB6);
        return new zzafu(iZzB, strZzi, strZzK, iZzB2, iZzB3, iZzB4, iZzB5, bArr);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzafu.class == obj.getClass()) {
            zzafu zzafuVar = (zzafu) obj;
            if (this.zza == zzafuVar.zza && this.zzb.equals(zzafuVar.zzb) && this.zzc.equals(zzafuVar.zzc) && this.zzd == zzafuVar.zzd && this.zze == zzafuVar.zze && this.zzf == zzafuVar.zzf && this.zzg == zzafuVar.zzg && Arrays.equals(this.zzh, zzafuVar.zzh)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.zza + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd) * 31) + this.zze) * 31) + this.zzf) * 31) + this.zzg) * 31) + Arrays.hashCode(this.zzh);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 32 + str2.length());
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzan
    public final void zza(zzal zzalVar) {
        zzalVar.zzf(this.zzh, this.zza);
    }
}
