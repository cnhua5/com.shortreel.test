package com.kwai.network.a;

import com.kwai.network.a.ts;

/* loaded from: classes6.dex */
public class ms extends mj {
    public static final nj c = new a();
    public final ts.a b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 24;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("AppEvent.")) {
                return null;
            }
            try {
                return new ms(str, ts.a.valueOf(str.substring(9)));
            } catch (IllegalArgumentException unused) {
                return new ms(str, ts.a.unknown);
            }
        }
    }

    public ms(String str, ts.a aVar) {
        super(str);
        this.b = aVar;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return 0;
    }
}
