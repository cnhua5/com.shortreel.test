package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
final class zzgpn implements Runnable {
    zzgpp zza;

    public zzgpn(zzgpp zzgppVar) {
        this.zza = zzgppVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Oo00oOo00o oo00oOo00oZzf;
        zzgpp zzgppVar = this.zza;
        if (zzgppVar == null || (oo00oOo00oZzf = zzgppVar.zzf()) == null) {
            return;
        }
        this.zza = null;
        if (oo00oOo00oZzf.isDone()) {
            zzgppVar.zzk(oo00oOo00oZzf);
            return;
        }
        try {
            ScheduledFuture scheduledFutureZzx = zzgppVar.zzx();
            zzgppVar.zzy(null);
            String string = "Timed out";
            if (scheduledFutureZzx != null) {
                try {
                    long jAbs = Math.abs(scheduledFutureZzx.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        StringBuilder sb = new StringBuilder(String.valueOf(jAbs).length() + 55);
                        sb.append("Timed out");
                        sb.append(" (timeout delayed by ");
                        sb.append(jAbs);
                        sb.append(" ms after scheduled time)");
                        string = sb.toString();
                    }
                } catch (Throwable th) {
                    zzgppVar.zzb(new zzgpo(string, null));
                    throw th;
                }
            }
            String string2 = oo00oOo00oZzf.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 2 + string2.length());
            sb2.append(string);
            sb2.append(": ");
            sb2.append(string2);
            zzgppVar.zzb(new zzgpo(sb2.toString(), null));
        } finally {
            oo00oOo00oZzf.cancel(true);
        }
    }
}
