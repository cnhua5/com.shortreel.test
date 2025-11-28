package com.chad.library.adapter4.dragswipe;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p200o0OOOo0OOO.InterfaceC6342oOooooOooo;

@Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"com/chad/library/adapter4/dragswipe/DragSwipeExtKt$setItemSwipeListener$5$listener$1", "Lo0OOOƶo0OOOདƶ/oOoooĚoOoooюĚ;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "pos", "", "oOoooĚoOoooюĚ", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Landroid/graphics/Canvas;", "canvas", "", "dX", "dY", "", "isCurrentlyActive", "oOooOęoOooOၑę", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFZ)V", "direction", "bindingAdapterPosition", "oOoOŞoOoO๓Ş", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;II)V", "oOOooşoOOooವş", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nDragSwipeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragSwipeExt.kt\ncom/chad/library/adapter4/dragswipe/DragSwipeExtKt$setItemSwipeListener$5$listener$1\n*L\n1#1,85:1\n*E\n"})
/* loaded from: classes4.dex */
public final class DragSwipeExtKt$setItemSwipeListener$5$listener$1 implements InterfaceC6342oOooooOooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ Function2 f8419oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final /* synthetic */ Function3 f8420oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final /* synthetic */ Function2 f8421oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final /* synthetic */ Function5 f8422oOooooOooo;

    public DragSwipeExtKt$setItemSwipeListener$5$listener$1(Function2 function2, Function5 function5, Function3 function3, Function2 function22) {
        this.f8421oOooOoOooO = function2;
        this.f8422oOooooOooo = function5;
        this.f8420oOoOoOoO = function3;
        this.f8419oOOoooOOoo = function22;
    }

    @Override // p200o0OOOo0OOO.InterfaceC6342oOooooOooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo7070oOOoooOOoo(RecyclerView.ViewHolder viewHolder, int pos) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f8419oOOoooOOoo.invoke(viewHolder, Integer.valueOf(pos));
    }

    @Override // p200o0OOOo0OOO.InterfaceC6342oOooooOooo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo7071oOoOoOoO(RecyclerView.ViewHolder viewHolder, int direction, int bindingAdapterPosition) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f8420oOoOoOoO.invoke(viewHolder, Integer.valueOf(direction), Integer.valueOf(bindingAdapterPosition));
    }

    @Override // p200o0OOOo0OOO.InterfaceC6342oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo7072oOooOoOooO(Canvas canvas, RecyclerView.ViewHolder viewHolder, float dX, float dY, boolean isCurrentlyActive) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.f8422oOooooOooo.invoke(canvas, viewHolder, Float.valueOf(dX), Float.valueOf(dY), Boolean.valueOf(isCurrentlyActive));
    }

    @Override // p200o0OOOo0OOO.InterfaceC6342oOooooOooo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo7073oOooooOooo(RecyclerView.ViewHolder viewHolder, int pos) {
        this.f8421oOooOoOooO.invoke(viewHolder, Integer.valueOf(pos));
    }
}
