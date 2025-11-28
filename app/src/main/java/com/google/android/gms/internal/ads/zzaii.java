package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes5.dex */
final class zzaii {
    public static String zza(List list) {
        Iterator it = list.iterator();
        String str = null;
        boolean z = false;
        while (it.hasNext()) {
            String str2 = ((zzaiv) it.next()).zza.zzg.zzo;
            if (zzar.zzb(str2)) {
                return "video/mp4";
            }
            if (zzar.zza(str2)) {
                z = true;
            } else if (zzar.zzc(str2)) {
                if (Objects.equals(str2, MimeTypes.IMAGE_HEIC)) {
                    str = MimeTypes.IMAGE_HEIF;
                } else if (Objects.equals(str2, MimeTypes.IMAGE_AVIF)) {
                    str = MimeTypes.IMAGE_AVIF;
                }
            }
        }
        return z ? "audio/mp4" : str != null ? str : "application/mp4";
    }
}
