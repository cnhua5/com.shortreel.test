package com.thinkup.basead.exoplayer.o0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class oo implements Parcelable, Comparator<o> {
    public static final Parcelable.Creator<oo> CREATOR = new Parcelable.Creator<oo>() { // from class: com.thinkup.basead.exoplayer.o0.oo.1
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
    public final int m;
    private final o[] n;

    @Nullable
    public final String o;
    private int o0;

    public static final class o implements Parcelable {
        public static final Parcelable.Creator<o> CREATOR = new Parcelable.Creator<o>() { // from class: com.thinkup.basead.exoplayer.o0.oo.o.1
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
        public final byte[] n;

        @Nullable
        public final String o;
        public final boolean o0;
        private final UUID om;
        private int oo;

        public o(UUID uuid, String str, byte[] bArr) {
            this(uuid, str, bArr, (byte) 0);
        }

        private boolean m(o oVar) {
            return o() && !oVar.o() && o(oVar.om);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof o)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            o oVar = (o) obj;
            return m00.o((Object) this.o, (Object) oVar.o) && m00.o((Object) this.m, (Object) oVar.m) && m00.o(this.om, oVar.om) && Arrays.equals(this.n, oVar.n);
        }

        public final int hashCode() {
            if (this.oo == 0) {
                int iHashCode = this.om.hashCode() * 31;
                String str = this.o;
                this.oo = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.m.hashCode()) * 31) + Arrays.hashCode(this.n);
            }
            return this.oo;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.om.getMostSignificantBits());
            parcel.writeLong(this.om.getLeastSignificantBits());
            parcel.writeString(this.o);
            parcel.writeString(this.m);
            parcel.writeByteArray(this.n);
            parcel.writeByte(this.o0 ? (byte) 1 : (byte) 0);
        }

        private o(UUID uuid, String str, byte[] bArr, byte b) {
            this(uuid, (String) null, str, bArr);
        }

        public final boolean o(UUID uuid) {
            return com.thinkup.basead.exoplayer.m.on00.equals(this.om) || uuid.equals(this.om);
        }

        private o(UUID uuid, @Nullable String str, String str2, byte[] bArr) {
            this.om = (UUID) com.thinkup.basead.exoplayer.mn.o.o(uuid);
            this.o = str;
            this.m = (String) com.thinkup.basead.exoplayer.mn.o.o(str2);
            this.n = bArr;
            this.o0 = false;
        }

        public final boolean o() {
            return this.n != null;
        }

        public o(Parcel parcel) {
            this.om = new UUID(parcel.readLong(), parcel.readLong());
            this.o = parcel.readString();
            this.m = parcel.readString();
            this.n = parcel.createByteArray();
            this.o0 = parcel.readByte() != 0;
        }
    }

    public oo(List<o> list) {
        this(null, false, (o[]) list.toArray(new o[list.size()]));
    }

    @Nullable
    public static oo o(@Nullable oo ooVar, @Nullable oo ooVar2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (ooVar != null) {
            str = ooVar.o;
            for (o oVar : ooVar.n) {
                if (oVar.o()) {
                    arrayList.add(oVar);
                }
            }
        } else {
            str = null;
        }
        if (ooVar2 != null) {
            if (str == null) {
                str = ooVar2.o;
            }
            int size = arrayList.size();
            for (o oVar2 : ooVar2.n) {
                if (oVar2.o() && !o(arrayList, size, oVar2.om)) {
                    arrayList.add(oVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new oo(str, arrayList);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(o oVar, o oVar2) {
        o oVar3 = oVar;
        o oVar4 = oVar2;
        UUID uuid = com.thinkup.basead.exoplayer.m.on00;
        return uuid.equals(oVar3.om) ? uuid.equals(oVar4.om) ? 0 : 1 : oVar3.om.compareTo(oVar4.om);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oo.class == obj.getClass()) {
            oo ooVar = (oo) obj;
            if (m00.o((Object) this.o, (Object) ooVar.o) && Arrays.equals(this.n, ooVar.n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.o0 == 0) {
            String str = this.o;
            this.o0 = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.n);
        }
        return this.o0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o);
        parcel.writeTypedArray(this.n, 0);
    }

    private oo(String str, List<o> list) {
        this(str, false, (o[]) list.toArray(new o[list.size()]));
    }

    private oo(o... oVarArr) {
        this((String) null, oVarArr);
    }

    private oo(@Nullable String str, o... oVarArr) {
        this(str, true, oVarArr);
    }

    private oo(@Nullable String str, boolean z, o... oVarArr) {
        this.o = str;
        oVarArr = z ? (o[]) oVarArr.clone() : oVarArr;
        Arrays.sort(oVarArr, this);
        this.n = oVarArr;
        this.m = oVarArr.length;
    }

    public oo(Parcel parcel) {
        this.o = parcel.readString();
        o[] oVarArr = (o[]) parcel.createTypedArray(o.CREATOR);
        this.n = oVarArr;
        this.m = oVarArr.length;
    }

    @Deprecated
    private o o(UUID uuid) {
        for (o oVar : this.n) {
            if (oVar.o(uuid)) {
                return oVar;
            }
        }
        return null;
    }

    public final o o(int i) {
        return this.n[i];
    }

    public final oo o(@Nullable String str) {
        return m00.o((Object) this.o, (Object) str) ? this : new oo(str, false, this.n);
    }

    private static int o(o oVar, o oVar2) {
        UUID uuid = com.thinkup.basead.exoplayer.m.on00;
        if (uuid.equals(oVar.om)) {
            return uuid.equals(oVar2.om) ? 0 : 1;
        }
        return oVar.om.compareTo(oVar2.om);
    }

    private static boolean o(ArrayList<o> arrayList, int i, UUID uuid) {
        for (int i2 = 0; i2 < i; i2++) {
            if (arrayList.get(i2).om.equals(uuid)) {
                return true;
            }
        }
        return false;
    }
}
