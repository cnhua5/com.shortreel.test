package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class n0 extends m0 {
    public static final Parcelable.Creator<n0> CREATOR = new Parcelable.Creator<n0>() { // from class: com.thinkup.basead.exoplayer.on.m.n0.1
        private static n0 o(Parcel parcel) {
            return new n0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ n0 createFromParcel(Parcel parcel) {
            return new n0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ n0[] newArray(int i) {
            return new n0[i];
        }

        private static n0[] o(int i) {
            return new n0[i];
        }
    };
    public final String m;
    public final String o;

    public n0(String str, String str2, String str3) {
        super(str);
        this.o = str2;
        this.m = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n0.class == obj.getClass()) {
            n0 n0Var = (n0) obj;
            if (this.on.equals(n0Var.on) && m00.o((Object) this.o, (Object) n0Var.o) && m00.o((Object) this.m, (Object) n0Var.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.on.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
        String str = this.o;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.m;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.thinkup.basead.exoplayer.on.m.m0
    public final String toString() {
        return this.on + ": url=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.on);
        parcel.writeString(this.o);
        parcel.writeString(this.m);
    }

    public n0(Parcel parcel) {
        super(parcel.readString());
        this.o = parcel.readString();
        this.m = parcel.readString();
    }
}
