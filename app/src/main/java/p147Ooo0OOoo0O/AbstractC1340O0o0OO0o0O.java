package p147Ooo0OOoo0O;

/* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1340O0o0OO0o0O {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4256O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4257O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4258O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final p118Oo0oOOo0oO.O0O0oO0O0o f4259O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final boolean f4260O0Oo0O0Oo0;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4263oOooOoOooO = new C1341oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4264oOooooOooo = new C1342oOooooOooo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4262oOoOoOoO = new O000oO000o();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final AbstractC1340O0o0OO0o0O f4261oOOoooOOoo = new oOoOoOoO();

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$O000oŠO000o͗Š, reason: invalid class name */
    public static class O000oO000o extends AbstractC1340O0o0OO0o0O {
        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4) {
            return AbstractC1340O0o0OO0o0O.f4260O0Oo0O0Oo0 ? O0O0oO0O0o.QUALITY : O0O0oO0O0o.MEMORY;
        }

        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo3542oOooooOooo(int i, int i2, int i3, int i4) {
            if (AbstractC1340O0o0OO0o0O.f4260O0Oo0O0Oo0) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$O00ooťO00ooӂť, reason: invalid class name */
    public static class O00ooO00oo extends AbstractC1340O0o0OO0o0O {
        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4) {
            return O0O0oO0O0o.QUALITY;
        }

        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo3542oOooooOooo(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public enum O0O0oO0O0o {
        MEMORY,
        QUALITY
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$oOOooşoOOooವş, reason: invalid class name */
    public static class oOOoooOOoo extends AbstractC1340O0o0OO0o0O {
        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4) {
            return O0O0oO0O0o.QUALITY;
        }

        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo3542oOooooOooo(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends AbstractC1340O0o0OO0o0O {
        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4) {
            return mo3542oOooooOooo(i, i2, i3, i4) == 1.0f ? O0O0oO0O0o.QUALITY : AbstractC1340O0o0OO0o0O.f4262oOoOoOoO.mo3541oOooOoOooO(i, i2, i3, i4);
        }

        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo3542oOooooOooo(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, AbstractC1340O0o0OO0o0O.f4262oOoOoOoO.mo3542oOooooOooo(i, i2, i3, i4));
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static class C1341oOooOoOooO extends AbstractC1340O0o0OO0o0O {
        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4) {
            return O0O0oO0O0o.QUALITY;
        }

        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo3542oOooooOooo(int i, int i2, int i3, int i4) {
            if (Math.min(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ.O0o0OŮO0o0OࢎŮ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C1342oOooooOooo extends AbstractC1340O0o0OO0o0O {
        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4) {
            return O0O0oO0O0o.MEMORY;
        }

        @Override // p147Ooo0OOoo0O.AbstractC1340O0o0OO0o0O
        /* renamed from: oOoooĚoOoooюĚ */
        public float mo3542oOooooOooo(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }
    }

    static {
        oOOoooOOoo oooooooooo = new oOOoooOOoo();
        f4256O000oO000o = oooooooooo;
        f4257O00ooO00oo = new O00ooO00oo();
        f4258O0O0oO0O0o = oooooooooo;
        f4259O0OOoO0OOo = p118Oo0oOOo0oO.O0O0oO0O0o.m2621O00ooO00oo("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", oooooooooo);
        f4260O0Oo0O0Oo0 = true;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract O0O0oO0O0o mo3541oOooOoOooO(int i, int i2, int i3, int i4);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract float mo3542oOooooOooo(int i, int i2, int i3, int i4);
}
