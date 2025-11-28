package com.thinkup.basead.exoplayer.oo.o;

import androidx.core.view.ViewCompat;
import com.adjust.sdk.Constants;
import com.luck.picture.lib.config.PictureMimeType;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.o0n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
abstract class o {
    public static final int m = 12;
    public static final int n = 16;
    public static final int o = 8;
    public static final int o0 = 1;
    public static final int oo = 0;
    public final int om0n;
    public static final int om = m00.om("ftyp");
    public static final int on = m00.om("avc1");
    public static final int m0 = m00.om("avc3");
    public static final int mo = m00.om("hvc1");
    public static final int mm = m00.om("hev1");
    public static final int mn = m00.om("s263");
    public static final int n0 = m00.om("d263");
    public static final int no = m00.om("mdat");
    public static final int nm = m00.om("mp4a");
    public static final int nn = m00.om(PictureMimeType.MP3);
    public static final int o00 = m00.om("wave");
    public static final int o0o = m00.om("lpcm");
    public static final int o0m = m00.om("sowt");
    public static final int o0n = m00.om("ac-3");
    public static final int oo0 = m00.om("dac3");
    public static final int ooo = m00.om("ec-3");
    public static final int oom = m00.om("dec3");
    public static final int oon = m00.om("dtsc");
    public static final int om0 = m00.om("dtsh");
    public static final int omo = m00.om("dtsl");
    public static final int omm = m00.om("dtse");
    public static final int omn = m00.om("ddts");
    public static final int on0 = m00.om("tfdt");
    public static final int ono = m00.om("tfhd");
    public static final int onm = m00.om("trex");
    public static final int onn = m00.om("trun");
    public static final int m00 = m00.om("sidx");
    public static final int m0o = m00.om("moov");
    public static final int m0m = m00.om("mvhd");
    public static final int m0n = m00.om("trak");
    public static final int mo0 = m00.om("mdia");
    public static final int moo = m00.om("minf");
    public static final int mom = m00.om("stbl");
    public static final int mon = m00.om("avcC");
    public static final int mm0 = m00.om("hvcC");
    public static final int mmo = m00.om("esds");
    public static final int mmm = m00.om("moof");
    public static final int mmn = m00.om("traf");
    public static final int mn0 = m00.om("mvex");
    public static final int mno = m00.om("mehd");
    public static final int mnm = m00.om("tkhd");
    public static final int mnn = m00.om("edts");
    public static final int n00 = m00.om("elst");
    public static final int n0o = m00.om("mdhd");
    public static final int n0m = m00.om("hdlr");
    public static final int n0n = m00.om("stsd");
    public static final int no0 = m00.om("pssh");
    public static final int noo = m00.om("sinf");
    public static final int nom = m00.om("schm");
    public static final int non = m00.om("schi");
    public static final int nm0 = m00.om("tenc");
    public static final int nmo = m00.om("encv");
    public static final int nmm = m00.om("enca");
    public static final int nmn = m00.om("frma");
    public static final int nn0 = m00.om("saiz");
    public static final int nno = m00.om("saio");
    public static final int nnm = m00.om("sbgp");
    public static final int nnn = m00.om("sgpd");
    public static final int o000 = m00.om("uuid");
    public static final int o00o = m00.om("senc");
    public static final int o00m = m00.om("pasp");
    public static final int o00n = m00.om("TTML");
    public static final int o0o0 = m00.om("vmhd");
    public static final int o0oo = m00.om("mp4v");
    public static final int o0om = m00.om("stts");
    public static final int o0on = m00.om("stss");
    public static final int o0m0 = m00.om("ctts");
    public static final int o0mo = m00.om("stsc");
    public static final int o0mm = m00.om("stsz");
    public static final int o0mn = m00.om("stz2");
    public static final int o0n0 = m00.om("stco");
    public static final int o0no = m00.om("co64");
    public static final int o0nm = m00.om("tx3g");
    public static final int o0nn = m00.om("wvtt");
    public static final int oo00 = m00.om("stpp");
    public static final int oo0o = m00.om("c608");
    public static final int oo0m = m00.om("samr");
    public static final int oo0n = m00.om("sawb");
    public static final int ooo0 = m00.om("udta");
    public static final int oooo = m00.om(Constants.REFERRER_API_META);
    public static final int ooom = m00.om("ilst");
    public static final int ooon = m00.om("mean");
    public static final int oom0 = m00.om("name");
    public static final int oomo = m00.om("data");
    public static final int oomm = m00.om("emsg");
    public static final int oomn = m00.om("st3d");
    public static final int oon0 = m00.om("sv3d");
    public static final int oono = m00.om("proj");
    public static final int oonm = m00.om("vp08");
    public static final int oonn = m00.om("vp09");
    public static final int om00 = m00.om("vpcC");
    public static final int om0o = m00.om("camm");
    public static final int om0m = m00.om("alac");

    public static final class m extends o {
        public final o0n omo0;

        public m(int i, o0n o0nVar) {
            super(i);
            this.omo0 = o0nVar;
        }
    }

    /* renamed from: com.thinkup.basead.exoplayer.oo.o.o$o, reason: collision with other inner class name */
    public static final class C0481o extends o {
        public final long omo0;
        public final List<C0481o> omom;
        public final List<m> omoo;

        public C0481o(int i, long j) {
            super(i);
            this.omo0 = j;
            this.omoo = new ArrayList();
            this.omom = new ArrayList();
        }

        private int om(int i) {
            int size = this.omoo.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (this.omoo.get(i3).om0n == i) {
                    i2++;
                }
            }
            int size2 = this.omom.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (this.omom.get(i4).om0n == i) {
                    i2++;
                }
            }
            return i2;
        }

        public final void o(m mVar) {
            this.omoo.add(mVar);
        }

        public final m o0(int i) {
            int size = this.omoo.size();
            for (int i2 = 0; i2 < size; i2++) {
                m mVar = this.omoo.get(i2);
                if (mVar.om0n == i) {
                    return mVar;
                }
            }
            return null;
        }

        public final C0481o oo(int i) {
            int size = this.omom.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0481o c0481o = this.omom.get(i2);
                if (c0481o.om0n == i) {
                    return c0481o;
                }
            }
            return null;
        }

        @Override // com.thinkup.basead.exoplayer.oo.o.o
        public final String toString() {
            return o.n(this.om0n) + " leaves: " + Arrays.toString(this.omoo.toArray()) + " containers: " + Arrays.toString(this.omom.toArray());
        }

        public final void o(C0481o c0481o) {
            this.omom.add(c0481o);
        }
    }

    public o(int i) {
        this.om0n = i;
    }

    public static int m(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static String n(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    public static int o(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return n(this.om0n);
    }
}
