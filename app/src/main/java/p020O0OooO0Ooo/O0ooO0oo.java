package p020O0OooO0Ooo;

import android.graphics.Path;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import java.util.List;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0882O0o0oO0o0o;
import p031O0oO0O0oO0.O000oO000o;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.AbstractC1100O0OooO0Ooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.O0ooŵO0ooॷŵ */
/* loaded from: classes3.dex */
public class O0ooO0oo implements InterfaceC0865O0o0oO0o0o, AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo, O0o00O0o00 {

    /* renamed from: O000oŠO000o͗Š */
    public final C0882O0o0oO0o0o f226O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public boolean f227O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final C2442Ooo0OOoo0O f229oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean f230oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final String f232oOooooOooo;

    /* renamed from: oOooOęoOooOၑę */
    public final Path f231oOooOoOooO = new Path();

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final C0873oOooooOooo f228O0O0oO0O0o = new C0873oOooooOooo();

    public O0ooO0oo(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, p033O0oOoO0oOo.O0ooO0oo o0ooO0oo) {
        this.f232oOooooOooo = o0ooO0oo.m666oOooooOooo();
        this.f230oOoOoOoO = o0ooO0oo.m664oOOoooOOoo();
        this.f229oOOoooOOoo = c2442Ooo0OOoo0O;
        C0882O0o0oO0o0o c0882O0o0oO0o0oMo556oOooOoOooO = o0ooO0oo.m665oOoOoOoO().mo556oOooOoOooO();
        this.f226O000oO000o = c0882O0o0oO0o0oMo556oOooOoOooO;
        abstractC0969oOooooOooo.m758O0OooO0Ooo(c0882O0o0oO0o0oMo556oOooOoOooO);
        c0882O0o0oO0o0oMo556oOooOoOooO.m267oOooOoOooO(this);
    }

    /* renamed from: O00ooťO00ooӂť */
    private void m162O00ooO00oo() {
        this.f227O00ooO00oo = false;
        this.f229oOOoooOOoo.invalidateSelf();
    }

    @Override // p024O0o00O0o00.AbstractC0887oOooOoOooO.InterfaceC0888oOooooOooo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo137O0O0oO0O0o() {
        m162O00ooO00oo();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0026  */
    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    /* renamed from: O0OOoŨO0OOoચŨ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo138O0OOoO0OOo(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            int r1 = r6.size()
            if (r0 >= r1) goto L3c
            java.lang.Object r1 = r6.get(r0)
            O0OooūO0Oooېū.oOoOŞoOoO๓Ş r1 = (p020O0OooO0Ooo.InterfaceC0871oOoOoOoO) r1
            boolean r2 = r1 instanceof p020O0OooO0Ooo.OOo0OOo0
            if (r2 == 0) goto L26
            r2 = r1
            O0OooūO0Oooېū.OOo0ŻOOo0૭Ż r2 = (p020O0OooO0Ooo.OOo0OOo0) r2
            O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę r3 = r2.m165O0o00O0o00()
            O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę r4 = p033O0oOoO0oOo.OOOoOOOo.oOooOoOooO.SIMULTANEOUSLY
            if (r3 != r4) goto L26
            O0OooūO0Oooېū.oOoooĚoOoooюĚ r1 = r5.f228O0O0oO0O0o
            r1.m179oOooOoOooO(r2)
            r2.m168oOooOoOooO(r5)
            goto L39
        L26:
            boolean r2 = r1 instanceof p020O0OooO0Ooo.InterfaceC0870O0oooO0ooo
            if (r2 == 0) goto L39
            if (r7 != 0) goto L31
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L31:
            O0OooūO0Oooېū.O0oooŷO0oooـŷ r1 = (p020O0OooO0Ooo.InterfaceC0870O0oooO0ooo) r1
            r1.mo161oOooooOooo(r5)
            r7.add(r1)
        L39:
            int r0 = r0 + 1
            goto L2
        L3c:
            O0o00ŬO0o00̹Ŭ.O0o0oůO0o0oͻů r6 = r5.f226O000oO000o
            r6.m225O0oooO0ooo(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p020O0OooO0Ooo.O0ooO0oo.mo138O0OOoO0OOo(java.util.List, java.util.List):void");
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    public String getName() {
        return this.f232oOooooOooo;
    }

    @Override // p020O0OooO0Ooo.InterfaceC0865O0o0oO0o0o
    public Path getPath() {
        if (this.f227O00ooO00oo && !this.f226O000oO000o.m263O0o00O0o00()) {
            return this.f231oOooOoOooO;
        }
        this.f231oOooOoOooO.reset();
        if (this.f230oOoOoOoO) {
            this.f227O00ooO00oo = true;
            return this.f231oOooOoOooO;
        }
        Path path = (Path) this.f226O000oO000o.mo227O0OOoO0OOo();
        if (path == null) {
            return this.f231oOooOoOooO;
        }
        this.f231oOooOoOooO.set(path);
        this.f231oOooOoOooO.setFillType(Path.FillType.EVEN_ODD);
        this.f228O0O0oO0O0o.m180oOooooOooo(this.f231oOooOoOooO);
        this.f227O00ooO00oo = true;
        return this.f231oOooOoOooO;
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        if (obj == o0000o0000.f7160OoooOOoooO) {
            this.f226O000oO000o.m265O0oOOO0oOO(oooooooo);
        }
    }

    @Override // p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public void mo140oOooOoOooO(O000oO000o o000oO000o, int i, List list, O000oO000o o000oO000o2) {
        AbstractC1100O0OooO0Ooo.m1664O0o00O0o00(o000oO000o, i, list, o000oO000o2, this);
    }
}
