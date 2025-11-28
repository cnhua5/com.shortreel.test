package sg.bigo.ads.controller.b;

import android.os.Parcel;
import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sg.bigo.ads.api.a.k;
import sg.bigo.ads.common.n;

/* loaded from: classes6.dex */
public final class g implements k, sg.bigo.ads.common.f {
    boolean a = true;
    boolean b = false;
    int c = 0;

    @Override // sg.bigo.ads.common.f
    public final void a(@NonNull Parcel parcel) {
        n.a(parcel, this.a);
        n.a(parcel, this.b);
        parcel.writeInt(this.c);
    }

    @Override // sg.bigo.ads.common.f
    public final void b(@NonNull Parcel parcel) {
        this.a = n.b(parcel, true);
        this.a = n.b(parcel, false);
        this.c = n.a(parcel, 0);
    }

    @Override // sg.bigo.ads.api.a.k
    public final int c() {
        return this.c;
    }

    @NonNull
    public final String toString() {
        return "{isNativeVideoClickable=" + this.a + ", isNativeVideoClickable=" + this.a + ", clickTriggerType=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // sg.bigo.ads.api.a.k
    public final boolean a() {
        return this.a;
    }

    @Override // sg.bigo.ads.api.a.k
    public final boolean b() {
        return this.b;
    }
}
