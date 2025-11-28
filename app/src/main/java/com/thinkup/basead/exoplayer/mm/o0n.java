package com.thinkup.basead.exoplayer.mm;

import android.text.TextUtils;
import com.thinkup.basead.exoplayer.mm.m0;
import com.thinkup.basead.exoplayer.mn.m00;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface o0n extends m0 {
    public static final com.thinkup.basead.exoplayer.mn.ooo<String> n = new com.thinkup.basead.exoplayer.mn.ooo<String>() { // from class: com.thinkup.basead.exoplayer.mm.o0n.1
        @Override // com.thinkup.basead.exoplayer.mn.ooo
        public final /* synthetic */ boolean o(String str) {
            String strO0 = m00.o0(str);
            if (TextUtils.isEmpty(strO0)) {
                return false;
            }
            return ((strO0.contains("text") && !strO0.contains("text/vtt")) || strO0.contains("html") || strO0.contains("xml")) ? false : true;
        }

        /* renamed from: o, reason: avoid collision after fix types in other method */
        private static boolean o2(String str) {
            String strO0 = m00.o0(str);
            if (TextUtils.isEmpty(strO0)) {
                return false;
            }
            return ((strO0.contains("text") && !strO0.contains("text/vtt")) || strO0.contains("html") || strO0.contains("xml")) ? false : true;
        }
    };

    public interface m extends m0.o {
        @Override // com.thinkup.basead.exoplayer.mm.m0.o
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        o0n o();

        om n();

        @Deprecated
        void o(String str);

        @Deprecated
        void o(String str, String str2);

        @Deprecated
        void o0();
    }

    public static abstract class o implements m {
        private final om o = new om();

        @Override // com.thinkup.basead.exoplayer.mm.o0n.m, com.thinkup.basead.exoplayer.mm.m0.o
        /* renamed from: m */
        public final o0n o() {
            return o(this.o);
        }

        @Override // com.thinkup.basead.exoplayer.mm.o0n.m
        public final om n() {
            return this.o;
        }

        public abstract o0n o(om omVar);

        @Override // com.thinkup.basead.exoplayer.mm.o0n.m
        @Deprecated
        public final void o0() {
            this.o.o();
        }

        @Override // com.thinkup.basead.exoplayer.mm.o0n.m
        @Deprecated
        public final void o(String str, String str2) {
            this.o.o(str, str2);
        }

        @Override // com.thinkup.basead.exoplayer.mm.o0n.m
        @Deprecated
        public final void o(String str) {
            this.o.o(str);
        }
    }

    public static final class o0 extends n {
        public final String om;

        public o0(String str, mn mnVar) {
            super("Invalid content type: ".concat(String.valueOf(str)), mnVar);
            this.om = str;
        }
    }

    public static final class oo extends n {
        public final int om;
        public final Map<String, List<String>> on;

        public oo(int i, Map<String, List<String>> map, mn mnVar) {
            super("Response code: ".concat(String.valueOf(i)), mnVar);
            this.om = i;
            this.on = map;
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    void m();

    Map<String, List<String>> n();

    @Override // com.thinkup.basead.exoplayer.mm.m0
    int o(byte[] bArr, int i, int i2);

    @Override // com.thinkup.basead.exoplayer.mm.m0
    long o(mn mnVar);

    void o(String str);

    void o(String str, String str2);

    void o0();

    public static class n extends IOException {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
        public final int o0;
        public final mn oo;

        @Retention(RetentionPolicy.SOURCE)
        public @interface o {
        }

        private n(mn mnVar, int i) {
            this.oo = mnVar;
            this.o0 = i;
        }

        public n(String str, mn mnVar) {
            super(str);
            this.oo = mnVar;
            this.o0 = 1;
        }

        public n(IOException iOException, mn mnVar, int i) {
            super(iOException);
            this.oo = mnVar;
            this.o0 = i;
        }

        public n(String str, IOException iOException, mn mnVar) {
            super(str, iOException);
            this.oo = mnVar;
            this.o0 = 1;
        }
    }

    public static final class om {
        private Map<String, String> m;
        private final Map<String, String> o = new HashMap();

        private synchronized void m(Map<String, String> map) {
            this.m = null;
            this.o.clear();
            this.o.putAll(map);
        }

        public final synchronized void o(String str, String str2) {
            this.m = null;
            this.o.put(str, str2);
        }

        private synchronized void o(Map<String, String> map) {
            this.m = null;
            this.o.putAll(map);
        }

        public final synchronized Map<String, String> m() {
            try {
                if (this.m == null) {
                    this.m = Collections.unmodifiableMap(new HashMap(this.o));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.m;
        }

        public final synchronized void o(String str) {
            this.m = null;
            this.o.remove(str);
        }

        public final synchronized void o() {
            this.m = null;
            this.o.clear();
        }
    }
}
