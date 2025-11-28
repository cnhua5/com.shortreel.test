package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class bo {

    @NonNull
    public final Context a;

    @NonNull
    public final ep b;

    @NonNull
    public final vo c;

    @NonNull
    public final cq d;
    public final kp e;

    @NonNull
    public final fp f;

    @NonNull
    public final rp g;

    @NonNull
    public final yp h;

    @Nullable
    public op i;

    @NonNull
    public final List<kp> j;

    public class b implements kp {
        public b() {
        }

        @Override // com.kwai.network.a.kp
        public void a(@NonNull z0 z0Var) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(z0Var);
                }
            }
        }

        @Override // com.kwai.network.a.kp
        public void b(int i) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.b(i);
                }
            }
        }

        public /* synthetic */ b(bo boVar, a aVar) {
            this();
        }

        @Override // com.kwai.network.a.kp
        public void a(@NonNull a1 a1Var) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(a1Var);
                }
            }
        }

        @Override // com.kwai.network.a.kp
        public void a(@Nullable String str, @Nullable JSONObject jSONObject) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(str, jSONObject);
                }
            }
        }

        @Override // com.kwai.network.a.kp
        public void a(int i) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(i);
                }
            }
        }

        @Override // com.kwai.network.a.kp
        public void a(@NonNull w1 w1Var) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(w1Var);
                }
            }
        }

        @Override // com.kwai.network.a.kp
        public void a(@NonNull c2 c2Var) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(c2Var);
                }
            }
        }

        @Override // com.kwai.network.a.kp
        public void a(@NonNull f2 f2Var) {
            for (kp kpVar : bo.this.j) {
                if (kpVar != null) {
                    kpVar.a(f2Var);
                }
            }
        }
    }

    public bo(@NonNull Context context, @NonNull ep epVar, @NonNull vo voVar, @NonNull e3 e3Var, @NonNull wp wpVar) {
        b bVar = new b();
        this.e = bVar;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        this.b = epVar;
        this.c = voVar;
        this.f = new fp().a(e3Var.e);
        this.g = new rp().a(e3Var.f);
        yp ypVar = new yp(this, wpVar.b());
        this.h = ypVar;
        this.d = new cq(ypVar, wpVar.a(), new dq(voVar), new bq(bVar, e3Var.i), wpVar.a(context), wpVar.c());
    }

    @NonNull
    public ep a() {
        return this.b;
    }

    @NonNull
    public Context b() {
        return this.a;
    }
}
