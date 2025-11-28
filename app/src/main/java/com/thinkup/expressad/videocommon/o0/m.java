package com.thinkup.expressad.videocommon.o0;

import android.text.TextUtils;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.oo0.o;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class m implements o {
    private volatile boolean m = false;
    private final String o;

    public m(final Map<String, Object> map, String str) {
        this.o = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (map != null) {
            map.put(m.C0541m.o, 4);
        }
        com.thinkup.core.common.oo0.o.o().o(str, new o.InterfaceC0548o() { // from class: com.thinkup.expressad.videocommon.o0.m.1
            @Override // com.thinkup.core.common.oo0.o.InterfaceC0548o
            public final void o(String str2) {
                if (!m.this.o.equals(str2) || m.this.m) {
                    return;
                }
                Map map2 = map;
                if (map2 != null) {
                    map2.put(m.C0541m.o, 3);
                }
                m.this.o(false, "", 0.0f);
            }
        });
    }

    @Override // com.thinkup.expressad.videocommon.o0.o
    public void o(boolean z, String str, float f) {
        if (this.m) {
            return;
        }
        this.m = true;
    }
}
