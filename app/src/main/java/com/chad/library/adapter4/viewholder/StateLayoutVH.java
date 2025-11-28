package com.chad.library.adapter4.viewholder;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter4.fullspan.FullSpanAdapterType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0012B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/chad/library/adapter4/viewholder/StateLayoutVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/chad/library/adapter4/fullspan/FullSpanAdapterType;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "stateView", "", "isUseStateViewSize", "Landroid/widget/FrameLayout;", "stateLayout", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;ZLandroid/widget/FrameLayout;)V", "", "oOooOęoOooOၑę", "(Landroid/view/View;Z)V", "O000oŠO000o͗Š", "Landroid/widget/FrameLayout;", "Companion", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StateLayoutVH extends RecyclerView.ViewHolder implements FullSpanAdapterType {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š, reason: from kotlin metadata */
    public final FrameLayout stateLayout;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/chad/library/adapter4/viewholder/StateLayoutVH$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "rootView", "Landroid/view/View;", "stateView", "", "isUseStateViewSize", "", "oOoooĚoOoooюĚ", "(Landroid/view/ViewGroup;Landroid/view/View;Z)V", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public final void m7128oOooooOooo(ViewGroup rootView, View stateView, boolean isUseStateViewSize) {
            if (stateView == null) {
                rootView.removeAllViews();
                return;
            }
            if (rootView.getChildCount() == 1 && Intrinsics.areEqual(rootView.getChildAt(0), stateView)) {
                return;
            }
            ViewParent parent = stateView.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(stateView);
            }
            if (stateView.getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                stateView.setLayoutParams(layoutParams);
            }
            if (isUseStateViewSize) {
                ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
                layoutParams2.height = stateView.getLayoutParams().height;
                layoutParams2.width = stateView.getLayoutParams().width;
                rootView.setLayoutParams(layoutParams2);
            }
            rootView.removeAllViews();
            rootView.addView(stateView);
        }

        private Companion() {
        }
    }

    public /* synthetic */ StateLayoutVH(ViewGroup viewGroup, View view, boolean z, FrameLayout frameLayout, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            INSTANCE.m7128oOooooOooo(frameLayout, view, z);
        }
        this(viewGroup, view, z, frameLayout);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m7126oOooOoOooO(View stateView, boolean isUseStateViewSize) {
        INSTANCE.m7128oOooooOooo(this.stateLayout, stateView, isUseStateViewSize);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateLayoutVH(ViewGroup parent, View view, boolean z, FrameLayout stateLayout) {
        super(stateLayout);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(stateLayout, "stateLayout");
        this.stateLayout = stateLayout;
    }
}
