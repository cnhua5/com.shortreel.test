package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.CopyOnWriteArraySet;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes5.dex */
public final class zzaaq implements zzbs {
    private final Context zza;
    private final zzbr zzb;
    private final SparseArray zzc;
    private final boolean zzd;
    private final zzabr zze;
    private final zzdb zzf;
    private final CopyOnWriteArraySet zzg;
    private final long zzh;
    private final zzaav zzi;
    private zzek zzj = new zzek(10);
    private zzu zzk;
    private zzdl zzl;

    @Nullable
    private Pair zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private long zzq;
    private int zzr;

    public /* synthetic */ zzaaq(zzaai zzaaiVar, byte[] bArr) {
        this.zza = zzaaiVar.zze();
        zzbr zzbrVarZzg = zzaaiVar.zzg();
        zzbrVarZzg.getClass();
        this.zzb = zzbrVarZzg;
        this.zzc = new SparseArray();
        zzgjz.zzi();
        this.zzd = zzaaiVar.zzh();
        zzdb zzdbVarZzi = zzaaiVar.zzi();
        this.zzf = zzdbVarZzi;
        this.zzh = zzaaiVar.zzj() != -9223372036854775807L ? -zzaaiVar.zzj() : -9223372036854775807L;
        zzaav zzaavVarZzk = zzaaiVar.zzk();
        this.zzi = zzaavVarZzk;
        this.zze = new zzzv(zzaaiVar.zzf(), zzaavVarZzk, zzdbVarZzi);
        new zzaah(this);
        this.zzg = new CopyOnWriteArraySet();
        this.zzk = new zzs().zzM();
        this.zzp = -9223372036854775807L;
        this.zzq = -9223372036854775807L;
        this.zzr = -1;
        this.zzo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zzh zzC(@Nullable zzh zzhVar) {
        return (zzhVar == null || !zzhVar.zzf()) ? zzh.zza : zzhVar;
    }

    public final /* synthetic */ void zzA(long j) {
        this.zzq = j;
    }

    public final void zza(int i) {
        this.zzr = 1;
    }

    public final zzabr zzb(int i) {
        SparseArray sparseArray = this.zzc;
        if (zzeo.zza(sparseArray, 0)) {
            return (zzabr) sparseArray.get(0);
        }
        zzaak zzaakVar = new zzaak(this, this.zza, 0);
        this.zzg.add(zzaakVar);
        sparseArray.put(0, zzaakVar);
        return zzaakVar;
    }

    public final void zzc(Surface surface, zzeg zzegVar) {
        Pair pair = this.zzm;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((zzeg) this.zzm.second).equals(zzegVar)) {
            return;
        }
        this.zzm = Pair.create(surface, zzegVar);
        zzegVar.zza();
        zzegVar.zzb();
    }

    public final void zzd() {
        zzeg zzegVar = zzeg.zza;
        zzegVar.zza();
        zzegVar.zzb();
        this.zzm = null;
    }

    public final void zze() {
        this.zze.zza();
    }

    public final void zzf() {
        this.zze.zzb();
    }

    public final void zzg() {
        if (this.zzo == 2) {
            return;
        }
        zzdl zzdlVar = this.zzl;
        if (zzdlVar != null) {
            zzdlVar.zzl(null);
        }
        this.zzm = null;
        this.zzo = 2;
    }

