package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.O000oO000o;
import java.io.InputStream;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p147Ooo0OOoo0O.OoOO0OoOO0;

/* renamed from: com.bumptech.glide.load.data.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O0o00O0o00 implements O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final OoOO0OoOO0 f8060oOooOoOooO;

    /* renamed from: com.bumptech.glide.load.data.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements O000oO000o.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC1233oOooooOooo f8061oOooOoOooO;

        public oOooOoOooO(InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8061oOooOoOooO = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.data.O000oO000o.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public O000oO000o mo3680oOooooOooo(InputStream inputStream) {
            return new O0o00O0o00(inputStream, this.f8061oOooOoOooO);
        }

        @Override // com.bumptech.glide.load.data.O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3679oOooOoOooO() {
            return InputStream.class;
        }
    }

    public O0o00O0o00(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        OoOO0OoOO0 ooOO0OoOO0 = new OoOO0OoOO0(inputStream, interfaceC1233oOooooOooo);
        this.f8060oOooOoOooO = ooOO0OoOO0;
        ooOO0OoOO0.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.O000oO000o
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public InputStream mo3676oOooOoOooO() {
        this.f8060oOooOoOooO.reset();
        return this.f8060oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m6781oOoOoOoO() {
        this.f8060oOooOoOooO.m3622oOOoooOOoo();
    }

    @Override // com.bumptech.glide.load.data.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo3677oOooooOooo() {
        this.f8060oOooOoOooO.release();
    }
}
