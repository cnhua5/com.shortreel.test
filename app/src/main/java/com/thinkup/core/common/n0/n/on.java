package com.thinkup.core.common.n0.n;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class on implements mo {
    private static final String o = "HttpLoaderInterceptor";
    private final Context m;
    private final Map<String, mo> n;
    private final o o0;

    public on(Context context) {
        context = context instanceof Activity ? context.getApplicationContext() : context;
        this.m = context;
        this.n = new ConcurrentHashMap();
        this.o0 = new o(context);
    }

    @Override // com.thinkup.core.common.n0.n.mo
    public final com.thinkup.core.common.n0.m.om o(com.thinkup.core.common.n0.m.o0 o0Var) {
        mo moVarO;
        if (this.m != null && o0Var != null) {
            try {
                o oVar = this.o0;
                omVarO = oVar != null ? oVar.o(o0Var) : null;
                return ((omVarO == null || !omVarO.oo()) && (moVarO = o(this.m, o0Var)) != null) ? moVarO.o(o0Var) : omVarO;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return omVarO;
    }

    @Override // com.thinkup.core.common.n0.n.mo
    public final void o(com.thinkup.core.common.n0.m.om omVar, com.thinkup.core.common.n0.m.o0 o0Var) {
        if (this.m == null || omVar == null || o0Var == null) {
            return;
        }
        try {
            o oVar = this.o0;
            if (oVar != null) {
                oVar.o(omVar, o0Var);
            }
            mo moVarO = o(this.m, o0Var);
            if (moVarO != null) {
                moVarO.o(omVar, o0Var);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private mo o(Context context, com.thinkup.core.common.n0.m.o0 o0Var) {
        mo ooVar = null;
        if (o0Var == null || this.n == null) {
            return null;
        }
        String strM = o0Var.m();
        mo moVar = this.n.get(strM);
        if (moVar != null) {
            return moVar;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(strM)) {
                    switch (strM.hashCode()) {
                        case 261237151:
                            if (strM.equals(com.thinkup.core.common.n0.m.on.om)) {
                                ooVar = new oo(context);
                                break;
                            }
                            break;
                        case 1584672721:
                            if (strM.equals(com.thinkup.core.common.n0.m.on.m)) {
                                ooVar = new m(context);
                                break;
                            }
                            break;
                        case 1899111790:
                            if (strM.equals(com.thinkup.core.common.n0.m.on.n)) {
                                ooVar = new om(context);
                                break;
                            }
                            break;
                        case 1976115158:
                            if (strM.equals(com.thinkup.core.common.n0.m.on.o0)) {
                                ooVar = new n(context);
                                break;
                            }
                            break;
                    }
                    if (ooVar != null) {
                        this.n.put(strM, ooVar);
                    }
                }
            } finally {
            }
        }
        return ooVar;
    }

    private mo o(Context context, String str) {
        mo ooVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str) {
            case "get_cdn_domain":
                ooVar = new oo(context);
                break;
            case "app_strategy":
                ooVar = new m(context);
                break;
            case "eu_traffic":
                ooVar = new om(context);
                break;
            case "get_area":
                ooVar = new n(context);
                break;
        }
        if (ooVar != null) {
            this.n.put(str, ooVar);
        }
        return ooVar;
    }
}
