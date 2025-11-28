package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class n extends m0 {
    public static final Parcelable.Creator<n> CREATOR = new Parcelable.Creator<n>() { // from class: com.thinkup.basead.exoplayer.on.m.n.1
        private static n o(Parcel parcel) {
            return new n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ n createFromParcel(Parcel parcel) {
            return new n(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ n[] newArray(int i) {
            return new n[i];
        }

        private static n[] o(int i) {
            return new n[i];
        }
    };
    public static final String o = "CHAP";
    public final String m;
    private final m0[] m0;
    public final int n;
    public final int o0;
    public final long om;
    public final long oo;

    public n(String str, int i, int i2, long j, long j2, m0[] m0VarArr) {
        super("CHAP");
        this.m = str;
        this.n = i;
        this.o0 = i2;
        this.oo = j;
        this.om = j2;
        this.m0 = m0VarArr;
    }

    private int o() {
        return this.m0.length;
    }

    @Override // com.thinkup.basead.exoplayer.on.m.m0, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (this.n == nVar.n && this.o0 == nVar.o0 && this.oo == nVar.oo && this.om == nVar.om && m00.o((Object) this.m, (Object) nVar.m) && Arrays.equals(this.m0, nVar.m0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((this.n + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.o0) * 31) + ((int) this.oo)) * 31) + ((int) this.om)) * 31;
        String str = this.m;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o0);
        parcel.writeLong(this.oo);
        parcel.writeLong(this.om);
        parcel.writeInt(this.m0.length);
        for (m0 m0Var : this.m0) {
            parcel.writeParcelable(m0Var, 0);
        }
    }

    private m0 o(int i) {
        return this.m0[i];
    }

    public n(Parcel parcel) {
        super("CHAP");
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.o0 = parcel.readInt();
        this.oo = parcel.readLong();
        this.om = parcel.readLong();
        int i = parcel.readInt();
        this.m0 = new m0[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.m0[i2] = (m0) parcel.readParcelable(m0.class.getClassLoader());
        }
    }
}
