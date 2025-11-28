package sg.bigo.ads.ad;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.ad.a;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.api.AdBid;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.common.f.b;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.landing.LandingPageStyleConfig;
import sg.bigo.ads.core.e.a.e;

/* loaded from: classes8.dex */
public abstract class c<T extends Ad, U extends sg.bigo.ads.api.core.c> extends sg.bigo.ads.api.b.a<T, U> implements b.a {
    private AdBid A;
    private final Set<String> B;
    private final Set<String> C;
    private final Map<String, Object> D;

    @Nullable
    protected AdInteractionListener a;

    @NonNull
    public g b;

    @Nullable
    protected View c;

    @NonNull
    public sg.bigo.ads.core.e.a.b d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    protected long k;
    public long l;
    public sg.bigo.ads.controller.landing.a m;
    protected int n;
    protected int o;
    public int p;
    protected boolean q;
    public int r;
    public long s;
    public long t;

    @Nullable
    public WeakReference<a> u;
    public boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private long z;

    /* renamed from: sg.bigo.ads.ad.c$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.C();
            c.this.destroyInMainThread();
        }
    }

    public interface a {
        LandingPageStyleConfig a(Context context, String str, int i, boolean z);

        boolean a();
    }

    public c(@NonNull g gVar) {
        super(gVar.c);
        this.e = false;
        this.w = false;
        this.f = false;
        this.x = false;
        this.g = false;
        this.y = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.B = new HashSet();
        this.C = new HashSet();
        this.q = false;
        this.r = -1;
        this.s = 0L;
        this.t = 0L;
        this.D = new HashMap();
        this.v = true;
        this.b = gVar;
        x();
        y();
        this.S = new sg.bigo.ads.common.v.a();
    }

    private long A() {
        if (this.b.a.O() != null) {
            return r0.b();
        }
        return 0L;
    }

    public void C() {
        try {
            sg.bigo.ads.controller.landing.a aVar = this.m;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Throwable unused) {
        }
    }

    private void x() {
        sg.bigo.ads.api.core.c cVar = this.b.a;
        r rVarM = i.a.m();
        c.f[] fVarArrC = cVar.C();
        e[] eVarArr = new e[0];
        if (fVarArrC != null && fVarArrC.length > 0) {
            eVarArr = new e[fVarArrC.length];
            for (int i = 0; i < fVarArrC.length; i++) {
                eVarArr[i] = new e(fVarArrC[i].a(), this.b.d);
            }
        }
        c.f[] fVarArrD = cVar.D();
        e[] eVarArr2 = new e[0];
        if (fVarArrD != null && fVarArrD.length > 0) {
            eVarArr2 = new e[fVarArrD.length];
            for (int i2 = 0; i2 < fVarArrD.length; i2++) {
                eVarArr2[i2] = new e(fVarArrD[i2].a(), this.b.d);
            }
        }
        c.f[] fVarArrE = cVar.E();
        e[] eVarArr3 = new e[0];
        if (fVarArrE != null && fVarArrE.length > 0) {
            eVarArr3 = new e[fVarArrE.length];
            for (int i3 = 0; i3 < fVarArrE.length; i3++) {
                eVarArr3[i3] = new e(fVarArrE[i3].a(), this.b.d);
            }
        }
        c.f[] fVarArrF = cVar.F();
        e[] eVarArr4 = new e[0];
        if (fVarArrF != null && fVarArrF.length > 0) {
            eVarArr4 = new e[fVarArrF.length];
            for (int i4 = 0; i4 < fVarArrF.length; i4++) {
                eVarArr4[i4] = new e(fVarArrF[i4].a(), this.b.d);
            }
        }
        sg.bigo.ads.core.e.a.b bVarA = a(rVarM, eVarArr, eVarArr2, eVarArr3, eVarArr4);
        this.d = bVarA;
        bVarA.b("express_id", cVar.ab());
    }

    private void y() {
        this.e = false;
        this.w = false;
        this.f = false;
        this.x = false;
        this.g = false;
        this.y = false;
        this.h = false;
        this.i = false;
        this.k = 0L;
        this.l = 0L;
        this.A = null;
        this.j = false;
        this.V = 0;
    }

    private int z() {
        c.a aVarO = this.b.a.O();
        if (aVarO != null) {
            return aVarO.a();
        }
        return 0;
    }

    @NonNull
    public sg.bigo.ads.core.e.a.b a(r rVar, e[] eVarArr, e[] eVarArr2, e[] eVarArr3, e[] eVarArr4) {
        return new sg.bigo.ads.core.e.a.b(rVar, eVarArr, eVarArr2, eVarArr3, eVarArr4, sg.bigo.ads.core.d.b.c(this.b.a, this));
    }

    public void a_() {
        if (isExpired() || this.i) {
            b(2000, 2, this.i ? "The ad is destroyed" : "The ad is expired");
            return;
        }
        if (this.y) {
            return;
        }
        this.y = true;
        this.k = SystemClock.elapsedRealtime();
        h();
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdImpression();
        }
    }

    @NonNull
    public <ValueType> ValueType b(String str, ValueType valuetype) {
        ValueType valuetype2 = (ValueType) this.D.get(str);
        return valuetype2 != null ? valuetype2 : valuetype;
    }

    @Override // sg.bigo.ads.api.b.a
    public final void c() {
        if (this.e) {
            return;
        }
        this.e = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.l = jElapsedRealtime;
        sg.bigo.ads.api.b.a aVar = this.U;
        if (aVar instanceof c) {
            ((c) aVar).l = jElapsedRealtime;
        }
        if (this.b.a.ah()) {
            return;
        }
        d(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        if (this.b.a.N().k() == 1) {
            s();
        }
        if (this.b.a.N().c() == 2) {
            sg.bigo.ads.a.c.a(this.b.e);
        }
        sg.bigo.ads.common.f.b.a(this);
    }

    @Override // sg.bigo.ads.api.b.a
    public final String d() {
        return f().H();
    }

    @Override // sg.bigo.ads.api.Ad
    @CallSuper
    public final void destroy() {
        this.i = true;
        if (sg.bigo.ads.common.n.d.b()) {
            C();
            destroyInMainThread();
        } else {
            sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.ad.c.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.this.C();
                    c.this.destroyInMainThread();
                }
            });
        }
        if (this.j) {
            sg.bigo.ads.common.form.a.a(f().hashCode(), 4);
        }
        sg.bigo.ads.common.form.a.b(f().hashCode());
        setAdInteractionListener(null);
        sg.bigo.ads.common.f.b.b(this);
    }

    @MainThread
    public void destroyInMainThread() {
    }

    @Override // sg.bigo.ads.api.b.a
    public final long e() {
        return f().a();
    }

    @Override // sg.bigo.ads.api.b.a
    @NonNull
    public U f() {
        return (U) this.b.a;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public AdBid getBid() {
        if (this.A == null) {
            g gVar = this.b;
            sg.bigo.ads.api.core.c cVar = gVar.a;
            this.A = cVar.ak() ? new a.C0745a(gVar, cVar, this.d) : null;
        }
        return this.A;
    }

    @Override // sg.bigo.ads.api.Ad
    @Nullable
    public String getExtraInfo(String str) {
        g gVar = this.b;
        sg.bigo.ads.api.core.c cVar = gVar != null ? gVar.a : null;
        return cVar != null ? cVar.b(str) : "";
    }

    public void h() {
        int i;
        l();
        int i2 = this.T;
        int i3 = sg.bigo.ads.common.v.a.e;
        if (i2 != i3) {
            sg.bigo.ads.common.v.a aVar = this.S;
            View view = this.c;
            if (aVar.g == i3) {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 4 - start activity from background");
                i = sg.bigo.ads.common.v.a.e;
            } else if (sg.bigo.ads.common.v.a.a(view)) {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 5 - Lock screen");
                i = sg.bigo.ads.common.v.a.f;
            } else if (sg.bigo.ads.common.v.a.b(view)) {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 3 - Float window");
                i = sg.bigo.ads.common.v.a.d;
            } else {
                sg.bigo.ads.common.t.a.a(0, 4, "OutAppChecker", "Out app status: 1 - not outside app");
                i = sg.bigo.ads.common.v.a.b;
            }
            this.T = i;
        }
        this.d.a(this.T);
        this.d.a(this.b.e, false);
        if (a("06002010")) {
            sg.bigo.ads.core.d.b.a(this.b.e, this, (String) b("show_proportion", ""), i(), ((Integer) b("render_style", 0)).intValue(), u(), ((Long) b("attach_render_cost", -1L)).longValue(), SystemClock.elapsedRealtime() - this.l, ((Integer) b("icon_sta", -1)).intValue(), ((Integer) b("img_sta", -1)).intValue(), ((Integer) b("vid_sta", -1)).intValue());
        }
        if (this.b.a.N().k() == 0) {
            s();
        }
    }

    public String i() {
        if (this.c == null) {
            return "";
        }
        return this.c.getWidth() + TextureRenderKeys.KEY_IS_X + this.c.getHeight();
    }

    @Override // sg.bigo.ads.api.Ad
    public boolean isExpired() {
        return this.b.a.J();
    }

    public final void j() {
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdOpened();
        }
    }

    @CallSuper
    public void k() {
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClosed();
        }
        this.h = true;
    }

    public void l() {
        d("impression");
    }

    public void m() {
        d("clicked");
    }

    public boolean n() {
        return this.y;
    }

    public final int o() {
        return this.b.b.b();
    }

    public final int p() {
        return this.b.a.w();
    }

    public final int q() {
        if (this.t != f().y()) {
            return -1;
        }
        return this.r;
    }

    public final long r() {
        if (this.t != f().y()) {
            return 0L;
        }
        return this.s;
    }

    public void s() {
        if (this.b.a.N().f() > 0) {
            sg.bigo.ads.controller.landing.a aVar = new sg.bigo.ads.controller.landing.a(this.b.a);
            this.m = aVar;
            Context context = this.b.e;
            String strA = aVar.b.a();
            String strJ = aVar.b.j();
            int iC = aVar.b.c();
            int i = aVar.c;
            if (((i == 4 || i == 5) && TextUtils.isEmpty(strJ)) || sg.bigo.ads.core.landing.a.a(strA) || TextUtils.isEmpty(strA) || !strA.startsWith(ProxyConfig.MATCH_HTTP)) {
                return;
            }
            if (iC == 0 || iC == 2) {
                sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.controller.landing.a.4
                    final /* synthetic */ String a;
                    final /* synthetic */ Context b;
                    final /* synthetic */ int c;
                    final /* synthetic */ InterfaceC0828a d;
                    final /* synthetic */ String e;

