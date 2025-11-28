package com.shortreel.base.util.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.shortreel.drama.R$id;
import com.shortreel.drama.R$layout;
import com.shortreel.drama.R$styleable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ^2\u00020\u0001:\u0001^B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0004\b(\u0010\"J9\u0010,\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\n¢\u0006\u0004\b.\u0010\fR\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00100R\u0014\u00104\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u00103R\u0014\u00106\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u00103R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00103R\u0014\u00109\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u00103R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u00103R\u0018\u0010<\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00103R\u0014\u0010C\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00103R\u0014\u0010E\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00103R\u0014\u0010G\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u00103R\u0014\u0010I\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00103R$\u0010N\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u00103\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010Z\u001a\u0012\u0012\u0004\u0012\u00020\u00060Vj\b\u0012\u0004\u0012\u00020\u0006`W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/shortreel/base/util/view/StatusContentLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "oOOooşoOOooವş", "()V", "layoutId", "Landroid/view/View;", "oOoooĚoOoooюĚ", "(I)Landroid/view/View;", "viewId", "O0o0OŮO0o0OࢎŮ", "(I)V", "", "object", "", "hint", "oOooOęoOooOၑę", "(Ljava/lang/Object;Ljava/lang/String;)V", "onFinishInflate", "Landroid/view/View$OnClickListener;", "onRetryClickListener", "setOnRetryClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "O00ooťO00ooӂť", "(ILandroid/view/ViewGroup$LayoutParams;)V", "view", "O0O0oŦO0O0oࢼŦ", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "O0o00ŬO0o00̹Ŭ", "(Landroid/view/ViewGroup$LayoutParams;)V", "O0Oo0ũO0Oo0ಒũ", "width", "height", "loadingUrl", "O0OooūO0Oooېū", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;IILjava/lang/String;)V", "oOoOŞoOoO๓Ş", "Landroid/widget/FrameLayout$LayoutParams;", "Landroid/widget/FrameLayout$LayoutParams;", "DEFAULT_LAYOUT_PARAMS", "O000oŠO000o͗Š", "I", "STATUS_CONTENT", "STATUS_LOADING", "STATUS_EMPTY", "O0OOoŨO0OOoચŨ", "STATUS_ERROR", "STATUS_NO_NETWORK", "NULL_RESOURCE_ID", "Landroid/view/View;", "mEmptyView", "mLoadingView", "O0o0oůO0o0oͻů", "mContentView", "O0oO0űO0oO0ƙű", "mEmptyViewResId", "O0oOOŲO0oOOࢲŲ", "mErrorViewResId", "O0oOoųO0oOoৈų", "mLoadingViewResId", "O0oo0ŴO0oo0ဉŴ", "mNoNetworkViewResId", "O0ooŵO0ooॷŵ", "mContentViewResId", "value", "O0oooŷO0oooـŷ", "getViewStatus", "()I", "viewStatus", "Landroid/view/LayoutInflater;", "OOOoźOOOoօź", "Landroid/view/LayoutInflater;", "mInflater", "OOo0ŻOOo0૭Ż", "Landroid/view/View$OnClickListener;", "mOnRetryClickListener", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "OOoOŽOOoOࣗŽ", "Ljava/util/ArrayList;", "mOtherIds", "getViewLayoutParams", "()Landroid/widget/FrameLayout$LayoutParams;", "viewLayoutParams", "Companion", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StatusContentLayout extends FrameLayout {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final int STATUS_CONTENT;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final int STATUS_LOADING;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final int STATUS_EMPTY;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final int STATUS_ERROR;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public final int STATUS_NO_NETWORK;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public final int NULL_RESOURCE_ID;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public View mEmptyView;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public View mLoadingView;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters and from kotlin metadata */
    public View mContentView;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and from kotlin metadata */
    public final int mEmptyViewResId;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and from kotlin metadata */
    public final int mErrorViewResId;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and from kotlin metadata */
    public final int mLoadingViewResId;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and from kotlin metadata */
    public final int mNoNetworkViewResId;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and from kotlin metadata */
    public int viewStatus;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and from kotlin metadata */
    public final int mContentViewResId;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public final LayoutInflater mInflater;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from kotlin metadata */
    public View.OnClickListener mOnRetryClickListener;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters and from kotlin metadata */
    public final ArrayList mOtherIds;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public FrameLayout.LayoutParams DEFAULT_LAYOUT_PARAMS;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusContentLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ void m12340O0OOoO0OOo(StatusContentLayout statusContentLayout, int i, ViewGroup.LayoutParams layoutParams, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = statusContentLayout.mEmptyViewResId;
        }
        if ((i2 & 2) != 0) {
            layoutParams = statusContentLayout.getViewLayoutParams();
        }
        statusContentLayout.m12342O00ooO00oo(i, layoutParams);
    }

    private final FrameLayout.LayoutParams getViewLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m12341O000oO000o() {
        m12340O0OOoO0OOo(this, 0, null, 3, null);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m12342O00ooO00oo(int layoutId, ViewGroup.LayoutParams layoutParams) {
        m12343O0O0oO0O0o(m12351oOooooOooo(layoutId), layoutParams);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m12343O0O0oO0O0o(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        m12350oOooOoOooO(view, "Empty View is null!");
        this.viewStatus = this.STATUS_EMPTY;
        if (this.mEmptyView == null) {
            this.mEmptyView = view;
            if (this.mOnRetryClickListener != null) {
                Intrinsics.checkNotNull(view);
                view.setOnClickListener(this.mOnRetryClickListener);
            }
            ArrayList arrayList = this.mOtherIds;
            View view2 = this.mEmptyView;
            Intrinsics.checkNotNull(view2);
            arrayList.add(Integer.valueOf(view2.getId()));
            addView(this.mEmptyView, 0, layoutParams);
        }
        View view3 = this.mEmptyView;
        Intrinsics.checkNotNull(view3);
        m12347O0o0OO0o0O(view3.getId());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m12344O0Oo0O0Oo0(int layoutId, ViewGroup.LayoutParams layoutParams) {
        m12345O0OooO0Ooo(m12351oOooooOooo(layoutId), layoutParams, 0, 0, "");
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m12345O0OooO0Ooo(View view, ViewGroup.LayoutParams layoutParams, int width, int height, String loadingUrl) {
        Intrinsics.checkNotNullParameter(view, "view");
        m12350oOooOoOooO(view, "Loading View is null!");
        this.viewStatus = this.STATUS_LOADING;
        if (this.mLoadingView == null) {
            this.mLoadingView = view;
            Intrinsics.checkNotNull(view);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R$id.progressLoading);
            if (width > 0 && height > 0) {
                ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.width = -2;
                layoutParams3.height = -2;
                lottieAnimationView.setLayoutParams(layoutParams3);
            }
            ArrayList arrayList = this.mOtherIds;
            View view2 = this.mLoadingView;
            Intrinsics.checkNotNull(view2);
            arrayList.add(Integer.valueOf(view2.getId()));
            addView(this.mLoadingView, 0, layoutParams);
        }
        View view3 = this.mLoadingView;
        Intrinsics.checkNotNull(view3);
        m12347O0o0OO0o0O(view3.getId());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m12346O0o00O0o00(ViewGroup.LayoutParams layoutParams) {
        m12344O0Oo0O0Oo0(this.mLoadingViewResId, layoutParams);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m12347O0o0OO0o0O(int viewId) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            childAt.setVisibility(childAt.getId() == viewId ? 0 : 8);
        }
    }

    public final int getViewStatus() {
        return this.viewStatus;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m12348oOOoooOOoo() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            childAt.setVisibility(this.mOtherIds.contains(Integer.valueOf(childAt.getId())) ? 8 : 0);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m12349oOoOoOoO() {
        int i;
        this.DEFAULT_LAYOUT_PARAMS = new FrameLayout.LayoutParams(-1, -1);
        this.viewStatus = this.STATUS_CONTENT;
        if (this.mContentView == null && (i = this.mContentViewResId) != this.NULL_RESOURCE_ID) {
            View viewInflate = this.mInflater.inflate(i, (ViewGroup) null);
            this.mContentView = viewInflate;
            addView(viewInflate, 0, this.DEFAULT_LAYOUT_PARAMS);
        }
        m12348oOOoooOOoo();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m12350oOooOoOooO(Object object, String hint) {
        if (object == null) {
            throw new NullPointerException(hint);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final View m12351oOooooOooo(int layoutId) {
        View viewInflate = this.mInflater.inflate(layoutId, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m12349oOoOoOoO();
    }

    public final void setOnRetryClickListener(@Nullable View.OnClickListener onRetryClickListener) {
        this.mOnRetryClickListener = onRetryClickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusContentLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StatusContentLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.STATUS_LOADING = 1;
        this.STATUS_EMPTY = 2;
        this.STATUS_ERROR = 3;
        this.STATUS_NO_NETWORK = 4;
        this.NULL_RESOURCE_ID = -1;
        this.mOtherIds = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.reelact_StatusView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mEmptyViewResId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.reelact_StatusView_emptyView, R$layout.reelact__vw_state_empty);
        this.mErrorViewResId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.reelact_StatusView_emptyView, R$layout.reelact__vw_state_error);
        this.mLoadingViewResId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.reelact_StatusView_emptyView, R$layout.reelact__vw_state_loading);
        this.mNoNetworkViewResId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.reelact_StatusView_emptyView, R$layout.reelact__vw_state_no_network);
        this.mContentViewResId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.reelact_StatusView_emptyView, -1);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.mInflater = layoutInflaterFrom;
    }

    public /* synthetic */ StatusContentLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
