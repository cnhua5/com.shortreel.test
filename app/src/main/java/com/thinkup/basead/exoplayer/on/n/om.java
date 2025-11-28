package com.thinkup.basead.exoplayer.on.n;

import android.os.Parcel;
import android.os.Parcelable;
import com.thinkup.basead.exoplayer.mn.o0n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class om extends com.thinkup.basead.exoplayer.on.n.m {
    public static final Parcelable.Creator<om> CREATOR = new Parcelable.Creator<om>() { // from class: com.thinkup.basead.exoplayer.on.n.om.1
        private static om o(Parcel parcel) {
            return new om(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ om createFromParcel(Parcel parcel) {
            return new om(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ om[] newArray(int i) {
            return new om[i];
        }

        private static om[] o(int i) {
            return new om[i];
        }
    };
    public final List<m> o;

    public static final class m {
        public final boolean m;
        public final long m0;
        public final int mm;
        public final int mn;
        public final int mo;
        public final boolean n;
        public final long o;
        public final boolean o0;
        public final List<o> om;
        public final boolean on;
        public final long oo;

        private m(long j, boolean z, boolean z2, boolean z3, List<o> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.o = j;
            this.m = z;
            this.n = z2;
            this.o0 = z3;
            this.om = Collections.unmodifiableList(list);
            this.oo = j2;
            this.on = z4;
            this.m0 = j3;
            this.mo = i;
            this.mm = i2;
            this.mn = i3;
        }

        private static m m(o0n o0nVar) {
            boolean z;
            boolean z2;
            int i;
            int i2;
            int iO0;
            ArrayList arrayList;
            long j;
            long j2;
            boolean z3;
            long jM0;
            long jM02 = o0nVar.m0();
            boolean z4 = true;
            boolean z5 = false;
            boolean z6 = false;
            if ((o0nVar.o0() & 128) != 0) {
                z = true;
            } else {
                z = true;
                z4 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z4) {
                z2 = false;
                i = 0;
                i2 = 0;
                iO0 = 0;
                arrayList = arrayList2;
                j = -9223372036854775807L;
                j2 = -9223372036854775807L;
                z3 = false;
            } else {
                int iO02 = o0nVar.o0();
                boolean z7 = (iO02 & 128) != 0 ? z : false;
                boolean z8 = (iO02 & 64) != 0 ? z : false;
                char c = ' ';
                boolean z9 = (iO02 & 32) != 0 ? z : false;
                long jM03 = z8 ? o0nVar.m0() : -9223372036854775807L;
                if (!z8) {
                    int iO03 = o0nVar.o0();
                    ArrayList arrayList3 = new ArrayList(iO03);
                    int i3 = 0;
                    while (i3 < iO03) {
                        arrayList3.add(new o(o0nVar.o0(), o0nVar.m0(), z5 ? (byte) 1 : (byte) 0));
                        i3++;
                        c = c;
                    }
                    arrayList2 = arrayList3;
                }
                char c2 = c;
                if (z9) {
                    long jO0 = o0nVar.o0();
                    boolean z10 = (128 & jO0) != 0;
                    jM0 = ((((jO0 & 1) << c2) | o0nVar.m0()) * 1000) / 90;
                    z6 = z10;
                } else {
                    jM0 = -9223372036854775807L;
                }
                int iOo = o0nVar.oo();
                int iO04 = o0nVar.o0();
                boolean z11 = z7;
                z2 = z6;
                z5 = z11;
                iO0 = o0nVar.o0();
                long j3 = jM03;
                i = iOo;
                i2 = iO04;
                long j4 = jM0;
                arrayList = arrayList2;
                z3 = z8;
                j = j3;
                j2 = j4;
            }
            return new m(jM02, z4, z5, z3, arrayList, j, z2, j2, i, i2, iO0);
        }

        private static m n(Parcel parcel) {
            return new m(parcel);
        }

        public static /* synthetic */ m o(Parcel parcel) {
            return new m(parcel);
        }

        public static /* synthetic */ m o(o0n o0nVar) {
            boolean z;
            boolean z2;
            int i;
            int i2;
            int iO0;
            ArrayList arrayList;
            long j;
            long j2;
            boolean z3;
            long jM0;
            long jM02 = o0nVar.m0();
            boolean z4 = true;
            boolean z5 = false;
            boolean z6 = false;
            if ((o0nVar.o0() & 128) != 0) {
                z = true;
            } else {
                z = true;
                z4 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z4) {
                z2 = false;
                i = 0;
                i2 = 0;
                iO0 = 0;
                arrayList = arrayList2;
                j = -9223372036854775807L;
                j2 = -9223372036854775807L;
                z3 = false;
            } else {
                int iO02 = o0nVar.o0();
                boolean z7 = (iO02 & 128) != 0 ? z : false;
                boolean z8 = (iO02 & 64) != 0 ? z : false;
                char c = ' ';
                boolean z9 = (iO02 & 32) != 0 ? z : false;
                long jM03 = z8 ? o0nVar.m0() : -9223372036854775807L;
                if (!z8) {
                    int iO03 = o0nVar.o0();
                    ArrayList arrayList3 = new ArrayList(iO03);
                    int i3 = 0;
                    while (i3 < iO03) {
                        arrayList3.add(new o(o0nVar.o0(), o0nVar.m0(), z5 ? (byte) 1 : (byte) 0));
                        i3++;
                        c = c;
                    }
                    arrayList2 = arrayList3;
                }
                char c2 = c;
                if (z9) {
                    long jO0 = o0nVar.o0();
                    boolean z10 = (128 & jO0) != 0;
                    jM0 = ((((jO0 & 1) << c2) | o0nVar.m0()) * 1000) / 90;
                    z6 = z10;
                } else {
                    jM0 = -9223372036854775807L;
                }
                int iOo = o0nVar.oo();
                int iO04 = o0nVar.o0();
                boolean z11 = z7;
                z2 = z6;
                z5 = z11;
                iO0 = o0nVar.o0();
                long j3 = jM03;
                i = iOo;
                i2 = iO04;
                long j4 = jM0;
                arrayList = arrayList2;
                z3 = z8;
                j = j3;
                j2 = j4;
            }
            return new m(jM02, z4, z5, z3, arrayList, j, z2, j2, i, i2, iO0);
        }

        private m(Parcel parcel) {
            this.o = parcel.readLong();
            this.m = parcel.readByte() == 1;
            this.n = parcel.readByte() == 1;
            this.o0 = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(o.o(parcel));
            }
            this.om = Collections.unmodifiableList(arrayList);
            this.oo = parcel.readLong();
            this.on = parcel.readByte() == 1;
            this.m0 = parcel.readLong();
            this.mo = parcel.readInt();
            this.mm = parcel.readInt();
            this.mn = parcel.readInt();
        }

        private void m(Parcel parcel) {
            parcel.writeLong(this.o);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.o0 ? (byte) 1 : (byte) 0);
            int size = this.om.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                o.o(this.om.get(i), parcel);
            }
            parcel.writeLong(this.oo);
            parcel.writeByte(this.on ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.m0);
            parcel.writeInt(this.mo);
            parcel.writeInt(this.mm);
            parcel.writeInt(this.mn);
        }

        private static /* synthetic */ void o(m mVar, Parcel parcel) {
            parcel.writeLong(mVar.o);
            parcel.writeByte(mVar.m ? (byte) 1 : (byte) 0);
            parcel.writeByte(mVar.n ? (byte) 1 : (byte) 0);
            parcel.writeByte(mVar.o0 ? (byte) 1 : (byte) 0);
            int size = mVar.om.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                o.o(mVar.om.get(i), parcel);
            }
            parcel.writeLong(mVar.oo);
            parcel.writeByte(mVar.on ? (byte) 1 : (byte) 0);
            parcel.writeLong(mVar.m0);
            parcel.writeInt(mVar.mo);
            parcel.writeInt(mVar.mm);
            parcel.writeInt(mVar.mn);
        }
    }

    public static final class o {
        public final long m;
        public final int o;

        public /* synthetic */ o(int i, long j, byte b) {
            this(i, j);
        }

        private static o m(Parcel parcel) {
            return new o(parcel.readInt(), parcel.readLong());
        }

        private void n(Parcel parcel) {
            parcel.writeInt(this.o);
            parcel.writeLong(this.m);
        }

        public static /* synthetic */ o o(Parcel parcel) {
            return new o(parcel.readInt(), parcel.readLong());
        }

        private o(int i, long j) {
            this.o = i;
            this.m = j;
        }

        public static /* synthetic */ void o(o oVar, Parcel parcel) {
            parcel.writeInt(oVar.o);
            parcel.writeLong(oVar.m);
        }
    }

    public /* synthetic */ om(Parcel parcel, byte b) {
        this(parcel);
    }

    public static om o(o0n o0nVar) {
        int iO0 = o0nVar.o0();
        ArrayList arrayList = new ArrayList(iO0);
        for (int i = 0; i < iO0; i++) {
            arrayList.add(m.o(o0nVar));
        }
        return new om(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int size = this.o.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            m mVar = this.o.get(i2);
            parcel.writeLong(mVar.o);
            parcel.writeByte(mVar.m ? (byte) 1 : (byte) 0);
            parcel.writeByte(mVar.n ? (byte) 1 : (byte) 0);
            parcel.writeByte(mVar.o0 ? (byte) 1 : (byte) 0);
            int size2 = mVar.om.size();
            parcel.writeInt(size2);
            for (int i3 = 0; i3 < size2; i3++) {
                o.o(mVar.om.get(i3), parcel);
            }
            parcel.writeLong(mVar.oo);
            parcel.writeByte(mVar.on ? (byte) 1 : (byte) 0);
            parcel.writeLong(mVar.m0);
            parcel.writeInt(mVar.mo);
            parcel.writeInt(mVar.mm);
            parcel.writeInt(mVar.mn);
        }
    }

    private om(List<m> list) {
        this.o = Collections.unmodifiableList(list);
    }

    private om(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(m.o(parcel));
        }
        this.o = Collections.unmodifiableList(arrayList);
    }
}
