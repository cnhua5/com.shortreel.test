package p220o0o0o0o0;

import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.google.common.base.OOo0OOo0;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.R$color;
import com.shortreel.drama.work.bxm.InterstitialAd;
import com.shortreel.drama.work.bxm.LoadAdDialog;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.n.mo;
import com.tramini.plugin.api.TraminiConfig;
import com.tramini.plugin.api.TraminiInfoListener;
import java.util.AbstractMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Pair;
import p166OoooOooo.oOooOoOooO;
import p228o0oOo0oO.AbstractC6434oOooooOooo;

/* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ */
/* loaded from: classes6.dex */
public class O0OOoO0OOo {

    /* renamed from: O0oO0űO0oO0ƙű */
    public static O0OOoO0OOo f17385O0oO0O0oO0;

    /* renamed from: O000oŠO000o͗Š */
    public LinkedList f17386O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public String f17387O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public String f17388O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public Handler f17389O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public Pair f17390O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public Pair f17391O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean f17392O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public boolean f17393O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public LoadAdDialog f17394O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş */
    public long f17395oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public LinkedList f17396oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public LinkedList f17397oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public long f17398oOooooOooo;

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$O000oŠO000o͗Š */
    public class O000oO000o extends O0ooO0oo {
        public O000oO000o(InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0) {
            super(interfaceC6406O0oO0O0oO0);
        }

        @Override // p220o0o0o0o0.O0ooO0oo, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: O000oŠO000o͗Š */
        public void mo17148oOoOoOoO(C6409O0oo0O0oo0 c6409O0oo0O0oo0, boolean z, boolean z2) {
            super.mo17148oOoOoOoO(c6409O0oo0O0oo0, z, z2);
            if (z && z2) {
                if (O0OOoO0OOo.this.f17396oOoOoOoO == null) {
                    O0OOoO0OOo.this.f17396oOoOoOoO = new LinkedList();
                }
                O0OOoO0OOo.this.f17396oOoOoOoO.addLast(c6409O0oo0O0oo0);
            }
        }

        @Override // p220o0o0o0o0.O0ooO0oo, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
            super.mo12713oOooOoOooO(tUAdInfo, str);
            O0OOoO0OOo o0OOoO0OOo = O0OOoO0OOo.this;
            o0OOoO0OOo.f17387O00ooO00oo = "Reward";
            o0OOoO0OOo.f17388O0O0oO0O0o = str;
            o0OOoO0OOo.m17126O0oOOO0oOO();
        }

