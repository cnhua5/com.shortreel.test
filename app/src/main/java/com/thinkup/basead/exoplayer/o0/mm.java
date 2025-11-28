package com.thinkup.basead.exoplayer.o0;

import com.thinkup.basead.exoplayer.o0.mo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public interface mm<T extends mo> {
    public static final int m = 3;
    public static final int n = 1;
    public static final int o = 2;
    public static final int o0 = 1;
    public static final int om = 3;
    public static final int oo = 2;

    public static final class m implements oo {
        private final byte[] m;
        private final int o;

        public m(int i, byte[] bArr) {
            this.o = i;
            this.m = bArr;
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.oo
        public final byte[] m() {
            return this.m;
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.oo
        public final int o() {
            return this.o;
        }
    }

    public interface m0 {
        String m();

        byte[] o();
    }

    public static final class n implements m0 {
        private final String m;
        private final byte[] o;

        public n(byte[] bArr, String str) {
            this.o = bArr;
            this.m = str;
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.m0
        public final String m() {
            return this.m;
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.m0
        public final byte[] o() {
            return this.o;
        }
    }

    public static final class o implements o0 {
        private final String m;
        private final byte[] o;

        public o(byte[] bArr, String str) {
            this.o = bArr;
            this.m = str;
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.o0
        public final String m() {
            return this.m;
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.o0
        public final byte[] o() {
            return this.o;
        }
    }

    public interface o0 {
        String m();

        byte[] o();
    }

    public interface om<T extends mo> {
        void o(byte[] bArr, int i);
    }

    public interface on<T extends mo> {
        void o();
    }

    public interface oo {
        byte[] m();

        int o();
    }

    m0 m();

    void m(byte[] bArr);

    void m(byte[] bArr, byte[] bArr2);

    byte[] m(String str);

    Map<String, String> n(byte[] bArr);

    void n();

    o0 o(byte[] bArr, byte[] bArr2, String str, int i, HashMap<String, String> map);

    String o(String str);

    void o(om<? super T> omVar);

    void o(on<? super T> onVar);

    void o(String str, String str2);

    void o(String str, byte[] bArr);

    void o(byte[] bArr);

    byte[] o();

    byte[] o(byte[] bArr, byte[] bArr2);

    T o0(byte[] bArr);
}
