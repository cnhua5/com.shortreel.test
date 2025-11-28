package com.thinkup.basead.exoplayer.m0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class onn implements Parcelable {
    public static final Parcelable.Creator<onn> CREATOR = new Parcelable.Creator<onn>() { // from class: com.thinkup.basead.exoplayer.m0.onn.1
        private static onn o(Parcel parcel) {
            return new onn(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ onn createFromParcel(Parcel parcel) {
            return new onn(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ onn[] newArray(int i) {
            return new onn[i];
        }

        private static onn[] o(int i) {
            return new onn[i];
        }
    };
    private final com.thinkup.basead.exoplayer.no[] m;
    private int n;
    public final int o;

    public onn(com.thinkup.basead.exoplayer.no... noVarArr) {
        com.thinkup.basead.exoplayer.mn.o.m(true);
        this.m = noVarArr;
        this.o = 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && onn.class == obj.getClass()) {
            onn onnVar = (onn) obj;
            if (this.o == onnVar.o && Arrays.equals(this.m, onnVar.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.n == 0) {
            this.n = Arrays.hashCode(this.m) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER;
        }
        return this.n;
    }

    public final com.thinkup.basead.exoplayer.no o(int i) {
        return this.m[i];
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o);
        for (int i2 = 0; i2 < this.o; i2++) {
            parcel.writeParcelable(this.m[i2], 0);
        }
    }

    public final int o(com.thinkup.basead.exoplayer.no noVar) {
        int i = 0;
        while (true) {
            com.thinkup.basead.exoplayer.no[] noVarArr = this.m;
            if (i >= noVarArr.length) {
                return -1;
            }
            if (noVar == noVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public onn(Parcel parcel) {
        int i = parcel.readInt();
        this.o = i;
        this.m = new com.thinkup.basead.exoplayer.no[i];
        for (int i2 = 0; i2 < this.o; i2++) {
            this.m[i2] = (com.thinkup.basead.exoplayer.no) parcel.readParcelable(com.thinkup.basead.exoplayer.no.class.getClassLoader());
        }
    }
}
