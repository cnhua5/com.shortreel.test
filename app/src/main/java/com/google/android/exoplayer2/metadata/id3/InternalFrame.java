package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10628O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10629O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f10630O0O0oO0O0o;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.InternalFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int i) {
            return new InternalFrame[i];
        }
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f10628O000oO000o = str;
        this.f10629O00ooO00oo = str2;
        this.f10630O0O0oO0O0o = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && InternalFrame.class == obj.getClass()) {
            InternalFrame internalFrame = (InternalFrame) obj;
            if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10629O00ooO00oo, internalFrame.f10629O00ooO00oo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10628O000oO000o, internalFrame.f10628O000oO000o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10630O0O0oO0O0o, internalFrame.f10630O0O0oO0O0o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10628O000oO000o;
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10629O00ooO00oo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10630O0O0oO0O0o;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f10627oOOoooOOoo + ": domain=" + this.f10628O000oO000o + ", description=" + this.f10629O00ooO00oo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10627oOOoooOOoo);
        parcel.writeString(this.f10628O000oO000o);
        parcel.writeString(this.f10630O0O0oO0O0o);
    }

    public InternalFrame(Parcel parcel) {
        super("----");
        this.f10628O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10629O00ooO00oo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10630O0O0oO0O0o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
    }
}
