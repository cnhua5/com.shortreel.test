package p020O0OooO0Ooo;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0885O0oOoO0oOo;
import p024O0o00O0o00.oOOoooOOoo;
import p031O0oO0O0oO0.O000oO000o;
import p033O0oOoO0oOo.C0953O0o0oO0o0o;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.C1107oOooooOooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0868O0oOoO0oOo implements O000oO000o, InterfaceC0865O0o0oO0o0o, InterfaceC0863O0OooO0Ooo, AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo, O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f212O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final boolean f213O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f214O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f215O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C0885O0oOoO0oOo f216O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public oOOoooOOoo f217O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AbstractC0969oOooooOooo f218oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C2442Ooo0OOoo0O f219oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Matrix f220oOooOoOooO = new Matrix();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Path f221oOooooOooo = new Path();

    public C0868O0oOoO0oOo(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, C0953O0o0oO0o0o c0953O0o0oO0o0o) {
        this.f219oOoOoOoO = c2442Ooo0OOoo0O;
        this.f218oOOoooOOoo = abstractC0969oOooooOooo;
        this.f212O000oO000o = c0953O0o0oO0o0o.m632oOoOoOoO();
        this.f213O00ooO00oo = c0953O0o0oO0o0o.m630O00ooO00oo();
        oOOoooOOoo ooooooooooMo556oOooOoOooO = c0953O0o0oO0o0o.m633oOooooOooo().mo556oOooOoOooO();
        this.f214O0O0oO0O0o = ooooooooooMo556oOooOoOooO;
        abstractC0969oOooooOooo.m758O0OooO0Ooo(ooooooooooMo556oOooOoOooO);
        ooooooooooMo556oOooOoOooO.m267oOooOoOooO(this);
        oOOoooOOoo ooooooooooMo556oOooOoOooO2 = c0953O0o0oO0o0o.m631oOOoooOOoo().mo556oOooOoOooO();
        this.f215O0OOoO0OOo = ooooooooooMo556oOooOoOooO2;
        abstractC0969oOooooOooo.m758O0OooO0Ooo(ooooooooooMo556oOooOoOooO2);
        ooooooooooMo556oOooOoOooO2.m267oOooOoOooO(this);
        C0885O0oOoO0oOo c0885O0oOoO0oOoM572oOooooOooo = c0953O0o0oO0o0o.m629O000oO000o().m572oOooooOooo();
        this.f216O0Oo0O0Oo0 = c0885O0oOoO0oOoM572oOooooOooo;
        c0885O0oOoO0oOoM572oOooooOooo.m245oOooOoOooO(abstractC0969oOooooOooo);
        c0885O0oOoO0oOoM572oOooooOooo.m246oOooooOooo(this);
    }

    @Override // p020O0OooO0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public void mo134O000oO000o(RectF rectF, Matrix matrix, boolean z) {
        this.f217O0OooO0Ooo.mo134O000oO000o(rectF, matrix, z);
    }

    @Override // p020O0OooO0Ooo.InterfaceC0863O0OooO0Ooo
    /* renamed from: O00ooťO00ooӂť */
    public void mo149O00ooO00oo(ListIterator listIterator) {
        if (this.f217O0OooO0Ooo != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((InterfaceC0871oOoOoOoO) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f217O0OooO0Ooo = new oOOoooOOoo(this.f219oOoOoOoO, this.f218oOOoooOOoo, "Repeater", this.f213O00ooO00oo, arrayList, null);
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo137O0O0oO0O0o() {
        this.f219oOoOoOoO.invalidateSelf();
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo138O0OOoO0OOo(List list, List list2) {
        this.f217O0OooO0Ooo.mo138O0OOoO0OOo(list, list2);
    }

    @Override // p020O0OooO0Ooo.O000oO000o
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo135O0Oo0O0Oo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        float fFloatValue = ((Float) this.f214O0O0oO0O0o.mo227O0OOoO0OOo()).floatValue();
        float fFloatValue2 = ((Float) this.f215O0OOoO0OOo.mo227O0OOoO0OOo()).floatValue();
        float fFloatValue3 = ((Float) this.f216O0Oo0O0Oo0.m241O0Oo0O0Oo0().mo227O0OOoO0OOo()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.f216O0Oo0O0Oo0.m237O000oO000o().mo227O0OOoO0OOo()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.f220oOooOoOooO.set(matrix);
            float f = i2;
            this.f220oOooOoOooO.preConcat(this.f216O0Oo0O0Oo0.m239O0O0oO0O0o(f + fFloatValue2));
            this.f217O0OooO0Ooo.mo135O0Oo0O0Oo0(canvas, this.f220oOooOoOooO, (int) (i * AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(fFloatValue3, fFloatValue4, f / fFloatValue)), c1107oOooooOooo);
        }
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    public String getName() {
        return this.f212O000oO000o;
    }

    @Override // p020O0OooO0Ooo.InterfaceC0865O0o0oO0o0o
    public Path getPath() {
        Path path = this.f217O0OooO0Ooo.getPath();
        this.f221oOooooOooo.reset();
        float fFloatValue = ((Float) this.f214O0O0oO0O0o.mo227O0OOoO0OOo()).floatValue();
        float fFloatValue2 = ((Float) this.f215O0OOoO0OOo.mo227O0OOoO0OOo()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.f220oOooOoOooO.set(this.f216O0Oo0O0Oo0.m239O0O0oO0O0o(i + fFloatValue2));
            this.f221oOooooOooo.addPath(path, this.f220oOooOoOooO);
        }
        return this.f221oOooooOooo;
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        if (this.f216O0Oo0O0Oo0.m244oOoOoOoO(obj, oooooooo)) {
            return;
        }
        if (obj == o0000o0000.f7141OOo0OOo0) {
            this.f214O0O0oO0O0o.m265O0oOOO0oOO(oooooooo);
        } else if (obj == o0000o0000.f7142OOoOOOoO) {
            this.f215O0OOoO0OOo.m265O0oOOO0oOO(oooooooo);
        }
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public void mo140oOooOoOooO(O000oO000o o000oO000o, int i, List list, O000oO000o o000oO000o2) {
        AbstractC1100O0OooO0Ooo.m1664O0o00O0o00(o000oO000o, i, list, o000oO000o2, this);
        for (int i2 = 0; i2 < this.f217O0OooO0Ooo.m171O0o00O0o00().size(); i2++) {
            InterfaceC0871oOoOoOoO interfaceC0871oOoOoOoO = (InterfaceC0871oOoOoOoO) this.f217O0OooO0Ooo.m171O0o00O0o00().get(i2);
            if (interfaceC0871oOoOoOoO instanceof O0o00O0o00) {
                AbstractC1100O0OooO0Ooo.m1664O0o00O0o00(o000oO000o, i, list, o000oO000o2, (O0o00O0o00) interfaceC0871oOoOoOoO);
            }
        }
    }
}
