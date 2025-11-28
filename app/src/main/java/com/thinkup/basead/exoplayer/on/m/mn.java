package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class mn extends m0 {
    public static final Parcelable.Creator<mn> CREATOR = new Parcelable.Creator<mn>() { // from class: com.thinkup.basead.exoplayer.on.m.mn.1
        private static mn o(Parcel parcel) {
            return new mn(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ mn createFromParcel(Parcel parcel) {
            return new mn(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ mn[] newArray(int i) {
            return new mn[i];
        }

        private static mn[] o(int i) {
            return new mn[i];
        }
    };
    public final String m;
    public final String o;

    public mn(String str, String str2, String str3) {
        super(str);
        this.o = str2;
        this.m = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mn.class == obj.getClass()) {
            mn mnVar = (mn) obj;
            if (this.on.equals(mnVar.on) && m00.o((Object) this.o, (Object) mnVar.o) && m00.o((Object) this.m, (Object) mnVar.m)) {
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
        return this.on + ": value=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.on);
        parcel.writeString(this.o);
        parcel.writeString(this.m);
    }

    public mn(Parcel parcel) {
        super(parcel.readString());
        this.o = parcel.readString();
        this.m = parcel.readString();
    }
}
