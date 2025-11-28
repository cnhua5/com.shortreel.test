package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* loaded from: classes4.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final List f10689oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4833oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f10701oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f10702oOooooOooo;

        public /* synthetic */ C4833oOooooOooo(int i, long j, oOooOoOooO oooooooooo) {
            this(i, j);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static C4833oOooooOooo m8956oOoOoOoO(Parcel parcel) {
            return new C4833oOooooOooo(parcel.readInt(), parcel.readLong());
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final void m8959oOOoooOOoo(Parcel parcel) {
            parcel.writeInt(this.f10701oOooOoOooO);
            parcel.writeLong(this.f10702oOooooOooo);
        }

        public C4833oOooooOooo(int i, long j) {
            this.f10701oOooOoOooO = i;
            this.f10702oOooooOooo = j;
        }
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel parcel, oOooOoOooO oooooooooo) {
        this(parcel);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static SpliceScheduleCommand m8947oOooOoOooO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
        ArrayList arrayList = new ArrayList(iM17514OoOooOoOoo);
        for (int i = 0; i < iM17514OoOooOoOoo; i++) {
            arrayList.add(oOoOoOoO.m8948O000oO000o(c6454Oo0oOOo0oO));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int size = this.f10689oOOoooOOoo.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ((oOoOoOoO) this.f10689oOOoooOOoo.get(i2)).m8953O00ooO00oo(parcel);
        }
    }

    public SpliceScheduleCommand(List list) {
        this.f10689oOOoooOOoo = Collections.unmodifiableList(list);
    }

    public SpliceScheduleCommand(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(oOoOoOoO.m8949oOOoooOOoo(parcel));
        }
        this.f10689oOOoooOOoo = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final long f10690O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final List f10691O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final boolean f10692O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final long f10693O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final int f10694O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final int f10695O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final int f10696O0o00O0o00;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final boolean f10697oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean f10698oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f10699oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final boolean f10700oOooooOooo;

        public oOoOoOoO(long j, boolean z, boolean z2, boolean z3, List list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.f10699oOooOoOooO = j;
            this.f10700oOooooOooo = z;
            this.f10698oOoOoOoO = z2;
            this.f10697oOOoooOOoo = z3;
            this.f10691O00ooO00oo = Collections.unmodifiableList(list);
            this.f10690O000oO000o = j2;
            this.f10692O0O0oO0O0o = z4;
            this.f10693O0OOoO0OOo = j3;
            this.f10694O0Oo0O0Oo0 = i;
            this.f10695O0OooO0Ooo = i2;
            this.f10696O0o00O0o00 = i3;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static oOoOoOoO m8948O000oO000o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
            boolean z;
            ArrayList arrayList;
            boolean z2;
            boolean z3;
            long j;
            boolean z4;
            long j2;
            int i;
            int i2;
            int iM17514OoOooOoOoo;
            boolean z5;
            long jM17517Ooo0OOoo0O;
            long jM17517Ooo0OOoo0O2 = c6454Oo0oOOo0oO.m17517Ooo0OOoo0O();
            boolean z6 = true;
            if ((c6454Oo0oOOo0oO.m17514OoOooOoOoo() & 128) != 0) {
                z = true;
            } else {
                z = true;
                z6 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z6) {
                arrayList = arrayList2;
                z2 = false;
                z3 = false;
                j = -9223372036854775807L;
                z4 = false;
                j2 = -9223372036854775807L;
                i = 0;
                i2 = 0;
                iM17514OoOooOoOoo = 0;
            } else {
                int iM17514OoOooOoOoo2 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                boolean z7 = (iM17514OoOooOoOoo2 & 128) != 0 ? z : false;
                boolean z8 = (iM17514OoOooOoOoo2 & 64) != 0 ? z : false;
                boolean z9 = (iM17514OoOooOoOoo2 & 32) != 0 ? z : false;
                long jM17517Ooo0OOoo0O3 = z8 ? c6454Oo0oOOo0oO.m17517Ooo0OOoo0O() : -9223372036854775807L;
                if (!z8) {
                    int iM17514OoOooOoOoo3 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    ArrayList arrayList3 = new ArrayList(iM17514OoOooOoOoo3);
                    int i3 = 0;
                    while (i3 < iM17514OoOooOoOoo3) {
                        arrayList3.add(new C4833oOooooOooo(c6454Oo0oOOo0oO.m17514OoOooOoOoo(), c6454Oo0oOOo0oO.m17517Ooo0OOoo0O(), null));
                        i3++;
                        iM17514OoOooOoOoo3 = iM17514OoOooOoOoo3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z9) {
                    long jM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                    boolean z10 = (128 & jM17514OoOooOoOoo) != 0;
                    jM17517Ooo0OOoo0O = ((((jM17514OoOooOoOoo & 1) << 32) | c6454Oo0oOOo0oO.m17517Ooo0OOoo0O()) * 1000) / 90;
                    z5 = z10;
                } else {
                    z5 = false;
                    jM17517Ooo0OOoo0O = -9223372036854775807L;
                }
                int iM17523OoooOooo = c6454Oo0oOOo0oO.m17523OoooOooo();
                int iM17514OoOooOoOoo4 = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                boolean z11 = z7;
                z4 = z5;
                z2 = z11;
                iM17514OoOooOoOoo = c6454Oo0oOOo0oO.m17514OoOooOoOoo();
                long j3 = jM17517Ooo0OOoo0O3;
                i = iM17523OoooOooo;
                i2 = iM17514OoOooOoOoo4;
                long j4 = jM17517Ooo0OOoo0O;
                arrayList = arrayList2;
                z3 = z8;
                j = j3;
                j2 = j4;
            }
            return new oOoOoOoO(jM17517Ooo0OOoo0O2, z6, z2, z3, arrayList, j, z4, j2, i, i2, iM17514OoOooOoOoo);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static oOoOoOoO m8949oOOoooOOoo(Parcel parcel) {
            return new oOoOoOoO(parcel);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final void m8953O00ooO00oo(Parcel parcel) {
            parcel.writeLong(this.f10699oOooOoOooO);
            parcel.writeByte(this.f10700oOooooOooo ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f10698oOoOoOoO ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f10697oOOoooOOoo ? (byte) 1 : (byte) 0);
            int size = this.f10691O00ooO00oo.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                ((C4833oOooooOooo) this.f10691O00ooO00oo.get(i)).m8959oOOoooOOoo(parcel);
            }
            parcel.writeLong(this.f10690O000oO000o);
            parcel.writeByte(this.f10692O0O0oO0O0o ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f10693O0OOoO0OOo);
            parcel.writeInt(this.f10694O0Oo0O0Oo0);
            parcel.writeInt(this.f10695O0OooO0Ooo);
            parcel.writeInt(this.f10696O0o00O0o00);
        }

        public oOoOoOoO(Parcel parcel) {
            this.f10699oOooOoOooO = parcel.readLong();
            this.f10700oOooooOooo = parcel.readByte() == 1;
            this.f10698oOoOoOoO = parcel.readByte() == 1;
            this.f10697oOOoooOOoo = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(C4833oOooooOooo.m8956oOoOoOoO(parcel));
            }
            this.f10691O00ooO00oo = Collections.unmodifiableList(arrayList);
            this.f10690O000oO000o = parcel.readLong();
            this.f10692O0O0oO0O0o = parcel.readByte() == 1;
            this.f10693O0OOoO0OOo = parcel.readLong();
            this.f10694O0Oo0O0Oo0 = parcel.readInt();
            this.f10695O0OooO0Ooo = parcel.readInt();
            this.f10696O0o00O0o00 = parcel.readInt();
        }
    }
}
