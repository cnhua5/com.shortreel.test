package com.thinkup.expressad.videocommon;

import android.text.TextUtils;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class o {
    private static final String o = "TemplateWebviewCache";
    private static ConcurrentHashMap<String, C0600o> m = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> n = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> o0 = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> oo = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> om = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> on = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> m0 = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> mo = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> mm = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0600o> mn = new ConcurrentHashMap<>();

    /* renamed from: com.thinkup.expressad.videocommon.o$o, reason: collision with other inner class name */
    public static class C0600o {
        private boolean m;
        private WindVaneWebView o;

        public final String m() {
            WindVaneWebView windVaneWebView = this.o;
            return windVaneWebView != null ? (String) windVaneWebView.getTag() : "";
        }

        public final boolean n() {
            return this.m;
        }

        public final WindVaneWebView o() {
            return this.o;
        }

        public final void o(WindVaneWebView windVaneWebView) {
            this.o = windVaneWebView;
        }

        public final void o(String str) {
            WindVaneWebView windVaneWebView = this.o;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        public final void o(boolean z) {
            this.m = z;
        }
    }

    public static void m(String str) {
        if (m0.containsKey(str)) {
            m0.remove(str);
        }
        if (mm.containsKey(str)) {
            mm.remove(str);
        }
        if (mo.containsKey(str)) {
            mo.remove(str);
        }
        if (mn.containsKey(str)) {
            mn.remove(str);
        }
    }

    public static void n(String str) {
        if (TextUtils.isEmpty(str)) {
            m0.clear();
        } else {
            for (String str2 : m0.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    m0.remove(str2);
                }
            }
        }
        mo.clear();
    }

    public static C0600o o(String str) {
        if (m0.containsKey(str)) {
            return m0.get(str);
        }
        if (mo.containsKey(str)) {
            return mo.get(str);
        }
        if (mm.containsKey(str)) {
            return mm.get(str);
        }
        if (mn.containsKey(str)) {
            return mn.get(str);
        }
        return null;
    }

    public static void o0(String str) {
        for (Map.Entry<String, C0600o> entry : m0.entrySet()) {
            if (entry.getKey().contains(str)) {
                m0.remove(entry.getKey());
            }
        }
    }

    private static void om(String str) {
        for (Map.Entry<String, C0600o> entry : mm.entrySet()) {
            if (entry.getKey().startsWith(str)) {
                mm.remove(entry.getKey());
            }
        }
    }

    private static void on(String str) {
        for (Map.Entry<String, C0600o> entry : mn.entrySet()) {
            if (entry.getKey().startsWith(str)) {
                mn.remove(entry.getKey());
            }
        }
    }

    public static void oo(String str) {
        for (Map.Entry<String, C0600o> entry : mo.entrySet()) {
            if (entry.getKey().contains(str)) {
                mo.remove(entry.getKey());
            }
        }
    }

    private static void n() {
        m0.clear();
    }

    public static void m() {
        mm.clear();
        mn.clear();
    }

    public static void o(String str, C0600o c0600o, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                mo.put(str, c0600o);
                return;
            } else {
                m0.put(str, c0600o);
                return;
            }
        }
        if (z2) {
            mn.put(str, c0600o);
        } else {
            mm.put(str, c0600o);
        }
    }

    public static void m(int i, o0 o0Var) {
        if (o0Var == null) {
            return;
        }
        try {
            String strNon = o0Var.non();
            if (i == 94) {
                if (o0Var.on0()) {
                    ConcurrentHashMap<String, C0600o> concurrentHashMap = n;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(strNon);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0600o> concurrentHashMap2 = om;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(strNon);
                    return;
                }
                return;
            }
            if (i != 287) {
                ConcurrentHashMap<String, C0600o> concurrentHashMap3 = m;
                if (concurrentHashMap3 != null) {
                    concurrentHashMap3.remove(strNon);
                    return;
                }
                return;
            }
            if (o0Var.on0()) {
                ConcurrentHashMap<String, C0600o> concurrentHashMap4 = o0;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(strNon);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0600o> concurrentHashMap5 = on;
            if (concurrentHashMap5 != null) {
                concurrentHashMap5.remove(strNon);
            }
        } catch (Exception e) {
            if (m.o) {
                e.printStackTrace();
            }
        }
    }

    public static void o() {
        m0.clear();
        mo.clear();
    }

    private static void o(String str, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                for (Map.Entry<String, C0600o> entry : mo.entrySet()) {
                    if (entry.getKey().startsWith(str)) {
                        mo.remove(entry.getKey());
                    }
                }
                return;
            }
            for (Map.Entry<String, C0600o> entry2 : m0.entrySet()) {
                if (entry2.getKey().startsWith(str)) {
                    m0.remove(entry2.getKey());
                }
            }
            return;
        }
        if (z2) {
            for (Map.Entry<String, C0600o> entry3 : mn.entrySet()) {
                if (entry3.getKey().startsWith(str)) {
                    mn.remove(entry3.getKey());
                }
            }
            return;
        }
        for (Map.Entry<String, C0600o> entry4 : mm.entrySet()) {
            if (entry4.getKey().startsWith(str)) {
                mm.remove(entry4.getKey());
            }
        }
    }

    public static void m(int i) {
        try {
            if (i == 94) {
                ConcurrentHashMap<String, C0600o> concurrentHashMap = om;
                if (concurrentHashMap != null) {
                    concurrentHashMap.clear();
                    return;
                }
                return;
            }
            if (i != 287) {
                ConcurrentHashMap<String, C0600o> concurrentHashMap2 = m;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.clear();
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0600o> concurrentHashMap3 = on;
            if (concurrentHashMap3 != null) {
                concurrentHashMap3.clear();
            }
        } catch (Exception e) {
            if (m.o) {
                e.printStackTrace();
            }
        }
    }

    public static C0600o o(int i, o0 o0Var) {
        if (o0Var == null) {
            return null;
        }
        try {
            String strNon = o0Var.non();
            if (i != 94) {
                if (i != 287) {
                    ConcurrentHashMap<String, C0600o> concurrentHashMap = m;
                    if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                        return m.get(strNon);
                    }
                } else if (o0Var.on0()) {
                    ConcurrentHashMap<String, C0600o> concurrentHashMap2 = o0;
                    if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                        return o0.get(strNon);
                    }
                } else {
                    ConcurrentHashMap<String, C0600o> concurrentHashMap3 = on;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return on.get(strNon);
                    }
                }
            } else if (o0Var.on0()) {
                ConcurrentHashMap<String, C0600o> concurrentHashMap4 = n;
                if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                    return n.get(strNon);
                }
            } else {
                ConcurrentHashMap<String, C0600o> concurrentHashMap5 = om;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return om.get(strNon);
                }
            }
        } catch (Exception e) {
            if (m.o) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static void m(int i, String str, C0600o c0600o) {
        try {
            if (i == 94) {
                if (om == null) {
                    om = new ConcurrentHashMap<>();
                }
                om.put(str, c0600o);
            } else if (i != 287) {
                if (m == null) {
                    m = new ConcurrentHashMap<>();
                }
                m.put(str, c0600o);
            } else {
                if (on == null) {
                    on = new ConcurrentHashMap<>();
                }
                on.put(str, c0600o);
            }
        } catch (Exception e) {
            if (m.o) {
                e.printStackTrace();
            }
        }
    }

    private static ConcurrentHashMap<String, C0600o> o(int i, boolean z) {
        if (i == 94) {
            return z ? n : om;
        }
        if (i != 287) {
            return m;
        }
        return z ? o0 : on;
    }

    public static void o(int i) {
        ConcurrentHashMap<String, C0600o> concurrentHashMap;
        try {
            if (i != 94) {
                if (i == 287 && (concurrentHashMap = o0) != null) {
                    concurrentHashMap.clear();
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0600o> concurrentHashMap2 = n;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.clear();
            }
        } catch (Exception e) {
            if (m.o) {
                e.printStackTrace();
            }
        }
    }

    public static void o(int i, String str, C0600o c0600o) {
        try {
            if (i == 94) {
                if (n == null) {
                    n = new ConcurrentHashMap<>();
                }
                n.put(str, c0600o);
            } else {
                if (i != 287) {
                    return;
                }
                if (o0 == null) {
                    o0 = new ConcurrentHashMap<>();
                }
                o0.put(str, c0600o);
            }
        } catch (Exception e) {
            if (m.o) {
                e.printStackTrace();
            }
        }
    }
}
