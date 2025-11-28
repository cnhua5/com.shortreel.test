package sg.bigo.ads.api.core;

import android.os.Parcel;
import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public final class m implements sg.bigo.ads.api.a.j, sg.bigo.ads.common.f {
    public long a = 0;

    @Override // sg.bigo.ads.common.f
    public final void a(@NonNull Parcel parcel) {
        parcel.writeLong(this.a);
    }

    @Override // sg.bigo.ads.common.f
    public final void b(@NonNull Parcel parcel) {
        this.a = parcel.readLong();
    }

    public final String toString() {
        return "{value=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // sg.bigo.ads.api.a.j
    public final boolean a(int i) {
        return (this.a & (1 << i)) != 0;
    }
}
