package com.thinkup.basead.mixad;

import android.text.TextUtils;
import com.thinkup.core.common.mn.om.o.o;
import com.thinkup.core.common.mn.oo.o.o;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class o {
    private static volatile o o;
    private final Map<String, com.thinkup.basead.mixad.n.o.o> m = new HashMap(2);
    private final Map<String, o.InterfaceC0529o> n = new HashMap(2);
    private final Map<String, o.InterfaceC0530o> o0 = new HashMap(2);

    private o() {
    }

    public static o o() {
        if (o == null) {
            synchronized (o.class) {
                try {
                    if (o == null) {
                        o = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public final o.InterfaceC0530o m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.o0.remove(str);
    }

    public final o.InterfaceC0529o n(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.n.remove(str);
    }

    public final void o(String str, com.thinkup.basead.mixad.n.o.o oVar) {
        if (oVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.m.put(str, oVar);
    }

    public final com.thinkup.basead.mixad.n.o.o o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.m.remove(str);
    }

    public final void o(String str, o.InterfaceC0530o interfaceC0530o) {
        if (interfaceC0530o == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.o0.put(str, interfaceC0530o);
    }

    public final void o(String str, o.InterfaceC0529o interfaceC0529o) {
        if (interfaceC0529o == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.n.put(str, interfaceC0529o);
    }
}
