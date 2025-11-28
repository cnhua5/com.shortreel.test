package com.lxj.easyadapter;

import android.util.SparseArray;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/lxj/easyadapter/ItemDelegateManager;", "T", "", "<init>", "()V", "Lcom/lxj/easyadapter/ItemDelegate;", "delegate", "oOooOęoOooOၑę", "(Lcom/lxj/easyadapter/ItemDelegate;)Lcom/lxj/easyadapter/ItemDelegateManager;", "item", "", m.nom, "O000oŠO000o͗Š", "(Ljava/lang/Object;I)I", "Lcom/lxj/easyadapter/ViewHolder;", "holder", "", "payloads", "", "oOoooĚoOoooюĚ", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;ILjava/util/List;)V", "viewType", "oOoOŞoOoO๓Ş", "(I)Lcom/lxj/easyadapter/ItemDelegate;", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "delegates", "oOOooşoOOooವş", "()I", "itemViewDelegateCount", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ItemDelegateManager<T> {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public SparseArray delegates = new SparseArray();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final int m11913O000oO000o(Object item, int position) {
        int size = this.delegates.size() - 1;
        if (size < 0) {
            return 0;
        }
        while (true) {
            int i = size - 1;
            if (((ItemDelegate) this.delegates.valueAt(size)).mo11909oOOoooOOoo(item, position)) {
                return this.delegates.keyAt(size);
            }
            if (i < 0) {
                return 0;
            }
            size = i;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int m11914oOOoooOOoo() {
        return this.delegates.size();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final ItemDelegate m11915oOoOoOoO(int viewType) {
        Object obj = this.delegates.get(viewType);
        Intrinsics.checkNotNull(obj);
        return (ItemDelegate) obj;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ItemDelegateManager m11916oOooOoOooO(ItemDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegates.put(this.delegates.size(), delegate);
        return this;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m11917oOooooOooo(ViewHolder holder, Object item, int position, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int size = this.delegates.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ItemDelegate itemDelegate = (ItemDelegate) this.delegates.valueAt(i);
            if (itemDelegate.mo11909oOOoooOOoo(item, position)) {
                List list = payloads;
                if (list == null || list.isEmpty()) {
                    itemDelegate.mo11911oOooOoOooO(holder, item, position);
                    return;
                } else {
                    itemDelegate.mo11912oOooooOooo(holder, item, position, payloads);
                    return;
                }
            }
            i = i2;
        }
    }
}
