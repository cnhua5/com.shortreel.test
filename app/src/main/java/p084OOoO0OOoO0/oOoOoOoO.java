package p084OOoO0OOoO0;

import android.os.Bundle;
import android.os.Parcel;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOoO0ɊOOoO0ͼɊ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Oo00oOo00o m1783oOooOoOooO(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return AbstractC6464oOOoooOOoo.m17688oOooooOooo(C1116oOooooOooo.f2308Oooo0Oooo0, (ArrayList) AbstractC6466oOooOoOooO.m17693O000oO000o(bundle.getParcelableArrayList("c")));
    }
}
