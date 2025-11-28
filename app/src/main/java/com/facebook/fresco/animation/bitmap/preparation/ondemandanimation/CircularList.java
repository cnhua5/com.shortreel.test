package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList;", "", "", "size", "<init>", "(I)V", "from", TypedValues.AttributesType.S_TARGET, "length", "", "oOoOŞoOoO๓Ş", "(III)Z", "oOooOęoOooOၑę", "(I)I", "", "oOOooşoOOooವş", "(II)Ljava/util/List;", "I", "oOoooĚoOoooюĚ", "()I", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircularList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularList.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1#2:31\n1557#3:32\n1628#3,3:33\n*S KotlinDebug\n*F\n+ 1 CircularList.kt\ncom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/CircularList\n*L\n28#1:32\n28#1:33,3\n*E\n"})
/* loaded from: classes4.dex */
public final class CircularList {

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final int size;

    public CircularList(int i) {
        this.size = i;
    }

    /* renamed from: oOOooşoOOooವş */
    public final List m7362oOOoooOOoo(int from, int length) {
        IntRange intRangeUntil = RangesKt.until(0, length);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(m7364oOooOoOooO(((IntIterator) it).nextInt() + from)));
        }
        return arrayList;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean m7363oOoOoOoO(int from, int i, int length) {
        int iM7364oOooOoOooO = m7364oOooOoOooO(length + from);
        return from < iM7364oOooOoOooO ? from <= i && i <= iM7364oOooOoOooO : (from <= i && i <= this.size) || (i >= 0 && i <= iM7364oOooOoOooO);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final int m7364oOooOoOooO(int i) {
        int i2 = i % this.size;
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2 + this.size;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: from getter */
    public final int getSize() {
        return this.size;
    }
}
