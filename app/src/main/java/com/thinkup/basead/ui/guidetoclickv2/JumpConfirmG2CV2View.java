package com.thinkup.basead.ui.guidetoclickv2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;

/* loaded from: classes7.dex */
public class JumpConfirmG2CV2View extends BaseG2CV2View {
    private TextView o0;
    private LinearLayout oo;

    public JumpConfirmG2CV2View(Context context) {
        super(context);
    }

    @Override // com.thinkup.basead.ui.guidetoclickv2.BaseG2CV2View
    public final void o(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(o0o.o(getContext(), "myoffer_g2c_v2_jump_confirm", "layout"), this);
        setBackgroundResource(o0o.o(getContext(), "myoffer_g2c_jump_confirm_bg", mn.n));
        this.oo = (LinearLayout) findViewById(o0o.o(getContext(), "myoffer_ll_jump_confirm_container", "id"));
        TextView textView = (TextView) findViewById(o0o.o(getContext(), "myoffer_g2c_jump_confirm_ignore", "id"));
        this.o0 = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.ui.guidetoclickv2.JumpConfirmG2CV2View.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                m.o oVar = JumpConfirmG2CV2View.this.n;
                if (oVar != null) {
                    oVar.o(11, 19);
                }
            }
        });
        if (i != 2) {
            this.oo.setPadding(o0o.o(getContext(), 18.0f), 0, 0, 0);
        }
    }
}
