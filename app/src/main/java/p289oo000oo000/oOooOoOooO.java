package p289oo000oo000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* renamed from: oo000ưoo000ວư.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public interface oOooOoOooO extends IInterface {

    /* renamed from: oo000ưoo000ວư.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static abstract class AbstractBinderC0708oOooOoOooO extends Binder implements oOooOoOooO {

        /* renamed from: oo000ưoo000ວư.oOooOęoOooOၑę$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static class C0709oOooOoOooO implements oOooOoOooO {

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public IBinder f18467oOOoooOOoo;

            public C0709oOooOoOooO(IBinder iBinder) {
                this.f18467oOOoooOOoo = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18467oOOoooOOoo;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOooOoOooO m18533oOooooOooo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof oOooOoOooO)) ? new C0709oOooOoOooO(iBinder) : (oOooOoOooO) iInterfaceQueryLocalInterface;
        }
    }
}
