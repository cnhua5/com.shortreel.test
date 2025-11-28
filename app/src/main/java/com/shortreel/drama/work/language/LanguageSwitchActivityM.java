package com.shortreel.drama.work.language;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.camera.core.AbstractC1616O0o0OO0o0O;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.drama.R$anim;
import com.shortreel.drama.databinding.ReelactPageLanguageBinding;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import com.shortreel.drama.work.mainP.MainPageActivityM;
import com.thinkup.expressad.video.dynview.o.o;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p123Oo0oOo0o.oOooOoOooO;
import p219o0o0o0o0.O00ooO00oo;
import p219o0o0o0o0.O0O0oO0O0o;
import p281oOoOoOoO.AbstractC6540oOooooOooo;

/* loaded from: classes6.dex */
public class LanguageSwitchActivityM extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactPageLanguageBinding f14622O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public LanguageAdapter f14623O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public String[] f14624O0Oo0O0Oo0 = {o.no0, "es", "id", o.mnm, o.n00, "th", "vi", "pt", "zh_hans", "zh_hant"};

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f14625O0OooO0Ooo = false;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m12811O0o00O0o00(String str) {
        str.getClass();
        Locale localeM18216oOoOoOoO = !str.equals("zh_hans") ? !str.equals("zh_hant") ? AbstractC6540oOooooOooo.m18216oOoOoOoO(str) : O00ooO00oo.m17076oOoOoOoO() : O00ooO00oo.m17078oOooooOooo();
        if (localeM18216oOoOoOoO != null) {
            boolean zM17084O0OooO0Ooo = O0O0oO0O0o.m17084O0OooO0Ooo(this, localeM18216oOoOoOoO);
            oOooOoOooO.m2796Oo0o0Oo0o0(this);
            oOOoooOOoo.m12750OoOoOOoOoO(this);
            if (zM17084O0OooO0Ooo) {
                Intent intent = new Intent(this, (Class<?>) MainPageActivityM.class);
                intent.addFlags(268468224);
                startActivity(intent);
                overridePendingTransition(R$anim.activity_reelact_animate_in_x, R$anim.activity_reelact_animate_out_y);
                finish();
            }
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final /* synthetic */ void m12812O0o0OO0o0O(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        m12811O0o00O0o00((String) this.f14623O0OOoO0OOo.getItem(i));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactPageLanguageBinding reelactPageLanguageBinding = this.f14622O0O0oO0O0o;
        if (reelactPageLanguageBinding != null && view == reelactPageLanguageBinding.f14346oOooooOooo) {
            finish();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        ReelactPageLanguageBinding reelactPageLanguageBindingM12519oOoOoOoO = ReelactPageLanguageBinding.m12519oOoOoOoO(getLayoutInflater());
        this.f14622O0O0oO0O0o = reelactPageLanguageBindingM12519oOoOoOoO;
        setContentView(reelactPageLanguageBindingM12519oOoOoOoO.getRoot());
        UiUtils.m12254oOooooOooo(this.f14622O0O0oO0O0o.f14342O00ooO00oo);
        viewClick(this.f14622O0O0oO0O0o.f14346oOooooOooo);
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14622O0O0oO0O0o = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f14625O0OooO0Ooo) {
            return;
        }
        this.f14625O0OooO0Ooo = true;
        LanguageAdapter languageAdapter = new LanguageAdapter(this);
        this.f14623O0OOoO0OOo = languageAdapter;
        languageAdapter.submitList(AbstractC1616O0o0OO0o0O.m4473oOooOoOooO(this.f14624O0Oo0O0Oo0));
        this.f14622O0O0oO0O0o.f14344oOoOoOoO.setAdapter(this.f14623O0OOoO0OOo);
        this.f14623O0OOoO0OOo.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: oOoO͉oOoO̘͉.oOooOęoOooOၑę
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f18305oOooOoOooO.m12812O0o0OO0o0O(baseQuickAdapter, view, i);
            }
        });
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
