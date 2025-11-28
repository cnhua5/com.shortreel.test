package p033O0oOoO0oOo;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p031O0oO0O0oO0.C0941oOooOoOooO;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0oOoųO0oOoৈų.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0955O0oOOO0oOO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean f781oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final List f782oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public PointF f783oOooooOooo;

    public C0955O0oOOO0oOO(PointF pointF, boolean z, List list) {
        this.f783oOooooOooo = pointF;
        this.f781oOoOoOoO = z;
        this.f782oOooOoOooO = new ArrayList(list);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m636O000oO000o(boolean z) {
        this.f781oOoOoOoO = z;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m637O00ooO00oo(float f, float f2) {
        if (this.f783oOooooOooo == null) {
            this.f783oOooooOooo = new PointF();
        }
        this.f783oOooooOooo.set(f, f2);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m638oOOoooOOoo() {
        return this.f781oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m639oOoOoOoO(C0955O0oOOO0oOO c0955O0oOOO0oOO, C0955O0oOOO0oOO c0955O0oOOO0oOO2, float f) {
        if (this.f783oOooooOooo == null) {
            this.f783oOooooOooo = new PointF();
        }
        this.f781oOoOoOoO = c0955O0oOOO0oOO.m638oOOoooOOoo() || c0955O0oOOO0oOO2.m638oOOoooOOoo();
        if (c0955O0oOOO0oOO.m640oOooOoOooO().size() != c0955O0oOOO0oOO2.m640oOooOoOooO().size()) {
            O000oO000o.m1626oOoOoOoO("Curves must have the same number of control points. Shape 1: " + c0955O0oOOO0oOO.m640oOooOoOooO().size() + "\tShape 2: " + c0955O0oOOO0oOO2.m640oOooOoOooO().size());
        }
        int iMin = Math.min(c0955O0oOOO0oOO.m640oOooOoOooO().size(), c0955O0oOOO0oOO2.m640oOooOoOooO().size());
        if (this.f782oOooOoOooO.size() < iMin) {
            for (int size = this.f782oOooOoOooO.size(); size < iMin; size++) {
                this.f782oOooOoOooO.add(new C0941oOooOoOooO());
            }
        } else if (this.f782oOooOoOooO.size() > iMin) {
            for (int size2 = this.f782oOooOoOooO.size() - 1; size2 >= iMin; size2--) {
                List list = this.f782oOooOoOooO;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM641oOooooOooo = c0955O0oOOO0oOO.m641oOooooOooo();
        PointF pointFM641oOooooOooo2 = c0955O0oOOO0oOO2.m641oOooooOooo();
        m637O00ooO00oo(AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM641oOooooOooo.x, pointFM641oOooooOooo2.x, f), AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM641oOooooOooo.y, pointFM641oOooooOooo2.y, f));
        for (int size3 = this.f782oOooOoOooO.size() - 1; size3 >= 0; size3--) {
            C0941oOooOoOooO c0941oOooOoOooO = (C0941oOooOoOooO) c0955O0oOOO0oOO.m640oOooOoOooO().get(size3);
            C0941oOooOoOooO c0941oOooOoOooO2 = (C0941oOooOoOooO) c0955O0oOOO0oOO2.m640oOooOoOooO().get(size3);
            PointF pointFM552oOooOoOooO = c0941oOooOoOooO.m552oOooOoOooO();
            PointF pointFM553oOooooOooo = c0941oOooOoOooO.m553oOooooOooo();
            PointF pointFM551oOoOoOoO = c0941oOooOoOooO.m551oOoOoOoO();
            PointF pointFM552oOooOoOooO2 = c0941oOooOoOooO2.m552oOooOoOooO();
            PointF pointFM553oOooooOooo2 = c0941oOooOoOooO2.m553oOooooOooo();
            PointF pointFM551oOoOoOoO2 = c0941oOooOoOooO2.m551oOoOoOoO();
            ((C0941oOooOoOooO) this.f782oOooOoOooO.get(size3)).m550oOOoooOOoo(AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM552oOooOoOooO.x, pointFM552oOooOoOooO2.x, f), AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM552oOooOoOooO.y, pointFM552oOooOoOooO2.y, f));
            ((C0941oOooOoOooO) this.f782oOooOoOooO.get(size3)).m548O000oO000o(AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM553oOooooOooo.x, pointFM553oOooooOooo2.x, f), AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM553oOooooOooo.y, pointFM553oOooooOooo2.y, f));
            ((C0941oOooOoOooO) this.f782oOooOoOooO.get(size3)).m549O00ooO00oo(AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM551oOoOoOoO.x, pointFM551oOoOoOoO2.x, f), AbstractC1100O0OooO0Ooo.m1662O0Oo0O0Oo0(pointFM551oOoOoOoO.y, pointFM551oOoOoOoO2.y, f));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public List m640oOooOoOooO() {
        return this.f782oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public PointF m641oOooooOooo() {
        return this.f783oOooooOooo;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f782oOooOoOooO.size() + "closed=" + this.f781oOoOoOoO + AbstractJsonLexerKt.END_OBJ;
    }

    public C0955O0oOOO0oOO() {
        this.f782oOooOoOooO = new ArrayList();
    }
}
