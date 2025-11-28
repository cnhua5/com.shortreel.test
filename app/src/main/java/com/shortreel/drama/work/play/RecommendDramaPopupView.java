package com.shortreel.drama.work.play;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.shortreel.base.util.Popup.CommonFullScreenPopupView;
import com.shortreel.base.util.utils.CommonCallBack;
import com.shortreel.drama.R$color;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.databinding.ReelactRecommendVideoBinding;
import com.youth.banner.listener.OnPageChangeListener;
import com.youth.banner.transformer.ScaleInTransformer;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import p112Oo0OOo0O.InterfaceC1184oOooOoOooO;
import p112Oo0OOo0O.oOOoooOOoo;

/* loaded from: classes6.dex */
public class RecommendDramaPopupView extends CommonFullScreenPopupView implements InterfaceC1184oOooOoOooO {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public List f14680OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public CommonCallBack f14681OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public ShortPlay f14682OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public ReelactRecommendVideoBinding f14683OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public int f14684Ooo00Ooo00;

    /* renamed from: com.shortreel.drama.work.play.RecommendDramaPopupView$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements OnPageChangeListener {
        public oOooOoOooO() {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            RecommendDramaPopupView.this.f14684Ooo00Ooo00 = i;
        }
    }

    public RecommendDramaPopupView(Context context, List list, CommonCallBack commonCallBack) {
        super(context);
        this.f14680OoOO0OoOO0 = list;
        this.f14681OoOoOOoOoO = commonCallBack;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public void mo11982OoOO0OoOO0() {
        super.mo11982OoOO0OoOO0();
        ReelactRecommendVideoBinding reelactRecommendVideoBindingM12542oOooOoOooO = ReelactRecommendVideoBinding.m12542oOooOoOooO(getPopupImplView());
        this.f14683OoOoOoOo = reelactRecommendVideoBindingM12542oOooOoOooO;
        viewClick(reelactRecommendVideoBindingM12542oOooOoOooO.f14404oOoOoOoO, reelactRecommendVideoBindingM12542oOooOoOooO.f14403oOOoooOOoo);
        List list = this.f14680OoOO0OoOO0;
        if (list == null || list.isEmpty()) {
            mo11970O0oo0O0oo0();
            return;
        }
        this.f14683OoOoOoOo.f14406oOooooOooo.setPageTransformer(new ScaleInTransformer());
        this.f14683OoOoOoOo.f14406oOooooOooo.setBannerGalleryEffect(35, 10);
        this.f14683OoOoOoOo.f14403oOOoooOOoo.getHelper().m12430O0OOoO0OOo(R$color.color_E96A65_reelact, R$color.color_EA4D67_reelact, R$color.color_E69E6E_reelact).m12437oOoOoOoO();
        this.f14683OoOoOoOo.f14406oOooooOooo.setAdapter(new MyBannerAdapter(this.f14680OoOO0OoOO0));
        this.f14683OoOoOoOo.f14406oOooooOooo.addOnPageChangeListener(new oOooOoOooO());
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        CommonCallBack commonCallBack = this.f14681OoOoOOoOoO;
        if (commonCallBack != null) {
            commonCallBack.onResult(this.f14682OoOooOoOoo);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.reelact_recommend_video;
    }

    @Override // com.shortreel.base.util.Popup.CommonFullScreenPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        ReelactRecommendVideoBinding reelactRecommendVideoBinding = this.f14683OoOoOoOo;
        if (reelactRecommendVideoBinding == null) {
            return;
        }
        if (view == reelactRecommendVideoBinding.f14404oOoOoOoO) {
            report("back", "click", null);
            mo11970O0oo0O0oo0();
        } else if (view == reelactRecommendVideoBinding.f14403oOOoooOOoo) {
            ShortPlay shortPlay = (ShortPlay) this.f14680OoOO0OoOO0.get(this.f14684Ooo00Ooo00);
            this.f14682OoOooOoOoo = shortPlay;
            if (shortPlay != null) {
                report("selectRecommendShortPlay", "click", oOOoooOOoo.m2531oOooOoOooO(new Map.Entry[]{new AbstractMap.SimpleEntry("id", this.f14682OoOooOoOoo.id + "")}));
            }
            mo11970O0oo0O0oo0();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDestroy() {
        super.onDestroy();
        this.f14683OoOoOoOo = null;
    }
}
