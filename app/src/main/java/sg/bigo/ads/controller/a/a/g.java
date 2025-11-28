package sg.bigo.ads.controller.a.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.List;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.r;

/* loaded from: classes6.dex */
public abstract class g {
    public static final long c = r.a.a(30);

    @Nullable
    public static <T extends a> T a(List<T> list) {
        if (k.a((Collection) list)) {
            return null;
        }
        T t = (T) k.a((List) list);
        if (t != null) {
            t.d = false;
        }
        return t;
    }

    public abstract sg.bigo.ads.controller.a.k a(String str);

    @NonNull
    public String toString() {
        return super.toString();
    }

    public void a(boolean z) {
    }
}
