package com.thinkup.basead.ui.component.o;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.thinkup.basead.ui.ScanningAnimButton;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public final class oo extends n {
    @Override // com.thinkup.basead.ui.component.o.n, com.thinkup.basead.ui.component.o.o0
    public final void m(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(o0o.o(viewGroup.getContext(), "myoffer_large_cta_button_layout", "layout"), viewGroup);
        this.o = (ScanningAnimButton) viewGroup.findViewById(o0o.o(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
    }

    @Override // com.thinkup.basead.ui.component.o.n, com.thinkup.basead.ui.component.o.o0
    public final void o(ViewGroup viewGroup, ooo oooVar, oom oomVar, boolean z, m.o oVar) {
        super.o(viewGroup, oooVar, oomVar, z, oVar);
        if (this.o != null) {
            if (TextUtils.isEmpty(oooVar.onm())) {
                this.o.setText(com.thinkup.basead.m.oo.o(viewGroup.getContext(), oooVar));
            } else {
                this.o.setText(oooVar.onm());
            }
            if (oooVar.o0m() != null) {
                this.o.startAnimation(oooVar.o0m().ooo0());
            }
        }
    }
}
