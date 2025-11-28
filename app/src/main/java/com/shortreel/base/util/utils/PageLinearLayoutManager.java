package com.shortreel.base.util.utils;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.shortreel.base.util.utils.PageLinearLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 32\u00020\u0001:\u000243B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\u000fR\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\n\u0010\u0010\u001a\u00060\u000fR\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\n\u0010\u0010\u001a\u00060\u000fR\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/shortreel/base/util/utils/PageLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "", "orientation", "", "reverseLayout", "<init>", "(Landroid/content/Context;IZ)V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "", "onAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroidx/recyclerview/widget/RecyclerView$Recycler;", "recycler", "Landroidx/recyclerview/widget/RecyclerView$State;", "state", "onLayoutChildren", "(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V", "onScrollStateChanged", "(I)V", "dy", "scrollVerticallyBy", "(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I", "dx", "scrollHorizontallyBy", "Lcom/shortreel/base/util/utils/PageLinearLayoutManager$OnViewPagerListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "O0oO0űO0oO0ƙű", "(Lcom/shortreel/base/util/utils/PageLinearLayoutManager$OnViewPagerListener;)V", "O0o0oůO0o0oͻů", "()V", "Landroidx/recyclerview/widget/PagerSnapHelper;", "oOOooşoOOooವş", "Landroidx/recyclerview/widget/PagerSnapHelper;", "mPagerSnapHelper", "O000oŠO000o͗Š", "Lcom/shortreel/base/util/utils/PageLinearLayoutManager$OnViewPagerListener;", "mOnViewPagerListener", "O00ooťO00ooӂť", "Landroidx/recyclerview/widget/RecyclerView;", "mRecyclerView", "O0O0oŦO0O0oࢼŦ", "I", "mDrift", "Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;", "O0OOoŨO0OOoચŨ", "Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;", "mChildAttachStateChangeListener", "Companion", "OnViewPagerListener", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PageLinearLayoutManager extends LinearLayoutManager {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public OnViewPagerListener mOnViewPagerListener;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public RecyclerView mRecyclerView;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public int mDrift;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public final RecyclerView.OnChildAttachStateChangeListener mChildAttachStateChangeListener;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public PagerSnapHelper mPagerSnapHelper;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/shortreel/base/util/utils/PageLinearLayoutManager$OnViewPagerListener;", "", "", "oOoooĚoOoooюĚ", "()V", "", "var1", "", "var2", "oOooOęoOooOၑę", "(ZI)V", "oOoOŞoOoO๓Ş", "(IZ)V", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnViewPagerListener {
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        void mo12247oOoOoOoO(int var1, boolean var2);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo12248oOooOoOooO(boolean var1, int var2);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        void mo12249oOooooOooo();
    }

    public PageLinearLayoutManager(Context context, int i, boolean z) {
        super(context, i, z);
        this.mChildAttachStateChangeListener = new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.shortreel.base.util.utils.PageLinearLayoutManager$mChildAttachStateChangeListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.f13885oOooOoOooO.mOnViewPagerListener == null || this.f13885oOooOoOooO.getChildCount() != 1) {
                    return;
                }
                PageLinearLayoutManager.OnViewPagerListener onViewPagerListener = this.f13885oOooOoOooO.mOnViewPagerListener;
                Intrinsics.checkNotNull(onViewPagerListener);
                onViewPagerListener.mo12249oOooooOooo();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.f13885oOooOoOooO.mDrift >= 0) {
                    if (this.f13885oOooOoOooO.mOnViewPagerListener != null) {
                        PageLinearLayoutManager.OnViewPagerListener onViewPagerListener = this.f13885oOooOoOooO.mOnViewPagerListener;
                        Intrinsics.checkNotNull(onViewPagerListener);
                        onViewPagerListener.mo12248oOooOoOooO(true, this.f13885oOooOoOooO.getPosition(view));
                        return;
                    }
                    return;
                }
                if (this.f13885oOooOoOooO.mOnViewPagerListener != null) {
                    PageLinearLayoutManager.OnViewPagerListener onViewPagerListener2 = this.f13885oOooOoOooO.mOnViewPagerListener;
                    Intrinsics.checkNotNull(onViewPagerListener2);
                    onViewPagerListener2.mo12248oOooOoOooO(false, this.f13885oOooOoOooO.getPosition(view));
                }
            }
        };
        m12245O0o0oO0o0o();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m12245O0o0oO0o0o() {
        this.mPagerSnapHelper = new PagerSnapHelper();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m12246O0oO0O0oO0(OnViewPagerListener listener) {
        this.mOnViewPagerListener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAttachedToWindow(view);
        PagerSnapHelper pagerSnapHelper = this.mPagerSnapHelper;
        Intrinsics.checkNotNull(pagerSnapHelper);
        pagerSnapHelper.attachToRecyclerView(view);
        this.mRecyclerView = view;
        Intrinsics.checkNotNull(view);
        view.addOnChildAttachStateChangeListener(this.mChildAttachStateChangeListener);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutChildren(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int state) {
        if (state == 0) {
            PagerSnapHelper pagerSnapHelper = this.mPagerSnapHelper;
            Intrinsics.checkNotNull(pagerSnapHelper);
            View viewFindSnapView = pagerSnapHelper.findSnapView(this);
            if (viewFindSnapView != null) {
                int position = getPosition(viewFindSnapView);
                if (this.mOnViewPagerListener == null || getChildCount() != 1) {
                    return;
                }
                OnViewPagerListener onViewPagerListener = this.mOnViewPagerListener;
                Intrinsics.checkNotNull(onViewPagerListener);
                onViewPagerListener.mo12247oOoOoOoO(position, position == getItemCount() - 1);
                return;
            }
            return;
        }
        if (state == 1) {
            PagerSnapHelper pagerSnapHelper2 = this.mPagerSnapHelper;
            Intrinsics.checkNotNull(pagerSnapHelper2);
            View viewFindSnapView2 = pagerSnapHelper2.findSnapView(this);
            if (viewFindSnapView2 != null) {
                getPosition(viewFindSnapView2);
                return;
            }
            return;
        }
        if (state != 2) {
            return;
        }
        PagerSnapHelper pagerSnapHelper3 = this.mPagerSnapHelper;
        Intrinsics.checkNotNull(pagerSnapHelper3);
        View viewFindSnapView3 = pagerSnapHelper3.findSnapView(this);
        if (viewFindSnapView3 != null) {
            getPosition(viewFindSnapView3);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        this.mDrift = dx;
        return super.scrollHorizontallyBy(dx, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy, RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        this.mDrift = dy;
        return super.scrollVerticallyBy(dy, recycler, state);
    }
}
