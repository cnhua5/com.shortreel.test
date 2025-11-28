package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes5.dex */
public final class zzaif implements zzacu {
    private static final byte[] zza;
    private static final zzu zzb;
    private long zzA;
    private long zzB;

    @Nullable
    private zzaie zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzacx zzI;
    private zzaeb[] zzJ;
    private zzaeb[] zzK;
    private boolean zzL;
    private long zzM;
    private final zzajt zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzef zzg;
    private final zzef zzh;
    private final zzef zzi;
    private final byte[] zzj;
    private final zzef zzk;
    private final zzaft zzl;
    private final zzef zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzfp zzp;
    private final zzacj zzq;
    private zzgjz zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;

    @Nullable
    private zzef zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        int i = zzaib.zza;
        zza = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        zzs zzsVar = new zzs();
        zzsVar.zzm("application/x-emsg");
        zzb = zzsVar.zzM();
    }

    @Deprecated
    public zzaif() {
        this(zzajt.zza, 32, null, null, zzgjz.zzi(), null);
    }

    private final void zzb() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:504:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0474  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzc(long r56) throws com.google.android.gms.internal.ads.zzas {
        /*
            Method dump skipped, instructions count: 1888
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaif.zzc(long):void");
    }

    private static int zzj(int i) throws zzas {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw zzas.zzb(sb.toString(), null);
    }

    private static void zzk(zzef zzefVar, int i, zzaiu zzaiuVar) throws zzas {
        zzefVar.zzh(i + 8);
        int iZzB = zzefVar.zzB();
        int i2 = zzahy.zza;
        if ((iZzB & 1) != 0) {
            throw zzas.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzB & 2) != 0;
        int iZzH = zzefVar.zzH();
        if (iZzH == 0) {
            Arrays.fill(zzaiuVar.zzl, 0, zzaiuVar.zze, false);
            return;
        }
        int i3 = zzaiuVar.zze;
        if (iZzH != i3) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzH).length() + 58 + String.valueOf(i3).length());
            sb.append("Senc sample count ");
            sb.append(iZzH);
            sb.append(" is different from fragment sample count");
            sb.append(i3);
            throw zzas.zzb(sb.toString(), null);
        }
        Arrays.fill(zzaiuVar.zzl, 0, iZzH, z);
        zzaiuVar.zza(zzefVar.zzd());
        zzef zzefVar2 = zzaiuVar.zzn;
        zzefVar.zzm(zzefVar2.zzi(), 0, zzefVar2.zze());
        zzefVar2.zzh(0);
        zzaiuVar.zzo = false;
    }

    private static Pair zzl(zzef zzefVar, long j) throws zzas {
        long jZzJ;
        long jZzJ2;
        zzef zzefVar2 = zzefVar;
        zzefVar2.zzh(8);
        int iZza = zzahy.zza(zzefVar2.zzB());
        zzefVar2.zzk(4);
        long jZzz = zzefVar2.zzz();
        if (iZza == 0) {
            jZzJ = zzefVar2.zzz();
            jZzJ2 = zzefVar2.zzz();
        } else {
            jZzJ = zzefVar2.zzJ();
            jZzJ2 = zzefVar2.zzJ();
        }
        long j2 = j + jZzJ2;
        long jZzt = zzeo.zzt(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
        zzefVar2.zzk(2);
        int iZzt = zzefVar2.zzt();
        int[] iArr = new int[iZzt];
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        long[] jArr3 = new long[iZzt];
        long j3 = j2;
        long j4 = jZzt;
        int i = 0;
        while (i < iZzt) {
            int iZzB = zzefVar2.zzB();
            if ((Integer.MIN_VALUE & iZzB) != 0) {
                throw zzas.zzb("Unhandled indirect reference", null);
            }
            long jZzz2 = zzefVar2.zzz();
            iArr[i] = iZzB & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            jZzJ += jZzz2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jZzt2 = zzeo.zzt(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
            jArr4[i] = jZzt2 - jArr5[i];
            zzefVar2.zzk(4);
            j3 += iArr[i];
            i++;
            zzefVar2 = zzefVar;
            iZzt = iZzt;
            j4 = jZzt2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jZzt), new zzaci(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0156  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzp zzm(java.util.List r19) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaif.zzm(java.util.List):com.google.android.gms.internal.ads.zzp");
    }

    private static final zzahz zzn(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzahz) sparseArray.valueAt(0);
        }
        zzahz zzahzVar = (zzahz) sparseArray.get(i);
        zzahzVar.getClass();
        return zzahzVar;
    }

    public final /* synthetic */ void zza(long j, zzef zzefVar) {
        zzach.zza(j, zzefVar, this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final boolean zzd(zzacv zzacvVar) throws IOException {
        zzadz zzadzVarZza = zzair.zza(zzacvVar);
        this.zzr = zzadzVarZza != null ? zzgjz.zzj(zzadzVarZza) : zzgjz.zzi();
        return zzadzVarZza == null;
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final /* synthetic */ List zze() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zzf(zzacx zzacxVar) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzacxVar = new zzajw(zzacxVar, this.zzc);
        }
        this.zzI = zzacxVar;
        zzb();
        zzaeb[] zzaebVarArr = new zzaeb[2];
        this.zzJ = zzaebVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzaebVarArr[0] = this.zzI.zzu(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        zzaeb[] zzaebVarArr2 = (zzaeb[]) zzeo.zzb(this.zzJ, i);
        this.zzJ = zzaebVarArr2;
        for (zzaeb zzaebVar : zzaebVarArr2) {
            zzaebVar.zzu(zzb);
        }
        List list = this.zze;
        this.zzK = new zzaeb[list.size()];
        while (i4 < this.zzK.length) {
            zzaeb zzaebVarZzu = this.zzI.zzu(i3, 3);
            zzaebVarZzu.zzu((zzu) list.get(i4));
            this.zzK[i4] = zzaebVarZzu;
            i4++;
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:508:0x009c, code lost:
    
        r10 = "video/avc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x00a4, code lost:
    
        if (r31.zzs != 3) goto L536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:510:0x00a6, code lost:
    
        r31.zzD = r2.zzf();
        r3 = r2.zzd.zza.zzg.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x00b8, code lost:
    
        if (java.util.Objects.equals(r3, "video/avc") != false) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x00ba, code lost:
    
        java.util.Objects.equals(r3, "video/hevc");
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x00bd, code lost:
    
        r31.zzG = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x00c3, code lost:
    
        if (r2.zzf >= r2.zzi) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x00c5, code lost:
    
        r32.zzf(r31.zzD);
        r1 = r2.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x00ce, code lost:
    
        if (r1 != null) goto L518;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x00d1, code lost:
    
        r3 = r2.zzb;
        r6 = r3.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x00d7, code lost:
    
        if (r1 == 0) goto L521;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x00d9, code lost:
    
        r6.zzk(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x00e2, code lost:
    
        if (r3.zzb(r2.zzf) == false) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x00e4, code lost:
    
        r6.zzk(r6.zzt() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x00f0, code lost:
    
        if (r2.zzh() != false) goto L527;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x00f2, code lost:
    
        r31.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x00f4, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x00fd, code lost:
    
        if (r2.zzd.zza.zzh != 1) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x00ff, code lost:
    
        r31.zzD -= 8;
        r32.zzf(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0116, code lost:
    
        if (androidx.media3.common.MimeTypes.AUDIO_AC4.equals(r2.zzd.zza.zzg.zzo) == false) goto L534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0118, code lost:
    
        r31.zzE = r2.zzi(r31.zzD, 7);
        r3 = r31.zzD;
        r12 = r31.zzk;
        com.google.android.gms.internal.ads.zzaby.zzc(r3, r12);
        r2.zza.zzz(r12, 7);
        r3 = r31.zzE + 7;
        r31.zzE = r3;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0134, code lost:
    
        r8 = 0;
        r3 = r2.zzi(r31.zzD, 0);
        r31.zzE = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x013d, code lost:
    
        r31.zzD += r3;
        r31.zzs = 4;
        r31.zzF = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x0146, code lost:
    
        r3 = r2.zzd.zza;
        r8 = r2.zza;
        r12 = r2.zzd();
        r14 = r3.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0152, code lost:
    
        if (r14 != 0) goto L542;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x0154, code lost:
    
        r3 = r31.zzE;
        r5 = r31.zzD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x0158, code lost:
    
        if (r3 >= r5) goto L925;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x015a, code lost:
    
        r31.zzE += r8.zzy(r32, r5 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x0166, code lost:
    
        r28 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x016a, code lost:
    
        r15 = r31.zzh;
        r4 = r15.zzi();
        r4[0] = 0;
        r4[1] = 0;
        r4[r17] = 0;
        r7 = 4 - r14;
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0180, code lost:
    
        if (r31.zzE >= r31.zzD) goto L933;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0182, code lost:
    
        r5 = r31.zzF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0184, code lost:
    
        if (r5 != 0) goto L934;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0189, code lost:
    
        if (r31.zzK.length > 0) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x018d, code lost:
    
        if (r31.zzG != false) goto L552;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x0190, code lost:
    
        r28 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x0192, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0194, code lost:
    
        r5 = com.google.android.gms.internal.ads.zzfl.zzb(r3.zzg);
        r28 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x01a3, code lost:
    
        if ((r14 + r5) <= (r31.zzD - r31.zzE)) goto L557;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x01a6, code lost:
    
        r32.zzc(r4, r7, r14 + r5);
        r15.zzh(0);
        r9 = r15.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x01b3, code lost:
    
        if (r9 < 0) goto L935;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x01b5, code lost:
    
        r31.zzF = r9 - r5;
        r9 = r31.zzg;
        r9.zzh(0);
        r8.zzz(r9, 4);
        r31.zzE += 4;
        r31.zzD += r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x01ce, code lost:
    
        if (r31.zzK.length <= 0) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x01d0, code lost:
    
        if (r5 <= 0) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x01d2, code lost:
    
        r9 = r3.zzg;
        r11 = r4[4];
        r2 = com.google.android.gms.internal.ads.zzfl.zza;
        r2 = r9.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x01de, code lost:
    
        if (java.util.Objects.equals(r2, r10) != false) goto L568;
     */
    /* JADX WARN: Code restructure failed: missing block: B:564:0x01e0, code lost:
    
        r17 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x01e8, code lost:
    
        if (com.google.android.gms.internal.ads.zzar.zze(r9.zzk, r10) == false) goto L567;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x01eb, code lost:
    
        r21 = r10;
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x01ef, code lost:
    
        r17 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x01f1, code lost:
    
        r21 = r10;
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x01f6, code lost:
    
        if ((r11 & 31) == 6) goto L579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x01fc, code lost:
    
        if (java.util.Objects.equals(r2, "video/hevc") != false) goto L577;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0204, code lost:
    
        if (com.google.android.gms.internal.ads.zzar.zze(r9.zzk, "video/hevc") == false) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0207, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x020f, code lost:
    
        if (((r11 & 126) >> 1) != 39) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0211, code lost:
    
        r2 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0214, code lost:
    
        r17 = r7;
        r21 = r10;
        r10 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x021a, code lost:
    
        r31.zzH = r2;
        r8.zzz(r15, r5);
        r31.zzE += r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0224, code lost:
    
        if (r5 <= 0) goto L930;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0228, code lost:
    
        if (r31.zzG != false) goto L931;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0231, code lost:
    
        if (com.google.android.gms.internal.ads.zzfl.zzc(r4, 4, r5, r3.zzg) == false) goto L932;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0233, code lost:
    
        r31.zzG = r19;
        r7 = r17;
        r10 = r21;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0241, code lost:
    
        r7 = r17;
        r10 = r21;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0249, code lost:
    
        r19 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0254, code lost:
    
        throw com.google.android.gms.internal.ads.zzas.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x0255, code lost:
    
        r28 = r2;
        r17 = r7;
        r21 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x025e, code lost:
    
        if (r31.zzH == false) goto L605;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0260, code lost:
    
        r2 = r31.zzi;
        r2.zza(r5);
        r32.zzc(r2.zzi(), 0, r31.zzF);
        r8.zzz(r2, r31.zzF);
        r5 = r31.zzF;
        r7 = com.google.android.gms.internal.ads.zzfl.zza(r2.zzi(), r2.zze());
        r2.zzh(0);
        r2.zzf(r7);
        r7 = r3.zzg.zzq;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x028d, code lost:
    
        if (r7 != (-1)) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x028f, code lost:
    
        r7 = r31.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x0295, code lost:
    
        if (r7.zzb() == 0) goto L602;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0297, code lost:
    
        r7.zza(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x029b, code lost:
    
        r9 = r31.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x02a1, code lost:
    
        if (r9.zzb() == r7) goto L602;
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x02a3, code lost:
    
        r9.zza(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:602:0x02a6, code lost:
    
        r7 = r31.zzp;
        r7.zzc(r12, r2);
        r20 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x02b3, code lost:
    
        if ((r28.zzg() & 4) == 0) goto L606;
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x02b5, code lost:
    
        r7.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x02b9, code lost:
    
        r20 = 4;
        r5 = r8.zzy(r32, r5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x02c0, code lost:
    
        r31.zzE += r5;
        r31.zzF -= r5;
        r7 = r17;
        r10 = r21;
        r2 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x02d5, code lost:
    
        r1 = r28.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:608:0x02db, code lost:
    
        if (r31.zzG != false) goto L610;
     */
    /* JADX WARN: Code restructure failed: missing block: B:609:0x02dd, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x02e0, code lost:
    
        r22 = r1;
        r1 = r28.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x02e6, code lost:
    
        if (r1 == null) goto L613;
     */
    /* JADX WARN: Code restructure failed: missing block: B:612:0x02e8, code lost:
    
        r25 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x02ed, code lost:
    
        r25 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x02ef, code lost:
    
        r8.zzx(r12, r22, r31.zzD, 0, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:615:0x02fc, code lost:
    
        r1 = r31.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:616:0x0302, code lost:
    
        if (r1.isEmpty() != false) goto L926;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0304, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzaid) r1.removeFirst();
        r2 = r31.zzy;
        r7 = r1.zzc;
        r31.zzy = r2 - r7;
        r2 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:618:0x0315, code lost:
    
        if (r1.zzb == false) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0317, code lost:
    
        r2 = r2 + r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0319, code lost:
    
        r4 = r2;
        r1 = r31.zzJ;
        r2 = r1.length;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x031e, code lost:
    
        if (r10 >= r2) goto L929;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0320, code lost:
    
        r1[r10].zzx(r4, 1, r7, r31.zzy, null);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:624:0x0330, code lost:
    
        if (r28.zzh() != false) goto L626;
     */
    /* JADX WARN: Code restructure failed: missing block: B:625:0x0332, code lost:
    
        r31.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:626:0x0335, code lost:
    
        r1 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:627:0x0336, code lost:
    
        r31.zzs = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:628:0x033a, code lost:
    
        return 0;
     */
    @Override // com.google.android.gms.internal.ads.zzacu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzg(com.google.android.gms.internal.ads.zzacv r32, com.google.android.gms.internal.ads.zzads r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2007
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaif.zzg(com.google.android.gms.internal.ads.zzacv, com.google.android.gms.internal.ads.zzads):int");
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zzh(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzaie) sparseArray.valueAt(i)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j2;
        this.zzn.clear();
        zzb();
    }

    public zzaif(zzajt zzajtVar, int i, @Nullable zzel zzelVar, @Nullable zzais zzaisVar, List list, @Nullable zzaeb zzaebVar) {
        this.zzc = zzajtVar;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzaft();
        this.zzm = new zzef(16);
        this.zzg = new zzef(zzfl.zza);
        this.zzh = new zzef(6);
        this.zzi = new zzef();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzef(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzgjz.zzi();
        this.zzA = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzI = zzacx.zza;
        this.zzJ = new zzaeb[0];
        this.zzK = new zzaeb[0];
        this.zzp = new zzfp(new zzfo() { // from class: com.google.android.gms.internal.ads.zzaic
            @Override // com.google.android.gms.internal.ads.zzfo
            public final /* synthetic */ void zza(long j, zzef zzefVar) {
                this.zza.zza(j, zzefVar);
            }
        });
        this.zzq = new zzacj();
        this.zzM = -1L;
    }
}
