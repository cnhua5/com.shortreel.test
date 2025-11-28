package com.shortreel.drama.work.tixian;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.Popup.CommonCenterPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactDialogTixianWayBinding;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Map;
import p112Oo0OOo0O.oOOoooOOoo;

/* loaded from: classes6.dex */
public class TixianWayDialog extends CommonCenterPopupView {

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public CommonCallBack f14739OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public TixianWayAdapter f14740OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public ReelactDialogTixianWayBinding f14741OoO0OoO0;

    public TixianWayDialog(Context context, CommonCallBack commonCallBack) {
        super(context);
        this.f14739OoO0OOoO0O = commonCallBack;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public /* synthetic */ void m13017o0000o0000(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.f14740OoO0oOoO0o.m13015o0000o0000(i);
        if (i >= this.f14740OoO0oOoO0o.getItemCount() || this.f14740OoO0oOoO0o.getItem(i) == null) {
            return;
        }
        mo12205oOoOoOoO("clickItem", "payWay", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("way", ((TixianWayModel) this.f14740OoO0oOoO0o.getItem(i)).way + "")}));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        this.f14741OoO0OoO0 = ReelactDialogTixianWayBinding.m12475oOooOoOooO(getPopupImplView());
        this.f14740OoO0oOoO0o = new TixianWayAdapter();
        int iM12188O00ooO00oo = MmKvManager.m12188O00ooO00oo("key_last_pay_way", -1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TixianWayModel(0));
        arrayList.add(new TixianWayModel(1));
        arrayList.add(new TixianWayModel(2));
        arrayList.add(new TixianWayModel(3));
        arrayList.add(new TixianWayModel(4));
        arrayList.add(new TixianWayModel(5));
        arrayList.add(new TixianWayModel(6));
        arrayList.add(new TixianWayModel(7));
        arrayList.add(new TixianWayModel(8));
        if (iM12188O00ooO00oo == -1) {
            iM12188O00ooO00oo = 0;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            if (i == iM12188O00ooO00oo) {
                ((TixianWayModel) arrayList.get(i)).isSelect = true;
                break;
            }
            i++;
        }
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(8.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14741OoO0OoO0.f14229oOoOoOoO.addItemDecoration(gridItemDecoration);
        this.f14741OoO0OoO0.f14229oOoOoOoO.setAdapter(this.f14740OoO0oOoO0o);
        this.f14740OoO0oOoO0o.submitList(arrayList);
        this.f14740OoO0oOoO0o.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: ooo0͓ooo0ӓ͓.oOoooĚoOoooюĚ
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                this.f19224oOooOoOooO.m13017o0000o0000(baseQuickAdapter, view, i2);
            }
        });
        ReelactDialogTixianWayBinding reelactDialogTixianWayBinding = this.f14741OoO0OoO0;
        viewClick(reelactDialogTixianWayBinding.f14228oOOoooOOoo, reelactDialogTixianWayBinding.f14231oOooooOooo);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_dialog_tixian_way;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupWidth() {
        return PhoneUtils.m12274O00ooO00oo(getContext());
    }

    @Override // com.shortreel.base.util.Popup.CommonCenterPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        TixianWayModel tixianWayModel;
        super.onClick(view);
        ReelactDialogTixianWayBinding reelactDialogTixianWayBinding = this.f14741OoO0OoO0;
        if (reelactDialogTixianWayBinding == null) {
            return;
        }
        if (view != reelactDialogTixianWayBinding.f14228oOOoooOOoo) {
            if (view == reelactDialogTixianWayBinding.f14231oOooooOooo) {
                mo11970O0oo0O0oo0();
                mo12206oOooOoOooO("click", "close");
                CommonCallBack commonCallBack = this.f14739OoO0OOoO0O;
                if (commonCallBack != null) {
                    commonCallBack.onResult(Boolean.FALSE);
                    return;
                }
                return;
            }
            return;
        }
        TixianWayAdapter tixianWayAdapter = this.f14740OoO0oOoO0o;
        if (tixianWayAdapter != null && (tixianWayModel = (TixianWayModel) tixianWayAdapter.getItem(tixianWayAdapter.m13014OoooOooo())) != null) {
            MmKvManager.m12194O0o0oO0o0o("key_last_pay_way", tixianWayModel.way);
        }
        mo12206oOooOoOooO("click", "tvBt");
        mo11970O0oo0O0oo0();
        CommonCallBack commonCallBack2 = this.f14739OoO0OOoO0O;
        if (commonCallBack2 != null) {
            commonCallBack2.onResult(Boolean.TRUE);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14741OoO0OoO0 = null;
    }
}
