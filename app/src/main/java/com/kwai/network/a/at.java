package com.kwai.network.a;

import com.kwai.network.a.xs;
import com.kwai.network.a.ys;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class at {
    public static final cj a = new a("onKSUEvent", 3, 4);
    public static final cj b = new b("onEventBus", 3, 4);
    public static final cj c = new c("onKLog", 4, 4);
    public static final cj d = new d("onAppEvent", 3, 4);
    public static final cj e = new e("onHttp", 4, 4);

    public static class a extends cj {
        public a(String str, int i, int i2) {
            super(str, i, i2);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (!(obj instanceof qs)) {
                throw new IllegalArgumentException("onKSUEvent() arg0 must be KSU.event, " + objArr[0]);
            }
            Object obj2 = objArr[1];
            if (!(obj2 instanceof bj)) {
                throw new IllegalArgumentException("onKSUEvent() arg1 not valid, " + objArr[1]);
            }
            Object obj3 = objArr[2];
            if (obj3 instanceof bj) {
                at.a(ajVar, new zs(((qs) obj).b, (bj) obj2, (bj) obj3));
                return 1;
            }
            throw new IllegalArgumentException("onKSUEvent() arg2 not valid, " + objArr[2]);
        }
    }

    public static class b extends cj {
        public b(String str, int i, int i2) {
            super(str, i, i2);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (!(obj instanceof ns)) {
                throw new IllegalArgumentException("onEventBus() arg0 must be EventBus.event, " + objArr[0]);
            }
            Object obj2 = objArr[1];
            if (!(obj2 instanceof bj)) {
                throw new IllegalArgumentException("onEventBus() arg1 not valid, " + objArr[1]);
            }
            Object obj3 = objArr[2];
            if (obj3 instanceof bj) {
                at.a(ajVar, new vs(((ns) obj).b, (bj) obj2, (bj) obj3));
                return 1;
            }
            throw new IllegalArgumentException("onEventBus() arg2 not valid, " + objArr[2]);
        }
    }

    public static class c extends cj {
        public c(String str, int i, int i2) {
            super(str, i, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x007d  */
        @Override // com.kwai.network.a.cj
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.aj r12, java.lang.Object... r13) {
            /*
                Method dump skipped, instructions count: 229
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.at.c.a(com.kwai.network.a.aj, java.lang.Object[]):java.lang.Object");
        }
    }

    public static class d extends cj {
        public d(String str, int i, int i2) {
            super(str, i, i2);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (!(obj instanceof ms)) {
                throw new IllegalArgumentException("onAppEvent() arg0 must be AppEvent.event, " + objArr[0]);
            }
            Object obj2 = objArr[1];
            if (!(obj2 instanceof bj)) {
                throw new IllegalArgumentException("onAppEvent() arg1 not valid, " + objArr[1]);
            }
            Object obj3 = objArr[2];
            if (obj3 instanceof bj) {
                at.a(ajVar, new ts(((ms) obj).b, (bj) obj2, (bj) obj3));
                return 1;
            }
            throw new IllegalArgumentException("onAppEvent() arg2 not valid, " + objArr[2]);
        }
    }

    public static class e extends cj {
        public e(String str, int i, int i2) {
            super(str, i, i2);
        }

        @Override // com.kwai.network.a.cj
        public Object a(aj ajVar, Object... objArr) {
            Object obj = objArr[0];
            if (!(obj instanceof os)) {
                throw new IllegalArgumentException("onHttp() arg0 must be Http.type, " + objArr[0]);
            }
            Object obj2 = objArr[1];
            if (!(obj2 instanceof String)) {
                throw new IllegalArgumentException("onHttp() arg1 is not string, " + objArr[1]);
            }
            Object obj3 = objArr[2];
            if (!(obj3 instanceof bj)) {
                throw new IllegalArgumentException("onHttp() arg1 not valid, " + objArr[1]);
            }
            Object obj4 = objArr[3];
            if (obj4 instanceof bj) {
                at.a(ajVar, new xs(((os) obj).b, (String) obj2, (bj) obj3, (bj) obj4));
                return 1;
            }
            throw new IllegalArgumentException("onHttp() arg2 not valid, " + objArr[2]);
        }
    }

    public static void a(aj ajVar, us usVar) {
        xs xsVar;
        xs.a aVar;
        ys ysVar;
        String str;
        HashMap<String, Object> map = ajVar.b;
        Object obj = map == null ? null : map.get("__registers__");
        if (!(obj instanceof bt)) {
            throw new RuntimeException("registers not enabled");
        }
        bt btVar = (bt) obj;
        if (usVar instanceof ws) {
            ws wsVar = (ws) usVar;
            btVar.a.a(wsVar.c, btVar.j, wsVar);
        }
        if (usVar instanceof zs) {
            zs zsVar = (zs) usVar;
            btVar.b.a(zsVar.c, btVar.j, zsVar);
        }
        if (usVar instanceof vs) {
            vs vsVar = (vs) usVar;
            btVar.c.a(vsVar.c, btVar.j, vsVar);
        }
        if ((usVar instanceof ys) && (str = (ysVar = (ys) usVar).d) != null && ysVar.c == ys.a.Product) {
            btVar.d.a(str, btVar.j, ysVar);
        }
        if (usVar instanceof ts) {
            ts tsVar = (ts) usVar;
            btVar.e.a(tsVar.c, btVar.j, tsVar);
            switch (tsVar.c) {
                case onApplicationForeground:
                case onApplicationBackground:
                    btVar.g = true;
                    break;
                case onAdActivityCreate:
                case onAdActivityStart:
                case onAdActivityResume:
                case onAdActivityPause:
                case onAdActivityStop:
                case onAdActivityDestroy:
                    btVar.h = true;
                    break;
                case onNetworkChanged:
                    btVar.i = true;
                    break;
            }
        }
        if (!(usVar instanceof xs) || (aVar = (xsVar = (xs) usVar).c) == null || aVar == xs.a.unknown) {
            return;
        }
        btVar.f.a(aVar, btVar.j, xsVar);
    }
}
