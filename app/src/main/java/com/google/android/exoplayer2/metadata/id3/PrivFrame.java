package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10636O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final byte[] f10637O00ooO00oo;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.PrivFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PrivFrame createFromParcel(Parcel parcel) {
            return new PrivFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PrivFrame[] newArray(int i) {
            return new PrivFrame[i];
        }
    }

    public PrivFrame(String str, byte[] bArr) {
        super("PRIV");
        this.f10636O000oO000o = str;
        this.f10637O00ooO00oo = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PrivFrame.class == obj.getClass()) {
            PrivFrame privFrame = (PrivFrame) obj;
            if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10636O000oO000o, privFrame.f10636O000oO000o) && Arrays.equals(this.f10637O00ooO00oo, privFrame.f10637O00ooO00oo)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f10636O000oO000o;
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f10637O00ooO00oo);
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f10627oOOoooOOoo + ": owner=" + this.f10636O000oO000o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10636O000oO000o);
        parcel.writeByteArray(this.f10637O00ooO00oo);
    }

    public PrivFrame(Parcel parcel) {
        super("PRIV");
        this.f10636O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10637O00ooO00oo = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
