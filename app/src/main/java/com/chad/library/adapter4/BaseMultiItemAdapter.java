package com.chad.library.adapter4;

import android.content.Context;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003:\u0003123B\u0017\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00018\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010&J%\u0010(\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010'2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)R&\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040'0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/¨\u00064"}, d2 = {"Lcom/chad/library/adapter4/BaseMultiItemAdapter;", "", "T", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "items", "<init>", "(Ljava/util/List;)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "", "viewType", "OoO0ƊOoO0јƊ", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", m.nom, "item", "", "Oo0o0ƄOo0o0కƄ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "payloads", "Oo0oOƆOo0oOࡂƆ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;Ljava/util/List;)V", "list", "OOo0ŻOOo0૭Ż", "(ILjava/util/List;)I", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "onViewDetachedFromWindow", "onViewRecycled", "", "onFailedToRecycleView", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "itemType", "Oo0OoƃOo0Oo෦ƃ", "(I)Z", "Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnMultiItemAdapterListener;", "OoooƝOoooैƝ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnMultiItemAdapterListener;", "Landroid/util/SparseArray;", "OOOoźOOOoօź", "Landroid/util/SparseArray;", "typeViewHolders", "Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnItemViewTypeListener;", "Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnItemViewTypeListener;", "onItemViewTypeListener", "OnMultiItemAdapterListener", "OnMultiItem", "OnItemViewTypeListener", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseMultiItemAdapter<T> extends BaseQuickAdapter<T, RecyclerView.ViewHolder> {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray typeViewHolders;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters and from kotlin metadata */
    public OnItemViewTypeListener onItemViewTypeListener;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnItemViewTypeListener;", "T", "", "", m.nom, "", "list", "oOooOęoOooOၑę", "(ILjava/util/List;)I", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnItemViewTypeListener<T> {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        int m6997oOooOoOooO(int position, List list);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u0001*\b\b\u0002\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnMultiItem;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnMultiItemAdapterListener;", "<init>", "()V", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OnMultiItem<T, V extends RecyclerView.ViewHolder> implements OnMultiItemAdapterListener<T, V> {
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004J'\u0010\u000b\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u00022\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0001H&¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u00022\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00018\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010 ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/chad/library/adapter4/BaseMultiItemAdapter$OnMultiItemAdapterListener;", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "", "viewType", "O000oŠO000o͗Š", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", m.nom, "item", "", "oOOooşoOOooವş", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;)V", "", "payloads", "O0O0oŦO0O0oࢼŦ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILjava/lang/Object;Ljava/util/List;)V", "oOoooĚoOoooюĚ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "oOooOęoOooOၑę", "onViewRecycled", "", "O00ooťO00ooӂť", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "itemType", "oOoOŞoOoO๓Ş", "(I)Z", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnMultiItemAdapterListener<T, V extends RecyclerView.ViewHolder> {
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        RecyclerView.ViewHolder m6998O000oO000o(Context context, ViewGroup parent, int viewType);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        default boolean m6999O00ooO00oo(RecyclerView.ViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            return false;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        default void m7000O0O0oO0O0o(RecyclerView.ViewHolder holder, int position, Object item, List payloads) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            m7001oOOoooOOoo(holder, position, item);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        void m7001oOOoooOOoo(RecyclerView.ViewHolder holder, int position, Object item);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        default boolean m7002oOoOoOoO(int itemType) {
            return false;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        default void m7003oOooOoOooO(RecyclerView.ViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        default void m7004oOooooOooo(RecyclerView.ViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
        }

        default void onViewRecycled(RecyclerView.ViewHolder holder) {
            Intrinsics.checkNotNullParameter(holder, "holder");
        }
    }

    public BaseMultiItemAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int mo6991OOo0OOo0(int position, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        OnItemViewTypeListener onItemViewTypeListener = this.onItemViewTypeListener;
        return onItemViewTypeListener != null ? onItemViewTypeListener.m6997oOooOoOooO(position, list) : super.mo6991OOo0OOo0(position, list);
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public boolean mo6992Oo0OoOo0Oo(int itemType) {
        OnMultiItemAdapterListener onMultiItemAdapterListener;
        return super.mo6992Oo0OoOo0Oo(itemType) || ((onMultiItemAdapterListener = (OnMultiItemAdapterListener) this.typeViewHolders.get(itemType)) != null && onMultiItemAdapterListener.m7002oOoOoOoO(itemType));
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public void mo6993Oo0o0Oo0o0(RecyclerView.ViewHolder holder, int position, Object item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        OnMultiItemAdapterListener onMultiItemAdapterListenerM6996OoooOooo = m6996OoooOooo(holder);
        if (onMultiItemAdapterListenerM6996OoooOooo != null) {
            onMultiItemAdapterListenerM6996OoooOooo.m7001oOOoooOOoo(holder, position, item);
        }
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void mo6994Oo0oOOo0oO(RecyclerView.ViewHolder holder, int position, Object item, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            mo6993Oo0o0Oo0o0(holder, position, item);
            return;
        }
        OnMultiItemAdapterListener onMultiItemAdapterListenerM6996OoooOooo = m6996OoooOooo(holder);
        if (onMultiItemAdapterListenerM6996OoooOooo != null) {
            onMultiItemAdapterListenerM6996OoooOooo.m7000O0O0oO0O0o(holder, position, item, payloads);
        }
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public RecyclerView.ViewHolder mo6995OoO0OoO0(Context context, ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        OnMultiItemAdapterListener onMultiItemAdapterListener = (OnMultiItemAdapterListener) this.typeViewHolders.get(viewType);
        if (onMultiItemAdapterListener != null) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            RecyclerView.ViewHolder viewHolderM6998O000oO000o = onMultiItemAdapterListener.m6998O000oO000o(context2, parent, viewType);
            viewHolderM6998O000oO000o.itemView.setTag(R$id.BaseQuickAdapter_key_multi, onMultiItemAdapterListener);
            return viewHolderM6998O000oO000o;
        }
        throw new IllegalArgumentException("ViewType: " + viewType + " not found onViewHolderListener，please use addItemType() first!");
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public final OnMultiItemAdapterListener m6996OoooOooo(RecyclerView.ViewHolder holder) {
        Object tag = holder.itemView.getTag(R$id.BaseQuickAdapter_key_multi);
        if (tag instanceof OnMultiItemAdapterListener) {
            return (OnMultiItemAdapterListener) tag;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        OnMultiItemAdapterListener onMultiItemAdapterListenerM6996OoooOooo = m6996OoooOooo(holder);
        if (onMultiItemAdapterListenerM6996OoooOooo != null) {
            return onMultiItemAdapterListenerM6996OoooOooo.m6999O00ooO00oo(holder);
        }
        return false;
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        OnMultiItemAdapterListener onMultiItemAdapterListenerM6996OoooOooo = m6996OoooOooo(holder);
        if (onMultiItemAdapterListenerM6996OoooOooo != null) {
            onMultiItemAdapterListenerM6996OoooOooo.m7004oOooooOooo(holder);
        }
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        OnMultiItemAdapterListener onMultiItemAdapterListenerM6996OoooOooo = m6996OoooOooo(holder);
        if (onMultiItemAdapterListenerM6996OoooOooo != null) {
            onMultiItemAdapterListenerM6996OoooOooo.m7003oOooOoOooO(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        OnMultiItemAdapterListener onMultiItemAdapterListenerM6996OoooOooo = m6996OoooOooo(holder);
        if (onMultiItemAdapterListenerM6996OoooOooo != null) {
            onMultiItemAdapterListenerM6996OoooOooo.onViewRecycled(holder);
        }
    }

    public /* synthetic */ BaseMultiItemAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMultiItemAdapter(List items) {
        super(items, null, 2, null);
        Intrinsics.checkNotNullParameter(items, "items");
        this.typeViewHolders = new SparseArray(1);
    }
}
