package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.d0;
import com.kwai.network.a.jn;
import com.kwai.network.a.l;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class c6 implements jn {

    @Nullable
    public final d0 a;

    @Nullable
    public d0.a b;

    public class a implements d0.a.h {
        public final /* synthetic */ jn.g a;

        public a(c6 c6Var, jn.g gVar) {
            this.a = gVar;
        }
    }

    public c6(@NonNull Context context) {
        d0 d0Var = (d0) ServiceManager.get(d0.class);
        this.a = d0Var;
        if (d0Var != null) {
            this.b = d0Var.a(context);
        } else {
            nd.c("RiaidMediaPlayerServiceImpl", "riaid media player init failed, media service is null");
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(float f, float f2) {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.a(f, f2);
        }
    }

    @Override // com.kwai.network.a.jn
    public void b() {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.kwai.network.a.jn
    public int c() {
        d0.a aVar = this.b;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    @Override // com.kwai.network.a.jn
    public void d() {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.kwai.network.a.jn
    public long e() {
        d0.a aVar = this.b;
        if (aVar != null) {
            return aVar.e();
        }
        return 0L;
    }

    @Override // com.kwai.network.a.jn
    public int f() {
        d0.a aVar = this.b;
        if (aVar != null) {
            return aVar.f();
        }
        return 0;
    }

    @Override // com.kwai.network.a.jn
    public long g() {
        d0.a aVar = this.b;
        if (aVar != null) {
            return aVar.g();
        }
        return 0L;
    }

    @Override // com.kwai.network.a.jn
    public void release() {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.release();
        }
    }

    @Override // com.kwai.network.a.jn
    public void start() {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.start();
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(long j) {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.a(j);
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull Surface surface) {
        d0.a aVar = this.b;
        if (aVar != null) {
            aVar.a(surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(jn.e eVar, d0.a aVar) {
        eVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(jn.f fVar, d0.a aVar, int i, int i2, int i3, int i4) {
        fVar.a(this, i, i2);
    }

    @Override // com.kwai.network.a.jn
    public boolean a() {
        d0.a aVar = this.b;
        if (aVar != null) {
            return aVar.a();
        }
        return false;
    }

    private /* synthetic */ void a(jn.a aVar, d0.a aVar2, int i) {
        ((lk) aVar).getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(jn.b bVar, d0.a aVar) {
        mk mkVar = (mk) bVar;
        mkVar.c++;
        zk zkVar = mkVar.a;
        if (zkVar != null) {
            zkVar.a(4);
        }
        if (mkVar.b) {
            a(0L);
            start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(jn.c cVar, d0.a aVar, int i, int i2) {
        ((nk) cVar).getClass();
        return false;
    }

    private /* synthetic */ boolean a(jn.d dVar, d0.a aVar, int i, int i2) {
        ((pk) dVar).getClass();
        return false;
    }

    @Override // com.kwai.network.a.jn
    public void a(String str, String str2) {
        d0.a aVar = this.b;
        if (aVar != null) {
            try {
                l.a aVar2 = new l.a();
                aVar2.b = str;
                aVar2.c = str2;
                aVar2.a = !TextUtils.isEmpty(str2) ? l.b.MANIFEST : l.b.URL;
                ((qr) aVar).f = new l(aVar2);
            } catch (IOException e) {
                nd.d(e);
                nd.c("RiaidMediaPlayerServiceImpl", "setDataSource IOException, reason " + e);
            }
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull final jn.a aVar) {
        d0.a aVar2 = this.b;
        if (aVar2 != null) {
            ((qr) aVar2).i = new d0.a.InterfaceC0335a() { // from class: com.kwai.network.a.O0o0OŮO0o0OࢎŮ
            };
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull final jn.b bVar) {
        d0.a aVar = this.b;
        if (aVar != null) {
            ((qr) aVar).h = new d0.a.b() { // from class: com.kwai.network.a.O0oo0ŴO0oo0ဉŴ
                @Override // com.kwai.network.a.d0.a.b
                public final void a(d0.a aVar2) {
                    this.f13157oOooOoOooO.a(bVar, aVar2);
                }
            };
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull final jn.c cVar) {
        d0.a aVar = this.b;
        if (aVar != null) {
            ((qr) aVar).l = new d0.a.c() { // from class: com.kwai.network.a.O0oOoųO0oOoৈų
                @Override // com.kwai.network.a.d0.a.c
                public final boolean a(d0.a aVar2, int i, int i2) {
                    return this.f13155oOooOoOooO.a(cVar, aVar2, i, i2);
                }
            };
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull final jn.d dVar) {
        d0.a aVar = this.b;
        if (aVar != null) {
            ((qr) aVar).m = new d0.a.d() { // from class: com.kwai.network.a.O0oOOŲO0oOOࢲŲ
            };
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull final jn.e eVar) {
        d0.a aVar = this.b;
        if (aVar != null) {
            ((qr) aVar).g = new d0.a.e() { // from class: com.kwai.network.a.O0oO0űO0oO0ƙű
                @Override // com.kwai.network.a.d0.a.e
                public final void a(d0.a aVar2) {
                    this.f13151oOooOoOooO.a(eVar, aVar2);
                }
            };
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull final jn.f fVar) {
        d0.a aVar = this.b;
        if (aVar != null) {
            ((qr) aVar).k = new d0.a.g() { // from class: com.kwai.network.a.O0o0oůO0o0oͻů
                @Override // com.kwai.network.a.d0.a.g
                public final void a(d0.a aVar2, int i, int i2, int i3, int i4) {
                    this.f13149oOooOoOooO.a(fVar, aVar2, i, i2, i3, i4);
                }
            };
        }
    }

    @Override // com.kwai.network.a.jn
    public void a(@NonNull jn.g gVar) {
        d0.a aVar = this.b;
        if (aVar != null) {
            ((qr) aVar).n = new a(this, gVar);
        }
    }
}
