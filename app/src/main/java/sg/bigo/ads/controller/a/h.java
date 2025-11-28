package sg.bigo.ads.controller.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class h {

    @Nullable
    public final String a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final String e;

    public h(@Nullable String str, boolean z) {
        this(str, true, z, 0, "success");
    }

    public static h a(@Nullable String str, boolean z, int i, String str2) {
        return new h(str, false, z, i, str2);
    }

    @NonNull
    public final String toString() {
        return super.toString();
    }

    public h(@Nullable String str, boolean z, boolean z2, int i, String str2) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = i;
        this.e = str2;
    }
}
