package com.kwai.network.a;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.jn;

/* loaded from: classes6.dex */
public class sk implements jn {

    @NonNull
    public final yn a;

    @Nullable
    public jn b;

    @Nullable
    public zk c;

    @Nullable
    public in d;
    public boolean e = false;

    public sk(@NonNull yn ynVar) {
        this.a = ynVar;
    }

    @Override // com.kwai.network.a.jn
    public void a(float f, float f2) {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                jnVar.a(f, f2);
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media setVolume failed", (Throwable) e);
        }
    }

    @Override // com.kwai.network.a.jn
    public void b() {
        jn jnVar;
        try {
            this.e = true;
            if (this.a.h.a && (jnVar = this.b) != null && jnVar.a()) {
                this.b.b();
                zk zkVar = this.c;
                if (zkVar != null) {
                    zkVar.a(5);
                }
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media pause failed", (Throwable) e);
        }
    }

    @Override // com.kwai.network.a.jn
    public int c() {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                return jnVar.c();
            }
            return 0;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media getVideoHeight failed", (Throwable) e);
            return 0;
        }
    }

    @Override // com.kwai.network.a.jn
    public void d() {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                jnVar.d();
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media prepareAsync failed", (Throwable) e);
        }
    }

    @Override // com.kwai.network.a.jn
    public long e() {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                return jnVar.e();
            }
            return 0L;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media getDuration failed", (Throwable) e);
            return 0L;
        }
    }

    @Override // com.kwai.network.a.jn
    public int f() {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                return jnVar.f();
            }
            return 0;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media getVideoWidth failed", (Throwable) e);
            return 0;
        }
    }

    @Override // com.kwai.network.a.jn
    public long g() {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                return jnVar.g();
            }
            return 0L;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media getCurrentPosition failed", (Throwable) e);
            return 0L;
        }
    }

    @Override // com.kwai.network.a.jn
    public void release() {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.release();
        }
    }

    @Override // com.kwai.network.a.jn
    public void start() {
        jn jnVar;
        try {
            this.a.setAutoPlay(true);
            if (!this.a.h.a || (jnVar = this.b) == null || jnVar.a()) {
                return;
            }
            this.b.start();
            zk zkVar = this.c;
            if (zkVar != null) {
                zkVar.a(this.e ? 7 : 6);
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media start failed", (Throwable) e);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull Surface surface) {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                jnVar.a(surface);
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media setSurface failed", (Throwable) e);
        }
    }

    public void a(@Nullable in inVar) {
        this.d = inVar;
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.a aVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(aVar);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.b bVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(bVar);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.c cVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(cVar);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.d dVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(dVar);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.e eVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(eVar);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.f fVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(fVar);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.g gVar) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(gVar);
        }
    }

    public void a(@Nullable jn jnVar) {
        this.b = jnVar;
    }

    public void a(@Nullable zk zkVar) {
        this.c = zkVar;
    }

    @Override // com.kwai.network.a.jn
    public void a(String str, String str2) {
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.a(str, str2);
        }
    }

    @Override // com.kwai.network.a.jn
    public boolean a() {
        try {
            jn jnVar = this.b;
            if (jnVar != null) {
                return jnVar.a();
            }
            return false;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media isPlaying failed", (Throwable) e);
            return false;
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(long j) {
        jn jnVar;
        try {
            if (!this.a.h.a || (jnVar = this.b) == null) {
                return;
            }
            jnVar.a(j);
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(this.d, "media seekTo failed", (Throwable) e);
        }
    }
}
