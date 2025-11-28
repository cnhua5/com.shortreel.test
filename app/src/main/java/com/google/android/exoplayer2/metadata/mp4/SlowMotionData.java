package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import com.google.common.base.O0o00O0o00;
import com.google.common.collect.AbstractC5178O0oOOO0oOO;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f10652oOOoooOOoo;

    public static final class Segment implements Parcelable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final long f10654O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final int f10655O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f10656oOOoooOOoo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final Comparator f10653O0O0oO0O0o = new Comparator() { // from class: OOoOɄOOoOаɄ.oOooOęoOooOၑę
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                SlowMotionData.Segment segment = (SlowMotionData.Segment) obj;
                SlowMotionData.Segment segment2 = (SlowMotionData.Segment) obj2;
                return AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10837O000oO000o(segment.f10656oOOoooOOoo, segment2.f10656oOOoooOOoo).mo10837O000oO000o(segment.f10654O000oO000o, segment2.f10654O000oO000o).mo10842oOOoooOOoo(segment.f10655O00ooO00oo, segment2.f10655O00ooO00oo).mo10841O0Oo0O0Oo0();
            }
        };
        public static final Parcelable.Creator<Segment> CREATOR = new oOooOoOooO();

        /* renamed from: com.google.android.exoplayer2.metadata.mp4.SlowMotionData$Segment$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Segment createFromParcel(Parcel parcel) {
                return new Segment(parcel.readLong(), parcel.readLong(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Segment[] newArray(int i) {
                return new Segment[i];
            }
        }

        public Segment(long j, long j2, int i) {
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(j < j2);
            this.f10656oOOoooOOoo = j;
            this.f10654O000oO000o = j2;
            this.f10655O00ooO00oo = i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Segment.class == obj.getClass()) {
                Segment segment = (Segment) obj;
                if (this.f10656oOOoooOOoo == segment.f10656oOOoooOOoo && this.f10654O000oO000o == segment.f10654O000oO000o && this.f10655O00ooO00oo == segment.f10655O00ooO00oo) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return O0o00O0o00.m10675oOooooOooo(Long.valueOf(this.f10656oOOoooOOoo), Long.valueOf(this.f10654O000oO000o), Integer.valueOf(this.f10655O00ooO00oo));
        }

        public String toString() {
            return AbstractC6462OooOoOooOo.m17605Oo0o0Oo0o0("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f10656oOOoooOOoo), Long.valueOf(this.f10654O000oO000o), Integer.valueOf(this.f10655O00ooO00oo));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.f10656oOOoooOOoo);
            parcel.writeLong(this.f10654O000oO000o);
            parcel.writeInt(this.f10655O00ooO00oo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.mp4.SlowMotionData$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SlowMotionData createFromParcel(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, Segment.class.getClassLoader());
            return new SlowMotionData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SlowMotionData[] newArray(int i) {
            return new SlowMotionData[i];
        }
    }

    public SlowMotionData(List list) {
        this.f10652oOOoooOOoo = list;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!m8923oOooOoOooO(list));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static boolean m8923oOooOoOooO(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j = ((Segment) list.get(0)).f10654O000oO000o;
        for (int i = 1; i < list.size(); i++) {
            if (((Segment) list.get(i)).f10656oOOoooOOoo < j) {
                return true;
            }
            j = ((Segment) list.get(i)).f10654O000oO000o;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f10652oOOoooOOoo.equals(((SlowMotionData) obj).f10652oOOoooOOoo);
    }

    public int hashCode() {
        return this.f10652oOOoooOOoo.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f10652oOOoooOOoo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f10652oOOoooOOoo);
    }
}
