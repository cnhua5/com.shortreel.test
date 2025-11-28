package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class zzeap extends zzbui {
    private final Context zza;
    private final zzgpd zzb;
    private final zzeax zzc;
    private final zzckv zzd;
    private final ArrayDeque zze;
    private final zzfie zzf;
    private final zzbvd zzg;

    public zzeap(Context context, zzgpd zzgpdVar, zzbvd zzbvdVar, zzckv zzckvVar, zzeax zzeaxVar, ArrayDeque arrayDeque, zzeau zzeauVar, zzfie zzfieVar) {
        zzbci.zza(context);
        this.zza = context;
        this.zzb = zzgpdVar;
        this.zzg = zzbvdVar;
        this.zzc = zzeaxVar;
        this.zzd = zzckvVar;
        this.zze = arrayDeque;
        this.zzf = zzfieVar;
    }

    private static Oo00oOo00o zzl(final zzbuv zzbuvVar, zzfhh zzfhhVar, final zzevr zzevrVar) {
        zzgob zzgobVar = new zzgob() { // from class: com.google.android.gms.internal.ads.zzead
            @Override // com.google.android.gms.internal.ads.zzgob
            public final /* synthetic */ Oo00oOo00o zza(Object obj) {
                return zzevrVar.zzc().zza(com.google.android.gms.ads.internal.client.zzbb.zza().zzm((Bundle) obj), zzbuvVar.zzm, false);
            }
        };
        return zzfhhVar.zza(zzfhb.GMS_SIGNALS, zzgot.zza(zzbuvVar.zza)).zzc(zzgobVar).zzb(zzeae.zza).zzi();
    }

    private static Oo00oOo00o zzm(Oo00oOo00o oo00oOo00o, zzfhh zzfhhVar, zzbod zzbodVar, zzfib zzfibVar, zzfhr zzfhrVar) {
        zzbnt zzbntVarZza = zzbodVar.zza("AFMA_getAdDictionary", zzboa.zza, zzeaj.zza);
        zzfia.zzb(oo00oOo00o, zzfhrVar);
        zzfgo zzfgoVarZzi = zzfhhVar.zza(zzfhb.BUILD_URL, oo00oOo00o).zzc(zzbntVarZza).zzi();
        zzfia.zzf(zzfgoVarZzi, zzfibVar, zzfhrVar);
        return zzfgoVarZzi;
    }

    private final void zzn(Oo00oOo00o oo00oOo00o, zzbun zzbunVar, zzbuv zzbuvVar) {
        zzgot.zzq(zzgot.zzj(oo00oOo00o, new zzgob(this) { // from class: com.google.android.gms.internal.ads.zzeah
            @Override // com.google.android.gms.internal.ads.zzgob
            public final /* synthetic */ Oo00oOo00o zza(Object obj) {
                return zzgot.zza(zzfed.zza((InputStream) obj));
            }
        }, zzbzh.zza), new zzeaa(this, zzbuvVar, zzbunVar), zzbzh.zzg);
    }

    private final synchronized void zzo() {
        int iIntValue = ((Long) zzbep.zzb.zze()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.zze;
            if (arrayDeque.size() >= iIntValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    private final synchronized void zzp(zzeak zzeakVar) {
        zzo();
        this.zze.addLast(zzeakVar);
    }

    @Nullable
    private final synchronized zzeak zzq(String str) {
        Iterator it = this.zze.iterator();
        while (it.hasNext()) {
            zzeak zzeakVar = (zzeak) it.next();
            if (zzeakVar.zzc.equals(str)) {
                it.remove();
                return zzeakVar;
            }
        }
        return null;
    }

    public final Oo00oOo00o zzb(final zzbuv zzbuvVar, int i) {
        zzeak zzeakVarZzq;
        zzfgo zzfgoVarZzi;
        zzbnu zzbnuVarZzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbod zzbodVarZza = zzbnuVarZzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzevr zzevrVarZzw = this.zzd.zzw(zzbuvVar, i);
        zzbnt zzbntVarZza = zzbodVarZza.zza("google.afma.response.normalize", zzeam.zzd, zzboa.zzb);
        if (((Boolean) zzbep.zza.zze()).booleanValue()) {
            zzeakVarZzq = zzq(zzbuvVar.zzh);
            if (zzeakVarZzq == null) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzbuvVar.zzj;
            zzeakVarZzq = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.zza("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzfhr zzfhrVarZzn = zzeakVarZzq == null ? zzfhr.zzn(context, 9) : zzeakVarZzq.zzd;
        zzfib zzfibVarZzf = zzevrVarZzw.zzf();
        zzfibVarZzf.zzb(zzbuvVar.zza.getStringArrayList("ad_types"));
        zzeaw zzeawVar = new zzeaw(zzbuvVar.zzg, zzfibVarZzf, zzfhrVarZzn);
        zzeat zzeatVar = new zzeat(context, zzbuvVar.zzb.afmaVersion, this.zzg, i);
        zzfhh zzfhhVarZze = zzevrVarZzw.zze();
        zzfhr zzfhrVarZzn2 = zzfhr.zzn(context, 11);
        if (zzeakVarZzq == null) {
            final Oo00oOo00o oo00oOo00oZzl = zzl(zzbuvVar, zzfhhVarZze, zzevrVarZzw);
            final Oo00oOo00o oo00oOo00oZzm = zzm(oo00oOo00oZzl, zzfhhVarZze, zzbodVarZza, zzfibVarZzf, zzfhrVarZzn);
            zzfhr zzfhrVarZzn3 = zzfhr.zzn(context, 10);
            final zzfgo zzfgoVarZzi2 = zzfhhVarZze.zzb(zzfhb.HTTP, oo00oOo00oZzm, oo00oOo00oZzl).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeai
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    zzbux zzbuxVar = (zzbux) oo00oOo00oZzm.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzcr)).booleanValue() && (bundle = zzbuvVar.zzm) != null) {
                        bundle.putLong(zzdru.GET_AD_DICTIONARY_SDKCORE_START.zza(), zzbuxVar.zzj());
                        bundle.putLong(zzdru.GET_AD_DICTIONARY_SDKCORE_END.zza(), zzbuxVar.zzk());
                    }
                    return new zzeav((JSONObject) oo00oOo00oZzl.get(), zzbuxVar);
                }
            }).zzb(zzeawVar).zzb(zzfia.zzc(zzfhrVarZzn3)).zzb(zzeatVar).zzi();
            zzfia.zzd(zzfgoVarZzi2, zzfibVarZzf, zzfhrVarZzn3);
            zzfia.zzb(zzfgoVarZzi2, zzfhrVarZzn2);
            zzfgoVarZzi = zzfhhVarZze.zzb(zzfhb.PRE_PROCESS, oo00oOo00oZzl, oo00oOo00oZzm, zzfgoVarZzi2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeab
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzcr)).booleanValue() && (bundle = zzbuvVar.zzm) != null) {
                        bundle.putLong(zzdru.HTTP_RESPONSE_READY.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
                    }
                    return new zzeam((zzeas) zzfgoVarZzi2.get(), (JSONObject) oo00oOo00oZzl.get(), (zzbux) oo00oOo00oZzm.get());
                }
            }).zzc(zzbntVarZza).zzi();
        } else {
            zzeav zzeavVar = new zzeav(zzeakVarZzq.zzb, zzeakVarZzq.zza);
            zzfhr zzfhrVarZzn4 = zzfhr.zzn(context, 10);
            final zzfgo zzfgoVarZzi3 = zzfhhVarZze.zza(zzfhb.HTTP, zzgot.zza(zzeavVar)).zzb(zzeawVar).zzb(zzfia.zzc(zzfhrVarZzn4)).zzb(zzeatVar).zzi();
            zzfia.zzd(zzfgoVarZzi3, zzfibVarZzf, zzfhrVarZzn4);
            final Oo00oOo00o oo00oOo00oZza = zzgot.zza(zzeakVarZzq);
            zzfia.zzb(zzfgoVarZzi3, zzfhrVarZzn2);
            zzfgoVarZzi = zzfhhVarZze.zzb(zzfhb.PRE_PROCESS, zzfgoVarZzi3, oo00oOo00oZza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeac
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    zzeas zzeasVar = (zzeas) zzfgoVarZzi3.get();
                    Oo00oOo00o oo00oOo00o = oo00oOo00oZza;
                    return new zzeam(zzeasVar, ((zzeak) oo00oOo00o.get()).zzb, ((zzeak) oo00oOo00o.get()).zza);
                }
            }).zzc(zzbntVarZza).zzi();
        }
        zzfia.zzd(zzfgoVarZzi, zzfibVarZzf, zzfhrVarZzn2);
        return zzfgoVarZzi;
    }

    public final Oo00oOo00o zzc(final zzbuv zzbuvVar, int i) {
        if (!((Boolean) zzbep.zza.zze()).booleanValue()) {
            return zzgot.zzc(new Exception("Split request is disabled."));
        }
        zzfey zzfeyVar = zzbuvVar.zzi;
        if (zzfeyVar == null) {
            return zzgot.zzc(new Exception("Pool configuration missing from request."));
        }
        if (zzfeyVar.zzc == 0 || zzfeyVar.zzd == 0) {
            return zzgot.zzc(new Exception("Caching is disabled."));
        }
        Context context = this.zza;
        zzbod zzbodVarZza = com.google.android.gms.ads.internal.zzt.zzr().zza(context, VersionInfoParcel.forPackage(), this.zzf);
        zzevr zzevrVarZzw = this.zzd.zzw(zzbuvVar, i);
        zzfhh zzfhhVarZze = zzevrVarZzw.zze();
        final Oo00oOo00o oo00oOo00oZzl = zzl(zzbuvVar, zzfhhVarZze, zzevrVarZzw);
        zzfib zzfibVarZzf = zzevrVarZzw.zzf();
        final zzfhr zzfhrVarZzn = zzfhr.zzn(context, 9);
        final Oo00oOo00o oo00oOo00oZzm = zzm(oo00oOo00oZzl, zzfhhVarZze, zzbodVarZza, zzfibVarZzf, zzfhrVarZzn);
        return zzfhhVarZze.zzb(zzfhb.GET_URL_AND_CACHE_KEY, oo00oOo00oZzl, oo00oOo00oZzm).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeaf
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzk(oo00oOo00oZzm, oo00oOo00oZzl, zzbuvVar, zzfhrVarZzn);
            }
        }).zzi();
    }

    public final Oo00oOo00o zzd(String str) {
        if (((Boolean) zzbep.zza.zze()).booleanValue()) {
            return zzq(str) == null ? zzgot.zzc(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzgot.zza(new zzdzz(this));
        }
        return zzgot.zzc(new Exception("Split request is disabled."));
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zze(zzbuv zzbuvVar, zzbun zzbunVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzcr)).booleanValue() && (bundle = zzbuvVar.zzm) != null) {
            bundle.putLong(zzdru.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        Oo00oOo00o oo00oOo00oZzb = zzb(zzbuvVar, Binder.getCallingUid());
        zzn(oo00oOo00oZzb, zzbunVar, zzbuvVar);
        if (((Boolean) zzbei.zzg.zze()).booleanValue()) {
            final zzeax zzeaxVar = this.zzc;
            Objects.requireNonNull(zzeaxVar);
            oo00oOo00oZzb.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeao
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeaxVar.zza();
                }
            }, this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzf(zzbuv zzbuvVar, zzbun zzbunVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzcr)).booleanValue() && (bundle = zzbuvVar.zzm) != null) {
            bundle.putLong(zzdru.SERVICE_CONNECTED.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        }
        zzn(zzj(zzbuvVar, Binder.getCallingUid()), zzbunVar, zzbuvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzg(zzbuv zzbuvVar, zzbun zzbunVar) {
        zzn(zzc(zzbuvVar, Binder.getCallingUid()), zzbunVar, zzbuvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzh(String str, zzbun zzbunVar) {
        zzn(zzd(str), zzbunVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbuj
    public final void zzi(zzbuf zzbufVar, zzbuo zzbuoVar) {
        if (((Boolean) zzbex.zza.zze()).booleanValue()) {
            this.zzd.zzD();
            String str = zzbufVar.zza;
            zzgot.zzq(zzgot.zza(null), new zzdzy(this, zzbuoVar, zzbufVar), zzbzh.zzg);
        } else {
            try {
                zzbuoVar.zze("", zzbufVar);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e);
            }
        }
    }

    public final Oo00oOo00o zzj(final zzbuv zzbuvVar, int i) {
        zzbnu zzbnuVarZzr = com.google.android.gms.ads.internal.zzt.zzr();
        Context context = this.zza;
        zzbod zzbodVarZza = zzbnuVarZzr.zza(context, VersionInfoParcel.forPackage(), this.zzf);
        if (!((Boolean) zzbev.zza.zze()).booleanValue()) {
            return zzgot.zzc(new Exception("Signal collection disabled."));
        }
        zzevr zzevrVarZzw = this.zzd.zzw(zzbuvVar, i);
        final zzeus zzeusVarZzd = zzevrVarZzw.zzd();
        zzbnt zzbntVarZza = zzbodVarZza.zza("google.afma.request.getSignals", zzboa.zza, zzboa.zzb);
        zzfhr zzfhrVarZzn = zzfhr.zzn(context, 22);
        zzfhh zzfhhVarZze = zzevrVarZzw.zze();
        zzfhb zzfhbVar = zzfhb.GET_SIGNALS;
        Bundle bundle = zzbuvVar.zza;
        zzfgo zzfgoVarZzi = zzfhhVarZze.zza(zzfhbVar, zzgot.zza(bundle)).zzb(zzfia.zzc(zzfhrVarZzn)).zzc(new zzgob() { // from class: com.google.android.gms.internal.ads.zzeag
            @Override // com.google.android.gms.internal.ads.zzgob
            public final /* synthetic */ Oo00oOo00o zza(Object obj) throws JSONException {
                return zzeusVarZzd.zza(com.google.android.gms.ads.internal.client.zzbb.zza().zzm((Bundle) obj), zzbuvVar.zzm, false);
            }
        }).zzj(zzfhb.JS_SIGNALS).zzc(zzbntVarZza).zzi();
        zzfib zzfibVarZzf = zzevrVarZzw.zzf();
        zzfibVarZzf.zzb(bundle.getStringArrayList("ad_types"));
        zzfibVarZzf.zzd(bundle.getBundle("extras"));
        zzfia.zze(zzfgoVarZzi, zzfibVarZzf, zzfhrVarZzn);
        if (((Boolean) zzbei.zzh.zze()).booleanValue()) {
            final zzeax zzeaxVar = this.zzc;
            Objects.requireNonNull(zzeaxVar);
            zzfgoVarZzi.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzean
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeaxVar.zza();
                }
            }, this.zzb);
        }
        return zzfgoVarZzi;
    }

    public final /* synthetic */ InputStream zzk(Oo00oOo00o oo00oOo00o, Oo00oOo00o oo00oOo00o2, zzbuv zzbuvVar, zzfhr zzfhrVar) {
        String strZzi = ((zzbux) oo00oOo00o.get()).zzi();
        zzp(new zzeak((zzbux) oo00oOo00o.get(), (JSONObject) oo00oOo00o2.get(), zzbuvVar.zzh, strZzi, zzfhrVar));
        return new ByteArrayInputStream(strZzi.getBytes(StandardCharsets.UTF_8));
    }
}
