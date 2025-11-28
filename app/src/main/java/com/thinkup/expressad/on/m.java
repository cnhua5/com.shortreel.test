package com.thinkup.expressad.on;

import android.content.Context;
import com.thinkup.expressad.foundation.on.om.nm;
import com.thinkup.expressad.n;
import java.util.Map;

/* loaded from: classes7.dex */
public final class m implements n {
    public static Map<String, String> o;
    private Context m;
    private boolean n = false;

    private void o() {
        this.n = false;
        try {
            nm.o(this.m);
            com.thinkup.expressad.foundation.m.o.o().o(o, this.m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.expressad.n
    public final void o(Map<String, String> map, Context context) {
        Context applicationContext = context.getApplicationContext();
        this.m = applicationContext;
        o = map;
        this.n = false;
        try {
            nm.o(applicationContext);
            com.thinkup.expressad.foundation.m.o.o().o(o, this.m);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
