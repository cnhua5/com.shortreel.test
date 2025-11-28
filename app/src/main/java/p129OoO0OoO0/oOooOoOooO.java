package p129OoO0OoO0;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p308ooO0oooO0o.AbstractBinderC6605oOooooOooo;
import p308ooO0oooO0o.oOoOoOoO;

/* renamed from: OoO0ɠOoO0ೊɠ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public interface oOooOoOooO extends IInterface {

    /* renamed from: OoO0ɠOoO0ೊɠ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static abstract class AbstractBinderC0039oOooOoOooO extends AbstractBinderC6605oOooooOooo implements oOooOoOooO {

        /* renamed from: OoO0ɠOoO0ೊɠ.oOooOęoOooOၑę$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static class C0040oOooOoOooO extends p308ooO0oooO0o.oOooOoOooO implements oOooOoOooO {
            public C0040oOooOoOooO(IBinder iBinder) {
                super(iBinder);
            }

            @Override // p129OoO0OoO0.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final Bundle mo3081oOooOoOooO(Bundle bundle) {
                Parcel parcelM18623oOooooOooo = m18623oOooooOooo();
                oOoOoOoO.m18621oOooooOooo(parcelM18623oOooooOooo, bundle);
                Parcel parcelM18622oOoOoOoO = m18622oOoOoOoO(parcelM18623oOooooOooo);
                Bundle bundle2 = (Bundle) oOoOoOoO.m18620oOooOoOooO(parcelM18622oOoOoOoO, Bundle.CREATOR);
                parcelM18622oOoOoOoO.recycle();
                return bundle2;
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOooOoOooO m3082oOooooOooo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            return iInterfaceQueryLocalInterface instanceof oOooOoOooO ? (oOooOoOooO) iInterfaceQueryLocalInterface : new C0040oOooOoOooO(iBinder);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    Bundle mo3081oOooOoOooO(Bundle bundle);
}
