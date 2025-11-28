package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* loaded from: classes4.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f10670O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final byte[] f10671O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f10672oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.PrivateCommand$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i) {
            return new PrivateCommand[i];
        }
    }

    public /* synthetic */ PrivateCommand(Parcel parcel, oOooOoOooO oooooooooo) {
        this(parcel);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static PrivateCommand m8937oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i, long j) {
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr, 0, i2);
        return new PrivateCommand(jM17517Ooo0OOoo0O, bArr, j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f10672oOOoooOOoo);
        parcel.writeLong(this.f10670O000oO000o);
        parcel.writeByteArray(this.f10671O00ooO00oo);
    }

    public PrivateCommand(long j, byte[] bArr, long j2) {
        this.f10672oOOoooOOoo = j2;
        this.f10670O000oO000o = j;
        this.f10671O00ooO00oo = bArr;
    }

    public PrivateCommand(Parcel parcel) {
        this.f10672oOOoooOOoo = parcel.readLong();
        this.f10670O000oO000o = parcel.readLong();
        this.f10671O00ooO00oo = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
