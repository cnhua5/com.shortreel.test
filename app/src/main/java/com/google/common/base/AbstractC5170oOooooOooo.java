package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.common.base.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5170oOooooOooo implements Iterator {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Object f12386O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO f12387oOOoooOOoo = oOooOoOooO.NOT_READY;

    /* renamed from: com.google.common.base.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC5159O0oOOO0oOO.m10696O0oOOO0oOO(this.f12387oOOoooOOoo != oOooOoOooO.FAILED);
        int iOrdinal = this.f12387oOOoooOOoo.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m10742oOoOoOoO();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12387oOOoooOOoo = oOooOoOooO.NOT_READY;
        Object objM10673oOooOoOooO = AbstractC5154O0OooO0Ooo.m10673oOooOoOooO(this.f12386O000oO000o);
        this.f12386O000oO000o = null;
        return objM10673oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m10742oOoOoOoO() {
        this.f12387oOOoooOOoo = oOooOoOooO.FAILED;
        this.f12386O000oO000o = mo10719oOooOoOooO();
        if (this.f12387oOOoooOOoo == oOooOoOooO.DONE) {
            return false;
        }
        this.f12387oOOoooOOoo = oOooOoOooO.READY;
        return true;
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract Object mo10719oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object m10743oOooooOooo() {
        this.f12387oOOoooOOoo = oOooOoOooO.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
