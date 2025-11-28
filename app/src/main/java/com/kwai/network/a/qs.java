package com.kwai.network.a;

import com.kwai.network.a.zs;

@Deprecated
/* loaded from: classes6.dex */
public class qs extends mj {
    public static final nj c = new a();
    public final zs.a b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 20;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("KSU.")) {
                return null;
            }
            try {
                return new qs(str, zs.a.valueOf(str.substring(4)));
            } catch (IllegalArgumentException unused) {
                return new qs(str, zs.a.unknown);
            }
        }
    }

    public qs(String str, zs.a aVar) {
        super(str);
        this.b = aVar;
    }

    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    public Object a(aj ajVar, Object obj) {
        return this.a.equals(obj) ? this.b : zs.a.unknown;
    }
}
