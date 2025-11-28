package sg.bigo.ads;

import android.content.Context;
import android.os.Parcel;
import sg.bigo.ads.common.e;
import sg.bigo.ads.common.n;

/* loaded from: classes.dex */
public final class a extends e {
    public String a;

    public a(Context context) {
        super(context);
    }

    @Override // sg.bigo.ads.common.e
    public final String a() {
        return "bigo_app.dat";
    }

    @Override // sg.bigo.ads.common.e
    public final String b() {
        return "bigo_app.dat";
    }

    @Override // sg.bigo.ads.common.f
    public final void a(Parcel parcel) {
        parcel.writeString(this.a);
    }

    @Override // sg.bigo.ads.common.f
    public final void b(Parcel parcel) {
        this.a = n.a(parcel, "");
    }
}
