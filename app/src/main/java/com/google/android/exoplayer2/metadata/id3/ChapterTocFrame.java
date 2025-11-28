package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10615O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean f10616O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f10617O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final String[] f10618O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final Id3Frame[] f10619O0Oo0O0Oo0;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.ChapterTocFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i) {
            return new ChapterTocFrame[i];
        }
    }

    public ChapterTocFrame(String str, boolean z, boolean z2, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f10615O000oO000o = str;
        this.f10616O00ooO00oo = z;
        this.f10617O0O0oO0O0o = z2;
        this.f10618O0OOoO0OOo = strArr;
        this.f10619O0Oo0O0Oo0 = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ChapterTocFrame.class == obj.getClass()) {
            ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
            if (this.f10616O00ooO00oo == chapterTocFrame.f10616O00ooO00oo && this.f10617O0O0oO0O0o == chapterTocFrame.f10617O0O0oO0O0o && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10615O000oO000o, chapterTocFrame.f10615O000oO000o) && Arrays.equals(this.f10618O0OOoO0OOo, chapterTocFrame.f10618O0OOoO0OOo) && Arrays.equals(this.f10619O0Oo0O0Oo0, chapterTocFrame.f10619O0Oo0O0Oo0)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (this.f10616O00ooO00oo ? 1 : 0)) * 31) + (this.f10617O0O0oO0O0o ? 1 : 0)) * 31;
        String str = this.f10615O000oO000o;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10615O000oO000o);
        parcel.writeByte(this.f10616O00ooO00oo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10617O0O0oO0O0o ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f10618O0OOoO0OOo);
        parcel.writeInt(this.f10619O0Oo0O0Oo0.length);
        for (Id3Frame id3Frame : this.f10619O0Oo0O0Oo0) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f10615O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10616O00ooO00oo = parcel.readByte() != 0;
        this.f10617O0O0oO0O0o = parcel.readByte() != 0;
        this.f10618O0OOoO0OOo = (String[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createStringArray());
        int i = parcel.readInt();
        this.f10619O0Oo0O0Oo0 = new Id3Frame[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.f10619O0Oo0O0Oo0[i2] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
