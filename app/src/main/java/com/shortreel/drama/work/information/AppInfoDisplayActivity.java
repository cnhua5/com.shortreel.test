package com.shortreel.drama.work.information;

import android.os.Bundle;
import android.view.View;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.span.MySpannable;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactActivityAppinfoDisplayBinding;
import java.lang.reflect.InvocationTargetException;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

/* loaded from: classes6.dex */
public class AppInfoDisplayActivity extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactActivityAppinfoDisplayBinding f14619O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f14620O0OOoO0OOo = false;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactActivityAppinfoDisplayBinding reelactActivityAppinfoDisplayBinding = this.f14619O0O0oO0O0o;
        if (reelactActivityAppinfoDisplayBinding == null) {
            return;
        }
        if (view == reelactActivityAppinfoDisplayBinding.f14161oOoOoOoO) {
            finish();
        } else if (view == reelactActivityAppinfoDisplayBinding.f14156O000oO000o) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this, "web", "https://int.dodotok.com/html/reelact/privacy-policy.html");
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        ReelactActivityAppinfoDisplayBinding reelactActivityAppinfoDisplayBindingM12450oOoOoOoO = ReelactActivityAppinfoDisplayBinding.m12450oOoOoOoO(getLayoutInflater());
        this.f14619O0O0oO0O0o = reelactActivityAppinfoDisplayBindingM12450oOoOoOoO;
        setContentView(reelactActivityAppinfoDisplayBindingM12450oOoOoOoO.getRoot());
        UiUtils.m12254oOooooOooo(this.f14619O0O0oO0O0o.f14159O0OOoO0OOo);
        ReelactActivityAppinfoDisplayBinding reelactActivityAppinfoDisplayBinding = this.f14619O0O0oO0O0o;
        viewClick(reelactActivityAppinfoDisplayBinding.f14161oOoOoOoO, reelactActivityAppinfoDisplayBinding.f14156O000oO000o);
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14619O0O0oO0O0o = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f14620O0OOoO0OOo) {
            return;
        }
        this.f14620O0OOoO0OOo = true;
        this.f14619O0O0oO0O0o.f14157O00ooO00oo.setText(String.format(getString(R$string.reelact_ver_name), "1.1.2.9.251112"));
        this.f14619O0O0oO0O0o.f14156O000oO000o.setText(MySpannable.m12284O000oO000o().m12291O000oO000o(getString(R$string.reelact_privacy_policy)).m12292O00ooO00oo().m12296oOooooOooo());
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
