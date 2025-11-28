package com.chad.library.adapter4.loadState.trailing;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.chad.library.adapter4.loadState.LoadState;
import com.chad.library.adapter4.loadState.LoadStateAdapter;
import com.chad.library.adapter4.loadState.trailing.TrailingLoadStateAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00013B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0005\u0010\"R(\u0010(\u001a\u0004\u0018\u00010\u00192\b\u0010#\u001a\u0004\u0018\u00010\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\"\u0010)\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010\u0007R\"\u00100\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!¨\u00064"}, d2 = {"Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/chad/library/adapter4/loadState/LoadStateAdapter;", "", "isLoadEndDisplay", "<init>", "(Z)V", "", "O0o0OŮO0o0OࢎŮ", "()V", "Lcom/chad/library/adapter4/loadState/LoadState;", "loadState", "oOooOęoOooOၑę", "(Lcom/chad/library/adapter4/loadState/LoadState;)Z", "holder", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "", "itemCount", "currentPosition", "O0Oo0ũO0Oo0ಒũ", "(II)V", "O0o00ŬO0o00̹Ŭ", "O0OooūO0Oooېū", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "O0oO0űO0oO0ƙű", "(Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;)Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter;", "", "toString", "()Ljava/lang/String;", "O0O0oŦO0O0oࢼŦ", "Z", "()Z", "value", "O0OOoŨO0OOoચŨ", "Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "getOnTrailingListener", "()Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "onTrailingListener", "isAutoLoadMore", "setAutoLoadMore", "I", "getPreloadSize", "()I", "setPreloadSize", "(I)V", "preloadSize", "mNotFullPageNextLoadFlag", "mDelayNextLoadFlag", "OnTrailingListener", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class TrailingLoadStateAdapter<VH extends RecyclerView.ViewHolder> extends LoadStateAdapter<VH> {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public final boolean isLoadEndDisplay;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public OnTrailingListener onTrailingListener;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public boolean isAutoLoadMore;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from kotlin metadata */
    public int preloadSize;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters and from kotlin metadata */
    public boolean mNotFullPageNextLoadFlag;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and from kotlin metadata */
    public boolean mDelayNextLoadFlag;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/loadState/trailing/TrailingLoadStateAdapter$OnTrailingListener;", "", "", "oOooOęoOooOၑę", "()V", "oOoOŞoOoO๓Ş", "", "oOoooĚoOoooюĚ", "()Z", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnTrailingListener {
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        void mo7118oOoOoOoO();

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo7119oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        default boolean mo7120oOooooOooo() {
            return true;
        }
    }

    public TrailingLoadStateAdapter() {
        this(false, 1, null);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    private final void m7112O0o0OO0o0O() {
        RecyclerView recyclerView;
        if (this.isAutoLoadMore) {
            OnTrailingListener onTrailingListener = this.onTrailingListener;
            if ((onTrailingListener != null && !onTrailingListener.mo7120oOooooOooo()) || this.mNotFullPageNextLoadFlag || this.mDelayNextLoadFlag || !(getLoadState() instanceof LoadState.NotLoading) || getLoadState().getEndOfPaginationReached() || (recyclerView = getRecyclerView()) == null) {
                return;
            }
            if (!recyclerView.isComputingLayout()) {
                m7116O0o00O0o00();
            } else {
                this.mDelayNextLoadFlag = true;
                recyclerView.post(new Runnable() { // from class: o0Oo0Ƹo0Oo0۝Ƹ.oOoOŞoOoO๓Ş
                    @Override // java.lang.Runnable
                    public final void run() {
                        TrailingLoadStateAdapter.m7113O0o0oO0o0o(this.f17097oOOoooOOoo);
                    }
                });
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final void m7113O0o0oO0o0o(TrailingLoadStateAdapter trailingLoadStateAdapter) {
        trailingLoadStateAdapter.mDelayNextLoadFlag = false;
        trailingLoadStateAdapter.m7116O0o00O0o00();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m7114O0Oo0O0Oo0(int itemCount, int currentPosition) {
        int i;
        if (currentPosition <= itemCount - 1 && (i = this.preloadSize) > 0 && (itemCount - currentPosition) - 1 <= i) {
            m7112O0o0OO0o0O();
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m7115O0OooO0Ooo() {
        m7085O0O0oO0O0o(LoadState.Loading.f8440oOooooOooo);
        OnTrailingListener onTrailingListener = this.onTrailingListener;
        if (onTrailingListener != null) {
            onTrailingListener.mo7118oOoOoOoO();
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m7116O0o00O0o00() {
        m7085O0O0oO0O0o(LoadState.Loading.f8440oOooooOooo);
        OnTrailingListener onTrailingListener = this.onTrailingListener;
        if (onTrailingListener != null) {
            onTrailingListener.mo7119oOooOoOooO();
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final TrailingLoadStateAdapter m7117O0oO0O0oO0(OnTrailingListener listener) {
        this.onTrailingListener = listener;
        return this;
    }

    @Override // com.chad.library.adapter4.loadState.LoadStateAdapter
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo7088oOooOoOooO(LoadState loadState) {
        Intrinsics.checkNotNullParameter(loadState, "loadState");
        if (super.mo7088oOooOoOooO(loadState)) {
            return true;
        }
        boolean z = loadState instanceof LoadState.NotLoading;
        if (!z || loadState.getEndOfPaginationReached()) {
            return this.isLoadEndDisplay && z && loadState.getEndOfPaginationReached();
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.preloadSize == 0) {
            m7112O0o0OO0o0O();
        }
    }

    public String toString() {
        return StringsKt.trimIndent("\n            TrailingLoadStateAdapter ->\n            [isLoadEndDisplay: " + this.isLoadEndDisplay + "],\n            [isAutoLoadMore: " + this.isAutoLoadMore + "],\n            [preloadSize: " + this.preloadSize + "],\n            [loadState: " + getLoadState() + "]\n        ");
    }

    public /* synthetic */ TrailingLoadStateAdapter(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public TrailingLoadStateAdapter(boolean z) {
        this.isLoadEndDisplay = z;
        this.isAutoLoadMore = true;
    }
}
