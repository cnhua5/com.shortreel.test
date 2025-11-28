package p211o0Ooo0Oo;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: o0Ooəo0Ooٷə.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public interface oOOoooOOoo {

    /* renamed from: o0Ooəo0Ooٷə.oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {

        /* renamed from: o0Ooəo0Ooٷə.oOOooşoOOooವş$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
        public static final class C0689oOooOoOooO {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final CopyOnWriteArrayList f17236oOooOoOooO = new CopyOnWriteArrayList();

            /* renamed from: o0Ooəo0Ooٷə.oOOooşoOOooವş$oOooOęoOooOၑę$oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
            public static final class C0690oOooOoOooO {

                /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
                public boolean f17237oOoOoOoO;

                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final Handler f17238oOooOoOooO;

                /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
                public final oOooOoOooO f17239oOooooOooo;

                public C0690oOooOoOooO(Handler handler, oOooOoOooO oooooooooo) {
                    this.f17238oOooOoOooO = handler;
                    this.f17239oOooooOooo = oooooooooo;
                }

                /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
                public void m16961oOOoooOOoo() {
                    this.f17237oOoOoOoO = true;
                }
            }

            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public void m16955oOOoooOOoo(oOooOoOooO oooooooooo) {
                Iterator it = this.f17236oOooOoOooO.iterator();
                while (it.hasNext()) {
                    C0690oOooOoOooO c0690oOooOoOooO = (C0690oOooOoOooO) it.next();
                    if (c0690oOooOoOooO.f17239oOooooOooo == oooooooooo) {
                        c0690oOooOoOooO.m16961oOOoooOOoo();
                        this.f17236oOooOoOooO.remove(c0690oOooOoOooO);
                    }
                }
            }

            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
            public void m16956oOoOoOoO(int i, long j, long j2) {
                final int i2;
                final long j3;
                final long j4;
                Iterator it = this.f17236oOooOoOooO.iterator();
                while (it.hasNext()) {
                    final C0690oOooOoOooO c0690oOooOoOooO = (C0690oOooOoOooO) it.next();
                    if (c0690oOooOoOooO.f17237oOoOoOoO) {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                    } else {
                        i2 = i;
                        j3 = j;
                        j4 = j2;
                        c0690oOooOoOooO.f17238oOooOoOooO.post(new Runnable() { // from class: o0Ooəo0Ooٷə.oOoOŞoOoO๓Ş
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0690oOooOoOooO.f17239oOooooOooo.onBandwidthSample(i2, j3, j4);
                            }
                        });
                    }
                    i = i2;
                    j = j3;
                    j2 = j4;
                }
            }

            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public void m16957oOooooOooo(Handler handler, oOooOoOooO oooooooooo) {
                AbstractC6466oOooOoOooO.m17693O000oO000o(handler);
                AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo);
                m16955oOOoooOOoo(oooooooooo);
                this.f17236oOooOoOooO.add(new C0690oOooOoOooO(handler, oooooooooo));
            }
        }

        void onBandwidthSample(int i, long j, long j2);
    }

    /* renamed from: O000oŠO000o͗Š */
    void mo16928O000oO000o(oOooOoOooO oooooooooo);

    InterfaceC6373Oo0OoOo0Oo getTransferListener();

    /* renamed from: oOoooĚoOoooюĚ */
    void mo16936oOooooOooo(Handler handler, oOooOoOooO oooooooooo);
}
