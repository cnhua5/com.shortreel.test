package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class o extends m0 {
    public static final Parcelable.Creator<o> CREATOR = new Parcelable.Creator<o>() { // from class: com.thinkup.basead.exoplayer.on.m.o.1
        private static o o(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ o[] newArray(int i) {
            return new o[i];
        }

        private static o[] o(int i) {
            return new o[i];
        }
    };
    public static final String o = "APIC";
    public final String m;
    public final String n;
    public final int o0;
    public final byte[] oo;

    public o(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.m = str;
        this.n = str2;
        this.o0 = i;
        this.oo = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.o0 == oVar.o0 && m00.o((Object) this.m, (Object) oVar.m) && m00.o((Object) this.n, (Object) oVar.n) && Arrays.equals(this.oo, oVar.oo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.o0 + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
        String str = this.m;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.n;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.oo);
    }

    @Override // com.thinkup.basead.exoplayer.on.m.m0
    public final String toString() {
        return this.on + ": mimeType=" + this.m + ", description=" + this.n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeInt(this.o0);
        parcel.writeByteArray(this.oo);
    }

    public o(Parcel parcel) {
        super("APIC");
        this.m = parcel.readString();
        this.n = parcel.readString();
        this.o0 = parcel.readInt();
        this.oo = parcel.createByteArray();
    }
}
