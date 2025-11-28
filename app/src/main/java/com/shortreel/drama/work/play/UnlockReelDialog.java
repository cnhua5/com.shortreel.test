package com.shortreel.drama.work.play;

import android.app.Activity;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import com.shortreel.base.util.Popup.CommonFullScreenPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.span.MySpannable;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactDialogUnlockBinding;
import com.shortreel.drama.work.cg.YingyongStateEvent;
import com.thinkup.expressad.om.o.m;
import java.util.AbstractMap;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.O0O0oO0O0o;
import p103Oo00Oo00.O0Oo0O0Oo0;
import p112Oo0OOo0O.oOOoooOOoo;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;

/* loaded from: classes6.dex */
public class UnlockReelDialog extends CommonFullScreenPopupView {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public ReelactDialogUnlockBinding f14692OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public TryUnlockDramaModel f14693OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public O0O0oO0O0o f14694OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public Activity f14695OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public CommonCallBack f14696Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public String f14697Ooo0OOoo0O;

    public UnlockReelDialog(Activity activity, String str, TryUnlockDramaModel tryUnlockDramaModel, CommonCallBack commonCallBack) {
        super(activity);
        this.f14695OoOoOoOo = activity;
        this.f14697Ooo0OOoo0O = str;
        this.f14693OoOoOOoOoO = tryUnlockDramaModel;
        this.f14696Ooo00Ooo00 = commonCallBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public /* synthetic */ void m12922o0000o0000(int i, long j) {
        ReelactDialogUnlockBinding reelactDialogUnlockBinding = this.f14692OoOO0OoOO0;
        if (reelactDialogUnlockBinding != null) {
            if (j <= 0) {
                mo12205oOoOoOoO("DramaUnlockView", "startCountdownComplete", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("countDownTime", i + "")}));
                this.f14692OoOO0OoOO0.f14242O000oO000o.setText(this.f14693OoOoOOoOoO.button);
                this.f14692OoOO0OoOO0.f14242O000oO000o.performClick();
                return;
            }
            reelactDialogUnlockBinding.f14242O000oO000o.setText(this.f14693OoOoOOoOoO.button + " " + j + "s");
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    private void m12923o000Oo000O() {
        TryUnlockDramaModel tryUnlockDramaModel;
        O0O0oO0O0o o0O0oO0O0o = this.f14694OoOooOoOoo;
        if (o0O0oO0O0o != null) {
            o0O0oO0O0o.m2179O0OOoO0OOo();
            this.f14694OoOooOoOoo = null;
        }
        if (this.f14692OoOO0OoOO0 == null || (tryUnlockDramaModel = this.f14693OoOoOOoOoO) == null || TextUtils.isEmpty(tryUnlockDramaModel.button)) {
            return;
        }
        this.f14692OoOO0OoOO0.f14242O000oO000o.setText(this.f14693OoOoOOoOoO.button);
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    private void m12924o000oo000o() {
        this.f14692OoOO0OoOO0.f14249oOooooOooo.setVisibility(0);
        this.f14692OoOO0OoOO0.f14242O000oO000o.setText(this.f14693OoOoOOoOoO.button);
        this.f14692OoOO0OoOO0.f14245O0OOoO0OOo.setText(this.f14697Ooo0OOoo0O);
        this.f14692OoOO0OoOO0.f14244O0O0oO0O0o.setText(MySpannable.m12284O000oO000o().m12291O000oO000o(Html.fromHtml(this.f14693OoOoOOoOoO.title)).m12293oOOoooOOoo(15).m12291O000oO000o("\n\n").m12291O000oO000o(Html.fromHtml(this.f14693OoOoOOoOoO.desc)).m12293oOOoooOOoo(20).m12296oOooooOooo());
        ReelactDialogUnlockBinding reelactDialogUnlockBinding = this.f14692OoOO0OoOO0;
        viewClick(reelactDialogUnlockBinding.f14243O00ooO00oo, reelactDialogUnlockBinding.f14247oOoOoOoO, reelactDialogUnlockBinding.f14242O000oO000o);
        if (TextUtils.isEmpty(this.f14693OoOoOOoOoO.button2)) {
            this.f14692OoOO0OoOO0.f14243O00ooO00oo.setVisibility(8);
            this.f14692OoOO0OoOO0.f14247oOoOoOoO.setVisibility(0);
        } else {
            this.f14692OoOO0OoOO0.f14243O00ooO00oo.setVisibility(0);
            this.f14692OoOO0OoOO0.f14243O00ooO00oo.setText(this.f14693OoOoOOoOoO.button2);
            this.f14692OoOO0OoOO0.f14247oOoOoOoO.setVisibility(8);
        }
        m12925o000o000();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        this.f14692OoOO0OoOO0 = ReelactDialogUnlockBinding.m12479oOooOoOooO(getPopupImplView());
        O0Oo0O0Oo0.m2187oOooOoOooO().m2189O00ooO00oo();
        m12924o000oo000o();
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        m12923o000Oo000O();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_dialog_unlock;
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public void m12925o000o000() {
        final int i;
        TryUnlockDramaModel tryUnlockDramaModel = this.f14693OoOoOOoOoO;
        if (tryUnlockDramaModel == null || (i = tryUnlockDramaModel.btCountDownTime) <= 0) {
            return;
        }
        mo12205oOoOoOoO("DramaUnlockView", "startCountdown", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("countDownTime", i + "")}));
        if (this.f14694OoOooOoOoo == null) {
            this.f14694OoOooOoOoo = new O0O0oO0O0o();
        }
        this.f14694OoOooOoOoo.m2178O0O0oO0O0o(i, new O0O0oO0O0o.oOooOoOooO() { // from class: ooO0͐ooO0ࠡ͐.O0oOOŲO0oOOࢲŲ
            @Override // p103Oo00Oo00.O0O0oO0O0o.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo2182oOooOoOooO(long j) {
                this.f18680oOooOoOooO.m12922o0000o0000(i, j);
            }
        });
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onAppStateEvent(YingyongStateEvent yingyongStateEvent) {
        O0O0oO0O0o o0O0oO0O0o = this.f14694OoOooOoOoo;
        if (o0O0oO0O0o != null) {
            if (yingyongStateEvent.isEnterBackground) {
                o0O0oO0O0o.m2176O000oO000o();
            } else {
                o0O0oO0O0o.m2177O00ooO00oo();
            }
        }
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        ReelactDialogUnlockBinding reelactDialogUnlockBinding = this.f14692OoOO0OoOO0;
        if (reelactDialogUnlockBinding == null || this.f14695OoOoOoOo == null) {
            return;
        }
        if (view == reelactDialogUnlockBinding.f14243O00ooO00oo || view == reelactDialogUnlockBinding.f14247oOoOoOoO) {
            mo12206oOooOoOooO("click", m.nnmm);
            CommonCallBack commonCallBack = this.f14696Ooo00Ooo00;
            if (commonCallBack != null) {
                commonCallBack.onResult(Boolean.FALSE);
            }
            mo11970O0oo0O0oo0();
            return;
        }
        if (view == reelactDialogUnlockBinding.f14242O000oO000o) {
            m12923o000Oo000O();
            if (this.f14693OoOoOOoOoO != null) {
                mo12206oOooOoOooO("unlock", "click");
            }
            CommonCallBack commonCallBack2 = this.f14696Ooo00Ooo00;
            if (commonCallBack2 != null) {
                commonCallBack2.onResult(Boolean.TRUE);
            }
            mo11970O0oo0O0oo0();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14692OoOO0OoOO0 = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }
}
