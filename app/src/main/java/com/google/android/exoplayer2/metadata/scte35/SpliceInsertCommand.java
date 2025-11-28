package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.Ooo00Ooo00;

/* loaded from: classes4.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final boolean f10673O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean f10674O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f10675O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean f10676O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final long f10677O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final long f10678O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final List f10679O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean f10680O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final long f10681O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final int f10682O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final int f10683O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final int f10684O0oOoO0oOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f10685oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4832oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f10686oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f10687oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f10688oOooooOooo;

        public /* synthetic */ C4832oOooooOooo(int i, long j, long j2, oOooOoOooO oooooooooo) {
            this(i, j, j2);
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static C4832oOooooOooo m8943oOooOoOooO(Parcel parcel) {
            return new C4832oOooooOooo(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m8944oOooooOooo(Parcel parcel) {
            parcel.writeInt(this.f10687oOooOoOooO);
            parcel.writeLong(this.f10688oOooooOooo);
            parcel.writeLong(this.f10686oOoOoOoO);
        }

        public C4832oOooooOooo(int i, long j, long j2) {
            this.f10687oOooOoOooO = i;
            this.f10688oOooooOooo = j;
            this.f10686oOoOoOoO = j2;
        }
    }

    public /* synthetic */ SpliceInsertCommand(Parcel parcel, oOooOoOooO oooooooooo) {
        this(parcel);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static SpliceInsertCommand m8940oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, Ooo00Ooo00 ooo00Ooo00) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iM17514OoOooOoOoo;
        int iM17514OoOooOoOoo2;
        boolean z5;
        int i2;
        long jM8960oOoOoOoO;
        long jM17517Ooo0OOoo0O = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
        boolean z6 = (c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM17517Ooo0OOoo0O2 = -9223372036854775807L;
        if (z6) {
            list = list2;
            j2 = -9223372036854775807L;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i = 0;
            iM17514OoOooOoOoo = 0;
            iM17514OoOooOoOoo2 = 0;
        } else {
            int iM17514OoOooOoOoo3 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            boolean z7 = (iM17514OoOooOoOoo3 & 128) != 0;
            boolean z8 = (iM17514OoOooOoOoo3 & 64) != 0;
            boolean z9 = (iM17514OoOooOoOoo3 & 32) != 0;
            boolean z10 = (iM17514OoOooOoOoo3 & 16) != 0;
            long jM8960oOoOoOoO2 = (!z8 || z10) ? -9223372036854775807L : TimeSignalCommand.m8960oOoOoOoO(c6454Oo0oOOo0oO, j);
            if (!z8) {
                int iM17514OoOooOoOoo4 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                ArrayList arrayList = new ArrayList(iM17514OoOooOoOoo4);
                int i3 = 0;
                while (i3 < iM17514OoOooOoOoo4) {
                    int iM17514OoOooOoOoo5 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    if (z10) {
                        i2 = iM17514OoOooOoOoo4;
                        jM8960oOoOoOoO = -9223372036854775807L;
                    } else {
                        i2 = iM17514OoOooOoOoo4;
                        jM8960oOoOoOoO = TimeSignalCommand.m8960oOoOoOoO(c6454Oo0oOOo0oO, j);
                    }
                    arrayList.add(new C4832oOooooOooo(iM17514OoOooOoOoo5, jM8960oOoOoOoO, ooo00Ooo00.m17579oOooooOooo(jM8960oOoOoOoO), null));
                    i3++;
                    iM17514OoOooOoOoo4 = i2;
                }
                list2 = arrayList;
            }
            if (z9) {
                long jM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                boolean z11 = (128 & jM17514OoOooOoOoo) != 0;
                jM17517Ooo0OOoo0O2 = ((((jM17514OoOooOoOoo & 1) << 32) | c6454Oo0oOOo0oO.m17517Ooo0OOoo0O()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
            }
            int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
            long j3 = jM8960oOoOoOoO2;
            j2 = jM17517Ooo0OOoo0O2;
            jM17517Ooo0OOoo0O2 = j3;
            iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
            i = iM17523OoooOooo;
            z4 = z5;
            z = z7;
            z2 = z8;
            list = list2;
            z3 = z10;
        }
        return new SpliceInsertCommand(jM17517Ooo0OOoo0O, z6, z, z2, z3, jM17517Ooo0OOoo0O2, ooo00Ooo00.m17579oOooooOooo(jM17517Ooo0OOoo0O2), list, z4, j2, i, iM17514OoOooOoOoo, iM17514OoOooOoOoo2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f10685oOOoooOOoo);
        parcel.writeByte(this.f10673O000oO000o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10674O00ooO00oo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10675O0O0oO0O0o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f10676O0OOoO0OOo ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f10677O0Oo0O0Oo0);
        parcel.writeLong(this.f10678O0OooO0Ooo);
        int size = this.f10679O0o00O0o00.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ((C4832oOooooOooo) this.f10679O0o00O0o00.get(i2)).m8944oOooooOooo(parcel);
        }
        parcel.writeByte(this.f10680O0o0OO0o0O ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f10681O0o0oO0o0o);
        parcel.writeInt(this.f10682O0oO0O0oO0);
        parcel.writeInt(this.f10683O0oOOO0oOO);
        parcel.writeInt(this.f10684O0oOoO0oOo);
    }

    public SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List list, boolean z5, long j4, int i, int i2, int i3) {
        this.f10685oOOoooOOoo = j;
        this.f10673O000oO000o = z;
        this.f10674O00ooO00oo = z2;
        this.f10675O0O0oO0O0o = z3;
        this.f10676O0OOoO0OOo = z4;
        this.f10677O0Oo0O0Oo0 = j2;
        this.f10678O0OooO0Ooo = j3;
        this.f10679O0o00O0o00 = Collections.unmodifiableList(list);
        this.f10680O0o0OO0o0O = z5;
        this.f10681O0o0oO0o0o = j4;
        this.f10682O0oO0O0oO0 = i;
        this.f10683O0oOOO0oOO = i2;
        this.f10684O0oOoO0oOo = i3;
    }

    public SpliceInsertCommand(Parcel parcel) {
        this.f10685oOOoooOOoo = parcel.readLong();
        this.f10673O000oO000o = parcel.readByte() == 1;
        this.f10674O00ooO00oo = parcel.readByte() == 1;
        this.f10675O0O0oO0O0o = parcel.readByte() == 1;
        this.f10676O0OOoO0OOo = parcel.readByte() == 1;
        this.f10677O0Oo0O0Oo0 = parcel.readLong();
        this.f10678O0OooO0Ooo = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(C4832oOooooOooo.m8943oOooOoOooO(parcel));
        }
        this.f10679O0o00O0o00 = Collections.unmodifiableList(arrayList);
        this.f10680O0o0OO0o0O = parcel.readByte() == 1;
        this.f10681O0o0oO0o0o = parcel.readLong();
        this.f10682O0oO0O0oO0 = parcel.readInt();
        this.f10683O0oOOO0oOO = parcel.readInt();
        this.f10684O0oOoO0oOo = parcel.readInt();
    }
}
