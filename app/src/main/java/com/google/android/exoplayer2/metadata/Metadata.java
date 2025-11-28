package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.common.primitives.O0OOoO0OOo;
import java.util.Arrays;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public final long f10573O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public final Entry[] f10574oOOoooOOoo;

    public interface Entry extends Parcelable {
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        default void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) {
        }

        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default C4857o0o0o0o0 getWrappedMetadataFormat() {
            return null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.Metadata$oOooOęoOooOၑę */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ */
        public Metadata[] newArray(int i) {
            return new Metadata[i];
        }
    }

    public Metadata(Entry... entryArr) {
        this(-9223372036854775807L, entryArr);
    }

    /* renamed from: O000oŠO000o͗Š */
    public Metadata m8874O000oO000o(long j) {
        return this.f10573O000oO000o == j ? this : new Metadata(j, this.f10574oOOoooOOoo);
    }

    /* renamed from: O00ooťO00ooӂť */
    public Entry m8875O00ooO00oo(int i) {
        return this.f10574oOOoooOOoo[i];
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public int m8876O0O0oO0O0o() {
        return this.f10574oOOoooOOoo.length;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Metadata.class == obj.getClass()) {
            Metadata metadata = (Metadata) obj;
            if (Arrays.equals(this.f10574oOOoooOOoo, metadata.f10574oOOoooOOoo) && this.f10573O000oO000o == metadata.f10573O000oO000o) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f10574oOOoooOOoo) * 31) + O0OOoO0OOo.m11191oOoOoOoO(this.f10573O000oO000o);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public Metadata m8877oOoOoOoO(Metadata metadata) {
        return metadata == null ? this : m8878oOooOoOooO(metadata.f10574oOOoooOOoo);
    }

    /* renamed from: oOooOęoOooOၑę */
    public Metadata m8878oOooOoOooO(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.f10573O000oO000o, (Entry[]) AbstractC6462OooOoOooOo.m17652oO00OoO00O(this.f10574oOOoooOOoo, entryArr));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f10574oOOoooOOoo));
        if (this.f10573O000oO000o == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f10573O000oO000o;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10574oOOoooOOoo.length);
        for (Entry entry : this.f10574oOOoooOOoo) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.f10573O000oO000o);
    }

    public Metadata(long j, Entry... entryArr) {
        this.f10573O000oO000o = j;
        this.f10574oOOoooOOoo = entryArr;
    }

    public Metadata(List list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j, List list) {
        this(j, (Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Parcel parcel) {
        this.f10574oOOoooOOoo = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.f10574oOOoooOOoo;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                this.f10573O000oO000o = parcel.readLong();
                return;
            }
        }
    }
}
