package com.kwai.network.a;

import android.content.Context;
import android.view.Surface;
import com.kuaishou.commercial.utility.ioc.interfaces.Service;

/* loaded from: classes6.dex */
public interface d0 extends Service {

    public interface a {

        /* renamed from: com.kwai.network.a.d0$a$a, reason: collision with other inner class name */
        public interface InterfaceC0335a {
        }

        public interface b {
            void a(a aVar);
        }

        public interface c {
            boolean a(a aVar, int i, int i2);
        }

        public interface d {
        }

        public interface e {
            void a(a aVar);
        }

        public interface f {
            void a(a aVar);
        }

        public interface g {
            void a(a aVar, int i, int i2, int i3, int i4);
        }

        public interface h {
        }

        void a(float f2, float f3);

        void a(long j);

        void a(Surface surface);

        boolean a();

        void b();

        int c();

        void d();

        long e();

        int f();

        long g();

        void release();

        void start();
    }

    @Deprecated
    a a(Context context);
}
