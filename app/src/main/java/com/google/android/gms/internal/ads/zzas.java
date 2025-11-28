package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes5.dex */
public class zzas extends IOException {
    public final boolean zza;
    public final int zzb;

    public zzas(@Nullable String str, @Nullable Throwable th, boolean z, int i) {
        super(str, th);
        this.zza = z;
        this.zzb = i;
    }

    public static zzas zza(@Nullable String str, @Nullable Throwable th) {
        return new zzas(str, th, true, 0);
    }

    public static zzas zzb(@Nullable String str, @Nullable Throwable th) {
        return new zzas(str, th, true, 1);
    }

    public static zzas zzc(@Nullable String str) {
        return new zzas(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        String strConcat = message != null ? message.concat(" ") : "";
        boolean z = this.zza;
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(strConcat.length() + 20 + String.valueOf(z).length() + 11 + String.valueOf(i).length() + 1);
        sb.append(strConcat);
        sb.append("{contentIsMalformed=");
        sb.append(z);
        sb.append(", dataType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }
}
