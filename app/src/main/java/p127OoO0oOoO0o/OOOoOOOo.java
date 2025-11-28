package p127OoO0oOoO0o;

import androidx.core.util.Pools;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p181o00Ooo00Oo.oOoOoOoO;
import p181o00Ooo00Oo.oOooOoOooO;

/* renamed from: OoO0oƋOoO0oǯƋ.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes3.dex */
public final class OOOoOOOo implements OOo0OOo0, oOooOoOooO.O00ooO00oo {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Pools.Pool f3627O0OOoO0OOo = p181o00Ooo00Oo.oOooOoOooO.m16150oOOoooOOoo(20, new oOooOoOooO());

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public OOo0OOo0 f3628O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f3629O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f3630O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final oOoOoOoO f3631oOOoooOOoo = oOoOoOoO.m16145oOooOoOooO();

    /* renamed from: OoO0oƋOoO0oǯƋ.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements oOooOoOooO.oOOoooOOoo {
        @Override // p181o00Ooo00Oo.oOooOoOooO.oOOoooOOoo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public OOOoOOOo mo2997oOooOoOooO() {
            return new OOOoOOOo();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    private void m3034oOOoooOOoo() {
        this.f3628O000oO000o = null;
        f3627O0OOoO0OOo.release(this);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static OOOoOOOo m3035oOoOoOoO(OOo0OOo0 oOo0OOo0) {
        OOOoOOOo oOOoOOOo = (OOOoOOOo) AbstractC6160O0OooO0Ooo.m16100O000oO000o((OOOoOOOo) f3627O0OOoO0OOo.acquire());
        oOOoOOOo.m3037oOooooOooo(oOo0OOo0);
        return oOOoOOOo;
    }

    @Override // p181o00Ooo00Oo.oOooOoOooO.O00ooO00oo
    /* renamed from: O000oŠO000o͗Š */
    public oOoOoOoO mo2932O000oO000o() {
        return this.f3631oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized void m3036O00ooO00oo() {
        this.f3631oOOoooOOoo.mo16146oOoOoOoO();
        if (!this.f3629O00ooO00oo) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f3629O00ooO00oo = false;
        if (this.f3630O0O0oO0O0o) {
            recycle();
        }
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public Object get() {
        return this.f3628O000oO000o.get();
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public int getSize() {
        return this.f3628O000oO000o.getSize();
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    /* renamed from: oOooOęoOooOၑę */
    public Class mo3026oOooOoOooO() {
        return this.f3628O000oO000o.mo3026oOooOoOooO();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m3037oOooooOooo(OOo0OOo0 oOo0OOo0) {
        this.f3630O0O0oO0O0o = false;
        this.f3629O00ooO00oo = true;
        this.f3628O000oO000o = oOo0OOo0;
    }

    @Override // p127OoO0oOoO0o.OOo0OOo0
    public synchronized void recycle() {
        this.f3631oOOoooOOoo.mo16146oOoOoOoO();
        this.f3630O0O0oO0O0o = true;
        if (!this.f3629O00ooO00oo) {
            this.f3628O000oO000o.recycle();
            m3034oOOoooOOoo();
        }
    }
}
