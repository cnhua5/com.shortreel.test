package com.thinkup.basead.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.thinkup.basead.m.n.o0;
import com.thinkup.basead.mixad.n.o.o;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.on.m;
import com.thinkup.basead.on.mm;
import com.thinkup.basead.on.mo;
import com.thinkup.basead.ui.h5template.WTWebViewBaseScreenTUView;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.basead.o;
import com.thinkup.core.common.m;
import com.thinkup.core.common.mn.oo.o.o;
import com.thinkup.core.common.mn.oo.o.oo;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o.nn;
import com.thinkup.core.common.on.nm0;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;

/* loaded from: classes7.dex */
public class BaseATActivity extends Activity {
    public static final String o = "BaseATActivity";
    boolean m;
    mo mm;
    nm0 n;
    long n0;
    long nm;
    private BaseScreenTUView nn;
    long no;
    private oom o00;
    private String o0m;
    private m.AbstractC0500m o0n;
    private ooo o0o;
    private boolean om0;
    private boolean omm;
    private boolean omn;
    private boolean omo;
    private String oo0;
    private int oom;
    private boolean oon;
    private int ooo;
    long o0 = 0;
    long oo = 0;
    float om = 0.0f;
    boolean on = false;
    boolean m0 = false;
    m.o mo = new m.o() { // from class: com.thinkup.basead.ui.BaseATActivity.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.m.o
        public final void o(Object obj) {
            if (!(obj instanceof nm0) || BaseATActivity.this.o0o == null) {
                return;
            }
            nm0 nm0Var = (nm0) obj;
            if (nm0Var.o().m0n().equals(BaseATActivity.this.o0o.m0n())) {
                BaseATActivity baseATActivity = BaseATActivity.this;
                if (baseATActivity.m) {
                    nm0Var.o(baseATActivity);
                } else {
                    baseATActivity.n = nm0Var;
                }
            }
        }
    };
    boolean mn = false;

