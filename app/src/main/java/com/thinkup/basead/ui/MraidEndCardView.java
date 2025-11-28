package com.thinkup.basead.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RelativeLayout;
import com.thinkup.basead.mm.oo;
import com.thinkup.basead.ui.MraidContainerView;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class MraidEndCardView extends BaseEndCardView {
    private static String m0 = "MraidEndCardView";
    o om;
    oo on;
    MraidContainerView oo;

    public interface o {
        void m();

        void n();

        void o();

        void o(String str);
    }

    public MraidEndCardView(Context context, ooo oooVar, oom oomVar, oo ooVar) {
        super(context, oooVar, oomVar);
        this.on = ooVar;
        setId(o0o.o(getContext(), "myoffer_end_card_id", "id"));
    }

    public void init(boolean z) {
        if (this.n.nn.m0m() == 0) {
            setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.MraidEndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MraidEndCardView mraidEndCardView = MraidEndCardView.this;
                    o oVar = mraidEndCardView.om;
                    if (oVar != null) {
                        oVar.o(mraidEndCardView.m.m0m());
                    }
                }
            });
        }
        this.oo = new MraidContainerView(getContext(), this.m, this.n, this.on, new MraidContainerView.o() { // from class: com.thinkup.basead.ui.MraidEndCardView.2
            @Override // com.thinkup.basead.ui.MraidContainerView.o
            public final void m() {
            }

            @Override // com.thinkup.basead.ui.MraidContainerView.o
            public final void n() {
                o oVar = MraidEndCardView.this.om;
                if (oVar != null) {
                    oVar.n();
                }
            }

            @Override // com.thinkup.basead.ui.MraidContainerView.o
            public final void o(String str) {
                o oVar = MraidEndCardView.this.om;
                if (oVar != null) {
                    oVar.o(str);
                }
            }

            @Override // com.thinkup.basead.ui.MraidContainerView.o
            public final void o() {
                o oVar = MraidEndCardView.this.om;
                if (oVar != null) {
                    oVar.o();
                }
            }
        });
        this.oo.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.oo);
        this.oo.setNeedRegisterVolumeChangeReceiver(true);
        this.oo.init();
        if (z) {
            this.oo.loadMraidWebView(1);
        }
    }

    @Override // com.thinkup.basead.ui.BaseEndCardView
    public final Drawable m() {
        return new com.thinkup.basead.ui.m.o();
    }

    @Override // com.thinkup.basead.ui.BaseEndCardView
    public final void o() {
        MraidContainerView mraidContainerView = this.oo;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MraidContainerView mraidContainerView = this.oo;
        if (mraidContainerView != null) {
            mraidContainerView.fireMraidIsViewable(z);
        }
    }

    public void setEndCardListener(o oVar) {
        this.om = oVar;
    }
}
