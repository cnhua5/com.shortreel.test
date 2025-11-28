package p084OOoO0OOoO0;

import com.google.common.collect.Oo00oOo00o;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OOoO0ɊOOoO0ͼɊ.O0O0oŦO0O0oࢼŦ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0O0oO0O0o implements InterfaceC1109O0OooO0Ooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public boolean f2248O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f2249oOOoooOOoo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOoOoOoO f2251oOooOoOooO = new oOoOoOoO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final C1111O0o0oO0o0o f2252oOooooOooo = new C1111O0o0oO0o0o();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Deque f2250oOoOoOoO = new ArrayDeque();

    /* renamed from: OOoO0ɊOOoO0ͼɊ.O0O0oŦO0O0oࢼŦ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AbstractC1112O0oO0O0oO0 {
        public oOooOoOooO() {
        }

        @Override // p039O0ooOO0ooO.O00ooO00oo
        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public void mo787O0o0OO0o0O() {
            O0O0oO0O0o.this.m1748O000oO000o(this);
        }
    }

    /* renamed from: OOoO0ɊOOoO0ͼɊ.O0O0oŦO0O0oࢼŦ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1108oOooooOooo implements O0Oo0O0Oo0 {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Oo00oOo00o f2254O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f2255oOOoooOOoo;

        public C1108oOooooOooo(long j, Oo00oOo00o oo00oOo00o) {
            this.f2255oOOoooOOoo = j;
            this.f2254O000oO000o = oo00oOo00o;
        }

        @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
        public List getCues(long j) {
            return j >= this.f2255oOOoooOOoo ? this.f2254O000oO000o : Oo00oOo00o.m10882O0oooO0ooo();
        }

        @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
        public long getEventTime(int i) {
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(i == 0);
            return this.f2255oOOoooOOoo;
        }

        @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
        public int getEventTimeCount() {
            return 1;
        }

        @Override // p084OOoO0OOoO0.O0Oo0O0Oo0
        public int getNextEventTimeIndex(long j) {
            return this.f2255oOOoooOOoo > j ? 0 : -1;
        }
    }

    public O0O0oO0O0o() {
        for (int i = 0; i < 2; i++) {
            this.f2250oOoOoOoO.addFirst(new oOooOoOooO());
        }
        this.f2249oOOoooOOoo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m1748O000oO000o(AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2250oOoOoOoO.size() < 2);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!this.f2250oOoOoOoO.contains(abstractC1112O0oO0O0oO0));
        abstractC1112O0oO0O0oO0.mo821oOooooOooo();
        this.f2250oOoOoOoO.addFirst(abstractC1112O0oO0O0oO0);
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    public void flush() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f2248O000oO000o);
        this.f2252oOooooOooo.mo821oOooooOooo();
        this.f2249oOOoooOOoo = 0;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void queueInputBuffer(C1111O0o0oO0o0o c1111O0o0oO0o0o) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f2248O000oO000o);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f2249oOOoooOOoo == 1);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(this.f2252oOooooOooo == c1111O0o0oO0o0o);
        this.f2249oOOoooOOoo = 2;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public AbstractC1112O0oO0O0oO0 dequeueOutputBuffer() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f2248O000oO000o);
        if (this.f2249oOOoooOOoo != 2 || this.f2250oOoOoOoO.isEmpty()) {
            return null;
        }
        AbstractC1112O0oO0O0oO0 abstractC1112O0oO0O0oO0 = (AbstractC1112O0oO0O0oO0) this.f2250oOoOoOoO.removeFirst();
        if (this.f2252oOooooOooo.m813O0O0oO0O0o()) {
            abstractC1112O0oO0O0oO0.m820oOooOoOooO(4);
        } else {
            C1111O0o0oO0o0o c1111O0o0oO0o0o = this.f2252oOooooOooo;
            abstractC1112O0oO0O0oO0.m1765O0o0oO0o0o(this.f2252oOooooOooo.f10335O0OOoO0OOo, new C1108oOooooOooo(c1111O0o0oO0o0o.f10335O0OOoO0OOo, this.f2251oOooOoOooO.m1783oOooOoOooO(((ByteBuffer) AbstractC6466oOooOoOooO.m17693O000oO000o(c1111O0o0oO0o0o.f10333O00ooO00oo)).array())), 0L);
        }
        this.f2252oOooooOooo.mo821oOooooOooo();
        this.f2249oOOoooOOoo = 0;
        return abstractC1112O0oO0O0oO0;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C1111O0o0oO0o0o dequeueInputBuffer() {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f2248O000oO000o);
        if (this.f2249oOOoooOOoo != 0) {
            return null;
        }
        this.f2249oOOoooOOoo = 1;
        return this.f2252oOooooOooo;
    }

    @Override // p039O0ooOO0ooO.oOOoooOOoo
    public void release() {
        this.f2248O000oO000o = true;
    }

    @Override // p084OOoO0OOoO0.InterfaceC1109O0OooO0Ooo
    public void setPositionUs(long j) {
    }
}