    public final /* synthetic */ void zzh() {
        this.zzn--;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062 A[Catch: zzdi -> 0x0031, TRY_LEAVE, TryCatch #1 {zzdi -> 0x0031, blocks: (B:7:0x0010, B:9:0x0015, B:11:0x001b, B:14:0x0023, B:18:0x0034, B:20:0x003a, B:23:0x0041, B:28:0x0062), top: B:40:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean zzi(com.google.android.gms.internal.ads.zzu r11, int r12) throws com.google.android.gms.internal.ads.zzabq {
        /*
            r10 = this;
            int r12 = r10.zzo
            if (r12 != 0) goto L6
            r12 = 1
            goto L7
        L6:
            r12 = 0
        L7:
            com.google.android.gms.internal.ads.zzghc.zzh(r12)
            com.google.android.gms.internal.ads.zzh r12 = r11.zzE
            com.google.android.gms.internal.ads.zzh r12 = zzC(r12)
            int r0 = r12.zzd     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            r1 = 7
            if (r0 != r1) goto L34
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            r2 = 34
            if (r0 >= r2) goto L21
            boolean r0 = com.google.android.gms.internal.ads.zzdj.zzd()     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            if (r0 != 0) goto L23
        L21:
            r0 = r1
            goto L34
        L23:
            com.google.android.gms.internal.ads.zzg r12 = r12.zzd()     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            r0 = 6
            r12.zzc(r0)     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            com.google.android.gms.internal.ads.zzh r12 = r12.zzg()     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
        L2f:
            r2 = r12
            goto L65
        L31:
            r0 = move-exception
            r12 = r0
            goto L93
        L34:
            boolean r1 = com.google.android.gms.internal.ads.zzdj.zzc(r0)     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            if (r1 != 0) goto L5b
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            r2 = 29
            if (r1 >= r2) goto L41
            goto L5b
        L41:
            java.lang.String r12 = "PlaybackVidGraphWrapper"
            java.lang.String r1 = "Color transfer %d is not supported. Falling back to OpenGl tone mapping."
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            java.lang.String r2 = com.google.android.gms.internal.ads.zzeo.zza     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            java.util.Locale r2 = java.util.Locale.US     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            java.lang.String r0 = java.lang.String.format(r2, r1, r0)     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            com.google.android.gms.internal.ads.zzds.zzc(r12, r0)     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            com.google.android.gms.internal.ads.zzh r12 = com.google.android.gms.internal.ads.zzh.zza     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            goto L2f
        L5b:
            r1 = 2
            if (r0 == r1) goto L62
            r1 = 10
            if (r0 != r1) goto L2f
        L62:
            com.google.android.gms.internal.ads.zzh r12 = com.google.android.gms.internal.ads.zzh.zza     // Catch: com.google.android.gms.internal.ads.zzdi -> L31
            goto L2f
        L65:
            com.google.android.gms.internal.ads.zzdb r12 = r10.zzf
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            r9 = 0
            com.google.android.gms.internal.ads.zzdl r12 = r12.zzd(r0, r9)
            r10.zzl = r12
            com.google.android.gms.internal.ads.zzbr r0 = r10.zzb     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            android.content.Context r1 = r10.zza     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            com.google.android.gms.internal.ads.zzk r3 = com.google.android.gms.internal.ads.zzk.zzb     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            java.util.Objects.requireNonNull(r12)     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            com.google.android.gms.internal.ads.zzaaj r5 = new com.google.android.gms.internal.ads.zzaaj     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            r5.<init>()     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            r6 = 0
            r8 = 0
            r4 = r10
            r0.zza(r1, r2, r3, r4, r5, r6, r8)     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
            throw r9     // Catch: com.google.android.gms.internal.ads.zzbn -> L8b
        L8b:
            r0 = move-exception
            r12 = r0
            com.google.android.gms.internal.ads.zzabq r0 = new com.google.android.gms.internal.ads.zzabq
            r0.<init>(r12, r11)
            throw r0
        L93:
            com.google.android.gms.internal.ads.zzabq r0 = new com.google.android.gms.internal.ads.zzabq
            r0.<init>(r12, r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaaq.zzi(com.google.android.gms.internal.ads.zzu, int):boolean");
    }

    public final /* synthetic */ boolean zzj(boolean z) {
        return this.zze.zzh(false);
    }

    public final /* synthetic */ void zzk() {
        this.zze.zzi();
    }

    public final /* synthetic */ void zzl(long j, long j2) throws zzabq {
        this.zze.zzv(j, j2);
    }

    public final /* synthetic */ void zzm(boolean z) {
        if (this.zzo == 1) {
            this.zzn++;
            zzabr zzabrVar = this.zze;
            zzabrVar.zzg(z);
            while (this.zzj.zzc() > 1) {
                this.zzj.zzd();
            }
            if (this.zzj.zzc() == 1) {
                zzaap zzaapVar = (zzaap) this.zzj.zzd();
                zzaapVar.getClass();
                zzabrVar.zzs(1, this.zzk, zzaapVar.zza, zzaapVar.zzb, zzgjz.zzi());
            }
            this.zzp = -9223372036854775807L;
            this.zzq = -9223372036854775807L;
            zzdl zzdlVar = this.zzl;
            zzdlVar.getClass();
            zzdlVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaal
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzh();
                }
            });
        }
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zze.zzw(z);
    }

    public final /* synthetic */ void zzo() {
        this.zze.zzt();
    }

    public final /* synthetic */ void zzp(zzaar zzaarVar) {
        this.zze.zzl(zzaarVar);
    }

    public final /* synthetic */ void zzq(float f) {
        this.zzi.zzc(f);
        this.zze.zzm(f);
    }

    public final /* synthetic */ void zzr(int i) {
        this.zze.zzr(i);
    }

    public final /* synthetic */ boolean zzs() {
        int i = this.zzr;
        return i != -1 && i == 0;
    }

    public final /* synthetic */ boolean zzt() {
        return this.zzd;
    }

    public final /* synthetic */ long zzu() {
        return this.zzh;
    }

    public final /* synthetic */ zzaav zzv() {
        return this.zzi;
    }

    public final /* synthetic */ zzek zzw() {
        return this.zzj;
    }

    public final /* synthetic */ void zzx(zzek zzekVar) {
        this.zzj = zzekVar;
    }

    public final /* synthetic */ long zzy() {
        return this.zzp;
    }

    public final /* synthetic */ long zzz() {
        return this.zzq;
    }
}
