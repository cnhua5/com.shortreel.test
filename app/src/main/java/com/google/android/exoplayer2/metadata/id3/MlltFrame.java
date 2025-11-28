package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int f10631O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f10632O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f10633O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int[] f10634O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int[] f10635O0Oo0O0Oo0;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.MlltFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i) {
            return new MlltFrame[i];
        }
    }

    public MlltFrame(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super(androidx.media3.extractor.metadata.id3.MlltFrame.ID);
        this.f10631O000oO000o = i;
        this.f10632O00ooO00oo = i2;
        this.f10633O0O0oO0O0o = i3;
        this.f10634O0OOoO0OOo = iArr;
        this.f10635O0Oo0O0Oo0 = iArr2;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MlltFrame.class == obj.getClass()) {
            MlltFrame mlltFrame = (MlltFrame) obj;
            if (this.f10631O000oO000o == mlltFrame.f10631O000oO000o && this.f10632O00ooO00oo == mlltFrame.f10632O00ooO00oo && this.f10633O0O0oO0O0o == mlltFrame.f10633O0O0oO0O0o && Arrays.equals(this.f10634O0OOoO0OOo, mlltFrame.f10634O0OOoO0OOo) && Arrays.equals(this.f10635O0Oo0O0Oo0, mlltFrame.f10635O0Oo0O0Oo0)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10631O000oO000o) * 31) + this.f10632O00ooO00oo) * 31) + this.f10633O0O0oO0O0o) * 31) + Arrays.hashCode(this.f10634O0OOoO0OOo)) * 31) + Arrays.hashCode(this.f10635O0Oo0O0Oo0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10631O000oO000o);
        parcel.writeInt(this.f10632O00ooO00oo);
        parcel.writeInt(this.f10633O0O0oO0O0o);
        parcel.writeIntArray(this.f10634O0OOoO0OOo);
        parcel.writeIntArray(this.f10635O0Oo0O0Oo0);
    }

    public MlltFrame(Parcel parcel) {
        super(androidx.media3.extractor.metadata.id3.MlltFrame.ID);
        this.f10631O000oO000o = parcel.readInt();
        this.f10632O00ooO00oo = parcel.readInt();
        this.f10633O0O0oO0O0o = parcel.readInt();
        this.f10634O0OOoO0OOo = (int[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createIntArray());
        this.f10635O0Oo0O0Oo0 = (int[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createIntArray());
    }
}
