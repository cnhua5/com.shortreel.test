package com.shortreel.drama.work.tixian;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.Popup.CommonCenterPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactDialogTixianOneBinding;
import java.util.AbstractMap;
import java.util.Map;
import p112Oo0OOo0O.oOOoooOOoo;

/* loaded from: classes6.dex */
public class WithdrawOneDialog extends CommonCenterPopupView {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public String f14742OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public CommonCallBack f14743OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public ReelactDialogTixianOneBinding f14744OoO0OoO0;

    public WithdrawOneDialog(Context context, String str, CommonCallBack commonCallBack) {
        super(context);
        this.f14743OoO0oOoO0o = commonCallBack;
        this.f14742OoO0OOoO0O = str;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        ReelactDialogTixianOneBinding reelactDialogTixianOneBindingM12471oOooOoOooO = ReelactDialogTixianOneBinding.m12471oOooOoOooO(getPopupImplView());
        this.f14744OoO0OoO0 = reelactDialogTixianOneBindingM12471oOooOoOooO;
        viewClick(reelactDialogTixianOneBindingM12471oOooOoOooO.f14203O000oO000o, reelactDialogTixianOneBindingM12471oOooOoOooO.f14211oOooooOooo, reelactDialogTixianOneBindingM12471oOooOoOooO.f14209oOoOoOoO);
        int iM12188O00ooO00oo = MmKvManager.m12188O00ooO00oo("key_last_pay_way", -1);
        if (iM12188O00ooO00oo > -1) {
            this.f14744OoO0OoO0.f14208oOOoooOOoo.setImageDrawable(ContextCompat.getDrawable(getContext(), new TixianWayModel(iM12188O00ooO00oo).getResId()));
        }
        this.f14744OoO0OoO0.f14204O00ooO00oo.setText(getContext().getString(R$string.reelact_withdraw_dialog_1_desc, this.f14742OoO0OOoO0O));
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_dialog_tixian_one;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupWidth() {
        return PhoneUtils.m12274O00ooO00oo(getContext());
    }

    @Override // com.shortreel.base.util.Popup.CommonCenterPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        ReelactDialogTixianOneBinding reelactDialogTixianOneBinding = this.f14744OoO0OoO0;
        if (reelactDialogTixianOneBinding == null) {
            return;
        }
        if (view == reelactDialogTixianOneBinding.f14203O000oO000o) {
            String string = reelactDialogTixianOneBinding.f14205O0O0oO0O0o.getText().toString();
            mo12205oOoOoOoO("click", "tvBt", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("input", string)}));
            if (TextUtils.isEmpty(string)) {
                return;
            }
            CommonCallBack commonCallBack = this.f14743OoO0oOoO0o;
            if (commonCallBack != null) {
                commonCallBack.onResult(string);
            }
            mo11970O0oo0O0oo0();
            return;
        }
        if (view == reelactDialogTixianOneBinding.f14211oOooooOooo) {
            mo11970O0oo0O0oo0();
            mo12206oOooOoOooO("click", "back");
            CommonCallBack commonCallBack2 = this.f14743OoO0oOoO0o;
            if (commonCallBack2 != null) {
                commonCallBack2.onResult("back");
                return;
            }
            return;
        }
        if (view == reelactDialogTixianOneBinding.f14209oOoOoOoO) {
            mo12206oOooOoOooO("click", "close");
            mo11970O0oo0O0oo0();
            CommonCallBack commonCallBack3 = this.f14743OoO0oOoO0o;
            if (commonCallBack3 != null) {
                commonCallBack3.onResult("close");
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14744OoO0OoO0 = null;
    }
}
