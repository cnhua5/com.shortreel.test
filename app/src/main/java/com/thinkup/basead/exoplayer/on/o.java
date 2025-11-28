package com.thinkup.basead.exoplayer.on;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes7.dex */
public final class o implements Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new Parcelable.Creator<o>() { // from class: com.thinkup.basead.exoplayer.on.o.1
        private static o o(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ o[] newArray(int i) {
            return new o[0];
        }

        private static o[] o() {
            return new o[0];
        }
    };
    private final InterfaceC0479o[] o;

    /* renamed from: com.thinkup.basead.exoplayer.on.o$o, reason: collision with other inner class name */
    public interface InterfaceC0479o extends Parcelable {
    }

    public o(InterfaceC0479o... interfaceC0479oArr) {
        this.o = interfaceC0479oArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.o, ((o) obj).o);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.o);
    }

    public final int o() {
        return this.o.length;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o.length);
        for (InterfaceC0479o interfaceC0479o : this.o) {
            parcel.writeParcelable(interfaceC0479o, 0);
        }
    }

    public final InterfaceC0479o o(int i) {
        return this.o[i];
    }

    public o(List<? extends InterfaceC0479o> list) {
        InterfaceC0479o[] interfaceC0479oArr = new InterfaceC0479o[list.size()];
        this.o = interfaceC0479oArr;
        list.toArray(interfaceC0479oArr);
    }

    public o(Parcel parcel) {
        this.o = new InterfaceC0479o[parcel.readInt()];
        int i = 0;
        while (true) {
            InterfaceC0479o[] interfaceC0479oArr = this.o;
            if (i >= interfaceC0479oArr.length) {
                return;
            }
            interfaceC0479oArr[i] = (InterfaceC0479o) parcel.readParcelable(InterfaceC0479o.class.getClassLoader());
            i++;
        }
    }
}
