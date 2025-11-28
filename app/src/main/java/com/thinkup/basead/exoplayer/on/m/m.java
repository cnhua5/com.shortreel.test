package com.thinkup.basead.exoplayer.on.m;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class m extends m0 {
    public static final Parcelable.Creator<m> CREATOR = new Parcelable.Creator<m>() { // from class: com.thinkup.basead.exoplayer.on.m.m.1
        private static m o(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ m[] newArray(int i) {
            return new m[i];
        }

        private static m[] o(int i) {
            return new m[i];
        }
    };
    public final byte[] o;

    public m(String str, byte[] bArr) {
        super(str);
        this.o = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (this.on.equals(mVar.on) && Arrays.equals(this.o, mVar.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.on.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31) + Arrays.hashCode(this.o);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.on);
        parcel.writeByteArray(this.o);
    }

    public m(Parcel parcel) {
        super(parcel.readString());
        this.o = parcel.createByteArray();
    }
}
