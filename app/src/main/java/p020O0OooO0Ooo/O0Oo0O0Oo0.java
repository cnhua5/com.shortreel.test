package p020O0OooO0Ooo;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C2442Ooo0OOoo0O;
import com.airbnb.lottie.o0000o0000;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import p024O0o00O0o00.AbstractC0887oOooOoOooO;
import p024O0o00O0o00.C0886O0oo0O0oo0;
import p033O0oOoO0oOo.O00ooO00oo;
import p033O0oOoO0oOo.O0O0oO0O0o;
import p033O0oOoO0oOo.oOOoooOOoo;
import p038O0oo0O0oo0.AbstractC0969oOooooOooo;
import p081OOo0OOo0.C1107oOooooOooo;
import p085OOoOOOoO.oOoOoOoO;

/* renamed from: O0OooūO0Oooېū.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0Oo0O0Oo0 extends AbstractC0872oOooOoOooO {

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final String f164O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final LongSparseArray f165O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final boolean f166O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final LongSparseArray f167OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final RectF f168OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final O0O0oO0O0o f169OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final int f170Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f171Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f172Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final AbstractC0887oOooOoOooO f173Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public C0886O0oo0O0oo0 f174Oo0oOOo0oO;

    public O0Oo0O0Oo0(C2442Ooo0OOoo0O c2442Ooo0OOoo0O, AbstractC0969oOooooOooo abstractC0969oOooooOooo, O00ooO00oo o00ooO00oo) {
        super(c2442Ooo0OOoo0O, abstractC0969oOooooOooo, o00ooO00oo.m597oOooooOooo().m661oOooooOooo(), o00ooO00oo.m587O0O0oO0O0o().m663oOooooOooo(), o00ooO00oo.m589O0Oo0O0Oo0(), o00ooO00oo.m591O0o00O0o00(), o00ooO00oo.m593O0o0oO0o0o(), o00ooO00oo.m588O0OOoO0OOo(), o00ooO00oo.m596oOoOoOoO());
        this.f165O0oooO0ooo = new LongSparseArray();
        this.f167OOOoOOOo = new LongSparseArray();
        this.f168OOo0OOo0 = new RectF();
        this.f164O0oo0O0oo0 = o00ooO00oo.m590O0OooO0Ooo();
        this.f169OOoOOOoO = o00ooO00oo.m586O00ooO00oo();
        this.f166O0ooO0oo = o00ooO00oo.m594O0oO0O0oO0();
        this.f170Oo00oOo00o = (int) (c2442Ooo0OOoo0O.m6039Ooo00Ooo00().m5963oOOoooOOoo() / 32.0f);
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO = o00ooO00oo.m585O000oO000o().mo556oOooOoOooO();
        this.f171Oo0OOOo0OO = abstractC0887oOooOoOooOMo556oOooOoOooO;
        abstractC0887oOooOoOooOMo556oOooOoOooO.m267oOooOoOooO(this);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO);
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO2 = o00ooO00oo.m592O0o0OO0o0O().mo556oOooOoOooO();
        this.f172Oo0OoOo0Oo = abstractC0887oOooOoOooOMo556oOooOoOooO2;
        abstractC0887oOooOoOooOMo556oOooOoOooO2.m267oOooOoOooO(this);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO2);
        AbstractC0887oOooOoOooO abstractC0887oOooOoOooOMo556oOooOoOooO3 = o00ooO00oo.m595oOOoooOOoo().mo556oOooOoOooO();
        this.f173Oo0o0Oo0o0 = abstractC0887oOooOoOooOMo556oOooOoOooO3;
        abstractC0887oOooOoOooOMo556oOooOoOooO3.m267oOooOoOooO(this);
        abstractC0969oOooooOooo.m758O0OooO0Ooo(abstractC0887oOooOoOooOMo556oOooOoOooO3);
    }

    @Override // p020O0OooO0Ooo.AbstractC0872oOooOoOooO, p020O0OooO0Ooo.O000oO000o
    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public void mo135O0Oo0O0Oo0(Canvas canvas, Matrix matrix, int i, C1107oOooooOooo c1107oOooooOooo) {
        if (this.f166O0ooO0oo) {
            return;
        }
        mo134O000oO000o(this.f168OOo0OOo0, matrix, false);
        this.f261O0Oo0O0Oo0.setShader(this.f169OOoOOOoO == O0O0oO0O0o.LINEAR ? m147O0o0oO0o0o() : m148O0oO0O0oO0());
        super.mo135O0Oo0O0Oo0(canvas, matrix, i, c1107oOooooOooo);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final int[] m145O0o00O0o00(int[] iArr) {
        C0886O0oo0O0oo0 c0886O0oo0O0oo0 = this.f174Oo0oOOo0oO;
        if (c0886O0oo0O0oo0 != null) {
            Integer[] numArr = (Integer[]) c0886O0oo0O0oo0.mo227O0OOoO0OOo();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final int m146O0o0OO0o0O() {
        int iRound = Math.round(this.f172Oo0OoOo0Oo.m261O00ooO00oo() * this.f170Oo00oOo00o);
        int iRound2 = Math.round(this.f173Oo0o0Oo0o0.m261O00ooO00oo() * this.f170Oo00oOo00o);
        int iRound3 = Math.round(this.f171Oo0OOOo0OO.m261O00ooO00oo() * this.f170Oo00oOo00o);
        int i = iRound != 0 ? TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final LinearGradient m147O0o0oO0o0o() {
        long jM146O0o0OO0o0O = m146O0o0OO0o0O();
        LinearGradient linearGradient = (LinearGradient) this.f165O0oooO0ooo.get(jM146O0o0OO0o0O);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f172Oo0OoOo0Oo.mo227O0OOoO0OOo();
        PointF pointF2 = (PointF) this.f173Oo0o0Oo0o0.mo227O0OOoO0OOo();
        oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f171Oo0OOOo0OO.mo227O0OOoO0OOo();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, m145O0o00O0o00(oooooooooo.m679oOOoooOOoo()), oooooooooo.m676O000oO000o(), Shader.TileMode.CLAMP);
        this.f165O0oooO0ooo.put(jM146O0o0OO0o0O, linearGradient2);
        return linearGradient2;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final RadialGradient m148O0oO0O0oO0() {
        long jM146O0o0OO0o0O = m146O0o0OO0o0O();
        RadialGradient radialGradient = (RadialGradient) this.f167OOOoOOOo.get(jM146O0o0OO0o0O);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f172Oo0OoOo0Oo.mo227O0OOoO0OOo();
        PointF pointF2 = (PointF) this.f173Oo0o0Oo0o0.mo227O0OOoO0OOo();
        oOOoooOOoo oooooooooo = (oOOoooOOoo) this.f171Oo0OOOo0OO.mo227O0OOoO0OOo();
        int[] iArrM145O0o00O0o00 = m145O0o00O0o00(oooooooooo.m679oOOoooOOoo());
        float[] fArrM676O000oO000o = oooooooooo.m676O000oO000o();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - r7, pointF2.y - r8), iArrM145O0o00O0o00, fArrM676O000oO000o, Shader.TileMode.CLAMP);
        this.f167OOOoOOOo.put(jM146O0o0OO0o0O, radialGradient2);
        return radialGradient2;
    }

    @Override // p020O0OooO0Ooo.InterfaceC0871oOoOoOoO
    public String getName() {
        return this.f164O0oo0O0oo0;
    }

    @Override // p020O0OooO0Ooo.AbstractC0872oOooOoOooO, p031O0oO0O0oO0.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo139oOoOoOoO(Object obj, oOoOoOoO oooooooo) {
        super.mo139oOoOoOoO(obj, oooooooo);
        if (obj == o0000o0000.f7158OooOoOooOo) {
            C0886O0oo0O0oo0 c0886O0oo0O0oo0 = this.f174Oo0oOOo0oO;
            if (c0886O0oo0O0oo0 != null) {
                this.f258O00ooO00oo.m778OoOooOoOoo(c0886O0oo0O0oo0);
            }
            if (oooooooo == null) {
                this.f174Oo0oOOo0oO = null;
                return;
            }
            C0886O0oo0O0oo0 c0886O0oo0O0oo02 = new C0886O0oo0O0oo0(oooooooo);
            this.f174Oo0oOOo0oO = c0886O0oo0O0oo02;
            c0886O0oo0O0oo02.m267oOooOoOooO(this);
            this.f258O00ooO00oo.m758O0OooO0Ooo(this.f174Oo0oOOo0oO);
        }
    }
}
