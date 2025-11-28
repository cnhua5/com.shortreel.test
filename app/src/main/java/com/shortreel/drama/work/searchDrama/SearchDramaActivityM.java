package com.shortreel.drama.work.searchDrama;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.layoutmanager.QuickGridLayoutManager;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lxj.xpopup.util.KeyboardUtils;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.TextWatcherImpl;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.databinding.ReelactPageSearchBinding;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import com.shortreel.drama.work.homePage.HomeAdapter;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

/* loaded from: classes6.dex */
public class SearchDramaActivityM extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactPageSearchBinding f14720O0O0oO0O0o;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public SearchHistoryAdapter f14722O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public HotSearchDramaAdapter f14723O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public HomeAdapter f14724O0o00O0o00;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final String f14721O0OOoO0OOo = "key_search_history";

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public boolean f14725O0o0OO0o0O = false;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean f14726O0o0oO0o0o = true;

    /* renamed from: com.shortreel.drama.work.searchDrama.SearchDramaActivityM$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends TextWatcherImpl {
        public oOooOoOooO() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (SearchDramaActivityM.this.f14720O0O0oO0O0o != null) {
                if (TextUtils.isEmpty(editable)) {
                    SearchDramaActivityM.this.m12997OoO0oOoO0o(0);
                    SearchDramaActivityM.this.f14720O0O0oO0O0o.f14360O0O0oO0O0o.setVisibility(8);
                } else {
                    SearchDramaActivityM.this.m12997OoO0oOoO0o(1);
                    SearchDramaActivityM.this.f14720O0O0oO0O0o.f14360O0O0oO0O0o.setVisibility(0);
                }
            }
            SearchDramaActivityM.this.m12999OoOO0OoOO0();
        }
    }

    /* renamed from: com.shortreel.drama.work.searchDrama.SearchDramaActivityM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5517oOooooOooo extends TypeToken<List<String>> {
        public C5517oOooooOooo(SearchDramaActivityM searchDramaActivityM) {
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    private void m12987OoO0OOoO0O() {
        if (this.f14720O0O0oO0O0o == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        this.f14720O0O0oO0O0o.f14366O0o0oO0o0o.m12346O0o00O0o00(layoutParams);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final void m12988O0oooO0ooo() {
        if (this.f14720O0O0oO0O0o == null) {
            return;
        }
        String strM12190O0Oo0O0Oo0 = MmKvManager.m12190O0Oo0O0Oo0("key_search_history");
        List list = !TextUtils.isEmpty(strM12190O0Oo0O0Oo0) ? (List) new Gson().fromJson(strM12190O0Oo0O0Oo0, new C5517oOooooOooo(this)) : null;
        if (list == null || list.isEmpty()) {
            this.f14720O0O0oO0O0o.f14370oOOoooOOoo.setVisibility(8);
        } else {
            this.f14720O0O0oO0O0o.f14370oOOoooOOoo.setVisibility(0);
            this.f14722O0Oo0O0Oo0.submitList(list);
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m12989OOOoOOOo() {
        SearchHistoryAdapter searchHistoryAdapter = new SearchHistoryAdapter();
        this.f14722O0Oo0O0Oo0 = searchHistoryAdapter;
        searchHistoryAdapter.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: com.shortreel.drama.work.searchDrama.oOoOŞoOoO๓Ş
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f14729oOooOoOooO.m12992Oo00oOo00o(baseQuickAdapter, view, i);
            }
        });
        this.f14720O0O0oO0O0o.f14363O0OooO0Ooo.setAdapter(this.f14722O0Oo0O0Oo0);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this);
        flexboxLayoutManager.m10268o00O0o00O0(0);
        flexboxLayoutManager.m10269o00OOo00OO(0);
        flexboxLayoutManager.m10271o00Oo00O(1);
        flexboxLayoutManager.m10266o000oo000o(4);
        this.f14720O0O0oO0O0o.f14363O0OooO0Ooo.setLayoutManager(flexboxLayoutManager);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m12990OOo0OOo0() {
        HotSearchDramaAdapter hotSearchDramaAdapter = new HotSearchDramaAdapter();
        this.f14723O0OooO0Ooo = hotSearchDramaAdapter;
        this.f14720O0O0oO0O0o.f14364O0o00O0o00.setAdapter(hotSearchDramaAdapter);
        this.f14723O0OooO0Ooo.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: com.shortreel.drama.work.searchDrama.O000oŠO000o͗Š
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f14718oOooOoOooO.m12993Oo0OOOo0OO(baseQuickAdapter, view, i);
            }
        });
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(7.0f), true);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14720O0O0oO0O0o.f14364O0o00O0o00.addItemDecoration(gridItemDecoration);
        oOOoooOOoo.m12727O0Oo0O0Oo0(6, new CommonCallBack() { // from class: com.shortreel.drama.work.searchDrama.O00ooťO00ooӂť
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f14719oOooOoOooO.m12994Oo0OoOo0Oo((List) obj);
            }
        });
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m12991OOoOOOoO() {
        this.f14720O0O0oO0O0o.f14365O0o0OO0o0O.setLayoutManager(new QuickGridLayoutManager(this, 3));
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(5.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14720O0O0oO0O0o.f14365O0o0OO0o0O.addItemDecoration(gridItemDecoration);
        HomeAdapter homeAdapter = new HomeAdapter(true);
        this.f14724O0o00O0o00 = homeAdapter;
        homeAdapter.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: com.shortreel.drama.work.searchDrama.oOOooşoOOooವş
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f14728oOooOoOooO.m12995Oo0o0Oo0o0(baseQuickAdapter, view, i);
            }
        });
        this.f14720O0O0oO0O0o.f14365O0o0OO0o0O.setAdapter(this.f14724O0o00O0o00);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final /* synthetic */ void m12992Oo00oOo00o(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String str = (String) baseQuickAdapter.getItem(i);
        if (this.f14720O0O0oO0O0o != null && !TextUtils.isEmpty(str)) {
            this.f14725O0o0OO0o0O = true;
            this.f14720O0O0oO0O0o.f14371oOoOoOoO.setText(str);
            this.f14720O0O0oO0O0o.f14371oOoOoOoO.setSelection(str.length());
        }
        report("clickItem", "history", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("searchKey", str + ""));
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final /* synthetic */ void m12993Oo0OOOo0OO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ShortPlay shortPlay = (ShortPlay) baseQuickAdapter.getItem(i);
        if (shortPlay != null) {
            report("clickItem", "hot", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("title", OOo0OOo0.m10720O000oO000o(shortPlay.title), "id", OOo0OOo0.m10720O000oO000o(shortPlay.id + "")));
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this, "startPlayDrama", shortPlay);
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final /* synthetic */ void m12994Oo0OoOo0Oo(List list) {
        if (this.f14720O0O0oO0O0o == null || list == null || list.isEmpty()) {
            return;
        }
        this.f14723O0OooO0Ooo.submitList(list);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final /* synthetic */ void m12995Oo0o0Oo0o0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ShortPlay shortPlay = (ShortPlay) this.f14724O0o00O0o00.getItem(i);
        if (shortPlay != null) {
            report("clickItem", "searchList", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("title", OOo0OOo0.m10720O000oO000o(shortPlay.title), "id", OOo0OOo0.m10720O000oO000o(shortPlay.id + "")));
            AbstractC6497oOooooOooo.m17938oOoOoOoO(this, "startPlayDrama", shortPlay);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final /* synthetic */ boolean m12996Oo0oOOo0oO(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        this.f14725O0o0OO0o0O = true;
        m12999OoOO0OoOO0();
        return true;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m12997OoO0oOoO0o(int i) {
        ReelactPageSearchBinding reelactPageSearchBinding = this.f14720O0O0oO0O0o;
        if (reelactPageSearchBinding == null) {
            return;
        }
        if (i == 0) {
            m12988O0oooO0ooo();
            this.f14720O0O0oO0O0o.f14366O0o0oO0o0o.setVisibility(8);
            this.f14724O0o00O0o00.submitList(null);
            this.f14720O0O0oO0O0o.f14358O000oO000o.setVisibility(0);
            return;
        }
        if (i == 1) {
            reelactPageSearchBinding.f14370oOOoooOOoo.setVisibility(8);
            this.f14720O0O0oO0O0o.f14358O000oO000o.setVisibility(8);
            this.f14720O0O0oO0O0o.f14366O0o0oO0o0o.setVisibility(0);
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final /* synthetic */ void m12998OoO0OoO0(String str, List list) {
        if (this.f14720O0O0oO0O0o == null) {
            return;
        }
        if (list == null || list.isEmpty()) {
            report("searchResult", "fail", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("searchKey", str + "")}));
            this.f14720O0O0oO0O0o.f14366O0o0oO0o0o.m12341O000oO000o();
            return;
        }
        report("searchResult", "success", p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("searchKey", str + "")}));
        this.f14720O0O0oO0O0o.f14366O0o0oO0o0o.m12349oOoOoOoO();
        this.f14724O0o00O0o00.submitList(list);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m12999OoOO0OoOO0() {
        ReelactPageSearchBinding reelactPageSearchBinding = this.f14720O0O0oO0O0o;
        if (reelactPageSearchBinding == null) {
            return;
        }
        final String string = reelactPageSearchBinding.f14371oOoOoOoO.getText().toString();
        if (TextUtils.isEmpty(string)) {
            this.f14720O0O0oO0O0o.f14366O0o0oO0o0o.m12341O000oO000o();
            return;
        }
        m12987OoO0OOoO0O();
        if (this.f14725O0o0OO0o0O) {
            KeyboardUtils.m12053oOoOoOoO(this.f14720O0O0oO0O0o.f14371oOoOoOoO);
            List arrayList = new ArrayList(this.f14722O0Oo0O0Oo0.m7028OOoOOOoO());
            arrayList.remove(string);
            arrayList.add(0, string);
            if (arrayList.size() > 15) {
                arrayList = arrayList.subList(0, 15);
            }
            MmKvManager.m12196O0oOOO0oOO("key_search_history", new Gson().toJson(arrayList));
            this.f14725O0o0OO0o0O = false;
        }
        oOOoooOOoo.m12751OoOoOoOo(string, new CommonCallBack() { // from class: com.shortreel.drama.work.searchDrama.oOooOęoOooOၑę
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f14730oOooOoOooO.m12998OoO0OoO0(string, (List) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactPageSearchBinding reelactPageSearchBinding = this.f14720O0O0oO0O0o;
        if (reelactPageSearchBinding == null) {
            return;
        }
        if (view == reelactPageSearchBinding.f14359O00ooO00oo) {
            report("click", "back", null);
            finish();
            return;
        }
        if (view == reelactPageSearchBinding.f14360O0O0oO0O0o) {
            reelactPageSearchBinding.f14371oOoOoOoO.setText("");
            m12997OoO0oOoO0o(0);
            report("click", "deleteInput", null);
            p198o0O0o0O0.oOooOoOooO.m16864oOOoooOOoo(this, "SearchActivity", "deleteInput", null);
            return;
        }
        if (view == reelactPageSearchBinding.f14362O0Oo0O0Oo0) {
            report("click", "imgSearch", null);
            this.f14725O0o0OO0o0O = true;
            m12999OoOO0OoOO0();
        } else if (view == reelactPageSearchBinding.f14361O0OOoO0OOo) {
            report("click", "deleteHistory", null);
            p198o0O0o0O0.oOooOoOooO.m16864oOOoooOOoo(this, "SearchActivity", "deleteHistory", null);
            MmKvManager.m12197O0oOoO0oOo("key_search_history");
            m12988O0oooO0ooo();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        ReelactPageSearchBinding reelactPageSearchBindingM12527oOoOoOoO = ReelactPageSearchBinding.m12527oOoOoOoO(getLayoutInflater());
        this.f14720O0O0oO0O0o = reelactPageSearchBindingM12527oOoOoOoO;
        setContentView(reelactPageSearchBindingM12527oOoOoOoO.getRoot());
        UiUtils.m12254oOooooOooo(this.f14720O0O0oO0O0o.f14369O0oOoO0oOo);
        ReelactPageSearchBinding reelactPageSearchBinding = this.f14720O0O0oO0O0o;
        viewClick(reelactPageSearchBinding.f14359O00ooO00oo, reelactPageSearchBinding.f14360O0O0oO0O0o, reelactPageSearchBinding.f14362O0Oo0O0Oo0, reelactPageSearchBinding.f14361O0OOoO0OOo);
        m12989OOOoOOOo();
        m12990OOo0OOo0();
        m12991OOoOOOoO();
        m12997OoO0oOoO0o(0);
        this.f14720O0O0oO0O0o.f14371oOoOoOoO.addTextChangedListener(new oOooOoOooO());
        this.f14720O0O0oO0O0o.f14371oOoOoOoO.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.shortreel.drama.work.searchDrama.oOoooĚoOoooюĚ
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f14732oOOoooOOoo.m12996Oo0oOOo0oO(textView, i, keyEvent);
            }
        });
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14720O0O0oO0O0o = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f14726O0o0oO0o0o) {
            this.f14726O0o0oO0o0o = false;
        }
        p198o0O0o0O0.oOooOoOooO.m16864oOOoooOOoo(this, "SearchActivity", "onResume", null);
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
