package com.thinkup.core.common.oo0;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class o {
    private static volatile o o;
    private final Map<String, InterfaceC0548o> m = new ConcurrentHashMap(2);

    /* renamed from: com.thinkup.core.common.oo0.o$o, reason: collision with other inner class name */
    public interface InterfaceC0548o {
        void o(String str);
    }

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

    public final void o(String str, InterfaceC0548o interfaceC0548o) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.m.put(str, interfaceC0548o);
    }

    public final void o(String str) {
        InterfaceC0548o interfaceC0548oRemove;
        if (TextUtils.isEmpty(str) || (interfaceC0548oRemove = this.m.remove(str)) == null) {
            return;
        }
        interfaceC0548oRemove.o(str);
    }
}
