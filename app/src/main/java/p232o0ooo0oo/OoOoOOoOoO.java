package p232o0ooo0oo;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import p232o0ooo0oo.InterfaceC6442O0o0oO0o0o;

/* renamed from: o0ooɜo0ooșɜ.OoOoOƓOoOoOಢƓ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class OoOoOOoOoO implements InterfaceC6442O0o0oO0o0o {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final List f17676oOooooOooo = new ArrayList(50);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Handler f17677oOooOoOooO;

    /* renamed from: o0ooɜo0ooșɜ.OoOoOƓOoOoOಢƓ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C6457oOooooOooo implements InterfaceC6442O0o0oO0o0o.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Message f17678oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public OoOoOOoOoO f17679oOooooOooo;

        public C6457oOooooOooo() {
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C6457oOooooOooo m17557oOoOoOoO(Message message, OoOoOOoOoO ooOoOOoOoO) {
            this.f17678oOooOoOooO = message;
            this.f17679oOooooOooo = ooOoOOoOoO;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final void m17558oOooOoOooO() {
            this.f17678oOooOoOooO = null;
            this.f17679oOooooOooo = null;
            OoOoOOoOoO.m17554oOOoooOOoo(this);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public boolean m17559oOooooOooo(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f17678oOooOoOooO));
            m17558oOooOoOooO();
            return zSendMessageAtFrontOfQueue;
        }

        @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o.oOooOoOooO
        public void sendToTarget() {
            ((Message) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f17678oOooOoOooO)).sendToTarget();
            m17558oOooOoOooO();
        }
    }

    public OoOoOOoOoO(Handler handler) {
        this.f17677oOooOoOooO = handler;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m17554oOOoooOOoo(C6457oOooooOooo c6457oOooooOooo) {
        List list = f17676oOooooOooo;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(c6457oOooooOooo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C6457oOooooOooo m17555oOoOoOoO() {
        C6457oOooooOooo c6457oOooooOooo;
        List list = f17676oOooooOooo;
        synchronized (list) {
            try {
                c6457oOooooOooo = list.isEmpty() ? new C6457oOooooOooo() : (C6457oOooooOooo) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6457oOooooOooo;
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public Looper getLooper() {
        return this.f17677oOooOoOooO.getLooper();
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public boolean hasMessages(int i) {
        return this.f17677oOooOoOooO.hasMessages(i);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    /* renamed from: oOooOęoOooOၑę */
    public boolean mo17391oOooOoOooO(InterfaceC6442O0o0oO0o0o.oOooOoOooO oooooooooo) {
        return ((C6457oOooooOooo) oooooooooo).m17559oOooooOooo(this.f17677oOooOoOooO);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public InterfaceC6442O0o0oO0o0o.oOooOoOooO obtainMessage(int i) {
        return m17555oOoOoOoO().m17557oOoOoOoO(this.f17677oOooOoOooO.obtainMessage(i), this);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public boolean post(Runnable runnable) {
        return this.f17677oOooOoOooO.post(runnable);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public void removeCallbacksAndMessages(Object obj) {
        this.f17677oOooOoOooO.removeCallbacksAndMessages(obj);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public void removeMessages(int i) {
        this.f17677oOooOoOooO.removeMessages(i);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public boolean sendEmptyMessage(int i) {
        return this.f17677oOooOoOooO.sendEmptyMessage(i);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public boolean sendEmptyMessageAtTime(int i, long j) {
        return this.f17677oOooOoOooO.sendEmptyMessageAtTime(i, j);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public InterfaceC6442O0o0oO0o0o.oOooOoOooO obtainMessage(int i, Object obj) {
        return m17555oOoOoOoO().m17557oOoOoOoO(this.f17677oOooOoOooO.obtainMessage(i, obj), this);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public InterfaceC6442O0o0oO0o0o.oOooOoOooO obtainMessage(int i, int i2, int i3) {
        return m17555oOoOoOoO().m17557oOoOoOoO(this.f17677oOooOoOooO.obtainMessage(i, i2, i3), this);
    }

    @Override // p232o0ooo0oo.InterfaceC6442O0o0oO0o0o
    public InterfaceC6442O0o0oO0o0o.oOooOoOooO obtainMessage(int i, int i2, int i3, Object obj) {
        return m17555oOoOoOoO().m17557oOoOoOoO(this.f17677oOooOoOooO.obtainMessage(i, i2, i3, obj), this);
    }
}
