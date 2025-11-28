package com.chad.library.adapter4.viewholder;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ!\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/chad/library/adapter4/viewholder/QuickViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "resId", "Landroid/view/ViewGroup;", "parent", "(ILandroid/view/ViewGroup;)V", "T", "viewId", "oOooOęoOooOၑę", "(I)Landroid/view/View;", "oOoooĚoOoooюĚ", "", "value", "oOoOŞoOoO๓Ş", "(ILjava/lang/CharSequence;)Lcom/chad/library/adapter4/viewholder/QuickViewHolder;", "", "isVisible", "oOOooşoOOooವş", "(IZ)Lcom/chad/library/adapter4/viewholder/QuickViewHolder;", "Landroid/util/SparseArray;", "O000oŠO000o͗Š", "Landroid/util/SparseArray;", AdUnitActivity.EXTRA_VIEWS, "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickViewHolder.kt\ncom/chad/library/adapter4/viewholder/QuickViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
/* loaded from: classes4.dex */
public class QuickViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray views;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.views = new SparseArray();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final QuickViewHolder m7122oOOoooOOoo(int viewId, boolean isVisible) {
        m7124oOooOoOooO(viewId).setVisibility(isVisible ? 0 : 4);
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final QuickViewHolder m7123oOoOoOoO(int viewId, CharSequence value) {
        ((TextView) m7124oOooOoOooO(viewId)).setText(value);
        return this;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final View m7124oOooOoOooO(int viewId) {
        View viewM7125oOooooOooo = m7125oOooooOooo(viewId);
        if (viewM7125oOooooOooo != null) {
            return viewM7125oOooooOooo;
        }
        throw new IllegalStateException(("No view found with id " + viewId).toString());
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final View m7125oOooooOooo(int viewId) {
        View view = (View) this.views.get(viewId);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(viewId);
        if (viewFindViewById == null) {
            return null;
        }
        this.views.put(viewId, viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public QuickViewHolder(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this(viewInflate);
    }
}
