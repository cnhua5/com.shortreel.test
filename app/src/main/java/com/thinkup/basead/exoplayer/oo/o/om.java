package com.thinkup.basead.exoplayer.oo.o;

import android.util.Log;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.core.common.o0.o;

/* loaded from: classes7.dex */
final class om {
    private static final String m00 = "und";
    private static final String o = "MetadataUtil";
    private static final int m = m00.om("nam");
    private static final int n = m00.om("trk");
    private static final int o0 = m00.om("cmt");
    private static final int oo = m00.om(o.C0542o.mn);
    private static final int om = m00.om("ART");
    private static final int on = m00.om("too");
    private static final int m0 = m00.om("alb");
    private static final int mo = m00.om("com");
    private static final int mm = m00.om("wrt");
    private static final int mn = m00.om("lyr");
    private static final int n0 = m00.om("gen");
    private static final int no = m00.om("covr");
    private static final int nm = m00.om("gnre");
    private static final int nn = m00.om("grp");
    private static final int o00 = m00.om("disk");
    private static final int o0o = m00.om("trkn");
    private static final int o0m = m00.om("tmpo");
    private static final int o0n = m00.om("cpil");
    private static final int oo0 = m00.om("aART");
    private static final int ooo = m00.om("sonm");
    private static final int oom = m00.om("soal");
    private static final int oon = m00.om("soar");
    private static final int om0 = m00.om("soaa");
    private static final int omo = m00.om("soco");
    private static final int omm = m00.om("rtng");
    private static final int omn = m00.om("pgap");
    private static final int on0 = m00.om("sosn");
    private static final int ono = m00.om("tvsh");
    private static final int onm = m00.om("----");
    private static final String[] onn = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    private om() {
    }

    private static com.thinkup.basead.exoplayer.on.m.mn m(int i, String str, o0n o0nVar) {
        int iMo = o0nVar.mo();
        if (o0nVar.mo() == o.oomo && iMo >= 22) {
            o0nVar.o0(10);
            int iOo = o0nVar.oo();
            if (iOo > 0) {
                String strValueOf = String.valueOf(iOo);
                int iOo2 = o0nVar.oo();
                if (iOo2 > 0) {
                    strValueOf = strValueOf + "/" + iOo2;
                }
                return new com.thinkup.basead.exoplayer.on.m.mn(str, null, strValueOf);
            }
        }
        Log.w(o, "Failed to parse index/count attribute: " + o.n(i));
        return null;
    }

    private static com.thinkup.basead.exoplayer.on.m.o n(o0n o0nVar) {
        int iMo = o0nVar.mo();
        if (o0nVar.mo() != o.oomo) {
            Log.w(o, "Failed to parse cover art attribute");
            return null;
        }
        int iM = o.m(o0nVar.mo());
        String str = iM == 13 ? "image/jpeg" : iM == 14 ? "image/png" : null;
        if (str == null) {
            Log.w(o, "Unrecognized cover art flags: ".concat(String.valueOf(iM)));
            return null;
        }
        o0nVar.o0(4);
        int i = iMo - 16;
        byte[] bArr = new byte[i];
        o0nVar.o(bArr, 0, i);
        return new com.thinkup.basead.exoplayer.on.m.o(str, null, 3, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.thinkup.basead.exoplayer.on.o.InterfaceC0479o o(com.thinkup.basead.exoplayer.mn.o0n r8) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.om.o(com.thinkup.basead.exoplayer.mn.o0n):com.thinkup.basead.exoplayer.on.o$o");
    }

    private static int o0(o0n o0nVar) {
        o0nVar.o0(4);
        if (o0nVar.mo() == o.oomo) {
            o0nVar.o0(8);
            return o0nVar.o0();
        }
        Log.w(o, "Failed to parse uint8 attribute value");
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.thinkup.basead.exoplayer.on.m.mn m(com.thinkup.basead.exoplayer.mn.o0n r3) {
        /*
            int r3 = o0(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = com.thinkup.basead.exoplayer.oo.o.om.onn
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L1c
            com.thinkup.basead.exoplayer.on.m.mn r1 = new com.thinkup.basead.exoplayer.on.m.mn
            java.lang.String r2 = "TCON"
            r1.<init>(r2, r0, r3)
            return r1
        L1c:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            android.util.Log.w(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.oo.o.om.m(com.thinkup.basead.exoplayer.mn.o0n):com.thinkup.basead.exoplayer.on.m.mn");
    }

    private static com.thinkup.basead.exoplayer.on.m.mn o(int i, String str, o0n o0nVar) {
        int iMo = o0nVar.mo();
        if (o0nVar.mo() == o.oomo) {
            o0nVar.o0(8);
            return new com.thinkup.basead.exoplayer.on.m.mn(str, null, o0nVar.oo(iMo - 16));
        }
        Log.w(o, "Failed to parse text attribute: " + o.n(i));
        return null;
    }

    private static com.thinkup.basead.exoplayer.on.m.oo o(int i, o0n o0nVar) {
        int iMo = o0nVar.mo();
        if (o0nVar.mo() == o.oomo) {
            o0nVar.o0(8);
            String strOo = o0nVar.oo(iMo - 16);
            return new com.thinkup.basead.exoplayer.on.m.oo("und", strOo, strOo);
        }
        Log.w(o, "Failed to parse comment attribute: " + o.n(i));
        return null;
    }

    private static com.thinkup.basead.exoplayer.on.m.m0 o(int i, String str, o0n o0nVar, boolean z, boolean z2) {
        int iO0 = o0(o0nVar);
        if (z2) {
            iO0 = Math.min(1, iO0);
        }
        if (iO0 >= 0) {
            if (z) {
                return new com.thinkup.basead.exoplayer.on.m.mn(str, null, Integer.toString(iO0));
            }
            return new com.thinkup.basead.exoplayer.on.m.oo("und", str, Integer.toString(iO0));
        }
        Log.w(o, "Failed to parse uint8 attribute: " + o.n(i));
        return null;
    }

    private static com.thinkup.basead.exoplayer.on.m.m0 o(o0n o0nVar, int i) {
        String strOo = null;
        String strOo2 = null;
        int i2 = -1;
        int i3 = -1;
        while (o0nVar.n() < i) {
            int iN = o0nVar.n();
            int iMo = o0nVar.mo();
            int iMo2 = o0nVar.mo();
            o0nVar.o0(4);
            if (iMo2 == o.ooon) {
                strOo = o0nVar.oo(iMo - 12);
            } else if (iMo2 == o.oom0) {
                strOo2 = o0nVar.oo(iMo - 12);
            } else {
                if (iMo2 == o.oomo) {
                    i2 = iN;
                    i3 = iMo;
                }
                o0nVar.o0(iMo - 12);
            }
        }
        if (strOo == null || strOo2 == null || i2 == -1) {
            return null;
        }
        o0nVar.n(i2);
        o0nVar.o0(16);
        return new com.thinkup.basead.exoplayer.on.m.mo(strOo, strOo2, o0nVar.oo(i3 - 16));
    }
}
