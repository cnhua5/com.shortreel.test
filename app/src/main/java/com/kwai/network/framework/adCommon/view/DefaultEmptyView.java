package com.kwai.network.framework.adCommon.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.kwai.network.sdk.impl.R$id;
import com.kwai.network.sdk.impl.R$layout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0016J\u0016\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/kwai/network/framework/adCommon/view/DefaultEmptyView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "closeInvoke", "Lkotlin/Function0;", "", "ivClose", "Landroid/view/View;", "tvDesc", "Landroid/widget/TextView;", "tvQuit", "initViews", "contentView", "onClick", "v", "setOnCloseInvoke", "adCommon_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class DefaultEmptyView extends FrameLayout implements View.OnClickListener {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public View f13234O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Function0 f13235O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public View f13236oOOoooOOoo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultEmptyView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.kwai_network_default_empty, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "this");
        m11886oOooOoOooO(viewInflate);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m11886oOooOoOooO(View view) {
        View viewFindViewById = view.findViewById(R$id.kwai_network_tv_quit);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "contentView.findViewById….id.kwai_network_tv_quit)");
        this.f13236oOOoooOOoo = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.kwai_network_iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "contentView.findViewById…id.kwai_network_iv_close)");
        this.f13234O000oO000o = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.kwai_network_tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "contentView.findViewById….id.kwai_network_tv_desc)");
        View view2 = this.f13236oOOoooOOoo;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvQuit");
        }
        view2.setOnClickListener(this);
        View view3 = this.f13234O000oO000o;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        }
        view3.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Function0 function0 = this.f13235O00ooO00oo;
        if (function0 != null) {
        }
    }

    public final void setOnCloseInvoke(@Nullable Function0<Unit> closeInvoke) {
        this.f13235O00ooO00oo = closeInvoke;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultEmptyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.kwai_network_default_empty, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "this");
        m11886oOooOoOooO(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultEmptyView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.kwai_network_default_empty, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "this");
        m11886oOooOoOooO(viewInflate);
    }
}
