package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4870oO00ooO00o;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10595O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String f10596O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String f10597O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean f10598O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int f10599O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f10600oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.icy.IcyHeaders$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public IcyHeaders[] newArray(int i) {
            return new IcyHeaders[i];
        }
    }

    public IcyHeaders(int i, String str, String str2, String str3, boolean z, int i2) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i2 == -1 || i2 > 0);
        this.f10600oOOoooOOoo = i;
        this.f10595O000oO000o = str;
        this.f10596O00ooO00oo = str2;
        this.f10597O0O0oO0O0o = str3;
        this.f10598O0OOoO0OOo = z;
        this.f10599O0Oo0O0Oo0 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.metadata.icy.IcyHeaders m8891oOooOoOooO(java.util.Map r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.metadata.icy.IcyHeaders.m8891oOooOoOooO(java.util.Map):com.google.android.exoplayer2.metadata.icy.IcyHeaders");
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo8879O0Oo0O0Oo0(C4870oO00ooO00o.C4871oOooooOooo c4871oOooooOooo) {
        String str = this.f10596O00ooO00oo;
        if (str != null) {
            c4871oOooooOooo.m9407o0Oooo0Ooo(str);
        }
        String str2 = this.f10595O000oO000o;
        if (str2 != null) {
            c4871oOooooOooo.m9398o00ooo00oo(str2);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IcyHeaders.class == obj.getClass()) {
            IcyHeaders icyHeaders = (IcyHeaders) obj;
            if (this.f10600oOOoooOOoo == icyHeaders.f10600oOOoooOOoo && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10595O000oO000o, icyHeaders.f10595O000oO000o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10596O00ooO00oo, icyHeaders.f10596O00ooO00oo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10597O0O0oO0O0o, icyHeaders.f10597O0O0oO0O0o) && this.f10598O0OOoO0OOo == icyHeaders.f10598O0OOoO0OOo && this.f10599O0Oo0O0Oo0 == icyHeaders.f10599O0Oo0O0Oo0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f10600oOOoooOOoo) * 31;
        String str = this.f10595O000oO000o;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f10596O00ooO00oo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f10597O0O0oO0O0o;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f10598O0OOoO0OOo ? 1 : 0)) * 31) + this.f10599O0Oo0O0Oo0;
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.f10596O00ooO00oo + "\", genre=\"" + this.f10595O000oO000o + "\", bitrate=" + this.f10600oOOoooOOoo + ", metadataInterval=" + this.f10599O0Oo0O0Oo0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f10600oOOoooOOoo);
        parcel.writeString(this.f10595O000oO000o);
        parcel.writeString(this.f10596O00ooO00oo);
        parcel.writeString(this.f10597O0O0oO0O0o);
        AbstractC6462OooOoOooOo.m17673oOoOOoOoOO(parcel, this.f10598O0OOoO0OOo);
        parcel.writeInt(this.f10599O0Oo0O0Oo0);
    }

    public IcyHeaders(Parcel parcel) {
        this.f10600oOOoooOOoo = parcel.readInt();
        this.f10595O000oO000o = parcel.readString();
        this.f10596O00ooO00oo = parcel.readString();
        this.f10597O0O0oO0O0o = parcel.readString();
        this.f10598O0OOoO0OOo = AbstractC6462OooOoOooOo.m17656oO0OooO0Oo(parcel);
        this.f10599O0Oo0O0Oo0 = parcel.readInt();
    }
}
