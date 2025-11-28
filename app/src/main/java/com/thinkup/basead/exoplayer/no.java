package com.thinkup.basead.exoplayer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.thinkup.basead.exoplayer.mn.m00;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class no implements Parcelable {
    public static final Parcelable.Creator<no> CREATOR = new Parcelable.Creator<no>() { // from class: com.thinkup.basead.exoplayer.no.1
        private static no o(Parcel parcel) {
            return new no(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ no createFromParcel(Parcel parcel) {
            return new no(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ no[] newArray(int i) {
            return new no[i];
        }

        private static no[] o(int i) {
            return new no[i];
        }
    };
    public static final long m = Long.MAX_VALUE;
    public static final int o = -1;

    @Nullable
    public final String m0;
    public final List<byte[]> mm;

    @Nullable
    public final com.thinkup.basead.exoplayer.o0.oo mn;
    public final int mo;

    @Nullable
    public final String n;
    public final long n0;
    public final int nm;
    public final float nn;
    public final int no;
    public final int o0;
    public final int o00;
    public final int o0m;

    @Nullable
    public final byte[] o0n;
    public final float o0o;

    @Nullable
    public final com.thinkup.basead.exoplayer.on.o om;
    public final int om0;
    public final int omm;

    @Nullable
    public final String omn;
    public final int omo;

    @Nullable
    public final String on;
    public final int on0;
    private int ono;

    @Nullable
    public final String oo;

    @Nullable
    public final com.thinkup.basead.exoplayer.n0.m oo0;
    public final int oom;
    public final int oon;
    public final int ooo;

    /* renamed from: com.thinkup.basead.exoplayer.no$1 */
    public class AnonymousClass1 implements Parcelable.Creator<no> {
        private static no o(Parcel parcel) {
            return new no(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ no createFromParcel(Parcel parcel) {
            return new no(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ no[] newArray(int i) {
            return new no[i];
        }

        private static no[] o(int i) {
            return new no[i];
        }
    }

    private no(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, int i4, float f, int i5, float f2, @Nullable byte[] bArr, int i6, @Nullable com.thinkup.basead.exoplayer.n0.m mVar, int i7, int i8, int i9, int i10, int i11, int i12, @Nullable String str5, int i13, long j, @Nullable List<byte[]> list, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, @Nullable com.thinkup.basead.exoplayer.on.o oVar) {
        this.n = str;
        this.on = str2;
        this.m0 = str3;
        this.oo = str4;
        this.o0 = i;
        this.mo = i2;
        this.no = i3;
        this.nm = i4;
        this.nn = f;
        this.o00 = i5 == -1 ? 0 : i5;
        this.o0o = f2 == -1.0f ? 1.0f : f2;
        this.o0n = bArr;
        this.o0m = i6;
        this.oo0 = mVar;
        this.ooo = i7;
        this.oom = i8;
        this.oon = i9;
        int i14 = i10;
        this.om0 = i14 == -1 ? 0 : i14;
        this.omo = i11 != -1 ? i11 : 0;
        this.omm = i12;
        this.omn = str5;
        this.on0 = i13;
        this.n0 = j;
        this.mm = list == null ? Collections.EMPTY_LIST : list;
        this.mn = ooVar;
        this.om = oVar;
    }

    private static no m(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return o(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, null, -1, null, ooVar);
    }

    private static no n(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new no(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    private static no o(@Nullable String str, @Nullable String str2, String str3, String str4, int i, int i2, int i3, float f, List<byte[]> list, int i4) {
        return new no(str, str2, str3, str4, i, -1, i2, i3, f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i4, null, -1, Long.MAX_VALUE, list, null, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && no.class == obj.getClass()) {
            no noVar = (no) obj;
            if (this.o0 == noVar.o0 && this.mo == noVar.mo && this.no == noVar.no && this.nm == noVar.nm && this.nn == noVar.nn && this.o00 == noVar.o00 && this.o0o == noVar.o0o && this.o0m == noVar.o0m && this.ooo == noVar.ooo && this.oom == noVar.oom && this.oon == noVar.oon && this.om0 == noVar.om0 && this.omo == noVar.omo && this.n0 == noVar.n0 && this.omm == noVar.omm && m00.o((Object) this.n, (Object) noVar.n) && m00.o((Object) this.omn, (Object) noVar.omn) && this.on0 == noVar.on0 && m00.o((Object) this.on, (Object) noVar.on) && m00.o((Object) this.m0, (Object) noVar.m0) && m00.o((Object) this.oo, (Object) noVar.oo) && m00.o(this.mn, noVar.mn) && m00.o(this.om, noVar.om) && m00.o(this.oo0, noVar.oo0) && Arrays.equals(this.o0n, noVar.o0n) && m(noVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.ono == 0) {
            String str = this.n;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31;
            String str2 = this.on;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.m0;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.oo;
            int iHashCode4 = (((((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.o0) * 31) + this.no) * 31) + this.nm) * 31) + this.ooo) * 31) + this.oom) * 31;
            String str5 = this.omn;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.on0) * 31;
            com.thinkup.basead.exoplayer.o0.oo ooVar = this.mn;
            int iHashCode6 = (iHashCode5 + (ooVar == null ? 0 : ooVar.hashCode())) * 31;
            com.thinkup.basead.exoplayer.on.o oVar = this.om;
            this.ono = iHashCode6 + (oVar != null ? oVar.hashCode() : 0);
        }
        return this.ono;
    }

    public final String toString() {
        return "Format(" + this.n + ", " + this.on + ", " + this.m0 + ", " + this.o0 + ", " + this.omn + ", [" + this.no + ", " + this.nm + ", " + this.nn + "], [" + this.ooo + ", " + this.oom + "])";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.n);
        parcel.writeString(this.on);
        parcel.writeString(this.m0);
        parcel.writeString(this.oo);
        parcel.writeInt(this.o0);
        parcel.writeInt(this.mo);
        parcel.writeInt(this.no);
        parcel.writeInt(this.nm);
        parcel.writeFloat(this.nn);
        parcel.writeInt(this.o00);
        parcel.writeFloat(this.o0o);
        m00.o(parcel, this.o0n != null);
        byte[] bArr = this.o0n;
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.o0m);
        parcel.writeParcelable(this.oo0, i);
        parcel.writeInt(this.ooo);
        parcel.writeInt(this.oom);
        parcel.writeInt(this.oon);
        parcel.writeInt(this.om0);
        parcel.writeInt(this.omo);
        parcel.writeInt(this.omm);
        parcel.writeString(this.omn);
        parcel.writeInt(this.on0);
        parcel.writeLong(this.n0);
        int size = this.mm.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeByteArray(this.mm.get(i2));
        }
        parcel.writeParcelable(this.mn, 0);
        parcel.writeParcelable(this.om, 0);
    }

    private static no m(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new no(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    public static String n(no noVar) {
        if (noVar == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(noVar.n);
        sb.append(", mimeType=");
        sb.append(noVar.m0);
        if (noVar.o0 != -1) {
            sb.append(", bitrate=");
            sb.append(noVar.o0);
        }
        if (noVar.no != -1 && noVar.nm != -1) {
            sb.append(", res=");
            sb.append(noVar.no);
            sb.append(TextureRenderKeys.KEY_IS_X);
            sb.append(noVar.nm);
        }
        if (noVar.nn != -1.0f) {
            sb.append(", fps=");
            sb.append(noVar.nn);
        }
        if (noVar.ooo != -1) {
            sb.append(", channels=");
            sb.append(noVar.ooo);
        }
        if (noVar.oom != -1) {
            sb.append(", sample_rate=");
            sb.append(noVar.oom);
        }
        if (noVar.omn != null) {
            sb.append(", language=");
            sb.append(noVar.omn);
        }
        return sb.toString();
    }

    public static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, int i5, float f2, byte[] bArr, int i6, @Nullable com.thinkup.basead.exoplayer.n0.m mVar, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return new no(str, null, str2, str3, i, i2, i3, i4, f, i5, f2, bArr, i6, mVar, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, list, ooVar, null);
    }

    private no m(int i) {
        return new no(this.n, this.on, this.m0, this.oo, this.o0, this.mo, this.no, this.nm, this.nn, i, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, this.omm, this.omn, this.on0, this.n0, this.mm, this.mn, this.om);
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, int i3, List<byte[]> list, int i4, @Nullable String str5) {
        return new no(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, -1, -1, -1, i4, str5, -1, Long.MAX_VALUE, list, null, null);
    }

    public static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, List<byte[]> list, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, @Nullable String str4) {
        return o(str, str2, str3, i, i2, i3, -1, list, ooVar, str4);
    }

    public final boolean m(no noVar) {
        if (this.mm.size() != noVar.mm.size()) {
            return false;
        }
        for (int i = 0; i < this.mm.size(); i++) {
            if (!Arrays.equals(this.mm.get(i), noVar.mm.get(i))) {
                return false;
            }
        }
        return true;
    }

    public static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, List<byte[]> list, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, @Nullable String str4) {
        return o(str, str2, str3, i, i2, i3, i4, list, ooVar, str4, null);
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, List<byte[]> list, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, @Nullable String str4, @Nullable com.thinkup.basead.exoplayer.on.o oVar) {
        return new no(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, i2, i3, i4, -1, -1, 0, str4, -1, Long.MAX_VALUE, list, ooVar, oVar);
    }

    private static no o(@Nullable String str, String str2, int i, @Nullable String str3, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return o(str, str2, (String) null, -1, i, str3, -1, ooVar, Long.MAX_VALUE, (List<byte[]>) Collections.EMPTY_LIST);
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return o(str, str2, str3, i, i2, str4, i3, ooVar, Long.MAX_VALUE, (List<byte[]>) Collections.EMPTY_LIST);
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, long j) {
        return o(str, str2, str3, i, i2, str4, -1, ooVar, j, (List<byte[]>) Collections.EMPTY_LIST);
    }

    public static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, @Nullable String str4, int i3, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar, long j, List<byte[]> list) {
        return new no(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, i3, j, list, ooVar, null);
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, List<byte[]> list, @Nullable String str4, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return new no(str, null, str2, str3, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str4, -1, Long.MAX_VALUE, list, ooVar, null);
    }

    public static no o(@Nullable String str, @Nullable String str2) {
        return new no(str, null, str2, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, null, null);
    }

    public static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return new no(str, null, str2, str3, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, ooVar, null);
    }

    public final no o(int i) {
        return new no(this.n, this.on, this.m0, this.oo, this.o0, i, this.no, this.nm, this.nn, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, this.omm, this.omn, this.on0, this.n0, this.mm, this.mn, this.om);
    }

    public final no o(long j) {
        return new no(this.n, this.on, this.m0, this.oo, this.o0, this.mo, this.no, this.nm, this.nn, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, this.omm, this.omn, this.on0, j, this.mm, this.mn, this.om);
    }

    private no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, @Nullable String str4) {
        return new no(str, this.on, str2, str3, i, this.mo, i2, i3, this.nn, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, i4, str4, this.on0, this.n0, this.mm, this.mn, this.om);
    }

    public final no o(no noVar) {
        if (this == noVar) {
            return this;
        }
        String str = noVar.n;
        String str2 = this.oo;
        if (str2 == null) {
            str2 = noVar.oo;
        }
        String str3 = str2;
        int i = this.o0;
        if (i == -1) {
            i = noVar.o0;
        }
        int i2 = i;
        float f = this.nn;
        if (f == -1.0f) {
            f = noVar.nn;
        }
        float f2 = f;
        int i3 = this.omm | noVar.omm;
        String str4 = this.omn;
        if (str4 == null) {
            str4 = noVar.omn;
        }
        return new no(str, this.on, this.m0, str3, i2, this.mo, this.no, this.nm, f2, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, i3, str4, this.on0, this.n0, this.mm, com.thinkup.basead.exoplayer.o0.oo.o(noVar.mn, this.mn), this.om);
    }

    public no(Parcel parcel) {
        this.n = parcel.readString();
        this.on = parcel.readString();
        this.m0 = parcel.readString();
        this.oo = parcel.readString();
        this.o0 = parcel.readInt();
        this.mo = parcel.readInt();
        this.no = parcel.readInt();
        this.nm = parcel.readInt();
        this.nn = parcel.readFloat();
        this.o00 = parcel.readInt();
        this.o0o = parcel.readFloat();
        this.o0n = m00.o(parcel) ? parcel.createByteArray() : null;
        this.o0m = parcel.readInt();
        this.oo0 = (com.thinkup.basead.exoplayer.n0.m) parcel.readParcelable(com.thinkup.basead.exoplayer.n0.m.class.getClassLoader());
        this.ooo = parcel.readInt();
        this.oom = parcel.readInt();
        this.oon = parcel.readInt();
        this.om0 = parcel.readInt();
        this.omo = parcel.readInt();
        this.omm = parcel.readInt();
        this.omn = parcel.readString();
        this.on0 = parcel.readInt();
        this.n0 = parcel.readLong();
        int i = parcel.readInt();
        this.mm = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.mm.add(parcel.createByteArray());
        }
        this.mn = (com.thinkup.basead.exoplayer.o0.oo) parcel.readParcelable(com.thinkup.basead.exoplayer.o0.oo.class.getClassLoader());
        this.om = (com.thinkup.basead.exoplayer.on.o) parcel.readParcelable(com.thinkup.basead.exoplayer.on.o.class.getClassLoader());
    }

    public final no o(int i, int i2) {
        return new no(this.n, this.on, this.m0, this.oo, this.o0, this.mo, this.no, this.nm, this.nn, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, i, i2, this.omm, this.omn, this.on0, this.n0, this.mm, this.mn, this.om);
    }

    public final no o(@Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return new no(this.n, this.on, this.m0, this.oo, this.o0, this.mo, this.no, this.nm, this.nn, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, this.omm, this.omn, this.on0, this.n0, this.mm, ooVar, this.om);
    }

    public final no o(@Nullable com.thinkup.basead.exoplayer.on.o oVar) {
        return new no(this.n, this.on, this.m0, this.oo, this.o0, this.mo, this.no, this.nm, this.nn, this.o00, this.o0o, this.o0n, this.o0m, this.oo0, this.ooo, this.oom, this.oon, this.om0, this.omo, this.omm, this.omn, this.on0, this.n0, this.mm, this.mn, oVar);
    }

    public final int o() {
        int i;
        int i2 = this.no;
        if (i2 == -1 || (i = this.nm) == -1) {
            return -1;
        }
        return i2 * i;
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, int i2, int i3, int i4, float f, List<byte[]> list, @Nullable com.thinkup.basead.exoplayer.o0.oo ooVar) {
        return o(str, str2, str3, i, i2, i3, i4, f, list, -1, -1.0f, null, -1, null, ooVar);
    }

    private static no o(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i, int i2, @Nullable String str5) {
        return new no(str, str2, str3, str4, i, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, str5, -1, Long.MAX_VALUE, null, null, null);
    }

    private static no o(@Nullable String str, String str2, int i, @Nullable String str3) {
        return o(str, str2, (String) null, -1, i, str3, -1, (com.thinkup.basead.exoplayer.o0.oo) null, Long.MAX_VALUE, (List<byte[]>) Collections.EMPTY_LIST);
    }
}
