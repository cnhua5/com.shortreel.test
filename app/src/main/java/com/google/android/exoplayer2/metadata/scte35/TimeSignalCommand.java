package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* loaded from: classes4.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f10703O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f10704oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i) {
            return new TimeSignalCommand[i];
        }
    }

    public /* synthetic */ TimeSignalCommand(long j, long j2, oOooOoOooO oooooooooo) {
        this(j, j2);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static long m8960oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j) {
        long jM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        if ((128 & jM17514OoOooOoOoo) != 0) {
            return 8589934591L & ((((jM17514OoOooOoOoo & 1) << 32) | c6454Oo0oOOo0oO.m17517Ooo0OOoo0O()) + j);
        }
        return -9223372036854775807L;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static TimeSignalCommand m8961oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, Ooo00Ooo00 ooo00Ooo00) {
        long jM8960oOoOoOoO = m8960oOoOoOoO(c6454Oo0oOOo0oO, j);
        return new TimeSignalCommand(jM8960oOoOoOoO, ooo00Ooo00.m17579oOooooOooo(jM8960oOoOoOoO));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f10704oOOoooOOoo);
        parcel.writeLong(this.f10703O000oO000o);
    }

    public TimeSignalCommand(long j, long j2) {
        this.f10704oOOoooOOoo = j;
        this.f10703O000oO000o = j2;
    }
}
