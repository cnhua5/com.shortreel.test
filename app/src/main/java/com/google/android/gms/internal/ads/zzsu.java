package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.mediacodec.O00ooO00oo;
import androidx.media3.exoplayer.mediacodec.O0O0oO0O0o;
import androidx.media3.exoplayer.mediacodec.O0OOoO0OOo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.List;

@RequiresApi(29)
/* loaded from: classes5.dex */
final class zzsu {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int zza(android.media.MediaCodecInfo.VideoCapabilities r2, int r3, int r4, double r5) {
        /*
            java.util.List r2 = r2.getSupportedPerformancePoints()
            r0 = 0
            if (r2 == 0) goto L50
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Le
            goto L50
        Le:
            int r5 = (int) r5
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r3 = androidx.media3.exoplayer.mediacodec.O00ooO00oo.m5358oOooOoOooO(r3, r4, r5)
            int r2 = zzc(r2, r3)
            r3 = 1
            if (r2 != r3) goto L4f
            java.lang.Boolean r4 = com.google.android.gms.internal.ads.zzsv.zzb()
            if (r4 != 0) goto L4f
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 35
            if (r4 < r5) goto L28
        L26:
            r3 = r0
            goto L3d
        L28:
            int r4 = zzb(r0)
            int r5 = zzb(r3)
            if (r4 != 0) goto L33
            goto L3d
        L33:
            r6 = 2
            if (r5 != 0) goto L39
            if (r4 == r6) goto L26
            goto L3d
        L39:
            if (r4 != r6) goto L3d
            if (r5 == r6) goto L26
        L3d:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            com.google.android.gms.internal.ads.zzsv.zzc(r3)
            java.lang.Boolean r3 = com.google.android.gms.internal.ads.zzsv.zzb()
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L4f
            return r0
        L4f:
            return r2
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsu.zza(android.media.MediaCodecInfo$VideoCapabilities, int, int, double):int");
    }

    private static int zzb(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            zzs zzsVar = new zzs();
            zzsVar.zzm("video/avc");
            zzu zzuVarZzM = zzsVar.zzM();
            if (zzuVarZzM.zzo != null) {
                List listZzc = zztl.zzc(zztb.zzb, zzuVarZzM, z, false);
                for (int i = 0; i < listZzc.size(); i++) {
                    if (((zzst) listZzc.get(i)).zzd != null && (videoCapabilities = ((zzst) listZzc.get(i)).zzd.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        O0O0oO0O0o.m5359oOooOoOooO();
                        return zzc(supportedPerformancePoints, O00ooO00oo.m5358oOooOoOooO(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER, 720, 60));
                    }
                }
            }
        } catch (zztd unused) {
        }
        return 0;
    }

    private static int zzc(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
        for (int i = 0; i < list.size(); i++) {
            if (O0OOoO0OOo.m5360oOooOoOooO(list.get(i)).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
