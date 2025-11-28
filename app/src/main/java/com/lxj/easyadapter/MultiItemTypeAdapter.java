package com.lxj.easyadapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.ViewHolder;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0016\u0018\u0000 V*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003VWXB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00028\u00002\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bH\u0004¢\u0006\u0004\b \u0010\fJ'\u0010\"\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH\u0004¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J-\u0010&\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J!\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u000000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0004¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u00020\u00182\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0007R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00160?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010@R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00160?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010@R(\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000C8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u0004\u0018\u0001068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u00109R\u0014\u0010R\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010/R\u0011\u0010T\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bS\u0010/R\u0011\u0010U\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bK\u0010/¨\u0006Y"}, d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter;", "T", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lxj/easyadapter/ViewHolder;", "", "data", "<init>", "(Ljava/util/List;)V", "", m.nom, "", "O0o0oůO0o0oͻů", "(I)Z", "O0o0OŮO0o0OࢎŮ", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "O0oOoųO0oOoৈų", "(Landroid/view/ViewGroup;I)Lcom/lxj/easyadapter/ViewHolder;", "holder", "Landroid/view/View;", "itemView", "", "O0ooŵO0ooॷŵ", "(Lcom/lxj/easyadapter/ViewHolder;Landroid/view/View;)V", IVideoEventLogger.LOG_CALLBACK_TIME, "", "payloads", "O00ooťO00ooӂť", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "O0o00ŬO0o00̹Ŭ", "viewHolder", "O0oooŷO0oooـŷ", "(Landroid/view/ViewGroup;Lcom/lxj/easyadapter/ViewHolder;I)V", "O0oO0űO0oO0ƙű", "(Lcom/lxj/easyadapter/ViewHolder;I)V", "O0oOOŲO0oOOࢲŲ", "(Lcom/lxj/easyadapter/ViewHolder;ILjava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "O0oo0ŴO0oo0ဉŴ", "(Lcom/lxj/easyadapter/ViewHolder;)V", "getItemCount", "()I", "Lcom/lxj/easyadapter/ItemDelegate;", "itemViewDelegate", "O000oŠO000o͗Š", "(Lcom/lxj/easyadapter/ItemDelegate;)Lcom/lxj/easyadapter/MultiItemTypeAdapter;", "Oo00oƀOo00oરƀ", "()Z", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "onItemClickListener", "OOoOŽOOoOࣗŽ", "(Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;)V", "oOOooşoOOooವş", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "mHeaderViews", "mFootViews", "Lcom/lxj/easyadapter/ItemDelegateManager;", "O0O0oŦO0O0oࢼŦ", "Lcom/lxj/easyadapter/ItemDelegateManager;", "getMItemDelegateManager", "()Lcom/lxj/easyadapter/ItemDelegateManager;", "setMItemDelegateManager", "(Lcom/lxj/easyadapter/ItemDelegateManager;)V", "mItemDelegateManager", "O0OOoŨO0OOoચŨ", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "getMOnItemClickListener", "()Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "setMOnItemClickListener", "mOnItemClickListener", "O0OooūO0Oooېū", "realItemCount", "O0Oo0ũO0Oo0ಒũ", "headersCount", "footersCount", "Companion", "OnItemClickListener", "SimpleOnItemClickListener", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes6.dex */
public class MultiItemTypeAdapter<T> extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray mHeaderViews;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray mFootViews;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters and from kotlin metadata */
    public ItemDelegateManager mItemDelegateManager;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and from kotlin metadata */
    public OnItemClickListener mOnItemClickListener;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public List data;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", m.nom, "", "oOooOęoOooOၑę", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "oOoooĚoOoooюĚ", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)Z", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface OnItemClickListener {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        void mo11941oOooOoOooO(View view, RecyclerView.ViewHolder holder, int position);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        boolean mo11942oOooooOooo(View view, RecyclerView.ViewHolder holder, int position);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$SimpleOnItemClickListener;", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "", m.nom, "", "oOooOęoOooOၑę", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "oOoooĚoOoooюĚ", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)Z", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class SimpleOnItemClickListener implements OnItemClickListener {
        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        /* renamed from: oOooOęoOooOၑę */
        public void mo11941oOooOoOooO(View view, RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.OnItemClickListener
        /* renamed from: oOoooĚoOoooюĚ */
        public boolean mo11942oOooooOooo(View view, RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            return false;
        }
    }

    /* renamed from: com.lxj.easyadapter.MultiItemTypeAdapter$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends Lambda implements Function3 {
        public oOooOoOooO() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m11943oOooOoOooO((GridLayoutManager) obj, (GridLayoutManager.SpanSizeLookup) obj2, ((Number) obj3).intValue());
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Integer m11943oOooOoOooO(GridLayoutManager layoutManager, GridLayoutManager.SpanSizeLookup oldLookup, int i) {
            Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
            Intrinsics.checkNotNullParameter(oldLookup, "oldLookup");
            int itemViewType = MultiItemTypeAdapter.this.getItemViewType(i);
            int spanSize = (MultiItemTypeAdapter.this.mHeaderViews.get(itemViewType) == null && MultiItemTypeAdapter.this.mFootViews.get(itemViewType) == null) ? oldLookup.getSpanSize(i) : layoutManager.getSpanCount();
            return Integer.valueOf(spanSize);
        }
    }

    public MultiItemTypeAdapter(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.mHeaderViews = new SparseArray();
        this.mFootViews = new SparseArray();
        this.mItemDelegateManager = new ItemDelegateManager();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static /* synthetic */ void m11918O0O0oO0O0o(MultiItemTypeAdapter multiItemTypeAdapter, ViewHolder viewHolder, Object obj, List list, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convert");
        }
        if ((i & 4) != 0) {
            list = null;
        }
        multiItemTypeAdapter.m11926O00ooO00oo(viewHolder, obj, list);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final void m11919OOOoOOOo(MultiItemTypeAdapter this$0, ViewHolder viewHolder, View v) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewHolder, "$viewHolder");
        if (this$0.mOnItemClickListener != null) {
            int adapterPosition = viewHolder.getAdapterPosition() - this$0.m11928O0Oo0O0Oo0();
            OnItemClickListener onItemClickListener = this$0.mOnItemClickListener;
            Intrinsics.checkNotNull(onItemClickListener);
            Intrinsics.checkNotNullExpressionValue(v, "v");
            onItemClickListener.mo11941oOooOoOooO(v, viewHolder, adapterPosition);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static final boolean m11920OOo0OOo0(MultiItemTypeAdapter this$0, ViewHolder viewHolder, View v) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewHolder, "$viewHolder");
        if (this$0.mOnItemClickListener == null) {
            return false;
        }
        int adapterPosition = viewHolder.getAdapterPosition() - this$0.m11928O0Oo0O0Oo0();
        OnItemClickListener onItemClickListener = this$0.mOnItemClickListener;
        Intrinsics.checkNotNull(onItemClickListener);
        Intrinsics.checkNotNullExpressionValue(v, "v");
        return onItemClickListener.mo11942oOooooOooo(v, viewHolder, adapterPosition);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final MultiItemTypeAdapter m11925O000oO000o(ItemDelegate itemViewDelegate) {
        Intrinsics.checkNotNullParameter(itemViewDelegate, "itemViewDelegate");
        this.mItemDelegateManager.m11916oOooOoOooO(itemViewDelegate);
        return this;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m11926O00ooO00oo(ViewHolder holder, Object t, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.mItemDelegateManager.m11917oOooooOooo(holder, t, holder.getAdapterPosition() - m11928O0Oo0O0Oo0(), payloads);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int m11927O0OOoO0OOo() {
        return this.mFootViews.size();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final int m11928O0Oo0O0Oo0() {
        return this.mHeaderViews.size();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final int m11929O0OooO0Ooo() {
        return (getItemCount() - m11928O0Oo0O0Oo0()) - m11927O0OOoO0OOo();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean m11930O0o00O0o00(int viewType) {
        return true;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m11931O0o0OO0o0O(int position) {
        return position >= m11928O0Oo0O0Oo0() + m11929O0OooO0Ooo();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean m11932O0o0oO0o0o(int position) {
        return position < m11928O0Oo0O0Oo0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (m11932O0o0oO0o0o(position) || m11931O0o0OO0o0O(position)) {
            return;
        }
        m11918O0O0oO0O0o(this, holder, this.data.get(position - m11928O0Oo0O0Oo0()), null, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int position, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (m11932O0o0oO0o0o(position) || m11931O0o0OO0o0O(position)) {
            return;
        }
        m11926O00ooO00oo(holder, this.data.get(position - m11928O0Oo0O0Oo0()), payloads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.mHeaderViews.get(viewType) != null) {
            ViewHolder.Companion companion = ViewHolder.INSTANCE;
            Object obj = this.mHeaderViews.get(viewType);
            Intrinsics.checkNotNull(obj);
            return companion.m11949oOooooOooo((View) obj);
        }
        if (this.mFootViews.get(viewType) != null) {
            ViewHolder.Companion companion2 = ViewHolder.INSTANCE;
            Object obj2 = this.mFootViews.get(viewType);
            Intrinsics.checkNotNull(obj2);
            return companion2.m11949oOooooOooo((View) obj2);
        }
        int iMo11910oOoOoOoO = this.mItemDelegateManager.m11915oOoOoOoO(viewType).mo11910oOoOoOoO();
        ViewHolder.Companion companion3 = ViewHolder.INSTANCE;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        ViewHolder viewHolderM11948oOooOoOooO = companion3.m11948oOooOoOooO(context, parent, iMo11910oOoOoOoO);
        m11938O0ooO0oo(viewHolderM11948oOooOoOooO, viewHolderM11948oOooOoOooO.getConvertView());
        m11937O0oooO0ooo(parent, viewHolderM11948oOooOoOooO, viewType);
        return viewHolderM11948oOooOoOooO;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int layoutPosition = holder.getLayoutPosition();
        if (m11932O0o0oO0o0o(layoutPosition) || m11931O0o0OO0o0O(layoutPosition)) {
            WrapperUtils.f13374oOooOoOooO.m11951oOooooOooo(holder);
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final void m11937O0oooO0ooo(ViewGroup parent, final ViewHolder viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (m11930O0o00O0o00(viewType)) {
            viewHolder.getConvertView().setOnClickListener(new View.OnClickListener() { // from class: com.lxj.easyadapter.oOooOęoOooOၑę
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MultiItemTypeAdapter.m11919OOOoOOOo(this.f13379oOOoooOOoo, viewHolder, view);
                }
            });
            viewHolder.getConvertView().setOnLongClickListener(new View.OnLongClickListener() { // from class: com.lxj.easyadapter.oOoooĚoOoooюĚ
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return MultiItemTypeAdapter.m11920OOo0OOo0(this.f13381oOOoooOOoo, viewHolder, view);
                }
            });
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final void m11938O0ooO0oo(ViewHolder holder, View itemView) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m11939OOoOOOoO(OnItemClickListener onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.mOnItemClickListener = onItemClickListener;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final boolean m11940Oo00oOo00o() {
        return this.mItemDelegateManager.m11914oOOoooOOoo() > 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m11928O0Oo0O0Oo0() + m11927O0OOoO0OOo() + this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return m11932O0o0oO0o0o(position) ? this.mHeaderViews.keyAt(position) : m11931O0o0OO0o0O(position) ? this.mFootViews.keyAt((position - m11928O0Oo0O0Oo0()) - m11929O0OooO0Ooo()) : !m11940Oo00oOo00o() ? super.getItemViewType(position) : this.mItemDelegateManager.m11913O000oO000o(this.data.get(position - m11928O0Oo0O0Oo0()), position - m11928O0Oo0O0Oo0());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        WrapperUtils.f13374oOooOoOooO.m11950oOooOoOooO(recyclerView, new oOooOoOooO());
    }
}
