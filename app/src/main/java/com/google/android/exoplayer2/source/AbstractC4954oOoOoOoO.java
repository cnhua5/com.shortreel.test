package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.source.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4954oOoOoOoO extends AbstractC4956oOooOoOooO {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final HashMap f11817O0OOoO0OOo = new HashMap();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Handler f11818O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public InterfaceC6373Oo0OoOo0Oo f11819O0OooO0Ooo;

    /* renamed from: com.google.android.exoplayer2.source.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO implements InterfaceC4937O0OooO0Ooo, InterfaceC4823oOooooOooo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public InterfaceC4937O0OooO0Ooo.oOooOoOooO f11820O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public InterfaceC4823oOooooOooo.oOooOoOooO f11821O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final Object f11823oOOoooOOoo;

        public oOooOoOooO(Object obj) {
            this.f11820O000oO000o = AbstractC4954oOoOoOoO.this.m10014O0oOOO0oOO(null);
            this.f11821O00ooO00oo = AbstractC4954oOoOoOoO.this.m10012O0o0oO0o0o(null);
            this.f11823oOOoooOOoo = obj;
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0OOoŨO0OOoચŨ */
        public void mo352O0OOoO0OOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO, IOException iOException, boolean z) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11820O000oO000o.m9839O0oOOO0oOO(c1201O0oO0O0oO0, m10010Oo00oOo00o(c1202O0oOOO0oOO), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo353O0Oo0O0Oo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11820O000oO000o.m9837O0o0oO0o0o(c1201O0oO0O0oO0, m10010Oo00oOo00o(c1202O0oOOO0oOO));
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0OooūO0Oooېū */
        public void mo354O0OooO0Ooo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11821O00ooO00oo.m8703O0OOoO0OOo();
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public void mo355O0o00O0o00(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11820O000oO000o.m9833O0Oo0O0Oo0(m10010Oo00oOo00o(c1202O0oOOO0oOO));
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public void mo356O0o0OO0o0O(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, int i2) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11821O00ooO00oo.m8706O0o00O0o00(i2);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0o0oůO0o0oͻů */
        public void mo357O0o0oO0o0o(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11821O00ooO00oo.m8705O0OooO0Ooo();
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0oO0űO0oO0ƙű */
        public void mo358O0oO0O0oO0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11820O000oO000o.m9835O0o00O0o00(c1201O0oO0O0oO0, m10010Oo00oOo00o(c1202O0oOOO0oOO));
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public void mo359O0oOOO0oOO(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11821O00ooO00oo.m8704O0Oo0O0Oo0();
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0ooŵO0ooॷŵ */
        public void mo362O0ooO0oo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, Exception exc) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11821O00ooO00oo.m8707O0o0OO0o0O(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: OOOoźOOOoօź */
        public void mo363OOOoOOOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11821O00ooO00oo.m8708O0o0oO0o0o();
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: OOo0ŻOOo0૭Ż */
        public void mo364OOo0OOo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, C1201O0oO0O0oO0 c1201O0oO0O0oO0, C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            if (m10009OOoOOOoO(i, c4936oOooooOooo)) {
                this.f11820O000oO000o.m9841O0oo0O0oo0(c1201O0oO0O0oO0, m10010Oo00oOo00o(c1202O0oOOO0oOO));
            }
        }

        /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
        public final boolean m10009OOoOOOoO(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOoooMo9779Oo0OOOo0OO;
            if (c4936oOooooOooo != null) {
                c4936oOooooOoooMo9779Oo0OOOo0OO = AbstractC4954oOoOoOoO.this.mo9779Oo0OOOo0OO(this.f11823oOOoooOOoo, c4936oOooooOooo);
                if (c4936oOooooOoooMo9779Oo0OOOo0OO == null) {
                    return false;
                }
            } else {
                c4936oOooooOoooMo9779Oo0OOOo0OO = null;
            }
            int iMo9978Oo0o0Oo0o0 = AbstractC4954oOoOoOoO.this.mo9978Oo0o0Oo0o0(this.f11823oOOoooOOoo, i);
            InterfaceC4937O0OooO0Ooo.oOooOoOooO oooooooooo = this.f11820O000oO000o;
            if (oooooooooo.f11612oOooOoOooO != iMo9978Oo0o0Oo0o0 || !AbstractC6462OooOoOooOo.m17674oOoOoOoO(oooooooooo.f11613oOooooOooo, c4936oOooooOoooMo9779Oo0OOOo0OO)) {
                this.f11820O000oO000o = AbstractC4954oOoOoOoO.this.m10013O0oO0O0oO0(iMo9978Oo0o0Oo0o0, c4936oOooooOoooMo9779Oo0OOOo0OO, 0L);
            }
            InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo2 = this.f11821O00ooO00oo;
            if (oooooooooo2.f10445oOooOoOooO == iMo9978Oo0o0Oo0o0 && AbstractC6462OooOoOooOo.m17674oOoOoOoO(oooooooooo2.f10446oOooooOooo, c4936oOooooOoooMo9779Oo0OOOo0OO)) {
                return true;
            }
            this.f11821O00ooO00oo = AbstractC4954oOoOoOoO.this.m10011O0o0OO0o0O(iMo9978Oo0o0Oo0o0, c4936oOooooOoooMo9779Oo0OOOo0OO);
            return true;
        }

        /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
        public final C1202O0oOOO0oOO m10010Oo00oOo00o(C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            long jMo9977Oo0OoOo0Oo = AbstractC4954oOoOoOoO.this.mo9977Oo0OoOo0Oo(this.f11823oOOoooOOoo, c1202O0oOOO0oOO.f3250O00ooO00oo);
            long jMo9977Oo0OoOo0Oo2 = AbstractC4954oOoOoOoO.this.mo9977Oo0OoOo0Oo(this.f11823oOOoooOOoo, c1202O0oOOO0oOO.f3251O0O0oO0O0o);
            return (jMo9977Oo0OoOo0Oo == c1202O0oOOO0oOO.f3250O00ooO00oo && jMo9977Oo0OoOo0Oo2 == c1202O0oOOO0oOO.f3251O0O0oO0O0o) ? c1202O0oOOO0oOO : new C1202O0oOOO0oOO(c1202O0oOOO0oOO.f3254oOooOoOooO, c1202O0oOOO0oOO.f3255oOooooOooo, c1202O0oOOO0oOO.f3253oOoOoOoO, c1202O0oOOO0oOO.f3252oOOoooOOoo, c1202O0oOOO0oOO.f3249O000oO000o, jMo9977Oo0OoOo0Oo, jMo9977Oo0OoOo0Oo2);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.oOoOŞoOoO๓Ş$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4955oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final oOooOoOooO f11824oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O0Oo0O0Oo0 f11825oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final O0Oo0O0Oo0.oOoOoOoO f11826oOooooOooo;

        public C4955oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0, O0Oo0O0Oo0.oOoOoOoO oooooooo, oOooOoOooO oooooooooo) {
            this.f11825oOooOoOooO = o0Oo0O0Oo0;
            this.f11826oOooooOooo = oooooooo;
            this.f11824oOoOoOoO = oooooooooo;
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void mo10006O0oOoO0oOo() {
        for (C4955oOooooOooo c4955oOooooOooo : this.f11817O0OOoO0OOo.values()) {
            c4955oOooooOooo.f11825oOooOoOooO.mo9814O0O0oO0O0o(c4955oOooooOooo.f11826oOooooOooo);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void mo10007O0oo0O0oo0() {
        for (C4955oOooooOooo c4955oOooooOooo : this.f11817O0OOoO0OOo.values()) {
            c4955oOooooOooo.f11825oOooOoOooO.mo9813O00ooO00oo(c4955oOooooOooo.f11826oOooooOooo);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: OOOoźOOOoօź */
    public void mo9778OOOoOOOo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        this.f11819O0OooO0Ooo = interfaceC6373Oo0OoOo0Oo;
        this.f11818O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17600OOo0OOo0();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo9773OOoOOOoO() {
        for (C4955oOooooOooo c4955oOooooOooo : this.f11817O0OOoO0OOo.values()) {
            c4955oOooooOooo.f11825oOooOoOooO.mo9819oOooOoOooO(c4955oOooooOooo.f11826oOooooOooo);
            c4955oOooooOooo.f11825oOooOoOooO.mo9820oOooooOooo(c4955oOooooOooo.f11824oOoOoOoO);
            c4955oOooooOooo.f11825oOooOoOooO.mo9817O0o00O0o00(c4955oOooooOooo.f11824oOoOoOoO);
        }
        this.f11817O0OOoO0OOo.clear();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public abstract O0Oo0O0Oo0.C4936oOooooOooo mo9779Oo0OOOo0OO(Object obj, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo);

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public long mo9977Oo0OoOo0Oo(Object obj, long j) {
        return j;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public int mo9978Oo0o0Oo0o0(Object obj, int i) {
        return i;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public abstract void mo9780Oo0oOOo0oO(Object obj, O0Oo0O0Oo0 o0Oo0O0Oo0, AbstractC4930oooooooooo abstractC4930oooooooooo);

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m10008OoO0OoO0(final Object obj, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!this.f11817O0OOoO0OOo.containsKey(obj));
        O0Oo0O0Oo0.oOoOoOoO oooooooo = new O0Oo0O0Oo0.oOoOoOoO() { // from class: Oo0oɈOo0oٰɈ.oOoooĚoOoooюĚ
            @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final void mo2678oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo02, AbstractC4930oooooooooo abstractC4930oooooooooo) {
                this.f3327oOooOoOooO.mo9780Oo0oOOo0oO(obj, o0Oo0O0Oo02, abstractC4930oooooooooo);
            }
        };
        oOooOoOooO oooooooooo = new oOooOoOooO(obj);
        this.f11817O0OOoO0OOo.put(obj, new C4955oOooooOooo(o0Oo0O0Oo0, oooooooo, oooooooooo));
        o0Oo0O0Oo0.mo9818oOOoooOOoo((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11818O0Oo0O0Oo0), oooooooooo);
        o0Oo0O0Oo0.mo9816O0OooO0Ooo((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11818O0Oo0O0Oo0), oooooooooo);
        o0Oo0O0Oo0.mo9815O0Oo0O0Oo0(oooooooo, this.f11819O0OooO0Ooo, m10016O0ooO0oo());
        if (m10015O0oooO0ooo()) {
            return;
        }
        o0Oo0O0Oo0.mo9814O0O0oO0O0o(oooooooo);
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public void maybeThrowSourceInfoRefreshError() {
        Iterator it = this.f11817O0OOoO0OOo.values().iterator();
        while (it.hasNext()) {
            ((C4955oOooooOooo) it.next()).f11825oOooOoOooO.maybeThrowSourceInfoRefreshError();
        }
    }
}
