package p033O0oOoO0oOo;

import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.EnumC2444Ooo0oOoo0o;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p020O0OooO0Ooo.C0864O0o0OO0o0O;
import p020O0OooO0Ooo.InterfaceC0871oOoOoOoO;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0oOoųO0oOoৈų.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0951O0OooO0Ooo implements InterfaceC0960oOoOoOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean f746oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final String f747oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f748oOooooOooo;

    /* renamed from: O0oOoųO0oOoৈų.O0OooūO0Oooېū$oOooOęoOooOၑę, reason: invalid class name */
    public enum oOooOoOooO {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static oOooOoOooO m610oOooooOooo(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public C0951O0OooO0Ooo(String str, oOooOoOooO oooooooooo, boolean z) {
        this.f747oOooOoOooO = str;
        this.f748oOooooOooo = oooooooooo;
        this.f746oOoOoOoO = z;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m606oOOoooOOoo() {
        return this.f746oOoOoOoO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String m607oOoOoOoO() {
        return this.f747oOooOoOooO;
    }

    @Override // p033O0oOoO0oOo.InterfaceC0960oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public InterfaceC0871oOoOoOoO mo571oOooOoOooO(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, C2427O0OooO0Ooo c2427O0OooO0Ooo, AbstractC0969oOooooOooo abstractC0969oOooooOooo) {
        if (c2442Ooo0OOoo0O.m6061o0OOoo0OOo(EnumC2444Ooo0oOoo0o.MergePathsApi19)) {
            return new C0864O0o0OO0o0O(this);
        }
        O000oO000o.m1626oOoOoOoO("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOooOoOooO m608oOooooOooo() {
        return this.f748oOooooOooo;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f748oOooooOooo + AbstractJsonLexerKt.END_OBJ;
    }
}
