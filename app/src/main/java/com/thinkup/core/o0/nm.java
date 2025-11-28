package com.thinkup.core.o0;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.ErrorCode;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.nnn;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.o0.n0;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class nm {
    private static volatile nm m = null;
    public static final String o = "nm";
    private Context n;
    private final o0n o0 = new o0n();
    private final nn om = new nn(this);
    private final o00 oo;

    /* renamed from: com.thinkup.core.o0.nm$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ m m;
        final /* synthetic */ boolean m0 = true;
        final /* synthetic */ boolean mm;
        final /* synthetic */ int mo;
        final /* synthetic */ n0 n;
        final /* synthetic */ String o;
        final /* synthetic */ String o0;
        final /* synthetic */ Map om;
        final /* synthetic */ TUAdRequest on;
        final /* synthetic */ String oo;

        /* renamed from: com.thinkup.core.o0.nm$1$1 */
        public class C05631 implements com.thinkup.core.common.o0n.m {
            final /* synthetic */ o m;
            final /* synthetic */ boolean[] o;

            public C05631(boolean[] zArr, o oVar) {
                zArr = zArr;
                oVar = oVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str = nm.o;
                zArr[0] = true;
                n0Var.m(1);
                oVar.o(n0Var);
            }
        }

        public AnonymousClass1(String str, m mVar, n0 n0Var, String str2, String str3, Map map, TUAdRequest tUAdRequest, int i, boolean z) {
            str = str;
            mVar = mVar;
            n0Var = n0Var;
            str = str2;
            str = str3;
            map = map;
            tUAdRequest = tUAdRequest;
            i = i;
            z = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o oVar = new o(str, mVar);
            n0 n0Var = n0Var;
            String strNnm = n0Var != null ? n0Var.nnm() : "";
            Map<String, Object> mapO0 = com.thinkup.core.common.n.o0n.m().o0(str);
            nnn nnnVar = new nnn(str, str, str, strNnm, mapO0, map, com.thinkup.core.common.ooo.o().on(str), tUAdRequest);
            nnnVar.o(this.m0);
            nnnVar.o(i);
            String str = nm.o;
            n0 n0Var2 = n0Var;
            if (n0Var2 != null) {
                n0Var2.omm0();
            }
            n0 n0Var3 = n0Var;
            C05631 c05631 = null;
            if (n0Var3 == null) {
                nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar, null));
                return;
            }
            if (n0Var3.onmo()) {
                n0Var.m(4);
                oVar.o(n0Var);
                return;
            }
            n0Var.m(3);
            nnnVar.o(n0Var.ommn());
            if (z) {
                nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar, n0Var));
                return;
            }
            if (n0Var.om00()) {
                oVar.o(n0Var);
                nnnVar.o((Map<String, String>) null);
                nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar, n0Var));
                return;
            }
            if (n0Var.om0m()) {
                oVar.o(n0Var);
                oVar.m = null;
            }
            n0 n0VarOo = nm.this.oo(str);
            if (n0VarOo == null) {
                nnnVar.o((Map<String, String>) null);
                nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar, n0Var));
                return;
            }
            nnnVar.o(n0VarOo.ommn());
            boolean zEquals = mapO0.equals(n0VarOo.nmn());
            if (zEquals && !n0VarOo.on0n() && !com.thinkup.core.common.o0m.o().m(nm.this.n, str) && !n0VarOo.ono0()) {
                oVar.o(n0Var);
                return;
            }
            boolean[] zArr = new boolean[1];
            long jOnnn = !zEquals ? n0VarOo.onnn() : n0VarOo.o0on();
            com.thinkup.core.common.o0n.o oVarO = com.thinkup.core.common.o0n.o0.o();
            if (jOnnn == 0) {
                zArr[0] = true;
                oVar.o(n0Var);
            } else {
                c05631 = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.core.o0.nm.1.1
                    final /* synthetic */ o m;
                    final /* synthetic */ boolean[] o;

                    public C05631(boolean[] zArr2, o oVar2) {
                        zArr = zArr2;
                        oVar = oVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2 = nm.o;
                        zArr[0] = true;
                        n0Var.m(1);
                        oVar.o(n0Var);
                    }
                };
                oVarO.o(c05631, jOnnn, false);
            }
            C05631 c056312 = c05631;
            com.thinkup.core.n.m.o().m(str);
            nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar2, n0Var, oVarO, c056312, zArr2));
        }
    }

    /* renamed from: com.thinkup.core.o0.nm$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ nnn n;
        final /* synthetic */ n0 o;

        public AnonymousClass2(n0 n0Var, String str, nnn nnnVar) {
            n0Var = n0Var;
            str = str;
            nnnVar = nnnVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (n0Var.nn0() == 1) {
                com.thinkup.core.common.o0m.o().o(nm.this.n, str, nnnVar.mm());
            }
            if (!n0Var.om0o()) {
                nm.this.oo.m(nnnVar.m(), str, 2);
                return;
            }
            nnnVar.o(1);
            n0 n0VarO0 = nm.this.o0(str);
            if (n0VarO0 != null) {
                nnnVar.o(n0VarO0.ommn());
            } else {
                nnnVar.o((Map<String, String>) null);
            }
            nm.this.om.o(nm.this.n, nnnVar);
        }
    }

    public interface m {
        void m();

        void m(n0 n0Var);

        void o();

        void o(AdError adError);

        void o(n0 n0Var);
    }

    public static class o implements m {
        private m m;
        private volatile boolean n = false;
        private final String o;

        public o(String str, m mVar) {
            this.o = str;
            this.m = mVar;
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void m() {
            m mVar = this.m;
            if (mVar != null) {
                mVar.m();
            }
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void o() {
            m mVar = this.m;
            if (mVar != null) {
                mVar.o();
            }
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void m(n0 n0Var) {
            m mVar = this.m;
            if (mVar != null) {
                mVar.m(n0Var);
            }
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void o(n0 n0Var) {
            if (this.m == null || this.n) {
                return;
            }
            nm.o(com.thinkup.core.common.n.o0n.m().on()).m(this.o, n0Var.omm0());
            this.n = true;
            this.m.o(n0Var);
        }

        @Override // com.thinkup.core.o0.nm.m
        public final void o(AdError adError) {
            if (this.m == null || this.n) {
                return;
            }
            this.n = true;
            this.m.o(adError);
        }
    }

    private nm(Context context) {
        this.n = context;
        this.oo = new o00(context);
    }

    public final boolean m0(String str) {
        return this.oo.m(com.thinkup.core.common.n.o0n.m().o00(), str);
    }

    public final int mm(String str) {
        return this.oo.oo(com.thinkup.core.common.n.o0n.m().o00(), str);
    }

    public final void mo(String str) {
        this.o0.o(str);
    }

    public final n0 o0(String str) {
        return this.oo.o(com.thinkup.core.common.n.o0n.m().o00(), str, 2);
    }

    public final n0 om(String str) {
        String strO00 = com.thinkup.core.common.n.o0n.m().o00();
        if (this.oo.o(com.thinkup.core.common.n.o0n.m().o00(), str, 0) != null) {
            this.oo.m(strO00, str, 1);
            return null;
        }
        n0 n0VarO = this.oo.o(strO00, str, 1);
        if (n0VarO == null) {
            n0VarO = this.o0.m(str);
        }
        if (n0VarO != null) {
            o(str, n0VarO, null, 1);
        }
        return n0VarO;
    }

    public final void on(String str) {
        this.oo.o0(com.thinkup.core.common.n.o0n.m().o00(), str);
    }

    public final n0 oo(String str) {
        return this.oo.o(com.thinkup.core.common.n.o0n.m().o00(), str, 0);
    }

    public static nm o(Context context) {
        if (m == null) {
            synchronized (nm.class) {
                try {
                    if (m == null) {
                        m = new nm(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final n0 m(String str) {
        return o(str);
    }

    public final n0 n(String str) {
        return this.oo.o(com.thinkup.core.common.n.o0n.m().o00(), str);
    }

    public final void m(String str, int i) {
        this.oo.o(str, i);
    }

    public final void o() {
        m00.o(this.n, oo0.m.mn);
    }

    public final void o(String str, n0 n0Var, JSONObject jSONObject, int i) {
        this.oo.o(com.thinkup.core.common.n.o0n.m().o00(), str, n0Var, jSONObject, i);
    }

    public final n0 o(String str) {
        return this.oo.n(com.thinkup.core.common.n.o0n.m().o00(), str);
    }

    public final n0 o(String str, int i) {
        return this.oo.o(com.thinkup.core.common.n.o0n.m().o00(), str, i);
    }

    public final void o(n0 n0Var, String str, String str2, String str3, Map<String, Object> map, m mVar, int i, boolean z, TUAdRequest tUAdRequest) {
        com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.core.o0.nm.1
            final /* synthetic */ m m;
            final /* synthetic */ boolean m0 = true;
            final /* synthetic */ boolean mm;
            final /* synthetic */ int mo;
            final /* synthetic */ n0 n;
            final /* synthetic */ String o;
            final /* synthetic */ String o0;
            final /* synthetic */ Map om;
            final /* synthetic */ TUAdRequest on;
            final /* synthetic */ String oo;

            /* renamed from: com.thinkup.core.o0.nm$1$1 */
            public class C05631 implements com.thinkup.core.common.o0n.m {
                final /* synthetic */ o m;
                final /* synthetic */ boolean[] o;

                public C05631(boolean[] zArr2, o oVar2) {
                    zArr = zArr2;
                    oVar = oVar2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = nm.o;
                    zArr[0] = true;
                    n0Var.m(1);
                    oVar.o(n0Var);
                }
            }

            public AnonymousClass1(String str32, m mVar2, n0 n0Var2, String str4, String str22, Map map2, TUAdRequest tUAdRequest2, int i2, boolean z2) {
                str = str32;
                mVar = mVar2;
                n0Var = n0Var2;
                str = str4;
                str = str22;
                map = map2;
                tUAdRequest = tUAdRequest2;
                i = i2;
                z = z2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o oVar2 = new o(str, mVar);
                n0 n0Var2 = n0Var;
                String strNnm = n0Var2 != null ? n0Var2.nnm() : "";
                Map<String, Object> mapO0 = com.thinkup.core.common.n.o0n.m().o0(str);
                nnn nnnVar = new nnn(str, str, str, strNnm, mapO0, map, com.thinkup.core.common.ooo.o().on(str), tUAdRequest);
                nnnVar.o(this.m0);
                nnnVar.o(i);
                String str4 = nm.o;
                n0 n0Var22 = n0Var;
                if (n0Var22 != null) {
                    n0Var22.omm0();
                }
                n0 n0Var3 = n0Var;
                C05631 c05631 = null;
                if (n0Var3 == null) {
                    nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar2, null));
                    return;
                }
                if (n0Var3.onmo()) {
                    n0Var.m(4);
                    oVar2.o(n0Var);
                    return;
                }
                n0Var.m(3);
                nnnVar.o(n0Var.ommn());
                if (z) {
                    nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar2, n0Var));
                    return;
                }
                if (n0Var.om00()) {
                    oVar2.o(n0Var);
                    nnnVar.o((Map<String, String>) null);
                    nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar2, n0Var));
                    return;
                }
                if (n0Var.om0m()) {
                    oVar2.o(n0Var);
                    oVar2.m = null;
                }
                n0 n0VarOo = nm.this.oo(str);
                if (n0VarOo == null) {
                    nnnVar.o((Map<String, String>) null);
                    nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar2, n0Var));
                    return;
                }
                nnnVar.o(n0VarOo.ommn());
                boolean zEquals = mapO0.equals(n0VarOo.nmn());
                if (zEquals && !n0VarOo.on0n() && !com.thinkup.core.common.o0m.o().m(nm.this.n, str) && !n0VarOo.ono0()) {
                    oVar2.o(n0Var);
                    return;
                }
                boolean[] zArr2 = new boolean[1];
                long jOnnn = !zEquals ? n0VarOo.onnn() : n0VarOo.o0on();
                com.thinkup.core.common.o0n.o oVarO = com.thinkup.core.common.o0n.o0.o();
                if (jOnnn == 0) {
                    zArr2[0] = true;
                    oVar2.o(n0Var);
                } else {
                    c05631 = new com.thinkup.core.common.o0n.m() { // from class: com.thinkup.core.o0.nm.1.1
                        final /* synthetic */ o m;
                        final /* synthetic */ boolean[] o;

                        public C05631(boolean[] zArr22, o oVar22) {
                            zArr = zArr22;
                            oVar = oVar22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str22 = nm.o;
                            zArr[0] = true;
                            n0Var.m(1);
                            oVar.o(n0Var);
                        }
                    };
                    oVarO.o(c05631, jOnnn, false);
                }
                C05631 c056312 = c05631;
                com.thinkup.core.n.m.o().m(str);
                nm.this.om.o(nm.this.n, nnnVar, new no(nm.this, nnnVar, oVar22, n0Var, oVarO, c056312, zArr22));
            }
        }, 2);
    }

    private void o(JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
        n0 n0VarO;
        JSONObject jSONObjectOonn;
        if (jSONObject != null) {
            if (jSONObject2 == null && TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (jSONObject2 != null) {
                    jSONObject.put(n0.o.noo, jSONObject2);
                } else {
                    if (TextUtils.isEmpty(str) || (n0VarO = o(str)) == null || (jSONObjectOonn = n0VarO.oonn()) == null) {
                        return;
                    }
                    jSONObject.put(n0.o.noo, jSONObjectOonn);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void o(Object obj, nnn nnnVar, m mVar, boolean[] zArr, n0 n0Var) throws JSONException {
        if (!(obj instanceof JSONObject) || nnnVar == null) {
            if (mVar != null) {
                if (n0Var == null) {
                    mVar.o(ErrorCode.getErrorCode("3001", "", "Placement LoadParams error."));
                    return;
                } else {
                    mVar.o(n0Var);
                    return;
                }
            }
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put(n0.o.non, System.currentTimeMillis());
            n0 n0VarO = o(nnnVar.o0(), jSONObject.optInt(n0.o.o0mm, 0));
            if (n0VarO != null) {
                n0VarO.o(jSONObject, nnnVar.o0());
            }
        } catch (Throwable th) {
            Log.e(o, "parse place strategy error:" + th.getMessage());
        }
        n0 n0VarO2 = n0.o(nnnVar.o0(), jSONObject);
        String strO0 = nnnVar.o0();
        if (n0VarO2 != null) {
            n0VarO2.m(nnnVar.nn() ? 5 : 2);
            if (n0VarO2.o0m0() != 1) {
                jSONObject = null;
            }
            o(strO0, n0VarO2, jSONObject, n0VarO2.omm0());
            int iM0 = nnnVar.m0();
            n0VarO2.omm0();
            if (iM0 == 3 && n0VarO2.om0m()) {
                nnnVar.o(2);
                nnnVar.o((Map<String, String>) null);
                this.om.o(this.n, nnnVar);
            } else if (n0VarO2.om0n()) {
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.o0.nm.2
                    final /* synthetic */ String m;
                    final /* synthetic */ nnn n;
                    final /* synthetic */ n0 o;

                    public AnonymousClass2(n0 n0VarO22, String strO02, nnn nnnVar2) {
                        n0Var = n0VarO22;
                        str = strO02;
                        nnnVar = nnnVar2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                        if (n0Var.nn0() == 1) {
                            com.thinkup.core.common.o0m.o().o(nm.this.n, str, nnnVar.mm());
                        }
                        if (!n0Var.om0o()) {
                            nm.this.oo.m(nnnVar.m(), str, 2);
                            return;
                        }
                        nnnVar.o(1);
                        n0 n0VarO0 = nm.this.o0(str);
                        if (n0VarO0 != null) {
                            nnnVar.o(n0VarO0.ommn());
                        } else {
                            nnnVar.o((Map<String, String>) null);
                        }
                        nm.this.om.o(nm.this.n, nnnVar);
                    }
                });
            }
        }
        if (zArr != null && zArr.length > 0 && zArr[0]) {
            if (mVar == null || n0VarO22 == null) {
                return;
            }
            mVar.m(n0VarO22);
            return;
        }
        if (mVar != null) {
            if (n0VarO22 != null) {
                mVar.o(n0VarO22);
            } else {
                mVar.o(ErrorCode.getErrorCode("3001", "", "Placement Service error."));
            }
        }
    }

    public static boolean o(n0 n0Var) {
        if (n0Var == null) {
            return false;
        }
        int iOmm0 = n0Var.omm0();
        if (iOmm0 != 0) {
            if (iOmm0 == 1) {
                n0Var.mo();
                return true;
            }
            if (iOmm0 != 2) {
                n0Var.mo();
                return true;
            }
        }
        if (n0Var.ono0()) {
            n0Var.mo();
            return false;
        }
        n0Var.mo();
        return true;
    }

    public final void o(String str, String str2, n0 n0Var) {
        if (n0Var == null) {
            return;
        }
        this.oo.m(str, str2, n0Var.omm0());
    }
}
