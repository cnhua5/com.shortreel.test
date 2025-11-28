package com.thinkup.expressad.video.dynview.m0;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.dynview.mm.n;
import com.thinkup.expressad.video.dynview.om.m0;
import com.thinkup.expressad.video.dynview.om.oo;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class o {
    public o(Context context, List<o0> list, m0 m0Var, Map<String, Object> map) {
        new n();
        o(n.o(context, list), m0Var, map);
    }

    private void o(com.thinkup.expressad.video.dynview.n nVar, final m0 m0Var, Map<String, Object> map) {
        if (m0Var == null) {
            return;
        }
        if (nVar == null) {
            m0Var.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (nVar.o() == null) {
            m0Var.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_CONTEXT);
            return;
        }
        if (TextUtils.isEmpty(nVar.m())) {
            m0Var.o(com.thinkup.expressad.video.dynview.n.m.NOT_FOUND_LAYOUTNAME);
            return;
        }
        View viewInflate = LayoutInflater.from(nVar.o()).inflate(mn.o(nVar.o(), nVar.m(), "layout"), (ViewGroup) null);
        com.thinkup.expressad.video.dynview.m.m.o();
        com.thinkup.expressad.video.dynview.m.m.o(viewInflate, nVar);
        com.thinkup.expressad.video.dynview.m.o.o().o(viewInflate, nVar, map, new oo() { // from class: com.thinkup.expressad.video.dynview.m0.o.1
            @Override // com.thinkup.expressad.video.dynview.om.oo
            public final void o(View view, List<View> list) {
                com.thinkup.expressad.video.dynview.o oVar = new com.thinkup.expressad.video.dynview.o();
                oVar.o(view);
                oVar.o(list);
                oVar.o0();
                m0Var.o(oVar);
            }

            @Override // com.thinkup.expressad.video.dynview.om.oo
            public final void o(com.thinkup.expressad.video.dynview.n.m mVar) {
                m0Var.o(mVar);
            }
        });
    }

    public o(com.thinkup.expressad.video.dynview.n nVar, m0 m0Var, Map<String, Object> map) {
        o(nVar, m0Var, map);
    }
}
