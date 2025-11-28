package com.google.android.gms.internal.auth;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

/* loaded from: classes5.dex */
final class zzfz<T> implements zzgh<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhi.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfw zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzfk zzl;
    private final zzgy zzm;
    private final zzel zzn;
    private final zzgb zzo;
    private final zzfr zzp;

    private zzfz(int[] iArr, Object[] objArr, int i, int i2, zzfw zzfwVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzh = z;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzo = zzgbVar;
        this.zzl = zzfkVar;
        this.zzm = zzgyVar;
        this.zzn = zzelVar;
        this.zzg = zzfwVar;
        this.zzp = zzfrVar;
    }

    private static Field zzA(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        long jZzv = zzv(i) & 1048575;
        if (zzG(obj2, i)) {
            Object objZzf = zzhi.zzf(obj, jZzv);
            Object objZzf2 = zzhi.zzf(obj2, jZzv);
            if (objZzf != null && objZzf2 != null) {
                zzhi.zzp(obj, jZzv, zzez.zzg(objZzf, objZzf2));
                zzD(obj, i);
            } else if (objZzf2 != null) {
                zzhi.zzp(obj, jZzv, objZzf2);
                zzD(obj, i);
            }
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int iZzv = zzv(i);
        int i2 = this.zzc[i];
        long j = iZzv & 1048575;
        if (zzJ(obj2, i2, i)) {
            Object objZzf = zzJ(obj, i2, i) ? zzhi.zzf(obj, j) : null;
            Object objZzf2 = zzhi.zzf(obj2, j);
            if (objZzf != null && objZzf2 != null) {
                zzhi.zzp(obj, j, zzez.zzg(objZzf, objZzf2));
                zzE(obj, i2, i);
            } else if (objZzf2 != null) {
                zzhi.zzp(obj, j, objZzf2);
                zzE(obj, i2, i);
            }
        }
    }

    private final void zzD(Object obj, int i) {
        int iZzs = zzs(i);
        long j = 1048575 & iZzs;
        if (j == 1048575) {
            return;
        }
        zzhi.zzn(obj, j, (1 << (iZzs >>> 20)) | zzhi.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzhi.zzn(obj, zzs(i2) & 1048575, i);
    }

    private final boolean zzF(Object obj, Object obj2, int i) {
        return zzG(obj, i) == zzG(obj2, i);
    }

    private final boolean zzG(Object obj, int i) {
        int iZzs = zzs(i);
        long j = iZzs & 1048575;
        if (j != 1048575) {
            return (zzhi.zzc(obj, j) & (1 << (iZzs >>> 20))) != 0;
        }
        int iZzv = zzv(i);
        long j2 = iZzv & 1048575;
        switch (zzu(iZzv)) {
            case 0:
                return Double.doubleToRawLongBits(zzhi.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhi.zzb(obj, j2)) != 0;
            case 2:
                return zzhi.zzd(obj, j2) != 0;
            case 3:
                return zzhi.zzd(obj, j2) != 0;
            case 4:
                return zzhi.zzc(obj, j2) != 0;
            case 5:
                return zzhi.zzd(obj, j2) != 0;
            case 6:
                return zzhi.zzc(obj, j2) != 0;
            case 7:
                return zzhi.zzt(obj, j2);
            case 8:
                Object objZzf = zzhi.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzee) {
                    return !zzee.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhi.zzf(obj, j2) != null;
            case 10:
                return !zzee.zzb.equals(zzhi.zzf(obj, j2));
            case 11:
                return zzhi.zzc(obj, j2) != 0;
            case 12:
                return zzhi.zzc(obj, j2) != 0;
            case 13:
                return zzhi.zzc(obj, j2) != 0;
            case 14:
                return zzhi.zzd(obj, j2) != 0;
            case 15:
                return zzhi.zzc(obj, j2) != 0;
            case 16:
                return zzhi.zzd(obj, j2) != 0;
            case 17:
                return zzhi.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzH(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzG(obj, i) : (i3 & i4) != 0;
    }

    private static boolean zzI(Object obj, int i, zzgh zzghVar) {
        return zzghVar.zzi(zzhi.zzf(obj, i & 1048575));
    }

    private final boolean zzJ(Object obj, int i, int i2) {
        return zzhi.zzc(obj, (long) (zzs(i2) & 1048575)) == i;
    }

    public static zzgz zzc(Object obj) {
        zzeu zzeuVar = (zzeu) obj;
        zzgz zzgzVar = zzeuVar.zzc;
        if (zzgzVar != zzgz.zza()) {
            return zzgzVar;
        }
        zzgz zzgzVarZzc = zzgz.zzc();
        zzeuVar.zzc = zzgzVarZzc;
        return zzgzVarZzc;
    }

    public static zzfz zzj(Class cls, zzft zzftVar, zzgb zzgbVar, zzfk zzfkVar, zzgy zzgyVar, zzel zzelVar, zzfr zzfrVar) {
        if (zzftVar instanceof zzgg) {
            return zzk((zzgg) zzftVar, zzgbVar, zzfkVar, zzgyVar, zzelVar, zzfrVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:336:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x038c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.auth.zzfz zzk(com.google.android.gms.internal.auth.zzgg r34, com.google.android.gms.internal.auth.zzgb r35, com.google.android.gms.internal.auth.zzfk r36, com.google.android.gms.internal.auth.zzgy r37, com.google.android.gms.internal.auth.zzel r38, com.google.android.gms.internal.auth.zzfr r39) {
        /*
            Method dump skipped, instructions count: 995
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzfz.zzk(com.google.android.gms.internal.auth.zzgg, com.google.android.gms.internal.auth.zzgb, com.google.android.gms.internal.auth.zzfk, com.google.android.gms.internal.auth.zzgy, com.google.android.gms.internal.auth.zzel, com.google.android.gms.internal.auth.zzfr):com.google.android.gms.internal.auth.zzfz");
    }

    private static int zzl(Object obj, long j) {
        return ((Integer) zzhi.zzf(obj, j)).intValue();
    }

    private final int zzm(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzds zzdsVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzz = zzz(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((zzfq) object).zze()) {
            zzfq zzfqVarZzb = zzfq.zza().zzb();
            zzfr.zza(zzfqVarZzb, object);
            unsafe.putObject(obj, j, zzfqVarZzb);
        }
        throw null;
    }

    private final int zzn(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzds zzdsVar) throws IOException {
        Object object;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzdt.zzn(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzdt.zzb(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzdt.zzm(bArr, i, zzdsVar);
                unsafe.putObject(obj, j, Long.valueOf(zzdsVar.zzb));
                unsafe.putInt(obj, j2, i4);
                return iZzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzdt.zzj(bArr, i, zzdsVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzdsVar.zza));
                unsafe.putInt(obj, j2, i4);
                return iZzj;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzdt.zzn(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzdt.zzb(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzdt.zzm(bArr, i, zzdsVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzdsVar.zzb != 0));
                unsafe.putInt(obj, j2, i4);
                return iZzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzdt.zzj(bArr, i, zzdsVar);
                int i9 = zzdsVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzhm.zzd(bArr, iZzj2, iZzj2 + i9)) {
                        throw zzfa.zzb();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iZzj2, i9, zzez.zzb));
                    iZzj2 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZzd = zzdt.zzd(zzy(i8), bArr, i, i2, zzdsVar);
                object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, zzdsVar.zzc);
                } else {
                    unsafe.putObject(obj, j, zzez.zzg(object, zzdsVar.zzc));
                }
                unsafe.putInt(obj, j2, i4);
                return iZzd;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzdt.zza(bArr, i, zzdsVar);
                unsafe.putObject(obj, j, zzdsVar.zzc);
                unsafe.putInt(obj, j2, i4);
                return iZza;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzdt.zzj(bArr, i, zzdsVar);
                int i10 = zzdsVar.zza;
                zzex zzexVarZzx = zzx(i8);
                if (zzexVarZzx != null && !zzexVarZzx.zza()) {
                    zzc(obj).zzf(i3, Long.valueOf(i10));
                    return iZzj3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i10));
                unsafe.putInt(obj, j2, i4);
                return iZzj3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iZzj4 = zzdt.zzj(bArr, i, zzdsVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzei.zzb(zzdsVar.zza)));
                unsafe.putInt(obj, j2, i4);
                return iZzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzdt.zzm(bArr, i, zzdsVar);
                unsafe.putObject(obj, j, Long.valueOf(zzei.zzc(zzdsVar.zzb)));
                unsafe.putInt(obj, j2, i4);
                return iZzm3;
            case 68:
                if (i5 == 3) {
                    int iZzc = zzdt.zzc(zzy(i8), bArr, i, i2, (i3 & (-8)) | 4, zzdsVar);
                    object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, zzdsVar.zzc);
                    } else {
                        unsafe.putObject(obj, j, zzez.zzg(object, zzdsVar.zzc));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return iZzc;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:206:0x0080. Please report as an issue. */
    private final int zzo(Object obj, byte[] bArr, int i, int i2, zzds zzdsVar) throws IOException {
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        Object obj2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        zzfz<T> zzfzVar = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        int i13 = i2;
        zzds zzdsVar2 = zzdsVar;
        Unsafe unsafe2 = zzb;
        int i14 = -1;
        int iZzm = i;
        int i15 = -1;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1048575;
        while (iZzm < i13) {
            int iZzk = iZzm + 1;
            int i19 = bArr2[iZzm];
            if (i19 < 0) {
                iZzk = zzdt.zzk(i19, bArr2, iZzk, zzdsVar2);
                i19 = zzdsVar2.zza;
            }
            int i20 = iZzk;
            int i21 = i19 >>> 3;
            int i22 = i19 & 7;
            int iZzr = i21 > i15 ? zzfzVar.zzr(i21, i16 / 3) : zzfzVar.zzq(i21);
            if (iZzr == i14) {
                unsafe = unsafe2;
                i3 = i19;
                i4 = i14;
                i5 = i21;
                i6 = 0;
                obj2 = obj3;
            } else {
                int[] iArr = zzfzVar.zzc;
                int i23 = iArr[iZzr + 1];
                int iZzu = zzu(i23);
                int i24 = i19;
                int i25 = iZzr;
                long j = i23 & 1048575;
                if (iZzu <= 17) {
                    int i26 = iArr[i25 + 2];
                    int i27 = 1 << (i26 >>> 20);
                    int i28 = i26 & 1048575;
                    if (i28 != i18) {
                        int i29 = 1048575;
                        if (i18 != 1048575) {
                            unsafe2.putInt(obj3, i18, i17);
                            i29 = 1048575;
                        }
                        if (i28 != i29) {
                            i17 = unsafe2.getInt(obj3, i28);
                        }
                        i18 = i28;
                    }
                    switch (iZzu) {
                        case 0:
                            i12 = i25;
                            if (i22 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                zzhi.zzl(obj3, j, Double.longBitsToDouble(zzdt.zzn(bArr2, i20)));
                                iZzm = i20 + 8;
                                i17 |= i27;
                                i13 = i2;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 1:
                            i12 = i25;
                            if (i22 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                zzhi.zzm(obj3, j, Float.intBitsToFloat(zzdt.zzb(bArr2, i20)));
                                iZzm = i20 + 4;
                                i17 |= i27;
                                i13 = i2;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 2:
                        case 3:
                            i12 = i25;
                            if (i22 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                int iZzm2 = zzdt.zzm(bArr2, i20, zzdsVar2);
                                Unsafe unsafe3 = unsafe2;
                                Object obj4 = obj3;
                                unsafe3.putLong(obj4, j, zzdsVar2.zzb);
                                unsafe2 = unsafe3;
                                obj3 = obj4;
                                i17 |= i27;
                                iZzm = iZzm2;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                i13 = i2;
                                break;
                            }
                        case 4:
                        case 11:
                            i12 = i25;
                            if (i22 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                int iZzj = zzdt.zzj(bArr2, i20, zzdsVar2);
                                unsafe2.putInt(obj3, j, zzdsVar2.zza);
                                i17 |= i27;
                                i13 = i2;
                                iZzm = iZzj;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 5:
                        case 14:
                            i12 = i25;
                            if (i22 != 1) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj5 = obj3;
                                unsafe4.putLong(obj5, j, zzdt.zzn(bArr2, i20));
                                unsafe2 = unsafe4;
                                obj3 = obj5;
                                iZzm = i20 + 8;
                                i17 |= i27;
                                i13 = i2;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 6:
                        case 13:
                            i12 = i25;
                            if (i22 != 5) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                unsafe2.putInt(obj3, j, zzdt.zzb(bArr2, i20));
                                iZzm = i20 + 4;
                                i17 |= i27;
                                i13 = i2;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 7:
                            i12 = i25;
                            if (i22 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                iZzm = zzdt.zzm(bArr2, i20, zzdsVar2);
                                zzhi.zzk(obj3, j, zzdsVar2.zzb != 0);
                                i17 |= i27;
                                i13 = i2;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 8:
                            i12 = i25;
                            if (i22 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                iZzm = (536870912 & i23) == 0 ? zzdt.zzg(bArr2, i20, zzdsVar2) : zzdt.zzh(bArr2, i20, zzdsVar2);
                                unsafe2.putObject(obj3, j, zzdsVar2.zzc);
                                i17 |= i27;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 9:
                            i12 = i25;
                            if (i22 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                iZzm = zzdt.zzd(zzfzVar.zzy(i12), bArr2, i20, i13, zzdsVar2);
                                Object object = unsafe2.getObject(obj3, j);
                                if (object == null) {
                                    unsafe2.putObject(obj3, j, zzdsVar2.zzc);
                                } else {
                                    unsafe2.putObject(obj3, j, zzez.zzg(object, zzdsVar2.zzc));
                                }
                                i17 |= i27;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 10:
                            i12 = i25;
                            if (i22 != 2) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                iZzm = zzdt.zza(bArr2, i20, zzdsVar2);
                                unsafe2.putObject(obj3, j, zzdsVar2.zzc);
                                i17 |= i27;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 12:
                            i12 = i25;
                            if (i22 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                iZzm = zzdt.zzj(bArr2, i20, zzdsVar2);
                                unsafe2.putInt(obj3, j, zzdsVar2.zza);
                                i17 |= i27;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 15:
                            i12 = i25;
                            if (i22 != 0) {
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                iZzm = zzdt.zzj(bArr2, i20, zzdsVar2);
                                unsafe2.putInt(obj3, j, zzei.zzb(zzdsVar2.zza));
                                i17 |= i27;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        case 16:
                            if (i22 != 0) {
                                i12 = i25;
                                obj2 = obj3;
                                unsafe = unsafe2;
                                i5 = i21;
                                i6 = i12;
                                i4 = -1;
                                i3 = i24;
                                break;
                            } else {
                                int iZzm3 = zzdt.zzm(bArr2, i20, zzdsVar2);
                                Unsafe unsafe5 = unsafe2;
                                Object obj6 = obj3;
                                i12 = i25;
                                unsafe5.putLong(obj6, j, zzei.zzc(zzdsVar2.zzb));
                                unsafe2 = unsafe5;
                                obj3 = obj6;
                                i17 |= i27;
                                iZzm = iZzm3;
                                i15 = i21;
                                i16 = i12;
                                i14 = -1;
                                break;
                            }
                        default:
                            i12 = i25;
                            obj2 = obj3;
                            unsafe = unsafe2;
                            i5 = i21;
                            i6 = i12;
                            i4 = -1;
                            i3 = i24;
                            break;
                    }
                } else {
                    i6 = i25;
                    if (iZzu != 27) {
                        i7 = i20;
                        Unsafe unsafe6 = unsafe2;
                        if (iZzu <= 49) {
                            i8 = i17;
                            unsafe = unsafe6;
                            i4 = -1;
                            i10 = i18;
                            int iZzp = zzfzVar.zzp(obj, bArr, i7, i2, i24, i21, i22, i6, i23, iZzu, j, zzdsVar);
                            i9 = i24;
                            i11 = i21;
                            if (iZzp != i7) {
                                zzfzVar = this;
                                obj3 = obj;
                                zzdsVar2 = zzdsVar;
                                iZzm = iZzp;
                                i16 = i6;
                                i15 = i11;
                                i18 = i10;
                                i14 = i4;
                                i17 = i8;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i13 = i2;
                            } else {
                                obj2 = obj;
                                i20 = iZzp;
                                i5 = i11;
                                i3 = i9;
                            }
                        } else {
                            i8 = i17;
                            unsafe = unsafe6;
                            i4 = -1;
                            i9 = i24;
                            i10 = i18;
                            i11 = i21;
                            if (iZzu != 50) {
                                i5 = i11;
                                int iZzn = zzn(obj, bArr, i7, i2, i9, i5, i22, i23, iZzu, j, i6, zzdsVar);
                                obj2 = obj;
                                i3 = i9;
                                i6 = i6;
                                if (iZzn != i7) {
                                    zzfzVar = this;
                                    zzdsVar2 = zzdsVar;
                                    i15 = i5;
                                    iZzm = iZzn;
                                    i16 = i6;
                                    obj3 = obj2;
                                    i18 = i10;
                                    i14 = i4;
                                    i17 = i8;
                                    unsafe2 = unsafe;
                                    bArr2 = bArr;
                                    i13 = i2;
                                } else {
                                    i20 = iZzn;
                                }
                            } else if (i22 == 2) {
                                int iZzm4 = zzm(obj, bArr, i7, i2, i6, j, zzdsVar);
                                i6 = i6;
                                if (iZzm4 != i7) {
                                    zzfzVar = this;
                                    obj3 = obj;
                                    bArr2 = bArr;
                                    zzdsVar2 = zzdsVar;
                                    iZzm = iZzm4;
                                    i16 = i6;
                                    i15 = i11;
                                    i18 = i10;
                                    i14 = -1;
                                    i17 = i8;
                                    unsafe2 = unsafe;
                                    i13 = i2;
                                } else {
                                    obj2 = obj;
                                    i20 = iZzm4;
                                    i5 = i11;
                                    i3 = i9;
                                }
                            } else {
                                i6 = i6;
                                obj2 = obj;
                                i20 = i7;
                                i5 = i11;
                                i3 = i9;
                            }
                        }
                    } else if (i22 == 2) {
                        zzey zzeyVarZzd = (zzey) unsafe2.getObject(obj3, j);
                        if (!zzeyVarZzd.zzc()) {
                            int size = zzeyVarZzd.size();
                            zzeyVarZzd = zzeyVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj3, j, zzeyVarZzd);
                        }
                        int iZze = zzdt.zze(zzfzVar.zzy(i6), i24, bArr2, i20, i2, zzeyVarZzd, zzdsVar2);
                        bArr2 = bArr;
                        zzdsVar2 = zzdsVar;
                        iZzm = iZze;
                        i16 = i6;
                        unsafe2 = unsafe2;
                        i15 = i21;
                        i14 = -1;
                        obj3 = obj;
                        i13 = i2;
                    } else {
                        i7 = i20;
                        i10 = i18;
                        i8 = i17;
                        unsafe = unsafe2;
                        i11 = i21;
                        i4 = -1;
                        i9 = i24;
                        obj2 = obj;
                        i20 = i7;
                        i5 = i11;
                        i3 = i9;
                    }
                    i18 = i10;
                    i17 = i8;
                }
            }
            int iZzi = zzdt.zzi(i3, bArr, i20, i2, zzc(obj2), zzdsVar);
            bArr2 = bArr;
            zzdsVar2 = zzdsVar;
            i15 = i5;
            i16 = i6;
            obj3 = obj2;
            i14 = i4;
            unsafe2 = unsafe;
            i13 = i2;
            iZzm = iZzi;
            zzfzVar = this;
        }
        Object obj7 = obj3;
        Unsafe unsafe7 = unsafe2;
        int i30 = i13;
        int i31 = i18;
        int i32 = i17;
        if (i31 != 1048575) {
            unsafe7.putInt(obj7, i31, i32);
        }
        if (iZzm == i30) {
            return iZzm;
        }
        throw zzfa.zzd();
    }

    private final int zzp(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzds zzdsVar) throws IOException {
        int iZzl;
        Unsafe unsafe = zzb;
        zzey zzeyVarZzd = (zzey) unsafe.getObject(obj, j2);
        if (!zzeyVarZzd.zzc()) {
            int size = zzeyVarZzd.size();
            zzeyVarZzd = zzeyVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzeyVarZzd);
        }
        zzey zzeyVar = zzeyVarZzd;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzej zzejVar = (zzej) zzeyVar;
                    int iZzj = zzdt.zzj(bArr, i, zzdsVar);
                    int i8 = zzdsVar.zza + iZzj;
                    while (iZzj < i8) {
                        zzejVar.zze(Double.longBitsToDouble(zzdt.zzn(bArr, iZzj)));
                        iZzj += 8;
                    }
                    if (iZzj == i8) {
                        return iZzj;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 1) {
                    zzej zzejVar2 = (zzej) zzeyVar;
                    zzejVar2.zze(Double.longBitsToDouble(zzdt.zzn(bArr, i)));
                    int i9 = i + 8;
                    while (i9 < i2) {
                        int iZzj2 = zzdt.zzj(bArr, i9, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return i9;
                        }
                        zzejVar2.zze(Double.longBitsToDouble(zzdt.zzn(bArr, iZzj2)));
                        i9 = iZzj2 + 8;
                    }
                    return i9;
                }
                return i;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzeq zzeqVar = (zzeq) zzeyVar;
                    int iZzj3 = zzdt.zzj(bArr, i, zzdsVar);
                    int i10 = zzdsVar.zza + iZzj3;
                    while (iZzj3 < i10) {
                        zzeqVar.zze(Float.intBitsToFloat(zzdt.zzb(bArr, iZzj3)));
                        iZzj3 += 4;
                    }
                    if (iZzj3 == i10) {
                        return iZzj3;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 5) {
                    zzeq zzeqVar2 = (zzeq) zzeyVar;
                    zzeqVar2.zze(Float.intBitsToFloat(zzdt.zzb(bArr, i)));
                    int i11 = i + 4;
                    while (i11 < i2) {
                        int iZzj4 = zzdt.zzj(bArr, i11, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return i11;
                        }
                        zzeqVar2.zze(Float.intBitsToFloat(zzdt.zzb(bArr, iZzj4)));
                        i11 = iZzj4 + 4;
                    }
                    return i11;
                }
                return i;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzfl zzflVar = (zzfl) zzeyVar;
                    int iZzj5 = zzdt.zzj(bArr, i, zzdsVar);
                    int i12 = zzdsVar.zza + iZzj5;
                    while (iZzj5 < i12) {
                        iZzj5 = zzdt.zzm(bArr, iZzj5, zzdsVar);
                        zzflVar.zze(zzdsVar.zzb);
                    }
                    if (iZzj5 == i12) {
                        return iZzj5;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 0) {
                    zzfl zzflVar2 = (zzfl) zzeyVar;
                    int iZzm = zzdt.zzm(bArr, i, zzdsVar);
                    zzflVar2.zze(zzdsVar.zzb);
                    while (iZzm < i2) {
                        int iZzj6 = zzdt.zzj(bArr, iZzm, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzdt.zzm(bArr, iZzj6, zzdsVar);
                        zzflVar2.zze(zzdsVar.zzb);
                    }
                    return iZzm;
                }
                return i;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzdt.zzf(bArr, i, zzeyVar, zzdsVar);
                }
                if (i5 == 0) {
                    return zzdt.zzl(i3, bArr, i, i2, zzeyVar, zzdsVar);
                }
                return i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzfl zzflVar3 = (zzfl) zzeyVar;
                    int iZzj7 = zzdt.zzj(bArr, i, zzdsVar);
                    int i13 = zzdsVar.zza + iZzj7;
                    while (iZzj7 < i13) {
                        zzflVar3.zze(zzdt.zzn(bArr, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i13) {
                        return iZzj7;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 1) {
                    zzfl zzflVar4 = (zzfl) zzeyVar;
                    zzflVar4.zze(zzdt.zzn(bArr, i));
                    int i14 = i + 8;
                    while (i14 < i2) {
                        int iZzj8 = zzdt.zzj(bArr, i14, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return i14;
                        }
                        zzflVar4.zze(zzdt.zzn(bArr, iZzj8));
                        i14 = iZzj8 + 8;
                    }
                    return i14;
                }
                return i;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzev zzevVar = (zzev) zzeyVar;
                    int iZzj9 = zzdt.zzj(bArr, i, zzdsVar);
                    int i15 = zzdsVar.zza + iZzj9;
                    while (iZzj9 < i15) {
                        zzevVar.zze(zzdt.zzb(bArr, iZzj9));
                        iZzj9 += 4;
                    }
                    if (iZzj9 == i15) {
                        return iZzj9;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 5) {
                    zzev zzevVar2 = (zzev) zzeyVar;
                    zzevVar2.zze(zzdt.zzb(bArr, i));
                    int i16 = i + 4;
                    while (i16 < i2) {
                        int iZzj10 = zzdt.zzj(bArr, i16, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return i16;
                        }
                        zzevVar2.zze(zzdt.zzb(bArr, iZzj10));
                        i16 = iZzj10 + 4;
                    }
                    return i16;
                }
                return i;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzdu zzduVar = (zzdu) zzeyVar;
                    int iZzj11 = zzdt.zzj(bArr, i, zzdsVar);
                    int i17 = zzdsVar.zza + iZzj11;
                    while (iZzj11 < i17) {
                        iZzj11 = zzdt.zzm(bArr, iZzj11, zzdsVar);
                        zzduVar.zze(zzdsVar.zzb != 0);
                    }
                    if (iZzj11 == i17) {
                        return iZzj11;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 0) {
                    zzdu zzduVar2 = (zzdu) zzeyVar;
                    int iZzm2 = zzdt.zzm(bArr, i, zzdsVar);
                    zzduVar2.zze(zzdsVar.zzb != 0);
                    while (iZzm2 < i2) {
                        int iZzj12 = zzdt.zzj(bArr, iZzm2, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzdt.zzm(bArr, iZzj12, zzdsVar);
                        zzduVar2.zze(zzdsVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return i;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZzj13 = zzdt.zzj(bArr, i, zzdsVar);
                        int i18 = zzdsVar.zza;
                        if (i18 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i18 == 0) {
                            zzeyVar.add("");
                        } else {
                            zzeyVar.add(new String(bArr, iZzj13, i18, zzez.zzb));
                            iZzj13 += i18;
                        }
                        while (iZzj13 < i2) {
                            int iZzj14 = zzdt.zzj(bArr, iZzj13, zzdsVar);
                            if (i3 != zzdsVar.zza) {
                                return iZzj13;
                            }
                            iZzj13 = zzdt.zzj(bArr, iZzj14, zzdsVar);
                            int i19 = zzdsVar.zza;
                            if (i19 < 0) {
                                throw zzfa.zzc();
                            }
                            if (i19 == 0) {
                                zzeyVar.add("");
                            } else {
                                zzeyVar.add(new String(bArr, iZzj13, i19, zzez.zzb));
                                iZzj13 += i19;
                            }
                        }
                        return iZzj13;
                    }
                    int iZzj15 = zzdt.zzj(bArr, i, zzdsVar);
                    int i20 = zzdsVar.zza;
                    if (i20 < 0) {
                        throw zzfa.zzc();
                    }
                    if (i20 == 0) {
                        zzeyVar.add("");
                    } else {
                        int i21 = iZzj15 + i20;
                        if (!zzhm.zzd(bArr, iZzj15, i21)) {
                            throw zzfa.zzb();
                        }
                        zzeyVar.add(new String(bArr, iZzj15, i20, zzez.zzb));
                        iZzj15 = i21;
                    }
                    while (iZzj15 < i2) {
                        int iZzj16 = zzdt.zzj(bArr, iZzj15, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return iZzj15;
                        }
                        iZzj15 = zzdt.zzj(bArr, iZzj16, zzdsVar);
                        int i22 = zzdsVar.zza;
                        if (i22 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i22 == 0) {
                            zzeyVar.add("");
                        } else {
                            int i23 = iZzj15 + i22;
                            if (!zzhm.zzd(bArr, iZzj15, i23)) {
                                throw zzfa.zzb();
                            }
                            zzeyVar.add(new String(bArr, iZzj15, i22, zzez.zzb));
                            iZzj15 = i23;
                        }
                    }
                    return iZzj15;
                }
                return i;
            case 27:
                if (i5 == 2) {
                    return zzdt.zze(zzy(i6), i3, bArr, i, i2, zzeyVar, zzdsVar);
                }
                return i;
            case 28:
                if (i5 == 2) {
                    int iZzj17 = zzdt.zzj(bArr, i, zzdsVar);
                    int i24 = zzdsVar.zza;
                    if (i24 < 0) {
                        throw zzfa.zzc();
                    }
                    if (i24 > bArr.length - iZzj17) {
                        throw zzfa.zzf();
                    }
                    if (i24 == 0) {
                        zzeyVar.add(zzee.zzb);
                    } else {
                        zzeyVar.add(zzee.zzk(bArr, iZzj17, i24));
                        iZzj17 += i24;
                    }
                    while (iZzj17 < i2) {
                        int iZzj18 = zzdt.zzj(bArr, iZzj17, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzdt.zzj(bArr, iZzj18, zzdsVar);
                        int i25 = zzdsVar.zza;
                        if (i25 < 0) {
                            throw zzfa.zzc();
                        }
                        if (i25 > bArr.length - iZzj17) {
                            throw zzfa.zzf();
                        }
                        if (i25 == 0) {
                            zzeyVar.add(zzee.zzb);
                        } else {
                            zzeyVar.add(zzee.zzk(bArr, iZzj17, i25));
                            iZzj17 += i25;
                        }
                    }
                    return iZzj17;
                }
                return i;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZzl = zzdt.zzl(i3, bArr, i, i2, zzeyVar, zzdsVar);
                    }
                    return i;
                }
                iZzl = zzdt.zzf(bArr, i, zzeyVar, zzdsVar);
                zzeu zzeuVar = (zzeu) obj;
                zzgz zzgzVar = zzeuVar.zzc;
                if (zzgzVar == zzgz.zza()) {
                    zzgzVar = null;
                }
                Object objZzd = zzgj.zzd(i4, zzeyVar, zzx(i6), zzgzVar, this.zzm);
                if (objZzd == null) {
                    return iZzl;
                }
                zzeuVar.zzc = (zzgz) objZzd;
                return iZzl;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzev zzevVar3 = (zzev) zzeyVar;
                    int iZzj19 = zzdt.zzj(bArr, i, zzdsVar);
                    int i26 = zzdsVar.zza + iZzj19;
                    while (iZzj19 < i26) {
                        iZzj19 = zzdt.zzj(bArr, iZzj19, zzdsVar);
                        zzevVar3.zze(zzei.zzb(zzdsVar.zza));
                    }
                    if (iZzj19 == i26) {
                        return iZzj19;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 0) {
                    zzev zzevVar4 = (zzev) zzeyVar;
                    int iZzj20 = zzdt.zzj(bArr, i, zzdsVar);
                    zzevVar4.zze(zzei.zzb(zzdsVar.zza));
                    while (iZzj20 < i2) {
                        int iZzj21 = zzdt.zzj(bArr, iZzj20, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return iZzj20;
                        }
                        iZzj20 = zzdt.zzj(bArr, iZzj21, zzdsVar);
                        zzevVar4.zze(zzei.zzb(zzdsVar.zza));
                    }
                    return iZzj20;
                }
                return i;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzfl zzflVar5 = (zzfl) zzeyVar;
                    int iZzj22 = zzdt.zzj(bArr, i, zzdsVar);
                    int i27 = zzdsVar.zza + iZzj22;
                    while (iZzj22 < i27) {
                        iZzj22 = zzdt.zzm(bArr, iZzj22, zzdsVar);
                        zzflVar5.zze(zzei.zzc(zzdsVar.zzb));
                    }
                    if (iZzj22 == i27) {
                        return iZzj22;
                    }
                    throw zzfa.zzf();
                }
                if (i5 == 0) {
                    zzfl zzflVar6 = (zzfl) zzeyVar;
                    int iZzm3 = zzdt.zzm(bArr, i, zzdsVar);
                    zzflVar6.zze(zzei.zzc(zzdsVar.zzb));
                    while (iZzm3 < i2) {
                        int iZzj23 = zzdt.zzj(bArr, iZzm3, zzdsVar);
                        if (i3 != zzdsVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzdt.zzm(bArr, iZzj23, zzdsVar);
                        zzflVar6.zze(zzei.zzc(zzdsVar.zzb));
                    }
                    return iZzm3;
                }
                return i;
            default:
                if (i5 == 3) {
                    zzgh zzghVarZzy = zzy(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iZzc = zzdt.zzc(zzghVarZzy, bArr, i, i2, i28, zzdsVar);
                    zzgh zzghVar = zzghVarZzy;
                    zzds zzdsVar2 = zzdsVar;
                    zzeyVar.add(zzdsVar2.zzc);
                    while (iZzc < i2) {
                        int iZzj24 = zzdt.zzj(bArr, iZzc, zzdsVar2);
                        if (i3 != zzdsVar2.zza) {
                            return iZzc;
                        }
                        zzgh zzghVar2 = zzghVar;
                        zzds zzdsVar3 = zzdsVar2;
                        iZzc = zzdt.zzc(zzghVar2, bArr, iZzj24, i2, i28, zzdsVar3);
                        zzeyVar.add(zzdsVar3.zzc);
                        zzghVar = zzghVar2;
                        zzdsVar2 = zzdsVar3;
                    }
                    return iZzc;
                }
                return i;
        }
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzt(i, 0);
    }

    private final int zzr(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzt(i, i2);
    }

    private final int zzs(int i) {
        return this.zzc[i + 2];
    }

    private final int zzt(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzu(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzv(int i) {
        return this.zzc[i + 1];
    }

    private static long zzw(Object obj, long j) {
        return ((Long) zzhi.zzf(obj, j)).longValue();
    }

    private final zzex zzx(int i) {
        int i2 = i / 3;
        return (zzex) this.zzd[i2 + i2 + 1];
    }

    private final zzgh zzy(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgh zzghVar = (zzgh) this.zzd[i3];
        if (zzghVar != null) {
            return zzghVar;
        }
        zzgh zzghVarZzb = zzge.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzghVarZzb;
        return zzghVarZzb;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final int zza(Object obj) {
        int i;
        int iZzc;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzv = zzv(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzv;
            int iHashCode = 37;
            switch (zzu(iZzv)) {
                case 0:
                    i = i2 * 53;
                    iZzc = zzez.zzc(Double.doubleToLongBits(zzhi.zza(obj, j)));
                    i2 = i + iZzc;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzc = Float.floatToIntBits(zzhi.zzb(obj, j));
                    i2 = i + iZzc;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzc = zzez.zzc(zzhi.zzd(obj, j));
                    i2 = i + iZzc;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzc = zzez.zzc(zzhi.zzd(obj, j));
                    i2 = i + iZzc;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzc = zzhi.zzc(obj, j);
                    i2 = i + iZzc;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzc = zzez.zzc(zzhi.zzd(obj, j));
                    i2 = i + iZzc;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzc = zzhi.zzc(obj, j);
                    i2 = i + iZzc;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzc = zzez.zza(zzhi.zzt(obj, j));
                    i2 = i + iZzc;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzc = ((String) zzhi.zzf(obj, j)).hashCode();
                    i2 = i + iZzc;
                    break;
                case 9:
                    Object objZzf = zzhi.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzc = zzhi.zzf(obj, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzc = zzhi.zzc(obj, j);
                    i2 = i + iZzc;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzc = zzhi.zzc(obj, j);
                    i2 = i + iZzc;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzc = zzhi.zzc(obj, j);
                    i2 = i + iZzc;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzc = zzez.zzc(zzhi.zzd(obj, j));
                    i2 = i + iZzc;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzc = zzhi.zzc(obj, j);
                    i2 = i + iZzc;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzc = zzez.zzc(zzhi.zzd(obj, j));
                    i2 = i + iZzc;
                    break;
                case 17:
                    Object objZzf2 = zzhi.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZzc = zzhi.zzf(obj, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzc = zzhi.zzf(obj, j).hashCode();
                    i2 = i + iZzc;
                    break;
                case 51:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zzc(Double.doubleToLongBits(((Double) zzhi.zzf(obj, j)).doubleValue()));
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = Float.floatToIntBits(((Float) zzhi.zzf(obj, j)).floatValue());
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zzc(zzw(obj, j));
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zzc(zzw(obj, j));
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(obj, j);
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zzc(zzw(obj, j));
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(obj, j);
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zza(((Boolean) zzhi.zzf(obj, j)).booleanValue());
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = ((String) zzhi.zzf(obj, j)).hashCode();
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzhi.zzf(obj, j).hashCode();
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzhi.zzf(obj, j).hashCode();
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(obj, j);
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(obj, j);
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(obj, j);
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zzc(zzw(obj, j));
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzl(obj, j);
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzez.zzc(zzw(obj, j));
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzJ(obj, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzhi.zzf(obj, j).hashCode();
                        i2 = i + iZzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return (i2 * 53) + this.zzm.zza(obj).hashCode();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:266:0x0088. Please report as an issue. */
    public final int zzb(Object obj, byte[] bArr, int i, int i2, int i3, zzds zzdsVar) throws IOException {
        int i4;
        zzfz<T> zzfzVar;
        Unsafe unsafe;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        byte[] bArr2;
        int i10;
        Unsafe unsafe2;
        int i11;
        zzds zzdsVar2;
        int iZzj;
        int i12;
        int i13;
        zzds zzdsVar3;
        int i14;
        Object obj3;
        Unsafe unsafe3;
        byte[] bArr3;
        zzds zzdsVar4;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        zzfz<T> zzfzVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        zzds zzdsVar5 = zzdsVar;
        Unsafe unsafe4 = zzb;
        int i21 = -1;
        int i22 = i;
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int iZzr = 0;
        int i26 = 1048575;
        while (true) {
            if (i22 < i20) {
                int iZzk = i22 + 1;
                int i27 = bArr4[i22];
                if (i27 < 0) {
                    iZzk = zzdt.zzk(i27, bArr4, iZzk, zzdsVar5);
                    i27 = zzdsVar5.zza;
                }
                int i28 = i27;
                int i29 = iZzk;
                int i30 = i28 >>> 3;
                int i31 = i28 & 7;
                iZzr = i30 > i23 ? zzfzVar2.zzr(i30, iZzr / 3) : zzfzVar2.zzq(i30);
                if (iZzr == i21) {
                    i4 = i3;
                    zzfzVar = zzfzVar2;
                    i6 = i29;
                    i7 = i30;
                    unsafe = unsafe4;
                    i8 = i21;
                    i24 = i28;
                    iZzr = 0;
                    i5 = 1048575;
                    obj2 = obj4;
                } else {
                    int[] iArr = zzfzVar2.zzc;
                    int i32 = iArr[iZzr + 1];
                    int iZzu = zzu(i32);
                    int i33 = i28;
                    long j = i32 & 1048575;
                    if (iZzu <= 17) {
                        int i34 = iArr[iZzr + 2];
                        int i35 = 1 << (i34 >>> 20);
                        int i36 = i34 & 1048575;
                        if (i36 != i26) {
                            i9 = 1048575;
                            if (i26 != 1048575) {
                                unsafe4.putInt(obj4, i26, i25);
                            }
                            i26 = i36;
                            i25 = unsafe4.getInt(obj4, i36);
                        } else {
                            i9 = 1048575;
                        }
                        switch (iZzu) {
                            case 0:
                                bArr3 = bArr;
                                i10 = i9;
                                zzdsVar4 = zzdsVar;
                                obj3 = obj4;
                                unsafe3 = unsafe4;
                                i11 = i29;
                                i7 = i30;
                                if (i31 == 1) {
                                    zzhi.zzl(obj3, j, Double.longBitsToDouble(zzdt.zzn(bArr3, i11)));
                                    i22 = i11 + 8;
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe3;
                                    bArr4 = bArr3;
                                    zzdsVar5 = zzdsVar4;
                                    obj4 = obj3;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    break;
                                } else {
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 1:
                                bArr3 = bArr;
                                i10 = i9;
                                zzdsVar4 = zzdsVar;
                                obj3 = obj4;
                                unsafe3 = unsafe4;
                                i11 = i29;
                                i7 = i30;
                                if (i31 == 5) {
                                    zzhi.zzm(obj3, j, Float.intBitsToFloat(zzdt.zzb(bArr3, i11)));
                                    i22 = i11 + 4;
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe3;
                                    bArr4 = bArr3;
                                    zzdsVar5 = zzdsVar4;
                                    obj4 = obj3;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    break;
                                } else {
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 2:
                            case 3:
                                bArr3 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i11 = i29;
                                i7 = i30;
                                zzdsVar4 = zzdsVar;
                                if (i31 == 0) {
                                    int iZzm = zzdt.zzm(bArr3, i11, zzdsVar4);
                                    unsafe2.putLong(obj, j, zzdsVar4.zzb);
                                    obj3 = obj;
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe2;
                                    i22 = iZzm;
                                    bArr4 = bArr3;
                                    zzdsVar5 = zzdsVar4;
                                    obj4 = obj3;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i11 = i29;
                                i7 = i30;
                                zzdsVar2 = zzdsVar;
                                if (i31 == 0) {
                                    iZzj = zzdt.zzj(bArr2, i11, zzdsVar2);
                                    unsafe2.putInt(obj4, j, zzdsVar2.zza);
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe2;
                                    zzdsVar5 = zzdsVar2;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i7 = i30;
                                zzdsVar2 = zzdsVar;
                                if (i31 == 1) {
                                    Object obj5 = obj4;
                                    unsafe2.putLong(obj5, j, zzdt.zzn(bArr2, i29));
                                    unsafe2 = unsafe2;
                                    obj4 = obj5;
                                    iZzj = i29 + 8;
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe2;
                                    zzdsVar5 = zzdsVar2;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    i11 = i29;
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar2 = zzdsVar;
                                if (i31 == 5) {
                                    unsafe2.putInt(obj4, j, zzdt.zzb(bArr2, i12));
                                    iZzj = i12 + 4;
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe2;
                                    zzdsVar5 = zzdsVar2;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar2 = zzdsVar;
                                if (i31 == 0) {
                                    iZzj = zzdt.zzm(bArr2, i12, zzdsVar2);
                                    i33 = i33;
                                    zzhi.zzk(obj4, j, zzdsVar2.zzb != 0);
                                    i25 |= i35;
                                    i20 = i2;
                                    unsafe4 = unsafe2;
                                    zzdsVar5 = zzdsVar2;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    i33 = i33;
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i13 = i33;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar3 = zzdsVar;
                                if (i31 == 2) {
                                    iZzj = (536870912 & i32) == 0 ? zzdt.zzg(bArr2, i12, zzdsVar3) : zzdt.zzh(bArr2, i12, zzdsVar3);
                                    unsafe2.putObject(obj4, j, zzdsVar3.zzc);
                                    i25 |= i35;
                                    i20 = i2;
                                    i24 = i13;
                                    zzdsVar5 = zzdsVar3;
                                    i23 = i7;
                                    i21 = -1;
                                    unsafe4 = unsafe2;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i33 = i13;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 9:
                                bArr2 = bArr;
                                i14 = i2;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i13 = i33;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar3 = zzdsVar;
                                if (i31 == 2) {
                                    iZzj = zzdt.zzd(zzfzVar2.zzy(iZzr), bArr2, i12, i14, zzdsVar3);
                                    if ((i25 & i35) == 0) {
                                        unsafe2.putObject(obj4, j, zzdsVar3.zzc);
                                    } else {
                                        unsafe2.putObject(obj4, j, zzez.zzg(unsafe2.getObject(obj4, j), zzdsVar3.zzc));
                                    }
                                    i25 |= i35;
                                    i24 = i13;
                                    i20 = i14;
                                    zzdsVar5 = zzdsVar3;
                                    i23 = i7;
                                    i21 = -1;
                                    unsafe4 = unsafe2;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i33 = i13;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 10:
                                bArr2 = bArr;
                                i14 = i2;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i13 = i33;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar3 = zzdsVar;
                                if (i31 == 2) {
                                    iZzj = zzdt.zza(bArr2, i12, zzdsVar3);
                                    unsafe2.putObject(obj4, j, zzdsVar3.zzc);
                                    i25 |= i35;
                                    i24 = i13;
                                    i20 = i14;
                                    zzdsVar5 = zzdsVar3;
                                    i23 = i7;
                                    i21 = -1;
                                    unsafe4 = unsafe2;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i33 = i13;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 12:
                                bArr2 = bArr;
                                i14 = i2;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar3 = zzdsVar;
                                if (i31 != 0) {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                } else {
                                    iZzj = zzdt.zzj(bArr2, i12, zzdsVar3);
                                    int i37 = zzdsVar3.zza;
                                    zzex zzexVarZzx = zzfzVar2.zzx(iZzr);
                                    if (zzexVarZzx == null || zzexVarZzx.zza()) {
                                        i13 = i33;
                                        unsafe2.putInt(obj4, j, i37);
                                        i25 |= i35;
                                        i24 = i13;
                                        i20 = i14;
                                        zzdsVar5 = zzdsVar3;
                                        i23 = i7;
                                        i21 = -1;
                                        unsafe4 = unsafe2;
                                        i22 = iZzj;
                                        bArr4 = bArr2;
                                        break;
                                    } else {
                                        i13 = i33;
                                        zzc(obj4).zzf(i13, Long.valueOf(i37));
                                        i24 = i13;
                                        i20 = i14;
                                        zzdsVar5 = zzdsVar3;
                                        i23 = i7;
                                        i21 = -1;
                                        unsafe4 = unsafe2;
                                        i22 = iZzj;
                                        bArr4 = bArr2;
                                    }
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i10 = i9;
                                unsafe2 = unsafe4;
                                i12 = i29;
                                i7 = i30;
                                zzdsVar2 = zzdsVar;
                                if (i31 == 0) {
                                    iZzj = zzdt.zzj(bArr2, i12, zzdsVar2);
                                    unsafe2.putInt(obj4, j, zzei.zzb(zzdsVar2.zza));
                                    i25 |= i35;
                                    unsafe4 = unsafe2;
                                    i20 = i2;
                                    zzdsVar5 = zzdsVar2;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe2;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            case 16:
                                i10 = i9;
                                i12 = i29;
                                i7 = i30;
                                if (i31 == 0) {
                                    int iZzm2 = zzdt.zzm(bArr, i12, zzdsVar);
                                    Object obj6 = obj4;
                                    Unsafe unsafe5 = unsafe4;
                                    unsafe5.putLong(obj6, j, zzei.zzc(zzdsVar.zzb));
                                    obj4 = obj6;
                                    i25 |= i35;
                                    unsafe4 = unsafe5;
                                    i22 = iZzm2;
                                    bArr4 = bArr;
                                    i20 = i2;
                                    zzdsVar5 = zzdsVar;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    break;
                                } else {
                                    obj3 = obj4;
                                    unsafe3 = unsafe4;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                            default:
                                if (i31 == 3) {
                                    i7 = i30;
                                    iZzj = zzdt.zzc(zzfzVar2.zzy(iZzr), bArr, i29, i2, (i30 << 3) | 4, zzdsVar);
                                    bArr2 = bArr;
                                    if ((i25 & i35) == 0) {
                                        unsafe4.putObject(obj4, j, zzdsVar.zzc);
                                    } else {
                                        unsafe4.putObject(obj4, j, zzez.zzg(unsafe4.getObject(obj4, j), zzdsVar.zzc));
                                    }
                                    i25 |= i35;
                                    zzdsVar5 = zzdsVar;
                                    i20 = i2;
                                    i24 = i33;
                                    i23 = i7;
                                    i21 = -1;
                                    i22 = iZzj;
                                    bArr4 = bArr2;
                                    break;
                                } else {
                                    i10 = i9;
                                    i12 = i29;
                                    i7 = i30;
                                    obj3 = obj4;
                                    unsafe3 = unsafe4;
                                    i11 = i12;
                                    i4 = i3;
                                    zzfzVar = zzfzVar2;
                                    i6 = i11;
                                    obj2 = obj3;
                                    i24 = i33;
                                    i5 = i10;
                                    i8 = -1;
                                    unsafe = unsafe3;
                                    break;
                                }
                        }
                    } else {
                        obj3 = obj4;
                        Unsafe unsafe6 = unsafe4;
                        i7 = i30;
                        if (iZzu == 27) {
                            if (i31 == 2) {
                                zzey zzeyVarZzd = (zzey) unsafe6.getObject(obj3, j);
                                if (!zzeyVarZzd.zzc()) {
                                    int size = zzeyVarZzd.size();
                                    zzeyVarZzd = zzeyVarZzd.zzd(size == 0 ? 10 : size + size);
                                    unsafe6.putObject(obj3, j, zzeyVarZzd);
                                }
                                unsafe4 = unsafe6;
                                int iZze = zzdt.zze(zzfzVar2.zzy(iZzr), i33, bArr, i29, i2, zzeyVarZzd, zzdsVar);
                                bArr4 = bArr;
                                i20 = i2;
                                zzdsVar5 = zzdsVar;
                                i22 = iZze;
                                obj4 = obj3;
                                i24 = i33;
                                i23 = i7;
                                i21 = -1;
                            } else {
                                i15 = i29;
                                i16 = i26;
                                i17 = i25;
                                i18 = iZzr;
                                i19 = i33;
                                i5 = 1048575;
                                i8 = -1;
                                unsafe = unsafe6;
                            }
                        } else if (iZzu <= 49) {
                            int i38 = i26;
                            i17 = i25;
                            i5 = 1048575;
                            i8 = -1;
                            unsafe = unsafe6;
                            int iZzp = zzfzVar2.zzp(obj3, bArr, i29, i2, i33, i7, i31, iZzr, i32, iZzu, j, zzdsVar);
                            i18 = iZzr;
                            if (iZzp != i29) {
                                zzfzVar2 = this;
                                obj4 = obj;
                                bArr4 = bArr;
                                i26 = i38;
                                i20 = i2;
                                i22 = iZzp;
                                i24 = i33;
                                iZzr = i18;
                                i25 = i17;
                                unsafe4 = unsafe;
                                i21 = i8;
                                i23 = i7;
                                zzdsVar5 = zzdsVar;
                            } else {
                                zzfzVar = this;
                                obj2 = obj;
                                i26 = i38;
                                i6 = iZzp;
                                i24 = i33;
                                iZzr = i18;
                                i25 = i17;
                                i4 = i3;
                            }
                        } else {
                            i15 = i29;
                            i16 = i26;
                            i17 = i25;
                            i18 = iZzr;
                            i5 = 1048575;
                            i8 = -1;
                            i19 = i33;
                            unsafe = unsafe6;
                            if (iZzu != 50) {
                                i24 = i19;
                                int iZzn = zzn(obj, bArr, i15, i2, i24, i7, i31, i32, iZzu, j, i18, zzdsVar);
                                obj2 = obj;
                                zzfzVar = this;
                                if (iZzn != i15) {
                                    bArr4 = bArr;
                                    i26 = i16;
                                    i20 = i2;
                                    zzfzVar2 = zzfzVar;
                                    i22 = iZzn;
                                    obj4 = obj2;
                                    iZzr = i18;
                                    i25 = i17;
                                    unsafe4 = unsafe;
                                    i21 = i8;
                                    i23 = i7;
                                    zzdsVar5 = zzdsVar;
                                } else {
                                    i26 = i16;
                                    i6 = iZzn;
                                    iZzr = i18;
                                    i25 = i17;
                                    i4 = i3;
                                }
                            } else if (i31 == 2) {
                                int iZzm3 = zzm(obj, bArr, i15, i2, i18, j, zzdsVar);
                                if (iZzm3 != i15) {
                                    zzfzVar2 = this;
                                    obj4 = obj;
                                    bArr4 = bArr;
                                    i26 = i16;
                                    i20 = i2;
                                    zzdsVar5 = zzdsVar;
                                    i22 = iZzm3;
                                    i24 = i19;
                                    iZzr = i18;
                                    i25 = i17;
                                    unsafe4 = unsafe;
                                    i21 = -1;
                                    i23 = i7;
                                } else {
                                    obj2 = obj;
                                    i26 = i16;
                                    i4 = i3;
                                    i6 = iZzm3;
                                    i24 = i19;
                                    iZzr = i18;
                                    i25 = i17;
                                    zzfzVar = this;
                                }
                            }
                        }
                        zzfzVar = this;
                        obj2 = obj;
                        i26 = i16;
                        i4 = i3;
                        i6 = i15;
                        i24 = i19;
                        iZzr = i18;
                        i25 = i17;
                    }
                }
                if (i24 != i4 || i4 == 0) {
                    int i39 = i24;
                    int iZzi = zzdt.zzi(i39, bArr, i6, i2, zzc(obj2), zzdsVar);
                    i24 = i39;
                    zzdsVar5 = zzdsVar;
                    i20 = i2;
                    zzfzVar2 = zzfzVar;
                    obj4 = obj2;
                    unsafe4 = unsafe;
                    i21 = i8;
                    i23 = i7;
                    i22 = iZzi;
                    bArr4 = bArr;
                } else {
                    i20 = i2;
                    i22 = i6;
                }
            } else {
                i4 = i3;
                zzfzVar = zzfzVar2;
                unsafe = unsafe4;
                i5 = 1048575;
                obj2 = obj4;
            }
        }
        if (i26 != i5) {
            unsafe.putInt(obj2, i26, i25);
        }
        for (int i40 = zzfzVar.zzj; i40 < zzfzVar.zzk; i40++) {
            int i41 = zzfzVar.zzi[i40];
            int i42 = zzfzVar.zzc[i41];
            Object objZzf = zzhi.zzf(obj2, zzfzVar.zzv(i41) & i5);
            if (objZzf != null && zzfzVar.zzx(i41) != null) {
                throw null;
            }
        }
        if (i4 == 0) {
            if (i22 != i20) {
                throw zzfa.zzd();
            }
        } else if (i22 > i20 || i24 != i4) {
            throw zzfa.zzd();
        }
        return i22;
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final Object zzd() {
        return ((zzeu) this.zzg).zzi(4, null, null);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zze(Object obj) {
        int i;
        int i2 = this.zzj;
        while (true) {
            i = this.zzk;
            if (i2 >= i) {
                break;
            }
            long jZzv = zzv(this.zzi[i2]) & 1048575;
            Object objZzf = zzhi.zzf(obj, jZzv);
            if (objZzf != null) {
                ((zzfq) objZzf).zzc();
                zzhi.zzp(obj, jZzv, objZzf);
            }
            i2++;
        }
        int length = this.zzi.length;
        while (i < length) {
            this.zzl.zza(obj, this.zzi[i]);
            i++;
        }
        this.zzm.zze(obj);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzf(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzv = zzv(i);
            long j = 1048575 & iZzv;
            int i2 = this.zzc[i];
            switch (zzu(iZzv)) {
                case 0:
                    if (zzG(obj2, i)) {
                        zzhi.zzl(obj, j, zzhi.zza(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzG(obj2, i)) {
                        zzhi.zzm(obj, j, zzhi.zzb(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzG(obj2, i)) {
                        zzhi.zzo(obj, j, zzhi.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzG(obj2, i)) {
                        zzhi.zzo(obj, j, zzhi.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzG(obj2, i)) {
                        zzhi.zzn(obj, j, zzhi.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzG(obj2, i)) {
                        zzhi.zzo(obj, j, zzhi.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzG(obj2, i)) {
                        zzhi.zzn(obj, j, zzhi.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzG(obj2, i)) {
                        zzhi.zzk(obj, j, zzhi.zzt(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzG(obj2, i)) {
                        zzhi.zzp(obj, j, zzhi.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (zzG(obj2, i)) {
                        zzhi.zzp(obj, j, zzhi.zzf(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzG(obj2, i)) {
                        zzhi.zzn(obj, j, zzhi.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzG(obj2, i)) {
                        zzhi.zzn(obj, j, zzhi.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzG(obj2, i)) {
                        zzhi.zzn(obj, j, zzhi.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzG(obj2, i)) {
                        zzhi.zzo(obj, j, zzhi.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzG(obj2, i)) {
                        zzhi.zzn(obj, j, zzhi.zzc(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzG(obj2, i)) {
                        zzhi.zzo(obj, j, zzhi.zzd(obj2, j));
                        zzD(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzB(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzl.zzb(obj, obj2, j);
                    break;
                case 50:
                    zzgj.zzi(this.zzp, obj, obj2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzJ(obj2, i2, i)) {
                        zzhi.zzp(obj, j, zzhi.zzf(obj2, j));
                        zzE(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzC(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzJ(obj2, i2, i)) {
                        zzhi.zzp(obj, j, zzhi.zzf(obj2, j));
                        zzE(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzC(obj, obj2, i);
                    break;
            }
        }
        zzgj.zzf(this.zzm, obj, obj2);
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final void zzg(Object obj, byte[] bArr, int i, int i2, zzds zzdsVar) throws IOException {
        if (this.zzh) {
            zzo(obj, bArr, i, i2, zzdsVar);
        } else {
            zzb(obj, bArr, i, i2, 0, zzdsVar);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzgh
    public final boolean zzh(Object obj, Object obj2) {
        boolean zZzh;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzv = zzv(i);
            long j = iZzv & 1048575;
            switch (zzu(iZzv)) {
                case 0:
                    if (!zzF(obj, obj2, i) || Double.doubleToLongBits(zzhi.zza(obj, j)) != Double.doubleToLongBits(zzhi.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!zzF(obj, obj2, i) || Float.floatToIntBits(zzhi.zzb(obj, j)) != Float.floatToIntBits(zzhi.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!zzF(obj, obj2, i) || zzhi.zzd(obj, j) != zzhi.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!zzF(obj, obj2, i) || zzhi.zzd(obj, j) != zzhi.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!zzF(obj, obj2, i) || zzhi.zzc(obj, j) != zzhi.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!zzF(obj, obj2, i) || zzhi.zzd(obj, j) != zzhi.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!zzF(obj, obj2, i) || zzhi.zzc(obj, j) != zzhi.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!zzF(obj, obj2, i) || zzhi.zzt(obj, j) != zzhi.zzt(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!zzF(obj, obj2, i) || !zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!zzF(obj, obj2, i) || !zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!zzF(obj, obj2, i) || !zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!zzF(obj, obj2, i) || zzhi.zzc(obj, j) != zzhi.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 12:
                    if (!zzF(obj, obj2, i) || zzhi.zzc(obj, j) != zzhi.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 13:
                    if (!zzF(obj, obj2, i) || zzhi.zzc(obj, j) != zzhi.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 14:
                    if (!zzF(obj, obj2, i) || zzhi.zzd(obj, j) != zzhi.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 15:
                    if (!zzF(obj, obj2, i) || zzhi.zzc(obj, j) != zzhi.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!zzF(obj, obj2, i) || zzhi.zzd(obj, j) != zzhi.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!zzF(obj, obj2, i) || !zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzh = zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j));
                    break;
                case 50:
                    zZzh = zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzs = zzs(i) & 1048575;
                    if (zzhi.zzc(obj, jZzs) != zzhi.zzc(obj2, jZzs) || !zzgj.zzh(zzhi.zzf(obj, j), zzhi.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zZzh) {
                return false;
            }
        }
        return this.zzm.zza(obj).equals(this.zzm.zza(obj2));
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x008d  */
    @Override // com.google.android.gms.internal.auth.zzgh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzi(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r3 = r0
            r2 = r1
            r4 = r2
        L7:
            int r5 = r14.zzj
            r6 = 1
            if (r2 >= r5) goto Lcd
            int[] r5 = r14.zzi
            r9 = r5[r2]
            int[] r5 = r14.zzc
            r5 = r5[r9]
            int r13 = r14.zzv(r9)
            int[] r7 = r14.zzc
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = com.google.android.gms.internal.auth.zzfz.zzb
            long r6 = (long) r8
            int r4 = r3.getInt(r15, r6)
        L2f:
            r11 = r4
            r10 = r8
            goto L34
        L32:
            r10 = r3
            r11 = r4
        L34:
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r3 = r3 & r13
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r15 = r7.zzH(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L42
            goto L43
        L42:
            return r1
        L43:
            int r15 = zzu(r13)
            r3 = 9
            if (r15 == r3) goto Lb5
            r3 = 17
            if (r15 == r3) goto Lb5
            r3 = 27
            if (r15 == r3) goto L8d
            r3 = 60
            if (r15 == r3) goto L7c
            r3 = 68
            if (r15 == r3) goto L7c
            r3 = 49
            if (r15 == r3) goto L8d
            r3 = 50
            if (r15 == r3) goto L64
            goto Lc6
        L64:
            r15 = r13 & r0
            long r3 = (long) r15
            java.lang.Object r15 = com.google.android.gms.internal.auth.zzhi.zzf(r8, r3)
            com.google.android.gms.internal.auth.zzfq r15 = (com.google.android.gms.internal.auth.zzfq) r15
            boolean r15 = r15.isEmpty()
            if (r15 == 0) goto L74
            goto Lc6
        L74:
            java.lang.Object r15 = r14.zzz(r9)
            com.google.android.gms.internal.auth.zzfp r15 = (com.google.android.gms.internal.auth.zzfp) r15
            r15 = 0
            throw r15
        L7c:
            boolean r15 = r14.zzJ(r8, r5, r9)
            if (r15 == 0) goto Lc6
            com.google.android.gms.internal.auth.zzgh r15 = r14.zzy(r9)
            boolean r15 = zzI(r8, r13, r15)
            if (r15 != 0) goto Lc6
            return r1
        L8d:
            r15 = r13 & r0
            long r3 = (long) r15
            java.lang.Object r15 = com.google.android.gms.internal.auth.zzhi.zzf(r8, r3)
            java.util.List r15 = (java.util.List) r15
            boolean r3 = r15.isEmpty()
            if (r3 != 0) goto Lc6
            com.google.android.gms.internal.auth.zzgh r3 = r14.zzy(r9)
            r4 = r1
        La1:
            int r5 = r15.size()
            if (r4 >= r5) goto Lc6
            java.lang.Object r5 = r15.get(r4)
            boolean r5 = r3.zzi(r5)
            if (r5 != 0) goto Lb2
            return r1
        Lb2:
            int r4 = r4 + 1
            goto La1
        Lb5:
            boolean r15 = r7.zzH(r8, r9, r10, r11, r12)
            if (r15 == 0) goto Lc6
            com.google.android.gms.internal.auth.zzgh r15 = r14.zzy(r9)
            boolean r15 = zzI(r8, r13, r15)
            if (r15 != 0) goto Lc6
            return r1
        Lc6:
            int r2 = r2 + 1
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        Lcd:
            r7 = r14
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzfz.zzi(java.lang.Object):boolean");
    }
}