        @Override // p220o0o0o0o0.O0ooO0oo, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12714oOooooOooo(int i) {
            super.mo12714oOooooOooo(i);
            O0OOoO0OOo.this.m17126O0oOOO0oOO();
            O0OOoO0OOo o0OOoO0OOo = O0OOoO0OOo.this;
            o0OOoO0OOo.f17387O00ooO00oo = "";
            o0OOoO0OOo.f17388O0O0oO0O0o = "";
            o0OOoO0OOo.f17395oOOoooOOoo = 0L;
        }
    }

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$O0O0oŦO0O0oࢼŦ */
    public class O0O0oO0O0o extends OOo0OOo0 {
        public O0O0oO0O0o(OOOoOOOo oOOoOOOo) {
            super(oOOoOOOo);
        }

        @Override // p220o0o0o0o0.OOo0OOo0, p220o0o0o0o0.OOOoOOOo
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo12620oOoOoOoO(TUAdInfo tUAdInfo, String str, String str2, long j, long j2) {
            super.mo12620oOoOoOoO(tUAdInfo, str, str2, j, j2);
            O0OOoO0OOo.this.f17387O00ooO00oo = mo.nm.oo;
        }

        @Override // p220o0o0o0o0.OOo0OOo0, p220o0o0o0o0.OOOoOOOo
        /* renamed from: oOooOęoOooOၑę */
        public void mo12621oOooOoOooO(TUAdInfo tUAdInfo, String str, String str2) {
            super.mo12621oOooOoOooO(tUAdInfo, str, str2);
            O0OOoO0OOo.this.f17387O00ooO00oo = "";
        }
    }

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$oOOooşoOOooವş */
    public class oOOoooOOoo implements InterfaceC6407O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ String f17403oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ CommonCallBack f17404oOooooOooo;

        public oOOoooOOoo(String str, CommonCallBack commonCallBack) {
            this.f17403oOooOoOooO = str;
            this.f17404oOooooOooo = commonCallBack;
        }

        @Override // p220o0o0o0o0.InterfaceC6407O0oOOO0oOO
        /* renamed from: oOOooşoOOooವş */
        public void mo17152oOooooOooo(C6409O0oo0O0oo0 c6409O0oo0O0oo0, boolean z, boolean z2) {
            BaseLog.m12271oOooooOooo("preloadRewardAd result =  " + z + " adCode = " + this.f17403oOooOoOooO);
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadRewardAd", VideoEventOneOutSync.END_TYPE_FINISH, p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", c6409O0oo0O0oo0.f17427O0oooO0ooo), new AbstractMap.SimpleEntry("result", z + ""), new AbstractMap.SimpleEntry("timeOut", z2 + "")}));
            if (!z) {
                if (O0OOoO0OOo.this.f17396oOoOoOoO != null) {
                    O0OOoO0OOo.this.f17396oOoOoOoO.remove(c6409O0oo0O0oo0);
                }
                CommonCallBack commonCallBack = this.f17404oOooooOooo;
                if (commonCallBack != null) {
                    commonCallBack.onResult(null);
                    return;
                }
                return;
            }
            if (!z2) {
                CommonCallBack commonCallBack2 = this.f17404oOooooOooo;
                if (commonCallBack2 != null) {
                    commonCallBack2.onResult(c6409O0oo0O0oo0);
                    return;
                }
                return;
            }
            if (O0OOoO0OOo.this.f17396oOoOoOoO == null) {
                O0OOoO0OOo.this.f17396oOoOoOoO = new LinkedList();
            }
            O0OOoO0OOo.this.f17396oOoOoOoO.addLast(c6409O0oo0O0oo0);
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadRewardAd", "reAdd", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(c6409O0oo0O0oo0.f17424O0oOOO0oOO))}));
        }

        @Override // p220o0o0o0o0.InterfaceC6407O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo17151oOooOoOooO(C6409O0oo0O0oo0 c6409O0oo0O0oo0) {
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadRewardAd", "onLoadTimeOut", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(c6409O0oo0O0oo0.f17424O0oOOO0oOO))}));
            if (O0OOoO0OOo.this.f17396oOoOoOoO != null) {
                O0OOoO0OOo.this.f17396oOoOoOoO.remove(c6409O0oo0O0oo0);
            }
            CommonCallBack commonCallBack = this.f17404oOooooOooo;
            if (commonCallBack != null) {
                commonCallBack.onResult(null);
            }
        }
    }

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$oOoOŞoOoO๓Ş */
    public class oOoOoOoO extends O0ooO0oo {
        public oOoOoOoO(InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0) {
            super(interfaceC6406O0oO0O0oO0);
        }

        @Override // p220o0o0o0o0.O0ooO0oo, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: O000oŠO000o͗Š */
        public void mo17148oOoOoOoO(InterstitialAd interstitialAd, boolean z, boolean z2) {
            super.mo17148oOoOoOoO(interstitialAd, z, z2);
            if (z && z2) {
                if (O0OOoO0OOo.this.f17397oOooOoOooO == null) {
                    O0OOoO0OOo.this.f17397oOooOoOooO = new LinkedList();
                }
                O0OOoO0OOo.this.f17397oOooOoOooO.addLast(interstitialAd);
            }
        }

        @Override // p220o0o0o0o0.O0ooO0oo, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
            super.mo12713oOooOoOooO(tUAdInfo, str);
            O0OOoO0OOo o0OOoO0OOo = O0OOoO0OOo.this;
            o0OOoO0OOo.f17387O00ooO00oo = "Interstitial";
            o0OOoO0OOo.f17388O0O0oO0O0o = str;
            o0OOoO0OOo.m17126O0oOOO0oOO();
        }

        @Override // p220o0o0o0o0.O0ooO0oo, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12714oOooooOooo(int i) {
            super.mo12714oOooooOooo(i);
            O0OOoO0OOo.this.m17126O0oOOO0oOO();
            O0OOoO0OOo o0OOoO0OOo = O0OOoO0OOo.this;
            o0OOoO0OOo.f17387O00ooO00oo = "";
            o0OOoO0OOo.f17388O0O0oO0O0o = "";
            o0OOoO0OOo.f17398oOooooOooo = 0L;
        }
    }

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
    public class C6401oOooOoOooO implements TraminiInfoListener {
        public C6401oOooOoOooO() {
        }

        @Override // com.tramini.plugin.api.TraminiInfoListener
        public void traminiInfoOnClick(String str) {
            BaseLog.m12271oOooooOooo("traminiInfoOnClick: " + str);
            O0OOoO0OOo o0OOoO0OOo = O0OOoO0OOo.this;
            o0OOoO0OOo.m17138OoO0OOoO0O("click", "onAdShow2", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("text", str), new AbstractMap.SimpleEntry("adType", o0OOoO0OOo.f17387O00ooO00oo), new AbstractMap.SimpleEntry("session", o0OOoO0OOo.f17388O0O0oO0O0o)}));
        }

        @Override // com.tramini.plugin.api.TraminiInfoListener
        public void traminiInfoOnShow(String str) {
            BaseLog.m12271oOooooOooo("traminiInfoOnShow: " + str);
            O0OOoO0OOo o0OOoO0OOo = O0OOoO0OOo.this;
            o0OOoO0OOo.m17138OoO0OOoO0O("show", "onAdShow2", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("text", str), new AbstractMap.SimpleEntry("adType", o0OOoO0OOo.f17387O00ooO00oo), new AbstractMap.SimpleEntry("session", o0OOoO0OOo.f17388O0O0oO0O0o)}));
        }
    }

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$oOoooĚoOoooюĚ */
    public class C6402oOooooOooo implements InterfaceC6407O0oOOO0oOO {

        /* renamed from: oOooOęoOooOၑę */
        public final /* synthetic */ String f17408oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final /* synthetic */ CommonCallBack f17409oOooooOooo;

        public C6402oOooooOooo(String str, CommonCallBack commonCallBack) {
            this.f17408oOooOoOooO = str;
            this.f17409oOooooOooo = commonCallBack;
        }

        @Override // p220o0o0o0o0.InterfaceC6407O0oOOO0oOO
        /* renamed from: oOOooşoOOooವş */
        public void mo17152oOooooOooo(InterstitialAd interstitialAd, boolean z, boolean z2) {
            BaseLog.m12271oOooooOooo("preloadInterstitialAd result =  " + z);
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadInterstitialAd", VideoEventOneOutSync.END_TYPE_FINISH, p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", this.f17408oOooOoOooO), new AbstractMap.SimpleEntry("result", z + ""), new AbstractMap.SimpleEntry("timeOut", z2 + "")}));
            if (!z) {
                if (O0OOoO0OOo.this.f17397oOooOoOooO != null) {
                    O0OOoO0OOo.this.f17397oOooOoOooO.remove(interstitialAd);
                }
                CommonCallBack commonCallBack = this.f17409oOooooOooo;
                if (commonCallBack != null) {
                    commonCallBack.onResult(null);
                    return;
                }
                return;
            }
            if (!z2) {
                CommonCallBack commonCallBack2 = this.f17409oOooooOooo;
                if (commonCallBack2 != null) {
                    commonCallBack2.onResult(interstitialAd);
                    return;
                }
                return;
            }
            if (O0OOoO0OOo.this.f17397oOooOoOooO == null) {
                O0OOoO0OOo.this.f17397oOooOoOooO = new LinkedList();
            }
            O0OOoO0OOo.this.f17397oOooOoOooO.addLast(interstitialAd);
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadInterstitialAd", "reAdd", null);
        }

        @Override // p220o0o0o0o0.InterfaceC6407O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo17151oOooOoOooO(InterstitialAd interstitialAd) {
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadInterstitialAd", "onLoadTimeOut", null);
            if (O0OOoO0OOo.this.f17397oOooOoOooO != null) {
                O0OOoO0OOo.this.f17397oOooOoOooO.remove(interstitialAd);
            }
            CommonCallBack commonCallBack = this.f17409oOooooOooo;
            if (commonCallBack != null) {
                commonCallBack.onResult(null);
            }
        }
    }

    public O0OOoO0OOo() {
        TraminiConfig.setTraminiInfoListener(new C6401oOooOoOooO());
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static O0OOoO0OOo m17119O0oOoO0oOo() {
        if (f17385O0oO0O0oO0 == null) {
            synchronized (O0OOoO0OOo.class) {
                try {
                    if (f17385O0oO0O0oO0 == null) {
                        f17385O0oO0O0oO0 = new O0OOoO0OOo();
                    }
                } finally {
                }
            }
        }
        return f17385O0oO0O0oO0;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public void m17124O0o0oO0o0o(C6410O0oooO0ooo c6410O0oooO0ooo, String str) {
        if (c6410O0oooO0ooo == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f17386O000oO000o == null) {
            this.f17386O000oO000o = new LinkedList();
        }
        this.f17386O000oO000o.addLast(c6410O0oooO0ooo);
        m17138OoO0OOoO0O("addSplashAdCache", "", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str + "")}));
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x00ef, code lost:
    
        if (r12 > r14) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00e4 A[PHI: r25
  0x00e4: PHI (r25v2 java.lang.String) = (r25v1 java.lang.String), (r25v1 java.lang.String), (r25v3 java.lang.String) binds: [B:142:0x013e, B:144:0x0146, B:124:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0173  */
    /* renamed from: O0oO0űO0oO0ƙű */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m17125O0oO0O0oO0(android.app.Activity r29, java.lang.String r30, p220o0o0o0o0.C6409O0oo0O0oo0 r31, com.shortreel.drama.work.bxm.InterstitialAd r32, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0 r33) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p220o0o0o0o0.O0OOoO0OOo.m17125O0oO0O0oO0(android.app.Activity, java.lang.String, o0o0̻o0o0ޭ̻.O0oo0ŴO0oo0ဉŴ, com.shortreel.drama.work.bxm.InterstitialAd, o0o0̻o0o0ޭ̻.O0oO0űO0oO0ƙű):void");
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m17126O0oOOO0oOO() {
        LoadAdDialog loadAdDialog = this.f17394O0o0oO0o0o;
        if (loadAdDialog != null) {
            if (loadAdDialog.m11981OoO0oOoO0o()) {
                this.f17394O0o0oO0o0o.mo11970O0oo0O0oo0();
            }
            this.f17394O0o0oO0o0o = null;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final InterfaceC6407O0oOOO0oOO m17127O0oo0O0oo0(String str, CommonCallBack commonCallBack) {
        return new C6402oOooooOooo(str, commonCallBack);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final /* synthetic */ void m17128O0oooO0ooo(String str, Activity activity, String str2, InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0, InterstitialAd interstitialAd) {
        Pair pair;
        BaseLog.m12271oOooooOooo("showRewardAd preloadInterstitialAd result =  " + interstitialAd);
        StringBuilder sb = new StringBuilder();
        sb.append(interstitialAd != null);
        sb.append("");
        m17138OoO0OOoO0O("mixBiding", "loadInterst", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("hasInterst", sb.toString())}));
        this.f17391O0OooO0Ooo = new Pair(str, interstitialAd);
        if (this.f17392O0o00O0o00 || (pair = this.f17390O0Oo0O0Oo0) == null) {
            return;
        }
        this.f17392O0o00O0o00 = true;
        m17125O0oO0O0oO0(activity, str2, (C6409O0oo0O0oo0) pair.getSecond(), (InterstitialAd) this.f17391O0OooO0Ooo.getSecond(), interfaceC6406O0oO0O0oO0);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final InterfaceC6407O0oOOO0oOO m17129O0ooO0oo(String str, CommonCallBack commonCallBack) {
        return new oOOoooOOoo(str, commonCallBack);
    }

    /* renamed from: OOOoźOOOoօź */
    public final /* synthetic */ void m17130OOOoOOOo(String str, Activity activity, String str2, InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0, C6409O0oo0O0oo0 c6409O0oo0O0oo0) {
        BaseLog.m12271oOooooOooo("showRewardAd preloadRewardAd result =  " + c6409O0oo0O0oo0);
        this.f17390O0Oo0O0Oo0 = new Pair(str, c6409O0oo0O0oo0);
        StringBuilder sb = new StringBuilder();
        sb.append(c6409O0oo0O0oo0 != null);
        sb.append("");
        m17138OoO0OOoO0O("mixBiding", "loadRewardAd", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("hasReward", sb.toString())}));
        if (this.f17392O0o00O0o00 || this.f17391O0OooO0Ooo == null) {
            return;
        }
        this.f17392O0o00O0o00 = true;
        m17125O0oO0O0oO0(activity, str2, (C6409O0oo0O0oo0) this.f17390O0Oo0O0Oo0.getSecond(), (InterstitialAd) this.f17391O0OooO0Ooo.getSecond(), interfaceC6406O0oO0O0oO0);
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final /* synthetic */ void m17131OOo0OOo0(Activity activity, String str, InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0) {
        if (this.f17392O0o00O0o00) {
            return;
        }
        BaseLog.m12271oOooooOooo("biddingTimeOut hasShowBidingAd = ");
        this.f17392O0o00O0o00 = true;
        Pair pair = this.f17390O0Oo0O0Oo0;
        C6409O0oo0O0oo0 c6409O0oo0O0oo0 = pair != null ? (C6409O0oo0O0oo0) pair.getSecond() : null;
        Pair pair2 = this.f17391O0OooO0Ooo;
        InterstitialAd interstitialAd = pair2 != null ? (InterstitialAd) pair2.getSecond() : null;
        StringBuilder sb = new StringBuilder();
        sb.append(c6409O0oo0O0oo0 != null);
        sb.append("");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(interstitialAd != null);
        sb2.append("");
        m17138OoO0OOoO0O("mixBiding", "timeout", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("hasReward", string), new AbstractMap.SimpleEntry("hasInterst", sb2.toString())}));
        m17125O0oO0O0oO0(activity, str, c6409O0oo0O0oo0, interstitialAd, interfaceC6406O0oO0O0oO0);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public void m17132OOoOOOoO(Activity activity, String str, OOOoOOOo oOOoOOOo) {
        C6410O0oooO0ooo c6410O0oooO0ooo;
        LinkedList linkedList = this.f17386O000oO000o;
        if (linkedList == null || linkedList.isEmpty()) {
            c6410O0oooO0ooo = null;
        } else {
            for (int i = 0; i < this.f17386O000oO000o.size(); i++) {
                if (TextUtils.equals(str, ((C6410O0oooO0ooo) this.f17386O000oO000o.get(i)).f17447oOOoooOOoo)) {
                    c6410O0oooO0ooo = (C6410O0oooO0ooo) this.f17386O000oO000o.remove(i);
                    break;
                }
            }
            c6410O0oooO0ooo = null;
        }
        if (c6410O0oooO0ooo != null) {
            m17138OoO0OOoO0O("loadSplash", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "true"), new AbstractMap.SimpleEntry("hasShow", c6410O0oooO0ooo.f17443O0OOoO0OOo + ""), new AbstractMap.SimpleEntry("adState", c6410O0oooO0ooo.f17446O0o00O0o00.m17168oOooOoOooO() + "")}));
            if (c6410O0oooO0ooo.f17443O0OOoO0OOo) {
                c6410O0oooO0ooo.m17206O0o00O0o00();
                c6410O0oooO0ooo = null;
            }
        } else {
            m17138OoO0OOoO0O("loadSplash", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "false")}));
        }
        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(oOOoOOOo);
        if (c6410O0oooO0ooo == null) {
            new C6410O0oooO0ooo().m17205O0OooO0Ooo(activity, str, o0O0oO0O0o, null);
        } else {
            BaseLog.m12271oOooooOooo("has cache ");
            c6410O0oooO0ooo.m17208O0o0oO0o0o(o0O0oO0O0o);
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public void m17133Oo00oOo00o(int i) {
        m17134Oo0OOOo0OO(i, "");
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public void m17134Oo0OOOo0OO(int i, String str) {
        Activity activityM12259O0O0oO0O0o = PageManager.INSTANCE.m12267oOooOoOooO().m12259O0O0oO0O0o();
        if (activityM12259O0O0oO0O0o == null) {
            return;
        }
        if (i == 0) {
            if (TextUtils.isEmpty(str)) {
                str = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().hotSplashAd;
            }
            m17139OoO0oOoO0o(activityM12259O0O0oO0O0o, str);
        } else if (i == 1) {
            if (TextUtils.isEmpty(str)) {
                str = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().mInterstitialAd;
            }
            m17135Oo0OoOo0Oo(activityM12259O0O0oO0O0o, str);
        } else {
            if (i != 2) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                str = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().mRewardAd;
            }
            m17137Oo0oOOo0oO(activityM12259O0O0oO0O0o, str);
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public void m17135Oo0OoOo0Oo(Activity activity, String str) {
        m17136Oo0o0Oo0o0(activity, str, null);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public final void m17136Oo0o0Oo0o0(Activity activity, String str, CommonCallBack commonCallBack) {
        boolean z;
        InterstitialAd interstitialAd = null;
        if (TextUtils.isEmpty(str)) {
            if (commonCallBack != null) {
                commonCallBack.onResult(null);
                return;
            }
            return;
        }
        if (this.f17397oOooOoOooO == null) {
            this.f17397oOooOoOooO = new LinkedList();
        }
        if (!this.f17397oOooOoOooO.isEmpty()) {
            int size = this.f17397oOooOoOooO.size();
            m17138OoO0OOoO0O("preloadInterstitialAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("cacheSize", size + "")}));
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                InterstitialAd interstitialAd2 = (InterstitialAd) this.f17397oOooOoOooO.get(i);
                if (TextUtils.equals(str, interstitialAd2.getAdCode())) {
                    if (interstitialAd2.getAdState().m17168oOooOoOooO() != 2 || interstitialAd2.m12584Oo0oOOo0oO()) {
                        z = true;
                    } else {
                        m17138OoO0OOoO0O("preloadInterstitialAd", "loadSuccessNoReady", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(interstitialAd2.getGuid()))}));
                        z = false;
                    }
                    if (interstitialAd2.getHasShow()) {
                        m17138OoO0OOoO0O("preloadInterstitialAd", "adHasShow", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(interstitialAd2.getGuid()))}));
                        z = false;
                    }
                    if (z) {
                        interstitialAd = interstitialAd2;
                        break;
                    } else {
                        this.f17397oOooOoOooO.remove(i);
                        i--;
                        size--;
                    }
                }
                i++;
            }
        } else {
            m17138OoO0OOoO0O("preloadInterstitialAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("cacheSize", "0")}));
        }
        if (interstitialAd == null) {
            m17138OoO0OOoO0O("preloadInterstitialAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "false")}));
            InterstitialAd interstitialAd3 = new InterstitialAd();
            this.f17397oOooOoOooO.addLast(interstitialAd3);
            interstitialAd3.m12586OoO0OoO0(activity, str, "", false, null, m17127O0oo0O0oo0(str, commonCallBack));
            return;
        }
        BaseLog.m12271oOooooOooo(" preloadInterstitialAd has ad");
        m17138OoO0OOoO0O("preloadInterstitialAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "true")}));
        if (commonCallBack != null) {
            if (interstitialAd.m12584Oo0oOOo0oO()) {
                commonCallBack.onResult(interstitialAd);
            } else {
                interstitialAd.m12587OoOO0OoOO0(m17127O0oo0O0oo0(str, commonCallBack));
            }
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public void m17137Oo0oOOo0oO(Activity activity, String str) {
        m17140OoO0OoO0(activity, str, null);
        String str2 = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().intstAsReward;
        if (TextUtils.isEmpty(str2)) {
            m17138OoO0OOoO0O("preloadRewardAd", "noIntstAsReward", null);
        } else {
            m17138OoO0OOoO0O("preloadRewardAd", "hasIntstAsReward", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("code", OOo0OOo0.m10720O000oO000o(str2))}));
            m17135Oo0OoOo0Oo(activity, str2);
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public final void m17138OoO0OOoO0O(String str, String str2, Map map) {
        p112Oo0OOo0O.O000oO000o.m2522O0Oo0O0Oo0("AdShowManager", "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), str, str2, map);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public void m17139OoO0oOoO0o(Activity activity, String str) {
        C6410O0oooO0ooo c6410O0oooO0ooo;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f17386O000oO000o == null) {
            this.f17386O000oO000o = new LinkedList();
        }
        if (this.f17386O000oO000o.isEmpty()) {
            c6410O0oooO0ooo = null;
        } else {
            for (int i = 0; i < this.f17386O000oO000o.size(); i++) {
                C6410O0oooO0ooo c6410O0oooO0ooo2 = (C6410O0oooO0ooo) this.f17386O000oO000o.get(i);
                if (TextUtils.equals(str, c6410O0oooO0ooo2.f17447oOOoooOOoo)) {
                    c6410O0oooO0ooo = c6410O0oooO0ooo2;
                    break;
                }
            }
            c6410O0oooO0ooo = null;
        }
        if (c6410O0oooO0ooo != null) {
            m17138OoO0OOoO0O("preloadSplashAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "true"), new AbstractMap.SimpleEntry("hasShow", c6410O0oooO0ooo.f17443O0OOoO0OOo + ""), new AbstractMap.SimpleEntry("adState", c6410O0oooO0ooo.f17446O0o00O0o00.m17168oOooOoOooO() + "")}));
            if (c6410O0oooO0ooo.f17443O0OOoO0OOo) {
                c6410O0oooO0ooo.m17206O0o00O0o00();
                this.f17386O000oO000o.remove(c6410O0oooO0ooo);
                c6410O0oooO0ooo = null;
            }
        } else {
            m17138OoO0OOoO0O("preloadSplashAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "false")}));
        }
        if (c6410O0oooO0ooo != null) {
            BaseLog.m12271oOooooOooo(" preloadSplashAd has ad");
            return;
        }
        C6410O0oooO0ooo c6410O0oooO0ooo3 = new C6410O0oooO0ooo();
        this.f17386O000oO000o.addLast(c6410O0oooO0ooo3);
        c6410O0oooO0ooo3.m17205O0OooO0Ooo(activity, str, null, new O00ooO00oo());
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public final void m17140OoO0OoO0(Activity activity, String str, CommonCallBack commonCallBack) {
        boolean z;
        C6409O0oo0O0oo0 c6409O0oo0O0oo0 = null;
        if (TextUtils.isEmpty(str)) {
            if (commonCallBack != null) {
                commonCallBack.onResult(null);
                return;
            }
            return;
        }
        if (this.f17396oOoOoOoO == null) {
            this.f17396oOoOoOoO = new LinkedList();
        }
        if (!this.f17396oOoOoOoO.isEmpty()) {
            int size = this.f17396oOoOoOoO.size();
            while (true) {
                if (size <= 0) {
                    break;
                }
                C6409O0oo0O0oo0 c6409O0oo0O0oo02 = (C6409O0oo0O0oo0) this.f17396oOoOoOoO.get(0);
                if (c6409O0oo0O0oo02.f17437OoO0oOoO0o.m17168oOooOoOooO() != 2 || c6409O0oo0O0oo02.m17191OoOO0OoOO0()) {
                    z = true;
                } else {
                    m17138OoO0OOoO0O("preloadRewardAd", "loadSuccessNoReady", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(c6409O0oo0O0oo02.f17424O0oOOO0oOO))}));
                    z = false;
                }
                if (c6409O0oo0O0oo02.f17435Oo0o0Oo0o0) {
                    m17138OoO0OOoO0O("preloadRewardAd", "hasShow", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(c6409O0oo0O0oo02.f17424O0oOOO0oOO))}));
                    z = false;
                }
                if (z) {
                    c6409O0oo0O0oo0 = c6409O0oo0O0oo02;
                    break;
                } else {
                    this.f17396oOoOoOoO.remove(0);
                    size--;
                }
            }
        }
        if (c6409O0oo0O0oo0 == null) {
            m17138OoO0OOoO0O("preloadRewardAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "false")}));
            C6409O0oo0O0oo0 c6409O0oo0O0oo03 = new C6409O0oo0O0oo0();
            this.f17396oOoOoOoO.addLast(c6409O0oo0O0oo03);
            c6409O0oo0O0oo03.m17194OoOoOoOo(activity, str, "", false, null, m17129O0ooO0oo(str, commonCallBack));
            return;
        }
        m17138OoO0OOoO0O("preloadRewardAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str), new AbstractMap.SimpleEntry("hasCache", "true")}));
        BaseLog.m12271oOooooOooo(" preloadRewardAd has ad");
        if (commonCallBack != null) {
            if (c6409O0oo0O0oo0.m17191OoOO0OoOO0()) {
                commonCallBack.onResult(c6409O0oo0O0oo0);
            } else {
                c6409O0oo0O0oo0.m17193OoOooOoOoo(m17129O0ooO0oo(str, commonCallBack));
            }
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public final void m17141OoOO0OoOO0() {
        this.f17390O0Oo0O0Oo0 = null;
        this.f17391O0OooO0Ooo = null;
        this.f17392O0o00O0o00 = false;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public final void m17142OoOoOOoOoO(Activity activity) {
        m17126O0oOOO0oOO();
        this.f17394O0o0oO0o0o = new LoadAdDialog(activity);
        new oOooOoOooO.C0068oOooOoOooO(activity).m4187O0O0oO0O0o(true).m4185O000oO000o(Boolean.FALSE).m4189O0Oo0O0Oo0(ContextCompat.getColor(activity, R$color.transparent_reelact)).m4191oOoOoOoO(this.f17394O0o0oO0o0o).m11988Ooo0oOoo0o();
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public void m17143OoOooOoOoo(final Activity activity, final String str, final String str2, final InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0) {
        final String str3 = AbstractC6434oOooooOooo.m17322O0OooO0Ooo().intstAsReward;
        if (TextUtils.isEmpty(str3)) {
            m17145Ooo00Ooo00(activity, str, str2, interfaceC6406O0oO0O0oO0);
            return;
        }
        if (this.f17393O0o0OO0o0O) {
            m17138OoO0OOoO0O("showRewardAd", "bidingAdState", null);
            return;
        }
        this.f17393O0o0OO0o0O = true;
        m17141OoOO0OoOO0();
        m17142OoOoOOoOoO(activity);
        m17136Oo0o0Oo0o0(activity, str3, new CommonCallBack() { // from class: o0o0̻o0o0ޭ̻.oOOooşoOOooವş
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f17461oOooOoOooO.m17128O0oooO0ooo(str3, activity, str, interfaceC6406O0oO0O0oO0, (InterstitialAd) obj);
            }
        });
        m17140OoO0OoO0(activity, str2, new CommonCallBack() { // from class: o0o0̻o0o0ޭ̻.O000oŠO000o͗Š
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f17379oOooOoOooO.m17130OOOoOOOo(str2, activity, str, interfaceC6406O0oO0O0oO0, (C6409O0oo0O0oo0) obj);
            }
        });
        if (this.f17389O0OOoO0OOo == null) {
            this.f17389O0OOoO0OOo = new Handler();
        }
        this.f17389O0OOoO0OOo.postDelayed(new Runnable() { // from class: o0o0̻o0o0ޭ̻.O00ooťO00ooӂť
            @Override // java.lang.Runnable
            public final void run() {
                this.f17384oOOoooOOoo.m17131OOo0OOo0(activity, str, interfaceC6406O0oO0O0oO0);
            }
        }, 10000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0129  */
    /* renamed from: OoOoƒOoOoतƒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m17144OoOoOoOo(android.app.Activity r14, java.lang.String r15, java.lang.String r16, p220o0o0o0o0.InterfaceC6406O0oO0O0oO0 r17) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p220o0o0o0o0.O0OOoO0OOo.m17144OoOoOoOo(android.app.Activity, java.lang.String, java.lang.String, o0o0̻o0o0ޭ̻.O0oO0űO0oO0ƙű):void");
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public final void m17145Ooo00Ooo00(Activity activity, String str, String str2, InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0) {
        boolean z;
        if (TextUtils.isEmpty(str2)) {
            if (interfaceC6406O0oO0O0oO0 != null) {
                interfaceC6406O0oO0O0oO0.mo12714oOooooOooo(3);
                return;
            }
            return;
        }
        BaseLog.m12271oOooooOooo("showRewardAd lastShowRewardAdTime = " + this.f17395oOOoooOOoo);
        C6409O0oo0O0oo0 c6409O0oo0O0oo0 = null;
        if (this.f17395oOOoooOOoo > 0) {
            if (System.currentTimeMillis() - this.f17395oOOoooOOoo < 300000) {
                BaseLog.m12271oOooooOooo("showRewardAd isShowing");
                m17138OoO0OOoO0O("showRewardAd", "isShowing", null);
                return;
            } else {
                m17138OoO0OOoO0O("showRewardAd", "adTimeout", null);
                this.f17395oOOoooOOoo = 0L;
            }
        }
        this.f17395oOOoooOOoo = System.currentTimeMillis();
        LinkedList linkedList = this.f17396oOoOoOoO;
        if (linkedList != null && !linkedList.isEmpty()) {
            int size = this.f17396oOoOoOoO.size();
            while (true) {
                if (size <= 0) {
                    break;
                }
                C6409O0oo0O0oo0 c6409O0oo0O0oo02 = (C6409O0oo0O0oo0) this.f17396oOoOoOoO.get(0);
                if (c6409O0oo0O0oo02.f17437OoO0oOoO0o.m17168oOooOoOooO() != 2 || c6409O0oo0O0oo02.m17191OoOO0OoOO0()) {
                    z = true;
                } else {
                    m17138OoO0OOoO0O("showRewardAd", "loadSuccessNoReady", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(c6409O0oo0O0oo02.f17424O0oOOO0oOO))}));
                    z = false;
                }
                if (c6409O0oo0O0oo02.f17435Oo0o0Oo0o0) {
                    m17138OoO0OOoO0O("showRewardAd", "hasShow", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("session", OOo0OOo0.m10720O000oO000o(c6409O0oo0O0oo02.f17424O0oOOO0oOO))}));
                    z = false;
                }
                if (z) {
                    c6409O0oo0O0oo0 = (C6409O0oo0O0oo0) this.f17396oOoOoOoO.remove(0);
                    break;
                } else {
                    this.f17396oOoOoOoO.remove(0);
                    size--;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c6409O0oo0O0oo0 != null);
        sb.append("");
        m17138OoO0OOoO0O("showRewardAd", "start", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", str2), new AbstractMap.SimpleEntry("hasCache", sb.toString())}));
        O000oO000o o000oO000o = new O000oO000o(interfaceC6406O0oO0O0oO0);
        if (c6409O0oo0O0oo0 == null) {
            m17142OoOoOOoOoO(activity);
            new C6409O0oo0O0oo0().m17194OoOoOoOo(activity, str2, str, true, o000oO000o, null);
        } else {
            if (!c6409O0oo0O0oo0.m17191OoOO0OoOO0()) {
                m17142OoOoOOoOoO(activity);
            }
            c6409O0oo0O0oo0.m17195Ooo00Ooo00(activity, str, o000oO000o);
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public void m17146Ooo0OOoo0O(Activity activity, ViewGroup viewGroup, C6410O0oooO0ooo c6410O0oooO0ooo) {
        c6410O0oooO0ooo.m17209O0oO0O0oO0(activity, viewGroup);
    }

    /* renamed from: o0o0̻o0o0ޭ̻.O0OOoŨO0OOoચŨ$O00ooťO00ooӂť */
    public class O00ooO00oo implements InterfaceC6407O0oOOO0oOO {
        public O00ooO00oo() {
        }

        @Override // p220o0o0o0o0.InterfaceC6407O0oOOO0oOO
        /* renamed from: oOOooşoOOooವş */
        public void mo17152oOooooOooo(C6410O0oooO0ooo c6410O0oooO0ooo, boolean z, boolean z2) {
            BaseLog.m12271oOooooOooo("preloadSplashAd result =  " + z);
            O0OOoO0OOo.this.m17138OoO0OOoO0O("preloadSplashAd", VideoEventOneOutSync.END_TYPE_FINISH, p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("adCode", c6410O0oooO0ooo.f17447oOOoooOOoo), new AbstractMap.SimpleEntry("isSuccess", z + "")}));
            if (z || O0OOoO0OOo.this.f17386O000oO000o == null) {
                return;
            }
            O0OOoO0OOo.this.f17386O000oO000o.remove(c6410O0oooO0ooo);
        }

        @Override // p220o0o0o0o0.InterfaceC6407O0oOOO0oOO
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo17151oOooOoOooO(C6410O0oooO0ooo c6410O0oooO0ooo) {
        }
    }
}
