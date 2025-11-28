package p267oOOooOOo;

import java.io.IOException;
import java.io.InputStream;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p215o0o0Oo0o0O.AbstractC6391O0o0oO0o0o;
import p215o0o0Oo0o0O.AbstractC6393oOooooOooo;
import p224o0oOOo0oOO.InterfaceC6422oOooOoOooO;
import p224o0oOOo0oOO.O000oO000o;
import p230o0ooOo0ooO.AbstractC6437oOooooOooo;
import p273oOo00oOo00.O0OOoO0OOo;

/* renamed from: oOOoǤoOOoʬǤ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6523oOooooOooo {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f18164O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC6422oOooOoOooO f18165O0OOoO0OOo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f18167oOoOoOoO = 0;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f18169oOooooOooo = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f18166oOOoooOOoo = 0;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int f18163O00ooO00oo = 0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f18162O000oO000o = 0;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f18168oOooOoOooO = 0;

    public C6523oOooooOooo(InterfaceC6422oOooOoOooO interfaceC6422oOooOoOooO) {
        this.f18165O0OOoO0OOo = (InterfaceC6422oOooOoOooO) AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(interfaceC6422oOooOoOooO);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m18083oOooooOooo(int i) {
        if (i == 1) {
            return false;
        }
        return ((i >= 208 && i <= 215) || i == 217 || i == 216) ? false : true;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m18084O000oO000o(int i) {
        int i2 = this.f18166oOOoooOOoo;
        if (i2 > 0) {
            this.f18163O00ooO00oo = i;
        }
        this.f18166oOOoooOOoo = i2 + 1;
        this.f18162O000oO000o = i2;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean m18085O00ooO00oo(O0OOoO0OOo o0OOoO0OOo) {
        if (this.f18168oOooOoOooO == 6 || o0OOoO0OOo.m18136OoOooOoOoo() <= this.f18167oOoOoOoO) {
            return false;
        }
        O000oO000o o000oO000o = new O000oO000o(o0OOoO0OOo.m18133Oo0oOOo0oO(), (byte[]) this.f18165O0OOoO0OOo.get(16384), this.f18165O0OOoO0OOo);
        try {
            AbstractC6437oOooooOooo.m17361oOooOoOooO(o000oO000o, this.f18167oOoOoOoO);
            return m18088oOooOoOooO(o000oO000o);
        } catch (IOException e) {
            AbstractC6391O0o0oO0o0o.m17036oOooOoOooO(e);
            return false;
        } finally {
            AbstractC6393oOooooOooo.m17040oOooooOooo(o000oO000o);
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m18086oOOoooOOoo() {
        return this.f18162O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m18087oOoOoOoO() {
        return this.f18163O00ooO00oo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m18088oOooOoOooO(InputStream inputStream) throws Throwable {
        int i;
        int i2 = this.f18162O000oO000o;
        while (this.f18168oOooOoOooO != 6 && (i = inputStream.read()) != -1) {
            try {
                int i3 = this.f18167oOoOoOoO;
                this.f18167oOoOoOoO = i3 + 1;
                if (this.f18164O0O0oO0O0o) {
                    this.f18168oOooOoOooO = 6;
                    this.f18164O0O0oO0O0o = false;
                    return false;
                }
                int i4 = this.f18168oOooOoOooO;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.f18168oOooOoOooO = 5;
                                } else if (i4 != 5) {
                                    AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(false);
                                } else {
                                    int i5 = ((this.f18169oOooooOooo << 8) + i) - 2;
                                    AbstractC6437oOooooOooo.m17361oOooOoOooO(inputStream, i5);
                                    this.f18167oOoOoOoO += i5;
                                    this.f18168oOooOoOooO = 2;
                                }
                            } else if (i == 255) {
                                this.f18168oOooOoOooO = 3;
                            } else if (i == 0) {
                                this.f18168oOooOoOooO = 2;
                            } else if (i == 217) {
                                this.f18164O0O0oO0O0o = true;
                                m18084O000oO000o(i3 - 1);
                                this.f18168oOooOoOooO = 2;
                            } else {
                                if (i == 218) {
                                    m18084O000oO000o(i3 - 1);
                                }
                                if (m18083oOooooOooo(i)) {
                                    this.f18168oOooOoOooO = 4;
                                } else {
                                    this.f18168oOooOoOooO = 2;
                                }
                            }
                        } else if (i == 255) {
                            this.f18168oOooOoOooO = 3;
                        }
                    } else if (i == 216) {
                        this.f18168oOooOoOooO = 2;
                    } else {
                        this.f18168oOooOoOooO = 6;
                    }
                } else if (i == 255) {
                    this.f18168oOooOoOooO = 1;
                } else {
                    this.f18168oOooOoOooO = 6;
                }
                this.f18169oOooooOooo = i;
            } catch (IOException e) {
                AbstractC6391O0o0oO0o0o.m17036oOooOoOooO(e);
            }
        }
        return (this.f18168oOooOoOooO == 6 || this.f18162O000oO000o == i2) ? false : true;
    }
}
