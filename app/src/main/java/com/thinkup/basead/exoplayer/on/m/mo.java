package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class mo extends m0 {
    public static final Parcelable.Creator<mo> CREATOR = new Parcelable.Creator<mo>() { // from class: com.thinkup.basead.exoplayer.on.m.mo.1
        private static mo o(Parcel parcel) {
            return new mo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ mo createFromParcel(Parcel parcel) {
            return new mo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ mo[] newArray(int i) {
            return new mo[i];
        }

        private static mo[] o(int i) {
            return new mo[i];
        }
    };
    public static final String o = "----";
    public final String m;
    public final String n;
    public final String o0;

    public mo(String str, String str2, String str3) {
        super("----");
        this.m = str;
        this.n = str2;
        this.o0 = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mo.class == obj.getClass()) {
            mo moVar = (mo) obj;
            if (m00.o((Object) this.n, (Object) moVar.n) && m00.o((Object) this.m, (Object) moVar.m) && m00.o((Object) this.o0, (Object) moVar.o0)) {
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
        return this.on + ": domain=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.on);
        parcel.writeString(this.m);
        parcel.writeString(this.o0);
    }

    public mo(Parcel parcel) {
        super("----");
        this.m = (String) com.thinkup.basead.exoplayer.mn.o.o(parcel.readString());
        this.n = (String) com.thinkup.basead.exoplayer.mn.o.o(parcel.readString());
        this.o0 = (String) com.thinkup.basead.exoplayer.mn.o.o(parcel.readString());
    }
}
