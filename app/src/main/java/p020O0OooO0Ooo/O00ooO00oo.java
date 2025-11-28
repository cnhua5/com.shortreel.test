package p020O0OooO0Ooo;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p031O0oO0O0oO0.O000oO000o;
import p033O0oOoO0oOo.C0962oOooooOooo;
import p033O0oOoO0oOo.OOOoOOOo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo implements InterfaceC0865O0o0oO0o0o, AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo, O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f124O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final C0962oOooooOooo f125O00ooO00oo;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f127O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f128oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C2442Ooo0OOoo0O f129oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f131oOooooOooo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Path f130oOooOoOooO = new Path();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final C0873oOooooOooo f126O0O0oO0O0o = new C0873oOooooOooo();

    public O00ooO00oo(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, C0962oOooooOooo c0962oOooooOooo) {
        this.f131oOooooOooo = c0962oOooooOooo.m688oOooooOooo();
        this.f129oOoOoOoO = c2442Ooo0OOoo0O;
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO = c0962oOooooOooo.m686oOOoooOOoo().mo556oOooOoOooO();
        this.f128oOOoooOOoo = abstractC0887oOooOoOooOMo556oOooOoOooO;
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO2 = c0962oOooooOooo.m687oOoOoOoO().mo556oOooOoOooO();
        this.f124O000oO000o = abstractC0887oOooOoOooOMo556oOooOoOooO2;
        this.f125O00ooO00oo = c0962oOooooOooo;
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO2);
        abstractC0887oOooOoOooOMo556oOooOoOooO.m267oOooOoOooO(this);
        abstractC0887oOooOoOooOMo556oOooOoOooO2.m267oOooOoOooO(this);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m136O00ooO00oo() {
        this.f127O0OOoO0OOo = false;
        this.f129oOoOoOoO.invalidateSelf();
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public void mo137O0O0oO0O0o() {
        m136O00ooO00oo();
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void mo138O0OOoO0OOo(List list, List list2) {
        for (int i = 0; i < list.size(); i++) {
            InterfaceC0871oOoOoOoO interfaceC0871oOoOoOoO = (InterfaceC0871oOoOoOoO) list.get(i);
            if (interfaceC0871oOoOoOoO instanceof OOo0OOo0) {
                OOo0OOo0 oOo0OOo0 = (OOo0OOo0) interfaceC0871oOoOoOoO;
                if (oOo0OOo0.m165O0o00O0o00() == OOOoOOOo.oOooOoOooO.SIMULTANEOUSLY) {
                    this.f126O0O0oO0O0o.m179oOooOoOooO(oOo0OOo0);
                    oOo0OOo0.m168oOooOoOooO(this);
                }
            }
        }
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    public String getName() {
        return this.f131oOooooOooo;
    }

    @Override // p020O0OooO0Ooo.InterfaceC0865O0o0oO0o0o
    public Path getPath() {
        if (this.f127O0OOoO0OOo) {
            return this.f130oOooOoOooO;
        }
        this.f130oOooOoOooO.reset();
        if (this.f125O00ooO00oo.m684O000oO000o()) {
            this.f127O0OOoO0OOo = true;
            return this.f130oOooOoOooO;
        }
        PointF pointF = (PointF) this.f128oOOoooOOoo.mo227O0OOoO0OOo();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.f130oOooOoOooO.reset();
        if (this.f125O00ooO00oo.m685O00ooO00oo()) {
            float f5 = -f2;
            this.f130oOooOoOooO.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.f130oOooOoOooO.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.f130oOooOoOooO.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.f130oOooOoOooO.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.f130oOooOoOooO.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.f130oOooOoOooO.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.f130oOooOoOooO.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.f130oOooOoOooO.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.f130oOooOoOooO.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.f130oOooOoOooO.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.f124O000oO000o.mo227O0OOoO0OOo();
        this.f130oOooOoOooO.offset(pointF2.x, pointF2.y);
        this.f130oOooOoOooO.close();
        this.f126O0O0oO0O0o.m180oOooooOooo(this.f130oOooOoOooO);
        this.f127O0OOoO0OOo = true;
        return this.f130oOooOoOooO;
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        if (obj == o0000o0000.f7131O0o00O0o00) {
            this.f128oOOoooOOoo.m265O0oOOO0oOO(oooooooo);
        } else if (obj == o0000o0000.f7134O0oO0O0oO0) {
            this.f124O000oO000o.m265O0oOOO0oOO(oooooooo);
        }
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo140oOooOoOooO(O000oO000o o000oO000o, int i, List list, O000oO000o o000oO000o2) {
        AbstractC1100O0OooO0Ooo.m1664O0o00O0o00(o000oO000o, i, list, o000oO000o2, this);
    }
}
