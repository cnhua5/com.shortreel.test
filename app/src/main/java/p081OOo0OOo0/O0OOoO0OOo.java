package p081OOo0OOo0;

import android.view.Choreographer;
import com.airbnb.lottie.C2427O0OooO0Ooo;
import com.airbnb.lottie.O000oO000o;

/* renamed from: OOo0ŻOOo0૭Ż.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo extends AbstractC1106oOooOoOooO implements Choreographer.FrameCallback {

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public C2427O0OooO0Ooo f2172O0oOOO0oOO;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public float f2164O0O0oO0O0o = 1.0f;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f2165O0OOoO0OOo = false;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public long f2166O0Oo0O0Oo0 = 0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public float f2167O0OooO0Ooo = 0.0f;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float f2168O0o00O0o00 = 0.0f;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public int f2169O0o0OO0o0O = 0;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public float f2170O0o0oO0o0o = -2.1474836E9f;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public float f2171O0oO0O0oO0 = 2.1474836E9f;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean f2173O0oOoO0oOo = false;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean f2174O0oo0O0oo0 = false;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m1631O0OOoO0OOo(float f) {
        if (this.f2174O0oo0O0oo0 && this.f2167O0OooO0Ooo == f) {
            return;
        }
        m1716O0O0oO0O0o();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m1632O0Oo0O0Oo0() {
        this.f2172O0oOOO0oOO = null;
        this.f2170O0o0oO0o0o = -2.1474836E9f;
        this.f2171O0oO0O0oO0 = 2.1474836E9f;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m1633O0OooO0Ooo() {
        m1644OOo0OOo0();
        m1719oOooooOooo(m1640O0oo0O0oo0());
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float m1634O0o00O0o00() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f2172O0oOOO0oOO;
        if (c2427O0OooO0Ooo == null) {
            return 0.0f;
        }
        return (this.f2168O0o00O0o00 - c2427O0OooO0Ooo.m5956O0oOoO0oOo()) / (this.f2172O0oOOO0oOO.m5946O00ooO00oo() - this.f2172O0oOOO0oOO.m5956O0oOoO0oOo());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public float m1635O0o0OO0o0O() {
        return this.f2168O0o00O0o00;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final float m1636O0o0oO0o0o() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f2172O0oOOO0oOO;
        if (c2427O0OooO0Ooo == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c2427O0OooO0Ooo.m5949O0Oo0O0Oo0()) / Math.abs(this.f2164O0O0oO0O0o);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public float m1637O0oO0O0oO0() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f2172O0oOOO0oOO;
        if (c2427O0OooO0Ooo == null) {
            return 0.0f;
        }
        float f = this.f2171O0oO0O0oO0;
        return f == 2.1474836E9f ? c2427O0OooO0Ooo.m5946O00ooO00oo() : f;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public float m1638O0oOOO0oOO() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f2172O0oOOO0oOO;
        if (c2427O0OooO0Ooo == null) {
            return 0.0f;
        }
        float f = this.f2170O0o0oO0o0o;
        return f == -2.1474836E9f ? c2427O0OooO0Ooo.m5956O0oOoO0oOo() : f;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public float m1639O0oOoO0oOo() {
        return this.f2164O0O0oO0O0o;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m1640O0oo0O0oo0() {
        return m1639O0oOoO0oOo() < 0.0f;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m1641O0oooO0ooo() {
        this.f2173O0oOoO0oOo = true;
        m1715O00ooO00oo(m1640O0oo0O0oo0());
        m1649Oo0o0Oo0o0((int) (m1640O0oo0O0oo0() ? m1637O0oO0O0oO0() : m1638O0oOOO0oOO()));
        this.f2166O0Oo0O0Oo0 = 0L;
        this.f2169O0o0OO0o0O = 0;
        m1643OOOoOOOo();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m1642O0ooO0oo() {
        m1644OOo0OOo0();
        m1718oOoOoOoO();
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m1643OOOoOOOo() {
        if (isRunning()) {
            m1645OOoOOOoO(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m1644OOo0OOo0() {
        m1645OOoOOOoO(true);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public void m1645OOoOOOoO(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.f2173O0oOoO0oOo = false;
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m1646Oo00oOo00o() {
        this.f2173O0oOoO0oOo = true;
        m1643OOOoOOOo();
        this.f2166O0Oo0O0Oo0 = 0L;
        if (m1640O0oo0O0oo0() && m1635O0o0OO0o0O() == m1638O0oOOO0oOO()) {
            m1649Oo0o0Oo0o0(m1637O0oO0O0oO0());
        } else if (!m1640O0oo0O0oo0() && m1635O0o0OO0o0O() == m1637O0oO0O0oO0()) {
            m1649Oo0o0Oo0o0(m1638O0oOOO0oOO());
        }
        m1714O000oO000o();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m1647Oo0OOOo0OO() {
        m1651OoO0OOoO0O(-m1639O0oOoO0oOo());
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public void m1648Oo0OoOo0Oo(C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        boolean z = this.f2172O0oOOO0oOO == null;
        this.f2172O0oOOO0oOO = c2427O0OooO0Ooo;
        if (z) {
            m1653OoO0OoO0(Math.max(this.f2170O0o0oO0o0o, c2427O0OooO0Ooo.m5956O0oOoO0oOo()), Math.min(this.f2171O0oO0O0oO0, c2427O0OooO0Ooo.m5946O00ooO00oo()));
        } else {
            m1653OoO0OoO0((int) c2427O0OooO0Ooo.m5956O0oOoO0oOo(), (int) c2427O0OooO0Ooo.m5946O00ooO00oo());
        }
        float f = this.f2168O0o00O0o00;
        this.f2168O0o00O0o00 = 0.0f;
        this.f2167O0OooO0Ooo = 0.0f;
        m1649Oo0o0Oo0o0((int) f);
        m1716O0O0oO0O0o();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public void m1649Oo0o0Oo0o0(float f) {
        if (this.f2167O0OooO0Ooo == f) {
            return;
        }
        float fM1668oOooooOooo = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(f, m1638O0oOOO0oOO(), m1637O0oO0O0oO0());
        this.f2167O0OooO0Ooo = fM1668oOooooOooo;
        if (this.f2174O0oo0O0oo0) {
            fM1668oOooooOooo = (float) Math.floor(fM1668oOooooOooo);
        }
        this.f2168O0o00O0o00 = fM1668oOooooOooo;
        this.f2166O0Oo0O0Oo0 = 0L;
        m1716O0O0oO0O0o();
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public void m1650Oo0oOOo0oO(float f) {
        m1653OoO0OoO0(this.f2170O0o0oO0o0o, f);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public void m1651OoO0OOoO0O(float f) {
        this.f2164O0O0oO0O0o = f;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public void m1652OoO0oOoO0o(int i) {
        m1653OoO0OoO0(i, (int) this.f2171O0oO0O0oO0);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public void m1653OoO0OoO0(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f2172O0oOOO0oOO;
        float fM5956O0oOoO0oOo = c2427O0OooO0Ooo == null ? -3.4028235E38f : c2427O0OooO0Ooo.m5956O0oOoO0oOo();
        C2427O0OooO0Ooo c2427O0OooO0Ooo2 = this.f2172O0oOOO0oOO;
        float fM5946O00ooO00oo = c2427O0OooO0Ooo2 == null ? Float.MAX_VALUE : c2427O0OooO0Ooo2.m5946O00ooO00oo();
        float fM1668oOooooOooo = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(f, fM5956O0oOoO0oOo, fM5946O00ooO00oo);
        float fM1668oOooooOooo2 = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(f2, fM5956O0oOoO0oOo, fM5946O00ooO00oo);
        if (fM1668oOooooOooo == this.f2170O0o0oO0o0o && fM1668oOooooOooo2 == this.f2171O0oO0O0oO0) {
            return;
        }
        this.f2170O0o0oO0o0o = fM1668oOooooOooo;
        this.f2171O0oO0O0oO0 = fM1668oOooooOooo2;
        m1649Oo0o0Oo0o0((int) AbstractC1100O0OooO0Ooo.m1668oOooooOooo(this.f2168O0o00O0o00, fM1668oOooooOooo, fM1668oOooooOooo2));
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public void m1654OoOO0OoOO0(boolean z) {
        this.f2174O0oo0O0oo0 = z;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m1655OoOoOoOo() {
        if (this.f2172O0oOOO0oOO == null) {
            return;
        }
        float f = this.f2168O0o00O0o00;
        if (f < this.f2170O0o0oO0o0o || f > this.f2171O0oO0O0oO0) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f2170O0o0oO0o0o), Float.valueOf(this.f2171O0oO0O0oO0), Float.valueOf(this.f2168O0o00O0o00)));
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo1656oOooOoOooO();
        m1644OOo0OOo0();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        m1643OOOoOOOo();
        if (this.f2172O0oOOO0oOO == null || !isRunning()) {
            return;
        }
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5944oOooooOooo("LottieValueAnimator#doFrame");
        }
        float fM1636O0o0oO0o0o = (this.f2166O0Oo0O0Oo0 != 0 ? j - r2 : 0L) / m1636O0o0oO0o0o();
        float f = this.f2167O0OooO0Ooo;
        if (m1640O0oo0O0oo0()) {
            fM1636O0o0oO0o0o = -fM1636O0o0oO0o0o;
        }
        float f2 = f + fM1636O0o0oO0o0o;
        boolean zM1665oOOoooOOoo = AbstractC1100O0OooO0Ooo.m1665oOOoooOOoo(f2, m1638O0oOOO0oOO(), m1637O0oO0O0oO0());
        float f3 = this.f2167O0OooO0Ooo;
        float fM1668oOooooOooo = AbstractC1100O0OooO0Ooo.m1668oOooooOooo(f2, m1638O0oOOO0oOO(), m1637O0oO0O0oO0());
        this.f2167O0OooO0Ooo = fM1668oOooooOooo;
        if (this.f2174O0oo0O0oo0) {
            fM1668oOooooOooo = (float) Math.floor(fM1668oOooooOooo);
        }
        this.f2168O0o00O0o00 = fM1668oOooooOooo;
        this.f2166O0Oo0O0Oo0 = j;
        if (zM1665oOOoooOOoo) {
            m1631O0OOoO0OOo(f3);
        } else if (getRepeatCount() == -1 || this.f2169O0o0OO0o0O < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f2165O0OOoO0OOo = !this.f2165O0OOoO0OOo;
                m1647Oo0OOOo0OO();
            } else {
                float fM1637O0oO0O0oO0 = m1640O0oo0O0oo0() ? m1637O0oO0O0oO0() : m1638O0oOOO0oOO();
                this.f2167O0OooO0Ooo = fM1637O0oO0O0oO0;
                this.f2168O0o00O0o00 = fM1637O0oO0O0oO0;
            }
            this.f2166O0Oo0O0Oo0 = j;
            m1631O0OOoO0OOo(f3);
            m1717oOOoooOOoo();
            this.f2169O0o0OO0o0O++;
        } else {
            float fM1638O0oOOO0oOO = this.f2164O0O0oO0O0o < 0.0f ? m1638O0oOOO0oOO() : m1637O0oO0O0oO0();
            this.f2167O0OooO0Ooo = fM1638O0oOOO0oOO;
            this.f2168O0o00O0o00 = fM1638O0oOOO0oOO;
            m1644OOo0OOo0();
            m1631O0OOoO0OOo(f3);
            m1719oOooooOooo(m1640O0oo0O0oo0());
        }
        m1655OoOoOoOo();
        if (O000oO000o.m5938O0OOoO0OOo()) {
            O000oO000o.m5942oOoOoOoO("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM1638O0oOOO0oOO;
        float fM1637O0oO0O0oO0;
        float fM1638O0oOOO0oOO2;
        if (this.f2172O0oOOO0oOO == null) {
            return 0.0f;
        }
        if (m1640O0oo0O0oo0()) {
            fM1638O0oOOO0oOO = m1637O0oO0O0oO0() - this.f2168O0o00O0o00;
            fM1637O0oO0O0oO0 = m1637O0oO0O0oO0();
            fM1638O0oOOO0oOO2 = m1638O0oOOO0oOO();
        } else {
            fM1638O0oOOO0oOO = this.f2168O0o00O0o00 - m1638O0oOOO0oOO();
            fM1637O0oO0O0oO0 = m1637O0oO0O0oO0();
            fM1638O0oOOO0oOO2 = m1638O0oOOO0oOO();
        }
        return fM1638O0oOOO0oOO / (fM1637O0oO0O0oO0 - fM1638O0oOOO0oOO2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m1634O0o00O0o00());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C2427O0OooO0Ooo c2427O0OooO0Ooo = this.f2172O0oOOO0oOO;
        if (c2427O0OooO0Ooo == null) {
            return 0L;
        }
        return (long) c2427O0OooO0Ooo.m5963oOOoooOOoo();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f2173O0oOoO0oOo;
    }

    @Override // p081OOo0OOo0.AbstractC1106oOooOoOooO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo1656oOooOoOooO() {
        super.mo1656oOooOoOooO();
        m1719oOooooOooo(m1640O0oo0O0oo0());
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.f2165O0OOoO0OOo) {
            return;
        }
        this.f2165O0OOoO0OOo = false;
        m1647Oo0OOOo0OO();
    }
}
