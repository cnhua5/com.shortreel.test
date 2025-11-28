package p038O0oo0O0oo0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p024O0o00O0o00.oOOoooOOoo;
import p032O0oOOO0oOO.C0950oOooooOooo;
import p038O0oo0O0oo0.O000oO000o;
import p081OOo0OOo0.C1101O0o0OO0o0O;
import p081OOo0OOo0.C1107oOooooOooo;

/* renamed from: O0oo0ŴO0oo0ဉŴ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOoOoOoO extends AbstractC0969oOooooOooo {

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f936OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final RectF f937OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final RectF f938OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final List f939OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final RectF f940Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final C1101O0o0OO0o0O f941Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final C1101O0o0OO0o0O.oOooOoOooO f942Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public float f943OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public boolean f944Oooo0Oooo0;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public p024O0o00O0o00.oOoOoOoO f945OoooOooo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f946oOooOoOooO;

        static {
            int[] iArr = new int[O000oO000o.EnumC0965oOooooOooo.values().length];
            f946oOooOoOooO = iArr;
            try {
                iArr[O000oO000o.EnumC0965oOooooOooo.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f946oOooOoOooO[O000oO000o.EnumC0965oOooooOooo.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public oOoOoOoO(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, O000oO000o o000oO000o, List list, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        int i;
        AbstractC0969oOooooOooo abstractC0969oOooooOooo;
        super(c2442Ooo0OOoo0O, o000oO000o);
        this.f939OoOoOoOo = new ArrayList();
        this.f937OoOoOOoOoO = new RectF();
        this.f938OoOooOoOoo = new RectF();
        this.f940Ooo00Ooo00 = new RectF();
        this.f941Ooo0OOoo0O = new C1101O0o0OO0o0O();
        this.f942Ooo0oOoo0o = new C1101O0o0OO0o0O.oOooOoOooO();
        this.f944Oooo0Oooo0 = true;
        C0950oOooooOooo c0950oOooooOoooM714OOoOOOoO = o000oO000o.m714OOoOOOoO();
        if (c0950oOooooOoooM714OOoOOOoO != null) {
            oOOoooOOoo ooooooooooMo556oOooOoOooO = c0950oOooooOoooM714OOoOOOoO.mo556oOooOoOooO();
            this.f936OoOO0OoOO0 = ooooooooooMo556oOooOoOooO;
            m758O0OooO0Ooo(ooooooooooMo556oOooOoOooO);
            this.f936OoOO0OoOO0.m267oOooOoOooO(this);
        } else {
            this.f936OoOO0OoOO0 = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(c2427O0OooO0Ooo.m5951O0o00O0o00().size());
        int size = list.size() - 1;
        AbstractC0969oOooooOooo abstractC0969oOooooOooo2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            O000oO000o o000oO000o2 = (O000oO000o) list.get(size);
            AbstractC0969oOooooOooo abstractC0969oOooooOoooM757OOoOOOoO = AbstractC0969oOooooOooo.m757OOoOOOoO(this, o000oO000o2, c2442Ooo0OOoo0O, c2427O0OooO0Ooo);
            if (abstractC0969oOooooOoooM757OOoOOOoO != null) {
                longSparseArray.put(abstractC0969oOooooOoooM757OOoOOOoO.m772Oo0oOOo0oO().m697O000oO000o(), abstractC0969oOooooOoooM757OOoOOOoO);
                if (abstractC0969oOooooOooo2 != null) {
                    abstractC0969oOooooOooo2.m780Ooo0OOoo0O(abstractC0969oOooooOoooM757OOoOOOoO);
                    abstractC0969oOooooOooo2 = null;
                } else {
                    this.f939OoOoOoOo.add(0, abstractC0969oOooooOoooM757OOoOOOoO);
                    int i2 = oOooOoOooO.f946oOooOoOooO[o000oO000o2.m701O0Oo0O0Oo0().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        abstractC0969oOooooOooo2 = abstractC0969oOooooOoooM757OOoOOOoO;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            AbstractC0969oOooooOooo abstractC0969oOooooOooo3 = (AbstractC0969oOooooOooo) longSparseArray.get(longSparseArray.keyAt(i));
            if (abstractC0969oOooooOooo3 != null && (abstractC0969oOooooOooo = (AbstractC0969oOooooOooo) longSparseArray.get(abstractC0969oOooooOooo3.m772Oo0oOOo0oO().m703O0o00O0o00())) != null) {
                abstractC0969oOooooOooo3.m781OooOoOooOo(abstractC0969oOooooOooo);
            }
        }
        if (m771Oo0o0Oo0o0() != null) {
            this.f945OoooOooo = new p024O0o00O0o00.oOoOoOoO(this, this, m771Oo0o0Oo0o0());
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo, p020O0OooO0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public void mo134O000oO000o(RectF rectF, Matrix matrix, boolean z) {
        super.mo134O000oO000o(rectF, matrix, z);
        for (int size = this.f939OoOoOoOo.size() - 1; size >= 0; size--) {
            this.f937OoOoOOoOoO.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((AbstractC0969oOooooOooo) this.f939OoOoOoOo.get(size)).mo134O000oO000o(this.f937OoOoOOoOoO, this.f958O0oOOO0oOO, true);
            rectF.union(this.f937OoOoOOoOoO);
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo
    /* renamed from: OOo0ŻOOo0૭Ż */
    public void mo725OOo0OOo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        Canvas canvasM1675O0OooO0Ooo;
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5944oOooooOooo("CompositionLayer#draw");
        }
        boolean z = false;
        boolean z2 = (c1107oOooooOooo == null && this.f945OoooOooo == null) ? false : true;
        if ((this.f959O0oOoO0oOo.m6062o0OOo0OO() && this.f939OoOoOoOo.size() > 1 && i != 255) || (z2 && this.f959O0oOoO0oOo.m6060o0OOOo0OOO())) {
            z = true;
        }
        int i2 = z ? 255 : i;
        p024O0o00O0o00.oOoOoOoO oooooooo = this.f945OoooOooo;
        if (oooooooo != null) {
            c1107oOooooOooo = oooooooo.m256oOooOoOooO(matrix, i2);
        }
        if (this.f944Oooo0Oooo0 || !"__container".equals(this.f960O0oo0O0oo0.m702O0OooO0Ooo())) {
            this.f938OoOooOoOoo.set(0.0f, 0.0f, this.f960O0oo0O0oo0.m705O0o0oO0o0o(), this.f960O0oo0O0oo0.m704O0o0OO0o0O());
            matrix.mapRect(this.f938OoOooOoOoo);
        } else {
            this.f938OoOooOoOoo.setEmpty();
            Iterator it = this.f939OoOoOoOo.iterator();
            while (it.hasNext()) {
                ((AbstractC0969oOooooOooo) it.next()).mo134O000oO000o(this.f940Ooo00Ooo00, matrix, true);
                this.f938OoOooOoOoo.union(this.f940Ooo00Ooo00);
            }
        }
        if (z) {
            this.f942Ooo0oOoo0o.m1681O00ooO00oo();
            C1101O0o0OO0o0O.oOooOoOooO oooooooooo = this.f942Ooo0oOoo0o;
            oooooooooo.f2208oOooOoOooO = i;
            if (c1107oOooooOooo != null) {
                c1107oOooooOooo.m1729oOooOoOooO(oooooooooo);
                c1107oOooooOooo = null;
            }
            canvasM1675O0OooO0Ooo = this.f941Ooo0OOoo0O.m1675O0OooO0Ooo(canvas, this.f938OoOooOoOoo, this.f942Ooo0oOoo0o);
        } else {
            canvasM1675O0OooO0Ooo = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.f938OoOooOoOoo)) {
            for (int size = this.f939OoOoOoOo.size() - 1; size >= 0; size--) {
                ((AbstractC0969oOooooOooo) this.f939OoOoOoOo.get(size)).mo135O0Oo0O0Oo0(canvasM1675O0OooO0Ooo, matrix, i2, c1107oOooooOooo);
            }
        }
        if (z) {
            this.f941Ooo0OOoo0O.m1670O000oO000o();
        }
        canvas.restore();
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("CompositionLayer#draw");
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo
    /* renamed from: Ooo00ƕOoo00ชƕ */
    public void mo727Ooo00Ooo00(p031O0oO0O0oO0.O000oO000o o000oO000o, int i, List list, p031O0oO0O0oO0.O000oO000o o000oO000o2) {
        for (int i2 = 0; i2 < this.f939OoOoOoOo.size(); i2++) {
            ((AbstractC0969oOooooOooo) this.f939OoOoOoOo.get(i2)).mo140oOooOoOooO(o000oO000o, i, list, o000oO000o2);
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo
    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public void mo752Ooo0oOoo0o(boolean z) {
        super.mo752Ooo0oOoo0o(z);
        Iterator it = this.f939OoOoOoOo.iterator();
        while (it.hasNext()) {
            ((AbstractC0969oOooooOooo) it.next()).mo752Ooo0oOoo0o(z);
        }
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo
    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public void mo753Oooo0Oooo0(float f) {
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5944oOooooOooo("CompositionLayer#setProgress");
        }
        this.f943OooOoOooOo = f;
        super.mo753Oooo0Oooo0(f);
        if (this.f936OoOO0OoOO0 != null) {
            f = ((((Float) this.f936OoOO0OoOO0.mo227O0OOoO0OOo()).floatValue() * this.f960O0oo0O0oo0.m720oOoOoOoO().m5949O0Oo0O0Oo0()) - this.f960O0oo0O0oo0.m720oOoOoOoO().m5956O0oOoO0oOo()) / (this.f959O0oOoO0oOo.m6039Ooo00Ooo00().m5945O000oO000o() + 0.01f);
        }
        if (this.f936OoOO0OoOO0 == null) {
            f -= this.f960O0oo0O0oo0.m710O0oooO0ooo();
        }
        if (this.f960O0oo0O0oo0.m715Oo00oOo00o() != 0.0f && !"__container".equals(this.f960O0oo0O0oo0.m702O0OooO0Ooo())) {
            f /= this.f960O0oo0O0oo0.m715Oo00oOo00o();
        }
        for (int size = this.f939OoOoOoOo.size() - 1; size >= 0; size--) {
            ((AbstractC0969oOooooOooo) this.f939OoOoOoOo.get(size)).mo753Oooo0Oooo0(f);
        }
        if (com.airbnb.lottie.O000oO000o.m5938O0OOoO0OOo()) {
            com.airbnb.lottie.O000oO000o.m5942oOoOoOoO("CompositionLayer#setProgress");
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public float m754OoooOOoooO() {
        return this.f943OooOoOooOo;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public void m755o0000o0000(boolean z) {
        this.f944Oooo0Oooo0 = z;
    }

    @Override // p038O0oo0O0oo0.AbstractC0969oOooooOooo, p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, p085OOoOOOoO.oOoOoOoO oooooooo) {
        p024O0o00O0o00.oOoOoOoO oooooooo2;
        p024O0o00O0o00.oOoOoOoO oooooooo3;
        p024O0o00O0o00.oOoOoOoO oooooooo4;
        p024O0o00O0o00.oOoOoOoO oooooooo5;
        p024O0o00O0o00.oOoOoOoO oooooooo6;
        super.mo139oOoOoOoO(obj, oooooooo);
        if (obj == o0000o0000.f7151OoOO0OoOO0) {
            if (oooooooo == null) {
                AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f936OoOO0OoOO0;
                if (abstractC0887oOooOoOooO != null) {
                    abstractC0887oOooOoOooO.m265O0oOOO0oOO(null);
                    return;
                }
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo0 = new C0886O0oo0O0oo0(oooooooo);
            this.f936OoOO0OoOO0 = c0886O0oo0O0oo0;
            c0886O0oo0O0oo0.m267oOooOoOooO(this);
            m758O0OooO0Ooo(this.f936OoOO0OoOO0);
            return;
        }
        if (obj == o0000o0000.f7125O000oO000o && (oooooooo6 = this.f945OoooOooo) != null) {
            oooooooo6.m257oOooooOooo(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7152OoOoOOoOoO && (oooooooo5 = this.f945OoooOooo) != null) {
            oooooooo5.m252O000oO000o(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7153OoOooOoOoo && (oooooooo4 = this.f945OoooOooo) != null) {
            oooooooo4.m255oOoOoOoO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7155Ooo00Ooo00 && (oooooooo3 = this.f945OoooOooo) != null) {
            oooooooo3.m254oOOoooOOoo(oooooooo);
        } else {
            if (obj != o0000o0000.f7156Ooo0OOoo0O || (oooooooo2 = this.f945OoooOooo) == null) {
                return;
            }
            oooooooo2.m253O00ooO00oo(oooooooo);
        }
    }
}
