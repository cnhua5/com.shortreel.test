package p140OoOoOoOo;

import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: OoOoȮOoOoՏȮ.Oo0o0ƄOo0o0కƄ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface Oo0o0Oo0o0 {

    /* renamed from: OoOoȮOoOoՏȮ.Oo0o0ƄOo0o0కƄ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final C1323Oo0oOOo0oO f4096oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C1323Oo0oOOo0oO f4097oOooooOooo;

        public oOooOoOooO(C1323Oo0oOOo0oO c1323Oo0oOOo0oO) {
            this(c1323Oo0oOOo0oO, c1323Oo0oOOo0oO);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oOooOoOooO.class == obj.getClass()) {
                oOooOoOooO oooooooooo = (oOooOoOooO) obj;
                if (this.f4096oOooOoOooO.equals(oooooooooo.f4096oOooOoOooO) && this.f4097oOooooOooo.equals(oooooooooo.f4097oOooooOooo)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f4096oOooOoOooO.hashCode() * 31) + this.f4097oOooooOooo.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f4096oOooOoOooO);
            if (this.f4096oOooOoOooO.equals(this.f4097oOooooOooo)) {
                str = "";
            } else {
                str = ", " + this.f4097oOooooOooo;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public oOooOoOooO(C1323Oo0oOOo0oO c1323Oo0oOOo0oO, C1323Oo0oOOo0oO c1323Oo0oOOo0oO2) {
            this.f4096oOooOoOooO = (C1323Oo0oOOo0oO) AbstractC6466oOooOoOooO.m17693O000oO000o(c1323Oo0oOOo0oO);
            this.f4097oOooooOooo = (C1323Oo0oOOo0oO) AbstractC6466oOooOoOooO.m17693O000oO000o(c1323Oo0oOOo0oO2);
        }
    }

    /* renamed from: OoOoȮOoOoՏȮ.Oo0o0ƄOo0o0కƄ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1322oOooooOooo implements Oo0o0Oo0o0 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final long f4098oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final oOooOoOooO f4099oOooooOooo;

        public C1322oOooooOooo(long j) {
            this(j, 0L);
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public long getDurationUs() {
            return this.f4098oOooOoOooO;
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public oOooOoOooO getSeekPoints(long j) {
            return this.f4099oOooooOooo;
        }

        @Override // p140OoOoOoOo.Oo0o0Oo0o0
        public boolean isSeekable() {
            return false;
        }

        public C1322oOooooOooo(long j, long j2) {
            this.f4098oOooOoOooO = j;
            this.f4099oOooooOooo = new oOooOoOooO(j2 == 0 ? C1323Oo0oOOo0oO.f4100oOoOoOoO : new C1323Oo0oOOo0oO(0L, j2));
        }
    }

    long getDurationUs();

    oOooOoOooO getSeekPoints(long j);

    boolean isSeekable();
}
