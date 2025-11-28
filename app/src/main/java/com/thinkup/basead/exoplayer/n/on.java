package com.thinkup.basead.exoplayer.n;

import com.thinkup.basead.exoplayer.n.om;
import com.thinkup.basead.exoplayer.n.oo;
import java.lang.Exception;
import java.util.ArrayDeque;

/* loaded from: classes7.dex */
public abstract class on<I extends oo, O extends om, E extends Exception> implements n<I, O, E> {
    private int m0;
    private E mm;
    private boolean mn;
    private I mo;
    private boolean n0;
    private int no;
    private final Thread o;
    private final O[] om;
    private int on;
    private final I[] oo;
    private final Object m = new Object();
    private final ArrayDeque<I> n = new ArrayDeque<>();
    private final ArrayDeque<O> o0 = new ArrayDeque<>();

    private on(I[] iArr, O[] oArr) {
        this.oo = iArr;
        this.on = iArr.length;
        for (int i = 0; i < this.on; i++) {
            ((I[]) this.oo)[i] = m0();
        }
        this.om = oArr;
        this.m0 = oArr.length;
        for (int i2 = 0; i2 < this.m0; i2++) {
            ((O[]) this.om)[i2] = mo();
        }
        Thread thread = new Thread() { // from class: com.thinkup.basead.exoplayer.n.on.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                on.o(on.this);
            }
        };
        this.o = thread;
        thread.start();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: E extends java.lang.Exception */
    private void n0() throws E {
        E e = this.mm;
        if (e != null) {
            throw e;
        }
    }

    private void nm() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (nn());
    }

    private boolean nn() {
        synchronized (this.m) {
            while (!this.n0 && !o00()) {
                try {
                    this.m.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.n0) {
                return false;
            }
            I iRemoveFirst = this.n.removeFirst();
            O[] oArr = this.om;
            int i = this.m0 - 1;
            this.m0 = i;
            O o = oArr[i];
            this.mn = false;
            if (iRemoveFirst.n()) {
                o.m(4);
            } else {
                if (iRemoveFirst.m()) {
                    o.m(Integer.MIN_VALUE);
                }
                try {
                    this.mm = (E) mn();
                } catch (OutOfMemoryError unused) {
                    this.mm = (E) mm();
                } catch (RuntimeException unused2) {
                    this.mm = (E) mm();
                }
                if (this.mm != null) {
                    synchronized (this.m) {
                    }
                    return false;
                }
            }
            synchronized (this.m) {
                try {
                    if (this.mn) {
                        m((on<I, O, E>) o);
                    } else if (o.m()) {
                        this.no++;
                        m((on<I, O, E>) o);
                    } else {
                        o.m = this.no;
                        this.no = 0;
                        this.o0.addLast(o);
                    }
                    m((on<I, O, E>) iRemoveFirst);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void no() {
        if (o00()) {
            this.m.notify();
        }
    }

    private boolean o00() {
        return !this.n.isEmpty() && this.m0 > 0;
    }

    public abstract I m0();

    public abstract E mm();

    public abstract E mn();

    public abstract O mo();

    @Override // com.thinkup.basead.exoplayer.n.n
    public final void o0() {
        synchronized (this.m) {
            try {
                this.mn = true;
                this.no = 0;
                I i = this.mo;
                if (i != null) {
                    m((on<I, O, E>) i);
                    this.mo = null;
                }
                while (!this.n.isEmpty()) {
                    m((on<I, O, E>) this.n.removeFirst());
                }
                while (!this.o0.isEmpty()) {
                    m((on<I, O, E>) this.o0.removeFirst());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.n.n
    /* renamed from: om, reason: merged with bridge method [inline-methods] */
    public final I m() {
        I i;
        synchronized (this.m) {
            n0();
            com.thinkup.basead.exoplayer.mn.o.m(this.mo == null);
            int i2 = this.on;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.oo;
                int i3 = i2 - 1;
                this.on = i3;
                i = iArr[i3];
            }
            this.mo = i;
        }
        return i;
    }

    @Override // com.thinkup.basead.exoplayer.n.n
    /* renamed from: on, reason: merged with bridge method [inline-methods] */
    public final O n() {
        synchronized (this.m) {
            try {
                n0();
                if (this.o0.isEmpty()) {
                    return null;
                }
                return this.o0.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.n.n
    public final void oo() throws InterruptedException {
        synchronized (this.m) {
            this.n0 = true;
            this.m.notify();
        }
        try {
            this.o.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    private void m(I i) {
        i.o();
        I[] iArr = this.oo;
        int i2 = this.on;
        this.on = i2 + 1;
        iArr[i2] = i;
    }

    private void o(int i) {
        com.thinkup.basead.exoplayer.mn.o.m(this.on == this.oo.length);
        for (I i2 : this.oo) {
            i2.o0(i);
        }
    }

    private void m(O o) {
        o.o();
        O[] oArr = this.om;
        int i = this.m0;
        this.m0 = i + 1;
        oArr[i] = o;
    }

    @Override // com.thinkup.basead.exoplayer.n.n
    public final void o(I i) {
        synchronized (this.m) {
            n0();
            com.thinkup.basead.exoplayer.mn.o.o(i == this.mo);
            this.n.addLast(i);
            no();
            this.mo = null;
        }
    }

    public final void o(O o) {
        synchronized (this.m) {
            m((on<I, O, E>) o);
            no();
        }
    }

    public static /* synthetic */ void o(on onVar) {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (onVar.nn());
    }
}
