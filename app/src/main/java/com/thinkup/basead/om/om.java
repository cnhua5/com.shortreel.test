package com.thinkup.basead.om;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.om.n;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;

/* loaded from: classes7.dex */
public final class om extends n {
    boolean mo;

    /* renamed from: com.thinkup.basead.om.om$1 */
    public class AnonymousClass1 implements com.thinkup.basead.on.n {
        final /* synthetic */ com.thinkup.basead.on.o0 o;

        public AnonymousClass1(com.thinkup.basead.on.o0 o0Var) {
            o0Var = o0Var;
        }

        @Override // com.thinkup.basead.on.n
        public final void onAdCacheLoaded() {
            o oVarO = om.this.o();
            com.thinkup.basead.on.o0 o0Var = o0Var;
            if (o0Var != null) {
                o0Var.onNativeAdLoaded(oVarO);
            }
        }

        @Override // com.thinkup.basead.on.n
        public final void onAdDataLoaded() {
        }

        @Override // com.thinkup.basead.on.n
        public final void onAdLoadFailed(com.thinkup.basead.o0.om omVar) {
            com.thinkup.basead.on.o0 o0Var = o0Var;
            if (o0Var != null) {
                o0Var.onNativeAdLoadError(omVar);
            }
        }
    }

    public om(Context context, n.m mVar, oom oomVar, boolean z) {
        super(context, mVar, oomVar);
        this.mo = z;
    }

    public final void o(com.thinkup.basead.on.o0 o0Var) {
        super.o(new com.thinkup.basead.on.n() { // from class: com.thinkup.basead.om.om.1
            final /* synthetic */ com.thinkup.basead.on.o0 o;

            public AnonymousClass1(com.thinkup.basead.on.o0 o0Var2) {
                o0Var = o0Var2;
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdCacheLoaded() {
                o oVarO = om.this.o();
                com.thinkup.basead.on.o0 o0Var2 = o0Var;
                if (o0Var2 != null) {
                    o0Var2.onNativeAdLoaded(oVarO);
                }
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdDataLoaded() {
            }

            @Override // com.thinkup.basead.on.n
            public final void onAdLoadFailed(com.thinkup.basead.o0.om omVar) {
                com.thinkup.basead.on.o0 o0Var2 = o0Var;
                if (o0Var2 != null) {
                    o0Var2.onNativeAdLoadError(omVar);
                }
            }
        });
    }

    public final o o() {
        if (!TextUtils.isEmpty(((o00) this.o0).o0())) {
            com.thinkup.basead.om.m.m mVar = this.m0;
            if (mVar != null) {
                return mVar.o(this.o, this.o0, this.m, this.mo);
            }
            return null;
        }
        if (TextUtils.equals(this.o0.oo0m(), com.thinkup.basead.om.o0.m.o)) {
            com.thinkup.basead.om.m.m mVar2 = this.m0;
            if (mVar2 != null) {
                return mVar2.o(this.o, this.o0, this.m, this.mo);
            }
            return null;
        }
        com.thinkup.basead.om.m.m mVar3 = this.m0;
        if (mVar3 != null) {
            return mVar3.o(this.o, this.o0, this.m, this.mo);
        }
        return null;
    }
}
