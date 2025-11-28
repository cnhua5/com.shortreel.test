package com.thinkup.basead.om.oo;

import android.content.Context;
import android.text.TextUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.basead.m.n.n;
import com.thinkup.basead.mo.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.om.om.n;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.on.nmn;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    private static volatile o n;
    private Context m;
    ConcurrentHashMap<String, Boolean> o = new ConcurrentHashMap<>(3);

    /* renamed from: com.thinkup.basead.om.oo.o$1, reason: invalid class name */
    public class AnonymousClass1 implements o0o {
        final /* synthetic */ InterfaceC0499o m;
        final /* synthetic */ oom o;

        public AnonymousClass1(oom oomVar, InterfaceC0499o interfaceC0499o) {
            this.o = oomVar;
            this.m = interfaceC0499o;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            InterfaceC0499o interfaceC0499o = this.m;
            if (interfaceC0499o != null) {
                interfaceC0499o.o(null, on.o(on.mo, "Cancel Request."));
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            InterfaceC0499o interfaceC0499o = this.m;
            if (interfaceC0499o != null) {
                interfaceC0499o.o(null, on.o(on.mo, str));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00ea  */
        @Override // com.thinkup.core.common.n0.o0o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onLoadFinish(int r6, java.lang.Object r7) throws org.json.JSONException {
            /*
                r5 = this;
                r6 = 0
                r0 = r7
                org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Exception -> L14
                java.lang.String r1 = "sdk_updatetime"
                long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L15
                r0.put(r1, r2)     // Catch: java.lang.Exception -> L15
                com.thinkup.core.common.on.oom r1 = r5.o     // Catch: java.lang.Exception -> L15
                com.thinkup.core.common.on.nmn r1 = com.thinkup.basead.om.oo.m.o(r1, r0)     // Catch: java.lang.Exception -> L15
                goto L16
            L14:
                r0 = r6
            L15:
                r1 = r6
            L16:
                java.lang.String r2 = "30001"
                if (r1 == 0) goto Lea
                com.thinkup.basead.om.om.m.o(r1)
                int r7 = r1.oo()
                r3 = 1
                if (r7 != r3) goto L62
                com.thinkup.basead.om.oo.o r7 = com.thinkup.basead.om.oo.o.this
                android.content.Context r7 = com.thinkup.basead.om.oo.o.o(r7)
                android.content.Context r7 = r7.getApplicationContext()
                java.lang.String r3 = r1.m0n()
                boolean r7 = com.thinkup.basead.m.m.o(r7, r3)
                if (r7 == 0) goto L62
                com.thinkup.basead.om.om.n r7 = com.thinkup.basead.om.om.n.o()
                com.thinkup.basead.om.oo.o r0 = com.thinkup.basead.om.oo.o.this
                android.content.Context r0 = com.thinkup.basead.om.oo.o.o(r0)
                com.thinkup.core.common.on.oom r3 = r5.o
                java.lang.String r4 = r3.m
                java.lang.String r3 = r3.n
                java.lang.String r3 = com.thinkup.basead.om.om.n.o(r4, r3)
                com.thinkup.core.common.on.oom r4 = r5.o
                com.thinkup.core.common.on.oon r4 = r4.nn
                r7.o(r0, r3, r1, r4)
                com.thinkup.basead.om.oo.o$o r7 = r5.m
                if (r7 == 0) goto Lfe
                java.lang.String r0 = "Application installed."
                com.thinkup.basead.o0.om r0 = com.thinkup.basead.o0.on.o(r2, r0)
                r7.o(r6, r0)
                goto Lfe
            L62:
                int r7 = r1.oo()
                r3 = 2
                if (r7 != r3) goto La6
                com.thinkup.basead.om.oo.o r7 = com.thinkup.basead.om.oo.o.this
                android.content.Context r7 = com.thinkup.basead.om.oo.o.o(r7)
                android.content.Context r7 = r7.getApplicationContext()
                java.lang.String r3 = r1.m0n()
                boolean r7 = com.thinkup.basead.m.m.o(r7, r3)
                if (r7 != 0) goto La6
                com.thinkup.basead.om.om.n r7 = com.thinkup.basead.om.om.n.o()
                com.thinkup.basead.om.oo.o r0 = com.thinkup.basead.om.oo.o.this
                android.content.Context r0 = com.thinkup.basead.om.oo.o.o(r0)
                com.thinkup.core.common.on.oom r3 = r5.o
                java.lang.String r4 = r3.m
                java.lang.String r3 = r3.n
                java.lang.String r3 = com.thinkup.basead.om.om.n.o(r4, r3)
                com.thinkup.core.common.on.oom r4 = r5.o
                com.thinkup.core.common.on.oon r4 = r4.nn
                r7.o(r0, r3, r1, r4)
                com.thinkup.basead.om.oo.o$o r7 = r5.m
                if (r7 == 0) goto Lfe
                java.lang.String r0 = "Application not installed yet."
                com.thinkup.basead.o0.om r0 = com.thinkup.basead.o0.on.o(r2, r0)
                r7.o(r6, r0)
                goto Lfe
            La6:
                com.thinkup.core.common.on.oom r6 = r5.o
                com.thinkup.basead.om.om.o.o(r6, r1)
                com.thinkup.basead.o0.mm r6 = new com.thinkup.basead.o0.mm
                com.thinkup.core.common.on.oom r7 = r5.o
                java.lang.String r2 = ""
                r6.<init>(r7, r2)
                r7 = 10
                com.thinkup.basead.m.m.o(r7, r1, r6)
                com.thinkup.core.basead.m.o()
                com.thinkup.basead.om.oo.o r6 = com.thinkup.basead.om.oo.o.this
                android.content.Context r6 = com.thinkup.basead.om.oo.o.o(r6)
                com.thinkup.core.basead.m.o()
                com.thinkup.core.common.on.oom r7 = r5.o
                java.lang.String r7 = com.thinkup.core.basead.m.o(r7)
                java.lang.String r0 = r0.toString()
                com.thinkup.core.basead.m.o(r6, r7, r0)
                com.thinkup.basead.om.oo.o r6 = com.thinkup.basead.om.oo.o.this
                com.thinkup.core.common.on.oom r7 = r5.o
                com.thinkup.basead.om.oo.o.o(r6, r7, r1)
                com.thinkup.basead.om.oo.o$o r6 = r5.m
                if (r6 == 0) goto Le0
                r6.o()
            Le0:
                com.thinkup.basead.om.oo.o r6 = com.thinkup.basead.om.oo.o.this
                com.thinkup.core.common.on.oom r7 = r5.o
                com.thinkup.basead.om.oo.o$o r0 = r5.m
                com.thinkup.basead.om.oo.o.o(r6, r1, r7, r0)
                return
            Lea:
                com.thinkup.basead.om.oo.o$o r0 = r5.m
                if (r0 == 0) goto Lfe
                if (r7 == 0) goto Lf5
                java.lang.String r7 = r7.toString()
                goto Lf7
            Lf5:
                java.lang.String r7 = "No Ad Return."
            Lf7:
                com.thinkup.basead.o0.om r7 = com.thinkup.basead.o0.on.o(r2, r7)
                r0.o(r6, r7)
            Lfe:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.om.oo.o.AnonymousClass1.onLoadFinish(int, java.lang.Object):void");
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.basead.om.oo.o$o, reason: collision with other inner class name */
    public interface InterfaceC0499o {
        void o();

        void o(nmn nmnVar);

        void o(nmn nmnVar, om omVar);
    }

    private o(Context context) {
        this.m = context.getApplicationContext();
    }

    private void m(oom oomVar, String str, InterfaceC0499o interfaceC0499o) throws NumberFormatException {
        nmn nmnVarO;
        int i;
        int i2;
        int i3;
        try {
            nmnVarO = o(oomVar);
        } catch (Throwable unused) {
            nmnVarO = null;
        }
        if (nmnVarO != null && !nmnVarO.o0no()) {
            o(oomVar, nmnVarO);
            if (interfaceC0499o != null) {
                interfaceC0499o.o();
            }
            o(nmnVarO, oomVar, interfaceC0499o);
            return;
        }
        if (TextUtils.isEmpty(oomVar.nn.on0())) {
            i3 = 0;
            i2 = 0;
        } else {
            try {
                String[] strArrSplit = oomVar.nn.on0().split(TextureRenderKeys.KEY_IS_X);
                i = Integer.parseInt(strArrSplit[0]);
                try {
                    i2 = Integer.parseInt(strArrSplit[1]);
                } catch (Throwable unused2) {
                    i2 = 0;
                    i3 = i;
                    new o0(oomVar, i3, i2, n.o().o(this.m, n.o(oomVar.m, oomVar.n)), str).o(0, (o0o) new AnonymousClass1(oomVar, interfaceC0499o));
                }
            } catch (Throwable unused3) {
                i = 0;
            }
            i3 = i;
        }
        new o0(oomVar, i3, i2, n.o().o(this.m, n.o(oomVar.m, oomVar.n)), str).o(0, (o0o) new AnonymousClass1(oomVar, interfaceC0499o));
    }

    public static o o(Context context) {
        if (n == null) {
            synchronized (o.class) {
                try {
                    if (n == null) {
                        n = new o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final void o(oom oomVar, String str, InterfaceC0499o interfaceC0499o) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        com.thinkup.core.basead.m.o();
        String strO = com.thinkup.core.basead.m.o(oomVar);
        nmn nmnVarO = null;
        if (this.o.contains(strO) && this.o.get(strO).booleanValue()) {
            interfaceC0499o.o(null, on.o(on.on, on.oon));
            return;
        }
        this.o.put(strO, Boolean.TRUE);
        try {
            nmnVarO = o(oomVar);
        } catch (Throwable unused) {
        }
        if (nmnVarO != null && !nmnVarO.o0no()) {
            o(oomVar, nmnVarO);
            interfaceC0499o.o();
            o(nmnVarO, oomVar, interfaceC0499o);
            return;
        }
        if (TextUtils.isEmpty(oomVar.nn.on0())) {
            i3 = 0;
            i2 = 0;
        } else {
            try {
                String[] strArrSplit = oomVar.nn.on0().split(TextureRenderKeys.KEY_IS_X);
                i = Integer.parseInt(strArrSplit[0]);
                try {
                    i2 = Integer.parseInt(strArrSplit[1]);
                } catch (Throwable unused2) {
                    i2 = 0;
                    i3 = i;
                    new o0(oomVar, i3, i2, n.o().o(this.m, n.o(oomVar.m, oomVar.n)), str).o(0, (o0o) new AnonymousClass1(oomVar, interfaceC0499o));
                }
            } catch (Throwable unused3) {
                i = 0;
            }
            i3 = i;
        }
        new o0(oomVar, i3, i2, n.o().o(this.m, n.o(oomVar.m, oomVar.n)), str).o(0, (o0o) new AnonymousClass1(oomVar, interfaceC0499o));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(oom oomVar, ooo oooVar) {
        o0m o0mVarN = o0n.m().n();
        if (o0mVarN != null && o0mVarN.o()) {
            o0mVarN.fillDataFetchStatus(this.m, oooVar, oomVar);
        } else {
            oooVar.no(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final nmn nmnVar, final oom oomVar, final InterfaceC0499o interfaceC0499o) {
        com.thinkup.basead.m.om.o();
        com.thinkup.basead.m.om.o(oomVar.m, nmnVar, oomVar, new n.m() { // from class: com.thinkup.basead.om.oo.o.2
            @Override // com.thinkup.basead.m.n.n.m
            public final void o() {
                ConcurrentHashMap<String, Boolean> concurrentHashMap = o.this.o;
                com.thinkup.core.basead.m.o();
                concurrentHashMap.put(com.thinkup.core.basead.m.o(oomVar), Boolean.FALSE);
                InterfaceC0499o interfaceC0499o2 = interfaceC0499o;
                if (interfaceC0499o2 != null) {
                    interfaceC0499o2.o(nmnVar);
                }
            }

            @Override // com.thinkup.basead.m.n.n.m
            public final void o(om omVar) {
                ConcurrentHashMap<String, Boolean> concurrentHashMap = o.this.o;
                com.thinkup.core.basead.m.o();
                concurrentHashMap.put(com.thinkup.core.basead.m.o(oomVar), Boolean.FALSE);
                InterfaceC0499o interfaceC0499o2 = interfaceC0499o;
                if (interfaceC0499o2 != null) {
                    interfaceC0499o2.o(nmnVar, omVar);
                }
            }
        });
    }

    private nmn o(oom oomVar) {
        com.thinkup.core.basead.m.o();
        String strO = com.thinkup.core.basead.m.o(oomVar);
        com.thinkup.core.basead.m.o();
        String strO2 = com.thinkup.core.basead.m.o(this.m, strO);
        nmn nmnVarO = null;
        if (TextUtils.isEmpty(strO2)) {
            return null;
        }
        try {
            nmnVarO = m.o(oomVar, new JSONObject(strO2));
        } catch (Throwable unused) {
        }
        if (nmnVarO != null) {
            com.thinkup.basead.om.om.m.o(nmnVarO);
            com.thinkup.basead.om.om.o.o(oomVar, nmnVarO);
        }
        return nmnVarO;
    }
}
