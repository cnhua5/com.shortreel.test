package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator<BinaryFrame> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final byte[] f10608O000oO000o;

    /* renamed from: com.google.android.exoplayer2.metadata.id3.BinaryFrame$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BinaryFrame createFromParcel(Parcel parcel) {
            return new BinaryFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public BinaryFrame[] newArray(int i) {
            return new BinaryFrame[i];
        }
    }

    public BinaryFrame(String str, byte[] bArr) {
        super(str);
        this.f10608O000oO000o = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BinaryFrame.class == obj.getClass()) {
            BinaryFrame binaryFrame = (BinaryFrame) obj;
            if (this.f10627oOOoooOOoo.equals(binaryFrame.f10627oOOoooOOoo) && Arrays.equals(this.f10608O000oO000o, binaryFrame.f10608O000oO000o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10627oOOoooOOoo.hashCode()) * 31) + Arrays.hashCode(this.f10608O000oO000o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10627oOOoooOOoo);
        parcel.writeByteArray(this.f10608O000oO000o);
    }

    public BinaryFrame(Parcel parcel) {
        super((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString()));
        this.f10608O000oO000o = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
