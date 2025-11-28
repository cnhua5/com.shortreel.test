package com.kwai.network.a;

import com.kwai.network.a.xs;

/* loaded from: classes6.dex */
public class os extends mj {
    public static final nj c = new a();
    public final xs.a b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 26;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("Http.")) {
                return null;
            }
            try {
                return new os(str, xs.a.valueOf(str.substring(5)));
            } catch (IllegalArgumentException unused) {
                return new os(str, xs.a.unknown);
            }
        }
    }

    public os(String str, xs.a aVar) {
        super(str);
        this.b = aVar;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return 0;
    }
}
