package com.thinkup.core.basead.o;

/* loaded from: classes7.dex */
public final class o {
    private final boolean m;
    private final String n;
    private final String o;

    /* renamed from: com.thinkup.core.basead.o.o$o, reason: collision with other inner class name */
    public static class C0527o {
        private boolean m;
        private String n;
        private String o;

        public final C0527o m(String str) {
            this.n = str;
            return this;
        }

        public final C0527o o(String str) {
            this.o = str;
            return this;
        }

        public final C0527o o(boolean z) {
            this.m = z;
            return this;
        }

        public final o o() {
            return new o(this, (byte) 0);
        }
    }

    public /* synthetic */ o(C0527o c0527o, byte b) {
        this(c0527o);
    }

    public final boolean m() {
        return this.m;
    }

    public final String n() {
        return this.n;
    }

    public final String o() {
        return this.o;
    }

    private o(C0527o c0527o) {
        this.o = c0527o.o;
        this.m = c0527o.m;
        this.n = c0527o.n;
    }
}
