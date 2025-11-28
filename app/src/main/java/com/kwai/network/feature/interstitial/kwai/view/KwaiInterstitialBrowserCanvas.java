package com.kwai.network.feature.interstitial.kwai.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.kwai.network.a.ep;
import com.kwai.network.a.f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0001H\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u000f"}, d2 = {"Lcom/kwai/network/feature/interstitial/kwai/view/KwaiInterstitialBrowserCanvas;", "Landroid/widget/RelativeLayout;", "Lcom/kwai/network/library/riaid/adbrowser/canvas/ADCanvas;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getCanvas", "getCanvasHeight", "getCanvasWidth", "interstitial_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class KwaiInterstitialBrowserCanvas extends RelativeLayout implements ep {
    public KwaiInterstitialBrowserCanvas(@Nullable Context context) {
        super(context);
    }

    @Override // com.kwai.network.a.ep
    @NotNull
    public RelativeLayout getCanvas() {
        return this;
    }

    @Override // com.kwai.network.a.ep
    public int getCanvasHeight() {
        return f.d(getContext()) - f.c(getContext());
    }

    @Override // com.kwai.network.a.ep
    public int getCanvasWidth() {
        return f.e(getContext());
    }

    public KwaiInterstitialBrowserCanvas(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KwaiInterstitialBrowserCanvas(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
