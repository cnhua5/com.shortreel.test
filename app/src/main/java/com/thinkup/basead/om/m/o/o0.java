package com.thinkup.basead.om.m.o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.thinkup.basead.oo;
import com.thinkup.basead.ui.BaseMediaTUView;
import com.thinkup.basead.ui.OwnNativeTUView;
import com.thinkup.basead.ui.SimpleMediaTUView;
import com.thinkup.basead.ui.SimplePlayerMediaView;
import com.thinkup.basead.ui.improveclick.om;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.expressad.foundation.m0.mn;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes7.dex */
public final class o0 extends n {
    FrameLayout ono;

    public o0(Context context, nn0 nn0Var, oom oomVar, boolean z) {
        super(context, nn0Var, oomVar, z);
    }

    @Override // com.thinkup.basead.om.o
    public final ViewGroup m() {
        OwnNativeTUView ownNativeTUViewM0n = m0n();
        this.o00 = ownNativeTUViewM0n;
        return ownNativeTUViewM0n;
    }

    @Override // com.thinkup.basead.om.m.o.n
    public final View mon() {
        View[] viewArr = new View[1];
        o(this.o00, viewArr);
        if (viewArr[0] == null) {
            return this.o00;
        }
        this.o0o = new WeakReference<>(viewArr[0]);
        return viewArr[0];
    }

    @Override // com.thinkup.basead.om.o
    public final View o(Context context, boolean z, BaseMediaTUView.o oVar) {
        oon oonVar;
        if (this.mo == 1 && !TextUtils.isEmpty(this.m.onn())) {
            SimplePlayerMediaView simplePlayerMediaView = new SimplePlayerMediaView(context);
            o((com.thinkup.basead.ui.o) simplePlayerMediaView);
            return simplePlayerMediaView;
        }
        if (TextUtils.isEmpty(this.m.on0())) {
            return null;
        }
        SimpleMediaTUView simpleMediaTUView = new SimpleMediaTUView(context);
        simpleMediaTUView.initView(this.m);
        oom oomVar = this.n;
        if (oomVar != null && (oonVar = oomVar.nn) != null && oonVar.m0m() != 1) {
            simpleMediaTUView.setOnClickListener(this.omn);
        }
        return simpleMediaTUView;
    }

    @Override // com.thinkup.basead.om.m.o.o, com.thinkup.basead.om.o
    public final View on0() {
        if (!com.thinkup.basead.m.oo.o(this.n)) {
            return null;
        }
        if (this.ono == null) {
            FrameLayout frameLayout = new FrameLayout(this.o);
            this.ono = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            this.omo.put(om.o.m, this.ono);
        }
        return this.ono;
    }

    @Override // com.thinkup.basead.om.m.o.n, com.thinkup.basead.om.o
    public final void o(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
        nn0 nn0Var;
        final Context context;
        super.o(view, list, list2, layoutParams, view2);
        if (this.o00 == null || (nn0Var = this.m) == null || this.n == null || TextUtils.isEmpty(nn0Var.nnn()) || (context = this.o00.getContext()) == null) {
            return;
        }
        ImageView imageView = new ImageView(context);
        int iO = o0o.o(context, 5.0f);
        int iO2 = o0o.o(context, 24.0f);
        int iO3 = o0o.o(context, 4.0f);
        imageView.setPadding(iO, iO, iO, iO);
        imageView.setBackgroundResource(o0o.o(context, "myoffer_bg_feedback_button", mn.n));
        imageView.setImageResource(o0o.o(context, "myoffer_feedback_icon", mn.n));
        if (layoutParams != null) {
            layoutParams.width = iO2;
            layoutParams.height = iO2;
        } else {
            layoutParams = new FrameLayout.LayoutParams(iO2, iO2);
            layoutParams.gravity = 83;
            layoutParams.bottomMargin = iO3;
            layoutParams.leftMargin = iO3;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.basead.om.m.o.o0.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                com.thinkup.basead.oo ooVar = new com.thinkup.basead.oo();
                Context context2 = context;
                o0 o0Var = o0.this;
                ooVar.o(context2, o0Var.m, o0Var.n, new oo.o() { // from class: com.thinkup.basead.om.m.o.o0.1.1
                    @Override // com.thinkup.basead.oo.o
                    public final void m() {
                    }

                    @Override // com.thinkup.basead.oo.o
                    public final void o() {
                    }
                });
            }
        });
        this.o00.addView(imageView, layoutParams);
    }

    private void o(View view, View[] viewArr) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                o(viewGroup.getChildAt(i), viewArr);
            }
            return;
        }
        if ((view instanceof TextView) && TextUtils.equals(((TextView) view).getText().toString(), this.m.onm())) {
            viewArr[0] = view;
        }
    }
}
