package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10609O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f10610O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f10611O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final long f10612O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final long f10613O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final Id3Frame[] f10614O0OooO0Ooo;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.ChapterFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i) {
            return new ChapterFrame[i];
        }
    }

    public ChapterFrame(String str, int i, int i2, long j, long j2, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f10609O000oO000o = str;
        this.f10610O00ooO00oo = i;
        this.f10611O0O0oO0O0o = i2;
        this.f10612O0OOoO0OOo = j;
        this.f10613O0Oo0O0Oo0 = j2;
        this.f10614O0OooO0Ooo = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterFrame.class == obj.getClass()) {
            ChapterFrame chapterFrame = (ChapterFrame) obj;
            if (this.f10610O00ooO00oo == chapterFrame.f10610O00ooO00oo && this.f10611O0O0oO0O0o == chapterFrame.f10611O0O0oO0O0o && this.f10612O0OOoO0OOo == chapterFrame.f10612O0OOoO0OOo && this.f10613O0Oo0O0Oo0 == chapterFrame.f10613O0Oo0O0Oo0 && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10609O000oO000o, chapterFrame.f10609O000oO000o) && Arrays.equals(this.f10614O0OooO0Ooo, chapterFrame.f10614O0OooO0Ooo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10610O00ooO00oo) * 31) + this.f10611O0O0oO0O0o) * 31) + ((int) this.f10612O0OOoO0OOo)) * 31) + ((int) this.f10613O0Oo0O0Oo0)) * 31;
        String str = this.f10609O000oO000o;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10609O000oO000o);
        parcel.writeInt(this.f10610O00ooO00oo);
        parcel.writeInt(this.f10611O0O0oO0O0o);
        parcel.writeLong(this.f10612O0OOoO0OOo);
        parcel.writeLong(this.f10613O0Oo0O0Oo0);
        parcel.writeInt(this.f10614O0OooO0Ooo.length);
        for (Id3Frame id3Frame : this.f10614O0OooO0Ooo) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f10609O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10610O00ooO00oo = parcel.readInt();
        this.f10611O0O0oO0O0o = parcel.readInt();
        this.f10612O0OOoO0OOo = parcel.readLong();
        this.f10613O0Oo0O0Oo0 = parcel.readLong();
        int i = parcel.readInt();
        this.f10614O0OooO0Ooo = new Id3Frame[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f10614O0OooO0Ooo[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
