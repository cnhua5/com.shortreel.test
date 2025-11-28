package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.Iterator;

/* renamed from: com.google.common.collect.o00ooƬo00ooญƬ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5223o00ooo00oo implements Iterator {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Iterator f12531oOOoooOOoo;

    public AbstractC5223o00ooo00oo(Iterator it) {
        this.f12531oOOoooOOoo = (Iterator) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(it);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12531oOOoooOOoo.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo11002oOooOoOooO(this.f12531oOOoooOOoo.next());
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract Object mo11002oOooOoOooO(Object obj);

    @Override // java.util.Iterator
    public final void remove() {
        this.f12531oOOoooOOoo.remove();
    }
}
