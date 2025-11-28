package com.thinkup.basead.m0;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.thinkup.basead.m.n;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.ui.improveclick.m;
import com.thinkup.basead.ui.improveclick.m0;
import com.thinkup.basead.ui.improveclick.mn;
import com.thinkup.core.api.IOfferClickHandler;
import com.thinkup.core.common.on.n0o;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class oo extends n {
    com.thinkup.core.common.ooo.o.n mn;
    com.thinkup.basead.m.n n0;
    volatile boolean nm;
    View nn;
    View no;
    com.thinkup.basead.on.o o;
    View.OnClickListener o00;
    mn o0m;
    private final String o0n;
    View.OnClickListener o0o;

    /* renamed from: com.thinkup.basead.m0.oo$4, reason: invalid class name */
    public class AnonymousClass4 extends com.thinkup.core.common.ooo.o.o {
        public AnonymousClass4() {
        }

        @Override // com.thinkup.core.common.ooo.o.o, com.thinkup.core.common.ooo.o.m
        public final void recordImpression(View view) {
            oo.this.o0n();
        }
    }

    /* renamed from: com.thinkup.basead.m0.oo$5, reason: invalid class name */
    public class AnonymousClass5 implements m.o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.basead.ui.improveclick.m.o
        public final void o(int i, int i2) {
            oo.this.o(i, i2, false);
        }
    }

    /* renamed from: com.thinkup.basead.m0.oo$6, reason: invalid class name */
    public class AnonymousClass6 extends mn {
        public AnonymousClass6(ViewGroup viewGroup, ooo oooVar, oom oomVar, m.o oVar) {
            super(viewGroup, oooVar, oomVar, 5, oVar);
        }

        @Override // com.thinkup.basead.ui.improveclick.mn
        public final ViewGroup.LayoutParams o() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            if (oo.this.no != null) {
                layoutParams.gravity = 81;
                layoutParams.setMargins(0, 0, 0, 0);
            }
            return layoutParams;
        }
    }

    public oo(Context context, oom oomVar, String str, boolean z) {
        super(context, oomVar, str, z);
        this.o0n = getClass().getSimpleName();
        this.o00 = new View.OnClickListener() { // from class: com.thinkup.basead.m0.oo.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oo.this.o(view, false);
            }
        };
        this.o0o = new View.OnClickListener() { // from class: com.thinkup.basead.m0.oo.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                oo.this.o(view, true);
            }
        };
    }

    public static View n0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0n() {
        if (this.nm) {
            return;
        }
        o(114);
        this.nm = true;
        com.thinkup.basead.m0.o.m.o(this.n).o(this.on);
        com.thinkup.basead.m.m.o(8, this.on, new mm(this.o0, ""));
        com.thinkup.basead.on.o oVar = this.o;
        if (oVar != null) {
            oVar.onAdShow(new com.thinkup.basead.on.mm());
        }
    }

    private void oo0() {
        n0o n0oVar;
        oom oomVar;
        View view = this.no;
        if (view == null || !(view instanceof ViewGroup) || (n0oVar = this.on) == null || (oomVar = this.o0) == null) {
            return;
        }
        this.o0m = new AnonymousClass6((ViewGroup) view, n0oVar, oomVar, new AnonymousClass5());
    }

    private int oom() {
        n0o n0oVar = this.on;
        if (n0oVar != null) {
            return n0oVar.non();
        }
        return 0;
    }

    private int ooo() {
        n0o n0oVar = this.on;
        if (n0oVar != null) {
            return n0oVar.nom();
        }
        return 0;
    }

    public final String m() {
        n0o n0oVar = this.on;
        return n0oVar != null ? n0oVar.om0() : "";
    }

    public final String m0() {
        n0o n0oVar = this.on;
        return n0oVar != null ? n0oVar.onm() : "";
    }

    public final String mm() {
        n0o n0oVar = this.on;
        return n0oVar != null ? n0oVar.on0() : "";
    }

    public final String mn() {
        n0o n0oVar = this.on;
        return n0oVar != null ? n0oVar.ono() : "";
    }

    public final String mo() {
        n0o n0oVar = this.on;
        return n0oVar != null ? n0oVar.omm() : "";
    }

    public final int nm() {
        n0o n0oVar = this.on;
        if (n0oVar != null) {
            return n0oVar.non();
        }
        return 0;
    }

    public final void nn() {
        com.thinkup.core.common.ooo.o.n nVar = this.mn;
        if (nVar != null) {
            nVar.o();
        }
    }

    public final int no() {
        n0o n0oVar = this.on;
        if (n0oVar != null) {
            return n0oVar.nom();
        }
        return 0;
    }

    @Override // com.thinkup.basead.m0.o
    public final void o(Activity activity, Map<String, Object> map) {
    }

    public final void o00() {
        nn();
        o(112);
        this.o = null;
        com.thinkup.basead.m.n nVar = this.n0;
        if (nVar != null) {
            nVar.o0();
            this.n0 = null;
        }
        com.thinkup.core.common.ooo.o.n nVar2 = this.mn;
        if (nVar2 != null) {
            nVar2.m();
            this.mn = null;
        }
    }

    public final int o0m() {
        n0o n0oVar = this.on;
        if (n0oVar != null) {
            return n0oVar.noo();
        }
        return 0;
    }

    public final int o0o() {
        n0o n0oVar = this.on;
        if (n0oVar != null) {
            return n0oVar.moo();
        }
        return 0;
    }

    public final String on() {
        n0o n0oVar = this.on;
        return n0oVar != null ? n0oVar.omo() : "";
    }

    public final void o(View view, boolean z) {
        View view2 = this.nn;
        if (view2 != null && view == view2) {
            o(1, 1, z);
            return;
        }
        View view3 = this.no;
        if (view3 != null && view == view3) {
            o(1, 3, z);
        } else {
            o(1, 2, z);
        }
    }

    private void o(int i, int i2) {
        o(i, i2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final int i, final int i2, boolean z) {
        o0n();
        if (this.n0 == null) {
            this.n0 = new com.thinkup.basead.m.n(this.n, this.o0, this.on, this.no);
        }
        if (this.n0.o()) {
            return;
        }
        this.n0.o(new n.o() { // from class: com.thinkup.basead.m0.oo.3
            @Override // com.thinkup.basead.m.n.o
            public final void m() {
            }

            @Override // com.thinkup.basead.m.n.o
            public final void n() {
                m0.o().m();
            }

            @Override // com.thinkup.basead.m.n.o
            public final boolean o(String str, IOfferClickHandler iOfferClickHandler) {
                return false;
            }

            @Override // com.thinkup.basead.m.n.o
            public final void o() {
                com.thinkup.basead.on.o oVar = oo.this.o;
                if (oVar != null) {
                    oVar.onAdClick(new com.thinkup.basead.on.mm().o(i, i2));
                }
            }

            @Override // com.thinkup.basead.m.n.o
            public final void o(boolean z2) {
                com.thinkup.basead.on.o oVar = oo.this.o;
                if (oVar != null) {
                    oVar.onDeeplinkCallback(z2);
                }
            }
        });
        mm mmVar = new mm(this.o0, "");
        if (z) {
            mmVar.no = true;
        }
        this.n0.o(mmVar);
        o(113);
    }

    private void o(View view, View[] viewArr) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                o(viewGroup.getChildAt(i), viewArr);
            }
            return;
        }
        if ((view instanceof Button) || (view instanceof TextView)) {
            String string = ((TextView) view).getText().toString();
            if (TextUtils.isEmpty(string) || !TextUtils.equals(string, m0())) {
                return;
            }
            viewArr[0] = view;
        }
    }

    public final void o(com.thinkup.basead.on.o oVar) {
        this.o = oVar;
    }

    private void o(View view, View.OnClickListener onClickListener) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                o(viewGroup.getChildAt(i), onClickListener);
            }
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    private void o(View view) {
        oo ooVar;
        n0o n0oVar;
        oom oomVar;
        this.no = view;
        if (view == null || !(view instanceof ViewGroup) || (n0oVar = this.on) == null || (oomVar = this.o0) == null) {
            ooVar = this;
        } else {
            ooVar = this;
            ooVar.o0m = ooVar.new AnonymousClass6((ViewGroup) view, n0oVar, oomVar, new AnonymousClass5());
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        if (ooVar.mn == null) {
            view.getContext();
            ooVar.mn = new com.thinkup.core.common.ooo.o.n(1);
        }
        ooVar.mn.o(view, anonymousClass4);
    }

    private void o(int i) {
        mn mnVar = this.o0m;
        if (mnVar != null) {
            mnVar.o(i);
        }
    }

    public final void o(View view, List<View> list, List<View> list2) {
        oo ooVar;
        n0o n0oVar;
        oom oomVar;
        this.no = view;
        if (view == null || !(view instanceof ViewGroup) || (n0oVar = this.on) == null || (oomVar = this.o0) == null) {
            ooVar = this;
        } else {
            ooVar = this;
            ooVar.o0m = ooVar.new AnonymousClass6((ViewGroup) view, n0oVar, oomVar, new AnonymousClass5());
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        if (ooVar.mn == null) {
            view.getContext();
            ooVar.mn = new com.thinkup.core.common.ooo.o.n(1);
        }
        ooVar.mn.o(view, anonymousClass4);
        if (list != null && list.size() > 0) {
            View[] viewArr = new View[1];
            o(view, viewArr);
            View view2 = viewArr[0];
            if (view2 != null) {
                ooVar.nn = view2;
            }
            for (View view3 : list) {
                if (view3 != null) {
                    view3.setOnClickListener(ooVar.o00);
                }
            }
        } else {
            o(view, ooVar.o00);
        }
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        for (View view4 : list2) {
            if (view4 != null) {
                view4.setOnClickListener(ooVar.o0o);
            }
        }
    }
}
