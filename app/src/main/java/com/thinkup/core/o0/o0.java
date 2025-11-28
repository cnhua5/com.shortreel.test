package com.thinkup.core.o0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.o0oo;
import com.thinkup.core.common.oon;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.res.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o0 {
    private static volatile o0 n = null;
    public static final String o = "o0";
    private static volatile m o0;
    private Context oo;
    private Object on = new Object();
    private boolean om = false;
    List<o> m = Collections.synchronizedList(new ArrayList(3));
    private String m0 = oo0.o.mn;
    private final o0m mo = new o0m();
    private final n mm = new n();

    /* renamed from: com.thinkup.core.o0.o0$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ JSONObject n;
        final /* synthetic */ Context o;
        final /* synthetic */ m o0;

        public AnonymousClass1(Context context, String str, JSONObject jSONObject, m mVar) {
            context = context;
            str = str;
            jSONObject = jSONObject;
            mVar = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.o0.om.o(com.thinkup.core.common.o0.oo.o(context)).o(str, jSONObject.toString(), o0.this.m0);
            m00.o(context, oo0.m.o, oo0.o.om0, mVar.nnn());
        }
    }

    /* renamed from: com.thinkup.core.o0.o0$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ String o;

        public AnonymousClass2(String str) {
            str = str;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            o0.m(o0.this);
            o0.this.om();
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            o0.m(o0.this);
            o0.this.om();
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) throws JSONException {
            o0.m(o0.this);
            o0 o0Var = o0.this;
            o0.o(o0Var, o0Var.oo, obj, str);
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.core.o0.o0$3 */
    public class AnonymousClass3 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ String m;
        final /* synthetic */ Context o;

        public AnonymousClass3(Context context, String str) {
            context = context;
            str = str;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            o0.this.om();
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            o0.this.om();
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) throws JSONException {
            o0.o(o0.this, context, obj, str);
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.core.o0.o0$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.m.m.o().o(o0.o0.omo0() * 1000);
            com.thinkup.core.common.m.m.o().o(o0.o0.ooo(), o0.o0.oo0m(), o0.o0.oo0n(), o0.o0.oom0());
            com.thinkup.core.common.nm.oo.o().o(o0.o0);
        }
    }

    public interface o {
        void m();

        void o();
    }

    private o0(Context context) {
        this.oo = context;
    }

    public static /* synthetic */ boolean m(o0 o0Var) {
        o0Var.om = false;
        return false;
    }

    private static void m0() {
    }

    public void om() {
        synchronized (this.on) {
            try {
                Iterator<o> it = this.m.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                this.m.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean on() {
        return this.om;
    }

    private Context oo() {
        return this.oo;
    }

    private void m(Context context) {
        this.oo = context;
    }

    private m n(Context context) {
        o0m o0mVar;
        m mVar = new m();
        mVar.m = true;
        mVar.nmn();
        mVar.n("0");
        mVar.o(0L);
        mVar.o000();
        mVar.o00n();
        mVar.o0oo();
        mVar.o0("");
        mVar.o0m0();
        mVar.o0mm();
        mVar.oo("");
        mVar.nmo();
        mVar.n0o();
        mVar.mmo();
        mVar.mmn();
        mVar.m("[\"com.thinkup\"]");
        mVar.moo();
        mVar.oon();
        mVar.m();
        mVar.o0n();
        if (context != null && (o0mVar = this.mo) != null) {
            m mVarM = o0mVar.m(com.thinkup.core.common.n.o0n.m().o00());
            Thread.currentThread().getId();
            Thread.currentThread().getName();
            if (mVarM != null) {
                mVar.o(mVarM.m0());
            }
        }
        return mVar;
    }

    public static o0 o(Context context) {
        if (n == null) {
            synchronized (o0.class) {
                try {
                    if (n == null) {
                        n = new o0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    private void m(o oVar) {
        synchronized (this.on) {
            if (oVar != null) {
                try {
                    this.m.remove(oVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final m m(String str) {
        o0m o0mVar;
        if (o0 == null) {
            synchronized (this) {
                try {
                    if (o0 == null) {
                        try {
                            if (this.oo == null) {
                                this.oo = com.thinkup.core.common.n.o0n.m().on();
                            }
                            o0 = o(this.oo, str);
                        } catch (Throwable unused) {
                        }
                        if (o0 == null) {
                            Context context = this.oo;
                            m mVar = new m();
                            mVar.m = true;
                            mVar.nmn();
                            mVar.n("0");
                            mVar.o(0L);
                            mVar.o000();
                            mVar.o00n();
                            mVar.o0oo();
                            mVar.o0("");
                            mVar.o0m0();
                            mVar.o0mm();
                            mVar.oo("");
                            mVar.nmo();
                            mVar.n0o();
                            mVar.mmo();
                            mVar.mmn();
                            mVar.m("[\"com.thinkup\"]");
                            mVar.moo();
                            mVar.oon();
                            mVar.m();
                            mVar.o0n();
                            if (context != null && (o0mVar = this.mo) != null) {
                                m mVarM = o0mVar.m(com.thinkup.core.common.n.o0n.m().o00());
                                Thread.currentThread().getId();
                                Thread.currentThread().getName();
                                if (mVarM != null) {
                                    mVar.o(mVarM.m0());
                                }
                            }
                            o0 = mVar;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    public static m o() {
        return o(com.thinkup.core.common.n.o0n.m().on()).m(com.thinkup.core.common.n.o0n.m().o00());
    }

    private void o(o oVar) {
        synchronized (this.on) {
            try {
                if (this.on != null) {
                    this.m.add(oVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean o(String str) {
        boolean z;
        m mVarM = m(str);
        if (mVarM != null) {
            mm mmVarO0 = mVarM.o0();
            long jNmm = mVarM.nmm();
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z2 = mVarM.n0m() + jNmm <= jCurrentTimeMillis;
            boolean z3 = mmVarO0 != null && mVarM.n0m() + mmVarO0.o() <= jCurrentTimeMillis;
            Map<String, Object> map = mVarM.n;
            Map<String, Object> mapNo = com.thinkup.core.common.n.o0n.m().no();
            if (map != null) {
                z = !map.equals(mapNo);
            } else {
                z = mapNo != null;
            }
            if (!z2 && !z3 && !z) {
                return false;
            }
        }
        return true;
    }

    private m o(Context context, String str) {
        o0oo o0ooVar;
        List<o0oo> listO = com.thinkup.core.common.o0.om.o(com.thinkup.core.common.o0.oo.o(context)).o(str, this.m0);
        if (listO != null && listO.size() > 0 && (o0ooVar = listO.get(0)) != null) {
            try {
                m mVarO = m.o(new JSONObject(o0ooVar.o0()));
                if (mVarO != null) {
                    mVarO.o(Long.parseLong(o0ooVar.o()));
                }
                return mVarO;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public final void n() {
        com.thinkup.core.common.n.o0n o0nVarM = com.thinkup.core.common.n.o0n.m();
        String strO00 = o0nVarM.o00();
        String strO0o = o0nVarM.o0o();
        Context context = this.oo;
        if (context == null || TextUtils.isEmpty(strO00) || TextUtils.isEmpty(strO0o)) {
            return;
        }
        m mVarM = m(strO00);
        Map<String, String> map = new HashMap<>();
        if (!mVarM.m) {
            map = mVarM.ommn();
        }
        com.thinkup.core.common.on.oo0 oo0Var = new com.thinkup.core.common.on.oo0(strO00, strO0o);
        oo0Var.o(map);
        n.m(context, oo0Var, new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.o0.o0.3
            final /* synthetic */ String m;
            final /* synthetic */ Context o;

            public AnonymousClass3(Context context2, String strO002) {
                context = context2;
                str = strO002;
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadCanceled(int i) {
                o0.this.om();
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadError(int i, String str, AdError adError) {
                o0.this.om();
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadFinish(int i, Object obj) throws JSONException {
                o0.o(o0.this, context, obj, str);
            }

            @Override // com.thinkup.core.common.n0.o0o
            public final void onLoadStart(int i) {
            }
        });
    }

    private m o(Context context, String str, JSONObject jSONObject) {
        try {
            m mVarM = o(context).m(str);
            if (!mVarM.mno()) {
                mVarM.o(jSONObject, null);
            }
        } catch (Throwable unused) {
        }
        m mVarO = m.o(jSONObject);
        mVarO.o(System.currentTimeMillis());
        com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.o0.o0.1
            final /* synthetic */ String m;
            final /* synthetic */ JSONObject n;
            final /* synthetic */ Context o;
            final /* synthetic */ m o0;

            public AnonymousClass1(Context context2, String str2, JSONObject jSONObject2, m mVarO2) {
                context = context2;
                str = str2;
                jSONObject = jSONObject2;
                mVar = mVarO2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.core.common.o0.om.o(com.thinkup.core.common.o0.oo.o(context)).o(str, jSONObject.toString(), o0.this.m0);
                m00.o(context, oo0.m.o, oo0.o.om0, mVar.nnn());
            }
        });
        return mVarO2;
    }

    public final synchronized void o(String str, String str2) {
        try {
            if (this.om) {
                return;
            }
            this.om = true;
            com.thinkup.core.common.on.oo0 oo0Var = new com.thinkup.core.common.on.oo0(str, str2);
            oo0Var.om();
            if (o0 != null) {
                oo0Var.o(o0.ommn());
            }
            this.mm.o(this.oo, oo0Var, new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.o0.o0.2
                final /* synthetic */ String o;

                public AnonymousClass2(String str3) {
                    str = str3;
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadCanceled(int i) {
                    o0.m(o0.this);
                    o0.this.om();
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadError(int i, String str3, AdError adError) {
                    o0.m(o0.this);
                    o0.this.om();
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadFinish(int i, Object obj) throws JSONException {
                    o0.m(o0.this);
                    o0 o0Var = o0.this;
                    o0.o(o0Var, o0Var.oo, obj, str);
                }

                @Override // com.thinkup.core.common.n0.o0o
                public final void onLoadStart(int i) {
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void n(String str) {
        o0m o0mVar = this.mo;
        if (o0mVar != null) {
            o0mVar.o(str);
        }
    }

    public static long m() {
        if (o0 == null || o0.n00() == 0) {
            return 204800L;
        }
        return o0.n00();
    }

    private static void o(Context context, m mVar) {
        if (mVar == null) {
            return;
        }
        String strOmm = mVar.omm();
        if (TextUtils.isEmpty(strOmm)) {
            return;
        }
        com.thinkup.core.common.res.m.o(context).o(new com.thinkup.core.common.res.oo(3, strOmm), (m.o) null);
    }

    private void o(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOmoo;
        try {
            m mVarM = m(com.thinkup.core.common.n.o0n.m().o00());
            if (mVarM == null || (jSONObjectOmoo = mVarM.omoo()) == null) {
                return;
            }
            jSONObject.put("a_c", jSONObjectOmoo);
        } catch (Exception unused) {
        }
    }

    private void o(Context context, Object obj, String str) throws JSONException {
        if (obj instanceof JSONObject) {
            m mVarO = o(context, str, (JSONObject) obj);
            if (mVarO != null) {
                o0 = mVarO;
                String strOnn = mVarO.onn();
                if (!TextUtils.isEmpty(strOnn) && TextUtils.isEmpty(com.thinkup.core.common.n.o0n.m().ono())) {
                    com.thinkup.core.common.n.o0n.m().mm(strOnn);
                }
                com.thinkup.core.common.o0o.o(context).o(o0);
                m mVar = o0;
                if (mVar != null) {
                    String strOmm = mVar.omm();
                    if (!TextUtils.isEmpty(strOmm)) {
                        com.thinkup.core.common.res.m.o(context).o(new com.thinkup.core.common.res.oo(3, strOmm), (m.o) null);
                    }
                }
                com.thinkup.core.common.ooo.m.m.o().o(new AnonymousClass4());
                oon.o().o(o0.m0());
                com.thinkup.core.common.n.o().m(o0.mm());
                com.thinkup.core.common.o.nn.o().oo();
                com.thinkup.core.common.n.o0n.m();
                com.thinkup.core.o.m.o(context.getApplicationContext()).o(mVarO.ooon());
                com.thinkup.core.common.n.o0n.m().m0m();
                com.thinkup.core.common.n.o0n.m().o(mVarO);
                com.thinkup.core.common.ooo.oo.o().o(mVarO.on());
                com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
                if (o0mVarN != null) {
                    o0mVarN.uploadAegisData(mVarO);
                }
            }
            om();
        }
    }

    public static /* synthetic */ void o(o0 o0Var, Context context, Object obj, String str) throws JSONException {
        if (obj instanceof JSONObject) {
            m mVarO = o0Var.o(context, str, (JSONObject) obj);
            if (mVarO != null) {
                o0 = mVarO;
                String strOnn = mVarO.onn();
                if (!TextUtils.isEmpty(strOnn) && TextUtils.isEmpty(com.thinkup.core.common.n.o0n.m().ono())) {
                    com.thinkup.core.common.n.o0n.m().mm(strOnn);
                }
                com.thinkup.core.common.o0o.o(context).o(o0);
                m mVar = o0;
                if (mVar != null) {
                    String strOmm = mVar.omm();
                    if (!TextUtils.isEmpty(strOmm)) {
                        com.thinkup.core.common.res.m.o(context).o(new com.thinkup.core.common.res.oo(3, strOmm), (m.o) null);
                    }
                }
                com.thinkup.core.common.ooo.m.m.o().o(o0Var.new AnonymousClass4());
                oon.o().o(o0.m0());
                com.thinkup.core.common.n.o().m(o0.mm());
                com.thinkup.core.common.o.nn.o().oo();
                com.thinkup.core.common.n.o0n.m();
                com.thinkup.core.o.m.o(context.getApplicationContext()).o(mVarO.ooon());
                com.thinkup.core.common.n.o0n.m().m0m();
                com.thinkup.core.common.n.o0n.m().o(mVarO);
                com.thinkup.core.common.ooo.oo.o().o(mVarO.on());
                com.thinkup.core.common.n.o0m o0mVarN = com.thinkup.core.common.n.o0n.m().n();
                if (o0mVarN != null) {
                    o0mVarN.uploadAegisData(mVarO);
                }
            }
            o0Var.om();
        }
    }
}
