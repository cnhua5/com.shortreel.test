package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5234oOooOoOooO extends AbstractC5227o0OO0o0OO0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f12571O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f12572oOOoooOOoo;

    public AbstractC5234oOooOoOooO(int i, int i2) {
        AbstractC5159O0oOOO0oOO.m10693O0o0OO0o0O(i2, i);
        this.f12572oOOoooOOoo = i;
        this.f12571O000oO000o = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f12571O000oO000o < this.f12572oOOoooOOoo;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f12571O000oO000o > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f12571O000oO000o;
        this.f12571O000oO000o = i + 1;
        return mo10899oOooOoOooO(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f12571O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract Object mo10899oOooOoOooO(int i);

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f12571O000oO000o - 1;
        this.f12571O000oO000o = i;
        return mo10899oOooOoOooO(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f12571O000oO000o - 1;
    }
}
