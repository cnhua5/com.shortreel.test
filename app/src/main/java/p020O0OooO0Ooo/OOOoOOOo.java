package p020O0OooO0Ooo;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p024O0o00O0o00.C0889oOooooOooo;
import p033O0oOoO0oOo.C0958O0oooO0ooo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.C1107oOooooOooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes3.dex */
public class OOOoOOOo extends AbstractC0872oOooOoOooO {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final AbstractC0969oOooooOooo f233O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean f234O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final String f235O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f236OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public AbstractC0887oOooOoOooO f237OOo0OOo0;

    public OOOoOOOo(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, C0958O0oooO0ooo c0958O0oooO0ooo) {
        super(c2442Ooo0OOoo0O, abstractC0969oOooooOooo, c0958O0oooO0ooo.m659oOooooOooo().m661oOooooOooo(), c0958O0oooO0ooo.m650O000oO000o().m663oOooooOooo(), c0958O0oooO0ooo.m652O0O0oO0O0o(), c0958O0oooO0ooo.m654O0Oo0O0Oo0(), c0958O0oooO0ooo.m655O0OooO0Ooo(), c0958O0oooO0ooo.m651O00ooO00oo(), c0958O0oooO0ooo.m657oOOoooOOoo());
        this.f233O0oo0O0oo0 = abstractC0969oOooooOooo;
        this.f235O0ooO0oo = c0958O0oooO0ooo.m653O0OOoO0OOo();
        this.f234O0oooO0ooo = c0958O0oooO0ooo.m656O0o00O0o00();
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO = c0958O0oooO0ooo.m658oOoOoOoO().mo556oOooOoOooO();
        this.f236OOOoOOOo = abstractC0887oOooOoOooOMo556oOooOoOooO;
        abstractC0887oOooOoOooOMo556oOooOoOooO.m267oOooOoOooO(this);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO);
    }

    @Override // p020O0OooO0Ooo.AbstractC0872oOooOoOooO, p020O0OooO0Ooo.O000oO000o
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo135O0Oo0O0Oo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        if (this.f234O0oooO0ooo) {
            return;
        }
        this.f261O0Oo0O0Oo0.setColor(((C0889oOooooOooo) this.f236OOOoOOOo).m276O0ooO0oo());
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f237OOo0OOo0;
        if (abstractC0887oOooOoOooO != null) {
            this.f261O0Oo0O0Oo0.setColorFilter((ColorFilter) abstractC0887oOooOoOooO.mo227O0OOoO0OOo());
        }
        super.mo135O0Oo0O0Oo0(canvas, matrix, i, c1107oOooooOooo);
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    public String getName() {
        return this.f235O0ooO0oo;
    }

    @Override // p020O0OooO0Ooo.AbstractC0872oOooOoOooO, p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        super.mo139oOoOoOoO(obj, oooooooo);
        if (obj == o0000o0000.f7166oOooooOooo) {
            this.f236OOOoOOOo.m265O0oOOO0oOO(oooooooo);
            return;
        }
        if (obj == o0000o0000.f7157Ooo0oOoo0o) {
            AbstractC0887oOooOoOooO abstractC0887oOooOoOooO = this.f237OOo0OOo0;
            if (abstractC0887oOooOoOooO != null) {
                this.f233O0oo0O0oo0.m778OoOooOoOoo(abstractC0887oOooOoOooO);
            }
            if (oooooooo == null) {
                this.f237OOo0OOo0 = null;
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo0 = new C0886O0oo0O0oo0(oooooooo);
            this.f237OOo0OOo0 = c0886O0oo0O0oo0;
            c0886O0oo0O0oo0.m267oOooOoOooO(this);
            this.f233O0oo0O0oo0.m758O0OooO0Ooo(this.f236OOOoOOOo);
        }
    }
}
