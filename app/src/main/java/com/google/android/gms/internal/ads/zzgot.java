package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class zzgot extends zzgov {
    public static Oo00oOo00o zza(Object obj) {
        return obj == null ? zzgox.zza : new zzgox(obj);
    }

    public static Oo00oOo00o zzb() {
        return zzgox.zza;
    }

    public static Oo00oOo00o zzc(Throwable th) {
        th.getClass();
        return new zzgow(th);
    }

    public static Oo00oOo00o zzd(Callable callable, Executor executor) {
        zzgps zzgpsVar = new zzgps(callable);
        executor.execute(zzgpsVar);
        return zzgpsVar;
    }

    public static Oo00oOo00o zze(Runnable runnable, Executor executor) {
        zzgps zzgpsVarZze = zzgps.zze(runnable, null);
        executor.execute(zzgpsVarZze);
        return zzgpsVarZze;
    }

    public static Oo00oOo00o zzf(zzgoa zzgoaVar, Executor executor) {
        zzgps zzgpsVar = new zzgps(zzgoaVar);
        executor.execute(zzgpsVar);
        return zzgpsVar;
    }

    public static Oo00oOo00o zzg(Oo00oOo00o oo00oOo00o, Class cls, zzggr zzggrVar, Executor executor) {
        int i = zzgnl.zzd;
        zzgnk zzgnkVar = new zzgnk(oo00oOo00o, cls, zzggrVar);
        oo00oOo00o.addListener(zzgnkVar, zzgpk.zzd(executor, zzgnkVar));
        return zzgnkVar;
    }

    public static Oo00oOo00o zzh(Oo00oOo00o oo00oOo00o, Class cls, zzgob zzgobVar, Executor executor) {
        int i = zzgnl.zzd;
        zzgnj zzgnjVar = new zzgnj(oo00oOo00o, cls, zzgobVar);
        oo00oOo00o.addListener(zzgnjVar, zzgpk.zzd(executor, zzgnjVar));
        return zzgnjVar;
    }

    public static Oo00oOo00o zzi(Oo00oOo00o oo00oOo00o, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return oo00oOo00o.isDone() ? oo00oOo00o : zzgpp.zze(oo00oOo00o, j, timeUnit, scheduledExecutorService);
    }

    public static Oo00oOo00o zzj(Oo00oOo00o oo00oOo00o, zzgob zzgobVar, Executor executor) {
        int i = zzgns.zzc;
        zzgnq zzgnqVar = new zzgnq(oo00oOo00o, zzgobVar);
        oo00oOo00o.addListener(zzgnqVar, zzgpk.zzd(executor, zzgnqVar));
        return zzgnqVar;
    }

    public static Oo00oOo00o zzk(Oo00oOo00o oo00oOo00o, zzggr zzggrVar, Executor executor) {
        int i = zzgns.zzc;
        zzgnr zzgnrVar = new zzgnr(oo00oOo00o, zzggrVar);
        oo00oOo00o.addListener(zzgnrVar, zzgpk.zzd(executor, zzgnrVar));
        return zzgnrVar;
    }

    public static Oo00oOo00o zzl(Iterable iterable) {
        return new zzgoc(zzgjz.zzp(iterable), true);
    }

    public static zzgos zzm(Iterable iterable) {
        return new zzgos(false, zzgjz.zzp(iterable), null);
    }

    @SafeVarargs
    public static zzgos zzn(Oo00oOo00o... oo00oOo00oArr) {
        return new zzgos(true, zzgjz.zzr(oo00oOo00oArr), null);
    }

    public static zzgos zzo(Iterable iterable) {
        return new zzgos(true, zzgjz.zzp(iterable), null);
    }

    @SafeVarargs
    public static Oo00oOo00o zzp(Oo00oOo00o... oo00oOo00oArr) {
        return new zzgoc(zzgjz.zzr(oo00oOo00oArr), false);
    }

    public static void zzq(Oo00oOo00o oo00oOo00o, zzgoq zzgoqVar, Executor executor) {
        zzgoqVar.getClass();
        oo00oOo00o.addListener(new zzgor(oo00oOo00o, zzgoqVar), executor);
    }

    public static Object zzr(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzgpu.zza(future);
        }
        throw new IllegalStateException(zzghs.zzd("Future was expected to be done: %s", future));
    }

    public static Object zzs(Future future) {
        try {
            return zzgpu.zza(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzgoj((Error) e.getCause());
            }
            throw new zzgpt(e.getCause());
        }
    }
}
