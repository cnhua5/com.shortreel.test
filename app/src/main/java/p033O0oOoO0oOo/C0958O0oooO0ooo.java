package p033O0oOoO0oOo;

import android.graphics.Paint;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import java.util.List;
import p020O0OooO0Ooo.InterfaceC0871oOoOoOoO;
import p020O0OooO0Ooo.OOOoOOOo;
import p032O0oOOO0oOO.C0949oOooOoOooO;
import p032O0oOOO0oOO.C0950oOooooOooo;
import p032O0oOOO0oOO.oOOoooOOoo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;

/* renamed from: O0oOoųO0oOoৈų.O0oooŷO0oooـŷ */
/* loaded from: classes3.dex */
public class C0958O0oooO0ooo implements InterfaceC0960oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š */
    public final oOOoooOOoo f793O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final C0950oOooooOooo f794O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final oOooOoOooO f795O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final EnumC0959oOooooOooo f796O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final float f797O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final boolean f798O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public final C0949oOooOoOooO f799oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final List f800oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final String f801oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final C0950oOooooOooo f802oOooooOooo;

    /* renamed from: O0oOoųO0oOoৈų.O0oooŷO0oooـŷ$oOooOęoOooOၑę */
    public enum oOooOoOooO {
        BUTT,
        ROUND,
        UNKNOWN;

        /* renamed from: oOoooĚoOoooюĚ */
        public Paint.Cap m661oOooooOooo() {
            int iOrdinal = ordinal();
            return iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    /* renamed from: O0oOoųO0oOoৈų.O0oooŷO0oooـŷ$oOoooĚoOoooюĚ */
    public enum EnumC0959oOooooOooo {
        MITER,
        ROUND,
        BEVEL;

        /* renamed from: oOoooĚoOoooюĚ */
        public Paint.Join m663oOooooOooo() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public C0958O0oooO0ooo(String str, C0950oOooooOooo c0950oOooooOooo, List list, C0949oOooOoOooO c0949oOooOoOooO, oOOoooOOoo oooooooooo, C0950oOooooOooo c0950oOooooOooo2, oOooOoOooO oooooooooo2, EnumC0959oOooooOooo enumC0959oOooooOooo, float f, boolean z) {
        this.f801oOooOoOooO = str;
        this.f802oOooooOooo = c0950oOooooOooo;
        this.f800oOoOoOoO = list;
        this.f799oOOoooOOoo = c0949oOooOoOooO;
        this.f793O000oO000o = oooooooooo;
        this.f794O00ooO00oo = c0950oOooooOooo2;
        this.f795O0O0oO0O0o = oooooooooo2;
        this.f796O0OOoO0OOo = enumC0959oOooooOooo;
        this.f797O0Oo0O0Oo0 = f;
        this.f798O0OooO0Ooo = z;
    }

    /* renamed from: O000oŠO000o͗Š */
    public EnumC0959oOooooOooo m650O000oO000o() {
        return this.f796O0OOoO0OOo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public List m651O00ooO00oo() {
        return this.f800oOoOoOoO;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public float m652O0O0oO0O0o() {
        return this.f797O0Oo0O0Oo0;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public String m653O0OOoO0OOo() {
        return this.f801oOooOoOooO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public oOOoooOOoo m654O0Oo0O0Oo0() {
        return this.f793O000oO000o;
    }

    /* renamed from: O0OooūO0Oooېū */
    public C0950oOooooOooo m655O0OooO0Ooo() {
        return this.f794O00ooO00oo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public boolean m656O0o00O0o00() {
        return this.f798O0OooO0Ooo;
    }

    /* renamed from: oOOooşoOOooವş */
    public C0950oOooooOooo m657oOOoooOOoo() {
        return this.f802oOooooOooo;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public C0949oOooOoOooO m658oOoOoOoO() {
        return this.f799oOOoooOOoo;
    }

    @Override // p033O0oOoO0oOo.InterfaceC0960oOoOoOoO
    /* renamed from: oOooOęoOooOၑę */
    public InterfaceC0871oOoOoOoO mo571oOooOoOooO(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, C2427O0OooO0Ooo c2427O0OooO0Ooo, AbstractC0969oOooooOooo abstractC0969oOooooOooo) {
        return new OOOoOOOo(c2442Ooo0OOoo0O, abstractC0969oOooooOooo, this);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public oOooOoOooO m659oOooooOooo() {
        return this.f795O0O0oO0O0o;
    }
}
