package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.container.MdtaMetadataEntry;

/* loaded from: classes5.dex */
final class zzaih {
    public static void zza(int i, @Nullable zzao zzaoVar, zzs zzsVar, @Nullable zzao zzaoVar2, zzao... zzaoVarArr) {
        if (zzaoVar2 == null) {
            zzaoVar2 = new zzao(-9223372036854775807L, new zzan[0]);
        }
        if (zzaoVar != null) {
            for (int i2 = 0; i2 < zzaoVar.zza(); i2++) {
                zzan zzanVarZzb = zzaoVar.zzb(i2);
                if (zzanVarZzb instanceof zzer) {
                    zzer zzerVar = (zzer) zzanVarZzb;
                    if (!zzerVar.zza.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                        zzaoVar2 = zzaoVar2.zzd(zzerVar);
                    } else if (i == 2) {
                        zzaoVar2 = zzaoVar2.zzd(zzerVar);
                    }
                }
            }
        }
        for (zzao zzaoVar3 : zzaoVarArr) {
            zzaoVar2 = zzaoVar2.zzc(zzaoVar3);
        }
        if (zzaoVar2.zza() > 0) {
            zzsVar.zzk(zzaoVar2);
        }
    }

    public static void zzb(int i, zzadk zzadkVar, zzs zzsVar) {
        if (i == 1 && zzadkVar.zzb()) {
            zzsVar.zzH(zzadkVar.zza);
            zzsVar.zzI(zzadkVar.zzb);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:279:0x0267 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:157:0x002e, B:159:0x0039, B:163:0x0048, B:166:0x0054, B:169:0x0061, B:172:0x0070, B:175:0x007d, B:178:0x008b, B:180:0x0097, B:188:0x00b2, B:189:0x00d0, B:190:0x00e2, B:193:0x00ee, B:196:0x00fb, B:199:0x0108, B:202:0x0115, B:205:0x0122, B:208:0x012f, B:211:0x013c, B:214:0x0149, B:217:0x0156, B:220:0x0163, B:224:0x0174, B:226:0x017a, B:228:0x018e, B:229:0x0195, B:231:0x019c, B:236:0x01a7, B:241:0x01b3, B:279:0x0267, B:242:0x01c8, B:244:0x01cf, B:246:0x01db, B:247:0x01ef, B:260:0x0219, B:263:0x0226, B:266:0x0232, B:269:0x023e, B:272:0x024a, B:275:0x0256, B:278:0x0260, B:280:0x0284, B:281:0x028b), top: B:286:0x0020 }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzan zzc(com.google.android.gms.internal.ads.zzef r15) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaih.zzc(com.google.android.gms.internal.ads.zzef):com.google.android.gms.internal.ads.zzan");
    }

    @Nullable
    private static zzagm zzd(int i, String str, zzef zzefVar) {
        int iZzB = zzefVar.zzB();
        if (zzefVar.zzB() == 1684108385) {
            zzefVar.zzk(8);
            return new zzagm(str, null, zzgjz.zzj(zzefVar.zzL(iZzB - 16)));
        }
        zzds.zzc("MetadataUtil", "Failed to parse text attribute: ".concat(zzev.zze(i)));
        return null;
    }

    @Nullable
    private static zzagh zze(int i, String str, zzef zzefVar, boolean z, boolean z2) {
        int iZzf = zzf(zzefVar);
        if (z2) {
            iZzf = Math.min(1, iZzf);
        }
        if (iZzf >= 0) {
            return z ? new zzagm(str, null, zzgjz.zzj(Integer.toString(iZzf))) : new zzagb("und", str, Integer.toString(iZzf));
        }
        zzds.zzc("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzev.zze(i)));
        return null;
    }

    private static int zzf(zzef zzefVar) {
        int iZzB = zzefVar.zzB();
        if (zzefVar.zzB() == 1684108385) {
            zzefVar.zzk(8);
            int i = iZzB - 16;
            if (i == 1) {
                return zzefVar.zzs();
            }
            if (i == 2) {
                return zzefVar.zzt();
            }
            if (i == 3) {
                return zzefVar.zzx();
            }
            if (i == 4 && (zzefVar.zzn() & 128) == 0) {
                return zzefVar.zzH();
            }
        }
        zzds.zzc("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzagm zzg(int i, String str, zzef zzefVar) {
        int iZzB = zzefVar.zzB();
        if (zzefVar.zzB() == 1684108385 && iZzB >= 22) {
            zzefVar.zzk(10);
            int iZzt = zzefVar.zzt();
            if (iZzt > 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(iZzt).length());
                sb.append(iZzt);
                String string = sb.toString();
                int iZzt2 = zzefVar.zzt();
                if (iZzt2 > 0) {
                    StringBuilder sb2 = new StringBuilder(string.length() + 1 + String.valueOf(iZzt2).length());
                    sb2.append(string);
                    sb2.append("/");
                    sb2.append(iZzt2);
                    string = sb2.toString();
                }
                return new zzagm(str, null, zzgjz.zzj(string));
            }
        }
        zzds.zzc("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzev.zze(i)));
        return null;
    }
}
