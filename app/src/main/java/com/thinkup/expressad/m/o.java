package com.thinkup.expressad.m;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.m0.omo;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.out.LoadingActivity;
import com.thinkup.expressad.out.mn;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public final class o {
    public static boolean m = false;
    public static final String o = "SDK M";
    private static final int om = 1;
    public static final String oo = "2";
    private long m0;
    private Context mm;
    private n mn;
    private com.thinkup.expressad.foundation.n.n mo;
    private com.thinkup.expressad.out.o n0;
    private com.thinkup.expressad.om.o nm;
    private boolean nn;
    private boolean o0m;
    private String on;
    public static Map<String, Long> n = new HashMap();
    public static Set<String> o0 = new HashSet();
    private mn.n no = null;
    private boolean o00 = false;
    private boolean o0o = true;

    /* renamed from: com.thinkup.expressad.m.o$1 */
    public class AnonymousClass1 implements oo {
        @Override // com.thinkup.expressad.m.oo
        public final void m() {
        }

        @Override // com.thinkup.expressad.m.oo
        public final void n() {
        }

        @Override // com.thinkup.expressad.m.oo
        public final void o() {
        }

        @Override // com.thinkup.expressad.m.oo
        public final void o0() {
        }

        @Override // com.thinkup.expressad.m.oo
        public final void oo() {
        }
    }

    /* renamed from: com.thinkup.expressad.m.o$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ com.thinkup.expressad.out.oo m;
        final /* synthetic */ boolean o;

        public AnonymousClass2(boolean z, com.thinkup.expressad.out.oo ooVar) {
            z = z;
            ooVar = ooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (z && !o.m && com.thinkup.expressad.m.o00) {
                o.o(o.this);
            }
            if (o.this.no == null || o.m || !com.thinkup.expressad.m.o00) {
                return;
            }
            o.this.no.m(ooVar);
        }
    }

    public o(Context context, String str) {
        this.mo = null;
        this.mm = null;
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.om.o oVarM = com.thinkup.expressad.om.m.m();
        this.nm = oVarM;
        if (oVarM == null) {
            com.thinkup.expressad.om.m.o();
            this.nm = com.thinkup.expressad.om.m.n();
        }
        this.nn = this.nm.o0n();
        Context applicationContext = context.getApplicationContext();
        this.mm = applicationContext;
        this.on = str;
        if (this.mo == null) {
            this.mo = com.thinkup.expressad.foundation.n.n.o(applicationContext);
        }
    }

    private static void m0() {
    }

    private static void mm() {
    }

    private int mn() {
        try {
            com.thinkup.expressad.om.o oVar = this.nm;
            if (oVar != null) {
                return oVar.mn();
            }
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    private static void mo() {
    }

    private boolean n() {
        return this.o0o;
    }

    private void n0() {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            com.thinkup.core.common.n.no.o(this.mm).o(intent);
        } catch (Exception unused) {
        }
    }

    private static boolean no() {
        return false;
    }

    private void o(String str) {
        this.on = str;
    }

    private com.thinkup.expressad.out.o o0() {
        return this.n0;
    }

    private static void om() {
    }

    private void on() {
        n nVar = this.mn;
        if (nVar == null || !nVar.o()) {
            return;
        }
        this.mn.m();
    }

    private com.thinkup.expressad.foundation.n.n oo() {
        return this.mo;
    }

    public final void m() {
        try {
            this.no = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void o(mn.n nVar) {
        this.no = nVar;
    }

    public final void o() {
        this.o0o = false;
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        try {
            Intent intent = new Intent(this.mm, (Class<?>) LoadingActivity.class);
            intent.setFlags(268435456);
            intent.putExtra("icon_url", o0Var.ono0());
            this.mm.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    private void o(com.thinkup.expressad.out.o oVar) {
        this.n0 = oVar;
    }

    private static boolean o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        Long l;
        if (o0Var == null) {
            return true;
        }
        try {
            if (2 != o0Var.mn0() && 3 != o0Var.mn0()) {
                return true;
            }
            String strOn00 = o0Var.on00();
            Map<String, Long> map = n;
            if (map == null) {
                return true;
            }
            if (map.containsKey(strOn00) && (l = n.get(strOn00)) != null) {
                if (l.longValue() > System.currentTimeMillis() || o0.contains(o0Var.on00())) {
                    return false;
                }
            }
            n.put(o0Var.on00(), Long.valueOf(System.currentTimeMillis() + (o0Var.no0() * 1000)));
            return true;
        } catch (Exception e) {
            if (!com.thinkup.expressad.m.o) {
                return true;
            }
            e.printStackTrace();
            return true;
        }
    }

    private void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        o(this.mm, o0Var, this.on, str, true, false, com.thinkup.expressad.m.m.o.mn);
    }

    public static void o(Context context, com.thinkup.expressad.foundation.o0.o0 o0Var, String str, String str2, boolean z) {
        if (context == null) {
            return;
        }
        new n(context.getApplicationContext()).o(str, o0Var, null, str2, false, z, com.thinkup.expressad.m.m.o.m0);
    }

    public static void o(Context context, com.thinkup.expressad.foundation.o0.o0 o0Var, String str, String str2, boolean z, boolean z2, int i) {
        if (context == null) {
            return;
        }
        new n(context.getApplicationContext()).o(str, o0Var, null, str2, z, z2, i);
    }

    private static String o(int i) {
        if (i == 1) {
            return com.thinkup.expressad.foundation.on.on.o.n.nm;
        }
        if (i == 2) {
            return com.thinkup.expressad.foundation.on.on.o.n.nn;
        }
        if (i == 3) {
            return com.thinkup.expressad.foundation.on.on.o.n.o0o;
        }
        if (i != 4) {
            return "";
        }
        return com.thinkup.expressad.foundation.on.on.o.n.o00;
    }

    public static void o(Context context, com.thinkup.expressad.foundation.o0.o0 o0Var, String str, String[] strArr, boolean z) {
        if (context == null || o0Var == null || TextUtils.isEmpty(str) || strArr == null) {
            return;
        }
        n nVar = new n(context.getApplicationContext());
        for (String str2 : strArr) {
            nVar.o(str, o0Var, new oo() { // from class: com.thinkup.expressad.m.o.1
                @Override // com.thinkup.expressad.m.oo
                public final void m() {
                }

                @Override // com.thinkup.expressad.m.oo
                public final void n() {
                }

                @Override // com.thinkup.expressad.m.oo
                public final void o() {
                }

                @Override // com.thinkup.expressad.m.oo
                public final void o0() {
                }

                @Override // com.thinkup.expressad.m.oo
                public final void oo() {
                }
            }, str2, false, z, com.thinkup.expressad.m.m.o.m0);
        }
    }

    private void o(boolean z, com.thinkup.expressad.out.oo ooVar) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.thinkup.expressad.m.o.2
            final /* synthetic */ com.thinkup.expressad.out.oo m;
            final /* synthetic */ boolean o;

            public AnonymousClass2(boolean z2, com.thinkup.expressad.out.oo ooVar2) {
                z = z2;
                ooVar = ooVar2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (z && !o.m && com.thinkup.expressad.m.o00) {
                    o.o(o.this);
                }
                if (o.this.no == null || o.m || !com.thinkup.expressad.m.o00) {
                    return;
                }
                o.this.no.m(ooVar);
            }
        });
    }

    private void o(com.thinkup.expressad.m.o.m mVar, com.thinkup.expressad.foundation.o0.o0 o0Var, int i, boolean z) {
        if (o0Var == null || mVar == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.m0;
            com.thinkup.expressad.foundation.o0.on onVar = new com.thinkup.expressad.foundation.o0.on();
            onVar.mo(o0Var.non());
            onVar.n(i);
            onVar.m0(String.valueOf(jCurrentTimeMillis));
            onVar.on(o0Var.on00());
            onVar.oo(mVar.n());
            if (!TextUtils.isEmpty(mVar.mo())) {
                onVar.om(URLEncoder.encode(mVar.mo(), com.thinkup.expressad.foundation.on.o.moo0));
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.m0 / 1000);
            onVar.m(sb.toString());
            onVar.o(Integer.parseInt(o0Var.nmo()));
            onVar.m(o0Var.mn0());
            onVar.o(this.on);
            onVar.oo(mVar.n());
            if (!TextUtils.isEmpty(mVar.mo())) {
                onVar.om(URLEncoder.encode(mVar.mo(), com.thinkup.expressad.foundation.on.o.moo0));
            }
            if (this.nn) {
                onVar.o0(mVar.o());
                if (!TextUtils.isEmpty(mVar.o0())) {
                    onVar.o0(URLEncoder.encode(mVar.o0(), com.thinkup.expressad.foundation.on.o.moo0));
                }
                if (!TextUtils.isEmpty(mVar.om())) {
                    onVar.oo(URLEncoder.encode(mVar.om(), "UTF-8"));
                }
                if (!TextUtils.isEmpty(mVar.oo())) {
                    onVar.n(URLEncoder.encode(mVar.oo(), com.thinkup.expressad.foundation.on.o.moo0));
                }
            }
            if (z) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(onVar);
            omo.m(com.thinkup.expressad.foundation.o0.on.o(arrayList));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static boolean o(int i, String str) {
        try {
            if (i == 2) {
                if (ooo.o.o(str)) {
                    return true;
                }
            } else if (!TextUtils.isEmpty(str)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static /* synthetic */ void o(o oVar) {
        try {
            Intent intent = new Intent();
            intent.setAction("ExitApp");
            com.thinkup.core.common.n.no.o(oVar.mm).o(intent);
        } catch (Exception unused) {
        }
    }
}
