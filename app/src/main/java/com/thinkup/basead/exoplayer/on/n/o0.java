package com.thinkup.basead.exoplayer.on.n;

import android.os.Parcel;
import android.os.Parcelable;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.mn.ono;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0 extends m {
    public static final Parcelable.Creator<o0> CREATOR = new Parcelable.Creator<o0>() { // from class: com.thinkup.basead.exoplayer.on.n.o0.1
        private static o0 o(Parcel parcel) {
            return new o0(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ o0 createFromParcel(Parcel parcel) {
            return new o0(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ o0[] newArray(int i) {
            return new o0[i];
        }

        private static o0[] o(int i) {
            return new o0[i];
        }
    };
    public final boolean m;
    public final List<o> m0;
    public final long mm;
    public final int mn;
    public final boolean mo;
    public final boolean n;
    public final int n0;
    public final int no;
    public final long o;
    public final boolean o0;
    public final long om;
    public final long on;
    public final boolean oo;

    public static final class o {
        public final long m;
        public final long n;
        public final int o;

        public /* synthetic */ o(int i, long j, long j2, byte b) {
            this(i, j, j2);
        }

        private void m(Parcel parcel) {
            parcel.writeInt(this.o);
            parcel.writeLong(this.m);
            parcel.writeLong(this.n);
        }

        public static o o(Parcel parcel) {
            return new o(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        private o(int i, long j, long j2) {
            this.o = i;
            this.m = j;
            this.n = j2;
        }
    }

    public /* synthetic */ o0(Parcel parcel, byte b) {
        this(parcel);
    }

    public static o0 o(o0n o0nVar, long j, ono onoVar) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iO0;
        int iO02;
        boolean z5;
        int i2;
        long jO;
        long jM0 = o0nVar.m0();
        boolean z6 = (o0nVar.o0() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM02 = -9223372036854775807L;
        if (z6) {
            list = list2;
            j2 = -9223372036854775807L;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i = 0;
            iO0 = 0;
            iO02 = 0;
        } else {
            int iO03 = o0nVar.o0();
            boolean z7 = (iO03 & 128) != 0;
            boolean z8 = (iO03 & 64) != 0;
            boolean z9 = (iO03 & 32) != 0;
            boolean z10 = (iO03 & 16) != 0;
            long jO2 = (!z8 || z10) ? -9223372036854775807L : on.o(o0nVar, j);
            if (!z8) {
                int iO04 = o0nVar.o0();
                ArrayList arrayList = new ArrayList(iO04);
                int i3 = 0;
                while (i3 < iO04) {
                    int iO05 = o0nVar.o0();
                    if (z10) {
                        i2 = iO04;
                        jO = -9223372036854775807L;
                    } else {
                        i2 = iO04;
                        jO = on.o(o0nVar, j);
                    }
                    arrayList.add(new o(iO05, jO, onoVar.o(jO), (byte) 0));
                    i3++;
                    iO04 = i2;
                }
                list2 = arrayList;
            }
            if (z9) {
                long jO0 = o0nVar.o0();
                boolean z11 = (128 & jO0) != 0;
                jM02 = ((((jO0 & 1) << 32) | o0nVar.m0()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
            }
            int iOo = o0nVar.oo();
            long j3 = jO2;
            j2 = jM02;
            jM02 = j3;
            iO0 = o0nVar.o0();
            iO02 = o0nVar.o0();
            i = iOo;
            z4 = z5;
            z = z7;
            z2 = z8;
            list = list2;
            z3 = z10;
        }
        return new o0(jM0, z6, z, z2, z3, jM02, onoVar.o(jM02), list, z4, j2, i, iO0, iO02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o);
        parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.oo ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.om);
        parcel.writeLong(this.on);
        int size = this.m0.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            o oVar = this.m0.get(i2);
            parcel.writeInt(oVar.o);
            parcel.writeLong(oVar.m);
            parcel.writeLong(oVar.n);
        }
        parcel.writeByte(this.mo ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.mm);
        parcel.writeInt(this.mn);
        parcel.writeInt(this.n0);
        parcel.writeInt(this.no);
    }

    private o0(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<o> list, boolean z5, long j4, int i, int i2, int i3) {
        this.o = j;
        this.m = z;
        this.n = z2;
        this.o0 = z3;
        this.oo = z4;
        this.om = j2;
        this.on = j3;
        this.m0 = Collections.unmodifiableList(list);
        this.mo = z5;
        this.mm = j4;
        this.mn = i;
        this.n0 = i2;
        this.no = i3;
    }

    private o0(Parcel parcel) {
        this.o = parcel.readLong();
        this.m = parcel.readByte() == 1;
        this.n = parcel.readByte() == 1;
        this.o0 = parcel.readByte() == 1;
        this.oo = parcel.readByte() == 1;
        this.om = parcel.readLong();
        this.on = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(o.o(parcel));
        }
        this.m0 = Collections.unmodifiableList(arrayList);
        this.mo = parcel.readByte() == 1;
        this.mm = parcel.readLong();
        this.mn = parcel.readInt();
        this.n0 = parcel.readInt();
        this.no = parcel.readInt();
    }
}
