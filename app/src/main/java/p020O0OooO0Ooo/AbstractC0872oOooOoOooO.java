package p020O0OooO0Ooo;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.O000oO000o;
import com.airbnb.lottie.o0000o0000;
import java.util.ArrayList;
import java.util.List;
import p019O0Oo0O0Oo0.oOooOoOooO;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p032O0oOOO0oOO.C0950oOooooOooo;
import p032O0oOOO0oOO.oOOoooOOoo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p081OOo0OOo0.C1107oOooooOooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0872oOooOoOooO implements AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo, O0o00O0o00, O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C2442Ooo0OOoo0O f257O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AbstractC0969oOooooOooo f258O00ooO00oo;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final float[] f260O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final Paint f261O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f262O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f263O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final List f264O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f265O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f266O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f267O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public float f268O0oOoO0oOo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final PathMeasure f271oOooOoOooO = new PathMeasure();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Path f272oOooooOooo = new Path();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Path f270oOoOoOoO = new Path();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final RectF f269oOOoooOOoo = new RectF();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final List f259O0O0oO0O0o = new ArrayList();

    /* renamed from: O0OooūO0Oooېū.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final List f273oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final OOo0OOo0 f274oOooooOooo;

        public oOooooOooo(OOo0OOo0 oOo0OOo0) {
            this.f273oOooOoOooO = new ArrayList();
            this.f274oOooooOooo = oOo0OOo0;
        }
    }

    public AbstractC0872oOooOoOooO(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, Paint.Cap cap, Paint.Join join, float f, oOOoooOOoo oooooooooo, C0950oOooooOooo c0950oOooooOooo, List list, C0950oOooooOooo c0950oOooooOooo2) {
        oOooOoOooO oooooooooo2 = new oOooOoOooO(1);
        this.f261O0Oo0O0Oo0 = oooooooooo2;
        this.f268O0oOoO0oOo = 0.0f;
        this.f257O000oO000o = c2442Ooo0OOoo0O;
        this.f258O00ooO00oo = abstractC0969oOooooOooo;
        oooooooooo2.setStyle(Paint.Style.STROKE);
        oooooooooo2.setStrokeCap(cap);
        oooooooooo2.setStrokeJoin(join);
        oooooooooo2.setStrokeMiter(f);
        this.f263O0o00O0o00 = oooooooooo.mo556oOooOoOooO();
        this.f262O0OooO0Ooo = c0950oOooooOooo.mo556oOooOoOooO();
        if (c0950oOooooOooo2 == null) {
            this.f265O0o0oO0o0o = null;
        } else {
            this.f265O0o0oO0o0o = c0950oOooooOooo2.mo556oOooOoOooO();
        }
        this.f264O0o0OO0o0O = new ArrayList(list.size());
        this.f260O0OOoO0OOo = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.f264O0o0OO0o0O.add(((C0950oOooooOooo) list.get(i)).mo556oOooOoOooO());
        }
        abstractC0969oOooooOooo.m758O0OooO0Ooo(this.f263O0o00O0o00);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(this.f262O0OooO0Ooo);
        for (int i2 = 0; i2 < this.f264O0o0OO0o0O.size(); i2++) {
            abstractC0969oOooooOooo.m758O0OooO0Ooo((AbstractC0887oOooOoOooO) this.f264O0o0OO0o0O.get(i2));
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f265O0o0oO0o0o;
        if (abstractC0887oOooOoOooO != null) {
            abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooO);
        }
        this.f263O0o00O0o00.m267oOooOoOooO(this);
        this.f262O0OooO0Ooo.m267oOooOoOooO(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            ((AbstractC0887oOooOoOooO) this.f264O0o0OO0o0O.get(i3)).m267oOooOoOooO(this);
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2 = this.f265O0o0oO0o0o;
        if (abstractC0887oOooOoOooO2 != null) {
            abstractC0887oOooOoOooO2.m267oOooOoOooO(this);
        }
        if (abstractC0969oOooooOooo.mo726Oo0OOOo0OO() != null) {
            p024O0o00O0o00.oOOoooOOoo ooooooooooMo556oOooOoOooO = abstractC0969oOooooOooo.mo726Oo0OOOo0OO().m683oOooOoOooO().mo556oOooOoOooO();
            this.f267O0oOOO0oOO = ooooooooooMo556oOooOoOooO;
            ooooooooooMo556oOooOoOooO.m267oOooOoOooO(this);
            abstractC0969oOooooOooo.m758O0OooO0Ooo(this.f267O0oOOO0oOO);
        }
    }

    @Override // p020O0OooO0Ooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public void mo134O000oO000o(RectF rectF, Matrix matrix, boolean z) {
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("StrokeContent#getBounds");
        }
        this.f272oOooooOooo.reset();
        for (int i = 0; i < this.f259O0O0oO0O0o.size(); i++) {
            oOooooOooo oooooooooo = (oOooooOooo) this.f259O0O0oO0O0o.get(i);
            for (int i2 = 0; i2 < oooooooooo.f273oOooOoOooO.size(); i2++) {
                this.f272oOooooOooo.addPath(((InterfaceC0865O0o0oO0o0o) oooooooooo.f273oOooOoOooO.get(i2)).getPath(), matrix);
            }
        }
        this.f272oOooooOooo.computeBounds(this.f269oOOoooOOoo, false);
        float fM250O0ooO0oo = ((p024O0o00O0o00.oOOoooOOoo) this.f262O0OooO0Ooo).m250O0ooO0oo();
        RectF rectF2 = this.f269oOOoooOOoo;
        float f = fM250O0ooO0oo / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.f269oOOoooOOoo);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("StrokeContent#getBounds");
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m175O00ooO00oo() {
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("StrokeContent#applyDashPattern");
        }
        if (this.f264O0o0OO0o0O.isEmpty()) {
            if (O000oO000o.m5938O0OOoO0OOo()) {
                O000oO000o.m5942oOoOoOoO("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i = 0; i < this.f264O0o0OO0o0O.size(); i++) {
            this.f260O0OOoO0OOo[i] = ((Float) ((AbstractC0887oOooOoOooO) this.f264O0o0OO0o0O.get(i)).mo227O0OOoO0OOo()).floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.f260O0OOoO0OOo;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f260O0OOoO0OOo;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f265O0o0oO0o0o;
        this.f261O0Oo0O0Oo0.setPathEffect(new DashPathEffect(this.f260O0OOoO0OOo, abstractC0887oOooOoOooO == null ? 0.0f : ((Float) abstractC0887oOooOoOooO.mo227O0OOoO0OOo()).floatValue()));
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("StrokeContent#applyDashPattern");
        }
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo137O0O0oO0O0o() {
        this.f257O000oO000o.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo138O0OOoO0OOo(java.util.List r8, java.util.List r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            O0OooūO0Oooېū.oOoOŞoOoO๓Ş r3 = (p020O0OooO0Ooo.InterfaceC0871oOoOoOoO) r3
            boolean r4 = r3 instanceof p020O0OooO0Ooo.OOo0OOo0
            if (r4 == 0) goto L1f
            O0OooūO0Oooېū.OOo0ŻOOo0૭Ż r3 = (p020O0OooO0Ooo.OOo0OOo0) r3
            O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę r4 = r3.m165O0o00O0o00()
            O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę r5 = p033O0oOoO0oOo.OOOoOOOo.oOooOoOooO.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.m168oOooOoOooO(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            O0OooūO0Oooېū.oOoOŞoOoO๓Ş r3 = (p020O0OooO0Ooo.InterfaceC0871oOoOoOoO) r3
            boolean r4 = r3 instanceof p020O0OooO0Ooo.OOo0OOo0
            if (r4 == 0) goto L55
            r4 = r3
            O0OooūO0Oooېū.OOo0ŻOOo0૭Ż r4 = (p020O0OooO0Ooo.OOo0OOo0) r4
            O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę r5 = r4.m165O0o00O0o00()
            O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę r6 = p033O0oOoO0oOo.OOOoOOOo.oOooOoOooO.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List r3 = r7.f259O0O0oO0O0o
            r3.add(r0)
        L4c:
            O0OooūO0Oooېū.oOooOęoOooOၑę$oOoooĚoOoooюĚ r0 = new O0OooūO0Oooېū.oOooOęoOooOၑę$oOoooĚoOoooюĚ
            r0.<init>(r4)
            r4.m168oOooOoOooO(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof p020O0OooO0Ooo.InterfaceC0865O0o0oO0o0o
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            O0OooūO0Oooېū.oOooOęoOooOၑę$oOoooĚoOoooюĚ r0 = new O0OooūO0Oooېū.oOooOęoOooOၑę$oOoooĚoOoooюĚ
            r0.<init>(r2)
        L60:
            java.util.List r4 = p020O0OooO0Ooo.AbstractC0872oOooOoOooO.oOooooOooo.m177oOooOoOooO(r0)
            O0OooūO0Oooېū.O0o0oůO0o0oͻů r3 = (p020O0OooO0Ooo.InterfaceC0865O0o0oO0o0o) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List r8 = r7.f259O0O0oO0O0o
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p020O0OooO0Ooo.AbstractC0872oOooOoOooO.mo138O0OOoO0OOo(java.util.List, java.util.List):void");
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo135O0Oo0O0Oo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("StrokeContent#draw");
        }
        if (AbstractC1103O0o0oO0o0o.m1690O0OOoO0OOo(matrix)) {
            if (O000oO000o.m5938O0OOoO0OOo()) {
                O000oO000o.m5942oOoOoOoO("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = ((Integer) this.f263O0o00O0o00.mo227O0OOoO0OOo()).intValue() / 100.0f;
        this.f261O0Oo0O0Oo0.setAlpha(AbstractC1100O0OooO0Ooo.m1666oOoOoOoO((int) (i * fIntValue), 0, 255));
        this.f261O0Oo0O0Oo0.setStrokeWidth(((p024O0o00O0o00.oOOoooOOoo) this.f262O0OooO0Ooo).m250O0ooO0oo());
        if (this.f261O0Oo0O0Oo0.getStrokeWidth() <= 0.0f) {
            if (O000oO000o.m5938O0OOoO0OOo()) {
                O000oO000o.m5942oOoOoOoO("StrokeContent#draw");
                return;
            }
            return;
        }
        m175O00ooO00oo();
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f266O0oO0O0oO0;
        if (abstractC0887oOooOoOooO != null) {
            this.f261O0Oo0O0Oo0.setColorFilter((ColorFilter) abstractC0887oOooOoOooO.mo227O0OOoO0OOo());
        }
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2 = this.f267O0oOOO0oOO;
        if (abstractC0887oOooOoOooO2 != null) {
            float fFloatValue = ((Float) abstractC0887oOooOoOooO2.mo227O0OOoO0OOo()).floatValue();
            if (fFloatValue == 0.0f) {
                this.f261O0Oo0O0Oo0.setMaskFilter(null);
            } else if (fFloatValue != this.f268O0oOoO0oOo) {
                this.f261O0Oo0O0Oo0.setMaskFilter(this.f258O00ooO00oo.m770Oo0OoOo0Oo(fFloatValue));
            }
            this.f268O0oOoO0oOo = fFloatValue;
        }
        if (c1107oOooooOooo != null) {
            c1107oOooooOooo.m1727oOOoooOOoo((int) (fIntValue * 255.0f), this.f261O0Oo0O0Oo0);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i2 = 0; i2 < this.f259O0O0oO0O0o.size(); i2++) {
            oOooooOooo oooooooooo = (oOooooOooo) this.f259O0O0oO0O0o.get(i2);
            if (oooooooooo.f274oOooooOooo != null) {
                m176O0OooO0Ooo(canvas, oooooooooo);
            } else {
                if (O000oO000o.m5938O0OOoO0OOo()) {
                    O000oO000o.m5944oOooooOooo("StrokeContent#buildPath");
                }
                this.f272oOooooOooo.reset();
                for (int size = oooooooooo.f273oOooOoOooO.size() - 1; size >= 0; size--) {
                    this.f272oOooooOooo.addPath(((InterfaceC0865O0o0oO0o0o) oooooooooo.f273oOooOoOooO.get(size)).getPath());
                }
                if (O000oO000o.m5938O0OOoO0OOo()) {
                    O000oO000o.m5942oOoOoOoO("StrokeContent#buildPath");
                    O000oO000o.m5944oOooooOooo("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f272oOooooOooo, this.f261O0Oo0O0Oo0);
                if (O000oO000o.m5938O0OOoO0OOo()) {
                    O000oO000o.m5942oOoOoOoO("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("StrokeContent#draw");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m176O0OooO0Ooo(android.graphics.Canvas r14, p020O0OooO0Ooo.AbstractC0872oOooOoOooO.oOooooOooo r15) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p020O0OooO0Ooo.AbstractC0872oOooOoOooO.m176O0OooO0Ooo(android.graphics.Canvas, O0OooūO0Oooېū.oOooOęoOooOၑę$oOoooĚoOoooюĚ):void");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        if (obj == o0000o0000.f7163oOOoooOOoo) {
            this.f263O0o00O0o00.m265O0oOOO0oOO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7138O0oooO0ooo) {
            this.f262O0OooO0Ooo.m265O0oOOO0oOO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7157Ooo0oOoo0o) {
            AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f266O0oO0O0oO0;
            if (abstractC0887oOooOoOooO != null) {
                this.f258O00ooO00oo.m778OoOooOoOoo(abstractC0887oOooOoOooO);
            }
            if (oooooooo == null) {
                this.f266O0oO0O0oO0 = null;
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo0 = new C0886O0oo0O0oo0(oooooooo);
            this.f266O0oO0O0oO0 = c0886O0oo0O0oo0;
            c0886O0oo0O0oo0.m267oOooOoOooO(this);
            this.f258O00ooO00oo.m758O0OooO0Ooo(this.f266O0oO0O0oO0);
            return;
        }
        if (obj == o0000o0000.f7130O0OooO0Ooo) {
            AbstractC0887oOooOoOooO abstractC0887oOooOoOooO2 = this.f267O0oOOO0oOO;
            if (abstractC0887oOooOoOooO2 != null) {
                abstractC0887oOooOoOooO2.m265O0oOOO0oOO(oooooooo);
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo02 = new C0886O0oo0O0oo0(oooooooo);
            this.f267O0oOOO0oOO = c0886O0oo0O0oo02;
            c0886O0oo0O0oo02.m267oOooOoOooO(this);
            this.f258O00ooO00oo.m758O0OooO0Ooo(this.f267O0oOOO0oOO);
        }
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public void mo140oOooOoOooO(p031O0oO0O0oO0.O000oO000o o000oO000o, int i, List list, p031O0oO0O0oO0.O000oO000o o000oO000o2) {
        AbstractC1100O0OooO0Ooo.m1664O0o00O0o00(o000oO000o, i, list, o000oO000o2, this);
    }
}
