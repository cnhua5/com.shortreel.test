package p137OoOoOOoOoO;

import java.util.Queue;
import p180o00OOo00OO.O0O0oO0O0o;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoOoOƓOoOoOಢƓ.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1286O0o0oO0o0o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o f3926oOooOoOooO;

    /* renamed from: OoOoOƓOoOoOಢƓ.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends O0O0oO0O0o {
        public oOooOoOooO(long j) {
            super(j);
        }

        @Override // p180o00OOo00OO.O0O0oO0O0o
        /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo3091O0OooO0Ooo(C1287oOooooOooo c1287oOooooOooo, Object obj) {
            c1287oOooooOooo.m3292oOoOoOoO();
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C1287oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final Queue f3928oOOoooOOoo = O0o00O0o00.m16107O00ooO00oo(0);

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public Object f3929oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int f3930oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f3931oOooooOooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static C1287oOooooOooo m3291oOooOoOooO(Object obj, int i, int i2) {
            C1287oOooooOooo c1287oOooooOooo;
            Queue queue = f3928oOOoooOOoo;
            synchronized (queue) {
                c1287oOooooOooo = (C1287oOooooOooo) queue.poll();
            }
            if (c1287oOooooOooo == null) {
                c1287oOooooOooo = new C1287oOooooOooo();
            }
            c1287oOooooOooo.m3293oOooooOooo(obj, i, i2);
            return c1287oOooooOooo;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C1287oOooooOooo) {
                C1287oOooooOooo c1287oOooooOooo = (C1287oOooooOooo) obj;
                if (this.f3931oOooooOooo == c1287oOooooOooo.f3931oOooooOooo && this.f3930oOooOoOooO == c1287oOooooOooo.f3930oOooOoOooO && this.f3929oOoOoOoO.equals(c1287oOooooOooo.f3929oOoOoOoO)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f3930oOooOoOooO * 31) + this.f3931oOooooOooo) * 31) + this.f3929oOoOoOoO.hashCode();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m3292oOoOoOoO() {
            Queue queue = f3928oOOoooOOoo;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m3293oOooooOooo(Object obj, int i, int i2) {
            this.f3929oOoOoOoO = obj;
            this.f3931oOooooOooo = i;
            this.f3930oOooOoOooO = i2;
        }
    }

    public C1286O0o0oO0o0o(long j) {
        this.f3926oOooOoOooO = new oOooOoOooO(j);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Object m3288oOooOoOooO(Object obj, int i, int i2) {
        C1287oOooooOooo c1287oOooooOoooM3291oOooOoOooO = C1287oOooooOooo.m3291oOooOoOooO(obj, i, i2);
        Object objM16091O0O0oO0O0o = this.f3926oOooOoOooO.m16091O0O0oO0O0o(c1287oOooooOoooM3291oOooOoOooO);
        c1287oOooooOoooM3291oOooOoOooO.m3292oOoOoOoO();
        return objM16091O0O0oO0O0o;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m3289oOooooOooo(Object obj, int i, int i2, Object obj2) {
        this.f3926oOooOoOooO.m16093O0o00O0o00(C1287oOooooOooo.m3291oOooOoOooO(obj, i, i2), obj2);
    }
}
