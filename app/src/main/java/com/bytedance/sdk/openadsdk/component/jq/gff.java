package com.bytedance.sdk.openadsdk.component.jq;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.rmu;
import com.bytedance.sdk.openadsdk.core.widget.xdg;

/* loaded from: classes4.dex */
public abstract class gff extends com.bytedance.sdk.openadsdk.core.bh.sg {
    rmu bh;
    com.bytedance.sdk.openadsdk.core.bh.tw dgx;
    com.bytedance.sdk.openadsdk.core.bh.hm fxn;
    com.bytedance.sdk.openadsdk.core.bh.hm gff;
    com.bytedance.sdk.openadsdk.core.bh.tw hie;
    PAGLogoView hm;
    rmu jq;
    com.bytedance.sdk.openadsdk.core.bh.gff kg;
    com.bytedance.sdk.openadsdk.core.widget.gff mvp;
    com.bytedance.sdk.openadsdk.core.bh.tw rb;

    /* renamed from: sg, reason: collision with root package name */
    com.bytedance.sdk.openadsdk.core.bh.tw f20081sg;
    final sg tw;

    public gff(Context context) {
        super(context);
        this.tw = new sg(context);
    }

    public abstract com.bytedance.sdk.openadsdk.core.bh.hm getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.hm;
    }

    public abstract com.bytedance.sdk.openadsdk.core.bh.tw getAdTitleTextView();

    public com.bytedance.sdk.openadsdk.core.bh.hm getBackImage() {
        return this.fxn;
    }

    public com.bytedance.sdk.openadsdk.core.bh.tw getClickButton() {
        return this.rb;
    }

    public com.bytedance.sdk.openadsdk.core.bh.tw getContent() {
        return this.dgx;
    }

    public com.bytedance.sdk.openadsdk.core.widget.gff getDspAdChoice() {
        return this.mvp;
    }

    public rmu getHostAppIcon() {
        return this.bh;
    }

    public com.bytedance.sdk.openadsdk.core.bh.tw getHostAppName() {
        return this.f20081sg;
    }

    public rmu getIconOnlyView() {
        return this.jq;
    }

    public com.bytedance.sdk.openadsdk.core.bh.hm getImageView() {
        return this.gff;
    }

    public com.bytedance.sdk.openadsdk.core.bh.rb getOverlayLayout() {
        return null;
    }

    public abstract xdg getScoreBar();

    public com.bytedance.sdk.openadsdk.core.bh.tw getTitle() {
        return this.hie;
    }

    public com.bytedance.sdk.openadsdk.core.bh.tw getTopCountDown() {
        sg sgVar = this.tw;
        if (sgVar != null) {
            return sgVar.getTopCountDown();
        }
        return null;
    }

    public View getTopDisLike() {
        sg sgVar = this.tw;
        if (sgVar != null) {
            return sgVar.getTopDislike();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.bh.hm getTopSkip() {
        sg sgVar = this.tw;
        if (sgVar != null) {
            return sgVar.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public com.bytedance.sdk.openadsdk.core.bh.gff getVideoContainer() {
        return this.kg;
    }
}
