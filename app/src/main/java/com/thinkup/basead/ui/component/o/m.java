package com.thinkup.basead.ui.component.o;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.ScanningAnimButton;
import com.thinkup.basead.ui.om.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public final class m extends o {

    /* renamed from: com.thinkup.basead.ui.component.o.m$1 */
    public class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ m.o o;

        public AnonymousClass1(m.o oVar) {
            oVar = oVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            m.o oVar = oVar;
            if (oVar != null) {
                oVar.o(-100, 13);
            }
        }
    }

    /* renamed from: com.thinkup.basead.ui.component.o.m$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ m.o o;

        public AnonymousClass2(m.o oVar) {
            oVar = oVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            oVar.o(1, 1);
        }
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final void m(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(o0o.o(viewGroup.getContext(), "myoffer_close_cta_button_layout", "layout"), viewGroup);
        this.o = (ScanningAnimButton) viewGroup.findViewById(o0o.o(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
        this.m = (ScanningAnimButton) viewGroup.findViewById(o0o.o(viewGroup.getContext(), "myoffer_cta_button_minor", "id"));
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final void n(ViewGroup viewGroup) {
    }

    @Override // com.thinkup.basead.ui.component.o.o0
    public final void o(ViewGroup viewGroup, ooo oooVar, oom oomVar, boolean z, m.o oVar) {
        if (this.m != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            int i = layoutParams.width;
            if (i > 0 && i < o0o.o(viewGroup.getContext(), 240.0f)) {
                layoutParams.width = o0o.o(viewGroup.getContext(), 296.0f);
                viewGroup.setLayoutParams(layoutParams);
            }
            this.m.setVisibility(0);
            if (!TextUtils.isEmpty(oomVar.nn.on0n())) {
                this.m.setText(oomVar.nn.on0n());
            }
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.o.m.1
                final /* synthetic */ m.o o;

                public AnonymousClass1(m.o oVar2) {
                    oVar = oVar2;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o(-100, 13);
                    }
                }
            });
            this.m.setEnabled(false);
        }
        if (this.o != null) {
            if (TextUtils.isEmpty(oooVar.onm())) {
                this.o.setText(com.thinkup.basead.m.oo.o(viewGroup.getContext(), oooVar));
            } else {
                this.o.setText(oooVar.onm());
            }
            if (viewGroup.getParent() != null && (viewGroup.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewGroup.getParent()).setClipChildren(false);
            }
            if (oooVar.o0m() != null) {
                this.o.startAnimation(oooVar.o0m().ooo0());
            }
            if (oVar2 != null) {
                this.o.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.component.o.m.2
                    final /* synthetic */ m.o o;

                    public AnonymousClass2(m.o oVar2) {
                        oVar = oVar2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        oVar.o(1, 1);
                    }
                });
            }
        }
    }

    @Override // com.thinkup.basead.ui.component.o.o, com.thinkup.basead.ui.component.o.o0
    public final void o(ViewGroup viewGroup) {
        super.o(viewGroup);
        ScanningAnimButton scanningAnimButton = this.m;
        if (scanningAnimButton != null) {
            scanningAnimButton.setEnabled(true);
            Context context = viewGroup.getContext();
            this.m.setBackgroundResource(o0o.o(context, "myoffer_splash_bg_rectangle_btn_cta_close_minor_active", mn.n));
            this.m.setTextColor(context.getResources().getColor(o0o.o(context, "color_cta_text", "color")));
        }
    }
}
