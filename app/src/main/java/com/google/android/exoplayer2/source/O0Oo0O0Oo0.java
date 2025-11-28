package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.upstream.O00ooO00oo;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p041O0oooO0ooo.InterfaceC1003O0oo0O0oo0;
import p120Oo0oOo0o.C1203O0oOoO0oOo;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;

/* renamed from: com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface O0Oo0O0Oo0 {

    /* renamed from: com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę */
        void mo2678oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0, AbstractC4930oooooooooo abstractC4930oooooooooo);
    }

    /* renamed from: com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        O0Oo0O0Oo0 mo9821oOoOoOoO(C4863o0ooOo0ooO c4863o0ooOo0ooO);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        oOooOoOooO mo9822oOooOoOooO(O00ooO00oo o00ooO00oo);

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        oOooOoOooO mo9823oOooooOooo(InterfaceC1003O0oo0O0oo0 interfaceC1003O0oo0O0oo0);
    }

    /* renamed from: com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4936oOooooOooo extends C1203O0oOoO0oOo {
        public C4936oOooooOooo(Object obj) {
            super(obj);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C4936oOooooOooo m9824oOoOoOoO(Object obj) {
            return new C4936oOooooOooo(super.m2653oOooOoOooO(obj));
        }

        public C4936oOooooOooo(Object obj, long j) {
            super(obj, j);
        }

        public C4936oOooooOooo(Object obj, long j, int i) {
            super(obj, j, i);
        }

        public C4936oOooooOooo(Object obj, int i, int i2, long j) {
            super(obj, i, i2, j);
        }

        public C4936oOooooOooo(C1203O0oOoO0oOo c1203O0oOoO0oOo) {
            super(c1203O0oOoO0oOo);
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    void mo9772O000oO000o(O0OOoO0OOo o0OOoO0OOo);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    void mo9813O00ooO00oo(oOoOoOoO oooooooo);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    void mo9814O0O0oO0O0o(oOoOoOoO oooooooo);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    void mo9815O0Oo0O0Oo0(oOoOoOoO oooooooo, InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo, C0933o0oO0o0oO0 c0933o0oO0o0oO0);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    void mo9816O0OooO0Ooo(Handler handler, InterfaceC4823oOooooOooo interfaceC4823oOooooOooo);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    void mo9817O0o00O0o00(InterfaceC4823oOooooOooo interfaceC4823oOooooOooo);

    default AbstractC4930oooooooooo getInitialTimeline() {
        return null;
    }

    C4863o0ooOo0ooO getMediaItem();

    default boolean isSingleWindow() {
        return true;
    }

    void maybeThrowSourceInfoRefreshError();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    void mo9818oOOoooOOoo(Handler handler, InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo);

    /* renamed from: oOoOŞoOoO๓Ş */
    O0OOoO0OOo mo9776oOoOoOoO(C4936oOooooOooo c4936oOooooOooo, InterfaceC6376oOooooOooo interfaceC6376oOooooOooo, long j);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    void mo9819oOooOoOooO(oOoOoOoO oooooooo);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    void mo9820oOooooOooo(InterfaceC4937O0OooO0Ooo interfaceC4937O0OooO0Ooo);
}
