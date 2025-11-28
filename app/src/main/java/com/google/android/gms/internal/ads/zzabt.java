package com.google.android.gms.internal.ads;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.ss.mediakit.medialoader.AVMDLDataLoader;

/* loaded from: classes5.dex */
public final class zzabt {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 88200, 64000, OpusUtil.SAMPLE_RATE, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, 32000, 24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 12000, 11025, 8000, AVMDLDataLoader.KeyIsEnableByteMediaNetLoader};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzabs zza(byte[] bArr) throws zzas {
        return zzb(new zzee(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if (r11 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzabs zzb(com.google.android.gms.internal.ads.zzee r11, boolean r12) throws com.google.android.gms.internal.ads.zzas {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzabt.zzb(com.google.android.gms.internal.ads.zzee, boolean):com.google.android.gms.internal.ads.zzabs");
    }

    private static int zzc(zzee zzeeVar) {
        int iZzj = zzeeVar.zzj(5);
        return iZzj == 31 ? zzeeVar.zzj(6) + 32 : iZzj;
    }

    private static int zzd(zzee zzeeVar) throws zzas {
        int iZzj = zzeeVar.zzj(4);
        if (iZzj == 15) {
            if (zzeeVar.zzc() >= 24) {
                return zzeeVar.zzj(24);
            }
            throw zzas.zzb("AAC header insufficient data", null);
        }
        if (iZzj < 13) {
            return zzb[iZzj];
        }
        throw zzas.zzb("AAC header wrong Sampling Frequency Index", null);
    }
}
