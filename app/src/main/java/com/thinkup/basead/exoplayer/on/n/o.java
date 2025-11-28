package com.thinkup.basead.exoplayer.on.n;

import android.os.Parcel;
import android.os.Parcelable;
import com.thinkup.basead.exoplayer.mn.o0n;

/* loaded from: classes7.dex */
public final class o extends m {
    public static final Parcelable.Creator<o> CREATOR = new Parcelable.Creator<o>() { // from class: com.thinkup.basead.exoplayer.on.n.o.1
        private static o o(Parcel parcel) {
            return new o(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ o createFromParcel(Parcel parcel) {
            return new o(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ o[] newArray(int i) {
            return new o[i];
        }

        private static o[] o(int i) {
            return new o[i];
        }
    };
    public final long m;
    public final byte[] n;
    public final long o;

    public /* synthetic */ o(Parcel parcel, byte b) {
        this(parcel);
    }

    public static o o(o0n o0nVar, int i, long j) {
        long jM0 = o0nVar.m0();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        o0nVar.o(bArr, 0, i2);
        return new o(jM0, bArr, j);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o);
        parcel.writeLong(this.m);
        parcel.writeInt(this.n.length);
        parcel.writeByteArray(this.n);
    }

    private o(long j, byte[] bArr, long j2) {
        this.o = j2;
        this.m = j;
        this.n = bArr;
    }

    private o(Parcel parcel) {
        this.o = parcel.readLong();
        this.m = parcel.readLong();
        byte[] bArr = new byte[parcel.readInt()];
        this.n = bArr;
        parcel.readByteArray(bArr);
    }
}
