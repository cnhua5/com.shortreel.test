package com.thinkup.expressad.videocommon.m;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.thinkup.expressad.foundation.m0.om0;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.videocommon.m.m0;
import com.thinkup.expressad.videocommon.m.om;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class on {
    public static final String m = "ending_page_save_time";
    private static final String n = "H5DownLoadManager";
    public static final String o = "ending_page_source";
    private static volatile on om;
    private m0 m0;
    private boolean mo = false;
    private CopyOnWriteArrayList<String> o0;
    private n0 on;
    private ConcurrentMap<String, com.thinkup.expressad.videocommon.m.m> oo;

    /* renamed from: com.thinkup.expressad.videocommon.m.on$1 */
    public class AnonymousClass1 extends com.thinkup.expressad.foundation.on.m0.o {
        final /* synthetic */ o m;
        final /* synthetic */ String o;

        /* renamed from: com.thinkup.expressad.videocommon.m.on$1$1 */
        public class C05991 implements n {
            public C05991() {
            }

            @Override // com.thinkup.expressad.videocommon.m.on.n
            public final void o() {
            }

            @Override // com.thinkup.expressad.videocommon.m.on.n
            public final void o(String str, String str2) {
                try {
                    on.this.o0.remove(str2);
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (on.this.m0.o(str2, str)) {
                        o oVar = oVar;
                        if (oVar != null) {
                            oVar.o(str2);
                            return;
                        }
                        return;
                    }
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(str2, "save file failed");
                    }
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                    o oVar3 = oVar;
                    if (oVar3 != null) {
                        oVar3.o(str2, e.getMessage());
                    }
                }
            }

            @Override // com.thinkup.expressad.videocommon.m.on.n
            public final void o(String str) {
                try {
                    on.this.o0.remove(str);
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    o oVar = oVar;
                    if (oVar != null) {
                        oVar.o(str, str);
                    }
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(str, str);
                    }
                }
            }
        }

        public AnonymousClass1(String str, o oVar) {
            str = str;
            oVar = oVar;
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void n() {
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void o() {
            if (TextUtils.isEmpty(on.this.m0.n(str))) {
                oo.o(str, on.this.m0.o(str), new n() { // from class: com.thinkup.expressad.videocommon.m.on.1.1
                    public C05991() {
                    }

                    @Override // com.thinkup.expressad.videocommon.m.on.n
                    public final void o() {
                    }

                    @Override // com.thinkup.expressad.videocommon.m.on.n
                    public final void o(String str, String str2) {
                        try {
                            on.this.o0.remove(str2);
                            if (TextUtils.isEmpty(str)) {
                                return;
                            }
                            if (on.this.m0.o(str2, str)) {
                                o oVar = oVar;
                                if (oVar != null) {
                                    oVar.o(str2);
                                    return;
                                }
                                return;
                            }
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(str2, "save file failed");
                            }
                        } catch (Exception e) {
                            if (com.thinkup.expressad.m.o) {
                                e.printStackTrace();
                            }
                            o oVar3 = oVar;
                            if (oVar3 != null) {
                                oVar3.o(str2, e.getMessage());
                            }
                        }
                    }

                    @Override // com.thinkup.expressad.videocommon.m.on.n
                    public final void o(String str) {
                        try {
                            on.this.o0.remove(str);
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            o oVar = oVar;
                            if (oVar != null) {
                                oVar.o(str, str);
                            }
                        } catch (Exception e) {
                            if (com.thinkup.expressad.m.o) {
                                e.printStackTrace();
                            }
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(str, str);
                            }
                        }
                    }
                });
                return;
            }
            on.this.o0.remove(str);
            o oVar = oVar;
            if (oVar != null) {
                oVar.o(str);
            }
        }
    }

    public interface m extends o {
    }

    public interface n {
        void o();

        void o(String str);

        void o(String str, String str2);
    }

    public interface o {
        void o(String str);

        void o(String str, String str2);
    }

    public interface o0 extends o {
    }

    private on() {
        try {
            this.on = n0.o();
            this.m0 = m0.o.o;
            this.o0 = new CopyOnWriteArrayList<>();
            this.oo = new ConcurrentHashMap();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void m0(String str) {
        m(str, (o) null);
    }

    private String n(String str) {
        m0 m0Var = this.m0;
        return m0Var != null ? m0Var.m(str) : str;
    }

    private void o0(String str) {
        n(str, null);
    }

    private static long om(String str) {
        try {
            Object objM = om0.m(com.thinkup.expressad.foundation.m.m.n().oo(), "ending_page_save_time".concat(String.valueOf(str)), 0L);
            if (objM != null && (objM instanceof Long)) {
                return ((Long) objM).longValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0L;
    }

    private static void on(String str) {
        try {
            om0.o(com.thinkup.expressad.foundation.m.m.n().oo(), "ending_page_save_time".concat(String.valueOf(str)), Long.valueOf(System.currentTimeMillis()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String oo(String str) {
        try {
            Object objM = om0.m(com.thinkup.expressad.foundation.m.m.n().oo(), "ending_page_source".concat(String.valueOf(str)), "");
            if (objM == null || !(objM instanceof String)) {
                return null;
            }
            String str2 = (String) objM;
            if (omo.m(str2)) {
                return str2;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void m(String str, o0 o0Var) {
        String strO;
        try {
            strO = this.on.o(str);
        } catch (Exception e) {
            e = e;
        }
        try {
            if (!TextUtils.isEmpty(this.on.m(str))) {
                if (o0Var != null) {
                    o0Var.o(str);
                }
            } else if (!this.oo.containsKey(strO)) {
                com.thinkup.expressad.videocommon.m.m mVar = new com.thinkup.expressad.videocommon.m.m(this.oo, this.on, o0Var, str, strO);
                this.oo.put(strO, mVar);
                oo.o(str, strO, mVar);
            } else {
                com.thinkup.expressad.videocommon.m.m mVar2 = this.oo.get(strO);
                if (mVar2 != null) {
                    mVar2.o(o0Var);
                }
            }
        } catch (Exception e2) {
            e = e2;
            if (o0Var != null) {
                o0Var.o(str, "downloadzip failed");
            }
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    public static on o() {
        if (om == null) {
            synchronized (on.class) {
                try {
                    if (om == null) {
                        om = new on();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return om;
    }

    private void n(String str, o oVar) {
        try {
            if (this.o0.contains(str)) {
                return;
            }
            this.o0.add(str);
            om.o.o.o(new com.thinkup.expressad.foundation.on.m0.o() { // from class: com.thinkup.expressad.videocommon.m.on.1
                final /* synthetic */ o m;
                final /* synthetic */ String o;

                /* renamed from: com.thinkup.expressad.videocommon.m.on$1$1 */
                public class C05991 implements n {
                    public C05991() {
                    }

                    @Override // com.thinkup.expressad.videocommon.m.on.n
                    public final void o() {
                    }

                    @Override // com.thinkup.expressad.videocommon.m.on.n
                    public final void o(String str, String str2) {
                        try {
                            on.this.o0.remove(str2);
                            if (TextUtils.isEmpty(str)) {
                                return;
                            }
                            if (on.this.m0.o(str2, str)) {
                                o oVar = oVar;
                                if (oVar != null) {
                                    oVar.o(str2);
                                    return;
                                }
                                return;
                            }
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(str2, "save file failed");
                            }
                        } catch (Exception e) {
                            if (com.thinkup.expressad.m.o) {
                                e.printStackTrace();
                            }
                            o oVar3 = oVar;
                            if (oVar3 != null) {
                                oVar3.o(str2, e.getMessage());
                            }
                        }
                    }

                    @Override // com.thinkup.expressad.videocommon.m.on.n
                    public final void o(String str) {
                        try {
                            on.this.o0.remove(str);
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            o oVar = oVar;
                            if (oVar != null) {
                                oVar.o(str, str);
                            }
                        } catch (Exception e) {
                            if (com.thinkup.expressad.m.o) {
                                e.printStackTrace();
                            }
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(str, str);
                            }
                        }
                    }
                }

                public AnonymousClass1(String str2, o oVar2) {
                    str = str2;
                    oVar = oVar2;
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void m() {
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void n() {
                }

                @Override // com.thinkup.expressad.foundation.on.m0.o
                public final void o() {
                    if (TextUtils.isEmpty(on.this.m0.n(str))) {
                        oo.o(str, on.this.m0.o(str), new n() { // from class: com.thinkup.expressad.videocommon.m.on.1.1
                            public C05991() {
                            }

                            @Override // com.thinkup.expressad.videocommon.m.on.n
                            public final void o() {
                            }

                            @Override // com.thinkup.expressad.videocommon.m.on.n
                            public final void o(String str2, String str22) {
                                try {
                                    on.this.o0.remove(str22);
                                    if (TextUtils.isEmpty(str2)) {
                                        return;
                                    }
                                    if (on.this.m0.o(str22, str2)) {
                                        o oVar2 = oVar;
                                        if (oVar2 != null) {
                                            oVar2.o(str22);
                                            return;
                                        }
                                        return;
                                    }
                                    o oVar22 = oVar;
                                    if (oVar22 != null) {
                                        oVar22.o(str22, "save file failed");
                                    }
                                } catch (Exception e) {
                                    if (com.thinkup.expressad.m.o) {
                                        e.printStackTrace();
                                    }
                                    o oVar3 = oVar;
                                    if (oVar3 != null) {
                                        oVar3.o(str22, e.getMessage());
                                    }
                                }
                            }

                            @Override // com.thinkup.expressad.videocommon.m.on.n
                            public final void o(String str2) {
                                try {
                                    on.this.o0.remove(str);
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    o oVar2 = oVar;
                                    if (oVar2 != null) {
                                        oVar2.o(str, str2);
                                    }
                                } catch (Exception e) {
                                    if (com.thinkup.expressad.m.o) {
                                        e.printStackTrace();
                                    }
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    o oVar22 = oVar;
                                    if (oVar22 != null) {
                                        oVar22.o(str, str2);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    on.this.o0.remove(str);
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(str);
                    }
                }
            });
        } catch (Throwable th) {
            if (com.thinkup.expressad.m.o) {
                th.printStackTrace();
            }
        }
    }

    public final String o(String str) {
        n0 n0Var = this.on;
        if (n0Var != null) {
            return n0Var.m(str);
        }
        return null;
    }

    public final void o(String str, o oVar) {
        n(str, oVar);
    }

    private static void o(String str, String str2) {
        try {
            om0.o(com.thinkup.expressad.foundation.m.m.n().oo(), "ending_page_source".concat(String.valueOf(str2)), str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void o(String str, o0 o0Var) {
        String strO;
        try {
            strO = this.on.o(str);
        } catch (Exception e) {
            e = e;
        }
        try {
            if (!TextUtils.isEmpty(this.on.m(str))) {
                if (o0Var != null) {
                    o0Var.o(str);
                }
            } else {
                if (this.oo.containsKey(strO)) {
                    com.thinkup.expressad.videocommon.m.m mVar = this.oo.get(strO);
                    if (mVar != null) {
                        mVar.o(o0Var);
                        return;
                    }
                    return;
                }
                com.thinkup.expressad.videocommon.m.m mVar2 = new com.thinkup.expressad.videocommon.m.m(this.oo, this.on, o0Var, str, strO);
                this.oo.put(strO, mVar2);
                oo.o(str, strO, mVar2);
            }
        } catch (Exception e2) {
            e = e2;
            if (o0Var != null) {
                o0Var.o(str, "downloadzip failed");
            }
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        }
    }

    public final void m(String str, o oVar) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                String path = Uri.parse(str).getPath();
                if (!TextUtils.isEmpty(path)) {
                    if (path.toLowerCase().endsWith(".zip")) {
                        o(str, (o0) oVar);
                        return;
                    } else {
                        n(str, oVar);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (oVar != null) {
            oVar.o(str, "The URL does not contain a path ");
        }
    }

    public final String m(String str) {
        try {
            if (!Patterns.WEB_URL.matcher(str).matches() && !URLUtil.isValidUrl(str)) {
                return str;
            }
            Uri uri = Uri.parse(str);
            String path = uri.getPath();
            if (!TextUtils.isEmpty(path) && TextUtils.isEmpty(uri.getQueryParameter("urlDebug"))) {
                if (path.toLowerCase().endsWith(".zip")) {
                    return o(str);
                }
                m0 m0Var = this.m0;
                return m0Var != null ? m0Var.m(str) : str;
            }
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
