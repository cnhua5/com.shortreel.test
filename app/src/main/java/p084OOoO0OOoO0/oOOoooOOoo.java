package p084OOoO0OOoO0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;

/* renamed from: OOoO0ɊOOoO0ͼɊ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOOoooOOoo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public byte[] m1782oOooOoOooO(List list) {
        ArrayList<? extends Parcelable> arrayListM17685oOOoooOOoo = AbstractC6464oOOoooOOoo.m17685oOOoooOOoo(list);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListM17685oOOoooOOoo);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
