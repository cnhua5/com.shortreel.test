package p133OoOOOoOO;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import p039O0ooOO0ooO.O00ooO00oo;
import p084OOoO0OOoO0.AbstractC1112O0oO0O0oO0;
import p084OOoO0OOoO0.C1111O0o0oO0o0o;
import p084OOoO0OOoO0.InterfaceC1109O0OooO0Ooo;
import p084OOoO0OOoO0.O0Oo0O0Oo0;
import p133OoOOOoOO.O000oO000o;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOOɋOoOOਜ਼ɋ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class O000oO000o implements InterfaceC1109O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public long f3738O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f3739O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public C1264oOooooOooo f3740oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final PriorityQueue f3741oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final ArrayDeque f3742oOooOoOooO = new ArrayDeque();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ArrayDeque f3743oOooooOooo;

    /* renamed from: OoOOɋOoOOਜ਼ɋ.O000oŠO000o͗Š$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO extends AbstractC1112O0oO0O0oO0 {

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public O00ooO00oo.oOooOoOooO f3744O0Oo0O0Oo0;

        public oOoOoOoO(O00ooO00oo.oOooOoOooO oooooooooo) {
            this.f3744O0Oo0O0Oo0 = oooooooooo;
        }

        @Override // p039O0ooOO0ooO.O00ooO00oo
        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final void mo787O0o0OO0o0O() {
            this.f3744O0Oo0O0Oo0.mo788oOooOoOooO(this);
        }
    }

    /* renamed from: OoOOɋOoOOਜ਼ɋ.O000oŠO000o͗Š$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1264oOooooOooo extends C1111O0o0oO0o0o implements Comparable {

        /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
        public long f3745O0o0oO0o0o;

        public C1264oOooooOooo() {
        }

        @Override // java.lang.Comparable
        /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(C1264oOooooOooo c1264oOooooOooo) {
            if (m813O0O0oO0O0o() != c1264oOooooOooo.m813O0O0oO0O0o()) {
                return m813O0O0oO0O0o() ? 1 : -1;
            }
            long j = this.f10335O0OOoO0OOo - c1264oOooooOooo.f10335O0OOoO0OOo;
            if (j == 0) {
                j = this.f3745O0o0oO0o0o - c1264oOooooOooo.f3745O0o0oO0o0o;
                if (j == 0) {
                    return 0;
                }
            }
            return j > 0 ? 1 : -1;
        }
    }

    public O000oO000o() {
        for (int i = 0; i < 10; i++) {
            this.f3742oOooOoOooO.add(new C1264oOooooOooo());
        }
        this.f3743oOooooOooo = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            this.f3743oOooooOooo.add(new oOoOoOoO(new O00ooO00oo.oOooOoOooO() { // from class: OoOOɋOoOOਜ਼ɋ.oOOooşoOOooವş
                @Override // p039O0ooOO0ooO.O00ooO00oo.oOooOoOooO
                /* renamed from: oOooOęoOooOၑę */
                public final void mo788oOooOoOooO(O00ooO00oo o00ooO00oo) {
                    this.f3747oOooOoOooO.m3119O0OooO0Ooo((O000oO000o.oOoOoOoO) o00ooO00oo);
                }
            }));
        }
        this.f3741oOoOoOoO = new PriorityQueue();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AbstractC1112O0oO0O0oO0 m3114O000oO000o() {
        return (AbstractC1112O0oO0O0oO0) this.f3743oOooooOooo.pollFirst();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long m3115O00ooO00oo() {
        return this.f3738O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public abstract boolean mo3116O0O0oO0O0o();

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void queueInputBuffer(C1111O0o0oO0o0o c1111O0o0oO0o0o) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(c1111O0o0oO0o0o == this.f3740oOOoooOOoo);
        C1264oOooooOooo c1264oOooooOooo = (C1264oOooooOooo) c1111O0o0oO0o0o;
        if (c1264oOooooOooo.m812O00ooO00oo()) {
            m3118O0Oo0O0Oo0(c1264oOooooOooo);
        } else {
            long j = this.f3739O00ooO00oo;
            this.f3739O00ooO00oo = 1 + j;
            c1264oOooooOooo.f3745O0o0oO0o0o = j;
            this.f3741oOoOoOoO.add(c1264oOooooOooo);
        }
        this.f3740oOOoooOOoo = null;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m3118O0Oo0O0Oo0(C1264oOooooOooo c1264oOooooOooo) {
        c1264oOooooOooo.mo821oOooooOooo();
        this.f3742oOooOoOooO.add(c1264oOooooOooo);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m3119O0OooO0Ooo(AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0) {
        abstractC1112O0oO0O0oO0.mo821oOooooOooo();
        this.f3743oOooooOooo.add(abstractC1112O0oO0O0oO0);
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    public void flush() {
        this.f3739O00ooO00oo = 0L;
        this.f3738O000oO000o = 0L;
        while (!this.f3741oOoOoOoO.isEmpty()) {
            m3118O0Oo0O0Oo0((C1264oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((C1264oOooooOooo) this.f3741oOoOoOoO.poll()));
        }
        C1264oOooooOooo c1264oOooooOooo = this.f3740oOOoooOOoo;
        if (c1264oOooooOooo != null) {
            m3118O0Oo0O0Oo0(c1264oOooooOooo);
            this.f3740oOOoooOOoo = null;
        }
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1112O0oO0O0oO0 dequeueOutputBuffer() {
        if (this.f3743oOooooOooo.isEmpty()) {
            return null;
        }
        while (!this.f3741oOoOoOoO.isEmpty() && ((C1264oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((C1264oOooooOooo) this.f3741oOoOoOoO.peek())).f10335O0OOoO0OOo <= this.f3738O000oO000o) {
            C1264oOooooOooo c1264oOooooOooo = (C1264oOooooOooo) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((C1264oOooooOooo) this.f3741oOoOoOoO.poll());
            if (c1264oOooooOooo.m813O0O0oO0O0o()) {
                AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0 = (AbstractC1112O0oO0O0oO0) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((AbstractC1112O0oO0O0oO0) this.f3743oOooooOooo.pollFirst());
                abstractC1112O0oO0O0oO0.m820oOooOoOooO(4);
                m3118O0Oo0O0Oo0(c1264oOooooOooo);
                return abstractC1112O0oO0O0oO0;
            }
            mo3123oOooooOooo(c1264oOooooOooo);
            if (mo3116O0O0oO0O0o()) {
                O0Oo0O0Oo0 o0Oo0O0Oo0Mo3122oOooOoOooO = mo3122oOooOoOooO();
                AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO02 = (AbstractC1112O0oO0O0oO0) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo((AbstractC1112O0oO0O0oO0) this.f3743oOooooOooo.pollFirst());
                abstractC1112O0oO0O0oO02.m1765O0o0oO0o0o(c1264oOooooOooo.f10335O0OOoO0OOo, o0Oo0O0Oo0Mo3122oOooOoOooO, Long.MAX_VALUE);
                m3118O0Oo0O0Oo0(c1264oOooooOooo);
                return abstractC1112O0oO0O0oO02;
            }
            m3118O0Oo0O0Oo0(c1264oOooooOooo);
        }
        return null;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1111O0o0oO0o0o dequeueInputBuffer() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f3740oOOoooOOoo == null);
        if (this.f3742oOooOoOooO.isEmpty()) {
            return null;
        }
        C1264oOooooOooo c1264oOooooOooo = (C1264oOooooOooo) this.f3742oOooOoOooO.pollFirst();
        this.f3740oOOoooOOoo = c1264oOooooOooo;
        return c1264oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract O0Oo0O0Oo0 mo3122oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract void mo3123oOooooOooo(C1111O0o0oO0o0o c1111O0o0oO0o0o);

    @Override // p084OOoO0OOoO0.InterfaceC1109O0OooO0Ooo
    public void setPositionUs(long j) {
        this.f3738O000oO000o = j;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    public void release() {
    }
}
