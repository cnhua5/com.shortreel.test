package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.base.O000oO000o;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* loaded from: classes4.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10585O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10586O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f10587O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int f10588O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int f10589O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int f10590O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final byte[] f10591O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f10592oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.flac.PictureFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PictureFrame[] newArray(int i) {
            return new PictureFrame[i];
        }
    }

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f10592oOOoooOOoo = i;
        this.f10585O000oO000o = str;
        this.f10586O00ooO00oo = str2;
        this.f10587O0O0oO0O0o = i2;
        this.f10588O0OOoO0OOo = i3;
        this.f10589O0Oo0O0Oo0 = i4;
        this.f10590O0OooO0Ooo = i5;
        this.f10591O0o00O0o00 = bArr;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static PictureFrame m8886oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17498O0oo0O0oo0 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        String strM17515OoOoOoOo = c6454Oo0oOOo0oO.m17515OoOoOoOo(c6454Oo0oOOo0oO.m17498O0oo0O0oo0(), O000oO000o.f12352oOooOoOooO);
        String strM17512OoOO0OoOO0 = c6454Oo0oOOo0oO.m17512OoOO0OoOO0(c6454Oo0oOOo0oO.m17498O0oo0O0oo0());
        int iM17498O0oo0O0oo02 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo03 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo04 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo05 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        int iM17498O0oo0O0oo06 = c6454Oo0oOOo0oO.m17498O0oo0O0oo0();
        byte[] bArr = new byte[iM17498O0oo0O0oo06];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, iM17498O0oo0O0oo06);
        return new PictureFrame(iM17498O0oo0O0oo0, strM17515OoOoOoOo, strM17512OoOO0OoOO0, iM17498O0oo0O0oo02, iM17498O0oo0O0oo03, iM17498O0oo0O0oo04, iM17498O0oo0O0oo05, bArr);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) {
        c4871oOooooOooo.m9381Ooo00Ooo00(this.f10591O0o00O0o00, this.f10592oOOoooOOoo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PictureFrame.class == obj.getClass()) {
            PictureFrame pictureFrame = (PictureFrame) obj;
            if (this.f10592oOOoooOOoo == pictureFrame.f10592oOOoooOOoo && this.f10585O000oO000o.equals(pictureFrame.f10585O000oO000o) && this.f10586O00ooO00oo.equals(pictureFrame.f10586O00ooO00oo) && this.f10587O0O0oO0O0o == pictureFrame.f10587O0O0oO0O0o && this.f10588O0OOoO0OOo == pictureFrame.f10588O0OOoO0OOo && this.f10589O0Oo0O0Oo0 == pictureFrame.f10589O0Oo0O0Oo0 && this.f10590O0OooO0Ooo == pictureFrame.f10590O0OooO0Ooo && Arrays.equals(this.f10591O0o00O0o00, pictureFrame.f10591O0o00O0o00)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10592oOOoooOOoo) * 31) + this.f10585O000oO000o.hashCode()) * 31) + this.f10586O00ooO00oo.hashCode()) * 31) + this.f10587O0O0oO0O0o) * 31) + this.f10588O0OOoO0OOo) * 31) + this.f10589O0Oo0O0Oo0) * 31) + this.f10590O0OooO0Ooo) * 31) + Arrays.hashCode(this.f10591O0o00O0o00);
    }

    public String toString() {
        return "Picture: mimeType=" + this.f10585O000oO000o + ", description=" + this.f10586O00ooO00oo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10592oOOoooOOoo);
        parcel.writeString(this.f10585O000oO000o);
        parcel.writeString(this.f10586O00ooO00oo);
        parcel.writeInt(this.f10587O0O0oO0O0o);
        parcel.writeInt(this.f10588O0OOoO0OOo);
        parcel.writeInt(this.f10589O0Oo0O0Oo0);
        parcel.writeInt(this.f10590O0OooO0Ooo);
        parcel.writeByteArray(this.f10591O0o00O0o00);
    }

    public PictureFrame(Parcel parcel) {
        this.f10592oOOoooOOoo = parcel.readInt();
        this.f10585O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10586O00ooO00oo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10587O0O0oO0O0o = parcel.readInt();
        this.f10588O0OOoO0OOo = parcel.readInt();
        this.f10589O0Oo0O0Oo0 = parcel.readInt();
        this.f10590O0OooO0Ooo = parcel.readInt();
        this.f10591O0o00O0o00 = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
