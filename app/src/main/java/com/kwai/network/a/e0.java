package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.interfaces.Service;
import java.util.List;

/* loaded from: classes6.dex */
public interface e0 extends Service {

    public static abstract class a<T> implements b<T> {
        public Class<T> a;

        public a() {
        }

        public a(Class<T> cls) {
            this.a = cls;
        }
    }

    public interface b<T> {

        public static class a {
            public int a;
            public String b;

            public a(int i) {
                this.a = i;
            }
        }

        void a(c cVar, Exception exc, @NonNull a aVar);

        void a(c cVar, T t, @NonNull a aVar);
    }

    public interface c {
        @Nullable
        List<String> a();

        String b();

        String c();

        boolean d();

        String e();
    }

    @NonNull
    String a();

    <T> void a(c cVar, b<T> bVar);

    @Override // com.kuaishou.commercial.utility.ioc.interfaces.Service
    default boolean isAvailable() {
        return true;
    }
}
