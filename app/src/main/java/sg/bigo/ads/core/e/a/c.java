package sg.bigo.ads.core.e.a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.ads.api.core.r;
import sg.bigo.ads.core.e.b;

/* loaded from: classes7.dex */
public abstract class c {

    @NonNull
    private final Map<String, String> a;
    protected r f;
    protected f g;
    public CopyOnWriteArrayList<e> l;
    public CopyOnWriteArrayList<e> m;
    public CopyOnWriteArrayList<e> n;
    public CopyOnWriteArrayList<e> o;
    private int p;
    public long h = 0;
    public long i = 0;
    public long j = 0;
    public long k = 0;
    public CopyOnWriteArrayList<e> b = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<e> c = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<e> d = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<e> e = new CopyOnWriteArrayList<>();

    /* renamed from: sg.bigo.ads.core.e.a.c$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ e b;

        public AnonymousClass1(Context context, e eVar) {
            context = context;
            eVar = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.a(c.this, context, "impl_track", eVar);
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.c$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ e b;

        public AnonymousClass2(Context context, e eVar) {
            context = context;
            eVar = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.a(c.this, context, "click_track", eVar);
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.c$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ e b;

        public AnonymousClass3(Context context, e eVar) {
            context = context;
            eVar = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.a(c.this, context, "nurl_track", eVar);
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.c$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ e b;

        public AnonymousClass4(Context context, e eVar) {
            context = context;
            eVar = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.a(c.this, context, "lurl_track", eVar);
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.c$5 */
    public class AnonymousClass5 implements b.a {
        final /* synthetic */ e a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;

        public AnonymousClass5(e eVar, String str, boolean z) {
            eVar = eVar;
            str = str;
            z = z;
        }

        @Override // sg.bigo.ads.core.e.b.a
        public final void a() {
            e eVar = eVar;
            if (eVar.d == 1) {
                c.a(c.this, str, eVar, true);
            }
            d.a().b(c.this.g);
        }

        @Override // sg.bigo.ads.core.e.b.a
        public final void b() {
            c.a(c.this, str, eVar, z);
            d.a().b(c.this.g);
        }

        @Override // sg.bigo.ads.core.e.b.a
        public final boolean a(int i) {
            return c.this.f.a(i);
        }
    }

    /* renamed from: sg.bigo.ads.core.e.a.c$6 */
    public class AnonymousClass6 extends sg.bigo.ads.core.h.d {
        final /* synthetic */ WebView a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        public AnonymousClass6(WebView webView, String str, String str2) {
            webView = webView;
            str = str;
            str = str2;
        }

        @Override // sg.bigo.ads.core.h.d
        public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
            webView.destroy();
        }

