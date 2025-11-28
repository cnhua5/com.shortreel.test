package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10623O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10624O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f10625O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final byte[] f10626O0OOoO0OOo;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.GeobFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f10623O000oO000o = str;
        this.f10624O00ooO00oo = str2;
        this.f10625O0O0oO0O0o = str3;
        this.f10626O0OOoO0OOo = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && GeobFrame.class == obj.getClass()) {
            GeobFrame geobFrame = (GeobFrame) obj;
            if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10623O000oO000o, geobFrame.f10623O000oO000o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10624O00ooO00oo, geobFrame.f10624O00ooO00oo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10625O0O0oO0O0o, geobFrame.f10625O0O0oO0O0o) && Arrays.equals(this.f10626O0OOoO0OOo, geobFrame.f10626O0OOoO0OOo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10623O000oO000o;
        int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10624O00ooO00oo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10625O0O0oO0O0o;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f10626O0OOoO0OOo);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f10627oOOoooOOoo + ": mimeType=" + this.f10623O000oO000o + ", filename=" + this.f10624O00ooO00oo + ", description=" + this.f10625O0O0oO0O0o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10623O000oO000o);
        parcel.writeString(this.f10624O00ooO00oo);
        parcel.writeString(this.f10625O0O0oO0O0o);
        parcel.writeByteArray(this.f10626O0OOoO0OOo);
    }

    public GeobFrame(Parcel parcel) {
        super("GEOB");
        this.f10623O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10624O00ooO00oo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10625O0O0oO0O0o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10626O0OOoO0OOo = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
