package com.shortreel.drama.work.tixian;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.ItemDecoration.SpacesDecoration;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.drama.R$color;
import com.shortreel.drama.databinding.ReelactActivityTixianBinding;
import com.ss.ttvideoengine.log.VideoEventOneOutSync;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.Map;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p112Oo0OOo0O.oOOoooOOoo;
import p167OoooOooo.InterfaceC1450oOooOoOooO;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import p326ooo0ooo0.O0O0oO0O0o;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class TixianActivity extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactActivityTixianBinding f14733O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public GetMoneyInfoRes f14734O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public TixianInfoAdapter f14735O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f14736O0OooO0Ooo = true;

    /* renamed from: com.shortreel.drama.work.tixian.TixianActivity$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Callback {
        public oOooOoOooO() {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
            if (response.isSuccessful()) {
                TixianActivity.this.f14734O0OOoO0OOo = (GetMoneyInfoRes) response.body();
                TixianActivity.this.m13008O0oo0O0oo0();
                if (TixianActivity.this.f14735O0Oo0O0Oo0 != null) {
                    TixianActivity.this.f14735O0Oo0O0Oo0.submitList(TixianActivity.this.f14734O0OOoO0OOo.items);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public /* synthetic */ void m13007O0oOOO0oOO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        WithdrawConfigItem withdrawConfigItem = (WithdrawConfigItem) this.f14735O0Oo0O0Oo0.getItem(i);
        if (withdrawConfigItem == null) {
            return;
        }
        report("clickItem", "withdraw", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("money", withdrawConfigItem.rmbText)}));
        O0O0oO0O0o.m19173oOOoooOOoo(this, withdrawConfigItem.rmbText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m13008O0oo0O0oo0() {
        ReelactActivityTixianBinding reelactActivityTixianBinding;
        GetMoneyInfoRes getMoneyInfoRes = this.f14734O0OOoO0OOo;
        if (getMoneyInfoRes == null || (reelactActivityTixianBinding = this.f14733O0O0oO0O0o) == null) {
            return;
        }
        reelactActivityTixianBinding.f14184O00ooO00oo.setText(getMoneyInfoRes.money);
        this.f14733O0O0oO0O0o.f14185O0O0oO0O0o.setText(this.f14734O0OOoO0OOo.title0);
        if (TextUtils.isEmpty(this.f14734O0OOoO0OOo.note)) {
            this.f14733O0O0oO0O0o.f14186O0OOoO0OOo.setVisibility(8);
            this.f14733O0O0oO0O0o.f14190oOOoooOOoo.setVisibility(8);
        } else {
            this.f14733O0O0oO0O0o.f14190oOOoooOOoo.setVisibility(0);
            this.f14733O0O0oO0O0o.f14186O0OOoO0OOo.setVisibility(0);
            this.f14733O0O0oO0O0o.f14186O0OOoO0OOo.setText(this.f14734O0OOoO0OOo.note);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m13009O0oOoO0oOo() {
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4194O000oO000o("").enqueue(new oOooOoOooO());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactActivityTixianBinding reelactActivityTixianBinding = this.f14733O0O0oO0O0o;
        if (reelactActivityTixianBinding == null) {
            return;
        }
        if (view == reelactActivityTixianBinding.f14193oOooooOooo) {
            report("click", VideoEventOneOutSync.END_TYPE_FINISH, null);
            finish();
        } else {
            if (view == reelactActivityTixianBinding.f14186O0OOoO0OOo || view == reelactActivityTixianBinding.f14190oOOoooOOoo || view != reelactActivityTixianBinding.f14188O0OooO0Ooo) {
                return;
            }
            report("click", "withdrawHistory", null);
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this, "withdrawHistory", new Object[0]);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        ReelactActivityTixianBinding reelactActivityTixianBindingM12466oOoOoOoO = ReelactActivityTixianBinding.m12466oOoOoOoO(getLayoutInflater());
        this.f14733O0O0oO0O0o = reelactActivityTixianBindingM12466oOoOoOoO;
        setContentView(reelactActivityTixianBindingM12466oOoOoOoO.getRoot());
        UiUtils.m12254oOooooOooo(this.f14733O0O0oO0O0o.f14189O0o00O0o00);
        ReelactActivityTixianBinding reelactActivityTixianBinding = this.f14733O0O0oO0O0o;
        viewClick(reelactActivityTixianBinding.f14193oOooooOooo, reelactActivityTixianBinding.f14186O0OOoO0OOo, reelactActivityTixianBinding.f14190oOOoooOOoo, reelactActivityTixianBinding.f14188O0OooO0Ooo);
        TixianInfoAdapter tixianInfoAdapter = new TixianInfoAdapter();
        this.f14735O0Oo0O0Oo0 = tixianInfoAdapter;
        this.f14733O0O0oO0O0o.f14183O000oO000o.setAdapter(tixianInfoAdapter);
        SpacesDecoration spacesDecoration = new SpacesDecoration(this, 1, 0, 0);
        spacesDecoration.m12238O000oO000o(R$color.transparent_reelact, PhoneUtils.m12277oOooOoOooO(12.0f), 0.0f, 0.0f);
        this.f14733O0O0oO0O0o.f14183O000oO000o.addItemDecoration(spacesDecoration);
        this.f14735O0Oo0O0Oo0.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: ooo0͓ooo0ӓ͓.oOooOęoOooOၑę
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f19223oOooOoOooO.m13007O0oOOO0oOO(baseQuickAdapter, view, i);
            }
        });
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14733O0O0oO0O0o = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onResume();
        if (this.f14736O0OooO0Ooo) {
            this.f14736O0OooO0Ooo = false;
            m13009O0oOoO0oOo();
            StatusViewUtils.m12320oOOoooOOoo(this, false);
        }
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