    /* renamed from: com.thinkup.basead.ui.BaseATActivity$1 */
    public class AnonymousClass1 implements m.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.core.common.m.o
        public final void o(Object obj) {
            if (!(obj instanceof nm0) || BaseATActivity.this.o0o == null) {
                return;
            }
            nm0 nm0Var = (nm0) obj;
            if (nm0Var.o().m0n().equals(BaseATActivity.this.o0o.m0n())) {
                BaseATActivity baseATActivity = BaseATActivity.this;
                if (baseATActivity.m) {
                    nm0Var.o(baseATActivity);
                } else {
                    baseATActivity.n = nm0Var;
                }
            }
        }
    }

    private void o0() {
        try {
            if (!this.mn) {
                ooo oooVar = this.o0o;
                if (oooVar == null || oooVar.o0m() == null || this.o0o.o0m().mo00() != 1) {
                    return;
                }
            } else if (!TUSDKGlobalSetting.isHideNavAndStatusBar) {
                return;
            }
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.systemUiVisibility = 2050;
            window.setAttributes(attributes);
            window.addFlags(1024);
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        BaseScreenTUView baseScreenTUView = this.nn;
        if (baseScreenTUView != null) {
            baseScreenTUView.onActivityResult(i, i2, intent);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (o0n.m().on() == null) {
            o0n.m().o(getApplicationContext());
        }
        o(bundle);
        o0();
        try {
            o.InterfaceC0530o interfaceC0530oM = com.thinkup.basead.mixad.o.o().m(this.o0m);
            if (interfaceC0530oM != null) {
                interfaceC0530oM.o(this);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.n = null;
        this.mm = null;
        com.thinkup.core.common.m.o().m("1", this.mo);
        BaseScreenTUView baseScreenTUView = this.nn;
        if (baseScreenTUView != null) {
            baseScreenTUView.removeAllViews();
            this.nn.oom();
            this.nn = null;
        }
        ooo oooVar = this.o0o;
        if (oooVar != null && oooVar.mom() && !this.o0o.n()) {
            nn.o().m();
        }
        if (this.o00 != null) {
            com.thinkup.core.common.oo0.o.o().o(this.o00.o0 + this.o00.n);
        }
        if (!TextUtils.isEmpty(this.o0m)) {
            com.thinkup.basead.on.m.o().m(this.o0m);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (4 == i) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        long j = this.nm + 1;
        this.nm = j;
        if (j <= 5) {
            StringBuilder sb = new StringBuilder("3-");
            mo moVar = this.mm;
            sb.append(moVar != null ? moVar.mo() : "0");
            o(sb.toString(), SystemClock.elapsedRealtime() - this.n0);
        }
        this.m = false;
        BaseScreenTUView baseScreenTUView = this.nn;
        if (baseScreenTUView != null) {
            baseScreenTUView.oo0();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                super.onResume();
            } catch (Throwable unused) {
                n();
            }
        } else {
            super.onResume();
        }
        o0();
        this.n0 = SystemClock.elapsedRealtime();
        long j = this.no + 1;
        this.no = j;
        if (j <= 5) {
            StringBuilder sb = new StringBuilder("2-");
            mo moVar = this.mm;
            sb.append(moVar != null ? moVar.mo() : "0");
            o(sb.toString(), 0L);
        }
        this.m = true;
        BaseScreenTUView baseScreenTUView = this.nn;
        if (baseScreenTUView != null) {
            baseScreenTUView.o0o();
        }
        nm0 nm0Var = this.n;
        if (nm0Var != null) {
            nm0Var.o(this);
            this.n = null;
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        BaseScreenTUView baseScreenTUView = this.nn;
        if (baseScreenTUView != null) {
            if (baseScreenTUView.isShowEndCard()) {
                bundle.putBoolean(o.C0526o.om, true);
            }
            bundle.putBoolean(o.C0526o.on, this.nn.isVideoMute());
            bundle.putBoolean(o.C0526o.mm, this.nn.hasReward());
            bundle.putLong(o.C0526o.n0, this.nn.getShowBannerTime());
            bundle.putLong(o.C0526o.no, this.nn.getHideBannerTime());
            bundle.putFloat(o.C0526o.nm, this.nn.getCloseButtonScaleFactor());
            bundle.putBoolean(o.C0526o.m0, this.nn.getHasPerformClick());
            bundle.putBoolean(o.C0526o.nn, this.nn.isShowingEndCardAfterVideoPlay());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            o0();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setTheme(o0o.o(this, "myoffer_half_screen_fit_by_o", "style"));
        } else {
            super.setTheme(i);
        }
    }

    /* renamed from: com.thinkup.basead.ui.BaseATActivity$2 */
    public class AnonymousClass2 extends mo {
        String o = "1";

        public AnonymousClass2() {
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void m() {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.m();
            }
        }

        @Override // com.thinkup.basead.on.mo
        public final void m0() {
            if (TextUtils.equals(this.o, "1")) {
                this.o = "3";
                BaseATActivity baseATActivity = BaseATActivity.this;
                StringBuilder sb = new StringBuilder("6-");
                BaseATActivity baseATActivity2 = BaseATActivity.this;
                sb.append(baseATActivity2.no - baseATActivity2.nm <= 0 ? "2" : "1");
                baseATActivity.o(sb.toString(), 0L);
            }
        }

        @Override // com.thinkup.basead.on.mo
        public final String mo() {
            return this.o;
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void n() {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.n();
            }
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void o(mm mmVar) {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.o(mmVar);
            }
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void o0() {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.o(oo());
                BaseATActivity.this.o0n.o0();
            }
            BaseATActivity.this.n();
        }

        @Override // com.thinkup.basead.on.mo
        public final void om() {
            this.o = "1";
            BaseATActivity.this.o("4", 0L);
        }

        @Override // com.thinkup.basead.on.mo
        public final void on() {
            if (TextUtils.equals(this.o, "1")) {
                this.o = "2";
            }
            BaseATActivity baseATActivity = BaseATActivity.this;
            StringBuilder sb = new StringBuilder("5-");
            BaseATActivity baseATActivity2 = BaseATActivity.this;
            sb.append(baseATActivity2.no - baseATActivity2.nm <= 0 ? "2" : "1");
            baseATActivity.o(sb.toString(), 0L);
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void m(mm mmVar) {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.m(mmVar);
            }
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void o(om omVar) {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.o(omVar);
            }
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void o() {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.o();
            }
        }

        @Override // com.thinkup.basead.on.m.AbstractC0500m
        public final void o(boolean z) {
            if (BaseATActivity.this.o0n != null) {
                BaseATActivity.this.o0n.o(z);
            }
        }
    }

    private void m() {
        o.InterfaceC0530o interfaceC0530oM = com.thinkup.basead.mixad.o.o().m(this.o0m);
        if (interfaceC0530oM != null) {
            interfaceC0530oM.o(this);
        }
    }

    private void n(Bundle bundle) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        this.mm = anonymousClass2;
        this.nn.setListener(anonymousClass2);
        if (bundle != null) {
            this.oon = bundle.getBoolean(o.C0526o.om);
            this.om0 = bundle.getBoolean(o.C0526o.on);
            this.omo = bundle.getBoolean(o.C0526o.mm);
            this.o0 = bundle.getLong(o.C0526o.n0);
            this.oo = bundle.getLong(o.C0526o.no);
            this.om = bundle.getFloat(o.C0526o.nm);
            this.on = bundle.getBoolean(o.C0526o.m0, false);
            this.m0 = bundle.getBoolean(o.C0526o.nn, false);
        }
        this.nn.setIsShowEndCard(this.oon);
        this.nn.setHasReward(this.omo);
        if (bundle != null) {
            this.nn.setVideoMute(this.om0);
            this.nn.setShowBannerTime(this.o0);
            this.nn.setHideBannerTime(this.oo);
            this.nn.setCloseButtonScaleFactor(this.om);
            this.nn.setHasPerformClick(this.on);
            this.nn.setShowingEndCardAfterVideoPlay(this.m0);
        }
        try {
            this.nn.init();
        } catch (Throwable th) {
            th.printStackTrace();
            try {
                m.AbstractC0500m abstractC0500m = this.o0n;
                if (abstractC0500m != null) {
                    abstractC0500m.o(on.o(on.mn, o0o.o(th.getStackTrace())));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            n();
        }
    }

    public static void o(Activity activity, com.thinkup.core.basead.m.o oVar) {
        Intent intent = new Intent();
        Context contextOn = o0n.m().on();
        if (activity == null || activity.isFinishing()) {
            Log.i("thinkup_BaseATActivity", "Activity is null");
        } else {
            contextOn = activity;
        }
        boolean zO = o(oVar.o, oVar.m0);
        if (oVar.oo == 2) {
            if (!zO && !oVar.mm) {
                intent.setClass(contextOn, TULandscapeActivity.class);
            } else {
                intent.setClass(contextOn, TULandscapeTranslucentActivity.class);
            }
        } else if (!zO && !oVar.mm) {
            intent.setClass(contextOn, TUPortraitActivity.class);
        } else {
            intent.setClass(contextOn, TUPortraitTranslucentActivity.class);
        }
        intent.putExtra(o.C0526o.o0, oVar.o0);
        com.thinkup.basead.ui.oo.o.o().o(oVar.o0, oVar);
        if (!(contextOn instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            contextOn.startActivity(intent);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            activity.overridePendingTransition(0, 0);
        } catch (Throwable th) {
            m.AbstractC0500m abstractC0500mO = com.thinkup.basead.on.m.o().o(oVar.o0);
            if (abstractC0500mO != null) {
                abstractC0500mO.o(on.o(on.m, th.getMessage()));
            }
        }
    }

    private void m(Bundle bundle) {
        if (bundle != null) {
            this.oon = bundle.getBoolean(o.C0526o.om);
            this.om0 = bundle.getBoolean(o.C0526o.on);
            this.omo = bundle.getBoolean(o.C0526o.mm);
            this.o0 = bundle.getLong(o.C0526o.n0);
            this.oo = bundle.getLong(o.C0526o.no);
            this.om = bundle.getFloat(o.C0526o.nm);
            this.on = bundle.getBoolean(o.C0526o.m0, false);
            this.m0 = bundle.getBoolean(o.C0526o.nn, false);
        }
    }

    private void o() {
        Intent intent = getIntent();
        try {
            if (intent != null) {
                this.o0m = intent.getStringExtra(o.C0526o.o0);
                com.thinkup.core.basead.m.o oVarO = com.thinkup.basead.ui.oo.o.o().o(this.o0m);
                if (oVarO != null) {
                    this.oo0 = oVarO.m;
                    this.ooo = oVarO.o;
                    this.o0o = oVarO.n;
                    this.o00 = oVarO.m0;
                }
                this.omm = o(this.ooo, this.o00);
                return;
            }
            Log.e(com.thinkup.core.common.n.mo.o0n, o + " Intent is null.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void n() {
        try {
            finish();
            overridePendingTransition(0, 0);
        } catch (Throwable unused) {
        }
    }

    private static boolean o(int i, oom oomVar) {
        oon oonVar;
        if (oomVar == null || (oonVar = oomVar.nn) == null || i != 3) {
            return false;
        }
        return TextUtils.equals("2", oonVar.mmo());
    }

    private BaseScreenTUView o(com.thinkup.basead.mixad.n.o.o oVar, BaseAd baseAd) {
        int i = this.ooo;
        if (i != 1) {
            if (i == 3) {
                if (baseAd != null) {
                    boolean z = this.omm;
                    if (oVar != null) {
                        Object objO = new com.thinkup.basead.mixad.n.m(new o.C0490o().o(oVar).o(this).o(z).o(this.oo0).o(this.oom).o()).o();
                        if (objO instanceof BaseScreenTUView) {
                            this.omn = objO instanceof oo;
                            return (BaseScreenTUView) objO;
                        }
                    }
                    return null;
                }
                if (this.o0o.o00n() == 3) {
                    if (o0.m(this.o0o)) {
                        return new WTWebViewBaseScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
                    }
                    if (this.o0o.o0m().m0om() != 1) {
                        m.AbstractC0500m abstractC0500m = this.o0n;
                        if (abstractC0500m != null) {
                            abstractC0500m.o(on.o(on.oo0, on.nm0));
                        }
                        n();
                        return null;
                    }
                }
                if (this.omm) {
                    if (this.o00.nn.o0om() == 1 && this.oom == 1) {
                        return new LetterHalfScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
                    }
                    return new HalfScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
                }
                if (this.o00.nn.o0om() == 1 && this.oom == 1) {
                    return new LetterFullScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
                }
                return new FullScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
            }
        } else if (this.o0o.o00n() == 3) {
            if (o0.m(this.o0o)) {
                return new WTWebViewBaseScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
            }
            if (this.o0o.o0m().m0om() != 1) {
                m.AbstractC0500m abstractC0500m2 = this.o0n;
                if (abstractC0500m2 != null) {
                    abstractC0500m2.o(on.o(on.oo0, on.nm0));
                }
                n();
                return null;
            }
        }
        return new FullScreenTUView(this, this.o00, this.o0o, this.oo0, this.ooo, this.oom);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.ui.BaseATActivity.o(android.os.Bundle):void");
    }

    public void o(String str, long j) {
        String string;
        String string2;
        ooo oooVar = this.o0o;
        if (oooVar == null || oooVar.m() == 10) {
            return;
        }
        try {
            oom oomVar = this.o00;
            String str2 = oomVar != null ? oomVar.n : "";
            if (oomVar == null) {
                string = "";
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(this.o00.mm);
                string = sb.toString();
            }
            if (this.o00 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.o00.om);
                string2 = sb2.toString();
            } else {
                string2 = "";
            }
            ooo oooVar2 = this.o0o;
            int iM = oooVar2 != null ? oooVar2.m() : -1;
            ooo oooVar3 = this.o0o;
            String strOom = oooVar3 != null ? oooVar3.oom() : "";
            ooo oooVar4 = this.o0o;
            com.thinkup.core.common.oo0.oo.o(str, oomVar, str2, string, string2, iM, 0, strOom, oooVar4 instanceof o00 ? ((o00) oooVar4).oo0m() : "", com.thinkup.basead.m.oo.o(this.o0o, this.o00), j);
        } catch (Throwable unused) {
        }
    }

    private BaseScreenTUView o(com.thinkup.basead.mixad.n.o.o oVar, boolean z) {
        if (oVar == null) {
            return null;
        }
        Object objO = new com.thinkup.basead.mixad.n.m(new o.C0490o().o(oVar).o(this).o(z).o(this.oo0).o(this.oom).o()).o();
        if (!(objO instanceof BaseScreenTUView)) {
            return null;
        }
        this.omn = objO instanceof oo;
        return (BaseScreenTUView) objO;
    }
}
