package p193o0O0Oo0O0O;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Pair;
import p186o00o0o00o0.C6313ooOoOooOoO;
import p289oo000oo000.oOooOoOooO;

/* renamed from: o0O0OƱo0O0OĦƱ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOooOoOooO implements C6313ooOoOooOoO.InterfaceC6314oOooooOooo {
    public oOooOoOooO(C6333oOooooOooo c6333oOooooOooo) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object m16816oOooOoOooO(IBinder iBinder) {
        return oOooOoOooO.AbstractBinderC0708oOooOoOooO.m18533oOooooOooo(iBinder);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Object m16817oOooooOooo(Object obj) {
        p289oo000oo000.oOooOoOooO oooooooooo = (p289oo000oo000.oOooOoOooO) obj;
        if (oooooooooo == null) {
            return null;
        }
        oOooOoOooO.AbstractBinderC0708oOooOoOooO.C0709oOooOoOooO c0709oOooOoOooO = (oOooOoOooO.AbstractBinderC0708oOooOoOooO.C0709oOooOoOooO) oooooooooo;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            c0709oOooOoOooO.f18467oOOoooOOoo.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            parcelObtain = Parcel.obtain();
            parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                c0709oOooOoOooO.f18467oOOoooOOoo.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                boolean z = parcelObtain2.readInt() != 0;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return new Pair(string, Boolean.valueOf(z));
            } finally {
            }
        } finally {
        }
    }
}
