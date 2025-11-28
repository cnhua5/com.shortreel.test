package com.google.common.collect;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5235oOooooOooo extends AbstractC5226o0O0oo0O0o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Object f12573O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO f12574oOOoooOOoo = oOooOoOooO.NOT_READY;

    /* renamed from: com.google.common.collect.oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC5159O0oOOO0oOO.m10696O0oOOO0oOO(this.f12574oOOoooOOoo != oOooOoOooO.FAILED);
        int iOrdinal = this.f12574oOOoooOOoo.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m11156oOoOoOoO();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f12574oOOoooOOoo = oOooOoOooO.NOT_READY;
        Object objM11043oOooOoOooO = AbstractC5209OooOoOooOo.m11043oOooOoOooO(this.f12573O000oO000o);
        this.f12573O000oO000o = null;
        return objM11043oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m11156oOoOoOoO() {
        this.f12574oOOoooOOoo = oOooOoOooO.FAILED;
        this.f12573O000oO000o = mo10983oOooOoOooO();
        if (this.f12574oOOoooOOoo == oOooOoOooO.DONE) {
            return false;
        }
        this.f12574oOOoooOOoo = oOooOoOooO.READY;
        return true;
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract Object mo10983oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Object m11157oOooooOooo() {
        this.f12574oOOoooOOoo = oOooOoOooO.DONE;
        return null;
    }
}
