package sg.bigo.ads.common.u.b;

import android.content.Context;
import androidx.annotation.NonNull;
import sg.bigo.ads.common.u.a;

/* loaded from: classes8.dex */
public final class a<T extends sg.bigo.ads.common.u.a> extends c<T> {
    public a(int i, @NonNull T t, Context context) {
        this(i, t, false, context);
    }

    @Override // sg.bigo.ads.common.u.b.c
    @NonNull
    public final String a() {
        return super.a();
    }

    public a(int i, @NonNull T t, boolean z, Context context) {
        super(i, t, z, context);
    }

    public a(@NonNull T t, Context context) {
        this(sg.bigo.ads.common.y.a.a(), t, context);
    }
}
