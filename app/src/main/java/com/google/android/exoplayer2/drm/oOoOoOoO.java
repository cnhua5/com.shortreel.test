package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.drm.oOoOoOoO;
import p027O0o0O0o0.C0933o0oO0o0oO0;

/* renamed from: com.google.android.exoplayer2.drm.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public interface oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOoOoOoO f10436oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final oOoOoOoO f10437oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.drm.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC4821oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final InterfaceC4821oOooooOooo f10438oOooOoOooO = new InterfaceC4821oOooooOooo() { // from class: O0oooȭO0oooжȭ.O0oOoųO0oOoৈų
            @Override // com.google.android.exoplayer2.drm.oOoOoOoO.InterfaceC4821oOooooOooo
            public final void release() {
                oOoOoOoO.InterfaceC4821oOooooOooo.m8693oOooOoOooO();
            }
        };

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        static /* synthetic */ void m8693oOooOoOooO() {
        }

        void release();
    }

    static {
        oOooOoOooO oooooooooo = new oOooOoOooO();
        f10436oOooOoOooO = oooooooooo;
        f10437oOooooOooo = oooooooooo;
    }

    /* renamed from: oOOooşoOOooವş */
    int mo8635oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0);

    /* renamed from: oOoOŞoOoO๓Ş */
    default InterfaceC4821oOooooOooo mo8636oOoOoOoO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        return InterfaceC4821oOooooOooo.f10438oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę */
    void mo8637oOooOoOooO(Looper looper, C0933o0oO0o0oO0 c0933o0oO0o0oO0);

    /* renamed from: oOoooĚoOoooюĚ */
    DrmSession mo8638oOooooOooo(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0);

    default void prepare() {
    }

    default void release() {
    }

    /* renamed from: com.google.android.exoplayer2.drm.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements oOoOoOoO {
        @Override // com.google.android.exoplayer2.drm.oOoOoOoO
        /* renamed from: oOOooşoOOooವş */
        public int mo8635oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0) {
            return c4857o0o0o0o0.f10924O0ooO0oo != null ? 1 : 0;
        }

        @Override // com.google.android.exoplayer2.drm.oOoOoOoO
        /* renamed from: oOoooĚoOoooюĚ */
        public DrmSession mo8638oOooooOooo(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
            if (c4857o0o0o0o0.f10924O0ooO0oo == null) {
                return null;
            }
            return new O00ooO00oo(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // com.google.android.exoplayer2.drm.oOoOoOoO
        /* renamed from: oOooOęoOooOၑę */
        public void mo8637oOooOoOooO(Looper looper, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        }
    }
}
