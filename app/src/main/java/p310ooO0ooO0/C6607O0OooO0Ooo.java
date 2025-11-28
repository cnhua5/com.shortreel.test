package p310ooO0ooO0;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.lxj.xpopup.core.BasePopupView;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.retrofit.RetrofitSafeCallback;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.R$string;
import com.shortreel.drama.work.circleview.JinbiTitleView;
import com.shortreel.drama.work.play.TryUnlockDramaModel;
import com.shortreel.drama.work.play.Unlock2Dialog;
import com.shortreel.drama.work.play.UnlockDramaModel;
import com.shortreel.drama.work.play.UnlockDramaRequestBody;
import com.shortreel.drama.work.play.UnlockReelDialog;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p166OoooOooo.oOooOoOooO;
import p167OoooOooo.InterfaceC1450oOooOoOooO;
import p220o0o0o0o0.AbstractC6413Oo0oOOo0oO;
import p220o0o0o0o0.InterfaceC6406O0oO0O0oO0;
import p220o0o0o0o0.O0OOoO0OOo;
import p253oOO00oOO00.AbstractC6509O0oOoO0oOo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C6607O0OooO0Ooo implements InterfaceC1184oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ShortPlay f18652O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public String f18653O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public CommonCallBack f18654O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f18655O0OOoO0OOo = -1;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public JinbiTitleView f18656O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public CommonCallBack f18657O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public BasePopupView f18658O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public String f18659O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Activity f18660oOOoooOOoo;

    /* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o extends RetrofitSafeCallback {

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ int f18662oOooooOooo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O000oO000o(Activity activity, int i) {
            super(activity);
            this.f18662oOooooOooo = i;
        }

        @Override // com.shortreel.base.util.retrofit.RetrofitSafeCallback
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo12226oOooooOooo(UnlockDramaModel unlockDramaModel) {
            if (unlockDramaModel != null) {
                unlockDramaModel.unlockIndex = this.f18662oOooooOooo;
                if (TextUtils.isEmpty(unlockDramaModel.rmb)) {
                    if (!TextUtils.isEmpty(unlockDramaModel.message)) {
                        AbstractC6509O0oOoO0oOo.m17989O0Oo0O0Oo0(unlockDramaModel.message);
                        C6607O0OooO0Ooo.this.m18644O0o0oO0o0o();
                    }
                } else if (C6607O0OooO0Ooo.this.f18656O0Oo0O0Oo0 != null) {
                    C6607O0OooO0Ooo.this.f18656O0Oo0O0Oo0.m12668Oo00oOo00o(unlockDramaModel.rmb);
                }
            }
            if (C6607O0OooO0Ooo.this.f18654O0O0oO0O0o != null) {
                C6607O0OooO0Ooo.this.f18654O0O0oO0O0o.onResult(unlockDramaModel);
                C6607O0OooO0Ooo.this.f18655O0OOoO0OOo = -1;
            }
        }

        @Override // com.shortreel.base.util.retrofit.RetrofitSafeCallback
        /* renamed from: oOooOęoOooOၑę */
        public void mo12225oOooOoOooO(String str) {
            if (C6607O0OooO0Ooo.this.f18654O0O0oO0O0o != null) {
                C6607O0OooO0Ooo.this.f18654O0O0oO0O0o.onResult(new UnlockDramaModel(this.f18662oOooooOooo));
            }
            C6607O0OooO0Ooo.this.f18655O0OOoO0OOo = -1;
        }
    }

    /* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements InterfaceC6406O0oO0O0oO0 {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ long f18664oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ int f18665oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ int f18666oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ String f18667oOooooOooo;

        public oOOoooOOoo(int i, String str, int i2, long j) {
            this.f18666oOooOoOooO = i;
            this.f18667oOooooOooo = str;
            this.f18665oOoOoOoO = i2;
            this.f18664oOOoooOOoo = j;
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOooOęoOooOၑę */
        public void mo12713oOooOoOooO(TUAdInfo tUAdInfo, String str) {
            C6607O0OooO0Ooo.this.f18659O0o0OO0o0O = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tUAdInfo, this.f18666oOooOoOooO == 0 ? mo.nm.m : "Interstitial", this.f18667oOooooOooo);
            BaseLog.m12271oOooooOooo("unlockByAd  onShow");
            C6607O0OooO0Ooo.this.report("unlockByAd", "onShow", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("unlockIndex", this.f18665oOoOoOoO + "", "adTime", (System.currentTimeMillis() - this.f18664oOOoooOOoo) + ""));
            PSSDK.RevenueInfo revenueInfo = new PSSDK.RevenueInfo(PSSDK.RevenueInfo.RevenueType.IAA, PSSDK.RevenueInfo.CurrencyType.USD);
            revenueInfo.revenue((float) (tUAdInfo.getEcpm() / 1000.0d));
            revenueInfo.adnName(tUAdInfo.getNetworkName());
            revenueInfo.adFormat(this.f18666oOooOoOooO == 0 ? PSSDK.RevenueInfo.AdFormat.REWARD_VIDEO : PSSDK.RevenueInfo.AdFormat.INTERSTITIAL_VIDEO);
            revenueInfo.aboutUnlock(true);
            PSSDK.reportRevenueInfo(revenueInfo);
        }

        @Override // p220o0o0o0o0.InterfaceC6406O0oO0O0oO0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12714oOooooOooo(int i) {
            C6607O0OooO0Ooo.this.report("unlockByAd", "onClose", AbstractC5188Oo0OoOo0Oo.m10905O0o0oO0o0o("unlockIndex", this.f18665oOoOoOoO + "", "adState", i + "", "adTime", (System.currentTimeMillis() - this.f18664oOOoooOOoo) + ""));
            if (i == 1 || i == 4) {
                C6607O0OooO0Ooo c6607O0OooO0Ooo = C6607O0OooO0Ooo.this;
                c6607O0OooO0Ooo.m18648O0oo0O0oo0(this.f18665oOoOoOoO, false, 0, c6607O0OooO0Ooo.f18659O0o0OO0o0O);
            } else if (i == 100 || i == 2) {
                C6607O0OooO0Ooo c6607O0OooO0Ooo2 = C6607O0OooO0Ooo.this;
                c6607O0OooO0Ooo2.m18648O0oo0O0oo0(this.f18665oOoOoOoO, true, 0, c6607O0OooO0Ooo2.f18659O0o0OO0o0O);
            } else if (i == 2) {
                AbstractC6509O0oOoO0oOo.m17989O0Oo0O0Oo0(C6607O0OooO0Ooo.this.f18660oOOoooOOoo.getString(R$string.reelact_jump_ad_no_reward));
            } else {
                C6607O0OooO0Ooo.this.f18655O0OOoO0OOo = -1;
            }
        }
    }

    /* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO extends p311ooOO0ooOO0.O00ooO00oo {
        public oOoOoOoO() {
        }

        @Override // p311ooOO0ooOO0.O00ooO00oo, p311ooOO0ooOO0.O0O0oO0O0o
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo12897O0Oo0O0Oo0(BasePopupView basePopupView) {
            super.mo12897O0Oo0O0Oo0(basePopupView);
            C6607O0OooO0Ooo.this.f18658O0o00O0o00 = null;
        }
    }

    /* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C6608oOooOoOooO extends RetrofitSafeCallback {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ String f18670oOoOoOoO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ int f18671oOooooOooo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6608oOooOoOooO(Activity activity, int i, String str) {
            super(activity);
            this.f18671oOooooOooo = i;
            this.f18670oOoOoOoO = str;
        }

        @Override // com.shortreel.base.util.retrofit.RetrofitSafeCallback
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo12226oOooooOooo(TryUnlockDramaModel tryUnlockDramaModel) {
            if (tryUnlockDramaModel == null) {
                C6607O0OooO0Ooo.this.f18655O0OOoO0OOo = -1;
                if (C6607O0OooO0Ooo.this.f18657O0OooO0Ooo != null) {
                    C6607O0OooO0Ooo.this.f18657O0OooO0Ooo.onResult(Boolean.FALSE);
                    return;
                }
                return;
            }
            BaseLog.m12271oOooooOooo("tryUnlock data = " + tryUnlockDramaModel.toString());
            if (!tryUnlockDramaModel.showAd || TextUtils.isEmpty(tryUnlockDramaModel.adCode)) {
                BaseLog.m12271oOooooOooo("tryUnlock no ad ");
                C6607O0OooO0Ooo.this.report("tryUnlockBack", "noAdAndUnlock", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("unlockIndex", this.f18671oOooooOooo + ""));
                C6607O0OooO0Ooo.this.m18648O0oo0O0oo0(this.f18671oOooooOooo, false, 0, "");
                return;
            }
            C6607O0OooO0Ooo.this.report("tryUnlockBack", "unlockByAd", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("unlockIndex", this.f18671oOooooOooo + ""));
            if (tryUnlockDramaModel.style == -1) {
                C6607O0OooO0Ooo.this.m18650O0ooO0oo(tryUnlockDramaModel.adType, tryUnlockDramaModel.adCode, this.f18671oOooooOooo);
                return;
            }
            int i = tryUnlockDramaModel.adType;
            if (i == 0) {
                O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
            } else if (i == 1) {
                O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(1);
            }
            C6607O0OooO0Ooo.this.m18645O0oO0O0oO0(tryUnlockDramaModel, this.f18671oOooooOooo, this.f18670oOoOoOoO);
        }

        @Override // com.shortreel.base.util.retrofit.RetrofitSafeCallback
        /* renamed from: oOooOęoOooOၑę */
        public void mo12225oOooOoOooO(String str) {
            C6607O0OooO0Ooo.this.f18655O0OOoO0OOo = -1;
            if (C6607O0OooO0Ooo.this.f18657O0OooO0Ooo != null) {
                C6607O0OooO0Ooo.this.f18657O0OooO0Ooo.onResult(Boolean.FALSE);
            }
        }
    }

    /* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C6609oOooooOooo implements CommonCallBack {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ TryUnlockDramaModel f18673oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ int f18674oOooooOooo;

        public C6609oOooooOooo(TryUnlockDramaModel tryUnlockDramaModel, int i) {
            this.f18673oOooOoOooO = tryUnlockDramaModel;
            this.f18674oOooooOooo = i;
        }

        @Override // com.shortreel.base.util.utils.CommonCallBack
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onResult(Boolean bool) {
            if (bool.booleanValue()) {
                C6607O0OooO0Ooo c6607O0OooO0Ooo = C6607O0OooO0Ooo.this;
                TryUnlockDramaModel tryUnlockDramaModel = this.f18673oOooOoOooO;
                c6607O0OooO0Ooo.m18650O0ooO0oo(tryUnlockDramaModel.adType, tryUnlockDramaModel.adCode, this.f18674oOooooOooo);
            } else {
                if (C6607O0OooO0Ooo.this.f18657O0OooO0Ooo != null) {
                    C6607O0OooO0Ooo.this.f18657O0OooO0Ooo.onResult(Boolean.FALSE);
                }
                C6607O0OooO0Ooo.this.f18655O0OOoO0OOo = -1;
            }
        }
    }

    public C6607O0OooO0Ooo(Activity activity, ShortPlay shortPlay, String str, JinbiTitleView jinbiTitleView, CommonCallBack commonCallBack, CommonCallBack commonCallBack2) {
        this.f18660oOOoooOOoo = activity;
        this.f18652O000oO000o = shortPlay;
        this.f18653O00ooO00oo = str;
        this.f18654O0O0oO0O0o = commonCallBack;
        this.f18656O0Oo0O0Oo0 = jinbiTitleView;
        this.f18657O0OooO0Ooo = commonCallBack2;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m18644O0o0oO0o0o() {
        JinbiTitleView jinbiTitleView = this.f18656O0Oo0O0Oo0;
        if (jinbiTitleView != null) {
            jinbiTitleView.m12667OOo0OOo0("");
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m18645O0oO0O0oO0(TryUnlockDramaModel tryUnlockDramaModel, int i, String str) {
        BasePopupView basePopupView = this.f18658O0o00O0o00;
        if (basePopupView != null) {
            basePopupView.mo11970O0oo0O0oo0();
        }
        String str2 = str + "·" + String.format(this.f18660oOOoooOOoo.getString(R$string.reelact_play_title), Integer.valueOf(i));
        C6609oOooooOooo c6609oOooooOooo = new C6609oOooooOooo(tryUnlockDramaModel, i);
        int i2 = tryUnlockDramaModel.style;
        BasePopupView unlock2Dialog = (i2 != 0 && i2 == 1) ? new Unlock2Dialog(this.f18660oOOoooOOoo, str2, tryUnlockDramaModel, c6609oOooooOooo) : new UnlockReelDialog(this.f18660oOOoooOOoo, str2, tryUnlockDramaModel, c6609oOooooOooo);
        oOooOoOooO.C0068oOooOoOooO c0068oOooOoOooO = new oOooOoOooO.C0068oOooOoOooO(this.f18660oOOoooOOoo);
        Boolean bool = Boolean.FALSE;
        this.f18658O0o00O0o00 = c0068oOooOoOooO.m4190oOOoooOOoo(bool).m4185O000oO000o(bool).m4188O0OOoO0OOo(new oOoOoOoO()).m4191oOoOoOoO(unlock2Dialog).m11988Ooo0oOoo0o();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m18646O0oOOO0oOO(int i, String str) {
        if (this.f18652O000oO000o == null) {
            return;
        }
        BaseLog.m12271oOooooOooo("unlockIndex = " + i + " currentUnlockIndex = " + this.f18655O0OOoO0OOo);
        if (i == this.f18655O0OOoO0OOo) {
            BaseLog.m12271oOooooOooo("isUnlocking = " + i);
            report("startUnlock", "isUnlocking", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("shortPlayId", this.f18652O000oO000o.id + "", "unlockIndex", i + ""));
            return;
        }
        boolean zM12734O0oOoO0oOo = com.shortreel.drama.work.dramaU.oOOoooOOoo.m12734O0oOoO0oOo(this.f18652O000oO000o.id, i);
        BaseLog.m12271oOooooOooo("hasUnlock = " + zM12734O0oOoO0oOo + ", unlockIndex = " + i);
        if (!zM12734O0oOoO0oOo) {
            this.f18655O0OOoO0OOo = i;
            report("startUnlock", "tryUnlock", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("unlockIndex", i + ""));
            m18647O0oOoO0oOo(i, str);
            return;
        }
        report("startUnlock", "hasUnlock", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("shortPlayId", this.f18652O000oO000o.id + "", "unlockIndex", i + ""));
        CommonCallBack commonCallBack = this.f18654O0O0oO0O0o;
        if (commonCallBack != null) {
            commonCallBack.onResult(new UnlockDramaModel(i));
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m18647O0oOoO0oOo(int i, String str) {
        BaseLog.m12271oOooooOooo("tryUnlock index = " + i);
        if (this.f18652O000oO000o == null) {
            this.f18655O0OOoO0OOo = -1;
            return;
        }
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4197oOOoooOOoo("tt", this.f18652O000oO000o.id + "", i + "", this.f18653O00ooO00oo, "").enqueue(new C6608oOooOoOooO(this.f18660oOOoooOOoo, i, str));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m18648O0oo0O0oo0(int i, boolean z, int i2, String str) {
        if (this.f18652O000oO000o == null) {
            CommonCallBack commonCallBack = this.f18657O0OooO0Ooo;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
            this.f18655O0OOoO0OOo = -1;
            return;
        }
        report("unlock", "start", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("unlockIndex", i + "", "adComplete", z + ""));
        BaseLog.m12271oOooooOooo("unlock index = " + i);
        UnlockDramaRequestBody unlockDramaRequestBody = new UnlockDramaRequestBody();
        unlockDramaRequestBody.dramaId = "" + this.f18652O000oO000o.id;
        unlockDramaRequestBody.dramaPos = i + "";
        unlockDramaRequestBody.name = this.f18652O000oO000o.title;
        unlockDramaRequestBody.image = "" + this.f18652O000oO000o.coverImage;
        unlockDramaRequestBody.dramaSrc = "tt";
        unlockDramaRequestBody.refer = "";
        unlockDramaRequestBody.adCompleted = z;
        unlockDramaRequestBody.action = i2;
        if (!TextUtils.isEmpty(str)) {
            unlockDramaRequestBody.ad = str;
        }
        com.shortreel.drama.work.dramaU.oOOoooOOoo.m12743Oo0OoOo0Oo(this.f18652O000oO000o.id, i);
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4199oOooOoOooO(unlockDramaRequestBody).enqueue(new O000oO000o(this.f18660oOOoooOOoo, i));
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m18649O0oooO0ooo(int i) {
        ShortPlay shortPlay = this.f18652O000oO000o;
        if (shortPlay == null) {
            return;
        }
        ArrayList<ShortPlay.ShortPlayCategory> arrayList = shortPlay.categories;
        String str = (arrayList == null || arrayList.isEmpty()) ? "" : this.f18652O000oO000o.categories.get(0).name;
        InterfaceC1450oOooOoOooO interfaceC1450oOooOoOooO = (InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class);
        String str2 = "" + this.f18652O000oO000o.id;
        ShortPlay shortPlay2 = this.f18652O000oO000o;
        interfaceC1450oOooOoOooO.m4200oOooooOooo("tt", str2, i, shortPlay2.total, shortPlay2.title, str, this.f18653O00ooO00oo, "").enqueue(new O00ooO00oo(this));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m18650O0ooO0oo(int i, String str, int i2) {
        oOOoooOOoo oooooooooo = new oOOoooOOoo(i, str, i2, System.currentTimeMillis());
        if (i == 0) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17143OoOooOoOoo(this.f18660oOOoooOOoo, this.f18653O00ooO00oo, str, oooooooooo);
        } else if (i == 1) {
            O0OOoO0OOo.m17119O0oOoO0oOo().m17144OoOoOoOo(this.f18660oOOoooOOoo, this.f18653O00ooO00oo, str, oooooooooo);
        }
    }

    /* renamed from: ooO0͐ooO0ࠡ͐.O0OooūO0Oooېū$O00ooťO00ooӂť, reason: invalid class name */
    public class O00ooO00oo implements Callback {
        public O00ooO00oo(C6607O0OooO0Ooo c6607O0OooO0Ooo) {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
        }
    }
}
