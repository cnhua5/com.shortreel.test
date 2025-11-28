package com.shortreel.base.util.Popup;

import android.content.Context;
import android.view.View;
import com.lxj.xpopup.core.CenterPopupView;
import com.shortreel.base.util.utils.activityManager.PageManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p103Oo00Oo00.InterfaceViewOnClickListenerC1153O0OooO0Ooo;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/shortreel/base/util/Popup/CommonCenterPopupView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "Lcom/shortreel/base/util/Popup/CommonPopupReport;", "LOo00̥Oo00ழ̥/O0OooūO0Oooېū;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "O0o0oůO0o0oͻů", "()V", "O0oooŷO0oooـŷ", "OoOooƔOoOooғƔ", "OoOoƒOoOoतƒ", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public class CommonCenterPopupView extends CenterPopupView implements CommonPopupReport, InterfaceViewOnClickListenerC1153O0OooO0Ooo {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCenterPopupView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.shortreel.base.util.Popup.CommonPopupReport
    /* renamed from: O000oŠO000o͗Š */
    public /* bridge */ void mo12203O000oO000o() {
        super.mo12203O000oO000o();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0o0oůO0o0oͻů */
    public void mo11966O0o0oO0o0o() {
        super.mo11966O0o0oO0o0o();
        PageManager pageManagerM12267oOooOoOooO = PageManager.INSTANCE.m12267oOooOoOooO();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        pageManagerM12267oOooOoOooO.m12263O0o00O0o00(true, name);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: O0oooŷO0oooـŷ */
    public void mo11971O0oooO0ooo() {
        super.mo11971O0oooO0ooo();
        PageManager pageManagerM12267oOooOoOooO = PageManager.INSTANCE.m12267oOooOoOooO();
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        pageManagerM12267oOooOoOooO.m12263O0o00O0o00(false, name);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOooƔOoOooғƔ */
    public void mo11984OoOooOoOoo() {
        super.mo11984OoOooOoOoo();
        mo12203O000oO000o();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: OoOoƒOoOoतƒ */
    public void mo11985OoOoOoOo() {
        super.mo11985OoOoOoOo();
        mo12204oOOoooOOoo();
    }

    @Override // com.shortreel.base.util.Popup.CommonPopupReport
    /* renamed from: oOOooşoOOooವş */
    public /* bridge */ void mo12204oOOoooOOoo() {
        super.mo12204oOOoooOOoo();
    }

    @Override // com.shortreel.base.util.Popup.CommonPopupReport
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public /* bridge */ void mo12205oOoOoOoO(String str, String str2, Map map) {
        super.mo12205oOoOoOoO(str, str2, map);
    }

    @Override // com.shortreel.base.util.Popup.CommonPopupReport
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public /* bridge */ void mo12206oOooOoOooO(String str, String str2) {
        super.mo12206oOooOoOooO(str, str2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }
}
