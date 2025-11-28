package com.lxj.easyadapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/lxj/easyadapter/ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "convertView", "<init>", "(Landroid/view/View;)V", "T", "", "viewId", "oOoooĚoOoooюĚ", "(I)Landroid/view/View;", "oOoOŞoOoO๓Ş", "", "text", "oOOooşoOOooವş", "(ILjava/lang/CharSequence;)Lcom/lxj/easyadapter/ViewHolder;", "O000oŠO000o͗Š", "Landroid/view/View;", "oOooOęoOooOၑę", "()Landroid/view/View;", "Landroid/util/SparseArray;", "O00ooťO00ooӂť", "Landroid/util/SparseArray;", "mViews", "Companion", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public final View convertView;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and from kotlin metadata */
    public final SparseArray mViews;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/lxj/easyadapter/ViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/View;", "itemView", "Lcom/lxj/easyadapter/ViewHolder;", "oOoooĚoOoooюĚ", "(Landroid/view/View;)Lcom/lxj/easyadapter/ViewHolder;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "oOooOęoOooOၑę", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Lcom/lxj/easyadapter/ViewHolder;", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final ViewHolder m11948oOooOoOooO(Context context, ViewGroup parent, int layoutId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(parent, "parent");
            View itemView = LayoutInflater.from(context).inflate(layoutId, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            return new ViewHolder(itemView);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final ViewHolder m11949oOooooOooo(View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            return new ViewHolder(itemView);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(View convertView) {
        super(convertView);
        Intrinsics.checkNotNullParameter(convertView, "convertView");
        this.convertView = convertView;
        this.mViews = new SparseArray();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ViewHolder m11944oOOoooOOoo(int viewId, CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = (TextView) m11947oOooooOooo(viewId);
        if (textView == null) {
            return this;
        }
        textView.setText(text);
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final View m11945oOoOoOoO(int viewId) {
        View viewFindViewById = (View) this.mViews.get(viewId);
        if (viewFindViewById == null) {
            viewFindViewById = this.convertView.findViewById(viewId);
            this.mViews.put(viewId, viewFindViewById);
        }
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        return null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final View getConvertView() {
        return this.convertView;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final View m11947oOooooOooo(int viewId) {
        View viewFindViewById = (View) this.mViews.get(viewId);
        if (viewFindViewById == null) {
            viewFindViewById = this.convertView.findViewById(viewId);
            this.mViews.put(viewId, viewFindViewById);
        }
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of com.lxj.easyadapter.ViewHolder.getView");
    }
}
