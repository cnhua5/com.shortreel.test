package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes5.dex */
public final class zzfvx {
    private final Set zza;
    private final Set zzb;
    private final zzgea zzc;
    private Oo00oOo00o zzd = null;

    public zzfvx(Set set, Set set2, zzgea zzgeaVar) {
        this.zza = set;
        this.zzb = set2;
        this.zzc = zzgeaVar;
    }

    public final synchronized Oo00oOo00o zza() {
        try {
            Oo00oOo00o oo00oOo00o = this.zzd;
            if (oo00oOo00o != null) {
                return oo00oOo00o;
            }
            Set set = this.zzb;
            ArrayList arrayList = new ArrayList(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((zzfvv) it.next()).zza());
            }
            zzgea zzgeaVar = this.zzc;
            Oo00oOo00o oo00oOo00oZzk = zzgot.zzk(zzgot.zzl(arrayList), zzfvw.zza, zzgpk.zza());
            zzgeaVar.zze(2, oo00oOo00oZzk);
            this.zzd = oo00oOo00oZzk;
            Iterator it2 = this.zza.iterator();
            while (it2.hasNext()) {
                ((zzfvv) it2.next()).zza();
            }
            Oo00oOo00o oo00oOo00o2 = this.zzd;
            if (oo00oOo00o2 != null) {
                return oo00oOo00o2;
            }
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Oo00oOo00o zzb() {
        Oo00oOo00o oo00oOo00o;
        oo00oOo00o = this.zzd;
        if (oo00oOo00o == null) {
            throw null;
        }
        return oo00oOo00o;
    }
}
