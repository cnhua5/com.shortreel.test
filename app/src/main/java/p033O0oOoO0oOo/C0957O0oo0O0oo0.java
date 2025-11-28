package p033O0oOoO0oOo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p020O0OooO0Ooo.InterfaceC0871oOoOoOoO;
import p020O0OooO0Ooo.oOOoooOOoo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;

/* renamed from: O0oOoųO0oOoৈų.O0oo0ŴO0oo0ဉŴ */
/* loaded from: classes3.dex */
public class C0957O0oo0O0oo0 implements InterfaceC0960oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean f790oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f791oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final List f792oOooooOooo;

    public C0957O0oo0O0oo0(String str, List list, boolean z) {
        this.f791oOooOoOooO = str;
        this.f792oOooooOooo = list;
        this.f790oOoOoOoO = z;
    }

    /* renamed from: oOOooşoOOooವş */
    public boolean m647oOOoooOOoo() {
        return this.f790oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public String m648oOoOoOoO() {
        return this.f791oOooOoOooO;
    }

    @Override // p033O0oOoO0oOo.InterfaceC0960oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public InterfaceC0871oOoOoOoO mo571oOooOoOooO(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, C2427O0OooO0Ooo c2427O0OooO0Ooo, AbstractC0969oOooooOooo abstractC0969oOooooOooo) {
        return new oOOoooOOoo(c2442Ooo0OOoo0O, abstractC0969oOooooOooo, this, c2427O0OooO0Ooo);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public List m649oOooooOooo() {
        return this.f792oOooooOooo;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f791oOooOoOooO + "' Shapes: " + Arrays.toString(this.f792oOooooOooo.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }
}
