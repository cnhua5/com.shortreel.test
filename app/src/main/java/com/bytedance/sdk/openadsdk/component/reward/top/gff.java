package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.xdg;

/* loaded from: classes4.dex */
public class gff extends View implements fxn<gff> {
    private fxn<gff> fxn;

    public gff(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void clickSkip() {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void clickSound(String str) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.clickSound(str);
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public gff fxn(@NonNull jz jzVar) {
        if (this.fxn == null) {
            TopLayoutDislike2 topLayoutDislike2Load = new TopLayoutDislike2(getContext()).load(jzVar);
            this.fxn = topLayoutDislike2Load;
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                fxn(topLayoutDislike2Load, (ViewGroup) parent);
            }
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public View getCloseButton() {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            return fxnVar.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Object obj = this.fxn;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setListener(kg kgVar) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setListener(kgVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowDislike(boolean z) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setShowDislike(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowEndCardNextAd(boolean z, jz jzVar) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setShowEndCardNextAd(z, jzVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowPlayableNextAd(boolean z, jz jzVar) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setShowPlayableNextAd(z, jzVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowSkip(boolean z) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setShowSkip(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setShowSound(boolean z) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setShowSound(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSkipEnable(boolean z) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setSkipEnable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSkipInvisiable() {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSkipText(CharSequence charSequence) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setSoundMute(boolean z) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void showCloseButton() {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void showCountDownText() {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.fxn
    public void showSkipButton() {
        fxn<gff> fxnVar = this.fxn;
        if (fxnVar != null) {
            fxnVar.showSkipButton();
        }
    }

    public gff(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public gff(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void fxn(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
        if (view != null) {
            view.setId(xdg.ly);
        }
    }
}
