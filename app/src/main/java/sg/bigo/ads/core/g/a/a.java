package sg.bigo.ads.core.g.a;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.utils.u;
import sg.bigo.ads.core.g.a.b;
import sg.bigo.ads.core.g.f;

/* loaded from: classes7.dex */
public final class a implements sg.bigo.ads.core.g.a {
    final ViewGroup a;

    @NonNull
    public b b;
    public InterfaceC0835a c;
    private final b.a d = new b.a() { // from class: sg.bigo.ads.core.g.a.a.1
        @Override // sg.bigo.ads.core.g.a.b.a
        public final void a() {
            InterfaceC0835a interfaceC0835a = a.this.c;
            if (interfaceC0835a != null) {
                interfaceC0835a.a();
            }
            b bVarB = a.this.b();
            u.a(bVarB, a.this.a, null, -1);
            bVarB.setVPAIDEvenListener(a.this.b.getVPAIDEvenListener());
            bVarB.setLayoutParams(a.this.b.getLayoutParams());
            u.b(a.this.b);
            a.this.b = bVarB;
        }
    };
    private final Context e;
    private final String f;
    private final int g;
    private final int h;
    private final f i;
    private final String j;
    private final int k;
    private sg.bigo.ads.api.core.u l;

    /* renamed from: sg.bigo.ads.core.g.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0835a {
        void a();
    }

    public a(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull String str, int i, int i2, @NonNull f fVar, @Nullable String str2, int i3, sg.bigo.ads.api.core.u uVar) {
        this.e = context;
        this.a = viewGroup;
        this.f = str;
        this.g = i;
        this.h = i2;
        this.i = fVar;
        this.j = str2;
        this.k = i3;
        this.l = uVar;
        b bVarB = b();
        this.b = bVarB;
        u.a(bVarB, viewGroup, null, 0);
    }

    @Override // sg.bigo.ads.api.c.a
    public final void a() {
        this.b.a("window.vpaidwrapper.pauseAd()");
    }

    public final b b() {
        b bVar = new b(this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        bVar.setOnRenderProcessGoneListener(this.d);
        return bVar;
    }
}
