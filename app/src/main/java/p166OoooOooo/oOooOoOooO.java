package p166OoooOooo;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.impl.ConfirmPopupView;
import p291oo00Ooo00O.C6585oOooooOooo;
import p311ooOO0ooOO0.InterfaceC6616oOooOoOooO;
import p311ooOO0ooOO0.O0O0oO0O0o;
import p311ooOO0ooOO0.oOoOoOoO;

/* renamed from: OoooˉOoooʀˉ.oOooOęoOooOၑę */
/* loaded from: classes6.dex */
public abstract class oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę */
    public static int f4783oOooOoOooO = Color.parseColor("#121212");

    /* renamed from: oOoooĚoOoooюĚ */
    public static int f4784oOooooOooo = 300;

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int f4782oOoOoOoO = Color.parseColor("#55000000");

    /* renamed from: oOOooşoOOooವş */
    public static int f4781oOOoooOOoo = 0;

    /* renamed from: O000oŠO000o͗Š */
    public static int f4777O000oO000o = Color.parseColor("#7F000000");

    /* renamed from: O00ooťO00ooӂť */
    public static int f4778O00ooO00oo = 0;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static int f4779O0O0oO0O0o = 0;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static PointF f4780O0OOoO0OOo = null;

    /* renamed from: OoooˉOoooʀˉ.oOooOęoOooOၑę$oOooOęoOooOၑę */
    public static class C0068oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public final C6585oOooooOooo f4785oOooOoOooO = new C6585oOooooOooo();

        /* renamed from: oOoooĚoOoooюĚ */
        public Context f4786oOooooOooo;

        public C0068oOooOoOooO(Context context) {
            this.f4786oOooooOooo = context;
        }

        /* renamed from: O000oŠO000o͗Š */
        public C0068oOooOoOooO m4185O000oO000o(Boolean bool) {
            this.f4785oOooOoOooO.f18514oOooooOooo = bool;
            return this;
        }

        /* renamed from: O00ooťO00ooӂť */
        public C0068oOooOoOooO m4186O00ooO00oo(Boolean bool) {
            this.f4785oOooOoOooO.f18511oOOoooOOoo = bool;
            return this;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public C0068oOooOoOooO m4187O0O0oO0O0o(boolean z) {
            this.f4785oOooOoOooO.f18501Ooo0OOoo0O = z;
            return this;
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public C0068oOooOoOooO m4188O0OOoO0OOo(O0O0oO0O0o o0O0oO0O0o) {
            this.f4785oOooOoOooO.f18481O0oOoO0oOo = o0O0oO0O0o;
            return this;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public C0068oOooOoOooO m4189O0Oo0O0Oo0(int i) {
            this.f4785oOooOoOooO.f18507OoooOooo = i;
            return this;
        }

        /* renamed from: oOOooşoOOooವş */
        public C0068oOooOoOooO m4190oOOoooOOoo(Boolean bool) {
            this.f4785oOooOoOooO.f18513oOooOoOooO = bool;
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public BasePopupView m4191oOoOoOoO(BasePopupView basePopupView) {
            basePopupView.f13418oOOoooOOoo = this.f4785oOooOoOooO;
            return basePopupView;
        }

        /* renamed from: oOooOęoOooOၑę */
        public ConfirmPopupView m4192oOooOoOooO(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, oOoOoOoO oooooooo, InterfaceC6616oOooOoOooO interfaceC6616oOooOoOooO, boolean z) {
            return m4193oOooooOooo(charSequence, charSequence2, charSequence3, charSequence4, oooooooo, interfaceC6616oOooOoOooO, z, 0);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public ConfirmPopupView m4193oOooooOooo(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, oOoOoOoO oooooooo, InterfaceC6616oOooOoOooO interfaceC6616oOooOoOooO, boolean z, int i) {
            ConfirmPopupView confirmPopupView = new ConfirmPopupView(this.f4786oOooooOooo, i);
            confirmPopupView.m12031o000Oo000O(charSequence, charSequence2, null);
            confirmPopupView.m12029OoooOOoooO(charSequence3);
            confirmPopupView.m12030o0000o0000(charSequence4);
            confirmPopupView.m12032o000o000(oooooooo, interfaceC6616oOooOoOooO);
            confirmPopupView.f13564OooooOoooo = z;
            confirmPopupView.f13418oOOoooOOoo = this.f4785oOooOoOooO;
            return confirmPopupView;
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static int m4180O000oO000o() {
        return f4782oOoOoOoO;
    }

    /* renamed from: oOOooşoOOooವş */
    public static int m4181oOOoooOOoo() {
        return f4777O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m4182oOoOoOoO() {
        return f4783oOooOoOooO;
    }

    /* renamed from: oOooOęoOooOၑę */
    public static int m4183oOooOoOooO() {
        return f4784oOooooOooo;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static int m4184oOooooOooo() {
        return f4781oOOoooOOoo;
    }
}
