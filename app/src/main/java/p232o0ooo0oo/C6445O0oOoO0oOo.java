package p232o0ooo0oo;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p232o0ooo0oo.C6440O0o0OO0o0O;

/* renamed from: o0ooɜo0ooșɜ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6445O0oOoO0oOo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final ArrayDeque f17579O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final ArrayDeque f17580O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Object f17581O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f17582O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f17583O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final CopyOnWriteArraySet f17584oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC6446oOooooOooo f17585oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O000oO000o f17586oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC6442O0o0oO0o0o f17587oOooooOooo;

    /* renamed from: o0ooɜo0ooșɜ.O0oOoųO0oOoৈų$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f17588oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public boolean f17589oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Object f17590oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C6440O0o0OO0o0O.C6441oOooooOooo f17591oOooooOooo = new C6440O0o0OO0o0O.C6441oOooooOooo();

        public oOoOoOoO(Object obj) {
            this.f17590oOooOoOooO = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || oOoOoOoO.class != obj.getClass()) {
                return false;
            }
            return this.f17590oOooOoOooO.equals(((oOoOoOoO) obj).f17590oOooOoOooO);
        }

        public int hashCode() {
            return this.f17590oOooOoOooO.hashCode();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m17403oOoOoOoO(InterfaceC6446oOooooOooo interfaceC6446oOooooOooo) {
            this.f17588oOOoooOOoo = true;
            if (this.f17589oOoOoOoO) {
                this.f17589oOoOoOoO = false;
                interfaceC6446oOooooOooo.mo289oOooOoOooO(this.f17590oOooOoOooO, this.f17591oOooooOooo.m17386O000oO000o());
            }
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m17404oOooOoOooO(int i, oOooOoOooO oooooooooo) {
            if (this.f17588oOOoooOOoo) {
                return;
            }
            if (i != -1) {
                this.f17591oOooooOooo.m17389oOooOoOooO(i);
            }
            this.f17589oOoOoOoO = true;
            oooooooooo.invoke(this.f17590oOooOoOooO);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m17405oOooooOooo(InterfaceC6446oOooooOooo interfaceC6446oOooooOooo) {
            if (this.f17588oOOoooOOoo || !this.f17589oOoOoOoO) {
                return;
            }
            C6440O0o0OO0o0O c6440O0o0OO0o0OM17386O000oO000o = this.f17591oOooooOooo.m17386O000oO000o();
            this.f17591oOooooOooo = new C6440O0o0OO0o0O.C6441oOooooOooo();
            this.f17589oOoOoOoO = false;
            interfaceC6446oOooooOooo.mo289oOooOoOooO(this.f17590oOooOoOooO, c6440O0o0OO0o0OM17386O000oO000o);
        }
    }

    /* renamed from: o0ooɜo0ooșɜ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void invoke(Object obj);
    }

    /* renamed from: o0ooɜo0ooșɜ.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC6446oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo289oOooOoOooO(Object obj, C6440O0o0OO0o0O c6440O0o0OO0o0O);
    }

    public C6445O0oOoO0oOo(Looper looper, O000oO000o o000oO000o, InterfaceC6446oOooooOooo interfaceC6446oOooooOooo) {
        this(new CopyOnWriteArraySet(), looper, o000oO000o, interfaceC6446oOooooOooo);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m17392oOooOoOooO(CopyOnWriteArraySet copyOnWriteArraySet, int i, oOooOoOooO oooooooooo) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((oOoOoOoO) it.next()).m17404oOooOoOooO(i, oooooooooo);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public C6445O0oOoO0oOo m17394O000oO000o(Looper looper, InterfaceC6446oOooooOooo interfaceC6446oOooooOooo) {
        return m17401oOOoooOOoo(looper, this.f17586oOooOoOooO, interfaceC6446oOooooOooo);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m17395O00ooO00oo() {
        m17400O0o00O0o00();
        if (this.f17580O00ooO00oo.isEmpty()) {
            return;
        }
        if (!this.f17587oOooooOooo.hasMessages(0)) {
            InterfaceC6442O0o0oO0o0o interfaceC6442O0o0oO0o0o = this.f17587oOooooOooo;
            interfaceC6442O0o0oO0o0o.mo17391oOooOoOooO(interfaceC6442O0o0oO0o0o.obtainMessage(0));
        }
        boolean zIsEmpty = this.f17579O000oO000o.isEmpty();
        this.f17579O000oO000o.addAll(this.f17580O00ooO00oo);
        this.f17580O00ooO00oo.clear();
        if (zIsEmpty) {
            while (!this.f17579O000oO000o.isEmpty()) {
                ((Runnable) this.f17579O000oO000o.peekFirst()).run();
                this.f17579O000oO000o.removeFirst();
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean m17396O0O0oO0O0o(Message message) {
        Iterator it = this.f17584oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((oOoOoOoO) it.next()).m17405oOooooOooo(this.f17585oOoOoOoO);
            if (this.f17587oOooooOooo.hasMessages(0)) {
                return true;
            }
        }
        return true;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m17397O0OOoO0OOo(final int i, final oOooOoOooO oooooooooo) {
        m17400O0o00O0o00();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f17584oOOoooOOoo);
        this.f17580O00ooO00oo.add(new Runnable() { // from class: o0ooɜo0ooșɜ.O0oO0űO0oO0ƙű
            @Override // java.lang.Runnable
            public final void run() {
                C6445O0oOoO0oOo.m17392oOooOoOooO(copyOnWriteArraySet, i, oooooooooo);
            }
        });
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m17398O0Oo0O0Oo0() {
        m17400O0o00O0o00();
        synchronized (this.f17581O0O0oO0O0o) {
            this.f17582O0OOoO0OOo = true;
        }
        Iterator it = this.f17584oOOoooOOoo.iterator();
        while (it.hasNext()) {
            ((oOoOoOoO) it.next()).m17403oOoOoOoO(this.f17585oOoOoOoO);
        }
        this.f17584oOOoooOOoo.clear();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m17399O0OooO0Ooo(int i, oOooOoOooO oooooooooo) {
        m17397O0OOoO0OOo(i, oooooooooo);
        m17395O00ooO00oo();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m17400O0o00O0o00() {
        if (this.f17583O0Oo0O0Oo0) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(Thread.currentThread() == this.f17587oOooooOooo.getLooper().getThread());
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C6445O0oOoO0oOo m17401oOOoooOOoo(Looper looper, O000oO000o o000oO000o, InterfaceC6446oOooooOooo interfaceC6446oOooooOooo) {
        return new C6445O0oOoO0oOo(this.f17584oOOoooOOoo, looper, o000oO000o, interfaceC6446oOooooOooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17402oOoOoOoO(Object obj) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(obj);
        synchronized (this.f17581O0O0oO0O0o) {
            try {
                if (this.f17582O0OOoO0OOo) {
                    return;
                }
                this.f17584oOOoooOOoo.add(new oOoOoOoO(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C6445O0oOoO0oOo(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, O000oO000o o000oO000o, InterfaceC6446oOooooOooo interfaceC6446oOooooOooo) {
        this.f17586oOooOoOooO = o000oO000o;
        this.f17584oOOoooOOoo = copyOnWriteArraySet;
        this.f17585oOoOoOoO = interfaceC6446oOooooOooo;
        this.f17581O0O0oO0O0o = new Object();
        this.f17579O000oO000o = new ArrayDeque();
        this.f17580O00ooO00oo = new ArrayDeque();
        this.f17587oOooooOooo = o000oO000o.createHandler(looper, new Handler.Callback() { // from class: o0ooɜo0ooșɜ.O0oOOŲO0oOOࢲŲ
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f17578oOOoooOOoo.m17396O0O0oO0O0o(message);
            }
        });
        this.f17583O0Oo0O0Oo0 = true;
    }
}
