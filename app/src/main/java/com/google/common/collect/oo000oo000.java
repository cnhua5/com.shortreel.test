package com.google.common.collect;

import java.util.ListIterator;

/* renamed from: com.google.common.collect.oo000ưoo000ວư, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class oo000oo000 extends AbstractC5223o00ooo00oo implements ListIterator {
    public oo000oo000(ListIterator listIterator) {
        super(listIterator);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m11159oOooooOooo().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m11159oOooooOooo().nextIndex();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ListIterator m11159oOooooOooo() {
        return (ListIterator) this.f12531oOOoooOOoo;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo11002oOooOoOooO(m11159oOooooOooo().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m11159oOooooOooo().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
