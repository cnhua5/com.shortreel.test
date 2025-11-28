package com.thinkup.basead.exoplayer.m0.o;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.m0.n0;
import com.thinkup.basead.exoplayer.m0.nn;
import com.thinkup.basead.exoplayer.m0.o.m;
import com.thinkup.basead.exoplayer.m0.o0m;
import com.thinkup.basead.exoplayer.m0.o0n;
import com.thinkup.basead.exoplayer.m0.om;
import com.thinkup.basead.exoplayer.mm.m0;
import com.thinkup.basead.exoplayer.mm.mn;
import com.thinkup.basead.exoplayer.onn;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class n extends om<o0n.o> {
    private static final String o = "AdsMediaSource";
    private final o0n m;
    private final Handler m0;
    private final onn.o mm;
    private C0463n mn;
    private final Map<o0n, List<n0>> mo;
    private final oo n;
    private onn n0;
    private com.thinkup.basead.exoplayer.m0.o.o nm;
    private o0n[][] nn;
    private Object no;
    private final com.thinkup.basead.exoplayer.m0.o.m o0;
    private long[][] o00;

    @Nullable
    private final Handler om;

    @Nullable
    private final o0 on;
    private final ViewGroup oo;

    public final class m implements n0.o {
        private final Uri m;
        private final int n;
        private final int o0;

        public m(Uri uri, int i, int i2) {
            this.m = uri;
            this.n = i;
            this.o0 = i2;
        }

        @Override // com.thinkup.basead.exoplayer.m0.n0.o
        public final void o(o0n.o oVar, final IOException iOException) {
            n.this.o(oVar).o(new mn(this.m), o.o(iOException));
            n.this.m0.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.m.1
                @Override // java.lang.Runnable
                public final void run() {
                    com.thinkup.basead.exoplayer.m0.o.m unused = n.this.o0;
                    int unused2 = m.this.n;
                    int unused3 = m.this.o0;
                }
            });
        }
    }

    /* renamed from: com.thinkup.basead.exoplayer.m0.o.n$n, reason: collision with other inner class name */
    public final class C0463n implements m.o {
        private final Handler m = new Handler();
        private volatile boolean n;

        public C0463n() {
        }

        @Override // com.thinkup.basead.exoplayer.m0.o.m.o
        public final void m() {
            if (this.n || n.this.om == null || n.this.on == null) {
                return;
            }
            n.this.om.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.n.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (C0463n.this.n) {
                        return;
                    }
                    o0 unused = n.this.on;
                }
            });
        }

        public final void n() {
            this.n = true;
            this.m.removeCallbacksAndMessages(null);
        }

        @Override // com.thinkup.basead.exoplayer.m0.o.m.o
        public final void o(final com.thinkup.basead.exoplayer.m0.o.o oVar) {
            if (this.n) {
                return;
            }
            this.m.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.n.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (C0463n.this.n) {
                        return;
                    }
                    n.o(n.this, oVar);
                }
            });
        }

        @Override // com.thinkup.basead.exoplayer.m0.o.m.o
        public final void o() {
            if (this.n || n.this.om == null || n.this.on == null) {
                return;
            }
            n.this.om.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.n.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C0463n.this.n) {
                        return;
                    }
                    o0 unused = n.this.on;
                }
            });
        }

        @Override // com.thinkup.basead.exoplayer.m0.o.m.o
        public final void o(final o oVar, mn mnVar) {
            if (this.n) {
                return;
            }
            n.this.o((o0n.o) null).o(mnVar, oVar);
            if (n.this.om == null || n.this.on == null) {
                return;
            }
            n.this.om.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.n.4
                @Override // java.lang.Runnable
                public final void run() {
                    if (C0463n.this.n) {
                        return;
                    }
                    if (oVar.oo != 3) {
                        o0 unused = n.this.on;
                        return;
                    }
                    o0 unused2 = n.this.on;
                    o oVar2 = oVar;
                    com.thinkup.basead.exoplayer.mn.o.m(oVar2.oo == 3);
                    oVar2.getCause();
                }
            });
        }
    }

    public static final class o extends IOException {
        public static final int m = 1;
        public static final int n = 2;
        public static final int o = 0;
        public static final int o0 = 3;
        public final int oo;

        @Retention(RetentionPolicy.SOURCE)
        /* renamed from: com.thinkup.basead.exoplayer.m0.o.n$o$o, reason: collision with other inner class name */
        public @interface InterfaceC0464o {
        }

        private o(int i, Exception exc) {
            super(exc);
            this.oo = i;
        }

        private static o m(Exception exc) {
            return new o(2, exc);
        }

        public static o o(Exception exc) {
            return new o(0, exc);
        }

        private static o o(Exception exc, int i) {
            return new o(1, new IOException("Failed to load ad group ".concat(String.valueOf(i)), exc));
        }

        private static o o(RuntimeException runtimeException) {
            return new o(3, runtimeException);
        }

        private RuntimeException o() {
            com.thinkup.basead.exoplayer.mn.o.m(this.oo == 3);
            return (RuntimeException) getCause();
        }
    }

    @Deprecated
    public interface o0 {
        void m();

        void n();

        void o();

        void o0();
    }

    public interface oo {
        o0n m(Uri uri);

        int[] o();
    }

    private n(o0n o0nVar, m0.o oVar, com.thinkup.basead.exoplayer.m0.o.m mVar, ViewGroup viewGroup) {
        this(o0nVar, new nn.n(oVar), mVar, viewGroup, (Handler) null, (o0) null);
    }

    private n(o0n o0nVar, oo ooVar, com.thinkup.basead.exoplayer.m0.o.m mVar, ViewGroup viewGroup) {
        this(o0nVar, ooVar, mVar, viewGroup, (Handler) null, (o0) null);
    }

    private void n() {
        com.thinkup.basead.exoplayer.m0.o.o oVar = this.nm;
        if (oVar == null || this.n0 == null) {
            return;
        }
        com.thinkup.basead.exoplayer.m0.o.o oVarO = oVar.o(this.o00);
        this.nm = oVarO;
        o(oVarO.on == 0 ? this.n0 : new com.thinkup.basead.exoplayer.m0.o.o0(this.n0, this.nm), this.no);
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    @Nullable
    public final /* bridge */ /* synthetic */ o0n.o o(o0n.o oVar, o0n.o oVar2) {
        o0n.o oVar3 = oVar;
        return oVar3.o() ? oVar3 : oVar2;
    }

    @Deprecated
    private n(o0n o0nVar, m0.o oVar, com.thinkup.basead.exoplayer.m0.o.m mVar, ViewGroup viewGroup, @Nullable Handler handler, @Nullable o0 o0Var) {
        this(o0nVar, new nn.n(oVar), mVar, viewGroup, handler, o0Var);
    }

    private void m(onn onnVar, Object obj) {
        this.n0 = onnVar;
        this.no = obj;
        n();
    }

    @Deprecated
    private n(o0n o0nVar, oo ooVar, com.thinkup.basead.exoplayer.m0.o.m mVar, ViewGroup viewGroup, @Nullable Handler handler, @Nullable o0 o0Var) {
        this.m = o0nVar;
        this.n = ooVar;
        this.o0 = mVar;
        this.oo = viewGroup;
        this.om = handler;
        this.on = o0Var;
        this.m0 = new Handler(Looper.getMainLooper());
        this.mo = new HashMap();
        this.mm = new onn.o();
        this.nn = new o0n[0][];
        this.o00 = new long[0][];
    }

    @Override // com.thinkup.basead.exoplayer.m0.om
    public final /* synthetic */ void o(o0n.o oVar, o0n o0nVar, onn onnVar, @Nullable Object obj) {
        o0n.o oVar2 = oVar;
        if (oVar2.o()) {
            int i = oVar2.m;
            int i2 = oVar2.n;
            com.thinkup.basead.exoplayer.mn.o.o(onnVar.n() == 1);
            this.o00[i][i2] = onnVar.o(0, this.mm, false).o0;
            if (this.mo.containsKey(o0nVar)) {
                List<n0> list = this.mo.get(o0nVar);
                for (int i3 = 0; i3 < list.size(); i3++) {
                    list.get(i3).om();
                }
                this.mo.remove(o0nVar);
            }
            n();
            return;
        }
        this.n0 = onnVar;
        this.no = obj;
        n();
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o(final com.thinkup.basead.exoplayer.m0 m0Var, boolean z) {
        super.o(m0Var, z);
        com.thinkup.basead.exoplayer.mn.o.o(z);
        final C0463n c0463n = new C0463n();
        this.mn = c0463n;
        o((n) new o0n.o(0), this.m);
        this.m0.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.1
            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.basead.exoplayer.m0.o.m unused = n.this.o0;
                ViewGroup unused2 = n.this.oo;
            }
        });
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final o0m o(o0n.o oVar, com.thinkup.basead.exoplayer.mm.m mVar) {
        if (this.nm.on > 0 && oVar.o()) {
            int i = oVar.m;
            int i2 = oVar.n;
            Uri uri = this.nm.mo[i].m[i2];
            if (this.nn[i].length <= i2) {
                o0n o0nVarM = this.n.m(uri);
                o0n[][] o0nVarArr = this.nn;
                o0n[] o0nVarArr2 = o0nVarArr[i];
                int length = o0nVarArr2.length;
                if (i2 >= length) {
                    int i3 = i2 + 1;
                    o0nVarArr[i] = (o0n[]) Arrays.copyOf(o0nVarArr2, i3);
                    long[][] jArr = this.o00;
                    jArr[i] = Arrays.copyOf(jArr[i], i3);
                    Arrays.fill(this.o00[i], length, i3, -9223372036854775807L);
                }
                this.nn[i][i2] = o0nVarM;
                this.mo.put(o0nVarM, new ArrayList());
                o((n) oVar, o0nVarM);
            }
            o0n o0nVar = this.nn[i][i2];
            n0 n0Var = new n0(o0nVar, new o0n.o(0, oVar.o0), mVar);
            n0Var.o(new m(uri, i, i2));
            List<n0> list = this.mo.get(o0nVar);
            if (list == null) {
                n0Var.om();
                return n0Var;
            }
            list.add(n0Var);
            return n0Var;
        }
        n0 n0Var2 = new n0(this.m, oVar, mVar);
        n0Var2.om();
        return n0Var2;
    }

    @Override // com.thinkup.basead.exoplayer.m0.o0n
    public final void o(o0m o0mVar) {
        n0 n0Var = (n0) o0mVar;
        List<n0> list = this.mo.get(n0Var.o);
        if (list != null) {
            list.remove(n0Var);
        }
        n0Var.on();
    }

    @Override // com.thinkup.basead.exoplayer.m0.om, com.thinkup.basead.exoplayer.m0.n
    public final void o() {
        super.o();
        this.mn.n();
        this.mn = null;
        this.mo.clear();
        this.n0 = null;
        this.no = null;
        this.nm = null;
        this.nn = new o0n[0][];
        this.o00 = new long[0][];
        this.m0.post(new Runnable() { // from class: com.thinkup.basead.exoplayer.m0.o.n.2
            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.basead.exoplayer.m0.o.m unused = n.this.o0;
            }
        });
    }

    /* renamed from: o, reason: avoid collision after fix types in other method */
    private void o2(o0n.o oVar, o0n o0nVar, onn onnVar, @Nullable Object obj) {
        if (oVar.o()) {
            int i = oVar.m;
            int i2 = oVar.n;
            com.thinkup.basead.exoplayer.mn.o.o(onnVar.n() == 1);
            this.o00[i][i2] = onnVar.o(0, this.mm, false).o0;
            if (this.mo.containsKey(o0nVar)) {
                List<n0> list = this.mo.get(o0nVar);
                for (int i3 = 0; i3 < list.size(); i3++) {
                    list.get(i3).om();
                }
                this.mo.remove(o0nVar);
            }
            n();
            return;
        }
        this.n0 = onnVar;
        this.no = obj;
        n();
    }

    @Nullable
    /* renamed from: o, reason: avoid collision after fix types in other method */
    private static o0n.o o2(o0n.o oVar, o0n.o oVar2) {
        return oVar.o() ? oVar : oVar2;
    }

    private void o(com.thinkup.basead.exoplayer.m0.o.o oVar) {
        if (this.nm == null) {
            o0n[][] o0nVarArr = new o0n[oVar.on][];
            this.nn = o0nVarArr;
            Arrays.fill(o0nVarArr, new o0n[0]);
            long[][] jArr = new long[oVar.on][];
            this.o00 = jArr;
            Arrays.fill(jArr, new long[0]);
        }
        this.nm = oVar;
        n();
    }

    private void o(o0n o0nVar, int i, int i2, onn onnVar) {
        com.thinkup.basead.exoplayer.mn.o.o(onnVar.n() == 1);
        this.o00[i][i2] = onnVar.o(0, this.mm, false).o0;
        if (this.mo.containsKey(o0nVar)) {
            List<n0> list = this.mo.get(o0nVar);
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3).om();
            }
            this.mo.remove(o0nVar);
        }
        n();
    }

    public static /* synthetic */ void o(n nVar, com.thinkup.basead.exoplayer.m0.o.o oVar) {
        if (nVar.nm == null) {
            o0n[][] o0nVarArr = new o0n[oVar.on][];
            nVar.nn = o0nVarArr;
            Arrays.fill(o0nVarArr, new o0n[0]);
            long[][] jArr = new long[oVar.on][];
            nVar.o00 = jArr;
            Arrays.fill(jArr, new long[0]);
        }
        nVar.nm = oVar;
        nVar.n();
    }
}
