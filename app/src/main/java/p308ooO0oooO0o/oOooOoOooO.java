package p308ooO0oooO0o;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: ooO0oǼooO0oοǼ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO implements IInterface {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f18642O000oO000o = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final IBinder f18643oOOoooOOoo;

    public oOooOoOooO(IBinder iBinder) {
        this.f18643oOOoooOOoo = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f18643oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Parcel m18622oOoOoOoO(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f18643oOOoooOOoo.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Parcel m18623oOooooOooo() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f18642O000oO000o);
        return parcelObtain;
    }
}
