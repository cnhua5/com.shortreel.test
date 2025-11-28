package com.thinkup.basead.m0;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.thinkup.basead.ui.MraidBannerTUView;
import com.thinkup.basead.ui.SdkBannerTUView;
import com.thinkup.core.common.on.oom;
import java.util.Map;

/* loaded from: classes7.dex */
public final class m extends n {
    private final String mn;
    com.thinkup.basead.on.o o;

    public m(Context context, oom oomVar, String str, boolean z) {
        super(context, oomVar, str, z);
        this.mn = m.class.getSimpleName();
    }

    public final View m() {
        if (o()) {
            return this.on.nm() ? new MraidBannerTUView(this.n, this.o0, this.on, this.o) : new SdkBannerTUView(this.n, this.o0, this.on, this.o);
        }
        return null;
    }

    @Override // com.thinkup.basead.m0.n
    public final void n() {
        this.o = null;
    }

    @Override // com.thinkup.basead.m0.o
    public final void o(Activity activity, Map<String, Object> map) {
    }

    public final void o(com.thinkup.basead.on.o oVar) {
        this.o = oVar;
    }
}
