package com.chad.library.adapter4.dragswipe;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p200o0OOOo0OOO.oOooOoOooO;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\b¨\u0006\u0010"}, d2 = {"com/chad/library/adapter4/dragswipe/DragSwipeExtKt$setItemDragListener$4$listener$1", "Lo0OOOƶo0OOOདƶ/oOooOęoOooOၑę;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "pos", "", "oOoOŞoOoO๓Ş", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "source", "from", TypedValues.AttributesType.S_TARGET, TypedValues.TransitionType.S_TO, "oOoooĚoOoooюĚ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "oOooOęoOooOၑę", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nDragSwipeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragSwipeExt.kt\ncom/chad/library/adapter4/dragswipe/DragSwipeExtKt$setItemDragListener$4$listener$1\n*L\n1#1,85:1\n*E\n"})
/* loaded from: classes4.dex */
public final class DragSwipeExtKt$setItemDragListener$4$listener$1 implements oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final /* synthetic */ Function2 f8412oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ Function2 f8413oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final /* synthetic */ Function4 f8414oOooooOooo;

    public DragSwipeExtKt$setItemDragListener$4$listener$1(Function2 function2, Function4 function4, Function2 function22) {
        this.f8413oOooOoOooO = function2;
        this.f8414oOooooOooo = function4;
        this.f8412oOoOoOoO = function22;
    }

    @Override // p200o0OOOo0OOO.oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo7063oOoOoOoO(RecyclerView.ViewHolder viewHolder, int pos) {
        this.f8413oOooOoOooO.invoke(viewHolder, Integer.valueOf(pos));
    }

    @Override // p200o0OOOo0OOO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7064oOooOoOooO(RecyclerView.ViewHolder viewHolder, int pos) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f8412oOoOoOoO.invoke(viewHolder, Integer.valueOf(pos));
    }

    @Override // p200o0OOOo0OOO.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo7065oOooooOooo(RecyclerView.ViewHolder source, int from, RecyclerView.ViewHolder target, int to) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        this.f8414oOooooOooo.invoke(source, Integer.valueOf(from), target, Integer.valueOf(to));
    }
}
