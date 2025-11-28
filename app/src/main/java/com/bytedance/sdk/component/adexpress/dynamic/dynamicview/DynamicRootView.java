package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.hm, com.bytedance.sdk.component.adexpress.theme.fxn {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private rb dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.bh.fxn mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.kg.dgx mRenderListener;
    private com.bytedance.sdk.component.adexpress.kg.rlu mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.kg muteListener;
    protected final com.bytedance.sdk.component.adexpress.kg.zu renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.gff> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.rb videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.kg.rlu rluVar, com.bytedance.sdk.component.adexpress.dynamic.bh.fxn fxnVar) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.kg.zu zuVar = new com.bytedance.sdk.component.adexpress.kg.zu();
        this.renderResult = zuVar;
        zuVar.fxn(2);
        this.mDynamicClickListener = fxnVar;
        fxnVar.fxn(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.fxn(this);
        this.mIsMute = z;
        this.mRenderRequest = rluVar;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        com.bytedance.sdk.component.adexpress.dynamic.hm.bh bhVarRb;
        com.bytedance.sdk.component.adexpress.dynamic.hm.rb rbVarHie = twVar.hie();
        if (rbVarHie == null || (bhVarRb = rbVarHie.rb()) == null) {
            return;
        }
        this.renderResult.kg(bhVarRb.iqs());
    }

    private boolean checkSizeValid() {
        rb rbVar = this.dynamicBaseWidget;
        return rbVar.rb > 0.0f && rbVar.bh > 0.0f;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !twVar.bx()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void callBackRenderFail(int i, String str) {
        this.renderResult.fxn(false);
        this.renderResult.kg(i);
        this.renderResult.fxn(str);
        this.mRenderListener.fxn(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.bh.fxn getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public com.bytedance.sdk.component.adexpress.kg.dgx getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.kg.rlu getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.gff> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.fxn
    public void onThemeChanged(int i) {
        rb rbVar = this.dynamicBaseWidget;
        if (rbVar == null) {
            return;
        }
        rbVar.fxn(i);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void onvideoComplate() {
        try {
            this.videoListener.fxn();
        } catch (Exception unused) {
        }
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, int i) {
        this.dynamicBaseWidget = renderDynamicView(twVar, this, i);
        this.renderResult.fxn(true);
        this.renderResult.fxn(this.dynamicBaseWidget.rb);
        this.renderResult.kg(this.dynamicBaseWidget.bh);
        this.renderResult.fxn(this.videoView);
        this.mRenderListener.fxn(this.renderResult);
    }

    public rb renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.hm.tw twVar, ViewGroup viewGroup, int i) {
        if (twVar == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> listDgx = twVar.dgx();
        rb rbVarFxn = com.bytedance.sdk.component.adexpress.dynamic.fxn.kg.fxn(this.mContext, this, twVar);
        if (rbVarFxn instanceof ax) {
            callBackRenderFail(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(twVar);
        rbVarFxn.gff();
        if (viewGroup != null) {
            viewGroup.addView(rbVarFxn);
            setClipChildren(viewGroup, twVar);
        }
        if (listDgx == null || listDgx.size() <= 0) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.hm.tw> it = listDgx.iterator();
        while (it.hasNext()) {
            renderDynamicView(it.next(), rbVarFxn, i);
        }
        return rbVarFxn;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setLogoUnionHeight(int i) {
        this.logoUnionHeight = i;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.kg kgVar) {
        this.muteListener = kgVar;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.kg.dgx dgxVar) {
        this.mRenderListener = dgxVar;
        this.mDynamicClickListener.fxn(dgxVar);
    }

    public void setScoreCountWithIcon(int i) {
        this.scoreCountWithIcon = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setSoundMute(boolean z) {
        com.bytedance.sdk.component.adexpress.dynamic.kg kgVar = this.muteListener;
        if (kgVar != null) {
            kgVar.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.timeOutListener.size(); i3++) {
            if (this.timeOutListener.get(i3) != null) {
                this.timeOutListener.get(i3).fxn(charSequence, i == 1, i2, z);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.gff gffVar) {
        this.timeOutListener.add(gffVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.hm
    public void setTimeUpdate(int i) {
        this.videoListener.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.timedown = i;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.rb rbVar) {
        this.videoListener = rbVar;
    }

    public void updateRenderInfoForVideo(double d, double d2, double d3, double d4, float f) {
        this.renderResult.gff(d);
        this.renderResult.hm(d2);
        this.renderResult.rb(d3);
        this.renderResult.bh(d4);
        this.renderResult.fxn(f);
        this.renderResult.kg(f);
        this.renderResult.gff(f);
        this.renderResult.hm(f);
    }

    public void beginShowFromInvisible(rb rbVar, int i) {
        if (rbVar == null) {
            return;
        }
        if (rbVar.getBeginInvisibleAndShow()) {
            rbVar.setVisibility(i);
            View view = rbVar.ckl;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = rbVar.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (rbVar.getChildAt(i2) instanceof rb) {
                beginShowFromInvisible((rb) rbVar.getChildAt(i2), i);
            }
        }
    }
}
