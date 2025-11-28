package io.reactivex.rxjava3.operators;

import io.reactivex.rxjava3.internal.util.O0OOoO0OOo;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: io.reactivex.rxjava3.operators.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0O0oO0O0o extends AtomicReferenceArray implements O000oO000o {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Integer f15679oOOoooOOoo = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;
    final AtomicLong consumerIndex;
    final int lookAheadStep;
    final int mask;
    final AtomicLong producerIndex;
    long producerLookAhead;

    public O0O0oO0O0o(int i) {
        super(O0OOoO0OOo.m13946oOooOoOooO(i));
        this.mask = length() - 1;
        this.producerIndex = new AtomicLong();
        this.consumerIndex = new AtomicLong();
        this.lookAheadStep = Math.min(i / 4, f15679oOOoooOOoo.intValue());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m13965O000oO000o(long j) {
        this.consumerIndex.lazySet(j);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m13966O00ooO00oo(int i, Object obj) {
        lazySet(i, obj);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void m13967O0O0oO0O0o(long j) {
        this.producerIndex.lazySet(j);
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Object m13968oOOoooOOoo(int i) {
        return get(i);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m13969oOoOoOoO(long j, int i) {
        return ((int) j) & i;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int m13970oOooooOooo(long j) {
        return ((int) j) & this.mask;
    }

    @Override // io.reactivex.rxjava3.operators.O00ooO00oo
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i = this.mask;
        long j = this.producerIndex.get();
        int iM13969oOoOoOoO = m13969oOoOoOoO(j, i);
        if (j >= this.producerLookAhead) {
            long j2 = this.lookAheadStep + j;
            if (m13968oOOoooOOoo(m13969oOoOoOoO(j2, i)) == null) {
                this.producerLookAhead = j2;
            } else if (m13968oOOoooOOoo(iM13969oOoOoOoO) != null) {
                return false;
            }
        }
        m13966O00ooO00oo(iM13969oOoOoOoO, obj);
        m13967O0O0oO0O0o(j + 1);
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.O000oO000o, io.reactivex.rxjava3.operators.O00ooO00oo
    public Object poll() {
        long j = this.consumerIndex.get();
        int iM13970oOooooOooo = m13970oOooooOooo(j);
        Object objM13968oOOoooOOoo = m13968oOOoooOOoo(iM13970oOooooOooo);
        if (objM13968oOOoooOOoo == null) {
            return null;
        }
        m13965O000oO000o(j + 1);
        m13966O00ooO00oo(iM13970oOooooOooo, null);
        return objM13968oOOoooOOoo;
    }
}
