package p027O0o0O0o0;

import android.util.Base64;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O;
import p027O0o0O0o0.InterfaceC0937oOooooOooo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: O0o0ȢO0o0ၭȢ.o0o00Ƽo0o00ҸƼ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0930o0o00o0o00 implements InterfaceC0931o0o0Oo0o0O {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final InterfaceC5165OOoOOOoO f538O0OOoO0OOo = new InterfaceC5165OOoOOOoO() { // from class: O0o0ȢO0o0ၭȢ.o0Oooƻo0OooԹƻ
        @Override // com.google.common.base.InterfaceC5165OOoOOOoO
        public final Object get() {
            return C0930o0o00o0o00.m395O0OooO0Ooo();
        }
    };

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final Random f539O0Oo0O0Oo0 = new Random();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public InterfaceC0931o0o0Oo0o0O.oOooOoOooO f540O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public AbstractC4930oooooooooo f541O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String f542O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC5165OOoOOOoO f543oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final HashMap f544oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.oOOoooOOoo f545oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.C4932oOooooOooo f546oOooooOooo;

    /* renamed from: O0o0ȢO0o0ၭȢ.o0o00Ƽo0o00ҸƼ$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f547O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public boolean f548O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public O0Oo0O0Oo0.C4936oOooooOooo f550oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public long f551oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final String f552oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f553oOooooOooo;

        public oOooOoOooO(String str, int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            this.f552oOooOoOooO = str;
            this.f553oOooooOooo = i;
            this.f551oOoOoOoO = c4936oOooooOooo == null ? -1L : c4936oOooooOooo.f3257oOOoooOOoo;
            if (c4936oOooooOooo == null || !c4936oOooooOooo.m2654oOooooOooo()) {
                return;
            }
            this.f550oOOoooOOoo = c4936oOooooOooo;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public boolean m412O0Oo0O0Oo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            if (c4936oOooooOooo == null) {
                return i == this.f553oOooooOooo;
            }
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = this.f550oOOoooOOoo;
            return c4936oOooooOooo2 == null ? !c4936oOooooOooo.m2654oOooooOooo() && c4936oOooooOooo.f3257oOOoooOOoo == this.f551oOoOoOoO : c4936oOooooOooo.f3257oOOoooOOoo == c4936oOooooOooo2.f3257oOOoooOOoo && c4936oOooooOooo.f3260oOooooOooo == c4936oOooooOooo2.f3260oOooooOooo && c4936oOooooOooo.f3258oOoOoOoO == c4936oOooooOooo2.f3258oOoOoOoO;
        }

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public boolean m413O0OooO0Ooo(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo) {
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = oooooooooo.f604oOOoooOOoo;
            if (c4936oOooooOooo == null) {
                return this.f553oOooooOooo != oooooooooo.f605oOoOoOoO;
            }
            long j = this.f551oOoOoOoO;
            if (j == -1) {
                return false;
            }
            if (c4936oOooooOooo.f3257oOOoooOOoo > j) {
                return true;
            }
            if (this.f550oOOoooOOoo == null) {
                return false;
            }
            int iMo2643O00ooO00oo = oooooooooo.f607oOooooOooo.mo2643O00ooO00oo(c4936oOooooOooo.f3259oOooOoOooO);
            int iMo2643O00ooO00oo2 = oooooooooo.f607oOooooOooo.mo2643O00ooO00oo(this.f550oOOoooOOoo.f3259oOooOoOooO);
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = oooooooooo.f604oOOoooOOoo;
            if (c4936oOooooOooo2.f3257oOOoooOOoo < this.f550oOOoooOOoo.f3257oOOoooOOoo || iMo2643O00ooO00oo < iMo2643O00ooO00oo2) {
                return false;
            }
            if (iMo2643O00ooO00oo > iMo2643O00ooO00oo2) {
                return true;
            }
            if (!c4936oOooooOooo2.m2654oOooooOooo()) {
                int i = oooooooooo.f604oOOoooOOoo.f3256O000oO000o;
                return i == -1 || i > this.f550oOOoooOOoo.f3260oOooooOooo;
            }
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo3 = oooooooooo.f604oOOoooOOoo;
            int i2 = c4936oOooooOooo3.f3260oOooooOooo;
            int i3 = c4936oOooooOooo3.f3258oOoOoOoO;
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo4 = this.f550oOOoooOOoo;
            int i4 = c4936oOooooOooo4.f3260oOooooOooo;
            return i2 > i4 || (i2 == i4 && i3 > c4936oOooooOooo4.f3258oOoOoOoO);
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public void m414O0o00O0o00(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            if (this.f551oOoOoOoO == -1 && i == this.f553oOooooOooo && c4936oOooooOooo != null) {
                this.f551oOoOoOoO = c4936oOooooOooo.f3257oOOoooOOoo;
            }
        }

        /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
        public final int m415O0o0OO0o0O(AbstractC4930oooooooooo abstractC4930oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo2, int i) {
            if (i >= abstractC4930oooooooooo.mo2651OOOoOOOo()) {
                if (i < abstractC4930oooooooooo2.mo2651OOOoOOOo()) {
                    return i;
                }
                return -1;
            }
            abstractC4930oooooooooo.m9722O0ooO0oo(i, C0930o0o00o0o00.this.f545oOooOoOooO);
            for (int i2 = C0930o0o00o0o00.this.f545oOooOoOooO.f11530O0ooO0oo; i2 <= C0930o0o00o0o00.this.f545oOooOoOooO.f11529O0oooO0ooo; i2++) {
                int iMo2643O00ooO00oo = abstractC4930oooooooooo2.mo2643O00ooO00oo(abstractC4930oooooooooo.mo2649O0oo0O0oo0(i2));
                if (iMo2643O00ooO00oo != -1) {
                    return abstractC4930oooooooooo2.m9719O0OooO0Ooo(iMo2643O00ooO00oo, C0930o0o00o0o00.this.f546oOooooOooo).f11544O00ooO00oo;
                }
            }
            return -1;
        }

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public boolean m416O0o0oO0o0o(AbstractC4930oooooooooo abstractC4930oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo2) {
            int iM415O0o0OO0o0O = m415O0o0OO0o0O(abstractC4930oooooooooo, abstractC4930oooooooooo2, this.f553oOooooOooo);
            this.f553oOooooOooo = iM415O0o0OO0o0O;
            if (iM415O0o0OO0o0O == -1) {
                return false;
            }
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = this.f550oOOoooOOoo;
            return c4936oOooooOooo == null || abstractC4930oooooooooo2.mo2643O00ooO00oo(c4936oOooooOooo.f3259oOooOoOooO) != -1;
        }
    }

    public C0930o0o00o0o00() {
        this(f538O0OOoO0OOo);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String m395O0OooO0Ooo() {
        byte[] bArr = new byte[12];
        f539O0Oo0O0Oo0.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public synchronized void mo396O000oO000o(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo, int i) {
        try {
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f540O000oO000o);
            boolean z = i == 0;
            Iterator it = this.f544oOoOoOoO.values().iterator();
            while (it.hasNext()) {
                oOooOoOooO oooooooooo2 = (oOooOoOooO) it.next();
                if (oooooooooo2.m413O0OooO0Ooo(oooooooooo)) {
                    it.remove();
                    if (oooooooooo2.f547O000oO000o) {
                        boolean zEquals = oooooooooo2.f552oOooOoOooO.equals(this.f542O0O0oO0O0o);
                        boolean z2 = z && zEquals && oooooooooo2.f548O00ooO00oo;
                        if (zEquals) {
                            this.f542O0O0oO0O0o = null;
                        }
                        this.f540O000oO000o.mo417O0oO0O0oO0(oooooooooo, oooooooooo2.f552oOooOoOooO, z2);
                    }
                }
            }
            m399O0o0OO0o0O(oooooooooo);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public synchronized String mo397O00ooO00oo(AbstractC4930oooooooooo abstractC4930oooooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        return m398O0o00O0o00(abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f546oOooooOooo).f11544O00ooO00oo, c4936oOooooOooo).f552oOooOoOooO;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final oOooOoOooO m398O0o00O0o00(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        oOooOoOooO oooooooooo = null;
        long j = Long.MAX_VALUE;
        for (oOooOoOooO oooooooooo2 : this.f544oOoOoOoO.values()) {
            oooooooooo2.m414O0o00O0o00(i, c4936oOooooOooo);
            if (oooooooooo2.m412O0Oo0O0Oo0(i, c4936oOooooOooo)) {
                long j2 = oooooooooo2.f551oOoOoOoO;
                if (j2 == -1 || j2 < j) {
                    oooooooooo = oooooooooo2;
                    j = j2;
                } else if (j2 == j && ((oOooOoOooO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(oooooooooo)).f550oOOoooOOoo != null && oooooooooo2.f550oOOoooOOoo != null) {
                    oooooooooo = oooooooooo2;
                }
            }
        }
        if (oooooooooo != null) {
            return oooooooooo;
        }
        String str = (String) this.f543oOOoooOOoo.get();
        oOooOoOooO oooooooooo3 = new oOooOoOooO(str, i, c4936oOooooOooo);
        this.f544oOoOoOoO.put(str, oooooooooo3);
        return oooooooooo3;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m399O0o0OO0o0O(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo) {
        if (oooooooooo.f607oOooooOooo.m9723OOo0OOo0()) {
            this.f542O0O0oO0O0o = null;
            return;
        }
        oOooOoOooO oooooooooo2 = (oOooOoOooO) this.f544oOoOoOoO.get(this.f542O0O0oO0O0o);
        oOooOoOooO ooooooooooM398O0o00O0o00 = m398O0o00O0o00(oooooooooo.f605oOoOoOoO, oooooooooo.f604oOOoooOOoo);
        this.f542O0O0oO0O0o = ooooooooooM398O0o00O0o00.f552oOooOoOooO;
        mo400oOOoooOOoo(oooooooooo);
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = oooooooooo.f604oOOoooOOoo;
        if (c4936oOooooOooo == null || !c4936oOooooOooo.m2654oOooooOooo()) {
            return;
        }
        if (oooooooooo2 != null && oooooooooo2.f551oOoOoOoO == oooooooooo.f604oOOoooOOoo.f3257oOOoooOOoo && oooooooooo2.f550oOOoooOOoo != null && oooooooooo2.f550oOOoooOOoo.f3260oOooooOooo == oooooooooo.f604oOOoooOOoo.f3260oOooooOooo && oooooooooo2.f550oOOoooOOoo.f3258oOoOoOoO == oooooooooo.f604oOOoooOOoo.f3258oOoOoOoO) {
            return;
        }
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = oooooooooo.f604oOOoooOOoo;
        this.f540O000oO000o.mo420OoooOOoooO(oooooooooo, m398O0o00O0o00(oooooooooo.f605oOoOoOoO, new O0Oo0O0Oo0.C4936oOooooOooo(c4936oOooooOooo2.f3259oOooOoOooO, c4936oOooooOooo2.f3257oOOoooOOoo)).f552oOooOoOooO, ooooooooooM398O0o00O0o00.f552oOooOoOooO);
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    public synchronized String getActiveSessionId() {
        return this.f542O0O0oO0O0o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r22.f604oOOoooOOoo.f3257oOOoooOOoo < r2.f551oOoOoOoO) goto L21;
     */
    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void mo400oOOoooOOoo(p027O0o0O0o0.InterfaceC0937oOooooOooo.oOooOoOooO r22) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p027O0o0O0o0.C0930o0o00o0o00.mo400oOOoooOOoo(O0o0ȢO0o0ၭȢ.oOoooĚoOoooюĚ$oOooOęoOooOၑę):void");
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public synchronized void mo401oOoOoOoO(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo) {
        try {
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f540O000oO000o);
            AbstractC4930oooooooooo abstractC4930oooooooooo = this.f541O00ooO00oo;
            this.f541O00ooO00oo = oooooooooo.f607oOooooOooo;
            Iterator it = this.f544oOoOoOoO.values().iterator();
            while (it.hasNext()) {
                oOooOoOooO oooooooooo2 = (oOooOoOooO) it.next();
                if (!oooooooooo2.m416O0o0oO0o0o(abstractC4930oooooooooo, this.f541O00ooO00oo) || oooooooooo2.m413O0OooO0Ooo(oooooooooo)) {
                    it.remove();
                    if (oooooooooo2.f547O000oO000o) {
                        if (oooooooooo2.f552oOooOoOooO.equals(this.f542O0O0oO0O0o)) {
                            this.f542O0O0oO0O0o = null;
                        }
                        this.f540O000oO000o.mo417O0oO0O0oO0(oooooooooo, oooooooooo2.f552oOooOoOooO, false);
                    }
                }
            }
            m399O0o0OO0o0O(oooooooooo);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized void mo402oOooOoOooO(InterfaceC0937oOooooOooo.oOooOoOooO oooooooooo) {
        InterfaceC0931o0o0Oo0o0O.oOooOoOooO oooooooooo2;
        this.f542O0O0oO0O0o = null;
        Iterator it = this.f544oOoOoOoO.values().iterator();
        while (it.hasNext()) {
            oOooOoOooO oooooooooo3 = (oOooOoOooO) it.next();
            it.remove();
            if (oooooooooo3.f547O000oO000o && (oooooooooo2 = this.f540O000oO000o) != null) {
                oooooooooo2.mo417O0oO0O0oO0(oooooooooo, oooooooooo3.f552oOooOoOooO, false);
            }
        }
    }

    @Override // p027O0o0O0o0.InterfaceC0931o0o0Oo0o0O
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void mo403oOooooOooo(InterfaceC0931o0o0Oo0o0O.oOooOoOooO oooooooooo) {
        this.f540O000oO000o = oooooooooo;
    }

    public C0930o0o00o0o00(InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
        this.f543oOOoooOOoo = interfaceC5165OOoOOOoO;
        this.f545oOooOoOooO = new AbstractC4930oooooooooo.oOOoooOOoo();
        this.f546oOooooOooo = new AbstractC4930oooooooooo.C4932oOooooOooo();
        this.f544oOoOoOoO = new HashMap();
        this.f541O00ooO00oo = AbstractC4930oooooooooo.f11498oOOoooOOoo;
    }
}
