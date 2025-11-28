package p238oO00ooO00o;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.imagepipeline.systrace.FrescoSystrace;
import java.util.Iterator;
import p242oO0OOoO0OO.C6494oOoOoOoO;
import p242oO0OOoO0OO.InterfaceC6486O0OooO0Ooo;
import p242oO0OOoO0OO.oOOoooOOoo;
import p306ooO00ooO00.InterfaceC6604oOooooOooo;

/* renamed from: oO00oǏoO00oӊǏ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6474oOooOoOooO implements InterfaceC6604oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C6494oOoOoOoO f17765O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final oOOoooOOoo f17766O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOOoooOOoo f17767oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public O000oO000o f17768oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Drawable f17769oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Resources f17770oOooooOooo;

    public C6474oOooOoOooO(C6475oOooooOooo c6475oOooooOooo) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f17769oOooOoOooO = colorDrawable;
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7846oOooOoOooO("GenericDraweeHierarchy()");
        }
        this.f17770oOooooOooo = c6475oOooooOooo.m17766O0oOoO0oOo();
        this.f17768oOoOoOoO = c6475oOooooOooo.m17768O0oooO0ooo();
        oOOoooOOoo oooooooooo = new oOOoooOOoo(colorDrawable);
        this.f17766O00ooO00oo = oooooooooo;
        int i = 1;
        int size = c6475oOooooOooo.m17760O0OooO0Ooo() != null ? c6475oOooooOooo.m17760O0OooO0Ooo().size() : 1;
        int i2 = (size == 0 ? 1 : size) + (c6475oOooooOooo.m17763O0o0oO0o0o() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i2 + 6];
        drawableArr[0] = m17752oOoOoOoO(c6475oOooooOooo.m17755O000oO000o(), null);
        drawableArr[1] = m17752oOoOoOoO(c6475oOooooOooo.m17761O0o00O0o00(), c6475oOooooOooo.m17762O0o0OO0o0O());
        drawableArr[2] = m17754oOooooOooo(oooooooooo, c6475oOooooOooo.m17787oOOoooOOoo(), c6475oOooooOooo.m17788oOoOoOoO(), c6475oOooooOooo.m17790oOooooOooo());
        drawableArr[3] = m17752oOoOoOoO(c6475oOooooOooo.m17764O0oO0O0oO0(), c6475oOooooOooo.m17765O0oOOO0oOO());
        drawableArr[4] = m17752oOoOoOoO(c6475oOooooOooo.m17767O0oo0O0oo0(), c6475oOooooOooo.m17769O0ooO0oo());
        drawableArr[5] = m17752oOoOoOoO(c6475oOooooOooo.m17758O0OOoO0OOo(), c6475oOooooOooo.m17759O0Oo0O0Oo0());
        if (i2 > 0) {
            if (c6475oOooooOooo.m17760O0OooO0Ooo() != null) {
                Iterator it = c6475oOooooOooo.m17760O0OooO0Ooo().iterator();
                i = 0;
                while (it.hasNext()) {
                    drawableArr[i + 6] = m17752oOoOoOoO((Drawable) it.next(), null);
                    i++;
                }
            }
            if (c6475oOooooOooo.m17763O0o0oO0o0o() != null) {
                drawableArr[i + 6] = m17752oOoOoOoO(c6475oOooooOooo.m17763O0o0oO0o0o(), null);
            }
        }
        C6494oOoOoOoO c6494oOoOoOoO = new C6494oOoOoOoO(drawableArr, false, 2);
        this.f17765O000oO000o = c6494oOoOoOoO;
        c6494oOoOoOoO.m17907O0oOoO0oOo(c6475oOooooOooo.m17757O0O0oO0O0o());
        oOOoooOOoo oooooooooo2 = new oOOoooOOoo(O00ooO00oo.m17736O000oO000o(c6494oOoOoOoO, this.f17768oOoOoOoO));
        this.f17767oOOoooOOoo = oooooooooo2;
        oooooooooo2.mutate();
        m17750O0O0oO0O0o();
        if (FrescoSystrace.m7845oOOoooOOoo()) {
            FrescoSystrace.m7847oOooooOooo();
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m17748O000oO000o() {
        m17749O00ooO00oo(1);
        m17749O00ooO00oo(2);
        m17749O00ooO00oo(3);
        m17749O00ooO00oo(4);
        m17749O00ooO00oo(5);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m17749O00ooO00oo(int i) {
        if (i >= 0) {
            this.f17765O000oO000o.m17900O0OOoO0OOo(i);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m17750O0O0oO0O0o() {
        C6494oOoOoOoO c6494oOoOoOoO = this.f17765O000oO000o;
        if (c6494oOoOoOoO != null) {
            c6494oOoOoOoO.m17911oOooOoOooO();
            this.f17765O000oO000o.m17909oOOoooOOoo();
            m17748O000oO000o();
            m17751oOOoooOOoo(1);
            this.f17765O000oO000o.m17901O0OooO0Ooo();
            this.f17765O000oO000o.m17910oOoOoOoO();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final void m17751oOOoooOOoo(int i) {
        if (i >= 0) {
            this.f17765O000oO000o.m17899O00ooO00oo(i);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Drawable m17752oOoOoOoO(Drawable drawable, InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo) {
        return O00ooO00oo.m17737O00ooO00oo(O00ooO00oo.m17739oOOoooOOoo(drawable, this.f17768oOoOoOoO, this.f17770oOooooOooo), interfaceC6486O0OooO0Ooo);
    }

    @Override // p306ooO00ooO00.InterfaceC6604oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Drawable mo17753oOooOoOooO() {
        return this.f17767oOOoooOOoo;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Drawable m17754oOooooOooo(Drawable drawable, InterfaceC6486O0OooO0Ooo interfaceC6486O0OooO0Ooo, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return O00ooO00oo.m17738O0O0oO0O0o(drawable, interfaceC6486O0OooO0Ooo, pointF);
    }
}
