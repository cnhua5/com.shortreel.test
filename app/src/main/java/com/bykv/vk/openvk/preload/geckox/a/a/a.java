package com.bykv.vk.openvk.preload.geckox.a.a;

/* loaded from: classes3.dex */
public final class a {
    final int a;
    final c b;
    private final b c;

    /* renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a */
    public static final class C0128a {
        private int a;
        private b b = b.a;
        private c c;

        public final C0128a a() {
            this.a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0128a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0128a c0128a, byte b) {
        this(c0128a);
    }

    public final b a() {
        return this.c;
    }

    private a(C0128a c0128a) {
        this.a = c0128a.a;
        this.c = c0128a.b;
        this.b = c0128a.c;
    }
}
