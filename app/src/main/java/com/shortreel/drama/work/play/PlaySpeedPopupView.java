package com.shortreel.drama.work.play;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.MmKvManager;
import com.shortreel.base.util.Popup.CommonBottomPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactVideoPlaySpeedBinding;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class PlaySpeedPopupView extends CommonBottomPopupView {

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public ReelactVideoPlaySpeedBinding f14677Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public CommonCallBack f14678Oo0oOOo0oO;

    public PlaySpeedPopupView(Context context, CommonCallBack commonCallBack) {
        super(context);
        this.f14678Oo0oOOo0oO = commonCallBack;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        this.f14677Oo0o0Oo0o0 = ReelactVideoPlaySpeedBinding.m12547oOooOoOooO(getPopupImplView());
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(5.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14677Oo0o0Oo0o0.f14422oOoOoOoO.addItemDecoration(gridItemDecoration);
        SpeedAdapter speedAdapter = new SpeedAdapter();
        ArrayList arrayList = new ArrayList();
        float fM12187O000oO000o = MmKvManager.m12187O000oO000o("key_play_drama_speed", 1.0f);
        arrayList.add(new PlaySpeedModel(0.5f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(0.75f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(1.0f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(1.25f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(1.5f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(2.0f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(2.5f, fM12187O000oO000o));
        arrayList.add(new PlaySpeedModel(3.0f, fM12187O000oO000o));
        speedAdapter.submitList(arrayList);
        speedAdapter.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: ooO0͐ooO0ࠡ͐.O0o0oůO0o0oͻů
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f18677oOooOoOooO.m12908OoooOOoooO(baseQuickAdapter, view, i);
            }
        });
        this.f14677Oo0o0Oo0o0.f14422oOoOoOoO.setAdapter(speedAdapter);
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final /* synthetic */ void m12908OoooOOoooO(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlaySpeedModel playSpeedModel = (PlaySpeedModel) baseQuickAdapter.getItem(i);
        if (playSpeedModel != null && this.f14678Oo0oOOo0oO != null) {
            MmKvManager.m12193O0o0OO0o0O("key_play_drama_speed", playSpeedModel.speed);
            this.f14678Oo0oOOo0oO.onResult(Float.valueOf(playSpeedModel.speed));
        }
        mo11970O0oo0O0oo0();
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_video_play_speed;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14677Oo0o0Oo0o0 = null;
    }
}
