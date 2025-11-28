package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.drm.oOoooĚoOoooюĚ */
/* loaded from: classes4.dex */
public interface InterfaceC4823oOooooOooo {

    /* renamed from: com.google.android.exoplayer2.drm.oOoooĚoOoooюĚ$oOooOęoOooOၑę */
    public static class oOooOoOooO {

        /* renamed from: oOoOŞoOoO๓Ş */
        public final CopyOnWriteArrayList f10444oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final int f10445oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final O0Oo0O0Oo0.C4936oOooooOooo f10446oOooooOooo;

        /* renamed from: com.google.android.exoplayer2.drm.oOoooĚoOoooюĚ$oOooOęoOooOၑę$oOooOęoOooOၑę */
        public static final class C0267oOooOoOooO {

            /* renamed from: oOooOęoOooOၑę */
            public Handler f10447oOooOoOooO;

            /* renamed from: oOoooĚoOoooюĚ */
            public InterfaceC4823oOooooOooo f10448oOooooOooo;

            public C0267oOooOoOooO(Handler handler, InterfaceC4823oOooooOooo interfaceC4823oOooooOooo) {
                this.f10447oOooOoOooO = handler;
                this.f10448oOooooOooo = interfaceC4823oOooooOooo;
            }
        }

        public oOooOoOooO() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        /* renamed from: oOOooşoOOooವş */
        public static /* synthetic */ void m8698oOOoooOOoo(oOooOoOooO oooooooooo, InterfaceC4823oOooooOooo interfaceC4823oOooooOooo, int i) {
            interfaceC4823oOooooOooo.m8695O0oOoO0oOo(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo);
            interfaceC4823oOooooOooo.mo356O0o0OO0o0O(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo, i);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void m8702O0O0oO0O0o(Handler handler, InterfaceC4823oOooooOooo interfaceC4823oOooooOooo) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(handler);
            AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC4823oOooooOooo);
            this.f10444oOoOoOoO.add(new C0267oOooOoOooO(handler, interfaceC4823oOooooOooo));
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public void m8703O0OOoO0OOo() {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                final InterfaceC4823oOooooOooo interfaceC4823oOooooOooo = c0267oOooOoOooO.f10448oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0267oOooOoOooO.f10447oOooOoOooO, new Runnable() { // from class: O0oooȭO0oooжȭ.O0oOOŲO0oOOࢲŲ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo = this.f1110oOOoooOOoo;
                        interfaceC4823oOooooOooo.mo354O0OooO0Ooo(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo);
                    }
                });
            }
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void m8704O0Oo0O0Oo0() {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                final InterfaceC4823oOooooOooo interfaceC4823oOooooOooo = c0267oOooOoOooO.f10448oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0267oOooOoOooO.f10447oOooOoOooO, new Runnable() { // from class: O0oooȭO0oooжȭ.O0o0oůO0o0oͻů
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo = this.f1106oOOoooOOoo;
                        interfaceC4823oOooooOooo.mo359O0oOOO0oOO(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo);
                    }
                });
            }
        }

        /* renamed from: O0OooūO0Oooېū */
        public void m8705O0OooO0Ooo() {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                final InterfaceC4823oOooooOooo interfaceC4823oOooooOooo = c0267oOooOoOooO.f10448oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0267oOooOoOooO.f10447oOooOoOooO, new Runnable() { // from class: O0oooȭO0oooжȭ.O0oO0űO0oO0ƙű
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo = this.f1108oOOoooOOoo;
                        interfaceC4823oOooooOooo.mo357O0o0oO0o0o(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo);
                    }
                });
            }
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public void m8706O0o00O0o00(final int i) {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                final InterfaceC4823oOooooOooo interfaceC4823oOooooOooo = c0267oOooOoOooO.f10448oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0267oOooOoOooO.f10447oOooOoOooO, new Runnable() { // from class: O0oooȭO0oooжȭ.O0o0OŮO0o0OࢎŮ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4823oOooooOooo.oOooOoOooO.m8698oOOoooOOoo(this.f1104oOOoooOOoo, interfaceC4823oOooooOooo, i);
                    }
                });
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public void m8707O0o0OO0o0O(final Exception exc) {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                final InterfaceC4823oOooooOooo interfaceC4823oOooooOooo = c0267oOooOoOooO.f10448oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0267oOooOoOooO.f10447oOooOoOooO, new Runnable() { // from class: O0oooȭO0oooжȭ.O0OooūO0Oooېū
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo = this.f1099oOOoooOOoo;
                        interfaceC4823oOooooOooo.mo362O0ooO0oo(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo, exc);
                    }
                });
            }
        }

        /* renamed from: O0o0oůO0o0oͻů */
        public void m8708O0o0oO0o0o() {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                final InterfaceC4823oOooooOooo interfaceC4823oOooooOooo = c0267oOooOoOooO.f10448oOooooOooo;
                AbstractC6462OooOoOooOo.m17678ooO00ooO00(c0267oOooOoOooO.f10447oOooOoOooO, new Runnable() { // from class: O0oooȭO0oooжȭ.O0o00ŬO0o00̹Ŭ
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo = this.f1101oOOoooOOoo;
                        interfaceC4823oOooooOooo.mo363OOOoOOOo(oooooooooo.f10445oOooOoOooO, oooooooooo.f10446oOooooOooo);
                    }
                });
            }
        }

        /* renamed from: O0oO0űO0oO0ƙű */
        public void m8709O0oO0O0oO0(InterfaceC4823oOooooOooo interfaceC4823oOooooOooo) {
            Iterator it = this.f10444oOoOoOoO.iterator();
            while (it.hasNext()) {
                C0267oOooOoOooO c0267oOooOoOooO = (C0267oOooOoOooO) it.next();
                if (c0267oOooOoOooO.f10448oOooooOooo == interfaceC4823oOooooOooo) {
                    this.f10444oOoOoOoO.remove(c0267oOooOoOooO);
                }
            }
        }

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public oOooOoOooO m8710O0oOOO0oOO(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            return new oOooOoOooO(this.f10444oOoOoOoO, i, c4936oOooooOooo);
        }

        public oOooOoOooO(CopyOnWriteArrayList copyOnWriteArrayList, int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            this.f10444oOoOoOoO = copyOnWriteArrayList;
            this.f10445oOooOoOooO = i;
            this.f10446oOooooOooo = c4936oOooooOooo;
        }
    }

    /* renamed from: O0OooūO0Oooېū */
    void mo354O0OooO0Ooo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo);

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    void mo356O0o0OO0o0O(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, int i2);

    /* renamed from: O0o0oůO0o0oͻů */
    void mo357O0o0oO0o0o(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo);

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    void mo359O0oOOO0oOO(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo);

    /* renamed from: O0oOoųO0oOoৈų */
    default void m8695O0oOoO0oOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    void mo362O0ooO0oo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, Exception exc);

    /* renamed from: OOOoźOOOoօź */
    void mo363OOOoOOOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo);
}
