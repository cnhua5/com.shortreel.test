package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* loaded from: classes5.dex */
abstract class zzgns extends zzgok implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    Oo00oOo00o zza;
    Object zzb;

    public zzgns(Oo00oOo00o oo00oOo00o, Object obj) {
        oo00oOo00o.getClass();
        this.zza = oo00oOo00o;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Oo00oOo00o oo00oOo00o = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (oo00oOo00o == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (oo00oOo00o.isCancelled()) {
            zzk(oo00oOo00o);
            return;
        }
        try {
            try {
                Object objZzf = zzf(obj, zzgot.zzr(oo00oOo00o));
                this.zzb = null;
                zze(objZzf);
            } catch (Throwable th) {
                try {
                    zzgpl.zza(th);
                    zzb(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e) {
            zzb(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            zzb(e2.getCause());
        } catch (Exception e3) {
            zzb(e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgnm
    public final void zzc() {
        zzm(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgnm
    public final String zzd() {
        String string;
        Oo00oOo00o oo00oOo00o = this.zza;
        Object obj = this.zzb;
        String strZzd = super.zzd();
        if (oo00oOo00o != null) {
            String string2 = oo00oOo00o.toString();
            StringBuilder sb = new StringBuilder(string2.length() + 16);
            sb.append("inputFuture=[");
            sb.append(string2);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strZzd != null) {
                return string.concat(strZzd);
            }
            return null;
        }
        int length = string.length();
        String string3 = obj.toString();
        StringBuilder sb2 = new StringBuilder(length + 10 + string3.length() + 1);
        sb2.append(string);
        sb2.append("function=[");
        sb2.append(string3);
        sb2.append("]");
        return sb2.toString();
    }

    public abstract void zze(Object obj);

    public abstract Object zzf(Object obj, Object obj2) throws Exception;
}
