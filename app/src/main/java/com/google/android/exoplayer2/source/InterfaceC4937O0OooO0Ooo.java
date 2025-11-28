package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.source.O0OooūO0Oooېū */
/* loaded from: classes4.dex */
public interface InterfaceC4937O0OooO0Ooo {

    /* renamed from: com.google.android.exoplayer2.source.O0OooūO0Oooېū$oOooOęoOooOၑę */
    public static class oOooOoOooO {

        /* renamed from: oOOooşoOOooವş */
        public final long f11610oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final CopyOnWriteArrayList f11611oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f11612oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final O0Oo0O0Oo0.C4936oOooooOooo f11613oOooooOooo;

        /* renamed from: com.google.android.exoplayer2.source.O0OooūO0Oooېū$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public static final class C0273oOooOoOooO {

            /* renamed from: oOooOęoOooOၑę */
            public Handler f11614oOooOoOooO;

            /* renamed from: oOoooĚoOoooюĚ */
            public InterfaceC4937O0OooO0Ooo f11615oOooooOooo;

            public C0273oOooOoOooO(Handler handler, InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo) {
                this.f11614oOooOoOooO = handler;
                this.f11615oOooooOooo = interfaceC4937O0OooO0Ooo;
            }
        }

        public oOooOoOooO() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        /* renamed from: O00ooťO00ooӂť */
        public void m9830O00ooO00oo(Handler handler, InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(handler);
            AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4937O0OooO0Ooo);
            this.f11611oOoOoOoO.add(new C0273oOooOoOooO(handler, interfaceC4937O0OooO0Ooo));
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final long m9831O0O0oO0O0o(long j) {
            long jM17672oOo0OoOo0O = AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(j);
            if (jM17672oOo0OoOo0O == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f11610oOOoooOOoo + jM17672oOo0OoOo0O;
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public void m9832O0OOoO0OOo(int i, C4857o0o0o0o0 c4857o0o0o0o0, int i2, Object obj, long j) {
            m9833O0Oo0O0Oo0(new C1202O0oOOO0oOO(1, i, c4857o0o0o0o0, i2, obj, m9831O0O0oO0O0o(j), -9223372036854775807L));
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void m9833O0Oo0O0Oo0(final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            Iterator it = this.f11611oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0273oOooOoOooO c0273oOooOoOooO = (C0273oOooOoOooO) it.next();
                final InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo = c0273oOooOoOooO.f11615oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0273oOooOoOooO.f11614oOooOoOooO, new Runnable() { // from class: Oo0oɈOo0oٰɈ.OOo0ŻOOo0૭Ż
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo = this.f3281oOOoooOOoo;
                        interfaceC4937O0OooO0Ooo.mo355O0o00O0o00(oooooooooo.f11612oOooOoOooO, oooooooooo.f11613oOooooOooo, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        /* renamed from: O0OooūO0Oooېū */
        public void m9834O0OooO0Ooo(C1201O0oO0O0oO0 c1201O0oO0O0oO0, int i, int i2, C4857o0o0o0o0 c4857o0o0o0o0, int i3, Object obj, long j, long j2) {
            m9835O0o00O0o00(c1201O0oO0O0oO0, new C1202O0oOOO0oOO(i, i2, c4857o0o0o0o0, i3, obj, m9831O0O0oO0O0o(j), m9831O0O0oO0O0o(j2)));
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public void m9835O0o00O0o00(final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            Iterator it = this.f11611oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0273oOooOoOooO c0273oOooOoOooO = (C0273oOooOoOooO) it.next();
                final InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo = c0273oOooOoOooO.f11615oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0273oOooOoOooO.f11614oOooOoOooO, new Runnable() { // from class: Oo0oɈOo0oٰɈ.O0oooŷO0oooـŷ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo = this.f3268oOOoooOOoo;
                        interfaceC4937O0OooO0Ooo.mo358O0oO0O0oO0(oooooooooo.f11612oOooOoOooO, oooooooooo.f11613oOooooOooo, c1201O0oO0O0oO0, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public void m9836O0o0OO0o0O(C1201O0oO0O0oO0 c1201O0oO0O0oO0, int i, int i2, C4857o0o0o0o0 c4857o0o0o0o0, int i3, Object obj, long j, long j2) {
            m9837O0o0oO0o0o(c1201O0oO0O0oO0, new C1202O0oOOO0oOO(i, i2, c4857o0o0o0o0, i3, obj, m9831O0O0oO0O0o(j), m9831O0O0oO0O0o(j2)));
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public void m9837O0o0oO0o0o(final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            Iterator it = this.f11611oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0273oOooOoOooO c0273oOooOoOooO = (C0273oOooOoOooO) it.next();
                final InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo = c0273oOooOoOooO.f11615oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0273oOooOoOooO.f11614oOooOoOooO, new Runnable() { // from class: Oo0oɈOo0oٰɈ.O0oo0ŴO0oo0ဉŴ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo = this.f3264oOOoooOOoo;
                        interfaceC4937O0OooO0Ooo.mo353O0Oo0O0Oo0(oooooooooo.f11612oOooOoOooO, oooooooooo.f11613oOooooOooo, c1201O0oO0O0oO0, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        /* renamed from: O0oO0űO0oO0ƙű */
        public void m9838O0oO0O0oO0(C1201O0oO0O0oO0 c1201O0oO0O0oO0, int i, int i2, C4857o0o0o0o0 c4857o0o0o0o0, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
            m9839O0oOOO0oOO(c1201O0oO0O0oO0, new C1202O0oOOO0oOO(i, i2, c4857o0o0o0o0, i3, obj, m9831O0O0oO0O0o(j), m9831O0O0oO0O0o(j2)), iOException, z);
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public void m9839O0oOOO0oOO(final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO, final IOException iOException, final boolean z) {
            Iterator it = this.f11611oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0273oOooOoOooO c0273oOooOoOooO = (C0273oOooOoOooO) it.next();
                final InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo = c0273oOooOoOooO.f11615oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0273oOooOoOooO.f11614oOooOoOooO, new Runnable() { // from class: Oo0oɈOo0oٰɈ.O0ooŵO0ooॷŵ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo = this.f3274oOOoooOOoo;
                        interfaceC4937O0OooO0Ooo.mo352O0OOoO0OOo(oooooooooo.f11612oOooOoOooO, oooooooooo.f11613oOooooOooo, c1201O0oO0O0oO0, c1202O0oOOO0oOO, iOException, z);
                    }
                });
            }
        }

        /* renamed from: O0oOoųO0oOoৈų */
        public void m9840O0oOoO0oOo(C1201O0oO0O0oO0 c1201O0oO0O0oO0, int i, int i2, C4857o0o0o0o0 c4857o0o0o0o0, int i3, Object obj, long j, long j2) {
            m9841O0oo0O0oo0(c1201O0oO0O0oO0, new C1202O0oOOO0oOO(i, i2, c4857o0o0o0o0, i3, obj, m9831O0O0oO0O0o(j), m9831O0O0oO0O0o(j2)));
        }

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public void m9841O0oo0O0oo0(final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            Iterator it = this.f11611oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0273oOooOoOooO c0273oOooOoOooO = (C0273oOooOoOooO) it.next();
                final InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo = c0273oOooOoOooO.f11615oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0273oOooOoOooO.f11614oOooOoOooO, new Runnable() { // from class: Oo0oɈOo0oٰɈ.OOOoźOOOoօź
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo = this.f3278oOOoooOOoo;
                        interfaceC4937O0OooO0Ooo.mo364OOo0OOo0(oooooooooo.f11612oOooOoOooO, oooooooooo.f11613oOooooOooo, c1201O0oO0O0oO0, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        /* renamed from: O0oooŷO0oooـŷ */
        public oOooOoOooO m9842O0oooO0ooo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j) {
            return new oOooOoOooO(this.f11611oOoOoOoO, i, c4936oOooooOooo, j);
        }

        /* renamed from: O0ooŵO0ooॷŵ */
        public void m9843O0ooO0oo(InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo) {
            Iterator it = this.f11611oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0273oOooOoOooO c0273oOooOoOooO = (C0273oOooOoOooO) it.next();
                if (c0273oOooOoOooO.f11615oOooooOooo == interfaceC4937O0OooO0Ooo) {
                    this.f11611oOoOoOoO.remove(c0273oOooOoOooO);
                }
            }
        }

        public oOooOoOooO(CopyOnWriteArrayList copyOnWriteArrayList, int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j) {
            this.f11611oOoOoOoO = copyOnWriteArrayList;
            this.f11612oOooOoOooO = i;
            this.f11613oOooooOooo = c4936oOooooOooo;
            this.f11610oOOoooOOoo = j;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    void mo352O0OOoO0OOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO, IOException iOException, boolean z);

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    void mo353O0Oo0O0Oo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO);

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    void mo355O0o00O0o00(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1202O0oOOO0oOO c1202O0oOOO0oOO);

    /* renamed from: O0oO0űO0oO0ƙű */
    void mo358O0oO0O0oO0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO);

    /* renamed from: OOo0ŻOOo0૭Ż */
    void mo364OOo0OOo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO);
}
