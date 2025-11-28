package com.shortreel.drama.work.play;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.chad.library.adapter4.BaseQuickAdapter;
import com.shortreel.base.util.Popup.CommonBottomPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.base.util.utils.ItemDecoration.GridItemDecoration;
import com.shortreel.base.util.utils.ItemDecoration.SpacesDecoration;
import com.shortreel.base.util.utils.UiUtils;
import com.shortreel.base.util.utils.phone.PhoneUtils;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$string;
import com.shortreel.drama.databinding.ReelactVideoPlayProgressBinding;
import com.shortreel.drama.work.dramaU.oOOoooOOoo;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class PlayProgressPopupView extends CommonBottomPopupView {

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public ShortPlay f14673Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public int f14674Oo0oOOo0oO;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public CommonCallBack f14675OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public ReelactVideoPlayProgressBinding f14676OoO0OoO0;

    public PlayProgressPopupView(Context context, ShortPlay shortPlay, int i, CommonCallBack commonCallBack) {
        super(context);
        this.f14673Oo0o0Oo0o0 = shortPlay;
        this.f14674Oo0oOOo0oO = i;
        this.f14675OoO0oOoO0o = commonCallBack;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        if (this.f14673Oo0o0Oo0o0 == null) {
            mo11970O0oo0O0oo0();
            return;
        }
        ReelactVideoPlayProgressBinding reelactVideoPlayProgressBindingM12545oOooOoOooO = ReelactVideoPlayProgressBinding.m12545oOooOoOooO(getPopupImplView());
        this.f14676OoO0OoO0 = reelactVideoPlayProgressBindingM12545oOooOoOooO;
        UiUtils.m12252oOoOoOoO(reelactVideoPlayProgressBindingM12545oOooOoOooO.f14417oOoOoOoO, (int) (PhoneUtils.m12273O000oO000o(getContext()) * 0.7f));
        viewClick(this.f14676OoO0OoO0.f14409O00ooO00oo);
        ComponentCallbacks2C2758oOooooOooo.m6898OOo0OOo0(this.f14676OoO0OoO0.f14416oOOoooOOoo).m6733O0oo0O0oo0(this.f14673Oo0o0Oo0o0.coverImage).m6718o0ooo0oo(this.f14676OoO0OoO0.f14416oOOoooOOoo);
        this.f14676OoO0OoO0.f14414O0o00O0o00.setText(this.f14673Oo0o0Oo0o0.title);
        this.f14676OoO0OoO0.f14412O0Oo0O0Oo0.setText(String.format(getResources().getString(R$string.reelact_tol_number), Integer.valueOf(this.f14673Oo0o0Oo0o0.total)));
        this.f14676OoO0OoO0.f14409O00ooO00oo.setSelected(oOOoooOOoo.m12739OOo0OOo0(this.f14673Oo0o0Oo0o0.id));
        TagDetailAdapter tagDetailAdapter = new TagDetailAdapter();
        this.f14676OoO0OoO0.f14411O0OOoO0OOo.setAdapter(tagDetailAdapter);
        tagDetailAdapter.submitList(this.f14673Oo0o0Oo0o0.categories);
        SpacesDecoration spacesDecoration = new SpacesDecoration(getContext(), 0);
        spacesDecoration.m12238O000oO000o(R$color.transparent_reelact, PhoneUtils.m12277oOooOoOooO(4.0f), 0.0f, 0.0f);
        this.f14676OoO0OoO0.f14411O0OOoO0OOo.addItemDecoration(spacesDecoration);
        this.f14676OoO0OoO0.f14413O0OooO0Ooo.setText(this.f14673Oo0o0Oo0o0.desc);
        GridItemDecoration gridItemDecoration = new GridItemDecoration(PhoneUtils.m12277oOooOoOooO(8.0f), false);
        gridItemDecoration.m12237oOooOoOooO(0, 0);
        this.f14676OoO0OoO0.f14410O0O0oO0O0o.addItemDecoration(gridItemDecoration);
        PositionAdapter positionAdapter = new PositionAdapter(this.f14674Oo0oOOo0oO);
        this.f14676OoO0OoO0.f14410O0O0oO0O0o.setAdapter(positionAdapter);
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= this.f14673Oo0o0Oo0o0.total; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        positionAdapter.submitList(arrayList);
        this.f14676OoO0OoO0.f14410O0O0oO0O0o.post(new Runnable() { // from class: ooO0͐ooO0ࠡ͐.O0o00ŬO0o00̹Ŭ
            @Override // java.lang.Runnable
            public final void run() {
                this.f18675oOOoooOOoo.m12905o0000o0000();
            }
        });
        positionAdapter.m7038Ooo0OOoo0O(new BaseQuickAdapter.OnItemClickListener() { // from class: ooO0͐ooO0ࠡ͐.O0o0OŮO0o0OࢎŮ
            @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
            /* renamed from: oOoooĚoOoooюĚ */
            public final void mo1093oOooooOooo(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                this.f18676oOooOoOooO.m12906o000o000(baseQuickAdapter, view, i2);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_video_play_progress;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final /* synthetic */ void m12905o0000o0000() {
        ReelactVideoPlayProgressBinding reelactVideoPlayProgressBinding = this.f14676OoO0OoO0;
        if (reelactVideoPlayProgressBinding != null) {
            reelactVideoPlayProgressBinding.f14410O0O0oO0O0o.scrollToPosition(this.f14674Oo0oOOo0oO - 1);
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final /* synthetic */ void m12906o000o000(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CommonCallBack commonCallBack = this.f14675OoO0oOoO0o;
        if (commonCallBack != null) {
            commonCallBack.onResult((Integer) baseQuickAdapter.getItem(i));
        }
        mo11970O0oo0O0oo0();
    }

    @Override // com.shortreel.base.util.Popup.CommonBottomPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView;
        super.onClick(view);
        ReelactVideoPlayProgressBinding reelactVideoPlayProgressBinding = this.f14676OoO0OoO0;
        if (reelactVideoPlayProgressBinding != null && view == (imageView = reelactVideoPlayProgressBinding.f14409O00ooO00oo)) {
            boolean zIsSelected = imageView.isSelected();
            this.f14676OoO0OoO0.f14409O00ooO00oo.setSelected(!zIsSelected);
            if (zIsSelected) {
                oOOoooOOoo.m12744Oo0o0Oo0o0(this.f14673Oo0o0Oo0o0.id);
            } else {
                oOOoooOOoo.m12741Oo00oOo00o(this.f14673Oo0o0Oo0o0);
            }
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14676OoO0OoO0 = null;
    }
}
