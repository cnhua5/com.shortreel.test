package com.shortreel.drama.work.bxm;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.utils.CountdownTime;
import com.shortreel.base.util.utils.activityManager.PageManager;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.drama.work.bxm.InterstitialAd;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUAdRevenueListener;
import com.thinkup.interstitial.api.TUInterstitial;
import com.thinkup.interstitial.api.TUInterstitialListener;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import p112Oo0OOo0O.O000oO000o;
import p112Oo0OOo0O.oOOoooOOoo;
import p123Oo0oOo0o.oOooOoOooO;
import p220o0o0o0o0.AbstractC6413Oo0oOOo0oO;
import p220o0o0o0o0.C6404O0o0OO0o0O;
import p220o0o0o0o0.InterfaceC6406O0oO0O0oO0;
import p220o0o0o0o0.InterfaceC6407O0oOOO0oOO;
import p220o0o0o0o0.O0o00O0o00;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u000f2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010/R\u001e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R$\u0010A\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010/\u001a\u0004\b?\u00101\"\u0004\b@\u00103R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010L\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010,\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0016\u0010N\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00107R\u0016\u0010O\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00107R\"\u0010U\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010Q\u001a\u0004\bM\u0010R\"\u0004\bS\u0010TR\u0011\u0010W\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bV\u0010I¨\u0006X"}, d2 = {"Lcom/shortreel/drama/work/bxm/InterstitialAd;", "Lo0o0̻o0o0ޭ̻/O0o00ŬO0o00̹Ŭ;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "mAdCode", "mCurScene", "", "needShow", "Lo0o0̻o0o0ޭ̻/O0oO0űO0oO0ƙű;", "mListener", "Lo0o0̻o0o0ޭ̻/O0oOOŲO0oOOࢲŲ;", "mPreLoadAdsListener", "", "OoO0ƊOoO0јƊ", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ZLo0o0̻o0o0ޭ̻/O0oO0űO0oO0ƙű;Lo0o0̻o0o0ޭ̻/O0oOOŲO0oOOࢲŲ;)V", "scene", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "OoOoOƓOoOoOಢƓ", "(Landroid/app/Activity;Ljava/lang/String;Lo0o0̻o0o0ޭ̻/O0oO0űO0oO0ƙű;)V", "OoO0OƌOoO0Oҏƌ", "O000oŠO000o͗Š", "O0Oo0ũO0Oo0ಒũ", "preLoadAdsListener", "OoOO0ƏOoOO0ҞƏ", "(Lo0o0̻o0o0ޭ̻/O0oOOŲO0oOOࢲŲ;)V", "from", "OoOooƔOoOooғƔ", "(Landroid/app/Activity;Ljava/lang/String;)V", "Lcom/thinkup/interstitial/api/TUInterstitial;", "O0o0OŮO0o0OࢎŮ", "Lcom/thinkup/interstitial/api/TUInterstitial;", "interstitialAd", "Lcom/thinkup/core/api/TUAdInfo;", "O0o0oůO0o0oͻů", "Lcom/thinkup/core/api/TUAdInfo;", "Oo0o0ƄOo0o0కƄ", "()Lcom/thinkup/core/api/TUAdInfo;", "OoOoƒOoOoतƒ", "(Lcom/thinkup/core/api/TUAdInfo;)V", "reservedAdInfo", "O0oO0űO0oO0ƙű", "Z", "needShowAd", "O0oOOŲO0oOOࢲŲ", "Ljava/lang/String;", "Oo0OOƂOo0OOஐƂ", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "guid", "", "O0oOoųO0oOoৈų", "J", "startLoadingTime", "O0oo0ŴO0oo0ဉŴ", "curScene", "O0ooŵO0ooॷŵ", "Lo0o0̻o0o0ޭ̻/O0oO0űO0oO0ƙű;", "showListener", "O0oooŷO0oooـŷ", "OOoOŽOOoOࣗŽ", "setAdCode", "adCode", "Lcom/shortreel/base/util/utils/CountdownTime;", "OOOoźOOOoօź", "Lcom/shortreel/base/util/utils/CountdownTime;", "countdownTime", "OOo0ŻOOo0૭Ż", "Lo0o0̻o0o0ޭ̻/O0oOOŲO0oOOࢲŲ;", "Oo0OoƃOo0Oo෦ƃ", "()Z", "setHasShow", "(Z)V", "hasShow", "Oo00oƀOo00oરƀ", "loadTime", "startShowTime", "Lo0o0̻o0o0ޭ̻/O0o0OŮO0o0OࢎŮ;", "Lo0o0̻o0o0ޭ̻/O0o0OŮO0o0OࢎŮ;", "()Lo0o0̻o0o0ޭ̻/O0o0OŮO0o0OࢎŮ;", "setAdState", "(Lo0o0̻o0o0ޭ̻/O0o0OŮO0o0OࢎŮ;)V", "adState", "Oo0oOƆOo0oOࡂƆ", "isAdReady", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class InterstitialAd extends O0o00O0o00 {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public TUInterstitial interstitialAd;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public TUAdInfo reservedAdInfo;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
    public boolean needShowAd;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
    public String guid;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
    public long startLoadingTime;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
    public String curScene;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and from kotlin metadata */
    public String adCode;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
    public InterfaceC6406O0oO0O0oO0 showListener;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public CountdownTime countdownTime;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from kotlin metadata */
    public InterfaceC6407O0oOOO0oOO preLoadAdsListener;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and from kotlin metadata */
    public boolean hasShow;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and from kotlin metadata */
    public long loadTime;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters and from kotlin metadata */
    public long startShowTime;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters and from kotlin metadata */
    public C6404O0o0OO0o0O adState;

    public InterstitialAd() {
        super("Interstitial");
        this.adState = new C6404O0o0OO0o0O();
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static final void m12576OoO0oOoO0o(TUAdInfo tUAdInfo) {
        AbstractC6413Oo0oOOo0oO.m17211oOOoooOOoo(tUAdInfo);
    }

    @Override // p220o0o0o0o0.O0o00O0o00
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo12577O000oO000o() {
        InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO = this.preLoadAdsListener;
        if (interfaceC6407O0oOOO0oOO != null) {
            Intrinsics.checkNotNull(interfaceC6407O0oOOO0oOO);
            interfaceC6407O0oOOO0oOO.mo17151oOooOoOooO(this);
        }
    }

    @Override // p220o0o0o0o0.O0o00O0o00
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void mo12578O0Oo0O0Oo0() {
        InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = this.showListener;
        if (interfaceC6406O0oO0O0oO0 != null) {
            Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO0);
            interfaceC6406O0oO0O0oO0.mo17170oOOoooOOoo(this);
            InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO02 = this.showListener;
            Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO02);
            interfaceC6406O0oO0O0oO02.mo12714oOooooOooo(4);
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and from getter */
    public final String getAdCode() {
        return this.adCode;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters and from getter */
    public final C6404O0o0OO0o0O getAdState() {
        return this.adState;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters and from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters and from getter */
    public final boolean getHasShow() {
        return this.hasShow;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters and from getter */
    public final TUAdInfo getReservedAdInfo() {
        return this.reservedAdInfo;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final boolean m12584Oo0oOOo0oO() {
        TUInterstitial tUInterstitial = this.interstitialAd;
        if (tUInterstitial == null) {
            return false;
        }
        Intrinsics.checkNotNull(tUInterstitial);
        return tUInterstitial.isAdReady();
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final void m12585OoO0OOoO0O() {
        if (this.interstitialAd != null) {
            this.interstitialAd = null;
        }
        CountdownTime countdownTime = this.countdownTime;
        if (countdownTime != null) {
            Intrinsics.checkNotNull(countdownTime);
            countdownTime.m12227oOooOoOooO();
        }
        m17160O00ooO00oo();
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m12586OoO0OoO0(Activity activity, String mAdCode, String mCurScene, boolean needShow, InterfaceC6406O0oO0O0oO0 mListener, InterfaceC6407O0oOOO0oOO mPreLoadAdsListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.showListener = mListener;
        this.curScene = mCurScene;
        this.needShowAd = needShow;
        this.guid = oOooOoOooO.m2781O0o00O0o00();
        this.startLoadingTime = System.currentTimeMillis();
        if (needShow) {
            m17164O0o00O0o00();
            this.startShowTime = this.startLoadingTime;
        }
        this.preLoadAdsListener = mPreLoadAdsListener;
        this.adCode = mAdCode;
        this.adState.m17167oOoOoOoO(1);
        this.interstitialAd = new TUInterstitial(activity, this.adCode);
        String str = this.guid;
        Intrinsics.checkNotNull(str);
        report("onInterstitialAdLoaded", "startLoad", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("session", str));
        HashMap map = new HashMap();
        map.put(TUAdConst.KEY.AD_SOUND, Boolean.TRUE);
        TUInterstitial tUInterstitial = this.interstitialAd;
        Intrinsics.checkNotNull(tUInterstitial);
        tUInterstitial.setLocalExtra(map);
        TUInterstitial tUInterstitial2 = this.interstitialAd;
        Intrinsics.checkNotNull(tUInterstitial2);
        tUInterstitial2.setAdListener(new TUInterstitialListener() { // from class: com.shortreel.drama.work.bxm.InterstitialAd$loadAd$1
            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdClicked(TUAdInfo tuAdInfo) {
                Intrinsics.checkNotNullParameter(tuAdInfo, "tuAdInfo");
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(8);
                p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18157O0OooO0Ooo);
                InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tuAdInfo, interstitialAd.f17414O0O0oO0O0o, interstitialAd.getAdCode());
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                interstitialAd.report("onInterstitialAdClicked", "load", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("info", strM17213oOooOoOooO, "session", guid));
                O000oO000o.m2524O0o00O0o00();
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdClose(TUAdInfo tuAdInfo) {
                Intrinsics.checkNotNullParameter(tuAdInfo, "tuAdInfo");
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(9);
                InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tuAdInfo, interstitialAd.f17414O0O0oO0O0o, interstitialAd.getAdCode());
                InterstitialAd interstitialAd2 = this.f14452oOooOoOooO;
                String strM10720O000oO000o = OOo0OOo0.m10720O000oO000o(strM17213oOooOoOooO);
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                interstitialAd2.report("onInterstitialAdClose", "load", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("entity", strM10720O000oO000o, "session", guid));
                if (this.f14452oOooOoOooO.showListener != null) {
                    InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = this.f14452oOooOoOooO.showListener;
                    Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO0);
                    interfaceC6406O0oO0O0oO0.mo12714oOooooOooo(100);
                }
                this.f14452oOooOoOooO.m12585OoO0OOoO0O();
                O000oO000o.m2524O0o00O0o00();
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdLoadFail(AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                BaseLog.m12271oOooooOooo("onInterstitialFullLoadFail " + adError.getFullErrorInfo());
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(3);
                this.f14452oOooOoOooO.m17160O00ooO00oo();
                InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                String code = adError.getCode();
                String fullErrorInfo = adError.getFullErrorInfo();
                InterstitialAd interstitialAd2 = this.f14452oOooOoOooO;
                String strM17212oOoOoOoO = AbstractC6413Oo0oOOo0oO.m17212oOoOoOoO(code, fullErrorInfo, interstitialAd2.f17414O0O0oO0O0o, interstitialAd2.getAdCode());
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                interstitialAd.report("onInterstitialFullLoadFail", "load", AbstractC5188Oo0OoOo0Oo.m10906O0oO0O0oO0("info", strM17212oOoOoOoO, "session", guid, "loadTimeOut", String.valueOf(this.f14452oOooOoOooO.f17415O0OOoO0OOo), "isShowTimeOut", String.valueOf(this.f14452oOooOoOooO.f17416O0Oo0O0Oo0)));
                if (this.f14452oOooOoOooO.preLoadAdsListener != null) {
                    InterstitialAd interstitialAd3 = this.f14452oOooOoOooO;
                    if (!interstitialAd3.f17415O0OOoO0OOo) {
                        InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO = interstitialAd3.preLoadAdsListener;
                        Intrinsics.checkNotNull(interfaceC6407O0oOOO0oOO);
                        InterstitialAd interstitialAd4 = this.f14452oOooOoOooO;
                        interfaceC6407O0oOOO0oOO.mo17152oOooooOooo(interstitialAd4, false, interstitialAd4.f17415O0OOoO0OOo);
                    }
                }
                if (this.f14452oOooOoOooO.showListener != null) {
                    InterstitialAd interstitialAd5 = this.f14452oOooOoOooO;
                    if (!interstitialAd5.f17416O0Oo0O0Oo0) {
                        InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = interstitialAd5.showListener;
                        Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO0);
                        InterstitialAd interstitialAd6 = this.f14452oOooOoOooO;
                        interfaceC6406O0oO0O0oO0.mo17148oOoOoOoO(interstitialAd6, false, interstitialAd6.f17416O0Oo0O0Oo0);
                        InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO02 = this.f14452oOooOoOooO.showListener;
                        Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO02);
                        interfaceC6406O0oO0O0oO02.mo12714oOooooOooo(1);
                    }
                }
                this.f14452oOooOoOooO.m12585OoO0OOoO0O();
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdLoaded() {
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(2);
                this.f14452oOooOoOooO.m17160O00ooO00oo();
                this.f14452oOooOoOooO.loadTime = System.currentTimeMillis() - this.f14452oOooOoOooO.startLoadingTime;
                if (this.f14452oOooOoOooO.interstitialAd != null) {
                    TUInterstitial tUInterstitial3 = this.f14452oOooOoOooO.interstitialAd;
                    Intrinsics.checkNotNull(tUInterstitial3);
                    if (tUInterstitial3.checkAdStatus() != null) {
                        TUInterstitial tUInterstitial4 = this.f14452oOooOoOooO.interstitialAd;
                        Intrinsics.checkNotNull(tUInterstitial4);
                        if (tUInterstitial4.checkAdStatus().getTUTopAdInfo() != null) {
                            InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                            TUInterstitial tUInterstitial5 = interstitialAd.interstitialAd;
                            Intrinsics.checkNotNull(tUInterstitial5);
                            interstitialAd.m12590OoOoOoOo(tUInterstitial5.checkAdStatus().getTUTopAdInfo());
                        }
                    }
                }
                if (this.f14452oOooOoOooO.showListener != null) {
                    InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = this.f14452oOooOoOooO.showListener;
                    Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO0);
                    InterstitialAd interstitialAd2 = this.f14452oOooOoOooO;
                    interfaceC6406O0oO0O0oO0.mo17148oOoOoOoO(interstitialAd2, true, interstitialAd2.f17416O0Oo0O0Oo0);
                }
                if (this.f14452oOooOoOooO.preLoadAdsListener != null) {
                    InterfaceC6407O0oOOO0oOO interfaceC6407O0oOOO0oOO = this.f14452oOooOoOooO.preLoadAdsListener;
                    Intrinsics.checkNotNull(interfaceC6407O0oOOO0oOO);
                    InterstitialAd interstitialAd3 = this.f14452oOooOoOooO;
                    interfaceC6407O0oOOO0oOO.mo17152oOooooOooo(interstitialAd3, true, interstitialAd3.f17415O0OOoO0OOo);
                }
                InterstitialAd interstitialAd4 = this.f14452oOooOoOooO;
                TUAdInfo reservedAdInfo = interstitialAd4.getReservedAdInfo();
                InterstitialAd interstitialAd5 = this.f14452oOooOoOooO;
                String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(reservedAdInfo, interstitialAd5.f17414O0O0oO0O0o, interstitialAd5.getAdCode());
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                interstitialAd4.report("onInterstitialAdLoaded", "load", AbstractC5188Oo0OoOo0Oo.m10907O0oOOO0oOO("info", strM17213oOooOoOooO, "session", guid, "loadTime", String.valueOf(this.f14452oOooOoOooO.loadTime), "loadTimeOut", String.valueOf(this.f14452oOooOoOooO.f17415O0OOoO0OOo), "isShowTimeOut", String.valueOf(this.f14452oOooOoOooO.f17416O0Oo0O0Oo0)));
                if (!this.f14452oOooOoOooO.needShowAd || this.f14452oOooOoOooO.f17416O0Oo0O0Oo0) {
                    return;
                }
                this.f14452oOooOoOooO.m12589OoOooOoOoo(PageManager.INSTANCE.m12267oOooOoOooO().m12259O0O0oO0O0o(), "onInterstitialAdLoaded");
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdShow(TUAdInfo tuAdInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(tuAdInfo, "tuAdInfo");
                this.f14452oOooOoOooO.m17162O0OOoO0OOo();
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(5);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f14452oOooOoOooO.startShowTime;
                p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18156O0Oo0O0Oo0);
                this.f14452oOooOoOooO.m12590OoOoOoOo(tuAdInfo);
                InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tuAdInfo, interstitialAd.f17414O0O0oO0O0o, interstitialAd.getAdCode());
                AbstractC6413Oo0oOOo0oO.m17210O000oO000o(tuAdInfo);
                String strM10720O000oO000o = OOo0OOo0.m10720O000oO000o(strM17213oOooOoOooO);
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                AbstractC5188Oo0OoOo0Oo abstractC5188Oo0OoOo0OoM10906O0oO0O0oO0 = AbstractC5188Oo0OoOo0Oo.m10906O0oO0O0oO0("info", strM10720O000oO000o, "session", guid, "showTime", String.valueOf(jCurrentTimeMillis), "loadTime", String.valueOf(this.f14452oOooOoOooO.loadTime));
                Intrinsics.checkNotNullExpressionValue(abstractC5188Oo0OoOo0OoM10906O0oO0O0oO0, "of(...)");
                this.f14452oOooOoOooO.report("onInterstitialAdShow", "load", abstractC5188Oo0OoOo0OoM10906O0oO0O0oO0);
                O000oO000o.m2524O0o00O0o00();
                if (this.f14452oOooOoOooO.showListener != null) {
                    InterfaceC6406O0oO0O0oO0 interfaceC6406O0oO0O0oO0 = this.f14452oOooOoOooO.showListener;
                    Intrinsics.checkNotNull(interfaceC6406O0oO0O0oO0);
                    interfaceC6406O0oO0O0oO0.mo12713oOooOoOooO(tuAdInfo, this.f14452oOooOoOooO.getGuid());
                }
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdVideoEnd(TUAdInfo tuAdInfo) {
                Intrinsics.checkNotNullParameter(tuAdInfo, "tuAdInfo");
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(7);
                InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                String strM17213oOooOoOooO = AbstractC6413Oo0oOOo0oO.m17213oOooOoOooO(tuAdInfo, interstitialAd.f17414O0O0oO0O0o, interstitialAd.getAdCode());
                InterstitialAd interstitialAd2 = this.f14452oOooOoOooO;
                String strM10720O000oO000o = OOo0OOo0.m10720O000oO000o(strM17213oOooOoOooO);
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                interstitialAd2.report("onInterstitialAdVideoEnd", "load", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("entity", strM10720O000oO000o, "session", guid));
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdVideoError(AdError adError) {
                Intrinsics.checkNotNullParameter(adError, "adError");
                this.f14452oOooOoOooO.getAdState().m17167oOoOoOoO(6);
                InterstitialAd interstitialAd = this.f14452oOooOoOooO;
                String strM10720O000oO000o = OOo0OOo0.m10720O000oO000o(adError.getDesc());
                String guid = this.f14452oOooOoOooO.getGuid();
                Intrinsics.checkNotNull(guid);
                interstitialAd.report("onInterstitialAdVideoError", "load", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("error", strM10720O000oO000o, "session", guid));
            }

            @Override // com.thinkup.interstitial.api.TUInterstitialListener
            public void onInterstitialAdVideoStart(TUAdInfo tuAdInfo) {
                Intrinsics.checkNotNullParameter(tuAdInfo, "tuAdInfo");
            }
        });
        TUInterstitial tUInterstitial3 = this.interstitialAd;
        Intrinsics.checkNotNull(tUInterstitial3);
        tUInterstitial3.setAdRevenueListener(new TUAdRevenueListener() { // from class: o0o0̻o0o0ޭ̻.O0o0oůO0o0oͻů
            @Override // com.thinkup.core.api.TUAdRevenueListener
            public final void onAdRevenuePaid(TUAdInfo tUAdInfo) {
                InterstitialAd.m12576OoO0oOoO0o(tUAdInfo);
            }
        });
        TUInterstitial tUInterstitial4 = this.interstitialAd;
        Intrinsics.checkNotNull(tUInterstitial4);
        tUInterstitial4.load();
        m17163O0OooO0Ooo();
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m12587OoOO0OoOO0(InterfaceC6407O0oOOO0oOO preLoadAdsListener) {
        this.preLoadAdsListener = preLoadAdsListener;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m12588OoOoOOoOoO(Activity activity, String scene, InterfaceC6406O0oO0O0oO0 listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.startShowTime = System.currentTimeMillis();
        this.needShowAd = true;
        this.curScene = scene;
        this.showListener = listener;
        this.preLoadAdsListener = null;
        TUInterstitial tUInterstitial = this.interstitialAd;
        if (tUInterstitial != null) {
            Intrinsics.checkNotNull(tUInterstitial);
            if (tUInterstitial.isAdReady()) {
                m12589OoOooOoOoo(activity, "show2");
                return;
            }
        }
        m17164O0o00O0o00();
        report("InterstitialAd", "waitAdLoad", null);
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final void m12589OoOooOoOoo(Activity activity, String from) {
        report("InterstitialAd", "willShowAd", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("from", from), new AbstractMap.SimpleEntry("hasShow", String.valueOf(this.hasShow)), new AbstractMap.SimpleEntry("adState", String.valueOf(this.adState.m17168oOooOoOooO()))}));
        if (this.hasShow || this.adState.m17169oOooooOooo()) {
            return;
        }
        this.hasShow = true;
        TUInterstitial tUInterstitial = this.interstitialAd;
        if (tUInterstitial != null) {
            Intrinsics.checkNotNull(tUInterstitial);
            if (tUInterstitial.isAdReady()) {
                TUInterstitial tUInterstitial2 = this.interstitialAd;
                Intrinsics.checkNotNull(tUInterstitial2);
                tUInterstitial2.show(activity);
            }
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m12590OoOoOoOo(TUAdInfo tUAdInfo) {
        this.reservedAdInfo = tUAdInfo;
    }
}
