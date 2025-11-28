package com.thinkup.basead.exoplayer.n0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class m implements Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new Parcelable.Creator<m>() { // from class: com.thinkup.basead.exoplayer.n0.m.1
        private static m o(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ m[] newArray(int i) {
            return new m[0];
        }

        private static m[] o() {
            return new m[0];
        }
    };
    public final int m;
    public final int n;
    public final int o;
    public final byte[] o0;
    private int oo;

    private m(int i, int i2, int i3, byte[] bArr) {
        this.o = i;
        this.m = i2;
        this.n = i3;
        this.o0 = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (this.o == mVar.o && this.m == mVar.m && this.n == mVar.n && Arrays.equals(this.o0, mVar.o0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.oo == 0) {
            this.oo = ((((((this.o + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + this.m) * 31) + this.n) * 31) + Arrays.hashCode(this.o0);
        }
        return this.oo;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.o0 != null);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        m00.o(parcel, this.o0 != null);
        byte[] bArr = this.o0;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
    }

    public m(Parcel parcel) {
        this.o = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readInt();
        this.o0 = m00.o(parcel) ? parcel.createByteArray() : null;
    }
}
