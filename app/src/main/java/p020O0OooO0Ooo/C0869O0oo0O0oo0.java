package p020O0OooO0Ooo;

import android.graphics.PointF;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import java.util.ArrayList;
import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p031O0oO0O0oO0.C0941oOooOoOooO;
import p033O0oOoO0oOo.C0954O0oO0O0oO0;
import p033O0oOoO0oOo.C0955O0oOOO0oOO;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;

/* renamed from: O0OooūO0Oooېū.O0oo0ŴO0oo0ဉŴ */
/* loaded from: classes3.dex */
public class C0869O0oo0O0oo0 implements InterfaceC0870O0oooO0ooo, AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo {

    /* renamed from: oOOooşoOOooವş */
    public C0955O0oOOO0oOO f222oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final AbstractC0887oOooOoOooO f223oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final C2442Ooo0OOoo0O f224oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f225oOooooOooo;

    public C0869O0oo0O0oo0(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, C0954O0oO0O0oO0 c0954O0oO0O0oO0) {
        this.f224oOooOoOooO = c2442Ooo0OOoo0O;
        this.f225oOooooOooo = c0954O0oO0O0oO0.m634oOoOoOoO();
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO = c0954O0oO0O0oO0.m635oOooooOooo().mo556oOooOoOooO();
        this.f223oOoOoOoO = abstractC0887oOooOoOooOMo556oOooOoOooO;
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO);
        abstractC0887oOooOoOooOMo556oOooOoOooO.m267oOooOoOooO(this);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static int m156oOoOoOoO(int i, int i2) {
        return i - (m157oOooOoOooO(i, i2) * i2);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static int m157oOooOoOooO(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    /* renamed from: O00ooťO00ooӂť */
    public AbstractC0887oOooOoOooO m158O00ooO00oo() {
        return this.f223oOoOoOoO;
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo137O0O0oO0O0o() {
        this.f224oOooOoOooO.invalidateSelf();
    }

    /* renamed from: O0OooūO0Oooېū */
    public final C0955O0oOOO0oOO m159O0OooO0Ooo(C0955O0oOOO0oOO c0955O0oOOO0oOO) {
        List listM640oOooOoOooO = c0955O0oOOO0oOO.m640oOooOoOooO();
        boolean zM638oOOoooOOoo = c0955O0oOOO0oOO.m638oOOoooOOoo();
        int size = listM640oOooOoOooO.size() - 1;
        int i = 0;
        while (size >= 0) {
            C0941oOooOoOooO c0941oOooOoOooO = (C0941oOooOoOooO) listM640oOooOoOooO.get(size);
            C0941oOooOoOooO c0941oOooOoOooO2 = (C0941oOooOoOooO) listM640oOooOoOooO.get(m156oOoOoOoO(size - 1, listM640oOooOoOooO.size()));
            PointF pointFM551oOoOoOoO = (size != 0 || zM638oOOoooOOoo) ? c0941oOooOoOooO2.m551oOoOoOoO() : c0955O0oOOO0oOO.m641oOooooOooo();
            i = (((size != 0 || zM638oOOoooOOoo) ? c0941oOooOoOooO2.m553oOooooOooo() : pointFM551oOoOoOoO).equals(pointFM551oOoOoOoO) && c0941oOooOoOooO.m552oOooOoOooO().equals(pointFM551oOoOoOoO) && !(!c0955O0oOOO0oOO.m638oOOoooOOoo() && (size == 0 || size == listM640oOooOoOooO.size() - 1))) ? i + 2 : i + 1;
            size--;
        }
        C0955O0oOOO0oOO c0955O0oOOO0oOO2 = this.f222oOOoooOOoo;
        if (c0955O0oOOO0oOO2 == null || c0955O0oOOO0oOO2.m640oOooOoOooO().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new C0941oOooOoOooO());
            }
            this.f222oOOoooOOoo = new C0955O0oOOO0oOO(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f222oOOoooOOoo.m636O000oO000o(zM638oOOoooOOoo);
        return this.f222oOOoooOOoo;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00a1  */
    @Override // p020O0OooO0Ooo.InterfaceC0870O0oooO0ooo
    /* renamed from: oOOooşoOOooವş */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p033O0oOoO0oOo.C0955O0oOOO0oOO mo160oOOoooOOoo(p033O0oOoO0oOo.C0955O0oOOO0oOO r19) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p020O0OooO0Ooo.C0869O0oo0O0oo0.mo160oOOoooOOoo(O0oOoųO0oOoৈų.O0oOOŲO0oOOࢲŲ):O0oOoųO0oOoৈų.O0oOOŲO0oOOࢲŲ");
    }

    @Override // p020O0OooO0Ooo.InterfaceC0870O0oooO0ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo161oOooooOooo(AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo interfaceC0888oOooooOooo) {
        this.f223oOoOoOoO.m267oOooOoOooO(interfaceC0888oOooooOooo);
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo138O0OOoO0OOo(List list, List list2) {
    }
}