        @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            c.this.a(str, "success", new sg.bigo.ads.common.u.b.d(str), str);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }
    }

    public c(r rVar) {
        this.f = rVar;
        HashMap map = new HashMap();
        this.a = map;
        this.g = new f(this.f, map);
    }

    public final void a(int i) {
        this.p = i;
        f fVar = this.g;
        if (fVar != null) {
            fVar.r = i;
        }
    }

    public final void b(Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f.a;
        Iterator<e> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.h = jCurrentTimeMillis;
            this.l = new CopyOnWriteArrayList<>();
            Iterator<e> it2 = this.b.iterator();
            while (it2.hasNext()) {
                e next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.l.add(next);
                    }
                }
            }
            if (this.l.size() > 0) {
                f fVar = this.g;
                fVar.s = this.l;
                fVar.j = jCurrentTimeMillis;
                fVar.i = 0;
                d.a().a(this.g);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdImpression not need retry");
        }
        Iterator<e> it3 = this.b.iterator();
        while (it3.hasNext()) {
            e next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a(context, "impl_track", next2, z2);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.1
                        final /* synthetic */ Context a;
                        final /* synthetic */ e b;

                        public AnonymousClass1(Context context2, e next22) {
                            context = context2;
                            eVar = next22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            c.a(c.this, context, "impl_track", eVar);
                        }
                    });
                }
            }
        }
    }

    public final void c(Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f.a;
        Iterator<e> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.i = jCurrentTimeMillis;
            this.m = new CopyOnWriteArrayList<>();
            Iterator<e> it2 = this.c.iterator();
            while (it2.hasNext()) {
                e next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.m.add(next);
                    }
                }
            }
            if (this.m.size() > 0) {
                f fVar = this.g;
                fVar.t = this.m;
                fVar.l = jCurrentTimeMillis;
                fVar.k = 0;
                d.a().a(this.g);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdClick not need retry");
        }
        Iterator<e> it3 = this.c.iterator();
        while (it3.hasNext()) {
            e next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a(context, "click_track", next2, z2);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.2
                        final /* synthetic */ Context a;
                        final /* synthetic */ e b;

                        public AnonymousClass2(Context context2, e next22) {
                            context = context2;
                            eVar = next22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            c.a(c.this, context, "click_track", eVar);
                        }
                    });
                }
            }
        }
    }

    public final void d(Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f.a;
        Iterator<e> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.j = jCurrentTimeMillis;
            this.n = new CopyOnWriteArrayList<>();
            Iterator<e> it2 = this.d.iterator();
            while (it2.hasNext()) {
                e next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.n.add(next);
                    }
                }
            }
            if (this.n.size() > 0) {
                f fVar = this.g;
                fVar.u = this.n;
                fVar.n = jCurrentTimeMillis;
                fVar.m = 0;
                d.a().a(this.g);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdNUrl not need retry");
        }
        Iterator<e> it3 = this.d.iterator();
        while (it3.hasNext()) {
            e next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a(context, "nurl_track", next2, z2);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.3
                        final /* synthetic */ Context a;
                        final /* synthetic */ e b;

                        public AnonymousClass3(Context context2, e next22) {
                            context = context2;
                            eVar = next22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            c.a(c.this, context, "nurl_track", eVar);
                        }
                    });
                }
            }
        }
    }

    public final void e(Context context, boolean z) {
        if (sg.bigo.ads.common.x.a.q()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f.a;
        Iterator<e> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        if (z2) {
            this.k = jCurrentTimeMillis;
            this.o = new CopyOnWriteArrayList<>();
            Iterator<e> it2 = this.e.iterator();
            while (it2.hasNext()) {
                e next = it2.next();
                if (!z || next.a()) {
                    if (next.c()) {
                        this.o.add(next);
                    }
                }
            }
            if (this.o.size() > 0) {
                f fVar = this.g;
                fVar.v = this.o;
                fVar.p = jCurrentTimeMillis;
                fVar.o = 0;
                d.a().a(this.g);
            }
        } else {
            sg.bigo.ads.common.t.a.a(0, 3, "AdTracker", "trackThirdLUrl not need retry");
        }
        Iterator<e> it3 = this.e.iterator();
        while (it3.hasNext()) {
            e next2 = it3.next();
            if (!z || next2.a()) {
                if (next2.c()) {
                    a(context, "lurl_track", next2, z2);
                } else {
                    sg.bigo.ads.common.n.d.a(2, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.4
                        final /* synthetic */ Context a;
                        final /* synthetic */ e b;

                        public AnonymousClass4(Context context2, e next22) {
                            context = context2;
                            eVar = next22;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            c.a(c.this, context, "lurl_track", eVar);
                        }
                    });
                }
            }
        }
    }

    public final void a(Context context, String str, String str2, String str3) {
        h hVarA = h.a(this.a, this.f, this.p, str, str2, str3);
        hVarA.a(context, hVarA.a);
    }

    public final void b(@NonNull String str, @NonNull String str2) {
        Iterator<e> it = this.b.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.c()) {
                next.a(str, str2);
            }
        }
        Iterator<e> it2 = this.c.iterator();
        while (it2.hasNext()) {
            e next2 = it2.next();
            if (next2.c()) {
                next2.a(str, str2);
            }
        }
        Iterator<e> it3 = this.d.iterator();
        while (it3.hasNext()) {
            e next3 = it3.next();
            if (next3.c()) {
                next3.a(str, str2);
            }
        }
        Iterator<e> it4 = this.e.iterator();
        while (it4.hasNext()) {
            e next4 = it4.next();
            if (next4.c()) {
                next4.a(str, str2);
            }
        }
    }

    private void a(Context context, String str, e eVar, boolean z) {
        String str2 = eVar.b;
        sg.bigo.ads.common.u.a aVarD = eVar.d();
        int i = eVar.c;
        eVar.a();
        sg.bigo.ads.core.e.b.a(context, i, str, aVarD, str2, this.p, this.a, new b.a() { // from class: sg.bigo.ads.core.e.a.c.5
            final /* synthetic */ e a;
            final /* synthetic */ String b;
            final /* synthetic */ boolean c;

            public AnonymousClass5(e eVar2, String str3, boolean z2) {
                eVar = eVar2;
                str = str3;
                z = z2;
            }

            @Override // sg.bigo.ads.core.e.b.a
            public final void a() {
                e eVar2 = eVar;
                if (eVar2.d == 1) {
                    c.a(c.this, str, eVar2, true);
                }
                d.a().b(c.this.g);
            }

            @Override // sg.bigo.ads.core.e.b.a
            public final void b() {
                c.a(c.this, str, eVar, z);
                d.a().b(c.this.g);
            }

            @Override // sg.bigo.ads.core.e.b.a
            public final boolean a(int i2) {
                return c.this.f.a(i2);
            }
        });
    }

    public final void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.a.put(str, str2);
    }

    public final void a(String str, String str2, sg.bigo.ads.common.u.a aVar, String str3) {
        HashMap map = new HashMap(this.a);
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        map.put("action", str);
        map.put("track_url", aVar.a());
        map.put("domain_front", aVar.e() ? aVar.d() : "");
        map.put("track_name", str3);
        map.put("states", str2);
        map.put("retry", "0");
        map.put("out_ad", String.valueOf(this.p));
        if ("impl_track".equals(str)) {
            sg.bigo.ads.core.d.b.a(map);
        } else if ("click_track".equals(str)) {
            sg.bigo.ads.core.d.b.b(map);
        }
    }

    public static /* synthetic */ void a(c cVar, Context context, String str, e eVar) {
        String strA = eVar.d().a();
        String str2 = eVar.b;
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if ("sizmek".equals(str2)) {
            strA = strA.replaceAll("\\?", "%3f");
        }
        cVar.a(str, "start", new sg.bigo.ads.common.u.b.d(strA), str2);
        sg.bigo.ads.core.h.e eVarA = sg.bigo.ads.core.h.e.a(context);
        if (eVarA != null) {
            eVarA.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.core.e.a.c.6
                final /* synthetic */ WebView a;
                final /* synthetic */ String b;
                final /* synthetic */ String c;

                public AnonymousClass6(WebView eVarA2, String str3, String str22) {
                    webView = eVarA2;
                    str = str3;
                    str = str22;
                }

                @Override // sg.bigo.ads.core.h.d
                public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                    webView.destroy();
                }

                @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str3) {
                    super.onPageFinished(webView, str3);
                    c.this.a(str, "success", new sg.bigo.ads.common.u.b.d(str3), str);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str3) {
                    return false;
                }
            });
            try {
                int i = eVar.a;
                if (i == 1) {
                    eVarA2.loadUrl(strA);
                } else if (i == 2) {
                    eVarA2.loadData(strA, "text/html", "UTF-8");
                }
            } catch (Exception e) {
                sg.bigo.ads.core.d.b.a(3002, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_WINDOW_LOUDNESS, e.getMessage());
            }
        }
    }

    public static /* synthetic */ void a(c cVar, String str, e eVar, boolean z) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList;
        CopyOnWriteArrayList<e> copyOnWriteArrayList2;
        CopyOnWriteArrayList<e> copyOnWriteArrayList3;
        CopyOnWriteArrayList<e> copyOnWriteArrayList4;
        if ("impl_track".equals(str)) {
            if (!z || (copyOnWriteArrayList4 = cVar.l) == null) {
                return;
            }
            copyOnWriteArrayList4.remove(eVar);
            return;
        }
        if ("click_track".equals(str)) {
            if (!z || (copyOnWriteArrayList3 = cVar.m) == null) {
                return;
            }
            copyOnWriteArrayList3.remove(eVar);
            return;
        }
        if ("nurl_track".equals(str)) {
            if (!z || (copyOnWriteArrayList2 = cVar.n) == null) {
                return;
            }
            copyOnWriteArrayList2.remove(eVar);
            return;
        }
        if ("lurl_track".equals(str) && z && (copyOnWriteArrayList = cVar.o) != null) {
            copyOnWriteArrayList.remove(eVar);
        }
    }
}
