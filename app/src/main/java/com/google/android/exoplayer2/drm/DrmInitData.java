package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.O0o00O0o00;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public int f10413O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final String f10414O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final int f10415O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş */
    public final SchemeData[] f10416oOOoooOOoo;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new oOooOoOooO();

        /* renamed from: O000oŠO000o͗Š */
        public final UUID f10417O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final String f10418O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final String f10419O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final byte[] f10420O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş */
        public int f10421oOOoooOOoo;

        /* renamed from: com.google.android.exoplayer2.drm.DrmInitData$SchemeData$oOooOęoOooOၑę */
        public class oOooOoOooO implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: oOooOęoOooOၑę */
            public SchemeData createFromParcel(Parcel parcel) {
                return new SchemeData(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: oOoooĚoOoooюĚ */
            public SchemeData[] newArray(int i) {
                return new SchemeData[i];
            }
        }

        public SchemeData(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10418O00ooO00oo, schemeData.f10418O00ooO00oo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10419O0O0oO0O0o, schemeData.f10419O0O0oO0O0o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10417O000oO000o, schemeData.f10417O000oO000o) && Arrays.equals(this.f10420O0OOoO0OOo, schemeData.f10420O0OOoO0OOo);
        }

        public int hashCode() {
            if (this.f10421oOOoooOOoo == 0) {
                int iHashCode = this.f10417O000oO000o.hashCode() * 31;
                String str = this.f10418O00ooO00oo;
                this.f10421oOOoooOOoo = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f10419O0O0oO0O0o.hashCode()) * 31) + Arrays.hashCode(this.f10420O0OOoO0OOo);
            }
            return this.f10421oOOoooOOoo;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean m8653oOoOoOoO(UUID uuid) {
            return O0o00O0o00.f9956oOooOoOooO.equals(this.f10417O000oO000o) || uuid.equals(this.f10417O000oO000o);
        }

        /* renamed from: oOooOęoOooOၑę */
        public SchemeData m8654oOooOoOooO(byte[] bArr) {
            return new SchemeData(this.f10417O000oO000o, this.f10418O00ooO00oo, this.f10419O0O0oO0O0o, bArr);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f10417O000oO000o.getMostSignificantBits());
            parcel.writeLong(this.f10417O000oO000o.getLeastSignificantBits());
            parcel.writeString(this.f10418O00ooO00oo);
            parcel.writeString(this.f10419O0O0oO0O0o);
            parcel.writeByteArray(this.f10420O0OOoO0OOo);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this.f10417O000oO000o = (UUID) AbstractC6466oOooOoOooO.m17693O000oO000o(uuid);
            this.f10418O00ooO00oo = str;
            this.f10419O0O0oO0O0o = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(str2);
            this.f10420O0OOoO0OOo = bArr;
        }

        public SchemeData(Parcel parcel) {
            this.f10417O000oO000o = new UUID(parcel.readLong(), parcel.readLong());
            this.f10418O00ooO00oo = parcel.readString();
            this.f10419O0O0oO0O0o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
            this.f10420O0OOoO0OOo = parcel.createByteArray();
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DrmInitData$oOooOęoOooOၑę */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę */
        public DrmInitData createFromParcel(Parcel parcel) {
            return new DrmInitData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ */
        public DrmInitData[] newArray(int i) {
            return new DrmInitData[i];
        }
    }

    public DrmInitData(List list) {
        this(null, false, (SchemeData[]) list.toArray(new SchemeData[0]));
    }

    /* renamed from: O000oŠO000o͗Š */
    public SchemeData m8650O000oO000o(int i) {
        return this.f10416oOOoooOOoo[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10414O00ooO00oo, drmInitData.f10414O00ooO00oo) && Arrays.equals(this.f10416oOOoooOOoo, drmInitData.f10416oOOoooOOoo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f10413O000oO000o == 0) {
            String str = this.f10414O00ooO00oo;
            this.f10413O000oO000o = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f10416oOOoooOOoo);
        }
        return this.f10413O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public DrmInitData m8651oOoOoOoO(String str) {
        return AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10414O00ooO00oo, str) ? this : new DrmInitData(str, false, this.f10416oOOoooOOoo);
    }

    @Override // java.util.Comparator
    /* renamed from: oOooOęoOooOၑę */
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        UUID uuid = O0o00O0o00.f9956oOooOoOooO;
        return uuid.equals(schemeData.f10417O000oO000o) ? uuid.equals(schemeData2.f10417O000oO000o) ? 0 : 1 : schemeData.f10417O000oO000o.compareTo(schemeData2.f10417O000oO000o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10414O00ooO00oo);
        parcel.writeTypedArray(this.f10416oOOoooOOoo, 0);
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this(null, schemeDataArr);
    }

    public DrmInitData(String str, SchemeData... schemeDataArr) {
        this(str, true, schemeDataArr);
    }

    public DrmInitData(String str, boolean z, SchemeData... schemeDataArr) {
        this.f10414O00ooO00oo = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f10416oOOoooOOoo = schemeDataArr;
        this.f10415O0O0oO0O0o = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(Parcel parcel) {
        this.f10414O00ooO00oo = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR));
        this.f10416oOOoooOOoo = schemeDataArr;
        this.f10415O0O0oO0O0o = schemeDataArr.length;
    }
}
