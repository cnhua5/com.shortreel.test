package com.thinkup.basead.exoplayer.mm.o;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes7.dex */
public interface o {

    public interface m {
        void m();

        void n();

        void o();
    }

    /* renamed from: com.thinkup.basead.exoplayer.mm.o.o$o, reason: collision with other inner class name */
    public static class C0469o extends IOException {
        public C0469o(String str) {
            super(str);
        }

        public C0469o(Throwable th) {
            super(th);
        }
    }

    long m(String str);

    long m(String str, long j, long j2);

    @Nullable
    oo m(String str, long j);

    Set<String> m();

    void m(oo ooVar);

    void m(String str, m mVar);

    long n();

    mo n(String str);

    File n(String str, long j);

    oo o(String str, long j);

    @NonNull
    NavigableSet<oo> o(String str);

    @NonNull
    NavigableSet<oo> o(String str, m mVar);

    void o();

    void o(oo ooVar);

    void o(File file);

    void o(String str, mn mnVar);

    boolean o(String str, long j, long j2);

    void o0(String str, long j);
}