                    public AnonymousClass4(String strA2, Context context2, int iC2, InterfaceC0828a interfaceC0828a, String strJ2) {
                        str = strA2;
                        context = context2;
                        i = iC2;
                        interfaceC0828a = interfaceC0828a;
                        str = strJ2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar2 = a.this;
                        int i2 = aVar2.c;
                        if (i2 != 1) {
                            if (i2 == 4 || i2 == 5) {
                                a.a(aVar2, context, str, i, interfaceC0828a);
                                return;
                            }
                            return;
                        }
                        Uri uri = Uri.parse(str);
                        a.a(a.this, context, uri.getScheme() + "://" + uri.getHost(), i, interfaceC0828a);
                    }
                });
            }
        }
    }

    @Override // sg.bigo.ads.api.Ad, sg.bigo.ads.api.IconAds
    @CallSuper
    public void setAdInteractionListener(AdInteractionListener adInteractionListener) {
        this.a = adInteractionListener;
    }

    public final void t() {
        if (this.x) {
            return;
        }
        this.x = true;
        this.z = SystemClock.elapsedRealtime();
    }

    public final long u() {
        if (this.z == 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.z;
    }

    public final boolean v() {
        WeakReference<a> weakReference = this.u;
        return (weakReference == null || weakReference.get() == null || !this.u.get().a()) ? false : true;
    }

    private void d(String str) {
        if (this.B.contains(str)) {
            sg.bigo.ads.common.t.a.a(0, 3, "Ad", "ignore callback action, action = ".concat(String.valueOf(str)));
            return;
        }
        sg.bigo.ads.api.core.c cVarF = f();
        Map<String, Object> mapA = sg.bigo.ads.core.b.a.a(str, this.b.b, this.R, cVarF, Integer.valueOf(cVarF.aj()), null, null, this);
        str.getClass();
        if (str.equals("impression") || str.equals("clicked")) {
            mapA.put("ad_size", i());
            mapA.put("show_proportion", b("show_proportion", ""));
            mapA.put("render_style", b("render_style", 0));
        }
        sg.bigo.ads.core.b.b.a().a(str, mapA);
    }

    public void a() {
        x();
        y();
    }

    @Override // sg.bigo.ads.api.b.a
    public final void b() {
        if (this.w) {
            return;
        }
        this.w = true;
        this.b.c.g.b();
        if (a("06002008")) {
            sg.bigo.ads.core.d.b.a(this, ((Boolean) b("is_cache", Boolean.FALSE)).booleanValue());
        }
    }

    public final void c(String str) {
        if (q.a((CharSequence) str)) {
            return;
        }
        this.C.add(str);
    }

    private void c(sg.bigo.ads.common.i iVar, int i, int i2, sg.bigo.ads.api.core.e eVar) {
        long jElapsedRealtime = this.k > 0 ? SystemClock.elapsedRealtime() - this.k : 0L;
        String strB = iVar != null ? iVar.b() : "";
        String strA = iVar != null ? iVar.a() : "";
        if (a("06002011")) {
            g gVar = this.b;
            Context context = gVar.e;
            sg.bigo.ads.api.core.c cVar = gVar.a;
            String strI = i();
            int i3 = eVar.a;
            int i4 = eVar.g;
            int i5 = this.n + 1;
            this.n = i5;
            int i6 = this.o + 1;
            this.o = i6;
            sg.bigo.ads.core.d.b.a(context, cVar, strI, strB, strA, i, i2, i3, i4, jElapsedRealtime, i5, i6, this);
        }
    }

    @Override // sg.bigo.ads.api.b.a
    public final void a(int i, int i2, String str) {
        if (this.f) {
            return;
        }
        this.f = true;
        this.b.c.g.b();
        if (!this.b.a.ah() && a("06002008")) {
            sg.bigo.ads.core.d.b.a(this, i, i2, str);
        }
    }

    @CallSuper
    public final void b(int i, int i2, String str) {
        sg.bigo.ads.common.t.a.a(2, 5, "", "onAdError: (" + i + " subCode:" + i2 + ") " + str);
        AdError adError = new AdError(i, i2, str);
        sg.bigo.ads.core.d.b.a(this.b.a, adError, n());
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdError(adError);
        }
    }

    @CallSuper
    public final void a(int i, String str) {
        b(i, 0, str);
    }

    public final void b(String str) {
        if (q.a((CharSequence) str)) {
            return;
        }
        this.B.add(str);
    }

    @Override // sg.bigo.ads.common.f.b.a
    public final void a(Activity activity) {
        Intent intent;
        if (activity != null && (activity instanceof AdActivity) && (intent = activity.getIntent()) != null && intent.getIntExtra("ad_identifier", -1) == hashCode() && intent.getBooleanExtra("create_error_flag", false)) {
            String stringExtra = intent.getStringExtra("create_error_msg");
            b(2005, 0, "Activity create error");
            sg.bigo.ads.core.d.b.a(f(), 3000, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_MAX_GAIN, stringExtra);
        }
    }

    private void b(@Nullable sg.bigo.ads.common.i iVar, int i, int i2, @NonNull sg.bigo.ads.api.core.e eVar) {
        this.p = i;
        if (!this.g && !this.i) {
            this.g = true;
            a(iVar != null ? iVar.b : null, i, i2, eVar);
        }
        c(iVar, i, i2, eVar);
        AdInteractionListener adInteractionListener = this.a;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }

    @CallSuper
    public void a(@Nullable Point point, int i, int i2, @NonNull sg.bigo.ads.api.core.e eVar) {
        int i3;
        int i4;
        int width;
        int height;
        m();
        this.d.b("action_type", String.valueOf(eVar.a));
        sg.bigo.ads.core.e.a.b bVar = this.d;
        boolean zA = false;
        if (point != null) {
            i4 = point.x;
            i3 = point.y;
        } else {
            i3 = 0;
            i4 = 0;
        }
        View view = this.c;
        if (view != null) {
            width = view.getWidth();
            height = this.c.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        bVar.b("click_prop", q.e(q.a("{'x':%d,'y':%d,'ad_w':%d,'ad_h':%d,'x_r':%s,'y_r':%s,'mode':'%s'}", Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(width), Integer.valueOf(height), Float.valueOf(width > 0 ? new BigDecimal(i4 / width).setScale(3, 4).floatValue() : 0.0f), Float.valueOf(height > 0 ? new BigDecimal(i3 / height).setScale(3, 4).floatValue() : 0.0f), (i2 == 1 || i2 == 2) ? DevicePublicKeyStringDef.DIRECT : i2 == 3 ? "confirm" : "unknown")));
        this.d.b("click_source", String.valueOf(i2));
        this.d.b("click_module", String.valueOf(i));
        int i5 = eVar.a;
        if (i5 == 1) {
            zA = this.b.a.a(4);
        } else if (i5 == 4) {
            zA = this.b.a.a(8);
        }
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.b.1
            final /* synthetic */ Context a;
            final /* synthetic */ boolean b;

            public AnonymousClass1(Context context, boolean zA2) {
                context = context;
                z = zA2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.c(context, z);
            }
        });
        sg.bigo.ads.core.d.b.a(this.b.a, 1, eVar, this);
    }

    public final synchronized void a(String str, Object obj) {
        this.D.put(str, obj);
    }

    public void a(sg.bigo.ads.api.b.a aVar) {
        this.U = aVar;
        if (aVar != null) {
            HashMap map = new HashMap();
            sg.bigo.ads.core.d.b.a((Map<String, String>) map, (sg.bigo.ads.api.b.a) this, false);
            this.d.a(map);
        }
    }

    @CallSuper
    public void a(@NonNull d.a<T> aVar) {
    }

    public final void a(@Nullable sg.bigo.ads.common.i iVar, int i, int i2, @NonNull sg.bigo.ads.api.core.e eVar) {
        if (isExpired() || this.i) {
            b(2000, 3, this.i ? "The ad is destroyed" : "The ad is expired");
        } else if (z() != 2 || (n() && SystemClock.elapsedRealtime() - this.k >= A())) {
            b(iVar, i, i2, eVar);
        }
    }

    public final void a(@Nullable sg.bigo.ads.common.i iVar, @NonNull sg.bigo.ads.api.core.e eVar) {
        a(iVar, 0, 1, eVar);
    }

    public final boolean a(String str) {
        return !this.C.contains(str);
    }

    public static boolean a(c cVar) {
        return cVar == null || cVar.i;
    }
}
