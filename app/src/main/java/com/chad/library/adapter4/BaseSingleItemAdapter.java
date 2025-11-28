package com.chad.library.adapter4;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00010\u0005B\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00012\b\u0010\n\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00012\b\u0010\n\u001a\u0004\u0018\u00018\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u000b2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010\n\u001a\u0004\u0018\u00018\u00002\b\u0010&\u001a\u0004\u0018\u00018\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010\b¨\u0006*"}, d2 = {"Lcom/chad/library/adapter4/BaseSingleItemAdapter;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "mItem", "<init>", "(Ljava/lang/Object;)V", "holder", "item", "", "OoooƝOoooैƝ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;)V", "", "payloads", "OooooƞOooooלƞ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "", m.nom, "Oo0o0ƄOo0o0కƄ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "Oo0oOƆOo0oOࡂƆ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;Ljava/util/List;)V", "items", "O0oooŷO0oooـŷ", "(Ljava/util/List;)I", "list", "Ljava/lang/Runnable;", "commitCallback", "submitList", "(Ljava/util/List;Ljava/lang/Runnable;)V", "", "collection", "O0O0oŦO0O0oࢼŦ", "(Ljava/util/Collection;Ljava/lang/Runnable;)V", "OOOoźOOOoօź", "Ljava/lang/Object;", "value", "getItem", "()Ljava/lang/Object;", "OoooOƟOoooOˡƟ", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseSingleItemAdapter<T, VH extends RecyclerView.ViewHolder> extends BaseQuickAdapter<Object, VH> {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public Object mItem;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseSingleItemAdapter() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo7020O0O0oO0O0o(Collection collection, Runnable commitCallback) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        throw new RuntimeException("Please use setItem()");
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: O0oooŷO0oooـŷ */
    public final int mo7025O0oooO0ooo(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return 1;
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public final void mo6993Oo0o0Oo0o0(RecyclerView.ViewHolder holder, int position, Object item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        mo7049OoooOooo(holder, this.mItem);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public final void mo6994Oo0oOOo0oO(RecyclerView.ViewHolder holder, int position, Object item, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        m7048OooooOoooo(holder, this.mItem, payloads);
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public final void m7047OoooOOoooO(Object obj) {
        this.mItem = obj;
        notifyItemChanged(0);
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public void m7048OooooOoooo(RecyclerView.ViewHolder holder, Object item, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        mo7049OoooOooo(holder, item);
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public abstract void mo7049OoooOooo(RecyclerView.ViewHolder holder, Object item);

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void submitList(List list, Runnable commitCallback) {
        throw new RuntimeException("Please use setItem()");
    }

    public /* synthetic */ BaseSingleItemAdapter(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj);
    }

    public BaseSingleItemAdapter(Object obj) {
        super(null, null, 3, null);
        this.mItem = obj;
    }
}
