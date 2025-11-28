package com.shortreel.drama.work.historyRecord;

import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.QuickAdapterHelper;
import com.chad.library.adapter4.loadState.LoadState;
import com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter;
import com.shortreel.base.util.basic.MCommonActivity;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ItemDecoration.SpacesDecoration;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.drama.R$color;
import com.shortreel.drama.databinding.ReelactActivityPlaybackHistoryBinding;
import com.shortreel.drama.work.dramaU.ReelsModel;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;

/* loaded from: classes6.dex */
public class PlaybackHistoryActivity extends MCommonActivity implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public ReelactActivityPlaybackHistoryBinding f14588O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public HistoryRecordAdapter f14589O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public QuickAdapterHelper f14590O0Oo0O0Oo0;

    /* renamed from: com.shortreel.drama.work.historyRecord.PlaybackHistoryActivity$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements TrailingLoadStateAdapter.OnTrailingListener {
        public oOooOoOooO(PlaybackHistoryActivity playbackHistoryActivity) {
        }

        @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo7118oOoOoOoO() {
        }

        @Override // com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter.OnTrailingListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo7119oOooOoOooO() {
        }
    }

    /* renamed from: com.shortreel.drama.work.historyRecord.PlaybackHistoryActivity$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5508oOooooOooo implements PSSDK.FeedListResultListener {
        public C5508oOooooOooo() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty()) {
                return;
            }
            AbstractC6497oOooooOooo.m17938oOoOoOoO(PlaybackHistoryActivity.this, "startPlayDrama", feedListLoadResult.dataList.get(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public /* synthetic */ void m12772O0o0oO0o0o(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ReelsModel reelsModel = (ReelsModel) baseQuickAdapter.getItem(i);
        if (reelsModel != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(reelsModel.id));
            oOOoooOOoo.m12749OoOO0OoOO0(arrayList, new C5508oOooooOooo());
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final /* synthetic */ void m12773O0o0OO0o0O(List list) {
        this.f14589O0OOoO0OOo.submitList(list);
        this.f14590O0Oo0O0Oo0.m7051O00ooO00oo(new LoadState.NotLoading(true));
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m12774O0oO0O0oO0() {
        oOOoooOOoo.m12729O0o00O0o00(new CommonCallBack() { // from class: oOOo͇oOOoȔ͇.oOooOęoOooOၑę
            @Override // com.shortreel.base.util.utils.CommonCallBack
            public final void onResult(Object obj) {
                this.f18180oOooOoOooO.m12773O0o0OO0o0O((List) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactActivityPlaybackHistoryBinding reelactActivityPlaybackHistoryBinding = this.f14588O0O0oO0O0o;
        if (reelactActivityPlaybackHistoryBinding != null && view == reelactActivityPlaybackHistoryBinding.f14182oOooooOooo) {
            finish();
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onCreate(bundle);
        ReelactActivityPlaybackHistoryBinding reelactActivityPlaybackHistoryBindingM12462oOoOoOoO = ReelactActivityPlaybackHistoryBinding.m12462oOoOoOoO(getLayoutInflater());
        this.f14588O0O0oO0O0o = reelactActivityPlaybackHistoryBindingM12462oOoOoOoO;
        setContentView(reelactActivityPlaybackHistoryBindingM12462oOoOoOoO.getRoot());
        UiUtils.m12254oOooooOooo(this.f14588O0O0oO0O0o.f14178O000oO000o);
        StatusViewUtils.m12320oOOoooOOoo(this, true);
        HistoryRecordAdapter historyRecordAdapter = new HistoryRecordAdapter();
        this.f14589O0OOoO0OOo = historyRecordAdapter;
        QuickAdapterHelper quickAdapterHelperM7057oOooOoOooO = new QuickAdapterHelper.Builder(historyRecordAdapter).m7056oOoOoOoO(new oOooOoOooO(this)).m7057oOooOoOooO();
        this.f14590O0Oo0O0Oo0 = quickAdapterHelperM7057oOooOoOooO;
        this.f14588O0O0oO0O0o.f14180oOoOoOoO.setAdapter(quickAdapterHelperM7057oOooOoOooO.getMAdapter());
        SpacesDecoration spacesDecoration = new SpacesDecoration(this, 1);
        spacesDecoration.m12238O000oO000o(R$color.transparent_reelact, PhoneUtils.m12277oOooOoOooO(24.0f), 0.0f, 0.0f);
        this.f14588O0O0oO0O0o.f14180oOoOoOoO.addItemDecoration(spacesDecoration);
        this.f14589O0OOoO0OOo.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: oOOo͇oOOoȔ͇.oOoooĚoOoooюĚ
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f18181oOooOoOooO.m12772O0o0oO0o0o(baseQuickAdapter, view, i);
            }
        });
        viewClick(this.f14588O0O0oO0O0o.f14182oOooooOooo);
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f14588O0O0oO0O0o = null;
    }

    @Override // com.shortreel.base.util.basic.MCommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m12774O0oO0O0oO0();
    }

    @Override // p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo
    public /* bridge */ /* synthetic */ void viewClick(View... viewArr) {
        super.viewClick(viewArr);
    }
}
