package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

@Deprecated
/* loaded from: classes4.dex */
public class VorbisComment implements Metadata.Entry {
    public static final Parcelable.Creator<VorbisComment> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10593O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f10594oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.flac.VorbisComment$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public VorbisComment createFromParcel(Parcel parcel) {
            return new VorbisComment(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public VorbisComment[] newArray(int i) {
            return new VorbisComment[i];
        }
    }

    public VorbisComment(String str, String str2) {
        this.f10594oOOoooOOoo = str;
        this.f10593O000oO000o = str2;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) {
        String str = this.f10594oOOoooOOoo;
        str.getClass();
        switch (str) {
            case "ALBUM":
                c4871oOooooOooo.m9388OoooOooo(this.f10593O000oO000o);
                break;
            case "TITLE":
                c4871oOooooOooo.m9411o0o0o0o0(this.f10593O000oO000o);
                break;
            case "DESCRIPTION":
                c4871oOooooOooo.m9393o00O0o00O0(this.f10593O000oO000o);
                break;
            case "ALBUMARTIST":
                c4871oOooooOooo.m9385Oooo0Oooo0(this.f10593O000oO000o);
                break;
            case "ARTIST":
                c4871oOooooOooo.m9387OooooOoooo(this.f10593O000oO000o);
                break;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.f10594oOOoooOOoo.equals(vorbisComment.f10594oOOoooOOoo) && this.f10593O000oO000o.equals(vorbisComment.f10593O000oO000o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10594oOOoooOOoo.hashCode()) * 31) + this.f10593O000oO000o.hashCode();
    }

    public String toString() {
        return "VC: " + this.f10594oOOoooOOoo + "=" + this.f10593O000oO000o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10594oOOoooOOoo);
        parcel.writeString(this.f10593O000oO000o);
    }

    public VorbisComment(Parcel parcel) {
        this.f10594oOOoooOOoo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10593O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
    }
}
