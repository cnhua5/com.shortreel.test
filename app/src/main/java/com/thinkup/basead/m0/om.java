package com.thinkup.basead.m0;

import android.app.Activity;
import android.content.Context;
import com.thinkup.basead.on.m;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mn;
import com.thinkup.basead.ui.BaseATActivity;
import com.thinkup.core.common.on.oom;
import java.util.Map;

/* loaded from: classes7.dex */
public class om extends n {
    public static final String o = "om";
    private mn mn;

    public om(Context context, oom oomVar, String str, boolean z) {
        super(context, oomVar, str, z);
    }

    public final void o(mn mnVar) {
        this.mn = mnVar;
    }

    @Override // com.thinkup.basead.m0.o
    public final void o(Activity activity, Map<String, Object> map) {
        try {
            if (this.n == null) {
                mn mnVar = this.mn;
                if (mnVar != null) {
                    mnVar.onShowFailed(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.m0m));
                    return;
                }
                return;
            }
            String string = "";
            try {
                Object obj = map.get("extra_scenario");
                if (obj != null) {
                    string = obj.toString();
                }
            } catch (Throwable unused) {
            }
            map.get(n.m0);
            int iIntValue = ((Integer) map.get(n.mm)).intValue();
            final String str = this.o0.m + this.oo + System.currentTimeMillis();
            com.thinkup.basead.on.m.o().o(str, new m.AbstractC0500m() { // from class: com.thinkup.basead.m0.om.1
                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void m() {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onVideoAdPlayEnd();
                    }
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void n() {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onRewarded();
                    }
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void o(mm mmVar) {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onAdShow(mmVar);
                    }
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void o0() {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onAdClosed();
                    }
                    com.thinkup.basead.on.m.o().m(str);
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void m(mm mmVar) {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onAdClick(mmVar);
                    }
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void o(com.thinkup.basead.o0.om omVar) {
                    String str2 = om.o;
                    omVar.n();
                    if (om.this.mn != null) {
                        om.this.mn.onShowFailed(omVar);
                    }
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void o() {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onVideoAdPlayStart();
                    }
                }

                @Override // com.thinkup.basead.on.m.AbstractC0500m
                public final void o(boolean z) {
                    String str2 = om.o;
                    if (om.this.mn != null) {
                        om.this.mn.onDeeplinkCallback(z);
                    }
                }
            });
            com.thinkup.core.basead.m.o oVar = new com.thinkup.core.basead.m.o();
            oVar.n = this.on;
            oVar.o0 = str;
            oVar.o = 1;
            oVar.m0 = this.o0;
            oVar.oo = iIntValue;
            oVar.m = string;
            BaseATActivity.o(activity, oVar);
        } catch (Exception e) {
            e.printStackTrace();
            mn mnVar2 = this.mn;
            if (mnVar2 != null) {
                mnVar2.onShowFailed(com.thinkup.basead.o0.on.o("-9999", e.getMessage()));
            }
        }
    }
}
