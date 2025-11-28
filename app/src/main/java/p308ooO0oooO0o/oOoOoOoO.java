package p308ooO0oooO0o;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: ooO0oǼooO0oοǼ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOoOoOoO {
    static {
        oOoOoOoO.class.getClassLoader();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Parcelable m18620oOooOoOooO(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m18621oOooooOooo(Parcel parcel, Parcelable parcelable) {
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
    }
}
