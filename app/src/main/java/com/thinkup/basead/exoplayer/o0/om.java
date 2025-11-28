package com.thinkup.basead.exoplayer.o0;

import android.annotation.TargetApi;
import com.thinkup.basead.exoplayer.o0.mo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

@TargetApi(16)
/* loaded from: classes7.dex */
public interface om<T extends mo> {
    public static final int m0 = 4;
    public static final int o0 = 0;
    public static final int om = 2;
    public static final int on = 3;
    public static final int oo = 1;

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    public static class o extends Exception {
        public o(Throwable th) {
            super(th);
        }
    }

    Map<String, String> m0();

    byte[] mo();

    o om();

    T on();

    int oo();
}
