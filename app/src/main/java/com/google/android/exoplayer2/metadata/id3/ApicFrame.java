package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10604O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10605O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final int f10606O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final byte[] f10607O0OOoO0OOo;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.ApicFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ApicFrame createFromParcel(Parcel parcel) {
            return new ApicFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public ApicFrame[] newArray(int i) {
            return new ApicFrame[i];
        }
    }

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f10604O000oO000o = str;
        this.f10605O00ooO00oo = str2;
        this.f10606O0O0oO0O0o = i;
        this.f10607O0OOoO0OOo = bArr;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) {
        c4871oOooooOooo.m9381Ooo00Ooo00(this.f10607O0OOoO0OOo, this.f10606O0O0oO0O0o);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ApicFrame.class == obj.getClass()) {
            ApicFrame apicFrame = (ApicFrame) obj;
            if (this.f10606O0O0oO0O0o == apicFrame.f10606O0O0oO0O0o && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10604O000oO000o, apicFrame.f10604O000oO000o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10605O00ooO00oo, apicFrame.f10605O00ooO00oo) && Arrays.equals(this.f10607O0OOoO0OOo, apicFrame.f10607O0OOoO0OOo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10606O0O0oO0O0o) * 31;
        String str = this.f10604O000oO000o;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10605O00ooO00oo;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f10607O0OOoO0OOo);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f10627oOOoooOOoo + ": mimeType=" + this.f10604O000oO000o + ", description=" + this.f10605O00ooO00oo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10604O000oO000o);
        parcel.writeString(this.f10605O00ooO00oo);
        parcel.writeInt(this.f10606O0O0oO0O0o);
        parcel.writeByteArray(this.f10607O0OOoO0OOo);
    }

    public ApicFrame(Parcel parcel) {
        super("APIC");
        this.f10604O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10605O00ooO00oo = parcel.readString();
        this.f10606O0O0oO0O0o = parcel.readInt();
        this.f10607O0OOoO0OOo = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
