package p092OOooOOoo;

import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.common.collect.Oo00oOo00o;
import p140OoOoOoOo.C1320OOoOOOoO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOooȹOOooપȹ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O0OOoO0OOo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String[] f2502oOooOoOooO = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Id3Frame m1951O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        String strM17510OoO0oOoO0o = null;
        String strM17510OoO0oOoO0o2 = null;
        int i2 = -1;
        int i3 = -1;
        while (c6454Oo0oOOo0oO.m17487O00ooO00oo() < i) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            c6454Oo0oOOo0oO.m17530o00Oo00O(4);
            if (iM17498O0oo0O0oo02 == 1835360622) {
                strM17510OoO0oOoO0o = c6454Oo0oOOo0oO.m17510OoO0oOoO0o(iM17498O0oo0O0oo0 - 12);
            } else if (iM17498O0oo0O0oo02 == 1851878757) {
                strM17510OoO0oOoO0o2 = c6454Oo0oOOo0oO.m17510OoO0oOoO0o(iM17498O0oo0O0oo0 - 12);
            } else {
                if (iM17498O0oo0O0oo02 == 1684108385) {
                    i2 = iM17487O00ooO00oo;
                    i3 = iM17498O0oo0O0oo0;
                }
                c6454Oo0oOOo0oO.m17530o00Oo00O(iM17498O0oo0O0oo0 - 12);
            }
        }
        if (strM17510OoO0oOoO0o == null || strM17510OoO0oOoO0o2 == null || i2 == -1) {
            return null;
        }
        c6454Oo0oOOo0oO.m17528o00O0o00O0(i2);
        c6454Oo0oOOo0oO.m17530o00Oo00O(16);
        return new InternalFrame(strM17510OoO0oOoO0o, strM17510OoO0oOoO0o2, c6454Oo0oOOo0oO.m17510OoO0oOoO0o(i3 - 16));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static MdtaMetadataEntry m1952O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, String str) {
        while (true) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            if (iM17487O00ooO00oo >= i) {
                return null;
            }
            int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
            if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1684108385) {
                int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
                int iM17498O0oo0O0oo03 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
                int i2 = iM17498O0oo0O0oo0 - 16;
                byte[] bArr = new byte[i2];
                c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i2);
                return new MdtaMetadataEntry(str, bArr, iM17498O0oo0O0oo03, iM17498O0oo0O0oo02);
            }
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo + iM17498O0oo0O0oo0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.id3.TextInformationFrame m1953O0O0oO0O0o(p232o0ooo0oo.C6454Oo0oOOo0oO r3) {
        /*
            int r3 = m1956O0OooO0Ooo(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = p092OOooOOoo.O0OOoO0OOo.f2502oOooOoOooO
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L20
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            com.google.common.collect.Oo00oƀOo00oરƀ r3 = com.google.common.collect.Oo00oOo00o.m10883OOOoOOOo(r3)
            r1.<init>(r2, r0, r3)
            return r1
        L20:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            p232o0ooo0oo.AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p092OOooOOoo.O0OOoO0OOo.m1953O0O0oO0O0o(o0ooɜo0ooșɜ.Oo0oOƆOo0oOࡂƆ):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static TextInformationFrame m1954O0OOoO0OOo(int i, String str, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1684108385) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(8);
            return new TextInformationFrame(str, null, Oo00oOo00o.m10883OOOoOOOo(c6454Oo0oOOo0oO.m17510OoO0oOoO0o(iM17498O0oo0O0oo0 - 16)));
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Failed to parse text attribute: " + AbstractC1135oOooOoOooO.m2019oOooOoOooO(i));
        return null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static Id3Frame m1955O0Oo0O0Oo0(int i, String str, C6454Oo0oOOo0oO c6454Oo0oOOo0oO, boolean z, boolean z2) {
        int iM1956O0OooO0Ooo = m1956O0OooO0Ooo(c6454Oo0oOOo0oO);
        if (z2) {
            iM1956O0OooO0Ooo = Math.min(1, iM1956O0OooO0Ooo);
        }
        if (iM1956O0OooO0Ooo >= 0) {
            return z ? new TextInformationFrame(str, null, Oo00oOo00o.m10883OOOoOOOo(Integer.toString(iM1956O0OooO0Ooo))) : new CommentFrame("und", str, Integer.toString(iM1956O0OooO0Ooo));
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC1135oOooOoOooO.m2019oOooOoOooO(i));
        return null;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static int m1956O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1684108385) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(8);
            return c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static void m1957O0o00O0o00(int i, C1320OOoOOOoO c1320OOoOOOoO, C4857o0o0o0o0.C4858oOooooOooo c4858oOooooOooo) {
        if (i == 1 && c1320OOoOOOoO.m3432oOooOoOooO()) {
            c4858oOooooOooo.m9249OoooOOoooO(c1320OOoOOOoO.f4088oOooOoOooO).m9252o0000o0000(c1320OOoOOOoO.f4089oOooooOooo);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1958O0o0OO0o0O(int r5, com.google.android.exoplayer2.metadata.Metadata r6, com.google.android.exoplayer2.metadata.Metadata r7, com.google.android.exoplayer2.C4857o0o0o0o0.C4858oOooooOooo r8, com.google.android.exoplayer2.metadata.Metadata... r9) {
        /*
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            r1 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3c
            goto L3d
        Le:
            r6 = 2
            if (r5 != r6) goto L3c
            if (r7 == 0) goto L3c
            r5 = r1
        L14:
            int r6 = r7.m8876O0O0oO0O0o()
            if (r5 >= r6) goto L3c
            com.google.android.exoplayer2.metadata.Metadata$Entry r6 = r7.m8875O00ooO00oo(r5)
            boolean r3 = r6 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r6
            java.lang.String r3 = "com.android.capture.fps"
            java.lang.String r4 = r6.f10646oOOoooOOoo
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r7 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L14
        L3c:
            r6 = r0
        L3d:
            int r5 = r9.length
        L3e:
            if (r1 >= r5) goto L49
            r7 = r9[r1]
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.m8877oOoOoOoO(r7)
            int r1 = r1 + 1
            goto L3e
        L49:
            int r5 = r6.m8876O0O0oO0O0o()
            if (r5 <= 0) goto L52
            r8.m9261o00ooo00oo(r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p092OOooOOoo.O0OOoO0OOo.m1958O0o0OO0o0O(int, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.o0o0ƽo0o0Ȋƽ$oOoooĚoOoooюĚ, com.google.android.exoplayer2.metadata.Metadata[]):void");
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static TextInformationFrame m1959oOOoooOOoo(int i, String str, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1684108385 && iM17498O0oo0O0oo0 >= 22) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(10);
            int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
            if (iM17523OoooOooo > 0) {
                String str2 = "" + iM17523OoooOooo;
                int iM17523OoooOooo2 = c6454Oo0oOOo0oO.m17523OoooOooo();
                if (iM17523OoooOooo2 > 0) {
                    str2 = str2 + "/" + iM17523OoooOooo2;
                }
                return new TextInformationFrame(str, null, Oo00oOo00o.m10883OOOoOOOo(str2));
            }
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC1135oOooOoOooO.m2019oOooOoOooO(i));
        return null;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Metadata.Entry m1960oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo() + c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int i = (iM17498O0oo0O0oo0 >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iM17498O0oo0O0oo0;
                if (i2 == 6516084) {
                    return m1961oOooOoOooO(iM17498O0oo0O0oo0, c6454Oo0oOOo0oO);
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TIT2", c6454Oo0oOOo0oO);
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TCOM", c6454Oo0oOOo0oO);
                }
                if (i2 == 6578553) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TDRC", c6454Oo0oOOo0oO);
                }
                if (i2 == 4280916) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TPE1", c6454Oo0oOOo0oO);
                }
                if (i2 == 7630703) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TSSE", c6454Oo0oOOo0oO);
                }
                if (i2 == 6384738) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TALB", c6454Oo0oOOo0oO);
                }
                if (i2 == 7108978) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "USLT", c6454Oo0oOOo0oO);
                }
                if (i2 == 6776174) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TCON", c6454Oo0oOOo0oO);
                }
                if (i2 == 6779504) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TIT1", c6454Oo0oOOo0oO);
                }
            } else {
                if (iM17498O0oo0O0oo0 == 1735291493) {
                    return m1953O0O0oO0O0o(c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1684632427) {
                    return m1959oOOoooOOoo(iM17498O0oo0O0oo0, "TPOS", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1953655662) {
                    return m1959oOOoooOOoo(iM17498O0oo0O0oo0, "TRCK", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1953329263) {
                    return m1955O0Oo0O0Oo0(iM17498O0oo0O0oo0, "TBPM", c6454Oo0oOOo0oO, true, false);
                }
                if (iM17498O0oo0O0oo0 == 1668311404) {
                    return m1955O0Oo0O0Oo0(iM17498O0oo0O0oo0, "TCMP", c6454Oo0oOOo0oO, true, true);
                }
                if (iM17498O0oo0O0oo0 == 1668249202) {
                    return m1962oOooooOooo(c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1631670868) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TPE2", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1936682605) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TSOT", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1936679276) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TSO2", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1936679282) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TSOA", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1936679265) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TSOP", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1936679791) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TSOC", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1920233063) {
                    return m1955O0Oo0O0Oo0(iM17498O0oo0O0oo0, "ITUNESADVISORY", c6454Oo0oOOo0oO, false, false);
                }
                if (iM17498O0oo0O0oo0 == 1885823344) {
                    return m1955O0Oo0O0Oo0(iM17498O0oo0O0oo0, "ITUNESGAPLESS", c6454Oo0oOOo0oO, false, true);
                }
                if (iM17498O0oo0O0oo0 == 1936683886) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TVSHOWSORT", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 1953919848) {
                    return m1954O0OOoO0OOo(iM17498O0oo0O0oo0, "TVSHOW", c6454Oo0oOOo0oO);
                }
                if (iM17498O0oo0O0oo0 == 757935405) {
                    return m1951O000oO000o(c6454Oo0oOOo0oO, iM17487O00ooO00oo);
                }
            }
            AbstractC6447O0oo0O0oo0.m17415oOooooOooo("MetadataUtil", "Skipped unknown metadata entry: " + AbstractC1135oOooOoOooO.m2019oOooOoOooO(iM17498O0oo0O0oo0));
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            return null;
        } finally {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static CommentFrame m1961oOooOoOooO(int i, C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() == 1684108385) {
            c6454Oo0oOOo0oO.m17530o00Oo00O(8);
            String strM17510OoO0oOoO0o = c6454Oo0oOOo0oO.m17510OoO0oOoO0o(iM17498O0oo0O0oo0 - 16);
            return new CommentFrame("und", strM17510OoO0oOoO0o, strM17510OoO0oOoO0o);
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Failed to parse comment attribute: " + AbstractC1135oOooOoOooO.m2019oOooOoOooO(i));
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ApicFrame m1962oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        if (c6454Oo0oOOo0oO.m17498O0oo0O0oo0() != 1684108385) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM2020oOooooOooo = AbstractC1135oOooOoOooO.m2020oOooooOooo(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
        String str = iM2020oOooooOooo == 13 ? "image/jpeg" : iM2020oOooooOooo == 14 ? "image/png" : null;
        if (str == null) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("MetadataUtil", "Unrecognized cover art flags: " + iM2020oOooooOooo);
            return null;
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O(4);
        int i = iM17498O0oo0O0oo0 - 16;
        byte[] bArr = new byte[i];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i);
        return new ApicFrame(str, null, 3, bArr);
    }
}
