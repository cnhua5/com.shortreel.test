package sg.bigo.ads.controller;

import androidx.annotation.NonNull;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes6.dex */
public abstract class b implements e<sg.bigo.ads.controller.g.a, String, Object> {
    @Override // sg.bigo.ads.controller.e
    public final /* bridge */ /* synthetic */ void a(int i, @NonNull sg.bigo.ads.controller.g.a aVar, @NonNull String[] strArr) {
        a(i, strArr);
    }

    public abstract void a(int i, @NonNull String str);

    public final void a(int i, @NonNull String... strArr) {
        a(i, (String) k.b(strArr));
    }
}
