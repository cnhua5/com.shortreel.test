package p033O0oOoO0oOo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import p020O0OooO0Ooo.InterfaceC0871oOoOoOoO;
import p020O0OooO0Ooo.OOo0OOo0;
import p032O0oOOO0oOO.C0950oOooooOooo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;

/* renamed from: O0oOoųO0oOoৈų.OOOoźOOOoօź */
/* loaded from: classes3.dex */
public class OOOoOOOo implements InterfaceC0960oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š */
    public final C0950oOooooOooo f815O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f816O00ooO00oo;

    /* renamed from: oOOooşoOOooವş */
    public final C0950oOooooOooo f817oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final C0950oOooooOooo f818oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f819oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final oOooOoOooO f820oOooooOooo;

    /* renamed from: O0oOoųO0oOoৈų.OOOoźOOOoօź$oOooOęoOooOၑę */
    public enum oOooOoOooO {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* renamed from: oOoooĚoOoooюĚ */
        public static oOooOoOooO m674oOooooOooo(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public OOOoOOOo(String str, oOooOoOooO oooooooooo, C0950oOooooOooo c0950oOooooOooo, C0950oOooooOooo c0950oOooooOooo2, C0950oOooooOooo c0950oOooooOooo3, boolean z) {
        this.f819oOooOoOooO = str;
        this.f820oOooooOooo = oooooooooo;
        this.f818oOoOoOoO = c0950oOooooOooo;
        this.f817oOOoooOOoo = c0950oOooooOooo2;
        this.f815O000oO000o = c0950oOooooOooo3;
        this.f816O00ooO00oo = z;
    }

    /* renamed from: O000oŠO000o͗Š */
    public C0950oOooooOooo m667O000oO000o() {
        return this.f818oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť */
    public oOooOoOooO m668O00ooO00oo() {
        return this.f820oOooooOooo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean m669O0O0oO0O0o() {
        return this.f816O00ooO00oo;
    }

    /* renamed from: oOOooşoOOooವş */
    public C0950oOooooOooo m670oOOoooOOoo() {
        return this.f815O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public String m671oOoOoOoO() {
        return this.f819oOooOoOooO;
    }

    @Override // p033O0oOoO0oOo.InterfaceC0960oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public InterfaceC0871oOoOoOoO mo571oOooOoOooO(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, C2427O0OooO0Ooo c2427O0OooO0Ooo, AbstractC0969oOooooOooo abstractC0969oOooooOooo) {
        return new OOo0OOo0(abstractC0969oOooooOooo, this);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public C0950oOooooOooo m672oOooooOooo() {
        return this.f817oOOoooOOoo;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f818oOoOoOoO + ", end: " + this.f817oOOoooOOoo + ", offset: " + this.f815O000oO000o + "}";
    }
}
