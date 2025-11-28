package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10641O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10642O00ooO00oo;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.UrlLinkFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public UrlLinkFrame createFromParcel(Parcel parcel) {
            return new UrlLinkFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public UrlLinkFrame[] newArray(int i) {
            return new UrlLinkFrame[i];
        }
    }

    public UrlLinkFrame(String str, String str2, String str3) {
        super(str);
        this.f10641O000oO000o = str2;
        this.f10642O00ooO00oo = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && UrlLinkFrame.class == obj.getClass()) {
            UrlLinkFrame urlLinkFrame = (UrlLinkFrame) obj;
            if (this.f10627oOOoooOOoo.equals(urlLinkFrame.f10627oOOoooOOoo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10641O000oO000o, urlLinkFrame.f10641O000oO000o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10642O00ooO00oo, urlLinkFrame.f10642O00ooO00oo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10627oOOoooOOoo.hashCode()) * 31;
        String str = this.f10641O000oO000o;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10642O00ooO00oo;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f10627oOOoooOOoo + ": url=" + this.f10642O00ooO00oo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10627oOOoooOOoo);
        parcel.writeString(this.f10641O000oO000o);
        parcel.writeString(this.f10642O00ooO00oo);
    }

    public UrlLinkFrame(Parcel parcel) {
        super((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString()));
        this.f10641O000oO000o = parcel.readString();
        this.f10642O00ooO00oo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
    }
}
