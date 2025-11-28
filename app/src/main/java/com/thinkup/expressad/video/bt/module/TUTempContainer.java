package com.thinkup.expressad.video.bt.module;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.express.m.n;
import com.thinkup.expressad.atsignalcommon.windvane.BaseAbsFeedBackForH5;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.foundation.m0.mn;
import com.thinkup.expressad.foundation.m0.mo;
import com.thinkup.expressad.foundation.m0.on;
import com.thinkup.expressad.foundation.m0.oom;
import com.thinkup.expressad.foundation.o0.oo0;
import com.thinkup.expressad.video.bt.module.m.m0;
import com.thinkup.expressad.video.module.TUContainerView;
import com.thinkup.expressad.video.module.TUVideoView;
import com.thinkup.expressad.video.module.o.o.nm;
import com.thinkup.expressad.video.module.o.o.no;
import com.thinkup.expressad.video.signal.container.AbstractJSContainer;
import com.thinkup.expressad.video.signal.o.mm;
import com.thinkup.expressad.video.signal.o.n;
import com.thinkup.expressad.videocommon.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TUTempContainer extends AbstractJSContainer {
    protected static final int m = 0;
    private static final long n0n = 5000;
    private static final int nm0 = -3;
    private static final int nmm = -4;
    private static final int nmo = -3;
    private static final int nnm = 250;
    private static final long no0 = 2000;
    private static final int nom = -1;
    private static final int non = -2;
    private static final long noo = 100;
    private static final String omn = "TUTempContainer";
    protected Runnable m0;
    private com.thinkup.expressad.video.bt.module.o.m m00;
    private int m0m;
    private String m0n;
    private com.thinkup.expressad.video.dynview.om.o m0o;
    public TUVideoView mbridgeVideoView;
    com.thinkup.expressad.reward.player.n mm;
    private int mm0;
    private int mmm;
    private int mmn;
    private int mmo;
    private int mn0;
    private String mnm;
    private List<com.thinkup.expressad.foundation.o0.o0> mnn;
    private String mno;
    protected Runnable mo;
    private com.thinkup.expressad.video.signal.factory.m mo0;
    private int mom;
    private boolean mon;
    private int moo;
    protected boolean n;
    private int n00;
    private LayoutInflater n0m;
    private com.thinkup.expressad.video.o.o n0o;
    private int nmn;
    private int nn0;
    private View nnn;
    private int nno;
    protected boolean o;
    protected o o0;
    private boolean o000;
    private boolean o00m;
    private boolean o00n;
    private boolean o00o;
    private boolean o0m0;
    private com.thinkup.core.express.m.n o0mm;
    private Runnable o0mn;
    private boolean o0mo;
    private boolean o0o0;
    private boolean o0om;
    private boolean o0on;
    private boolean o0oo;
    protected TUContainerView om;
    protected Handler on;
    private View on0;
    private com.thinkup.expressad.videocommon.m.o onm;
    private m0 onn;
    private com.thinkup.expressad.foundation.o0.o0 ono;
    protected WindVaneWebView oo;

    /* renamed from: com.thinkup.expressad.video.bt.module.TUTempContainer$5, reason: invalid class name */
    public class AnonymousClass5 implements com.thinkup.expressad.foundation.om.o {
        public AnonymousClass5() {
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void m() {
            String string;
            TUTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = TUTempContainer.omn;
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) TUTempContainer.this.oo, BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void n() {
            String string;
            TUTempContainer.this.onResume();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 2);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = TUTempContainer.omn;
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) TUTempContainer.this.oo, BaseAbsFeedBackForH5.m, strEncodeToString);
        }

        @Override // com.thinkup.expressad.foundation.om.o
        public final void o() {
            String string;
            TUTempContainer.this.onPause();
            try {
                JSONObject jSONObject = new JSONObject();
                if (o0n.m().on() != null) {
                    jSONObject.put("status", 1);
                }
                string = jSONObject.toString();
            } catch (Throwable th) {
                String unused = TUTempContainer.omn;
                th.getMessage();
                string = "";
            }
            String strEncodeToString = Base64.encodeToString(string.getBytes(), 2);
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) TUTempContainer.this.oo, BaseAbsFeedBackForH5.m, strEncodeToString);
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.module.TUTempContainer$6, reason: invalid class name */
    public class AnonymousClass6 implements n.m {
        public AnonymousClass6() {
        }

        @Override // com.thinkup.core.express.m.n.m
        public final void o(double d) {
            TUContainerView tUContainerView;
            String unused = TUTempContainer.omn;
            try {
                if (!TUTempContainer.this.ono.m0n() || (tUContainerView = TUTempContainer.this.om) == null || tUContainerView.getH5EndCardView() == null) {
                    return;
                }
                TUTempContainer.this.om.getH5EndCardView().volumeChange(d);
            } catch (Exception e) {
                String unused2 = TUTempContainer.omn;
                e.getMessage();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.module.TUTempContainer$7, reason: invalid class name */
    public class AnonymousClass7 implements Runnable {
        public AnonymousClass7() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUTempContainer.this.nnn.setBackgroundColor(0);
            TUTempContainer.this.nnn.setVisibility(0);
            TUTempContainer.this.nnn.bringToFront();
        }
    }

    /* renamed from: com.thinkup.expressad.video.bt.module.TUTempContainer$8, reason: invalid class name */
    public class AnonymousClass8 implements Runnable {
        public AnonymousClass8() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TUTempContainer.this.nnn.setVisibility(8);
        }
    }

    public final class n extends com.thinkup.expressad.video.module.o.o.om {
        private Activity n0m;
        private com.thinkup.expressad.foundation.o0.o0 n0n;

        public n(Activity activity, com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.n0m = activity;
            this.n0n = o0Var;
        }

        @Override // com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
        public final void o(int i, Object obj) {
            Context context = TUTempContainer.this.getContext();
            if (context != null && context != context.getApplicationContext()) {
                TUTempContainer.this.getJSCommon().o(context);
            }
            if (this.n0m != null) {
                TUTempContainer.this.getJSCommon().o(this.n0m);
            }
            TUTempContainer.no(TUTempContainer.this);
            if (i == 108) {
                TUTempContainer.this.getJSCommon().o(new n.m(TUTempContainer.this.getJSCommon(), new oo(TUTempContainer.this, (byte) 0)));
                TUTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
            } else if (i == 113) {
                TUTempContainer.this.onn.o(this.n0n);
                com.thinkup.expressad.reward.player.n nVar = TUTempContainer.this.mm;
            } else if (i == 117) {
                TUVideoView tUVideoView = TUTempContainer.this.mbridgeVideoView;
                if (tUVideoView != null) {
                    tUVideoView.setVisible(4);
                }
                TUTempContainer.no(TUTempContainer.this);
                TUTempContainer.this.onn.n();
                com.thinkup.expressad.reward.player.n nVar2 = TUTempContainer.this.mm;
            } else if (i == 126 || i == 128) {
                TUTempContainer.this.onn.o(this.n0n);
                com.thinkup.expressad.reward.player.n nVar3 = TUTempContainer.this.mm;
            } else if (i != 131) {
                switch (i) {
                    case 103:
                    case 104:
                        TUTempContainer.mn(TUTempContainer.this);
                        break;
                    case 105:
                        TUTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                        break;
                    case 106:
                        if (TUTempContainer.this.m00 != null) {
                            TUTempContainer.this.m00.o(TUTempContainer.this.m0n, this.n0n);
                        } else {
                            TUTempContainer.this.onn.o(this.n0n);
                        }
                        if (this.n0m != null && this.n0n != null) {
                            o0n.m().o(new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.n.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    TUTempContainer.mn(TUTempContainer.this);
                                }
                            }, 50L);
                            break;
                        }
                        break;
                }
            } else {
                TUTempContainer.this.onn.o(this.n0n);
            }
            super.o(i, obj);
        }
    }

    public interface o {

        /* renamed from: com.thinkup.expressad.video.bt.module.TUTempContainer$o$o, reason: collision with other inner class name */
        public static class C0590o implements o {
            private static final String m = "ActivityErrorListener";
            private boolean o = false;

            @Override // com.thinkup.expressad.video.bt.module.TUTempContainer.o
            public final void m() {
                this.o = true;
            }

            @Override // com.thinkup.expressad.video.bt.module.TUTempContainer.o
            public void o(String str) {
                this.o = true;
            }

            @Override // com.thinkup.expressad.video.bt.module.TUTempContainer.o
            public final boolean o() {
                return this.o;
            }
        }

        void m();

        void o(String str);

        boolean o();
    }

    public final class o0 extends com.thinkup.expressad.video.module.o.o.om {
        private o0() {
        }

        @Override // com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
        public final void o(int i, Object obj) {
            super.o(i, obj);
            try {
                String string = obj instanceof JSONObject ? obj.toString() : (String) obj;
                if (((AbstractJSContainer) TUTempContainer.this).oo0 && !TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    int iOptInt = jSONObject.optInt("type");
                    int iOptInt2 = jSONObject.optInt("complete");
                    if (iOptInt == 2) {
                        TUTempContainer.this.moo = com.thinkup.expressad.foundation.on.o.mnm0;
                    } else if (iOptInt != 3) {
                        TUTempContainer.this.moo = com.thinkup.expressad.foundation.on.o.mnom;
                    } else {
                        TUTempContainer.this.moo = com.thinkup.expressad.foundation.on.o.mnon;
                    }
                    TUTempContainer.this.mom = iOptInt2;
                }
            } catch (Exception unused) {
            }
            if (i == 120) {
                TUTempContainer.this.onn.n();
                com.thinkup.expressad.reward.player.n nVar = TUTempContainer.this.mm;
                return;
            }
            if (i == 126) {
                TUTempContainer.this.onn.o(TUTempContainer.this.ono);
                com.thinkup.expressad.reward.player.n nVar2 = TUTempContainer.this.mm;
                return;
            }
            if (i == 127) {
                TUTempContainer.m0(TUTempContainer.this);
                TUTempContainer.this.onn.o();
                TUTempContainer.this.onn.n();
                TUTempContainer.this.getJSContainerModule().showEndcard(100);
                return;
            }
            switch (i) {
                case 100:
                    TUTempContainer.o0o(TUTempContainer.this);
                    TUTempContainer tUTempContainer = TUTempContainer.this;
                    tUTempContainer.on.postDelayed(tUTempContainer.o0mn, 250L);
                    TUTempContainer.this.onn.o();
                    break;
                case 101:
                case 102:
                    TUTempContainer.this.getJSCommon().mm();
                    break;
                case 103:
                    TUTempContainer.m0(TUTempContainer.this);
                    if (!TUTempContainer.this.ono.m0n()) {
                        TUTempContainer.this.getJSCommon().mm();
                        break;
                    } else {
                        TUTempContainer.mn(TUTempContainer.this);
                        break;
                    }
                case 104:
                    TUTempContainer.mn(TUTempContainer.this);
                    break;
                case 105:
                    TUTempContainer.this.getJSCommon().click(1, obj != null ? obj.toString() : "");
                    break;
            }
        }

        public /* synthetic */ o0(TUTempContainer tUTempContainer, byte b) {
            this();
        }
    }

    public final class om extends com.thinkup.expressad.video.module.o.o.om {
        private om() {
        }

        @Override // com.thinkup.expressad.video.module.o.o.om, com.thinkup.expressad.video.module.o.o
        public final void o(int i, Object obj) {
            super.o(i, obj);
            if (((AbstractJSContainer) TUTempContainer.this).oo0) {
                try {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (!TextUtils.isEmpty(str)) {
                            JSONObject jSONObject = new JSONObject(str);
                            TUTempContainer.this.moo = jSONObject.getInt("Alert_window_status");
                            TUTempContainer.this.mom = jSONObject.getInt("complete_info");
                        }
                    }
                } catch (Exception e) {
                    e.getMessage();
                }
            }
            if (i != 2) {
                if (i == 121) {
                    TUTempContainer.m0(TUTempContainer.this);
                    TUTempContainer.this.onn.m();
                    TUTempContainer.this.o0om = false;
                    return;
                }
                if (i == 16) {
                    TUTempContainer.mn(TUTempContainer.this);
                    return;
                }
                if (i == 17) {
                    TUTempContainer.m0(TUTempContainer.this);
                    TUContainerView tUContainerView = TUTempContainer.this.om;
                    if (tUContainerView != null) {
                        tUContainerView.setRewardStatus(true);
                        return;
                    }
                    return;
                }
                switch (i) {
                    case 10:
                        TUTempContainer.this.o0om = true;
                        if (TUTempContainer.this.ono != null) {
                            if (!TUTempContainer.this.ono.mm()) {
                                TUTempContainer.this.onn.o();
                                break;
                            } else if (!((AbstractJSContainer) TUTempContainer.this).omo) {
                                TUTempContainer.this.onn.o();
                                break;
                            } else if (TUTempContainer.this.ono.n0()) {
                                TUTempContainer.this.onn.o();
                                break;
                            }
                        }
                        break;
                }
                return;
            }
            if (i == 12 && !TUTempContainer.this.o0om) {
                if (((AbstractJSContainer) TUTempContainer.this).nn.mnn() == 0) {
                    TUTempContainer.this.onn.o("play error");
                    TUTempContainer.this.o0om = false;
                    TUTempContainer.mn(TUTempContainer.this);
                    return;
                } else if (TUTempContainer.this.ono == null || !TUTempContainer.this.ono.mm() || !((AbstractJSContainer) TUTempContainer.this).omo || TUTempContainer.this.ono.n0()) {
                    TUTempContainer.this.onn.o();
                }
            }
            TUTempContainer.this.getJSVideoModule().videoOperate(3);
            TUTempContainer.this.o0om = false;
        }

        public /* synthetic */ om(TUTempContainer tUTempContainer, byte b) {
            this();
        }
    }

    public class oo extends n.o {
        private oo() {
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.out.mn.n
        public final void m(com.thinkup.expressad.out.oo ooVar, String str) {
            super.m(ooVar, str);
            TUTempContainer.ooo(TUTempContainer.this);
            TUTempContainer.oo0(TUTempContainer.this);
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o() {
            super.o();
            TUTempContainer.this.receiveSuccess();
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o0() {
            super.o0();
            TUTempContainer tUTempContainer = TUTempContainer.this;
            Handler handler = tUTempContainer.on;
            if (handler != null) {
                handler.removeCallbacks(tUTempContainer.m0);
            }
        }

        public /* synthetic */ oo(TUTempContainer tUTempContainer, byte b) {
            this();
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.out.mn.n
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
            super.o(o0Var, str);
            TUTempContainer.o0n(TUTempContainer.this);
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.out.mn.n
        public final void o(com.thinkup.expressad.out.oo ooVar, String str) {
            super.o(ooVar, str);
            TUTempContainer.oo0(TUTempContainer.this);
            TUTempContainer.ooo(TUTempContainer.this);
            if (ooVar == null || !(ooVar instanceof com.thinkup.expressad.foundation.o0.o0)) {
                return;
            }
            try {
                com.thinkup.expressad.foundation.o0.o0 o0Var = (com.thinkup.expressad.foundation.o0.o0) ooVar;
                String strOptString = new JSONObject(TUTempContainer.this.getJSVideoModule().getCurrentProgress()).optString("progress", "");
                if (o0Var.mn0() == 3 && o0Var.onm() == 2 && strOptString.equals("1.0") && ((AbstractJSContainer) TUTempContainer.this).n0 != null) {
                    if (!((AbstractJSContainer) TUTempContainer.this).omo) {
                        ((AbstractJSContainer) TUTempContainer.this).n0.finish();
                    } else {
                        TUTempContainer.mn(TUTempContainer.this);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) {
            super.o(o0Var, z);
            TUTempContainer.this.onn.o(o0Var);
        }

        @Override // com.thinkup.expressad.video.signal.o.n.o, com.thinkup.expressad.video.signal.n.o
        public final void o(int i, String str) {
            super.o(i, str);
            TUTempContainer.this.defaultLoad(i, str);
        }
    }

    public TUTempContainer(Context context) {
        super(context);
        this.m0m = 1;
        this.m0n = "";
        this.moo = com.thinkup.expressad.foundation.on.o.mnom;
        this.mon = false;
        this.mno = "";
        this.mnn = new ArrayList();
        this.n00 = 0;
        this.o = false;
        this.n = false;
        this.o0 = new o.C0590o();
        this.on = new Handler();
        this.nmn = 0;
        this.nn0 = 0;
        this.nno = 0;
        this.m0 = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (TUTempContainer.this.getActivityProxy().m0() != 0) {
                    TUTempContainer.this.nmn = -3;
                } else {
                    Log.d(TUTempContainer.omn, "run: WebView load timeout");
                    TUTempContainer.this.defaultLoad(-1, "WebView load timeout");
                }
            }
        };
        this.mo = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.2
            @Override // java.lang.Runnable
            public final void run() {
                if (TUTempContainer.this.getActivityProxy().m0() == 0) {
                    TUTempContainer.this.defaultLoad(-3, "JS bridge connect timeout");
                } else {
                    TUTempContainer.this.nmn = -4;
                }
            }
        };
        this.o000 = false;
        this.o00o = false;
        this.o00m = false;
        this.o0o0 = false;
        this.o0oo = false;
        this.o0om = false;
        this.o0on = false;
        this.o0m0 = false;
        this.o0mo = false;
        this.o0mn = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (TUTempContainer.this.nnn != null) {
                    TUTempContainer.this.nnn.setVisibility(8);
                }
            }
        };
        init(context);
    }

    public static /* synthetic */ boolean m0(TUTempContainer tUTempContainer) {
        tUTempContainer.o00o = true;
        return true;
    }

    private void mn() {
        int i = this.nmn;
        Runnable runnable = i == -3 ? this.m0 : i == -4 ? this.mo : null;
        if (runnable != null) {
            runnable.run();
            this.nmn = 0;
        }
    }

    private static void nm() {
    }

    public static /* synthetic */ boolean no(TUTempContainer tUTempContainer) {
        tUTempContainer.o0on = true;
        return true;
    }

    private static void o00() {
    }

    private void o0n() {
        if (this.o00o) {
            com.thinkup.expressad.video.module.m.o.o(this.ono, this.o0o, this.no, this.o00, this.mnm);
        }
    }

    public static /* synthetic */ boolean o0o(TUTempContainer tUTempContainer) {
        tUTempContainer.o0m0 = true;
        return true;
    }

    private void omo() {
        com.thinkup.expressad.oo.o.n nVarO;
        if (this.ono == null) {
            return;
        }
        try {
            nVarO = com.thinkup.expressad.oo.o.o.o().o(this.ono);
        } catch (Exception e) {
            if (com.thinkup.expressad.m.o) {
                e.printStackTrace();
            }
            nVarO = null;
        }
        if (nVarO != null) {
            try {
                if (nVarO.o()) {
                    nVarO.o(false);
                    nVarO.o(new m(this.ono));
                }
            } catch (Exception e2) {
                nVarO.m();
                if (com.thinkup.expressad.m.o) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public static /* synthetic */ boolean oo0(TUTempContainer tUTempContainer) {
        tUTempContainer.o0oo = true;
        return true;
    }

    private static int ooo() {
        try {
            com.thinkup.expressad.videocommon.oo.o oVarM = com.thinkup.expressad.videocommon.oo.n.o().m();
            if (oVarM == null) {
                com.thinkup.expressad.videocommon.oo.n.o();
                com.thinkup.expressad.videocommon.oo.n.n();
            }
            if (oVarM != null) {
                return (int) oVarM.on();
            }
            return 5;
        } catch (Throwable th) {
            th.printStackTrace();
            return 5;
        }
    }

    public boolean canBackPress() {
        TUContainerView tUContainerView = this.om;
        return tUContainerView == null || tUContainerView.canBackPress();
    }

    public void defaultLoad(int i, String str) {
        int i2;
        superDefaultLoad(i, str);
        if (!isLoadSuccess()) {
            o(i, str);
            Activity activity = this.n0;
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        byte b = 0;
        if (this.ono.moo() == 2) {
            this.om.setCampaign(this.ono);
            this.om.addOrderViewData(this.mnn);
            this.om.setUnitID(this.no);
            this.om.setCloseDelayTime(om0());
            this.om.setPlayCloseBtnTm(this.nn.mm());
            this.om.setNotifyListener(new com.thinkup.expressad.video.module.o.o.m0(this.ono, this.onm, this.o0o, n(), this.no, new o0(this, b), this.nn.mon(), this.omo));
            this.om.preLoadData(this.mo0);
            this.om.showPlayableView();
            return;
        }
        o(i, str);
        this.nnn.setVisibility(8);
        loadModuleDatas();
        int iOm = this.nn.om();
        int iOo = oo();
        int i3 = iOo != 0 ? iOo : iOm;
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
        if (o0Var != null && o0Var.mm()) {
            this.mbridgeVideoView.setContainerViewOnNotifyListener(new n(this.n0, this.ono));
        }
        com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
        int iOo2 = (o0Var2 == null || o0Var2.on() <= -2) ? this.nn.oo() : this.ono.on();
        com.thinkup.expressad.foundation.o0.o0 o0Var3 = this.ono;
        if (o0Var3 != null && o0Var3.mn() == 5 && (i2 = this.m0m) > 1) {
            iOo2 = o(iOo2, i2);
            this.ono.n(iOo2);
        }
        int i4 = iOo2;
        this.mbridgeVideoView.setVideoSkipTime(i4);
        TUVideoView tUVideoView = this.mbridgeVideoView;
        tUVideoView.setNotifyListener(new no(tUVideoView, this.om, this.ono, this.o0o, this.onm, n(), this.no, i3, i4, new om(this, b), this.nn.mon(), this.omo, this.nn.mnn()));
        this.mbridgeVideoView.defaultShow();
        TUContainerView tUContainerView = this.om;
        tUContainerView.setNotifyListener(new com.thinkup.expressad.video.module.o.o.m(this.mbridgeVideoView, tUContainerView, this.ono, this.o0o, this.onm, n(), this.no, new n(this.n0, this.ono), this.nn.mon(), this.omo));
        this.om.defaultShow();
    }

    public int findID(String str) {
        return mn.o(getContext(), str, "id");
    }

    public int findLayout(String str) {
        return mn.o(getContext(), str, "layout");
    }

    public TUContainerView findTUContainerView() {
        return (TUContainerView) findViewById(findID("thinkup_video_templete_container"));
    }

    public TUVideoView findTUVideoView() {
        return (TUVideoView) findViewById(findID("thinkup_video_templete_videoview"));
    }

    public WindVaneWebView findWindVaneWebView() {
        try {
            if (!this.omo) {
                o.C0600o c0600oO = this.oo0 ? com.thinkup.expressad.videocommon.o.o(287, this.ono) : com.thinkup.expressad.videocommon.o.o(94, this.ono);
                if (c0600oO == null || !c0600oO.n()) {
                    return null;
                }
                if (this.oo0) {
                    com.thinkup.expressad.videocommon.o.m(287, this.ono);
                } else {
                    com.thinkup.expressad.videocommon.o.m(94, this.ono);
                }
                WindVaneWebView windVaneWebViewO = c0600oO.o();
                if (this.o0o0) {
                    windVaneWebViewO.setWebViewTransparent();
                }
                return windVaneWebViewO;
            }
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
            if (o0Var == null || o0Var.mm0() == null) {
                return null;
            }
            o.C0600o c0600oO2 = com.thinkup.expressad.videocommon.o.o(this.no + "_" + this.ono.on00() + "_" + this.ono.noo() + "_" + this.ono.mm0().oo());
            if (c0600oO2 != null) {
                return c0600oO2.o();
            }
            return null;
        } catch (Exception e) {
            if (!com.thinkup.expressad.m.o) {
                return null;
            }
            e.printStackTrace();
            return null;
        }
    }

    public com.thinkup.expressad.foundation.o0.o0 getCampaign() {
        return this.ono;
    }

    public String getInstanceId() {
        return this.m0n;
    }

    public int getLayoutID() {
        return findLayout(this.o0o0 ? "thinkup_reward_activity_video_templete_transparent" : "thinkup_reward_activity_video_templete");
    }

    public void init(Context context) {
        this.n0m = LayoutInflater.from(context);
    }

    public boolean initViews() {
        View viewFindViewById = findViewById(findID("thinkup_video_templete_progressbar"));
        this.nnn = viewFindViewById;
        return viewFindViewById != null;
    }

    public boolean isLoadSuccess() {
        return this.n;
    }

    public void loadModuleDatas() {
        int i;
        int i2;
        mm mmVarM = m(this.ono);
        byte b = 0;
        int iM = mmVarM != null ? mmVarM.m() : 0;
        if (iM != 0) {
            this.o0n = iM;
        }
        int iOm = this.nn.om();
        int iOo = oo();
        int i3 = iOo != 0 ? iOo : iOm;
        this.mbridgeVideoView.setSoundState(this.o0n);
        this.mbridgeVideoView.setCampaign(this.ono);
        this.mbridgeVideoView.setPlayURL(this.onm.o0m());
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
        int iOo2 = (o0Var == null || o0Var.on() <= -2) ? this.nn.oo() : this.ono.on();
        com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
        if (o0Var2 != null && o0Var2.mn() == 5 && (i2 = this.m0m) > 1) {
            iOo2 = o(iOo2, i2);
            this.ono.n(iOo2);
        }
        int i4 = iOo2;
        this.mbridgeVideoView.setVideoSkipTime(i4);
        this.mbridgeVideoView.setCloseAlert(this.nn.mn());
        this.mbridgeVideoView.setBufferTimeout(ooo());
        this.mbridgeVideoView.setNotifyListener(new nm(this.mo0, this.ono, this.o0o, this.onm, n(), this.no, i3, i4, new om(this, b), this.nn.mon(), this.omo, this.nn.mnn()));
        this.mbridgeVideoView.setShowingTransparent(this.o0o0);
        if (this.oo0 && ((i = this.oom) == com.thinkup.expressad.foundation.on.o.mn0m || i == com.thinkup.expressad.foundation.on.o.mn0n)) {
            this.mbridgeVideoView.setIVRewardEnable(i, this.oon, this.om0);
            this.mbridgeVideoView.setDialogRole(getJSCommon() != null ? getJSCommon().nm() : 1);
        }
        this.om.setCampaign(this.ono);
        this.om.addOrderViewData(this.mnn);
        this.om.setUnitID(this.no);
        this.om.setCloseDelayTime(om0());
        this.om.setPlayCloseBtnTm(this.nn.mm());
        this.om.setVideoInteractiveType(this.nn.m0());
        this.om.setEndscreenType(this.nn.o0m());
        this.om.setVideoSkipTime(i4);
        this.om.setShowingTransparent(this.o0o0);
        this.om.setJSFactory(this.mo0);
        if (this.ono.moo() == 2) {
            this.om.setNotifyListener(new com.thinkup.expressad.video.module.o.o.m0(this.ono, this.onm, this.o0o, n(), this.no, new o0(this, b), this.nn.mon(), this.omo));
            this.om.preLoadData(this.mo0);
            this.om.showPlayableView();
        } else {
            this.om.setNotifyListener(new com.thinkup.expressad.video.module.o.o.n(this.mo0, this.ono, this.o0o, this.onm, n(), this.no, new n(this.n0, this.ono), this.nn.mon(), this.omo));
            this.om.preLoadData(this.mo0);
            this.mbridgeVideoView.preLoadData(this.mo0);
        }
        if (this.o0o0) {
            this.om.setTUClickMiniCardViewTransparent();
        }
    }

    public void notifyEvent(String str) {
        WindVaneWebView windVaneWebView = this.oo;
        if (windVaneWebView != null) {
            String str2 = this.m0n;
            com.thinkup.expressad.atsignalcommon.windvane.m0.o();
            com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, str, Base64.encodeToString(str2.getBytes(), 2));
        }
    }

    public void onBackPressed() {
        Activity activity;
        TUContainerView tUContainerView;
        TUContainerView tUContainerView2;
        TUVideoView tUVideoView;
        TUVideoView tUVideoView2;
        if (this.o0o0 && (tUVideoView2 = this.mbridgeVideoView) != null) {
            tUVideoView2.notifyVideoClose();
            return;
        }
        if (this.o0om && (tUVideoView = this.mbridgeVideoView) != null) {
            if (!tUVideoView.isMiniCardShowing()) {
                this.mbridgeVideoView.onBackPress();
                return;
            }
            TUContainerView tUContainerView3 = this.om;
            if (tUContainerView3 != null) {
                tUContainerView3.onMiniEndcardBackPress();
                return;
            }
            return;
        }
        if (this.o0m0 && (tUContainerView2 = this.om) != null) {
            tUContainerView2.onPlayableBackPress();
            return;
        }
        if (this.o0on && (tUContainerView = this.om) != null) {
            tUContainerView.onEndcardBackPress();
        }
        if (getJSCommon().on()) {
            if (getJSContainerModule() == null || !getJSContainerModule().miniCardShowing()) {
                getActivityProxy().on();
                return;
            }
            return;
        }
        if (!canBackPress() || (activity = this.n0) == null || this.omo || this.o0mo) {
            return;
        }
        this.o0mo = true;
        activity.onBackPressed();
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate() {
        ViewGroup viewGroup;
        List<com.thinkup.expressad.foundation.o0.o0> list;
        com.thinkup.expressad.oo.o.n nVarO;
        if (this.nn == null) {
            this.nn = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.no, this.oo0);
        }
        byte b = 0;
        try {
            if (this.ono != null) {
                try {
                    nVarO = com.thinkup.expressad.oo.o.o.o().o(this.ono);
                } catch (Exception e) {
                    if (com.thinkup.expressad.m.o) {
                        e.printStackTrace();
                    }
                    nVarO = null;
                }
                if (nVarO != null) {
                    try {
                        if (nVarO.o()) {
                            nVarO.o(false);
                            nVarO.o(new m(this.ono));
                        }
                    } catch (Exception e2) {
                        nVarO.m();
                        if (com.thinkup.expressad.m.o) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        } catch (Exception e3) {
            if (com.thinkup.expressad.m.o) {
                e3.printStackTrace();
            }
        }
        this.o0mo = false;
        try {
            if (this.omo) {
                com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
                if (o0Var == null || !o0Var.mm()) {
                    this.onn = new com.thinkup.expressad.video.bt.module.m.o0(this.m00, this.m0n);
                } else {
                    this.onn = new com.thinkup.expressad.video.bt.module.m.oo(getContext(), this.oo0, this.nn, this.ono, this.onn, n(), this.no);
                }
            } else {
                this.onn = new com.thinkup.expressad.video.bt.module.m.oo(getContext(), this.oo0, this.nn, this.ono, this.onn, n(), this.no);
            }
            registerErrorListener(new com.thinkup.expressad.video.bt.module.m.om(this.onn));
            o(this.nn, this.ono);
            setShowingTransparent();
            int layoutID = getLayoutID();
            if (layoutID <= 0) {
                o("layoutID not found");
                return;
            }
            View viewInflate = this.n0m.inflate(layoutID, (ViewGroup) null);
            this.on0 = viewInflate;
            addView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
            if (this.o) {
                setMatchParent();
            }
            this.oo = findWindVaneWebView();
            TUVideoView tUVideoViewFindTUVideoView = findTUVideoView();
            this.mbridgeVideoView = tUVideoViewFindTUVideoView;
            tUVideoViewFindTUVideoView.setVideoLayout(this.ono);
            this.mbridgeVideoView.setIsIV(this.oo0);
            this.mbridgeVideoView.setUnitId(this.no);
            this.mbridgeVideoView.setCamPlayOrderCallback(this.m0o, this.mnn, this.m0m, this.n00);
            this.mbridgeVideoView.setTempEventListener(this.mm);
            this.mbridgeVideoView.setSoundListener(this.n0o);
            if (this.omo) {
                this.mbridgeVideoView.setNotchPadding(this.mmo, this.mmm, this.mmn, this.mn0);
            }
            TUContainerView tUContainerViewFindTUContainerView = findTUContainerView();
            this.om = tUContainerViewFindTUContainerView;
            if (this.omo) {
                tUContainerViewFindTUContainerView.setNotchPadding(this.mm0, this.mmo, this.mmm, this.mmn, this.mn0);
            }
            if (this.mbridgeVideoView == null || this.om == null || !initViews()) {
                this.o0.o(com.thinkup.expressad.foundation.oo.o.m);
                Activity activity = this.n0;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            this.n = true;
            WindVaneWebView windVaneWebView = this.oo;
            this.mo0 = new com.thinkup.expressad.video.signal.factory.m(this.n0, windVaneWebView, this.mbridgeVideoView, this.om, this.ono, new oo(this, b));
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
            if (o0Var2 != null && o0Var2.mn() == 5 && (list = this.mnn) != null) {
                this.mo0.o(list);
            }
            registerJsFactory(this.mo0);
            com.thinkup.expressad.foundation.om.m.o().o(this.no + "_1", new AnonymousClass5());
            if (windVaneWebView == null) {
                defaultLoad(0, "preload template webview is null or load error");
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) this.on0.findViewById(mn.o(getContext(), "thinkup_video_templete_webview_parent", "id"));
            windVaneWebView.setApiManagerJSFactory(this.mo0);
            if (windVaneWebView.getParent() != null) {
                defaultLoad(0, "preload template webview is null or load error");
                return;
            }
            if (windVaneWebView.getObject() instanceof mm) {
                this.mo0.o((mm) windVaneWebView.getObject());
                getJSCommon().o(this.o0n);
                getJSCommon().o(this.no);
                getJSCommon().o(this.nn);
                getJSCommon().o(new oo(this, b));
                com.thinkup.expressad.foundation.o0.o0 o0Var3 = this.ono;
                if (o0Var3 != null && (o0Var3.m0n() || this.ono.o0nn())) {
                    com.thinkup.core.express.m.n nVar = new com.thinkup.core.express.m.n(getContext());
                    this.o0mm = nVar;
                    nVar.n();
                    this.o0mm.o();
                    this.o0mm.o(new AnonymousClass6());
                }
                getJSContainerModule().readyStatus(((mm) windVaneWebView.getObject()).o0m());
                mm();
                ((mm) windVaneWebView.getObject()).o0n.o();
                if (this.omo) {
                    getJSCommon().om(this.nn0);
                    getJSCommon().oo(this.nno);
                }
            }
            if (getJSCommon().om() == 1 && (viewGroup = (ViewGroup) this.on0.findViewById(mn.o(getContext(), "thinkup_video_templete_webview_parent", "id"))) != null) {
                ((ViewGroup) this.on0).removeView(viewGroup);
                ((ViewGroup) this.on0).addView(viewGroup, 1);
            }
            viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
        } catch (Throwable th) {
            o("onCreate error".concat(String.valueOf(th)));
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onDestroy() {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        int i;
        if (this.mon) {
            return;
        }
        boolean z = true;
        this.mon = true;
        super.onDestroy();
        try {
            TUVideoView tUVideoView = this.mbridgeVideoView;
            if (tUVideoView != null) {
                tUVideoView.releasePlayer();
            }
            WindVaneWebView windVaneWebView = this.oo;
            if (windVaneWebView != null) {
                ViewGroup viewGroup = (ViewGroup) windVaneWebView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                this.oo.clearWebView();
                this.oo.release();
            }
            if (this.m00 != null) {
                this.m00 = null;
            }
            this.on.removeCallbacks(this.m0);
            this.on.removeCallbacks(this.mo);
            getJSCommon().mn();
            if (this.oo0) {
                com.thinkup.expressad.om.m.o();
                com.thinkup.expressad.om.m.n(this.no);
            }
            if (!this.o000) {
                try {
                    this.o000 = true;
                    com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
                    if (o0Var2 != null && o0Var2.moo() == 2) {
                        this.o00o = true;
                    }
                    m0 m0Var = this.onn;
                    if (m0Var != null) {
                        if (this.oo0 && ((i = this.oom) == com.thinkup.expressad.foundation.on.o.mn0m || i == com.thinkup.expressad.foundation.on.o.mn0n)) {
                            if (this.mom != 1) {
                                z = false;
                            }
                            m0Var.o(z, this.moo);
                        }
                        if (!this.o00o) {
                            this.o0o.o(0);
                        }
                        this.onn.o(this.o00o, this.o0o);
                    }
                    this.on.removeCallbacks(this.o0mn);
                    if (((!this.oo0 && !this.omo) || ((o0Var = this.ono) != null && o0Var.mm())) && this.o00o) {
                        com.thinkup.expressad.video.module.m.o.o(this.ono, this.o0o, this.no, this.o00, this.mnm);
                    }
                    if (!this.omo) {
                        if (this.oo0) {
                            com.thinkup.expressad.videocommon.o.m(287, this.ono);
                        } else {
                            com.thinkup.expressad.videocommon.o.m(94, this.ono);
                        }
                    }
                    TUContainerView tUContainerView = this.om;
                    if (tUContainerView != null) {
                        tUContainerView.release();
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
            com.thinkup.core.express.m.n nVar = this.o0mm;
            if (nVar != null) {
                nVar.o0();
            }
            if (!this.omo) {
                if (isLoadSuccess()) {
                    this.on.postDelayed(new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((AbstractJSContainer) TUTempContainer.this).n0 != null) {
                                ((AbstractJSContainer) TUTempContainer.this).n0.finish();
                            }
                        }
                    }, 100L);
                } else {
                    Activity activity = this.n0;
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }
            com.thinkup.expressad.video.bt.o.n.o();
            com.thinkup.expressad.video.bt.o.n.om(this.m0n);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onPause() {
        super.onPause();
        this.o00m = true;
        try {
            getJSVideoModule().videoOperate(2);
            TUContainerView tUContainerView = this.om;
            if (tUContainerView != null) {
                tUContainerView.setOnPause();
            }
            TUVideoView tUVideoView = this.mbridgeVideoView;
            if (tUVideoView != null) {
                tUVideoView.onActivityPause();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onResume() {
        Activity activity;
        super.onResume();
        int i = this.nmn;
        Runnable runnable = i == -3 ? this.m0 : i == -4 ? this.mo : null;
        if (runnable != null) {
            runnable.run();
            this.nmn = 0;
        }
        try {
            if (this.mbridgeVideoView != null && !mo() && !this.mbridgeVideoView.isMiniCardShowing() && !com.thinkup.expressad.foundation.om.m.n) {
                this.mbridgeVideoView.setCover(false);
            }
            TUContainerView tUContainerView = this.om;
            if (tUContainerView != null) {
                tUContainerView.setOnResume();
            }
            TUVideoView tUVideoView = this.mbridgeVideoView;
            if (tUVideoView != null) {
                tUVideoView.onActivityResume();
            }
            if (this.o00m && !mo() && !com.thinkup.expressad.foundation.om.m.n) {
                getJSVideoModule().videoOperate(1);
            }
            Activity activity2 = this.n0;
            if (activity2 != null) {
                oom.o(activity2.getWindow().getDecorView());
            }
            if (this.o0o0 && this.o0oo && (activity = this.n0) != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public void onStop() {
        super.onStop();
        TUVideoView tUVideoView = this.mbridgeVideoView;
        if (tUVideoView != null) {
            tUVideoView.setCover(true);
            this.mbridgeVideoView.onActivityStop();
        }
    }

    public void preload() {
    }

    public void receiveSuccess() {
        this.on.removeCallbacks(this.mo);
        this.on.postDelayed(this.o0mn, 250L);
    }

    public void registerErrorListener(o oVar) {
        this.o0 = oVar;
    }

    public void setCamPlayOrderCallback(com.thinkup.expressad.video.dynview.om.o oVar, int i) {
        this.m0o = oVar;
        this.m0m = i;
    }

    public void setCampOrderViewData(List<com.thinkup.expressad.foundation.o0.o0> list, int i) {
        if (list != null) {
            this.mnn = list;
        }
        this.n00 = i;
    }

    public void setCampaign(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.ono = o0Var;
        if (o0Var != null) {
            if (TextUtils.isEmpty(o0Var.mom()) && !TextUtils.isEmpty(this.no)) {
                o0Var.n0(this.no);
            }
            com.thinkup.expressad.foundation.om.m.o().o(o0Var.mom() + "_1", o0Var);
        }
    }

    public void setCampaignDownLoadTask(com.thinkup.expressad.videocommon.m.o oVar) {
        this.onm = oVar;
    }

    public void setCampaignExpired(boolean z) {
        try {
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
            if (o0Var != null) {
                if (!z) {
                    o0Var.on(0);
                    if (this.ono.on0()) {
                        this.ono.nn(0);
                        return;
                    }
                    com.thinkup.expressad.videocommon.oo.o0 o0Var2 = this.nn;
                    if (o0Var2 != null) {
                        this.ono.nn(o0Var2.o());
                        return;
                    }
                    return;
                }
                o0Var.on(1);
                if (this.ooo) {
                    this.ono.nn(0);
                    return;
                }
                com.thinkup.expressad.videocommon.oo.o0 o0Var3 = this.nn;
                if (o0Var3 != null) {
                    if (o0Var3.mon() == 1) {
                        this.ono.nn(1);
                    } else {
                        this.ono.nn(0);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public void setDeveloperExtraData(String str) {
        this.mnm = str;
    }

    public void setH5Cbp(int i) {
        this.nno = i;
    }

    public void setInstanceId(String str) {
        this.m0n = str;
    }

    public void setJSFactory(com.thinkup.expressad.video.signal.factory.m mVar) {
        this.mo0 = mVar;
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setMediaPlayerUrl(String str) {
    }

    public void setNotchPadding(int i, int i2, int i3, int i4, int i5) {
        this.mm0 = i;
        this.mmo = i2;
        this.mmm = i3;
        this.mmn = i4;
        this.mn0 = i5;
        this.mno = mo.o(i, i2, i3, i4, i5);
        if (getJSCommon() != null && !TextUtils.isEmpty(this.mno)) {
            getJSCommon().m(this.mno);
            if (this.oo != null && !TextUtils.isEmpty(this.mno)) {
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.oo, "oncutoutfetched", Base64.encodeToString(this.mno.getBytes(), 0));
            }
        }
        TUVideoView tUVideoView = this.mbridgeVideoView;
        if (tUVideoView != null) {
            tUVideoView.setNotchPadding(i2, i3, i4, i5);
        }
        TUContainerView tUContainerView = this.om;
        if (tUContainerView != null) {
            tUContainerView.setNotchPadding(i, i2, i3, i4, i5);
        }
    }

    public void setShowRewardListener(m0 m0Var) {
        this.onn = m0Var;
    }

    public void setShowingTransparent() {
        int iO;
        Activity activity;
        boolean zM0 = m0();
        this.o0o0 = zM0;
        if (zM0 || (iO = mn.o(getContext(), "thinkup_reward_theme", "style")) <= 1 || (activity = this.n0) == null) {
            return;
        }
        activity.setTheme(iO);
    }

    public void setSoundListener(com.thinkup.expressad.video.o.o oVar) {
        this.n0o = oVar;
    }

    public void setTUTempCallback(com.thinkup.expressad.video.bt.module.o.m mVar) {
        this.m00 = mVar;
    }

    public void setTempEventListener(com.thinkup.expressad.reward.player.n nVar) {
        this.mm = nVar;
    }

    public void setWebViewFront(int i) {
        this.nn0 = i;
    }

    public void superDefaultLoad(int i, String str) {
        this.on.removeCallbacks(this.m0);
        this.on.removeCallbacks(this.mo);
        this.o0.m();
        WindVaneWebView windVaneWebView = this.oo;
        if (windVaneWebView != null) {
            windVaneWebView.setVisibility(8);
        }
    }

    public static final class m extends com.thinkup.expressad.oo.o.m {
        private com.thinkup.expressad.foundation.o0.o0 o;

        public m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.o = o0Var;
        }

        @Override // com.thinkup.expressad.oo.o.m
        public final void o() {
            if (com.thinkup.expressad.m.o) {
                String unused = TUTempContainer.omn;
            }
        }

        @Override // com.thinkup.expressad.oo.o.m
        public final void o(String str) {
            if (com.thinkup.expressad.m.o) {
                String unused = TUTempContainer.omn;
            }
            try {
                com.thinkup.expressad.foundation.o0.o0 o0Var = this.o;
                if (o0Var != null) {
                    o0Var.o0o(str);
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    String unused2 = TUTempContainer.omn;
                    e.getMessage();
                }
            }
        }

        @Override // com.thinkup.expressad.oo.o.m
        public final void o(int i, String str, String str2) {
            if (com.thinkup.expressad.m.o) {
                String unused = TUTempContainer.omn;
            }
            try {
                com.thinkup.expressad.foundation.o0.o0 o0Var = this.o;
                if (o0Var != null) {
                    o0Var.o00(str2);
                }
            } catch (Exception e) {
                if (com.thinkup.expressad.m.o) {
                    String unused2 = TUTempContainer.omn;
                    e.getMessage();
                }
            }
        }
    }

    private boolean m0() {
        mm mmVarM = m(this.ono);
        if (mmVarM != null) {
            return mmVarM.o();
        }
        return false;
    }

    private void mm() throws JSONException {
        int iOm;
        int iOo;
        try {
            if (this.oo != null) {
                int i = getResources().getConfiguration().orientation;
                if (m0()) {
                    iOm = oom.on(getContext());
                    iOo = oom.m0(getContext());
                    if (on.o(getContext())) {
                        int iMo = oom.mo(getContext());
                        if (i == 2) {
                            iOm += iMo;
                        } else {
                            iOo += iMo;
                        }
                    }
                } else {
                    iOm = oom.om(getContext());
                    iOo = oom.oo(getContext());
                }
                int iN = this.ono.mm0().n();
                if (n(this.ono) == 1) {
                    iN = i;
                }
                getJSNotifyProxy().o(i, iN, iOm, iOo);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.thinkup.expressad.foundation.on.o.mmm0, oom.n(getContext()));
                try {
                    if (this.o0o != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("name", this.o0o.o());
                        jSONObject2.put("amount", this.o0o.m());
                        jSONObject2.put("id", this.o0m);
                        jSONObject.put("userId", this.o00);
                        jSONObject.put("reward", jSONObject2);
                        jSONObject.put("playVideoMute", this.o0n);
                        jSONObject.put("extra", this.mnm);
                    }
                } catch (JSONException e) {
                    e.getMessage();
                } catch (Exception e2) {
                    e2.getMessage();
                }
                getJSNotifyProxy().o(jSONObject.toString());
                com.thinkup.expressad.atsignalcommon.windvane.m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.oo, "oncutoutfetched", Base64.encodeToString(this.mno.getBytes(), 0));
                getJSCommon().m0();
                loadModuleDatas();
                this.on.postDelayed(this.m0, 2000L);
            }
        } catch (Exception e3) {
            if (com.thinkup.expressad.m.o) {
                e3.printStackTrace();
            }
        }
    }

    private boolean mo() {
        TUVideoView tUVideoView = this.mbridgeVideoView;
        if (tUVideoView != null) {
            return tUVideoView.isShowingAlertView() || this.mbridgeVideoView.isInstallDialogShowing() || this.mbridgeVideoView.isRewardPopViewShowing();
        }
        return false;
    }

    private boolean n0() {
        this.oo = findWindVaneWebView();
        TUVideoView tUVideoViewFindTUVideoView = findTUVideoView();
        this.mbridgeVideoView = tUVideoViewFindTUVideoView;
        tUVideoViewFindTUVideoView.setVideoLayout(this.ono);
        this.mbridgeVideoView.setIsIV(this.oo0);
        this.mbridgeVideoView.setUnitId(this.no);
        this.mbridgeVideoView.setCamPlayOrderCallback(this.m0o, this.mnn, this.m0m, this.n00);
        this.mbridgeVideoView.setTempEventListener(this.mm);
        this.mbridgeVideoView.setSoundListener(this.n0o);
        if (this.omo) {
            this.mbridgeVideoView.setNotchPadding(this.mmo, this.mmm, this.mmn, this.mn0);
        }
        TUContainerView tUContainerViewFindTUContainerView = findTUContainerView();
        this.om = tUContainerViewFindTUContainerView;
        if (this.omo) {
            tUContainerViewFindTUContainerView.setNotchPadding(this.mm0, this.mmo, this.mmm, this.mmn, this.mn0);
        }
        return (this.mbridgeVideoView == null || this.om == null || !initViews()) ? false : true;
    }

    private void nn() {
        int i;
        try {
            com.thinkup.expressad.video.bt.module.o.m mVar = this.m00;
            if (mVar == null) {
                Activity activity = this.n0;
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            if (this.oo0 && ((i = this.oom) == com.thinkup.expressad.foundation.on.o.mn0m || i == com.thinkup.expressad.foundation.on.o.mn0n)) {
                boolean z = true;
                if (this.mom != 1) {
                    z = false;
                }
                mVar.o(z, this.moo);
            }
            this.m00.o(this.m0n, this.o00o, this.o0o);
        } catch (Exception unused) {
            Activity activity2 = this.n0;
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    private void no() {
        if (this.nn == null) {
            this.nn = com.thinkup.expressad.videocommon.oo.n.o().o(com.thinkup.expressad.foundation.m.m.n().om(), this.no, this.oo0);
        }
    }

    private void o0() {
        if (this.o) {
            setMatchParent();
        }
    }

    private void o0m() {
        getJSCommon().o(this.o0n);
        getJSCommon().o(this.no);
        getJSCommon().o(this.nn);
        getJSCommon().o(new oo(this, (byte) 0));
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
        if (o0Var != null) {
            if (o0Var.m0n() || this.ono.o0nn()) {
                com.thinkup.core.express.m.n nVar = new com.thinkup.core.express.m.n(getContext());
                this.o0mm = nVar;
                nVar.n();
                this.o0mm.o();
                this.o0mm.o(new AnonymousClass6());
            }
        }
    }

    private void o0o() throws JSONException {
        ViewGroup viewGroup;
        List<com.thinkup.expressad.foundation.o0.o0> list;
        WindVaneWebView windVaneWebView = this.oo;
        byte b = 0;
        this.mo0 = new com.thinkup.expressad.video.signal.factory.m(this.n0, windVaneWebView, this.mbridgeVideoView, this.om, this.ono, new oo(this, b));
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
        if (o0Var != null && o0Var.mn() == 5 && (list = this.mnn) != null) {
            this.mo0.o(list);
        }
        registerJsFactory(this.mo0);
        com.thinkup.expressad.foundation.om.m.o().o(this.no + "_1", new AnonymousClass5());
        if (windVaneWebView == null) {
            defaultLoad(0, "preload template webview is null or load error");
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.on0.findViewById(mn.o(getContext(), "thinkup_video_templete_webview_parent", "id"));
        windVaneWebView.setApiManagerJSFactory(this.mo0);
        if (windVaneWebView.getParent() != null) {
            defaultLoad(0, "preload template webview is null or load error");
            return;
        }
        if (windVaneWebView.getObject() instanceof mm) {
            this.mo0.o((mm) windVaneWebView.getObject());
            getJSCommon().o(this.o0n);
            getJSCommon().o(this.no);
            getJSCommon().o(this.nn);
            getJSCommon().o(new oo(this, b));
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
            if (o0Var2 != null && (o0Var2.m0n() || this.ono.o0nn())) {
                com.thinkup.core.express.m.n nVar = new com.thinkup.core.express.m.n(getContext());
                this.o0mm = nVar;
                nVar.n();
                this.o0mm.o();
                this.o0mm.o(new AnonymousClass6());
            }
            getJSContainerModule().readyStatus(((mm) windVaneWebView.getObject()).o0m());
            mm();
            ((mm) windVaneWebView.getObject()).o0n.o();
            if (this.omo) {
                getJSCommon().om(this.nn0);
                getJSCommon().oo(this.nno);
            }
        }
        if (getJSCommon().om() == 1 && (viewGroup = (ViewGroup) this.on0.findViewById(mn.o(getContext(), "thinkup_video_templete_webview_parent", "id"))) != null) {
            ((ViewGroup) this.on0).removeView(viewGroup);
            ((ViewGroup) this.on0).addView(viewGroup, 1);
        }
        viewGroup2.addView(windVaneWebView, new ViewGroup.LayoutParams(-1, -1));
    }

    private int om() {
        if (getJSCommon() != null) {
            return getJSCommon().nm();
        }
        return 1;
    }

    private int om0() {
        com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
        if (o0Var == null) {
            return 1;
        }
        boolean zO = oom.o("clsdly", o0Var.mo0());
        int iM = oom.m(this.ono.mo0(), "clsdly");
        return (!zO || iM < 0) ? this.ono.om() > -2 ? this.ono.om() : this.nn.o00() : iM;
    }

    private int on() {
        mm mmVarM = m(this.ono);
        if (mmVarM != null) {
            return mmVarM.m();
        }
        return 0;
    }

    private int oo() {
        mm mmVarM = m(this.ono);
        if (mmVarM != null) {
            return mmVarM.n();
        }
        return 0;
    }

    private void oo0() {
        com.thinkup.expressad.foundation.o0.o0 o0Var;
        int i;
        boolean z = true;
        try {
            this.o000 = true;
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
            if (o0Var2 != null && o0Var2.moo() == 2) {
                this.o00o = true;
            }
            m0 m0Var = this.onn;
            if (m0Var != null) {
                if (this.oo0 && ((i = this.oom) == com.thinkup.expressad.foundation.on.o.mn0m || i == com.thinkup.expressad.foundation.on.o.mn0n)) {
                    if (this.mom != 1) {
                        z = false;
                    }
                    m0Var.o(z, this.moo);
                }
                if (!this.o00o) {
                    this.o0o.o(0);
                }
                this.onn.o(this.o00o, this.o0o);
            }
            this.on.removeCallbacks(this.o0mn);
            if (((!this.oo0 && !this.omo) || ((o0Var = this.ono) != null && o0Var.mm())) && this.o00o) {
                com.thinkup.expressad.video.module.m.o.o(this.ono, this.o0o, this.no, this.o00, this.mnm);
            }
            if (!this.omo) {
                if (this.oo0) {
                    com.thinkup.expressad.videocommon.o.m(287, this.ono);
                } else {
                    com.thinkup.expressad.videocommon.o.m(94, this.ono);
                }
            }
            TUContainerView tUContainerView = this.om;
            if (tUContainerView != null) {
                tUContainerView.release();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private void oom() {
        if (isLoadSuccess()) {
            this.n0.runOnUiThread(new AnonymousClass7());
        }
    }

    private void oon() {
        if (isLoadSuccess()) {
            this.n0.runOnUiThread(new AnonymousClass8());
        }
    }

    private static RelativeLayout.LayoutParams m() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    public static /* synthetic */ void o0n(TUTempContainer tUTempContainer) {
        if (tUTempContainer.isLoadSuccess()) {
            tUTempContainer.n0.runOnUiThread(tUTempContainer.new AnonymousClass7());
        }
    }

    public static /* synthetic */ void ooo(TUTempContainer tUTempContainer) {
        if (tUTempContainer.isLoadSuccess()) {
            tUTempContainer.n0.runOnUiThread(tUTempContainer.new AnonymousClass8());
        }
    }

    @Override // com.thinkup.expressad.video.signal.container.AbstractJSContainer
    public final void o(String str) {
        m0 m0Var = this.onn;
        if (m0Var != null) {
            m0Var.o(str);
        }
        super.o(str);
    }

    public static /* synthetic */ void mn(TUTempContainer tUTempContainer) {
        int i;
        try {
            com.thinkup.expressad.video.bt.module.o.m mVar = tUTempContainer.m00;
            if (mVar != null) {
                if (tUTempContainer.oo0 && ((i = tUTempContainer.oom) == com.thinkup.expressad.foundation.on.o.mn0m || i == com.thinkup.expressad.foundation.on.o.mn0n)) {
                    boolean z = true;
                    if (tUTempContainer.mom != 1) {
                        z = false;
                    }
                    mVar.o(z, tUTempContainer.moo);
                }
                tUTempContainer.m00.o(tUTempContainer.m0n, tUTempContainer.o00o, tUTempContainer.o0o);
                return;
            }
            Activity activity = tUTempContainer.n0;
            if (activity != null) {
                activity.finish();
            }
        } catch (Exception unused) {
            Activity activity2 = tUTempContainer.n0;
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    private void o(int i, String str) {
        try {
            oo0 oo0Var = new oo0();
            oo0Var.on(oo0.mo);
            oo0Var.m("code=" + i + ",desc=" + str);
            com.thinkup.expressad.foundation.o0.o0 o0Var = this.ono;
            oo0Var.o((o0Var == null || o0Var.mm0() == null) ? "" : this.ono.mm0().oo());
            oo0Var.oo(this.no);
            com.thinkup.expressad.foundation.o0.o0 o0Var2 = this.ono;
            oo0Var.om(o0Var2 != null ? o0Var2.on00() : "");
            com.thinkup.expressad.foundation.o0.o0 o0Var3 = this.ono;
            if (o0Var3 != null && !TextUtils.isEmpty(o0Var3.noo())) {
                oo0Var.n(this.ono.noo());
            }
            com.thinkup.expressad.foundation.o0.o0 o0Var4 = this.ono;
            if (o0Var4 != null && !TextUtils.isEmpty(o0Var4.non())) {
                oo0Var.o0(this.ono.non());
            }
            getContext();
            int iM = com.thinkup.expressad.foundation.m0.nm.m();
            oo0Var.m(iM);
            oo0Var.m0(com.thinkup.expressad.foundation.m0.nm.o(getContext(), iM));
            oo0.o(oo0Var);
            com.thinkup.expressad.video.module.m.o.o();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private int o(int i, int i2) {
        List<com.thinkup.expressad.foundation.o0.o0> list;
        if (i < 0 || (list = this.mnn) == null || list.size() == 0 || i2 <= 1) {
            return i;
        }
        int iOnmo = 0;
        for (int i3 = 0; i3 < i2 - 1; i3++) {
            if (this.mnn.get(i3) != null) {
                iOnmo += this.mnn.get(i3).onmo();
            }
        }
        if (i > iOnmo) {
            return i - iOnmo;
        }
        return 0;
    }

    public TUTempContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m0m = 1;
        this.m0n = "";
        this.moo = com.thinkup.expressad.foundation.on.o.mnom;
        this.mon = false;
        this.mno = "";
        this.mnn = new ArrayList();
        this.n00 = 0;
        this.o = false;
        this.n = false;
        this.o0 = new o.C0590o();
        this.on = new Handler();
        this.nmn = 0;
        this.nn0 = 0;
        this.nno = 0;
        this.m0 = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.1
            @Override // java.lang.Runnable
            public final void run() {
                if (TUTempContainer.this.getActivityProxy().m0() != 0) {
                    TUTempContainer.this.nmn = -3;
                } else {
                    Log.d(TUTempContainer.omn, "run: WebView load timeout");
                    TUTempContainer.this.defaultLoad(-1, "WebView load timeout");
                }
            }
        };
        this.mo = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.2
            @Override // java.lang.Runnable
            public final void run() {
                if (TUTempContainer.this.getActivityProxy().m0() == 0) {
                    TUTempContainer.this.defaultLoad(-3, "JS bridge connect timeout");
                } else {
                    TUTempContainer.this.nmn = -4;
                }
            }
        };
        this.o000 = false;
        this.o00o = false;
        this.o00m = false;
        this.o0o0 = false;
        this.o0oo = false;
        this.o0om = false;
        this.o0on = false;
        this.o0m0 = false;
        this.o0mo = false;
        this.o0mn = new Runnable() { // from class: com.thinkup.expressad.video.bt.module.TUTempContainer.3
            @Override // java.lang.Runnable
            public final void run() {
                if (TUTempContainer.this.nnn != null) {
                    TUTempContainer.this.nnn.setVisibility(8);
                }
            }
        };
        init(context);
    }
}
