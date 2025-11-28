package sg.bigo.ads.controller.a;

import android.os.Parcel;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.n;

/* loaded from: classes6.dex */
public class k implements sg.bigo.ads.common.f {
    String a;
    public boolean b;
    private String c;

    public k() {
    }

    @Override // sg.bigo.ads.common.f
    @CallSuper
    public void a(@NonNull Parcel parcel) {
        parcel.writeString(this.c);
        parcel.writeString(this.a);
        n.a(parcel, this.b);
    }

    @Override // sg.bigo.ads.common.f
    @CallSuper
    public void b(@NonNull Parcel parcel) {
        this.c = n.a(parcel, "");
        this.a = n.a(parcel, "");
        this.b = n.b(parcel, false);
    }

    @NonNull
    public String toString() {
        return super.toString();
    }

    public k(String str, String str2, boolean z) {
        this.c = str;
        this.a = str2;
        this.b = z;
    }
}
