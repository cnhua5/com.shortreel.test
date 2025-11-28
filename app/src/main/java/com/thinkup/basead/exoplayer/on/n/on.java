package com.thinkup.basead.exoplayer.on.n;

import android.os.Parcel;
import android.os.Parcelable;
import com.thinkup.basead.exoplayer.mn.o0n;
import com.thinkup.basead.exoplayer.mn.ono;

/* loaded from: classes7.dex */
public final class on extends m {
    public static final Parcelable.Creator<on> CREATOR = new Parcelable.Creator<on>() { // from class: com.thinkup.basead.exoplayer.on.n.on.1
        private static on o(Parcel parcel) {
            return new on(parcel.readLong(), parcel.readLong(), (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ on createFromParcel(Parcel parcel) {
            return new on(parcel.readLong(), parcel.readLong(), (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ on[] newArray(int i) {
            return new on[i];
        }

        private static on[] o(int i) {
            return new on[i];
        }
    };
    public final long m;
    public final long o;

    public /* synthetic */ on(long j, long j2, byte b) {
        this(j, j2);
    }

    public static on o(o0n o0nVar, long j, ono onoVar) {
        long jO = o(o0nVar, j);
        return new on(jO, onoVar.o(jO));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o);
        parcel.writeLong(this.m);
    }

    private on(long j, long j2) {
        this.o = j;
        this.m = j2;
    }

    public static long o(o0n o0nVar, long j) {
        long jO0 = o0nVar.o0();
        if ((128 & jO0) != 0) {
            return 8589934591L & ((((jO0 & 1) << 32) | o0nVar.m0()) + j);
        }
        return -9223372036854775807L;
    }
}
