package com.applovin.impl;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.impl.b6;
import java.util.List;

/* loaded from: classes3.dex */
public class i5 extends g5 {
    private final List g;
    private final Activity h;

    public i5(List list, Activity activity, com.applovin.impl.sdk.k kVar) {
        super("TaskAutoInitAdapters", kVar, true);
        this.g = list;
        this.h = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h3 h3Var) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Auto-initing adapter: " + h3Var);
        }
        this.a.S().a(h3Var, this.h);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.g.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.c;
                String str = this.b;
                StringBuilder sb = new StringBuilder();
                sb.append("Auto-initing ");
                sb.append(this.g.size());
                sb.append(" adapters");
                sb.append(this.a.t0().c() ? " in test mode" : "");
                sb.append("...");
                oVar.a(str, sb.toString());
            }
            if (TextUtils.isEmpty(this.a.V())) {
                this.a.Q0();
            } else if (!this.a.H0()) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.a.V());
            }
            if (this.h == null) {
                com.applovin.impl.sdk.o.h("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (final h3 h3Var : this.g) {
                if (h3Var.s()) {
                    this.a.r0().a(new Runnable() { // from class: com.applovin.impl.o0o0ƽo0o0Ȋƽ
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7652oOOoooOOoo.a(h3Var);
                        }
                    }, b6.b.MEDIATION);
                } else {
                    this.a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.a.O().a(this.b, "Skipping eager auto-init for adapter " + h3Var);
                    }
                }
            }
        }
    }
}
