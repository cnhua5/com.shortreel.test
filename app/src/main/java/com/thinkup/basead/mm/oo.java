package com.thinkup.basead.mm;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.ono;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class oo {
    oom m;
    m n;
    private WeakReference<View> nm;
    private List<WeakReference<View>> nn;
    private boolean no;
    ooo o;
    o o0;
    float om;
    float on;
    o0 oo;
    private final String mm = oo.class.getSimpleName();
    private boolean mn = false;
    private boolean n0 = false;
    boolean m0 = false;
    boolean mo = false;

    /* renamed from: com.thinkup.basead.mm.oo$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ int m;
        final /* synthetic */ View o;

        public AnonymousClass1(View view, int i) {
            view = view;
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            oo ooVar;
            m mVar;
            View view;
            View view2;
            oo ooVar2 = oo.this;
            if (ooVar2.m0 || ooVar2.mo) {
                return;
            }
            Context contextOn = o0n.m().on();
            if (contextOn == null) {
                contextOn = com.thinkup.basead.n.o().oo();
            }
            if (contextOn == null && (view2 = view) != null && (contextOn = view2.getContext()) != null) {
                contextOn = contextOn.getApplicationContext();
            }
            String unused = oo.this.mm;
            int i = i;
            try {
                switch (i) {
                    case 112:
                        oo ooVar3 = oo.this;
                        m mVar2 = ooVar3.n;
                        if (mVar2 != null) {
                            ooVar3.mo = true;
                            mVar2.m();
                            oo.this.n = null;
                            break;
                        }
                        break;
                    case 113:
                        oo ooVar4 = oo.this;
                        o0 o0Var = ooVar4.oo;
                        if (o0Var != null && ooVar4.n != null) {
                            o0Var.mm();
                            break;
                        }
                        break;
                    case 114:
                        if (!oo.this.n0) {
                            oo.oo(oo.this);
                            if (!oo.this.o()) {
                                boolean zIsEmpty = TextUtils.isEmpty(oo.this.o.onn());
                                boolean z = !zIsEmpty;
                                oo ooVar5 = oo.this;
                                m mVar3 = ooVar5.n;
                                if (mVar3 != null && ooVar5.o0 == null) {
                                    ooVar5.o0 = mVar3.n();
                                }
                                oo ooVar6 = oo.this;
                                o oVar = ooVar6.o0;
                                if (oVar != null) {
                                    oVar.o(z);
                                    oo.this.o0.o();
                                } else {
                                    oom oomVar = ooVar6.m;
                                    String str = oomVar != null ? oomVar.o0 : "";
                                    ooo oooVar = ooVar6.o;
                                    iO00n = oooVar != null ? oooVar.o00n() : 0;
                                    String unused2 = oo.this.mm;
                                    com.thinkup.core.common.oo0.oo.m("Omsdk Exception", "create omsdkAdEvent fail:is empty,requestId:" + str + ",offerResourceType:" + iO00n, o0n.m().o0m());
                                }
                                if (!zIsEmpty && (mVar = (ooVar = oo.this).n) != null && ooVar.oo == null) {
                                    ooVar.oo = mVar.o0();
                                    break;
                                }
                            }
                        } else {
                            break;
                        }
                        break;
                    default:
                        switch (i) {
                            case 201:
                                if (view != null) {
                                    if (!oo.this.o()) {
                                        boolean z2 = !TextUtils.isEmpty(oo.this.o.onn());
                                        oo ooVar7 = oo.this;
                                        om omVarO = om.o();
                                        oo ooVar8 = oo.this;
                                        ooVar7.n = omVarO.o(contextOn, z2, ooVar8.o, ooVar8.m);
                                    } else if (!(view instanceof WebView) || contextOn == null) {
                                        oo.o(oo.this, "2", "omsdkMeasureView is not webview");
                                    } else if (!TextUtils.isEmpty(oo.this.o.nn())) {
                                        oo ooVar9 = oo.this;
                                        om omVarO2 = om.o();
                                        WebView webView = (WebView) view;
                                        oo ooVar10 = oo.this;
                                        ooVar9.n = omVarO2.o(contextOn, webView, ooVar10.o, ooVar10.m);
                                    }
                                    oo ooVar11 = oo.this;
                                    m mVar4 = ooVar11.n;
                                    if (mVar4 == null) {
                                        ooVar11.m0 = true;
                                        break;
                                    } else {
                                        mVar4.o(view);
                                        if (oo.this.nm != null && (view = (View) oo.this.nm.get()) != null) {
                                            oo.this.n.m(view);
                                        }
                                        if (oo.this.nn != null && !oo.this.nn.isEmpty()) {
                                            ArrayList arrayList = new ArrayList();
                                            while (iO00n < oo.this.nn.size()) {
                                                View view3 = (View) ((WeakReference) oo.this.nn.get(iO00n)).get();
                                                if (view3 != null) {
                                                    arrayList.add(view3);
                                                }
                                                iO00n++;
                                            }
                                            oo.this.n.o(arrayList);
                                        }
                                        oo.this.n.o();
                                        break;
                                    }
                                } else {
                                    oo.o(oo.this, "2", "omsdkMeasureView is empty");
                                    oo.this.m0 = true;
                                    break;
                                }
                            case 202:
                                oo ooVar12 = oo.this;
                                o0 o0Var2 = ooVar12.oo;
                                if (o0Var2 != null && ooVar12.n != null) {
                                    o0Var2.o(ooVar12.om, ooVar12.on);
                                    break;
                                }
                                break;
                            case 203:
                                oo ooVar13 = oo.this;
                                o0 o0Var3 = ooVar13.oo;
                                if (o0Var3 != null && ooVar13.n != null) {
                                    o0Var3.o();
                                    break;
                                }
                                break;
                            case 204:
                                oo ooVar14 = oo.this;
                                o0 o0Var4 = ooVar14.oo;
                                if (o0Var4 != null && ooVar14.n != null) {
                                    o0Var4.m();
                                    break;
                                }
                                break;
                            case 205:
                                oo ooVar15 = oo.this;
                                o0 o0Var5 = ooVar15.oo;
                                if (o0Var5 != null && ooVar15.n != null) {
                                    o0Var5.n();
                                    break;
                                }
                                break;
                            case 206:
                                oo ooVar16 = oo.this;
                                o0 o0Var6 = ooVar16.oo;
                                if (o0Var6 != null && ooVar16.n != null) {
                                    o0Var6.o0();
                                    break;
                                }
                                break;
                            case 207:
                                oo ooVar17 = oo.this;
                                o0 o0Var7 = ooVar17.oo;
                                if (o0Var7 != null && ooVar17.n != null) {
                                    o0Var7.oo();
                                    break;
                                }
                                break;
                            case 208:
                                oo ooVar18 = oo.this;
                                o0 o0Var8 = ooVar18.oo;
                                if (o0Var8 != null && ooVar18.n != null) {
                                    o0Var8.om();
                                    break;
                                }
                                break;
                            case 209:
                                oo ooVar19 = oo.this;
                                o0 o0Var9 = ooVar19.oo;
                                if (o0Var9 != null && ooVar19.n != null) {
                                    o0Var9.on();
                                    break;
                                }
                                break;
                            case 210:
                                oo ooVar20 = oo.this;
                                o0 o0Var10 = ooVar20.oo;
                                if (o0Var10 != null && ooVar20.n != null) {
                                    o0Var10.m0();
                                    break;
                                }
                                break;
                            case 211:
                                oo ooVar21 = oo.this;
                                o0 o0Var11 = ooVar21.oo;
                                if (o0Var11 != null && ooVar21.n != null) {
                                    o0Var11.mo();
                                    break;
                                }
                                break;
                            case 212:
                                oo ooVar22 = oo.this;
                                o0 o0Var12 = ooVar22.oo;
                                if (o0Var12 != null && ooVar22.n != null) {
                                    o0Var12.o(ooVar22.on);
                                    break;
                                }
                                break;
                        }
                }
            } catch (Throwable th) {
                if (o0n.m().m00()) {
                    th.printStackTrace();
                }
                String unused3 = oo.this.mm;
                th.getMessage();
                com.thinkup.core.common.oo0.oo.m("Omsdk Exception", "handle:" + i + " with throwable:" + th.getMessage(), o0n.m().o0m());
            }
        }
    }

    public oo(ooo oooVar, oom oomVar) {
        this.o = oooVar;
        this.m = oomVar;
        ono.o();
        boolean zO0 = ono.o0();
        this.no = zO0;
        if (zO0) {
            return;
        }
        o0n.m().m00();
    }

    public static /* synthetic */ boolean oo(oo ooVar) {
        ooVar.n0 = true;
        return true;
    }

    private static boolean n() {
        return om.o().m();
    }

    public final void m(View view) {
        if (view != null) {
            if (this.nn == null) {
                this.nn = new ArrayList();
            }
            this.nn.add(new WeakReference<>(view));
        }
    }

    public final void o(int i, View view) {
        if (this.mn || !this.no || !om.o().m() || this.m0 || this.mo || TextUtils.isEmpty(this.o.o0mm())) {
            return;
        }
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.mm.oo.1
            final /* synthetic */ int m;
            final /* synthetic */ View o;

            public AnonymousClass1(View view2, int i2) {
                view = view2;
                i = i2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oo ooVar;
                m mVar;
                View view2;
                View view22;
                oo ooVar2 = oo.this;
                if (ooVar2.m0 || ooVar2.mo) {
                    return;
                }
                Context contextOn = o0n.m().on();
                if (contextOn == null) {
                    contextOn = com.thinkup.basead.n.o().oo();
                }
                if (contextOn == null && (view22 = view) != null && (contextOn = view22.getContext()) != null) {
                    contextOn = contextOn.getApplicationContext();
                }
                String unused = oo.this.mm;
                int i2 = i;
                try {
                    switch (i2) {
                        case 112:
                            oo ooVar3 = oo.this;
                            m mVar2 = ooVar3.n;
                            if (mVar2 != null) {
                                ooVar3.mo = true;
                                mVar2.m();
                                oo.this.n = null;
                                break;
                            }
                            break;
                        case 113:
                            oo ooVar4 = oo.this;
                            o0 o0Var = ooVar4.oo;
                            if (o0Var != null && ooVar4.n != null) {
                                o0Var.mm();
                                break;
                            }
                            break;
                        case 114:
                            if (!oo.this.n0) {
                                oo.oo(oo.this);
                                if (!oo.this.o()) {
                                    boolean zIsEmpty = TextUtils.isEmpty(oo.this.o.onn());
                                    boolean z = !zIsEmpty;
                                    oo ooVar5 = oo.this;
                                    m mVar3 = ooVar5.n;
                                    if (mVar3 != null && ooVar5.o0 == null) {
                                        ooVar5.o0 = mVar3.n();
                                    }
                                    oo ooVar6 = oo.this;
                                    o oVar = ooVar6.o0;
                                    if (oVar != null) {
                                        oVar.o(z);
                                        oo.this.o0.o();
                                    } else {
                                        oom oomVar = ooVar6.m;
                                        String str = oomVar != null ? oomVar.o0 : "";
                                        ooo oooVar = ooVar6.o;
                                        iO00n = oooVar != null ? oooVar.o00n() : 0;
                                        String unused2 = oo.this.mm;
                                        com.thinkup.core.common.oo0.oo.m("Omsdk Exception", "create omsdkAdEvent fail:is empty,requestId:" + str + ",offerResourceType:" + iO00n, o0n.m().o0m());
                                    }
                                    if (!zIsEmpty && (mVar = (ooVar = oo.this).n) != null && ooVar.oo == null) {
                                        ooVar.oo = mVar.o0();
                                        break;
                                    }
                                }
                            } else {
                                break;
                            }
                            break;
                        default:
                            switch (i2) {
                                case 201:
                                    if (view != null) {
                                        if (!oo.this.o()) {
                                            boolean z2 = !TextUtils.isEmpty(oo.this.o.onn());
                                            oo ooVar7 = oo.this;
                                            om omVarO = om.o();
                                            oo ooVar8 = oo.this;
                                            ooVar7.n = omVarO.o(contextOn, z2, ooVar8.o, ooVar8.m);
                                        } else if (!(view instanceof WebView) || contextOn == null) {
                                            oo.o(oo.this, "2", "omsdkMeasureView is not webview");
                                        } else if (!TextUtils.isEmpty(oo.this.o.nn())) {
                                            oo ooVar9 = oo.this;
                                            om omVarO2 = om.o();
                                            WebView webView = (WebView) view;
                                            oo ooVar10 = oo.this;
                                            ooVar9.n = omVarO2.o(contextOn, webView, ooVar10.o, ooVar10.m);
                                        }
                                        oo ooVar11 = oo.this;
                                        m mVar4 = ooVar11.n;
                                        if (mVar4 == null) {
                                            ooVar11.m0 = true;
                                            break;
                                        } else {
                                            mVar4.o(view);
                                            if (oo.this.nm != null && (view2 = (View) oo.this.nm.get()) != null) {
                                                oo.this.n.m(view2);
                                            }
                                            if (oo.this.nn != null && !oo.this.nn.isEmpty()) {
                                                ArrayList arrayList = new ArrayList();
                                                while (iO00n < oo.this.nn.size()) {
                                                    View view3 = (View) ((WeakReference) oo.this.nn.get(iO00n)).get();
                                                    if (view3 != null) {
                                                        arrayList.add(view3);
                                                    }
                                                    iO00n++;
                                                }
                                                oo.this.n.o(arrayList);
                                            }
                                            oo.this.n.o();
                                            break;
                                        }
                                    } else {
                                        oo.o(oo.this, "2", "omsdkMeasureView is empty");
                                        oo.this.m0 = true;
                                        break;
                                    }
                                case 202:
                                    oo ooVar12 = oo.this;
                                    o0 o0Var2 = ooVar12.oo;
                                    if (o0Var2 != null && ooVar12.n != null) {
                                        o0Var2.o(ooVar12.om, ooVar12.on);
                                        break;
                                    }
                                    break;
                                case 203:
                                    oo ooVar13 = oo.this;
                                    o0 o0Var3 = ooVar13.oo;
                                    if (o0Var3 != null && ooVar13.n != null) {
                                        o0Var3.o();
                                        break;
                                    }
                                    break;
                                case 204:
                                    oo ooVar14 = oo.this;
                                    o0 o0Var4 = ooVar14.oo;
                                    if (o0Var4 != null && ooVar14.n != null) {
                                        o0Var4.m();
                                        break;
                                    }
                                    break;
                                case 205:
                                    oo ooVar15 = oo.this;
                                    o0 o0Var5 = ooVar15.oo;
                                    if (o0Var5 != null && ooVar15.n != null) {
                                        o0Var5.n();
                                        break;
                                    }
                                    break;
                                case 206:
                                    oo ooVar16 = oo.this;
                                    o0 o0Var6 = ooVar16.oo;
                                    if (o0Var6 != null && ooVar16.n != null) {
                                        o0Var6.o0();
                                        break;
                                    }
                                    break;
                                case 207:
                                    oo ooVar17 = oo.this;
                                    o0 o0Var7 = ooVar17.oo;
                                    if (o0Var7 != null && ooVar17.n != null) {
                                        o0Var7.oo();
                                        break;
                                    }
                                    break;
                                case 208:
                                    oo ooVar18 = oo.this;
                                    o0 o0Var8 = ooVar18.oo;
                                    if (o0Var8 != null && ooVar18.n != null) {
                                        o0Var8.om();
                                        break;
                                    }
                                    break;
                                case 209:
                                    oo ooVar19 = oo.this;
                                    o0 o0Var9 = ooVar19.oo;
                                    if (o0Var9 != null && ooVar19.n != null) {
                                        o0Var9.on();
                                        break;
                                    }
                                    break;
                                case 210:
                                    oo ooVar20 = oo.this;
                                    o0 o0Var10 = ooVar20.oo;
                                    if (o0Var10 != null && ooVar20.n != null) {
                                        o0Var10.m0();
                                        break;
                                    }
                                    break;
                                case 211:
                                    oo ooVar21 = oo.this;
                                    o0 o0Var11 = ooVar21.oo;
                                    if (o0Var11 != null && ooVar21.n != null) {
                                        o0Var11.mo();
                                        break;
                                    }
                                    break;
                                case 212:
                                    oo ooVar22 = oo.this;
                                    o0 o0Var12 = ooVar22.oo;
                                    if (o0Var12 != null && ooVar22.n != null) {
                                        o0Var12.o(ooVar22.on);
                                        break;
                                    }
                                    break;
                            }
                    }
                } catch (Throwable th) {
                    if (o0n.m().m00()) {
                        th.printStackTrace();
                    }
                    String unused3 = oo.this.mm;
                    th.getMessage();
                    com.thinkup.core.common.oo0.oo.m("Omsdk Exception", "handle:" + i + " with throwable:" + th.getMessage(), o0n.m().o0m());
                }
            }
        });
    }

    public final void m() {
        this.mn = true;
    }

    private void o(String str, String str2) {
        String str3;
        if (!o()) {
            if (!TextUtils.isEmpty(this.o.onn())) {
                str3 = "3";
            } else {
                str3 = "2";
            }
        } else {
            str3 = "1";
        }
        com.thinkup.core.common.oo0.oo.o(this.m, this.o, om.o().n(), str3, false, str, str2);
    }

    public final boolean o() {
        return !com.thinkup.basead.m.oo.o(this.o, this.m) && this.o.nm();
    }

    public final void o(boolean z) {
        if (z) {
            this.on = 0.0f;
        } else {
            this.on = 1.0f;
        }
    }

    public final void o(long j) {
        this.om = j;
    }

    public final void o(View view) {
        if (view != null) {
            this.nm = new WeakReference<>(view);
        }
    }

    public static /* synthetic */ void o(oo ooVar, String str, String str2) {
        String str3;
        if (!ooVar.o()) {
            if (!TextUtils.isEmpty(ooVar.o.onn())) {
                str3 = "3";
            } else {
                str3 = "2";
            }
        } else {
            str3 = "1";
        }
        com.thinkup.core.common.oo0.oo.o(ooVar.m, ooVar.o, om.o().n(), str3, false, str, str2);
    }
}
