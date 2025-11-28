package com.thinkup.basead.exoplayer.on.o;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.on.o;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class o implements o.InterfaceC0479o {
    public static final Parcelable.Creator<o> CREATOR = new Parcelable.Creator<o>() { // from class: com.thinkup.basead.exoplayer.on.o.o.1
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
    public final String m;
    public final long n;
    public final String o;
    public final long o0;
    public final byte[] om;
    private int on;
    public final long oo;

    public o(String str, String str2, long j, long j2, byte[] bArr, long j3) {
        this.o = str;
        this.m = str2;
        this.n = j;
        this.oo = j2;
        this.om = bArr;
        this.o0 = j3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.o0 == oVar.o0 && this.n == oVar.n && this.oo == oVar.oo && m00.o((Object) this.o, (Object) oVar.o) && m00.o((Object) this.m, (Object) oVar.m) && Arrays.equals(this.om, oVar.om)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.on == 0) {
            String str = this.o;
            int iHashCode = ((str != null ? str.hashCode() : 0) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
            String str2 = this.m;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.o0;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.n;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.oo;
            this.on = ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.om);
        }
        return this.on;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.o + ", id=" + this.oo + ", value=" + this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o);
        parcel.writeString(this.m);
        parcel.writeLong(this.o0);
        parcel.writeLong(this.n);
        parcel.writeLong(this.oo);
        parcel.writeByteArray(this.om);
    }

    public o(Parcel parcel) {
        this.o = parcel.readString();
        this.m = parcel.readString();
        this.o0 = parcel.readLong();
        this.n = parcel.readLong();
        this.oo = parcel.readLong();
        this.om = parcel.createByteArray();
    }
}
