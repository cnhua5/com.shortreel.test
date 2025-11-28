package com.google.android.gms.internal.ads;

import android.text.Layout;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.om.o.m;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes5.dex */
public final class zzakv implements zzajv {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzakt zzh = new zzakt(30.0f, 1, 1);

    public zzakv() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    private static String[] zzc(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzeo.zza;
        return strTrim.split("\\s+", -1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0126 A[Catch: zzajr -> 0x018f, TryCatch #3 {zzajr -> 0x018f, blocks: (B:237:0x00af, B:239:0x00cb, B:242:0x00e1, B:244:0x00e7, B:246:0x00ed, B:255:0x0105, B:264:0x0120, B:266:0x0126, B:267:0x012f, B:268:0x0130, B:269:0x014d, B:259:0x0111, B:263:0x011d, B:270:0x014e, B:271:0x014f, B:272:0x016c, B:241:0x00d4, B:273:0x016d, B:274:0x018e), top: B:379:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x012f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.ads.zzaky zzd(org.xmlpull.v1.XmlPullParser r17, com.google.android.gms.internal.ads.zzaky r18) throws com.google.android.gms.internal.ads.zzajr {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakv.zzd(org.xmlpull.v1.XmlPullParser, com.google.android.gms.internal.ads.zzaky):com.google.android.gms.internal.ads.zzaky");
    }

    private static zzaky zze(@Nullable zzaky zzakyVar) {
        return zzakyVar == null ? new zzaky() : zzakyVar;
    }

    @Nullable
    private static Layout.Alignment zzf(String str) {
        String strZza = zzggj.zza(str);
        switch (strZza.hashCode()) {
            case -1364013995:
                if (strZza.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                if (!strZza.equals("end")) {
                    return null;
                }
                break;
            case 3317767:
                if (!strZza.equals("left")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                if (!strZza.equals("right")) {
                    return null;
                }
                break;
            case 109757538:
                if (!strZza.equals("start")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    private static long zzg(String str, zzakt zzaktVar) throws zzajr, NumberFormatException {
        double d;
        double d2;
        Matcher matcher = zzc.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * m.mmm;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d3 = j + j2;
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = AudioStats.AUDIO_AMPLITUDE_NONE;
            double d6 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d7 = d3 + d4;
            double d8 = matcher.group(5) != null ? Long.parseLong(r12) / zzaktVar.zza : 0.0d;
            double d9 = d7 + d6;
            if (matcher.group(6) != null) {
                d5 = (Long.parseLong(r12) / zzaktVar.zzb) / zzaktVar.zza;
            }
            return (long) ((d9 + d8 + d5) * 1000000.0d);
        }
        Matcher matcher2 = zzd.matcher(str);
        if (!matcher2.matches()) {
            throw new zzajr("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup5 = matcher2.group(1);
        strGroup5.getClass();
        double d10 = Double.parseDouble(strGroup5);
        String strGroup6 = matcher2.group(2);
        strGroup6.getClass();
        int iHashCode = strGroup6.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode == 115) {
                            strGroup6.equals("s");
                        } else if (iHashCode == 116 && strGroup6.equals(IVideoEventLogger.LOG_CALLBACK_TIME)) {
                            d = zzaktVar.zzc;
                            d10 /= d;
                        }
                    } else if (strGroup6.equals("ms")) {
                        d = 1000.0d;
                        d10 /= d;
                    }
                } else if (strGroup6.equals("m")) {
                    d2 = 60.0d;
                    d10 *= d2;
                }
            } else if (strGroup6.equals(CmcdData.STREAMING_FORMAT_HLS)) {
                d2 = 3600.0d;
                d10 *= d2;
            }
        } else if (strGroup6.equals("f")) {
            d = zzaktVar.zza;
            d10 /= d;
        }
        return (long) (d10 * 1000000.0d);
    }

    @Override // com.google.android.gms.internal.ads.zzajv
    public final void zza(byte[] bArr, int i, int i2, zzaju zzajuVar, zzdf zzdfVar) {
        zzajp.zza(zzb(bArr, i, i2), zzajuVar, zzdfVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:485|(1:(5:488|831|492|500|(0)(0))(1:489))(1:491)|490|831|492|500|(0)(0)) */
    /* JADX WARN: Failed to find 'out' block for switch in B:709:0x0580. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0174 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:436:0x0008, B:439:0x005c, B:441:0x006b, B:444:0x0077, B:447:0x0083, B:449:0x008b, B:456:0x009b, B:458:0x00a3, B:462:0x00b9, B:464:0x00d4, B:466:0x00de, B:467:0x00e2, B:469:0x00ee, B:470:0x00f2, B:500:0x0167, B:518:0x01c2, B:521:0x01d6, B:523:0x01dc, B:525:0x01e4, B:527:0x01ec, B:529:0x01f4, B:531:0x01fc, B:533:0x0204, B:535:0x020a, B:537:0x0212, B:539:0x021a, B:541:0x0220, B:543:0x0226, B:545:0x022c, B:547:0x0234, B:550:0x023d, B:812:0x0703, B:552:0x026b, B:554:0x0271, B:556:0x027a, B:558:0x0289, B:560:0x0296, B:562:0x02ac, B:564:0x02b2, B:701:0x0537, B:567:0x02bd, B:570:0x02c9, B:685:0x04e7, B:573:0x02e7, B:575:0x02ef, B:577:0x02f7, B:579:0x02ff, B:584:0x030c, B:587:0x0325, B:589:0x032b, B:591:0x0338, B:612:0x03a0, B:614:0x03a6, B:616:0x03ac, B:618:0x03b4, B:620:0x03ba, B:623:0x03cd, B:625:0x03d3, B:627:0x03e0, B:647:0x0455, B:649:0x045d, B:663:0x0498, B:665:0x04a2, B:683:0x04da, B:628:0x03eb, B:629:0x03ec, B:630:0x03ed, B:631:0x03fa, B:634:0x0402, B:637:0x0410, B:639:0x0416, B:641:0x0421, B:642:0x0435, B:643:0x0436, B:644:0x0437, B:645:0x0444, B:592:0x0341, B:593:0x0342, B:594:0x0343, B:596:0x034e, B:599:0x0358, B:602:0x0361, B:604:0x0367, B:606:0x0372, B:607:0x0384, B:608:0x0385, B:609:0x0386, B:610:0x038e, B:688:0x04fa, B:690:0x0507, B:692:0x0512, B:694:0x0518, B:696:0x0524, B:706:0x0551, B:708:0x0574, B:750:0x0626, B:713:0x059b, B:716:0x05a4, B:787:0x0695, B:727:0x05c6, B:733:0x05e0, B:739:0x05f6, B:743:0x060a, B:747:0x061e, B:753:0x0637, B:757:0x0643, B:761:0x064c, B:769:0x065e, B:772:0x0667, B:776:0x0672, B:778:0x067e, B:780:0x0683, B:503:0x0174, B:505:0x0180, B:508:0x0189, B:510:0x018f, B:512:0x019a, B:513:0x01a6, B:514:0x01a7, B:515:0x01a8, B:474:0x010b, B:476:0x0117, B:479:0x0121, B:481:0x0127, B:483:0x012e, B:485:0x0134, B:492:0x0149, B:499:0x015f, B:495:0x0156, B:498:0x015e, B:791:0x06b6, B:793:0x06c3, B:796:0x06c7, B:798:0x06d1, B:800:0x06db, B:804:0x06e3, B:802:0x06e0, B:807:0x06f8, B:811:0x0700, B:817:0x071f), top: B:842:0x0008, inners: #1, #2, #4, #9, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:584:0x030c A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:436:0x0008, B:439:0x005c, B:441:0x006b, B:444:0x0077, B:447:0x0083, B:449:0x008b, B:456:0x009b, B:458:0x00a3, B:462:0x00b9, B:464:0x00d4, B:466:0x00de, B:467:0x00e2, B:469:0x00ee, B:470:0x00f2, B:500:0x0167, B:518:0x01c2, B:521:0x01d6, B:523:0x01dc, B:525:0x01e4, B:527:0x01ec, B:529:0x01f4, B:531:0x01fc, B:533:0x0204, B:535:0x020a, B:537:0x0212, B:539:0x021a, B:541:0x0220, B:543:0x0226, B:545:0x022c, B:547:0x0234, B:550:0x023d, B:812:0x0703, B:552:0x026b, B:554:0x0271, B:556:0x027a, B:558:0x0289, B:560:0x0296, B:562:0x02ac, B:564:0x02b2, B:701:0x0537, B:567:0x02bd, B:570:0x02c9, B:685:0x04e7, B:573:0x02e7, B:575:0x02ef, B:577:0x02f7, B:579:0x02ff, B:584:0x030c, B:587:0x0325, B:589:0x032b, B:591:0x0338, B:612:0x03a0, B:614:0x03a6, B:616:0x03ac, B:618:0x03b4, B:620:0x03ba, B:623:0x03cd, B:625:0x03d3, B:627:0x03e0, B:647:0x0455, B:649:0x045d, B:663:0x0498, B:665:0x04a2, B:683:0x04da, B:628:0x03eb, B:629:0x03ec, B:630:0x03ed, B:631:0x03fa, B:634:0x0402, B:637:0x0410, B:639:0x0416, B:641:0x0421, B:642:0x0435, B:643:0x0436, B:644:0x0437, B:645:0x0444, B:592:0x0341, B:593:0x0342, B:594:0x0343, B:596:0x034e, B:599:0x0358, B:602:0x0361, B:604:0x0367, B:606:0x0372, B:607:0x0384, B:608:0x0385, B:609:0x0386, B:610:0x038e, B:688:0x04fa, B:690:0x0507, B:692:0x0512, B:694:0x0518, B:696:0x0524, B:706:0x0551, B:708:0x0574, B:750:0x0626, B:713:0x059b, B:716:0x05a4, B:787:0x0695, B:727:0x05c6, B:733:0x05e0, B:739:0x05f6, B:743:0x060a, B:747:0x061e, B:753:0x0637, B:757:0x0643, B:761:0x064c, B:769:0x065e, B:772:0x0667, B:776:0x0672, B:778:0x067e, B:780:0x0683, B:503:0x0174, B:505:0x0180, B:508:0x0189, B:510:0x018f, B:512:0x019a, B:513:0x01a6, B:514:0x01a7, B:515:0x01a8, B:474:0x010b, B:476:0x0117, B:479:0x0121, B:481:0x0127, B:483:0x012e, B:485:0x0134, B:492:0x0149, B:499:0x015f, B:495:0x0156, B:498:0x015e, B:791:0x06b6, B:793:0x06c3, B:796:0x06c7, B:798:0x06d1, B:800:0x06db, B:804:0x06e3, B:802:0x06e0, B:807:0x06f8, B:811:0x0700, B:817:0x071f), top: B:842:0x0008, inners: #1, #2, #4, #9, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x03ba A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:436:0x0008, B:439:0x005c, B:441:0x006b, B:444:0x0077, B:447:0x0083, B:449:0x008b, B:456:0x009b, B:458:0x00a3, B:462:0x00b9, B:464:0x00d4, B:466:0x00de, B:467:0x00e2, B:469:0x00ee, B:470:0x00f2, B:500:0x0167, B:518:0x01c2, B:521:0x01d6, B:523:0x01dc, B:525:0x01e4, B:527:0x01ec, B:529:0x01f4, B:531:0x01fc, B:533:0x0204, B:535:0x020a, B:537:0x0212, B:539:0x021a, B:541:0x0220, B:543:0x0226, B:545:0x022c, B:547:0x0234, B:550:0x023d, B:812:0x0703, B:552:0x026b, B:554:0x0271, B:556:0x027a, B:558:0x0289, B:560:0x0296, B:562:0x02ac, B:564:0x02b2, B:701:0x0537, B:567:0x02bd, B:570:0x02c9, B:685:0x04e7, B:573:0x02e7, B:575:0x02ef, B:577:0x02f7, B:579:0x02ff, B:584:0x030c, B:587:0x0325, B:589:0x032b, B:591:0x0338, B:612:0x03a0, B:614:0x03a6, B:616:0x03ac, B:618:0x03b4, B:620:0x03ba, B:623:0x03cd, B:625:0x03d3, B:627:0x03e0, B:647:0x0455, B:649:0x045d, B:663:0x0498, B:665:0x04a2, B:683:0x04da, B:628:0x03eb, B:629:0x03ec, B:630:0x03ed, B:631:0x03fa, B:634:0x0402, B:637:0x0410, B:639:0x0416, B:641:0x0421, B:642:0x0435, B:643:0x0436, B:644:0x0437, B:645:0x0444, B:592:0x0341, B:593:0x0342, B:594:0x0343, B:596:0x034e, B:599:0x0358, B:602:0x0361, B:604:0x0367, B:606:0x0372, B:607:0x0384, B:608:0x0385, B:609:0x0386, B:610:0x038e, B:688:0x04fa, B:690:0x0507, B:692:0x0512, B:694:0x0518, B:696:0x0524, B:706:0x0551, B:708:0x0574, B:750:0x0626, B:713:0x059b, B:716:0x05a4, B:787:0x0695, B:727:0x05c6, B:733:0x05e0, B:739:0x05f6, B:743:0x060a, B:747:0x061e, B:753:0x0637, B:757:0x0643, B:761:0x064c, B:769:0x065e, B:772:0x0667, B:776:0x0672, B:778:0x067e, B:780:0x0683, B:503:0x0174, B:505:0x0180, B:508:0x0189, B:510:0x018f, B:512:0x019a, B:513:0x01a6, B:514:0x01a7, B:515:0x01a8, B:474:0x010b, B:476:0x0117, B:479:0x0121, B:481:0x0127, B:483:0x012e, B:485:0x0134, B:492:0x0149, B:499:0x015f, B:495:0x0156, B:498:0x015e, B:791:0x06b6, B:793:0x06c3, B:796:0x06c7, B:798:0x06d1, B:800:0x06db, B:804:0x06e3, B:802:0x06e0, B:807:0x06f8, B:811:0x0700, B:817:0x071f), top: B:842:0x0008, inners: #1, #2, #4, #9, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x045d A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:436:0x0008, B:439:0x005c, B:441:0x006b, B:444:0x0077, B:447:0x0083, B:449:0x008b, B:456:0x009b, B:458:0x00a3, B:462:0x00b9, B:464:0x00d4, B:466:0x00de, B:467:0x00e2, B:469:0x00ee, B:470:0x00f2, B:500:0x0167, B:518:0x01c2, B:521:0x01d6, B:523:0x01dc, B:525:0x01e4, B:527:0x01ec, B:529:0x01f4, B:531:0x01fc, B:533:0x0204, B:535:0x020a, B:537:0x0212, B:539:0x021a, B:541:0x0220, B:543:0x0226, B:545:0x022c, B:547:0x0234, B:550:0x023d, B:812:0x0703, B:552:0x026b, B:554:0x0271, B:556:0x027a, B:558:0x0289, B:560:0x0296, B:562:0x02ac, B:564:0x02b2, B:701:0x0537, B:567:0x02bd, B:570:0x02c9, B:685:0x04e7, B:573:0x02e7, B:575:0x02ef, B:577:0x02f7, B:579:0x02ff, B:584:0x030c, B:587:0x0325, B:589:0x032b, B:591:0x0338, B:612:0x03a0, B:614:0x03a6, B:616:0x03ac, B:618:0x03b4, B:620:0x03ba, B:623:0x03cd, B:625:0x03d3, B:627:0x03e0, B:647:0x0455, B:649:0x045d, B:663:0x0498, B:665:0x04a2, B:683:0x04da, B:628:0x03eb, B:629:0x03ec, B:630:0x03ed, B:631:0x03fa, B:634:0x0402, B:637:0x0410, B:639:0x0416, B:641:0x0421, B:642:0x0435, B:643:0x0436, B:644:0x0437, B:645:0x0444, B:592:0x0341, B:593:0x0342, B:594:0x0343, B:596:0x034e, B:599:0x0358, B:602:0x0361, B:604:0x0367, B:606:0x0372, B:607:0x0384, B:608:0x0385, B:609:0x0386, B:610:0x038e, B:688:0x04fa, B:690:0x0507, B:692:0x0512, B:694:0x0518, B:696:0x0524, B:706:0x0551, B:708:0x0574, B:750:0x0626, B:713:0x059b, B:716:0x05a4, B:787:0x0695, B:727:0x05c6, B:733:0x05e0, B:739:0x05f6, B:743:0x060a, B:747:0x061e, B:753:0x0637, B:757:0x0643, B:761:0x064c, B:769:0x065e, B:772:0x0667, B:776:0x0672, B:778:0x067e, B:780:0x0683, B:503:0x0174, B:505:0x0180, B:508:0x0189, B:510:0x018f, B:512:0x019a, B:513:0x01a6, B:514:0x01a7, B:515:0x01a8, B:474:0x010b, B:476:0x0117, B:479:0x0121, B:481:0x0127, B:483:0x012e, B:485:0x0134, B:492:0x0149, B:499:0x015f, B:495:0x0156, B:498:0x015e, B:791:0x06b6, B:793:0x06c3, B:796:0x06c7, B:798:0x06d1, B:800:0x06db, B:804:0x06e3, B:802:0x06e0, B:807:0x06f8, B:811:0x0700, B:817:0x071f), top: B:842:0x0008, inners: #1, #2, #4, #9, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:661:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x04a2 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #14 {IOException -> 0x0092, XmlPullParserException -> 0x0095, blocks: (B:436:0x0008, B:439:0x005c, B:441:0x006b, B:444:0x0077, B:447:0x0083, B:449:0x008b, B:456:0x009b, B:458:0x00a3, B:462:0x00b9, B:464:0x00d4, B:466:0x00de, B:467:0x00e2, B:469:0x00ee, B:470:0x00f2, B:500:0x0167, B:518:0x01c2, B:521:0x01d6, B:523:0x01dc, B:525:0x01e4, B:527:0x01ec, B:529:0x01f4, B:531:0x01fc, B:533:0x0204, B:535:0x020a, B:537:0x0212, B:539:0x021a, B:541:0x0220, B:543:0x0226, B:545:0x022c, B:547:0x0234, B:550:0x023d, B:812:0x0703, B:552:0x026b, B:554:0x0271, B:556:0x027a, B:558:0x0289, B:560:0x0296, B:562:0x02ac, B:564:0x02b2, B:701:0x0537, B:567:0x02bd, B:570:0x02c9, B:685:0x04e7, B:573:0x02e7, B:575:0x02ef, B:577:0x02f7, B:579:0x02ff, B:584:0x030c, B:587:0x0325, B:589:0x032b, B:591:0x0338, B:612:0x03a0, B:614:0x03a6, B:616:0x03ac, B:618:0x03b4, B:620:0x03ba, B:623:0x03cd, B:625:0x03d3, B:627:0x03e0, B:647:0x0455, B:649:0x045d, B:663:0x0498, B:665:0x04a2, B:683:0x04da, B:628:0x03eb, B:629:0x03ec, B:630:0x03ed, B:631:0x03fa, B:634:0x0402, B:637:0x0410, B:639:0x0416, B:641:0x0421, B:642:0x0435, B:643:0x0436, B:644:0x0437, B:645:0x0444, B:592:0x0341, B:593:0x0342, B:594:0x0343, B:596:0x034e, B:599:0x0358, B:602:0x0361, B:604:0x0367, B:606:0x0372, B:607:0x0384, B:608:0x0385, B:609:0x0386, B:610:0x038e, B:688:0x04fa, B:690:0x0507, B:692:0x0512, B:694:0x0518, B:696:0x0524, B:706:0x0551, B:708:0x0574, B:750:0x0626, B:713:0x059b, B:716:0x05a4, B:787:0x0695, B:727:0x05c6, B:733:0x05e0, B:739:0x05f6, B:743:0x060a, B:747:0x061e, B:753:0x0637, B:757:0x0643, B:761:0x064c, B:769:0x065e, B:772:0x0667, B:776:0x0672, B:778:0x067e, B:780:0x0683, B:503:0x0174, B:505:0x0180, B:508:0x0189, B:510:0x018f, B:512:0x019a, B:513:0x01a6, B:514:0x01a7, B:515:0x01a8, B:474:0x010b, B:476:0x0117, B:479:0x0121, B:481:0x0127, B:483:0x012e, B:485:0x0134, B:492:0x0149, B:499:0x015f, B:495:0x0156, B:498:0x015e, B:791:0x06b6, B:793:0x06c3, B:796:0x06c7, B:798:0x06d1, B:800:0x06db, B:804:0x06e3, B:802:0x06e0, B:807:0x06f8, B:811:0x0700, B:817:0x071f), top: B:842:0x0008, inners: #1, #2, #4, #9, #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0543 A[LOOP:1: B:554:0x0271->B:704:0x0543, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:780:0x0683 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, zzajr -> 0x0687, TRY_LEAVE, TryCatch #12 {zzajr -> 0x0687, blocks: (B:778:0x067e, B:780:0x0683), top: B:839:0x067e }] */
    /* JADX WARN: Removed duplicated region for block: B:861:0x053d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r47v1, types: [com.google.android.gms.internal.ads.zzaky, java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.ads.zzajq zzb(byte[] r45, int r46, int r47) throws org.xmlpull.v1.XmlPullParserException, com.google.android.gms.internal.ads.zzajr, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1866
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakv.zzb(byte[], int, int):com.google.android.gms.internal.ads.zzajq");
    }
}
