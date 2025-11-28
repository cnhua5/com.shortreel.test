package com.chad.library.adapter4.loadState.trailing;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter4.R$id;
import com.chad.library.adapter4.R$layout;
import com.chad.library.adapter4.loadState.LoadState;
import com.chad.library.adapter4.loadState.trailing.DefaultTrailingLoadStateAdapter;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/chad/library/adapter4/loadState/trailing/DefaultTrailingLoadStateAdapter;", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "Lcom/chad/library/adapter4/loadState/trailing/DefaultTrailingLoadStateAdapter$TrailingLoadStateVH;", "", "isLoadEndDisplay", "<init>", "(Z)V", "Landroid/view/ViewGroup;", "parent", "Lcom/chad/library/adapter4/loadState/LoadState;", "loadState", "O0ooŵO0ooॷŵ", "(Landroid/view/ViewGroup;Lcom/chad/library/adapter4/loadState/LoadState;)Lcom/chad/library/adapter4/loadState/trailing/DefaultTrailingLoadStateAdapter$TrailingLoadStateVH;", "holder", "", "O0oo0ŴO0oo0ဉŴ", "(Lcom/chad/library/adapter4/loadState/trailing/DefaultTrailingLoadStateAdapter$TrailingLoadStateVH;Lcom/chad/library/adapter4/loadState/LoadState;)V", "", "oOOooşoOOooವş", "(Lcom/chad/library/adapter4/loadState/LoadState;)I", "TrailingLoadStateVH", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DefaultTrailingLoadStateAdapter extends TrailingLoadStateAdapter<TrailingLoadStateVH> {
    public DefaultTrailingLoadStateAdapter() {
        this(false, 1, null);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final void m7103O0oooO0ooo(DefaultTrailingLoadStateAdapter defaultTrailingLoadStateAdapter, View view) {
        defaultTrailingLoadStateAdapter.m7115O0OooO0Ooo();
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final void m7104OOOoOOOo(DefaultTrailingLoadStateAdapter defaultTrailingLoadStateAdapter, View view) {
        defaultTrailingLoadStateAdapter.m7116O0o00O0o00();
    }

    @Override // com.chad.library.adapter4.loadState.LoadStateAdapter
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo7083O000oO000o(TrailingLoadStateVH holder, LoadState loadState) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        if (loadState instanceof LoadState.NotLoading) {
            if (loadState.getEndOfPaginationReached()) {
                holder.getLoadCompleteView().setVisibility(8);
                holder.getLoadingView().setVisibility(8);
                holder.getLoadFailView().setVisibility(8);
                holder.getLoadEndView().setVisibility(0);
                return;
            }
            holder.getLoadCompleteView().setVisibility(0);
            holder.getLoadingView().setVisibility(8);
            holder.getLoadFailView().setVisibility(8);
            holder.getLoadEndView().setVisibility(8);
            return;
        }
        if (loadState instanceof LoadState.Loading) {
            holder.getLoadCompleteView().setVisibility(8);
            holder.getLoadingView().setVisibility(0);
            holder.getLoadFailView().setVisibility(8);
            holder.getLoadEndView().setVisibility(8);
            return;
        }
        if (loadState instanceof LoadState.Error) {
            holder.getLoadCompleteView().setVisibility(8);
            holder.getLoadingView().setVisibility(8);
            holder.getLoadFailView().setVisibility(0);
            holder.getLoadEndView().setVisibility(8);
            return;
        }
        if (!(loadState instanceof LoadState.None)) {
            throw new NoWhenBranchMatchedException();
        }
        holder.getLoadCompleteView().setVisibility(8);
        holder.getLoadingView().setVisibility(8);
        holder.getLoadFailView().setVisibility(8);
        holder.getLoadEndView().setVisibility(8);
    }

    @Override // com.chad.library.adapter4.loadState.LoadStateAdapter
    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TrailingLoadStateVH mo7084O00ooO00oo(ViewGroup parent, LoadState loadState) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        TrailingLoadStateVH trailingLoadStateVH = new TrailingLoadStateVH(parent, null, 2, 0 == true ? 1 : 0);
        trailingLoadStateVH.getLoadFailView().setOnClickListener(new View.OnClickListener() { // from class: o0Oo0Ƹo0Oo0۝Ƹ.oOooOęoOooOၑę
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultTrailingLoadStateAdapter.m7103O0oooO0ooo(this.f17098oOOoooOOoo, view);
            }
        });
        trailingLoadStateVH.getLoadCompleteView().setOnClickListener(new View.OnClickListener() { // from class: o0Oo0Ƹo0Oo0۝Ƹ.oOoooĚoOoooюĚ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DefaultTrailingLoadStateAdapter.m7104OOOoOOOo(this.f17099oOOoooOOoo, view);
            }
        });
        return trailingLoadStateVH;
    }

    @Override // com.chad.library.adapter4.loadState.LoadStateAdapter
    /* renamed from: oOOooşoOOooವş */
    public int mo7086oOOoooOOoo(LoadState loadState) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        return R$layout.brvah_trailing_load_more;
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/chad/library/adapter4/loadState/trailing/DefaultTrailingLoadStateAdapter$TrailingLoadStateVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "view", "<init>", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "O000oŠO000o͗Š", "Landroid/view/View;", "oOooOęoOooOၑę", "()Landroid/view/View;", "loadCompleteView", "O00ooťO00ooӂť", "oOOooşoOOooವş", "loadingView", "O0O0oŦO0O0oࢼŦ", "oOoOŞoOoO๓Ş", "loadFailView", "O0OOoŨO0OOoચŨ", "oOoooĚoOoooюĚ", "loadEndView", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TrailingLoadStateVH extends RecyclerView.ViewHolder {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
        public final View loadCompleteView;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
        public final View loadingView;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
        public final View loadFailView;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
        public final View loadEndView;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ TrailingLoadStateVH(ViewGroup viewGroup, View view, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.brvah_trailing_load_more, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
            }
            this(viewGroup, view);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from getter */
        public final View getLoadingView() {
            return this.loadingView;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from getter */
        public final View getLoadFailView() {
            return this.loadFailView;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
        public final View getLoadCompleteView() {
            return this.loadCompleteView;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
        public final View getLoadEndView() {
            return this.loadEndView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrailingLoadStateVH(ViewGroup parent, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = this.itemView.findViewById(R$id.load_more_load_complete_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.loadCompleteView = viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R$id.load_more_loading_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.loadingView = viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R$id.load_more_load_fail_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.loadFailView = viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R$id.load_more_load_end_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.loadEndView = viewFindViewById4;
        }
    }

    public DefaultTrailingLoadStateAdapter(boolean z) {
        super(z);
    }

    public /* synthetic */ DefaultTrailingLoadStateAdapter(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
