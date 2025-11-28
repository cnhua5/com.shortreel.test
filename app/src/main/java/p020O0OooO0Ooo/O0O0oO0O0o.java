package p020O0OooO0Ooo;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.O000oO000o;
import com.airbnb.lottie.o0000o0000;
import java.util.ArrayList;
import java.util.List;
import p019O0Oo0O0Oo0.oOooOoOooO;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p024O0o00O0o00.C0889oOooooOooo;
import p024O0o00O0o00.oOOoooOOoo;
import p033O0oOoO0oOo.C0956O0oOoO0oOo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.C1107oOooooOooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.O0O0oŦO0O0oࢼŦ */
/* loaded from: classes3.dex */
public class O0O0oO0O0o implements O000oO000o, AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo, O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š */
    public final boolean f132O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final List f133O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final AbstractC0887oOooOoOooO f134O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final AbstractC0887oOooOoOooO f135O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public AbstractC0887oOooOoOooO f136O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final C2442Ooo0OOoo0O f137O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public AbstractC0887oOooOoOooO f138O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public float f139O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş */
    public final String f140oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final AbstractC0969oOooooOooo f141oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Path f142oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final Paint f143oOooooOooo;

    public O0O0oO0O0o(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, C0956O0oOoO0oOo c0956O0oOoO0oOo) {
        Path path = new Path();
        this.f142oOooOoOooO = path;
        this.f143oOooooOooo = new oOooOoOooO(1);
        this.f133O00ooO00oo = new ArrayList();
        this.f141oOoOoOoO = abstractC0969oOooooOooo;
        this.f140oOOoooOOoo = c0956O0oOoO0oOo.m644oOOoooOOoo();
        this.f132O000oO000o = c0956O0oOoO0oOo.m643O00ooO00oo();
        this.f137O0OooO0Ooo = c2442Ooo0OOoo0O;
        if (abstractC0969oOooooOooo.mo726Oo0OOOo0OO() != null) {
            oOOoooOOoo ooooooooooMo556oOooOoOooO = abstractC0969oOooooOooo.mo726Oo0OOOo0OO().m683oOooOoOooO().mo556oOooOoOooO();
            this.f138O0o00O0o00 = ooooooooooMo556oOooOoOooO;
            ooooooooooMo556oOooOoOooO.m267oOooOoOooO(this);
            abstractC0969oOooooOooo.m758O0OooO0Ooo(this.f138O0o00O0o00);
        }
        if (c0956O0oOoO0oOo.m646oOooooOooo() == null || c0956O0oOoO0oOo.m642O000oO000o() == null) {
            this.f134O0O0oO0O0o = null;
            this.f135O0OOoO0OOo = null;
            return;
        }
        path.setFillType(c0956O0oOoO0oOo.m645oOoOoOoO());
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO = c0956O0oOoO0oOo.m646oOooooOooo().mo556oOooOoOooO();
        this.f134O0O0oO0O0o = abstractC0887oOooOoOooOMo556oOooOoOooO;
        abstractC0887oOooOoOooOMo556oOooOoOooO.m267oOooOoOooO(this);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO);
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO2 = c0956O0oOoO0oOo.m642O000oO000o().mo556oOooOoOooO();
        this.f135O0OOoO0OOo = abstractC0887oOooOoOooOMo556oOooOoOooO2;
        abstractC0887oOooOoOooOMo556oOooOoOooO2.m267oOooOoOooO(this);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO2);
    }

    @Override // p020O0OooO0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public void mo134O000oO000o(RectF rectF, Matrix matrix, boolean z) {
        this.f142oOooOoOooO.reset();
        for (int i = 0; i < this.f133O00ooO00oo.size(); i++) {
            this.f142oOooOoOooO.addPath(((InterfaceC0865O0o0oO0o0o) this.f133O00ooO00oo.get(i)).getPath(), matrix);
        }
        this.f142oOooOoOooO.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo137O0O0oO0O0o() {
        this.f137O0OooO0Ooo.invalidateSelf();
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo138O0OOoO0OOo(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC0871oOoOoOoO interfaceC0871oOoOoOoO = (InterfaceC0871oOoOoOoO) list2.get(i);
            if (interfaceC0871oOoOoOoO instanceof InterfaceC0865O0o0oO0o0o) {
                this.f133O00ooO00oo.add((InterfaceC0865O0o0oO0o0o) interfaceC0871oOoOoOoO);
            }
        }
    }

    @Override // p020O0OooO0Ooo.O000oO000o
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo135O0Oo0O0Oo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        if (this.f132O000oO000o) {
            return;
        }
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("FillContent#draw");
        }
        float fIntValue = ((Integer) this.f135O0OOoO0OOo.mo227O0OOoO0OOo()).intValue() / 100.0f;
        this.f143oOooooOooo.setColor((AbstractC1100O0OooO0Ooo.m1666oOoOoOoO((int) (i * fIntValue), 0, 255) << 24) | (((C0889oOooooOooo) this.f134O0O0oO0O0o).m276O0ooO0oo() & ViewCompat.MEASURED_SIZE_MASK));
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f136O0Oo0O0Oo0;
        if (abstractC0887oOooOoOooO != null) {
            this.f143oOooooOooo.setColorFilter((ColorFilter) abstractC0887oOooOoOooO.mo227O0OOoO0OOo());
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2 = this.f138O0o00O0o00;
        if (abstractC0887oOooOoOooO2 != null) {
            float fFloatValue = ((Float) abstractC0887oOooOoOooO2.mo227O0OOoO0OOo()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f143oOooooOooo.setMaskFilter(null);
            } else if (fFloatValue != this.f139O0o0OO0o0O) {
                this.f143oOooooOooo.setMaskFilter(this.f141oOoOoOoO.m770Oo0OoOo0Oo(fFloatValue));
            }
            this.f139O0o0OO0o0O = fFloatValue;
        }
        if (c1107oOooooOooo != null) {
            c1107oOooooOooo.m1727oOOoooOOoo((int) (fIntValue * 255.0f), this.f143oOooooOooo);
        } else {
            this.f143oOooooOooo.clearShadowLayer();
        }
        this.f142oOooOoOooO.reset();
        for (int i2 = 0; i2 < this.f133O00ooO00oo.size(); i2++) {
            this.f142oOooOoOooO.addPath(((InterfaceC0865O0o0oO0o0o) this.f133O00ooO00oo.get(i2)).getPath(), matrix);
        }
        canvas.drawPath(this.f142oOooOoOooO, this.f143oOooooOooo);
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("FillContent#draw");
        }
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    public String getName() {
        return this.f140oOOoooOOoo;
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        if (obj == o0000o0000.f7165oOooOoOooO) {
            this.f134O0O0oO0O0o.m265O0oOOO0oOO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7163oOOoooOOoo) {
            this.f135O0OOoO0OOo.m265O0oOOO0oOO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7157Ooo0oOoo0o) {
            AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f136O0Oo0O0Oo0;
            if (abstractC0887oOooOoOooO != null) {
                this.f141oOoOoOoO.m778OoOooOoOoo(abstractC0887oOooOoOooO);
            }
            if (oooooooo == null) {
                this.f136O0Oo0O0Oo0 = null;
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo0 = new C0886O0oo0O0oo0(oooooooo);
            this.f136O0Oo0O0Oo0 = c0886O0oo0O0oo0;
            c0886O0oo0O0oo0.m267oOooOoOooO(this);
            this.f141oOoOoOoO.m758O0OooO0Ooo(this.f136O0Oo0O0Oo0);
            return;
        }
        if (obj == o0000o0000.f7130O0OooO0Ooo) {
            AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2 = this.f138O0o00O0o00;
            if (abstractC0887oOooOoOooO2 != null) {
                abstractC0887oOooOoOooO2.m265O0oOOO0oOO(oooooooo);
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo02 = new C0886O0oo0O0oo0(oooooooo);
            this.f138O0o00O0o00 = c0886O0oo0O0oo02;
            c0886O0oo0O0oo02.m267oOooOoOooO(this);
            this.f141oOoOoOoO.m758O0OooO0Ooo(this.f138O0o00O0o00);
        }
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public void mo140oOooOoOooO(p031O0oO0O0oO0.O000oO000o o000oO000o, int i, List list, p031O0oO0O0oO0.O000oO000o o000oO000o2) {
        AbstractC1100O0OooO0Ooo.m1664O0o00O0o00(o000oO000o, i, list, o000oO000o2, this);
    }
}
