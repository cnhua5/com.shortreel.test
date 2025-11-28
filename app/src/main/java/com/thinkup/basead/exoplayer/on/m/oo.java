package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class oo extends m0 {
    public static final Parcelable.Creator<oo> CREATOR = new Parcelable.Creator<oo>() { // from class: com.thinkup.basead.exoplayer.on.m.oo.1
        private static oo o(Parcel parcel) {
            return new oo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ oo createFromParcel(Parcel parcel) {
            return new oo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ oo[] newArray(int i) {
            return new oo[i];
        }

        private static oo[] o(int i) {
            return new oo[i];
        }
    };
    public static final String o = "COMM";
    public final String m;
    public final String n;
    public final String o0;

    public oo(String str, String str2, String str3) {
        super("COMM");
        this.m = str;
        this.n = str2;
        this.o0 = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oo.class == obj.getClass()) {
            oo ooVar = (oo) obj;
            if (m00.o((Object) this.n, (Object) ooVar.n) && m00.o((Object) this.m, (Object) ooVar.m) && m00.o((Object) this.o0, (Object) ooVar.o0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.m;
        int iHashCode = ((str != null ? str.hashCode() : 0) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
        String str2 = this.n;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.o0;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.thinkup.basead.exoplayer.on.m.m0
    public final String toString() {
        return this.on + ": language=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.on);
        parcel.writeString(this.m);
        parcel.writeString(this.o0);
    }

    public oo(Parcel parcel) {
        super("COMM");
        this.m = parcel.readString();
        this.n = parcel.readString();
        this.o0 = parcel.readString();
    }
}
