package com.shortreel.drama.work.mainP;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.O0Oo0O0Oo0;
import com.google.common.base.OOo0OOo0;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.view.HomeTabView;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactPageMainBinding;
import com.shortreel.drama.work.CoreApplication;
import com.shortreel.drama.work.deeplink.DkEvent;
import com.shortreel.drama.work.dramaU.ReelsModel;
import com.shortreel.drama.work.homePage.HomePageFFragmentM;
import com.shortreel.drama.work.mine.MineFFragmentM;
import com.shortreel.drama.work.recommend.RecommendFFragmentM;
import com.shortreel.drama.work.renwu.HomeRenwuFFragmentFragment;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p112Oo0OOo0O.oOOoooOOoo;
import p147Ooo0OOoo0O.C1339O0OooO0Ooo;
import p147Ooo0OOoo0O.OoOoOOoOoO;
import p198o0O0o0O0.oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p228o0oOo0oO.AbstractC6434oOooooOooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import p246oO0OoO0O.oOoOoOoO;
import p253oOO00oOO00.AbstractC6509O0oOoO0oOo;

/* loaded from: classes6.dex */
public class MainPageActivityM extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public ReelactPageMainBinding f14626O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public List f14627O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean f14628O0Oo0O0Oo0 = false;

    /* renamed from: O0OooūO0Oooېū */
    public String f14629O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public List f14630O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public FragmentManager f14631O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public int f14632O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public long f14633O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public ReelsModel f14634O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public boolean f14635O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public DkEvent f14636O0oo0O0oo0;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m12815O0o0OO0o0O() {
        DkEvent dkEvent = this.f14636O0oo0O0oo0;
        if (dkEvent == null || !this.f14635O0oOoO0oOo) {
            return;
        }
        oOooOoOooO.m16865oOoOoOoO(this, "deepLink", "onDeepLinkEvent", dkEvent.action, null);
        this.f14636O0oo0O0oo0 = null;
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final void m12816O0o0oO0o0o(List list) {
        boolean z = false;
        boolean z2 = (list == null || this.f14627O0OOoO0OOo == null || list.size() != this.f14627O0OOoO0OOo.size()) ? false : true;
        if (z2) {
            for (int i = 0; i < list.size(); i++) {
                TabModel tabModel = (TabModel) list.get(i);
                TabModel tabModel2 = (TabModel) this.f14627O0OOoO0OOo.get(i);
                if (!TextUtils.equals(tabModel.type, tabModel2.type) || tabModel.isDefault != tabModel2.isDefault || !TextUtils.equals(tabModel.bottomTabColor, tabModel2.bottomTabColor)) {
                    break;
                }
            }
            z = z2;
        } else {
            z = z2;
        }
        if (z) {
            return;
        }
        BaseLog.m12271oOooooOooo("refresh bottom tab");
        m12820O0oo0O0oo0();
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final void m12817O0oO0O0oO0() {
        if (System.currentTimeMillis() - this.f14633O0oO0O0oO0 <= 2000) {
            finish();
        } else {
            AbstractC6509O0oOoO0oOo.m17989O0Oo0O0Oo0(getString(R$string.reelact_click_back_tip));
            this.f14633O0oO0O0oO0 = System.currentTimeMillis();
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m12818O0oOOO0oOO(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f14629O0OooO0Ooo = str;
        m12822O0ooO0oo();
        Fragment fragmentFindFragmentByTag = this.f14631O0o0OO0o0O.findFragmentByTag(str);
        if (fragmentFindFragmentByTag == null) {
            str.getClass();
            switch (str) {
                case "my":
                    fragmentFindFragmentByTag = new MineFFragmentM();
                    break;
                case "home":
                    fragmentFindFragmentByTag = new HomePageFFragmentM();
                    break;
                case "task":
                    fragmentFindFragmentByTag = new HomeRenwuFFragmentFragment();
                    break;
                case "recommend":
                    fragmentFindFragmentByTag = new RecommendFFragmentM();
                    break;
            }
        }
        if (fragmentFindFragmentByTag == null) {
            return;
        }
        m12207O0OOoO0OOo(fragmentFindFragmentByTag, this.f14626O0O0oO0O0o.f14355oOoOoOoO.getId(), str);
        m12819O0oOoO0oOo(fragmentFindFragmentByTag);
        TabModel tabModel = null;
        for (HomeTabView homeTabView : this.f14630O0o00O0o00) {
            TabModel tabModel2 = (TabModel) homeTabView.getTag();
            if (tabModel2 != null) {
                boolean zEquals = TextUtils.equals(tabModel2.type, str);
                if (zEquals) {
                    tabModel = tabModel2;
                }
                homeTabView.setSelect(zEquals);
            }
        }
        if (tabModel == null || TextUtils.isEmpty(tabModel.bottomTabColor)) {
            this.f14626O0O0oO0O0o.f14350O0OOoO0OOo.setVisibility(0);
        } else {
            Color.parseColor(tabModel.bottomTabColor);
            this.f14626O0O0oO0O0o.f14350O0OOoO0OOo.setVisibility(8);
        }
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m12819O0oOoO0oOo(Fragment fragment) {
        m12822O0ooO0oo();
        FragmentTransaction fragmentTransactionBeginTransaction = this.f14631O0o0OO0o0O.beginTransaction();
        for (Fragment fragment2 : this.f14631O0o0OO0o0O.getFragments()) {
            if (fragment2 != fragment) {
                fragmentTransactionBeginTransaction.hide(fragment2);
            }
        }
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:70:0x004c  */
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m12820O0oo0O0oo0() {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shortreel.drama.work.mainP.MainPageActivityM.m12820O0oo0O0oo0():void");
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final /* synthetic */ void m12821O0oooO0ooo(View view) {
        TabModel tabModel = (TabModel) view.getTag();
        if (tabModel == null) {
            return;
        }
        report(tabModel.type, "clickBottom", null);
        m12818O0oOOO0oOO(tabModel.type);
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final void m12822O0ooO0oo() {
        if (this.f14631O0o0OO0o0O == null) {
            this.f14631O0o0OO0o0O = getSupportFragmentManager();
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public final /* synthetic */ void m12823OOOoOOOo(List list) {
        if (this.f14626O0O0oO0O0o == null) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            m12824OOo0OOo0((ReelsModel) list.get(0));
        } else {
            this.f14634O0oOOO0oOO = null;
            this.f14626O0O0oO0O0o.f14357oOooooOooo.setVisibility(8);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final void m12824OOo0OOo0(ReelsModel reelsModel) {
        if (this.f14626O0O0oO0O0o == null || reelsModel == null) {
            return;
        }
        ReelsModel reelsModel2 = this.f14634O0oOOO0oOO;
        if (reelsModel2 != null && reelsModel2.id == reelsModel.id) {
            report("mainShowHistory", "noNeedShow", null);
            return;
        }
        report("mainShowHistory", "Show", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("title", OOo0OOo0.m10720O000oO000o(reelsModel.shortPlay.title)), new AbstractMap.SimpleEntry("id", reelsModel.id + "")}));
        this.f14634O0oOOO0oOO = reelsModel;
        ((O0Oo0O0Oo0) ComponentCallbacks2C2758oOooooOooo.m6899OOoOOOoO(this).m6733O0oo0O0oo0(reelsModel.shortPlay.coverImage).m15965o0OOOo0OOO(new C1339O0OooO0Ooo(), new OoOoOOoOoO(PhoneUtils.m12277oOooOoOooO(4.0f)))).m6718o0ooo0oo(this.f14626O0O0oO0O0o.f14348O00ooO00oo);
        this.f14626O0O0oO0O0o.f14352O0OooO0Ooo.setText(reelsModel.shortPlay.title);
        this.f14626O0O0oO0O0o.f14353O0o00O0o00.setText(String.format(getString(R$string.reelact_play_pisotion_all), Integer.valueOf(reelsModel.playPosition), Integer.valueOf(reelsModel.shortPlay.total)));
        this.f14626O0O0oO0O0o.f14357oOooooOooo.setVisibility(0);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onActionEvent(oOoOoOoO oooooooo) {
        if (oooooooo == null || TextUtils.isEmpty(oooooooo.f18019oOooOoOooO)) {
            return;
        }
        m12818O0oOOO0oOO(oooooooo.f18019oOooOoOooO);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CardView cardView;
        ReelactPageMainBinding reelactPageMainBinding = this.f14626O0O0oO0O0o;
        if (reelactPageMainBinding == null || view == (cardView = reelactPageMainBinding.f14357oOooooOooo)) {
            return;
        }
        if (view == reelactPageMainBinding.f14351O0Oo0O0Oo0) {
            cardView.setVisibility(8);
            if (this.f14634O0oOOO0oOO != null) {
                report("click", "continuePlay", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("id", this.f14634O0oOOO0oOO.id + ""), new AbstractMap.SimpleEntry("title", OOo0OOo0.m10720O000oO000o(this.f14634O0oOOO0oOO.shortPlay.title))}));
                ReelsModel reelsModel = this.f14634O0oOOO0oOO;
                AbstractC6497oOooooOooo.m17938oOoOoOoO(this, "startPlayDrama", reelsModel.shortPlay, Integer.valueOf(reelsModel.playPosition));
                return;
            }
            return;
        }
        if (view == reelactPageMainBinding.f14347O000oO000o) {
            cardView.setVisibility(8);
            if (this.f14634O0oOOO0oOO != null) {
                report("click", "continuePlayClose", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("id", this.f14634O0oOOO0oOO.id + ""), new AbstractMap.SimpleEntry("title", OOo0OOo0.m10720O000oO000o(this.f14634O0oOOO0oOO.shortPlay.title))}));
            }
        }
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onConfigEvent(p228o0oOo0oO.oOoOoOoO oooooooo) {
        if (oooooooo.f17546oOooOoOooO) {
            BaseLog.m12271oOooooOooo("mainActivity get config event");
            m12816O0o0oO0o0o(AbstractC6434oOooooOooo.m17322O0OooO0Ooo().tabsV2);
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        ReelactPageMainBinding reelactPageMainBindingM12523oOoOoOoO = ReelactPageMainBinding.m12523oOoOoOoO(getLayoutInflater());
        this.f14626O0O0oO0O0o = reelactPageMainBindingM12523oOoOoOoO;
        setContentView(reelactPageMainBindingM12523oOoOoOoO.getRoot());
        ReelactPageMainBinding reelactPageMainBinding = this.f14626O0O0oO0O0o;
        viewClick(reelactPageMainBinding.f14357oOooooOooo, reelactPageMainBinding.f14351O0Oo0O0Oo0, reelactPageMainBinding.f14347O000oO000o);
    }

    @InterfaceC6379O0o0OO0o0O(sticky = true, threadMode = ThreadMode.MAIN)
    public void onDeepLinkEvent(DkEvent dkEvent) {
        this.f14636O0oo0O0oo0 = dkEvent;
        p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m17003O0oooO0ooo(dkEvent);
        m12815O0o0OO0o0O();
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14626O0O0oO0O0o = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onHistoryBarEvent(HistoryBarEvent historyBarEvent) {
        ReelactPageMainBinding reelactPageMainBinding = this.f14626O0O0oO0O0o;
        if (reelactPageMainBinding == null) {
            return;
        }
        if (historyBarEvent.show) {
            reelactPageMainBinding.f14357oOooooOooo.setVisibility(0);
        } else {
            reelactPageMainBinding.f14357oOooooOooo.setVisibility(8);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        m12817O0oO0O0oO0();
        return true;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.f14628O0Oo0O0Oo0) {
            this.f14628O0Oo0O0Oo0 = true;
            this.f14632O0o0oO0o0o = ContextCompat.getColor(this, R$color.white_reelact_);
            m12820O0oo0O0oo0();
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12735O0oo0O0oo0(CoreApplication.get());
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12729O0o00O0o00(new CommonCallBack() { // from class: oOoo͊oOooદ͊.oOoooĚoOoooюĚ
                @Override // com.shortreel.base.util.utils.CommonCallBack
                public final void onResult(Object obj) {
                    this.f18385oOooOoOooO.m12823OOOoOOOo((List) obj);
                }
            });
            p264oOOOoOOO.oOooOoOooO.m18079oOooOoOooO(p264oOOOoOOO.oOooOoOooO.f18161oOooooOooo);
            p103Oo00Oo00.O0Oo0O0Oo0.m2187oOooOoOooO().m2192oOooooOooo(this);
        }
        if (AbstractC6434oOooooOooo.m17322O0OooO0Ooo().configHasComplete) {
            return;
        }
        BaseLog.m12271oOooooOooo("retry init config");
        AbstractC6434oOooooOooo.m17326O0oO0O0oO0();
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
