package com.chad.library.adapter4;

import androidx.recyclerview.widget.RecyclerView;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0015j\b\u0012\u0004\u0012\u00020\u0002`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/chad/library/adapter4/BaseNodeAdapter;", "Lcom/chad/library/adapter4/BaseQuickAdapter;", "", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "", m.nom, "parent", "", "OoooƝOoooैƝ", "(ILjava/lang/Object;)Ljava/util/List;", "", "OooooƞOooooלƞ", "(ILjava/lang/Object;)Z", "list", "Ljava/lang/Runnable;", "commitCallback", "", "submitList", "(Ljava/util/List;Ljava/lang/Runnable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "OOOoźOOOoօź", "Ljava/util/ArrayList;", "openedArray", "com.github.CymChad.brvah"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseNodeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNodeAdapter.kt\ncom/chad/library/adapter4/BaseNodeAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1869#2,2:233\n360#2,7:235\n1869#2:242\n360#2,7:243\n1870#2:250\n360#2,7:251\n295#2,2:258\n360#2,7:260\n360#2,7:267\n1869#2:274\n360#2,7:275\n1870#2:282\n295#2,2:283\n*S KotlinDebug\n*F\n+ 1 BaseNodeAdapter.kt\ncom/chad/library/adapter4/BaseNodeAdapter\n*L\n61#1:233,2\n78#1:235,7\n91#1:242\n93#1:243,7\n91#1:250\n107#1:251,7\n131#1:258,2\n166#1:260,7\n169#1:267,7\n189#1:274\n190#1:275,7\n189#1:282\n226#1:283,2\n*E\n"})
/* loaded from: classes4.dex */
public abstract class BaseNodeAdapter extends BaseQuickAdapter<Object, RecyclerView.ViewHolder> {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters and from kotlin metadata */
    public final ArrayList openedArray;

    public BaseNodeAdapter() {
        super(null, null, 3, null);
        this.openedArray = new ArrayList();
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public abstract boolean m7005OooooOoooo(int position, Object parent);

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public abstract List m7006OoooOooo(int position, Object parent);

    @Override // com.chad.library.adapter4.BaseQuickAdapter
    public void submitList(List list, Runnable commitCallback) {
        List listM7006OoooOooo;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            super.submitList(list, commitCallback);
            return;
        }
        ArrayList arrayList = new ArrayList(list2);
        ListIterator listIterator = arrayList.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        int i = 0;
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (m7005OooooOoooo(i, next) && (listM7006OoooOooo = m7006OoooOooo(i, next)) != null) {
                this.openedArray.add(next);
                Iterator it = listM7006OoooOooo.iterator();
                while (it.hasNext()) {
                    listIterator.add(it.next());
                }
            }
            i++;
        }
        super.submitList(arrayList, commitCallback);
    }
}
