package com.thinkup.basead.webtemplet.adformat;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.thinkup.basead.ui.RoundCornerRelativeLayout;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.basead.webtemplet.o.m;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.m;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class oo implements m {
    ooo m;
    oom n;
    final String o = getClass().getSimpleName();
    private o o0;
    private com.thinkup.basead.ui.component.o oo;

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void controlShakeView(Object obj, String str) throws JSONException {
        try {
            if (!com.thinkup.basead.m.oo.o(this.n)) {
                com.thinkup.basead.webtemplet.o.o(obj, "not support shake");
                return;
            }
            int iOptInt = new JSONObject(str).optInt("control_show", 0);
            o oVar = this.o0;
            if (oVar == null) {
                com.thinkup.basead.webtemplet.o.o(obj, "bridgeListener empty");
            } else {
                oVar.m(iOptInt);
                com.thinkup.basead.webtemplet.o.m(obj, "");
            }
        } catch (Throwable th) {
            m(obj, "notifyClose", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void h5ShowException(Object obj, String str) throws JSONException {
        if (obj instanceof com.thinkup.basead.webtemplet.oo) {
            try {
                WTWebView wTWebView = ((com.thinkup.basead.webtemplet.oo) obj).o;
                if (wTWebView == null) {
                    com.thinkup.basead.webtemplet.o.o(obj, "WTWebView empty");
                } else {
                    wTWebView.h5ShowException(str);
                    com.thinkup.basead.webtemplet.o.m(obj, "");
                }
            } catch (Throwable th) {
                m(obj, "h5ShowException", th);
            }
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void initSuccess(Object obj, String str) throws JSONException {
        String string;
        if (obj instanceof com.thinkup.basead.webtemplet.oo) {
            try {
                WTWebView wTWebView = ((com.thinkup.basead.webtemplet.oo) obj).o;
                if (wTWebView == null) {
                    com.thinkup.basead.webtemplet.o.o(obj, "WTWebView empty");
                    return;
                }
                wTWebView.jsCallInitSuccess();
                try {
                    Context contextOn = o0n.m().on();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(m.n.o, 2);
                    jSONObject.put(m.n.m, 1);
                    int iMn = no.mn(contextOn) + o0o.m(contextOn);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("screen_width", no.mm(contextOn));
                    jSONObject2.put("screen_height", iMn);
                    int i = this.n.mm;
                    if (i == 1 || i == 3 || i == 4) {
                        jSONObject2.put("top_padding", o0o.m(contextOn));
                    } else {
                        jSONObject2.put("top_padding", 0);
                    }
                    jSONObject.put(m.n.o0, jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, no.mm(contextOn));
                    jSONObject3.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, iMn);
                    HashMap<String, Object> map = this.n.oon;
                    if (map != null) {
                        Object obj2 = map.get(TUAdConst.KEY.AD_WIDTH);
                        if (obj2 != null) {
                            jSONObject3.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_WIDTH, obj2);
                        }
                        Object obj3 = this.n.oon.get(TUAdConst.KEY.AD_HEIGHT);
                        if (obj3 != null) {
                            jSONObject3.put(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_HEIGHT, obj3);
                        }
                        Object obj4 = this.n.oon.get("orientation");
                        if (obj4 != null) {
                            jSONObject3.put(TUAdConst.KEY.AD_ORIENTATION, obj4);
                        }
                    }
                    jSONObject.put(m.n.oo, jSONObject3);
                    JSONObject jSONObject4 = new JSONObject();
                    if (!TextUtils.isEmpty(this.n.oom)) {
                        try {
                            jSONObject4 = new JSONObject(this.n.oom);
                        } catch (Throwable unused) {
                        }
                    }
                    jSONObject.put(m.n.om, jSONObject4);
                    jSONObject.put("format", this.n.mm);
                    jSONObject.put(m.n.mo, wTWebView.isPreload() ? "1" : "2");
                    jSONObject.put(m.n.mm, Locale.getDefault().getLanguage());
                    string = jSONObject.toString();
                } catch (Throwable unused2) {
                    string = "";
                }
                if (TextUtils.isEmpty(string)) {
                    com.thinkup.basead.webtemplet.o.o(obj, "");
                } else {
                    com.thinkup.basead.webtemplet.o.m(obj, string);
                    wTWebView.offerDataInject();
                }
            } catch (Throwable th) {
                m(obj, "initSuccess", th);
            }
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void notifyClick(Object obj, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("cl_s_type", 0);
            int iOptInt2 = jSONObject.optInt("cl_area", 0);
            o oVar = this.o0;
            if (oVar == null) {
                com.thinkup.basead.webtemplet.o.o(obj, "bridgeListener empty");
            } else {
                oVar.o(iOptInt, iOptInt2);
                com.thinkup.basead.webtemplet.o.m(obj, "");
            }
        } catch (Throwable th) {
            m(obj, "notifyClick", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void notifyClose(Object obj, String str) throws JSONException {
        try {
            int iOptInt = new JSONObject(str).optInt(m.C0541m.o, 0);
            o oVar = this.o0;
            if (oVar == null) {
                com.thinkup.basead.webtemplet.o.o(obj, "bridgeListener empty");
            } else {
                oVar.o(iOptInt);
                com.thinkup.basead.webtemplet.o.m(obj, "");
            }
        } catch (Throwable th) {
            m(obj, "notifyClose", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void notifyReward(Object obj, String str) throws JSONException {
        try {
            o oVar = this.o0;
            if (oVar != null && (oVar instanceof o0)) {
                ((o0) oVar).n();
                com.thinkup.basead.webtemplet.o.m(obj, "");
            } else if (oVar == null) {
                com.thinkup.basead.webtemplet.o.o(obj, "bridgeListener empty");
            } else {
                com.thinkup.basead.webtemplet.o.o(obj, "bridgeListener type error");
            }
        } catch (Throwable th) {
            m(obj, "notifyReward", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047 A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #2 {all -> 0x001c, blocks: (B:4:0x0006, B:6:0x000d, B:8:0x0013, B:19:0x0034, B:22:0x003c, B:24:0x0043, B:23:0x0040, B:25:0x0047), top: B:34:0x0006 }] */
    @Override // com.thinkup.basead.webtemplet.adformat.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void openInWebView(java.lang.Object r6, java.lang.String r7) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = ""
            boolean r1 = r6 instanceof com.thinkup.basead.webtemplet.oo
            if (r1 == 0) goto L52
            r1 = r6
            com.thinkup.basead.webtemplet.oo r1 = (com.thinkup.basead.webtemplet.oo) r1     // Catch: java.lang.Throwable -> L1c
            com.thinkup.basead.webtemplet.WTWebView r1 = r1.o     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1e
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1f
            com.thinkup.core.common.n.o0n r1 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r1 = r1.on()     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r7 = move-exception
            goto L4d
        L1e:
            r1 = 0
        L1f:
            r2 = 1
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L32
            java.lang.String r7 = "type"
            int r7 = r3.optInt(r7, r2)     // Catch: java.lang.Throwable -> L32
            java.lang.String r4 = "url"
            java.lang.String r3 = r3.optString(r4, r0)     // Catch: java.lang.Throwable -> L33
            goto L34
        L32:
            r7 = r2
        L33:
            r3 = r0
        L34:
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1c
            if (r4 != 0) goto L47
            if (r7 != r2) goto L40
            com.thinkup.core.common.ooo.omo.o(r1, r3)     // Catch: java.lang.Throwable -> L1c
            goto L43
        L40:
            com.thinkup.core.common.ooo.omo.o(r3)     // Catch: java.lang.Throwable -> L1c
        L43:
            com.thinkup.basead.webtemplet.o.m(r6, r0)     // Catch: java.lang.Throwable -> L1c
            goto L52
        L47:
            java.lang.String r7 = "params error"
            com.thinkup.basead.webtemplet.o.o(r6, r7)     // Catch: java.lang.Throwable -> L1c
            goto L52
        L4d:
            java.lang.String r0 = "openInWebView"
            m(r6, r0, r7)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.webtemplet.adformat.oo.openInWebView(java.lang.Object, java.lang.String):void");
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void playerViewGetProgress(final Object obj, String str) {
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.webtemplet.adformat.oo.2
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (oo.this.oo == null || oo.this.oo.n0() == null) {
                    com.thinkup.basead.webtemplet.o.o(obj, "videoComponent empty");
                    return;
                }
                long jMo = oo.this.oo.mo();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("progress", jMo);
                    com.thinkup.basead.webtemplet.o.o(obj, jSONObject);
                } catch (Throwable th) {
                    oo.m(obj, "playerViewGetProgress", th);
                }
            }
        }, 2);
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void playerViewInit(final Object obj, String str) throws JSONException {
        com.thinkup.basead.ui.component.o oVar = this.oo;
        if (oVar == null || oVar.n0() == null) {
            com.thinkup.basead.webtemplet.o.o(obj, "videoComponent empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            final int iOptInt = jSONObject.optInt("position_x", 0);
            final int iOptInt2 = jSONObject.optInt("position_y", 0);
            final int iOptInt3 = jSONObject.optInt("view_width", 0);
            final int iOptInt4 = jSONObject.optInt("view_height", 0);
            final int iOptInt5 = jSONObject.optInt("mute", 1);
            final int iOptInt6 = jSONObject.optInt("right_top_corner", 0);
            final int iOptInt7 = jSONObject.optInt("right_bottom_corner", 0);
            final int iOptInt8 = jSONObject.optInt("left_top_corner", 0);
            final int iOptInt9 = jSONObject.optInt("left_bottom_corner", 0);
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.webtemplet.adformat.oo.1
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    View viewNo = oo.this.oo.no();
                    if (viewNo == null) {
                        viewNo = oo.this.oo.n0();
                    }
                    if (viewNo == null) {
                        com.thinkup.basead.webtemplet.o.o(obj, "playerViewContainer empty");
                        return;
                    }
                    viewNo.setX(iOptInt);
                    viewNo.setY(iOptInt2);
                    ViewGroup.LayoutParams layoutParams = viewNo.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = iOptInt3;
                        layoutParams.height = iOptInt4;
                        viewNo.setLayoutParams(layoutParams);
                    }
                    oo.this.oo.o(iOptInt5 == 1, (List<Bitmap>) null, (com.thinkup.basead.mm.oo) null);
                    if (viewNo instanceof RoundCornerRelativeLayout) {
                        ((RoundCornerRelativeLayout) viewNo).setRadius(iOptInt8, iOptInt6, iOptInt7, iOptInt9);
                    }
                    viewNo.requestLayout();
                    com.thinkup.basead.webtemplet.o.m(obj, "");
                    if (oo.this.o0 != null) {
                        oo.this.o0.m();
                    }
                }
            });
        } catch (Throwable th) {
            m(obj, "playerViewInit", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void playerViewMute(Object obj, String str) throws JSONException {
        com.thinkup.basead.ui.component.o oVar = this.oo;
        if (oVar == null || oVar.n0() == null) {
            com.thinkup.basead.webtemplet.o.o(obj, "videoComponent empty");
            return;
        }
        try {
            boolean z = true;
            int iOptInt = new JSONObject(str).optInt("mute", 1);
            com.thinkup.basead.ui.component.o oVar2 = this.oo;
            if (iOptInt != 1) {
                z = false;
            }
            oVar2.n(z);
            com.thinkup.basead.webtemplet.o.m(obj, "");
        } catch (Throwable th) {
            m(obj, "playerViewMute", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void playerViewPauseOrResumePlay(Object obj, String str) throws JSONException {
        com.thinkup.basead.ui.component.o oVar = this.oo;
        if (oVar == null || oVar.n0() == null) {
            com.thinkup.basead.webtemplet.o.o(obj, "videoComponent empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("is_resume", 1);
            boolean z = jSONObject.optInt("can_resume", 1) == 1;
            if (iOptInt == 1) {
                this.oo.o(z);
            } else {
                this.oo.m(z);
            }
            com.thinkup.basead.webtemplet.o.m(obj, "");
        } catch (Throwable th) {
            m(obj, "playerViewPauseOrResumePlay", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void playerViewRelayout(Object obj, String str) throws JSONException {
        final Object obj2;
        com.thinkup.basead.ui.component.o oVar = this.oo;
        if (oVar == null || oVar.n0() == null) {
            com.thinkup.basead.webtemplet.o.o(obj, "videoComponent empty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            final int iOptInt = jSONObject.optInt("position_x", 0);
            final int iOptInt2 = jSONObject.optInt("position_y", 0);
            final int iOptInt3 = jSONObject.optInt("view_width", 0);
            final int iOptInt4 = jSONObject.optInt("view_height", 0);
            final int iOptInt5 = jSONObject.optInt("right_top_corner", 0);
            final int iOptInt6 = jSONObject.optInt("right_bottom_corner", 0);
            final int iOptInt7 = jSONObject.optInt("left_top_corner", 0);
            final int iOptInt8 = jSONObject.optInt("left_bottom_corner", 0);
            obj2 = obj;
            try {
                o0n.m().m(new Runnable() { // from class: com.thinkup.basead.webtemplet.adformat.oo.3
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        View viewNo = oo.this.oo.no();
                        if (viewNo == null) {
                            oo.this.oo.n0();
                        }
                        if (viewNo == null) {
                            com.thinkup.basead.webtemplet.o.o(obj2, "videoComponent empty");
                            return;
                        }
                        viewNo.setX(iOptInt);
                        viewNo.setY(iOptInt2);
                        ViewGroup.LayoutParams layoutParams = viewNo.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = iOptInt3;
                            layoutParams.height = iOptInt4;
                            viewNo.setLayoutParams(layoutParams);
                        }
                        if (viewNo instanceof RoundCornerRelativeLayout) {
                            ((RoundCornerRelativeLayout) viewNo).setRadius(iOptInt7, iOptInt5, iOptInt6, iOptInt8);
                        }
                        viewNo.requestLayout();
                        com.thinkup.basead.webtemplet.o.m(obj2, "");
                    }
                });
            } catch (Throwable th) {
                th = th;
                m(obj2, "playerViewRelayout", th);
            }
        } catch (Throwable th2) {
            th = th2;
            obj2 = obj;
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void playerViewRemove(Object obj, String str) throws JSONException {
        com.thinkup.basead.ui.component.o oVar = this.oo;
        if (oVar == null || oVar.n0() == null) {
            com.thinkup.basead.webtemplet.o.o(obj, "videoComponent empty");
            return;
        }
        try {
            this.oo.m();
            com.thinkup.basead.webtemplet.o.m(obj, "");
        } catch (Throwable th) {
            m(obj, "playerViewRemove", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void renderSuccess(Object obj, String str) throws JSONException {
        if (obj instanceof com.thinkup.basead.webtemplet.oo) {
            try {
                WTWebView wTWebView = ((com.thinkup.basead.webtemplet.oo) obj).o;
                if (wTWebView == null) {
                    com.thinkup.basead.webtemplet.o.o(obj, "WTWebView empty");
                } else {
                    wTWebView.renderSuccess();
                    com.thinkup.basead.webtemplet.o.m(obj, "");
                }
            } catch (Throwable th) {
                m(obj, "renderSuccess", th);
            }
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void sendEventDA(Object obj, String str) throws JSONException {
        if (obj instanceof com.thinkup.basead.webtemplet.oo) {
            try {
                WTWebView wTWebView = ((com.thinkup.basead.webtemplet.oo) obj).o;
                if (wTWebView == null) {
                    com.thinkup.basead.webtemplet.o.o(obj, "WTWebView empty");
                } else {
                    wTWebView.sendEventDA(str);
                    com.thinkup.basead.webtemplet.o.m(obj, "");
                }
            } catch (Throwable th) {
                m(obj, "sendEventDA", th);
            }
        }
    }

    @Override // com.thinkup.basead.webtemplet.adformat.m
    public void showFeedbackDialog(Object obj, String str) throws JSONException {
        o oVar = this.o0;
        if (oVar == null) {
            com.thinkup.basead.webtemplet.o.o(obj, "bridgeListener empty");
        } else {
            oVar.o();
            com.thinkup.basead.webtemplet.o.m(obj, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(Object obj, String str, Throwable th) throws JSONException {
        if (obj == null || th == null) {
            return;
        }
        com.thinkup.basead.webtemplet.o.o(obj, "call method " + str + " fail with exception:" + th.getMessage());
    }

    public final void o(ooo oooVar, oom oomVar) {
        this.m = oooVar;
        this.n = oomVar;
    }

    public final void o(o oVar) {
        this.o0 = oVar;
    }

    public final o o() {
        return this.o0;
    }

    public final void o(com.thinkup.basead.ui.component.o oVar) {
        this.oo = oVar;
    }
}
