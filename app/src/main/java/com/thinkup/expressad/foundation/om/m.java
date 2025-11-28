package com.thinkup.expressad.foundation.om;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.foundation.om.o.o;
import com.thinkup.expressad.widget.FeedBackButton;
import com.thinkup.expressad.widget.o.n;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class m {
    public static int m = -2;
    public static volatile boolean n = false;
    public static int o = -2;
    private final ConcurrentHashMap<String, com.thinkup.expressad.foundation.om.o.o> o0;
    private com.thinkup.expressad.om.o om;
    private final RelativeLayout.LayoutParams oo;

    public static class o {
        private static final m o = new m(0);
    }

    public /* synthetic */ m(byte b) {
        this();
    }

    private static boolean m(Context context, n nVar) {
        Activity activityO = o(context);
        if (activityO == null || nVar == null || activityO.isDestroyed()) {
            return false;
        }
        try {
            if (!nVar.isShowing() && !activityO.isFinishing()) {
                nVar.show();
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static m o() {
        return o.o;
    }

    private com.thinkup.expressad.foundation.om.o.o o0(String str) {
        if (TextUtils.isEmpty(str)) {
            str = com.thinkup.expressad.foundation.m.m.n().om();
        }
        if (this.o0.containsKey(str)) {
            return this.o0.get(str);
        }
        return null;
    }

    private void oo(String str) {
        o(str).oo();
    }

    public final void n(String str) {
        try {
            String strOm = TextUtils.isEmpty(str) ? com.thinkup.expressad.foundation.m.m.n().om() : str;
            com.thinkup.expressad.foundation.om.o.o oVar = this.o0.containsKey(strOm) ? this.o0.get(strOm) : null;
            if (oVar != null) {
                oVar.o0();
            }
            this.o0.remove(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private m() {
        this.o0 = new ConcurrentHashMap<>();
        this.oo = new RelativeLayout.LayoutParams(o, m);
    }

    public static Activity o(Context context) {
        Context contextM0 = com.thinkup.expressad.foundation.m.m.n().m0();
        Activity activity = null;
        try {
            Activity activity2 = contextM0 instanceof Activity ? (Activity) contextM0 : null;
            try {
                if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
                    activity2 = (Activity) context;
                }
                if (activity2 != null && !activity2.isFinishing()) {
                    if (!activity2.isDestroyed()) {
                        return activity2;
                    }
                }
                return null;
            } catch (Exception e) {
                e = e;
                activity = activity2;
                e.printStackTrace();
                return activity;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final boolean m() {
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.om.o oVarN = com.thinkup.expressad.om.m.n();
        this.om = oVarN;
        return oVarN.moo() != 0;
    }

    public final void m(String str, int i) {
        o(str).n(i);
    }

    public static boolean o(Context context, n nVar) {
        if (nVar == null) {
            return false;
        }
        return m(context, nVar);
    }

    public final FeedBackButton m(String str) {
        return o(str).n();
    }

    private void o(String str, int i, ViewGroup viewGroup) {
        com.thinkup.expressad.foundation.om.o.o oVarO = o(str);
        if (oVarO.n() != null) {
            oVarO.o(i);
            if (i == 0) {
                o(str, o0n.m().on(), viewGroup, null, null);
            }
        }
    }

    private void o(String str, int i, int i2, int i3, float f, float f2, float f3, String str2, String str3) {
        com.thinkup.expressad.foundation.om.o.o oVarO = o(str);
        Context contextOn = o0n.m().on();
        oVarO.o(oom.m(contextOn, f), oom.m(contextOn, f2), oom.m(contextOn, i), oom.m(contextOn, i2), oom.m(contextOn, i3), f3, str2, str3);
    }

    private void o(String str, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams) {
        o(str, context, viewGroup, layoutParams, null);
    }

    public final void o(String str, com.thinkup.expressad.foundation.om.o oVar) {
        o(str).o(new o.C0570o(str, oVar));
    }

    public final void o(String str, Context context, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, com.thinkup.expressad.foundation.om.o oVar) {
        if (m()) {
            com.thinkup.expressad.foundation.om.o.o oVarO = o(str);
            if (oVar != null) {
                oVarO.o(new o.C0570o(str, oVar));
            }
            FeedBackButton feedBackButtonN = oVarO.n();
            if (feedBackButtonN != null) {
                if (layoutParams == null) {
                    int iM = oom.m(o0n.m().on(), 10.0f);
                    this.oo.setMargins(iM, iM, iM, iM);
                    layoutParams = this.oo;
                }
                ViewGroup viewGroup2 = (ViewGroup) feedBackButtonN.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(feedBackButtonN);
                }
                Activity activityO = o(context);
                if (activityO != null && viewGroup == null) {
                    viewGroup = (ViewGroup) activityO.findViewById(R.id.content);
                }
                if (viewGroup != null) {
                    viewGroup.removeView(feedBackButtonN);
                    viewGroup.addView(feedBackButtonN, layoutParams);
                }
            }
        }
    }

    private void o(String str, int i, com.thinkup.expressad.foundation.om.o oVar) {
        com.thinkup.expressad.foundation.om.o.o oVarO = o(str);
        oVarO.o(new o.C0570o(str, oVar));
        if (i == 1) {
            oVarO.m();
        } else {
            oVarO.o();
        }
    }

    public final void o(String str, o0 o0Var) {
        o(str).o(o0Var);
    }

    public final void o(String str, int i) {
        o(str).m(i);
    }

    public final com.thinkup.expressad.foundation.om.o.o o(String str) {
        com.thinkup.expressad.foundation.om.o.o oVar;
        if (TextUtils.isEmpty(str)) {
            str = com.thinkup.expressad.foundation.m.m.n().om();
        }
        if (!this.o0.containsKey(str)) {
            oVar = new com.thinkup.expressad.foundation.om.o.o(str);
            this.o0.put(str, oVar);
        } else {
            oVar = this.o0.get(str);
        }
        if (oVar != null) {
            return oVar;
        }
        com.thinkup.expressad.foundation.om.o.o oVar2 = new com.thinkup.expressad.foundation.om.o.o(str);
        this.o0.put(str, oVar2);
        return oVar2;
    }

    public final void o(String str, FeedBackButton feedBackButton) {
        o(str).o(feedBackButton);
    }
}
