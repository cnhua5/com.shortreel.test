package com.thinkup.expressad.atsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.thinkup.expressad.atsignalcommon.mraid.MraidUriUtil;
import com.thinkup.expressad.atsignalcommon.n.n;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class mn implements Handler.Callback, o0 {
    protected String m;
    protected Pattern o;
    protected Context o0;
    protected WindVaneWebView oo;
    protected final int n = 1;
    protected Handler om = new Handler(Looper.getMainLooper(), this);

    public mn(Context context) {
        this.o0 = context;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        m mVar = (m) message.obj;
        if (mVar == null) {
            return false;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (message.what != 1) {
            return false;
        }
        Object obj = mVar.m;
        n.om omVar = mVar.n;
        if (omVar != null && obj != null) {
            omVar.o(obj, mVar, TextUtils.isEmpty(mVar.om) ? JsonUtils.EMPTY_JSON : mVar.om);
        }
        return true;
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final m m(String str) throws JSONException, SecurityException {
        if (str == null) {
            return null;
        }
        m mraidMethodContext = MraidUriUtil.getMraidMethodContext(this.oo, str);
        if (mraidMethodContext != null) {
            mraidMethodContext.o = this.oo;
            return mraidMethodContext;
        }
        Matcher matcher = this.o.matcher(str);
        if (matcher.matches()) {
            m mVar = new m();
            int iGroupCount = matcher.groupCount();
            if (iGroupCount >= 5) {
                mVar.om = matcher.group(5);
            }
            if (iGroupCount >= 3) {
                mVar.o0 = matcher.group(1);
                mVar.on = matcher.group(2);
                String strGroup = matcher.group(3);
                mVar.oo = strGroup;
                HashMap<String, String> map = com.thinkup.core.express.o.n.n;
                if (map != null && map.containsKey(strGroup)) {
                    mVar.oo = com.thinkup.core.express.o.n.n.get(mVar.oo);
                }
                mVar.o = this.oo;
                return mVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(java.lang.String r7) throws org.json.JSONException, java.lang.SecurityException {
        /*
            r6 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L8
            goto Lc2
        L8:
            r0 = 0
            r1 = 1
            if (r7 == 0) goto L68
            com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView r2 = r6.oo
            com.thinkup.expressad.atsignalcommon.windvane.m r2 = com.thinkup.expressad.atsignalcommon.mraid.MraidUriUtil.getMraidMethodContext(r2, r7)
            if (r2 == 0) goto L19
            com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView r7 = r6.oo
            r2.o = r7
            goto L69
        L19:
            java.util.regex.Pattern r2 = r6.o
            java.util.regex.Matcher r7 = r2.matcher(r7)
            boolean r2 = r7.matches()
            if (r2 == 0) goto L68
            com.thinkup.expressad.atsignalcommon.windvane.m r2 = new com.thinkup.expressad.atsignalcommon.windvane.m
            r2.<init>()
            int r3 = r7.groupCount()
            r4 = 5
            if (r3 < r4) goto L37
            java.lang.String r4 = r7.group(r4)
            r2.om = r4
        L37:
            r4 = 3
            if (r3 < r4) goto L68
            java.lang.String r3 = r7.group(r1)
            r2.o0 = r3
            r3 = 2
            java.lang.String r3 = r7.group(r3)
            r2.on = r3
            java.lang.String r7 = r7.group(r4)
            r2.oo = r7
            java.util.HashMap<java.lang.String, java.lang.String> r3 = com.thinkup.core.express.o.n.n
            if (r3 == 0) goto L63
            boolean r7 = r3.containsKey(r7)
            if (r7 == 0) goto L63
            java.util.HashMap<java.lang.String, java.lang.String> r7 = com.thinkup.core.express.o.n.n
            java.lang.String r3 = r2.oo
            java.lang.Object r7 = r7.get(r3)
            java.lang.String r7 = (java.lang.String) r7
            r2.oo = r7
        L63:
            com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView r7 = r6.oo
            r2.o = r7
            goto L69
        L68:
            r2 = r0
        L69:
            if (r2 != 0) goto L6c
            goto Lc2
        L6c:
            com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView r7 = r2.o
            if (r7 != 0) goto L71
            goto L77
        L71:
            java.lang.String r0 = r2.o0
            java.lang.Object r0 = r7.getJsObject(r0)
        L77:
            if (r0 != 0) goto L7a
            goto Lc2
        L7a:
            android.content.Context r7 = r6.o0     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            java.lang.ClassLoader r7 = r7.getClassLoader()     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            java.lang.Class r3 = r0.getClass()     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            com.thinkup.expressad.atsignalcommon.n.n$n r7 = com.thinkup.expressad.atsignalcommon.n.n.o(r7, r3)     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            java.lang.String r3 = r2.oo     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Class[] r4 = new java.lang.Class[]{r4, r5}     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            com.thinkup.expressad.atsignalcommon.n.n$om r7 = r7.o(r3, r4)     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            r7.o()     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            boolean r3 = r0 instanceof com.thinkup.expressad.atsignalcommon.windvane.mm     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            if (r3 == 0) goto Lc2
            r2.n = r7     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            r2.m = r0     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            android.os.Message r7 = android.os.Message.obtain()     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            r7.what = r1     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            r7.obj = r2     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            android.os.Handler r0 = r6.om     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            r0.sendMessage(r7)     // Catch: java.lang.Exception -> Lb3 com.thinkup.expressad.atsignalcommon.n.n.m.o -> Lb5
            return
        Lb3:
            r7 = move-exception
            goto Lb7
        Lb5:
            r7 = move-exception
            goto Lbb
        Lb7:
            r7.printStackTrace()
            return
        Lbb:
            boolean r0 = com.thinkup.expressad.m.o
            if (r0 == 0) goto Lc2
            r7.printStackTrace()
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.atsignalcommon.windvane.mn.n(java.lang.String):void");
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final WebView o() {
        return this.oo;
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final void o0(String str) {
        this.m = str;
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final void o(WindVaneWebView windVaneWebView) {
        this.oo = windVaneWebView;
    }

    private void o(m mVar) {
        WindVaneWebView windVaneWebView = mVar.o;
        Object jsObject = windVaneWebView == null ? null : windVaneWebView.getJsObject(mVar.o0);
        if (jsObject == null) {
            return;
        }
        try {
            n.om omVarO = com.thinkup.expressad.atsignalcommon.n.n.o(this.o0.getClassLoader(), jsObject.getClass().getName()).o(mVar.oo, Object.class, String.class);
            omVarO.o();
            if (jsObject instanceof mm) {
                mVar.n = omVarO;
                mVar.m = jsObject;
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = mVar;
                this.om.sendMessage(messageObtain);
            }
        } catch (n.m.o e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void m(m mVar) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = mVar;
        this.om.sendMessage(messageObtain);
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final String m() {
        return this.m;
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final void o(Pattern pattern) {
        this.o = pattern;
    }

    @Override // com.thinkup.expressad.atsignalcommon.windvane.o0
    public final boolean o(String str) {
        if (!com.thinkup.core.express.o0.o0.o(str)) {
            return false;
        }
        this.o = com.thinkup.core.express.o0.o0.m(str);
        this.m = str;
        return true;
    }
}
