package com.shortreel.drama.work.recommend;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AlertDialog;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.chad.library.adapter4.viewholder.QuickViewHolder;
import com.google.common.base.OOo0OOo0;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.basic.MCommonFFragment;
import com.shortreel.base.util.retrofit.RetrofitManager;
import com.shortreel.base.util.utils.EventBusRegisterUtil;
import com.shortreel.base.util.utils.PageLinearLayoutManager;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.log.BaseLog;
import com.shortreel.base.util.utils.statusView.StatusViewUtils;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactFgRecommendBinding;
import com.shortreel.drama.work.circleview.RewardDialogEvent;
import com.shortreel.drama.work.dramaU.C5506oOooOoOooO;
import com.shortreel.drama.work.mainP.HistoryBarEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.ThreadMode;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;
import p112Oo0OOo0O.O000oO000o;
import p167OoooOooo.InterfaceC1450oOooOoOooO;
import p212o0Ooo0Oo.InterfaceC6379O0o0OO0o0O;
import p220o0o0o0o0.O0OOoO0OOo;
import p246oO0OoO0O.AbstractC6497oOooooOooo;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class RecommendFFragmentM extends MCommonFFragment implements InterfaceViewOnClickListenerC1153O0OooO0Ooo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public ReelactFgRecommendBinding f14698O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public RecommendAdapter f14699O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public PageLinearLayoutManager f14700O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f14701O0o00O0o00 = 0;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final int f14702O0o0OO0o0O = 20;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int f14703O0o0oO0o0o = -1;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public ShortPlayFragment f14704O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f14705O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f14706O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public long f14707O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean f14708O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean f14709O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public boolean f14710OOOoOOOo;

    /* renamed from: com.shortreel.drama.work.recommend.RecommendFFragmentM$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements Callback {
        public oOOoooOOoo(RecommendFFragmentM recommendFFragmentM) {
        }

        @Override // retrofit2.Callback
        public void onFailure(Call call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call call, Response response) {
        }
    }

    /* renamed from: com.shortreel.drama.work.recommend.RecommendFFragmentM$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements PSSDK.ShortPlayDetailPageListener {
        public oOoOoOoO() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public boolean isNeedBlock(ShortPlay shortPlay, int i) {
            return false;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onEnterImmersiveMode() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onExitImmersiveMode() {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onItemSelected(int i, PSSDK.ShortPlayDetailPageListener.ItemType itemType, int i2) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public List onObtainPlayerControlViews() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onOverScroll(int i) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public boolean onPlayFailed(PSSDK.ErrorInfo errorInfo) {
            BaseLog.m12271oOooooOooo("play errorInfo = " + errorInfo.toString());
            RecommendFFragmentM.this.m12214O0oOoO0oOo("startPlayDrama", "onPlayFailed", AbstractC5188Oo0OoOo0Oo.m10903O0o00O0o00("errorInfo", OOo0OOo0.m10720O000oO000o(errorInfo.toString())));
            if (errorInfo.code != 10011) {
                return false;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(RecommendFFragmentM.this.getActivity());
            builder.setMessage(RecommendFFragmentM.this.getResources().getString(R$string.reelact_bu_support_play));
            builder.create().show();
            return true;
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onProgressChange(ShortPlay shortPlay, int i, int i2, int i3) {
            RecommendFFragmentM.this.f14707O0oo0O0oo0 = shortPlay.id;
            RecommendFFragmentM.this.f14705O0oOOO0oOO = i2;
            RecommendFFragmentM.this.f14706O0oOoO0oOo = i3;
            if (RecommendFFragmentM.this.f14709O0ooO0oo || p103Oo00Oo00.oOOoooOOoo.m2193oOooOoOooO(i2, i3, 2) < 0.15d) {
                return;
            }
            p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new HistoryBarEvent(false));
            RecommendFFragmentM.this.f14709O0ooO0oo = true;
            O0OOoO0OOo.m17119O0oOoO0oOo().m17133Oo00oOo00o(2);
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onShortPlayPlayed(ShortPlay shortPlay, int i) {
            BaseLog.m12271oOooooOooo("onShortPlayPlayed = " + shortPlay.id + " needPausePlay = " + RecommendFFragmentM.this.f14710OOOoOOOo);
            RecommendFFragmentM.this.f14709O0ooO0oo = false;
            RecommendFFragmentM.this.m12214O0oOoO0oOo("startPlayDrama", "onShortPlayPlayed", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("id", shortPlay.id + "", "index", i + ""));
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12742Oo0OOOo0OO(shortPlay, i);
            RecommendFFragmentM recommendFFragmentM = RecommendFFragmentM.this;
            recommendFFragmentM.m12961o0000o0000(recommendFFragmentM.f14703O0o0oO0o0o, false);
            RecommendFFragmentM.this.m12956Ooo0OOoo0O();
            RecommendFFragmentM.this.m12958OoooOOoooO();
            if (RecommendFFragmentM.this.f14698O0OOoO0OOo != null) {
                RecommendFFragmentM.this.f14698O0OOoO0OOo.f14290oOoOoOoO.m12669Oo0o0Oo0o0();
                if (RecommendFFragmentM.this.f14710OOOoOOOo) {
                    RecommendFFragmentM.this.m12962o000o000(false);
                    RecommendFFragmentM.this.f14698O0OOoO0OOo.f14290oOoOoOoO.setAnimateState(false);
                }
            }
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onVideoInfoFetched(ShortPlay shortPlay, int i, PSSDK.VideoPlayInfo videoPlayInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onVideoPlayCompleted(ShortPlay shortPlay, int i) {
            MmKvManager.m12192O0o00O0o00("key_has_look_complete", true);
            RecommendFFragmentM.this.m12214O0oOoO0oOo("startPlayDrama", "onVideoPlayCompleted", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("id", shortPlay.id + "", "index", i + ""));
            RecommendFFragmentM.this.m12960OoooOooo(shortPlay, i);
            AbstractC6497oOooooOooo.m17938oOoOoOoO(RecommendFFragmentM.this.getActivity(), "startPlayDrama", shortPlay, Integer.valueOf(i + 1));
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void onVideoPlayStateChanged(ShortPlay shortPlay, int i, int i2) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.ShortPlayDetailPageListener
        public void showAdIfNeed(ShortPlay shortPlay, int i, PSSDK.ShortPlayBlockResultListener shortPlayBlockResultListener) {
        }
    }

    /* renamed from: com.shortreel.drama.work.recommend.RecommendFFragmentM$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C5515oOooOoOooO implements PageLinearLayoutManager.OnViewPagerListener {
        public C5515oOooOoOooO() {
        }

        @Override // com.shortreel.base.util.utils.PageLinearLayoutManager.OnViewPagerListener
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo12247oOoOoOoO(int i, boolean z) {
            if (i > 0) {
                p212o0Ooo0Oo.oOoOoOoO.m16989oOoOoOoO().m16997O0o0OO0o0O(new HistoryBarEvent(false));
            }
            RecommendFFragmentM.this.m12959OooooOoooo();
            if (z) {
                RecommendFFragmentM.this.m12957Oooo0Oooo0();
            }
        }

        @Override // com.shortreel.base.util.utils.PageLinearLayoutManager.OnViewPagerListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo12248oOooOoOooO(boolean z, int i) {
        }

        @Override // com.shortreel.base.util.utils.PageLinearLayoutManager.OnViewPagerListener
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo12249oOooooOooo() {
        }
    }

    /* renamed from: com.shortreel.drama.work.recommend.RecommendFFragmentM$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C5516oOooooOooo implements PSSDK.FeedListResultListener {
        public C5516oOooooOooo() {
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ void m12965oOOoooOOoo() {
            RecommendFFragmentM.this.m12958OoooOOoooO();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ void m12966oOoOoOoO() {
            RecommendFFragmentM.this.m12959OooooOoooo();
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onFail(PSSDK.ErrorInfo errorInfo) {
        }

        @Override // com.bytedance.sdk.shortplay.api.PSSDK.FeedListResultListener, com.bytedance.sdk.shortplay.a.f.b
        public void onSuccess(PSSDK.FeedListLoadResult<ShortPlay> feedListLoadResult) {
            List<ShortPlay> list;
            if (feedListLoadResult == null || (list = feedListLoadResult.dataList) == null || list.isEmpty() || RecommendFFragmentM.this.f14698O0OOoO0OOo == null) {
                return;
            }
            if (RecommendFFragmentM.this.f14701O0o00O0o00 == 1) {
                RecommendFFragmentM.this.f14699O0Oo0O0Oo0.submitList(feedListLoadResult.dataList);
                RecommendFFragmentM.this.f14698O0OOoO0OOo.f14289oOOoooOOoo.post(new Runnable() { // from class: ooOO͑ooOOஐ͑.O000oŠO000o͗Š
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19054oOOoooOOoo.m12966oOoOoOoO();
                    }
                });
            } else {
                RecommendFFragmentM.this.f14699O0Oo0O0Oo0.m7019O00ooO00oo(feedListLoadResult.dataList);
                BaseLog.m12271oOooooOooo("loadMore data and preloadNextVideoData");
                RecommendFFragmentM.this.f14698O0OOoO0OOo.f14289oOOoooOOoo.post(new Runnable() { // from class: ooOO͑ooOOஐ͑.O00ooťO00ooӂť
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f19055oOOoooOOoo.m12965oOOoooOOoo();
                    }
                });
            }
        }
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public static PSSDK.DetailPageConfig.Builder m12954Ooo0oOoo0o() {
        PSSDK.DetailPageConfig.Builder builder = new PSSDK.DetailPageConfig.Builder();
        builder.displayTextVisibility(2, false).displayTextVisibility(3, false).hideLeftTopCloseAndTitle(true, null).enableImmersiveMode(0L).playSingleItem(true).startPlayIndex(1).progressBarMarginToBottom(45).displayBottomExtraView(false).enableAutoPlayNext(false).setVideoDisplayMode(2);
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public /* synthetic */ void m12955OooOoOooOo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        ShortPlay shortPlay = (ShortPlay) baseQuickAdapter.getItem(i);
        if (shortPlay != null) {
            m12214O0oOoO0oOo("click", "lookMore", AbstractC5188Oo0OoOo0Oo.m10904O0o0OO0o0O("title", OOo0OOo0.m10720O000oO000o(shortPlay.title), "id", shortPlay.id + ""));
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), "startPlayDrama", shortPlay);
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final void m12956Ooo0OOoo0O() {
        if (getMIsFragmentVisible()) {
            return;
        }
        m12962o000o000(false);
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final void m12957Oooo0Oooo0() {
        if (!com.shortreel.drama.work.dramaU.oOOoooOOoo.m12733O0oOOO0oOO()) {
            this.f14708O0oooO0ooo = true;
        } else {
            this.f14701O0o00O0o00++;
            com.shortreel.drama.work.dramaU.oOOoooOOoo.m12747OoO0oOoO0o("recommend", com.shortreel.drama.work.dramaU.oOOoooOOoo.f14570oOooOoOooO.longValue(), this.f14701O0o00O0o00, 20, new C5516oOooooOooo());
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final void m12958OoooOOoooO() {
        ShortPlay shortPlay;
        int i = this.f14703O0o0oO0o0o + 1;
        if (i >= this.f14699O0Oo0O0Oo0.getItemCount() || (shortPlay = (ShortPlay) this.f14699O0Oo0O0Oo0.getItem(i)) == null) {
            return;
        }
        com.shortreel.drama.work.dramaU.oOOoooOOoo.m12740OOoOOOoO(shortPlay);
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final void m12959OooooOoooo() {
        int iFindFirstVisibleItemPosition = this.f14700O0OooO0Ooo.findFirstVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0) {
            return;
        }
        if (iFindFirstVisibleItemPosition >= this.f14699O0Oo0O0Oo0.getItemCount()) {
            iFindFirstVisibleItemPosition = this.f14699O0Oo0O0Oo0.getItemCount();
        }
        ShortPlay shortPlay = (ShortPlay) this.f14699O0Oo0O0Oo0.getItem(iFindFirstVisibleItemPosition);
        if (shortPlay == null || this.f14703O0o0oO0o0o == iFindFirstVisibleItemPosition) {
            return;
        }
        ShortPlayFragment shortPlayFragment = this.f14704O0oO0O0oO0;
        if (shortPlayFragment != null) {
            shortPlayFragment.stopPlay();
            m12212O0oO0O0oO0(this.f14704O0oO0O0oO0);
            m12961o0000o0000(this.f14703O0o0oO0o0o, true);
            this.f14704O0oO0O0oO0 = null;
        }
        ShortPlayFragment shortPlayFragmentCreateDetailFragment = PSSDK.createDetailFragment(shortPlay, m12954Ooo0oOoo0o().build(), new oOoOoOoO());
        ReelactFgRecommendBinding reelactFgRecommendBinding = this.f14698O0OOoO0OOo;
        if (reelactFgRecommendBinding == null) {
            return;
        }
        m12209O0o00O0o00(shortPlayFragmentCreateDetailFragment, ((FrameLayout) ((QuickViewHolder) reelactFgRecommendBinding.f14289oOOoooOOoo.findViewHolderForLayoutPosition(iFindFirstVisibleItemPosition)).m7124oOooOoOooO(R$id.fl_video_content)).getId());
        this.f14704O0oO0O0oO0 = shortPlayFragmentCreateDetailFragment;
        this.f14703O0o0oO0o0o = iFindFirstVisibleItemPosition;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final void m12960OoooOooo(ShortPlay shortPlay, int i) {
        ArrayList<ShortPlay.ShortPlayCategory> arrayList = shortPlay.categories;
        String str = (arrayList == null || arrayList.isEmpty()) ? "" : shortPlay.categories.get(0).name;
        ((InterfaceC1450oOooOoOooO) RetrofitManager.m12222oOoOoOoO().create(InterfaceC1450oOooOoOooO.class)).m4200oOooooOooo("tt", "" + shortPlay.id, i, shortPlay.total, shortPlay.title, str, "feed", "").enqueue(new oOOoooOOoo(this));
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m12961o0000o0000(int i, boolean z) {
        QuickViewHolder quickViewHolder;
        ReelactFgRecommendBinding reelactFgRecommendBinding = this.f14698O0OOoO0OOo;
        if (reelactFgRecommendBinding == null || (quickViewHolder = (QuickViewHolder) reelactFgRecommendBinding.f14289oOOoooOOoo.findViewHolderForLayoutPosition(i)) == null) {
            return;
        }
        quickViewHolder.m7122oOOoooOOoo(R$id.img_cover, z);
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final void m12962o000o000(boolean z) {
        ShortPlayFragment shortPlayFragment = this.f14704O0oO0O0oO0;
        if (shortPlayFragment != null) {
            if (z) {
                shortPlayFragment.startPlay();
            } else {
                shortPlayFragment.pausePlay();
            }
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo1879oOOoooOOoo() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.mo1879oOOoooOOoo();
        StatusViewUtils.m12320oOOoooOOoo(getActivity(), false);
        ReelactFgRecommendBinding reelactFgRecommendBinding = this.f14698O0OOoO0OOo;
        if (reelactFgRecommendBinding != null) {
            reelactFgRecommendBinding.f14290oOoOoOoO.setVisible(true);
        }
    }

    @Override // p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo1880oOoOoOoO() {
        super.mo1880oOoOoOoO();
        m12962o000o000(true);
        RecommendAdapter recommendAdapter = this.f14699O0Oo0O0Oo0;
        if (recommendAdapter != null) {
            recommendAdapter.notifyItemChanged(this.f14703O0o0oO0o0o, "favorites");
        }
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo1881oOooOoOooO() {
        m12962o000o000(false);
        m12213O0oOOO0oOO("onInvisible", "RecommendFragment", SystemClock.elapsedRealtime() - getVisibleTime(), p112Oo0OOo0O.oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("lastIndex", this.f14707O0oo0O0oo0 + ""), new AbstractMap.SimpleEntry("currentPlayTimeInSeconds", this.f14705O0oOOO0oOO + ""), new AbstractMap.SimpleEntry("durationInSeconds", this.f14706O0oOoO0oOo + "")}));
        O000oO000o.m2524O0o00O0o00();
        ReelactFgRecommendBinding reelactFgRecommendBinding = this.f14698O0OOoO0OOo;
        if (reelactFgRecommendBinding != null) {
            reelactFgRecommendBinding.f14290oOoOoOoO.setVisible(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ReelactFgRecommendBinding reelactFgRecommendBinding = this.f14698O0OOoO0OOo;
        if (reelactFgRecommendBinding != null && view == reelactFgRecommendBinding.f14292oOooooOooo) {
            AbstractC6497oOooooOooo.m17938oOoOoOoO(getActivity(), AppLovinEventTypes.USER_EXECUTED_SEARCH, new Object[0]);
            m12214O0oOoO0oOo("click", AppLovinEventTypes.USER_EXECUTED_SEARCH, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EventBusRegisterUtil.f13858oOooOoOooO.m12229oOooOoOooO(this);
        ReelactFgRecommendBinding reelactFgRecommendBindingM12487oOoOoOoO = ReelactFgRecommendBinding.m12487oOoOoOoO(layoutInflater, viewGroup, false);
        this.f14698O0OOoO0OOo = reelactFgRecommendBindingM12487oOoOoOoO;
        return reelactFgRecommendBindingM12487oOoOoOoO.getRoot();
    }

    @Override // com.shortreel.base.util.basic.MCommonFFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f14698O0OOoO0OOo = null;
        EventBusRegisterUtil.f13858oOooOoOooO.m12230oOooooOooo(this);
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onReelsInitEvent(C5506oOooOoOooO c5506oOooOoOooO) {
        if (c5506oOooOoOooO.f14582oOooOoOooO.booleanValue() && this.f14708O0oooO0ooo) {
            this.f14708O0oooO0ooo = false;
            m12957Oooo0Oooo0();
        }
    }

    @InterfaceC6379O0o0OO0o0O(threadMode = ThreadMode.MAIN)
    public void onRewardDialogEvent(RewardDialogEvent rewardDialogEvent) {
        int i;
        if (!isVisible() || (i = rewardDialogEvent.dialogShow) == 0) {
            return;
        }
        boolean z = i == 1;
        this.f14710OOOoOOOo = z;
        m12962o000o000(!z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        UiUtils.m12254oOooooOooo(this.f14698O0OOoO0OOo.f14288O000oO000o);
        RecommendAdapter recommendAdapter = new RecommendAdapter();
        this.f14699O0Oo0O0Oo0 = recommendAdapter;
        this.f14698O0OOoO0OOo.f14289oOOoooOOoo.setAdapter(recommendAdapter);
        viewClick(this.f14698O0OOoO0OOo.f14292oOooooOooo);
        this.f14699O0Oo0O0Oo0.m7021O0Oo0O0Oo0(R$id.tv_bottom_bg, new BaseQuickAdapter.OnItemChildClickListener() { // from class: ooOO͑ooOOஐ͑.oOOooşoOOooವş
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
            /* renamed from: oOooOęoOooOၑę */
            public final void mo7042oOooOoOooO(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                this.f19056oOooOoOooO.m12955OooOoOooOo(baseQuickAdapter, view2, i);
            }
        });
        PageLinearLayoutManager pageLinearLayoutManager = new PageLinearLayoutManager(getContext(), 1, false);
        this.f14700O0OooO0Ooo = pageLinearLayoutManager;
        this.f14698O0OOoO0OOo.f14289oOOoooOOoo.setLayoutManager(pageLinearLayoutManager);
        this.f14700O0OooO0Ooo.m12246O0oO0O0oO0(new C5515oOooOoOooO());
        m12957Oooo0Oooo0();
    }
}
