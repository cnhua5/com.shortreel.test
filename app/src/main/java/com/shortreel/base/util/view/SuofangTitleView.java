package com.shortreel.base.util.view;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0013R\"\u0010\u001b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/shortreel/base/util/view/SuofangTitleView;", "Lnet/lucode/hackware/magicindicator/buildins/commonnavigator/titles/ColorTransitionPagerTitleView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "index", "totalCount", "", "enterPercent", "", "leftToRight", "", "oOooOęoOooOၑę", "(IIFZ)V", "leavePercent", "oOOooşoOOooವş", "oOoOŞoOoO๓Ş", "(II)V", "oOoooĚoOoooюĚ", "O00ooťO00ooӂť", "F", "getMinScale", "()F", "setMinScale", "(F)V", "minScale", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SuofangTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public float minScale;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuofangTitleView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.minScale = 0.75f;
    }

    public final float getMinScale() {
        return this.minScale;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş */
    public void mo2209oOOoooOOoo(int index, int totalCount, float leavePercent, boolean leftToRight) {
        super.mo2209oOOoooOOoo(index, totalCount, leavePercent, leftToRight);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2210oOoOoOoO(int index, int totalCount) {
        super.mo2210oOoOoOoO(index, totalCount);
        setTextSize(1, 15.0f);
        setTypeface(Typeface.defaultFromStyle(1));
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public void mo2211oOooOoOooO(int index, int totalCount, float enterPercent, boolean leftToRight) {
        super.mo2211oOooOoOooO(index, totalCount, enterPercent, leftToRight);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p105Oo00Oo00.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2212oOooooOooo(int index, int totalCount) {
        super.mo2212oOooooOooo(index, totalCount);
        setTextSize(1, 15.0f);
        setTypeface(Typeface.defaultFromStyle(1));
    }

    public final void setMinScale(float f) {
        this.minScale = f;
    }
}
