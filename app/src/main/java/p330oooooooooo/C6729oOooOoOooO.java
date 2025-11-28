package p330oooooooooo;

import p330oooooooooo.O000oO000o;

/* renamed from: oooooȐoooooງȐ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C6729oOooOoOooO extends O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f19317O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f19318O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f19319oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int f19320oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f19321oOooooOooo;

    /* renamed from: oooooȐoooooງȐ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static final class oOooooOooo extends O000oO000o.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public Integer f19322O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public Long f19323oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Integer f19324oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public Long f19325oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public Integer f19326oOooooOooo;

        @Override // p330oooooooooo.O000oO000o.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š */
        public O000oO000o.oOooOoOooO mo19198O000oO000o(int i) {
            this.f19322O000oO000o = Integer.valueOf(i);
            return this;
        }

        @Override // p330oooooooooo.O000oO000o.oOooOoOooO
        /* renamed from: O00ooťO00ooӂť */
        public O000oO000o.oOooOoOooO mo19199O00ooO00oo(long j) {
            this.f19325oOooOoOooO = Long.valueOf(j);
            return this;
        }

        @Override // p330oooooooooo.O000oO000o.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public O000oO000o.oOooOoOooO mo19200oOOoooOOoo(int i) {
            this.f19326oOooooOooo = Integer.valueOf(i);
            return this;
        }

        @Override // p330oooooooooo.O000oO000o.oOooOoOooO
        /* renamed from: oOoOŞoOoO๓Ş */
        public O000oO000o.oOooOoOooO mo19201oOoOoOoO(long j) {
            this.f19323oOOoooOOoo = Long.valueOf(j);
            return this;
        }

        @Override // p330oooooooooo.O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public O000oO000o mo19202oOooOoOooO() {
            String str = "";
            if (this.f19325oOooOoOooO == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f19326oOooooOooo == null) {
                str = str + " loadBatchSize";
            }
            if (this.f19324oOoOoOoO == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f19323oOOoooOOoo == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f19322O000oO000o == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C6729oOooOoOooO(this.f19325oOooOoOooO.longValue(), this.f19326oOooooOooo.intValue(), this.f19324oOoOoOoO.intValue(), this.f19323oOOoooOOoo.longValue(), this.f19322O000oO000o.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p330oooooooooo.O000oO000o.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O000oO000o.oOooOoOooO mo19203oOooooOooo(int i) {
            this.f19324oOoOoOoO = Integer.valueOf(i);
            return this;
        }
    }

    @Override // p330oooooooooo.O000oO000o
    /* renamed from: O000oŠO000o͗Š */
    public int mo19193O000oO000o() {
        return this.f19318O00ooO00oo;
    }

    @Override // p330oooooooooo.O000oO000o
    /* renamed from: O00ooťO00ooӂť */
    public long mo19194O00ooO00oo() {
        return this.f19321oOooooOooo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O000oO000o) {
            O000oO000o o000oO000o = (O000oO000o) obj;
            if (this.f19321oOooooOooo == o000oO000o.mo19194O00ooO00oo() && this.f19320oOoOoOoO == o000oO000o.mo19195oOOoooOOoo() && this.f19319oOOoooOOoo == o000oO000o.mo19197oOooooOooo() && this.f19317O000oO000o == o000oO000o.mo19196oOoOoOoO() && this.f19318O00ooO00oo == o000oO000o.mo19193O000oO000o()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f19321oOooooOooo;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f19320oOoOoOoO) * 1000003) ^ this.f19319oOOoooOOoo) * 1000003;
        long j2 = this.f19317O000oO000o;
        return ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.f19318O00ooO00oo;
    }

    @Override // p330oooooooooo.O000oO000o
    /* renamed from: oOOooşoOOooವş */
    public int mo19195oOOoooOOoo() {
        return this.f19320oOoOoOoO;
    }

    @Override // p330oooooooooo.O000oO000o
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo19196oOoOoOoO() {
        return this.f19317O000oO000o;
    }

    @Override // p330oooooooooo.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public int mo19197oOooooOooo() {
        return this.f19319oOOoooOOoo;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f19321oOooooOooo + ", loadBatchSize=" + this.f19320oOoOoOoO + ", criticalSectionEnterTimeoutMs=" + this.f19319oOOoooOOoo + ", eventCleanUpAge=" + this.f19317O000oO000o + ", maxBlobByteSizePerRow=" + this.f19318O00ooO00oo + "}";
    }

    public C6729oOooOoOooO(long j, int i, int i2, long j2, int i3) {
        this.f19321oOooooOooo = j;
        this.f19320oOoOoOoO = i;
        this.f19319oOOoooOOoo = i2;
        this.f19317O000oO000o = j2;
        this.f19318O00ooO00oo = i3;
    }
}
