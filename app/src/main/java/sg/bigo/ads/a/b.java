package sg.bigo.ads.a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsSession;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import sg.bigo.ads.a.a;
import sg.bigo.ads.a.a.a;
import sg.bigo.ads.a.a.b;
import sg.bigo.ads.common.n.d;

/* loaded from: classes8.dex */
final class b implements a.InterfaceC0744a {
    private static final b c = new b();
    final sg.bigo.ads.a.a.a a = new sg.bigo.ads.a.a.a();
    private final int d = 300000;
    private final int e = 200;
    final Set<String> b = new LinkedHashSet();
    private final HashMap<String, Long> f = new HashMap<>();
    private int g = 0;
    private boolean h = false;
    private boolean i = false;
    private boolean j = true;
    private boolean k = false;

    /* renamed from: sg.bigo.ads.a.b$1 */
    public class AnonymousClass1 extends CustomTabsCallback {
        final /* synthetic */ a.c a;

        public AnonymousClass1(a.c cVar) {
            cVar2 = cVar;
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onNavigationEvent(int i, Bundle bundle) {
            super.onNavigationEvent(i, bundle);
            if (cVar2 == null) {
                return;
            }
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Receive custom tab event: " + b.a(i));
            if (i == 5) {
                cVar2.a();
                return;
            }
            if (i == 1) {
                cVar2.b();
                return;
            }
            if (i == 3) {
                cVar2.d();
                return;
            }
            if (i == 4) {
                cVar2.c();
                return;
            }
            if (i == 2) {
                cVar2.e();
            } else if (i == 6) {
                cVar2.f();
                b.this.a.d = null;
            }
        }
    }

    /* renamed from: sg.bigo.ads.a.b$2 */
    public class AnonymousClass2 implements a.b {
        final /* synthetic */ a.b a;
        final /* synthetic */ String b;

        public AnonymousClass2(a.b bVar, String str) {
            bVar2 = bVar;
            str2 = str;
        }

        @Override // sg.bigo.ads.a.a.a.b
        public final void a(Context context, b.a aVar) {
            a.b bVar = bVar2;
            if (bVar != null) {
                bVar.a(context, str2, 2, aVar == null ? "" : aVar.b);
            }
        }

        @Override // sg.bigo.ads.a.a.a.b
        public final void a(b.a aVar) {
            a.b bVar = bVar2;
            if (bVar == null || aVar == null) {
                return;
            }
            bVar.a(aVar.e, aVar.d, aVar.c);
        }
    }

    /* renamed from: sg.bigo.ads.a.b$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: sg.bigo.ads.a.b$3$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.e();
            }
        }

        public AnonymousClass3(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CustomTabsSession customTabsSessionA;
            Long l = (Long) b.this.f.get(str);
            if (l == null || SystemClock.elapsedRealtime() - l.longValue() > 300000) {
                Uri uri = Uri.parse(str);
                sg.bigo.ads.a.a.a aVar = b.this.a;
                boolean zMayLaunchUrl = (aVar.a == null || (customTabsSessionA = aVar.a()) == null) ? false : customTabsSessionA.mayLaunchUrl(uri, null, null);
                sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Preload url state: " + zMayLaunchUrl + ", url: " + str);
                if (!zMayLaunchUrl) {
                    sg.bigo.ads.core.d.b.a(3002, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_GAIN_SMOOTHING_IN_SECONDS, String.valueOf(str));
                }
                b.this.f.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            } else {
                sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The url that wait for preload has been preloaded before: " + str);
            }
            d.a(2, new Runnable() { // from class: sg.bigo.ads.a.b.3.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.e();
                }
            }, 200L);
        }
    }

    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "Navigation Started";
            case 2:
                return "Navigation Finished";
            case 3:
                return "Navigation Failed";
            case 4:
                return "Navigation Aborted";
            case 5:
                return "Tab Shown";
            case 6:
                return "Tab Hidden";
            default:
                return "Unknown Event";
        }
    }

    @MainThread
    public void e() {
        String next;
        Iterator<String> it;
        if (!this.i) {
            this.k = false;
            return;
        }
        if (!this.k) {
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The task of preload start.");
        }
        try {
            it = this.b.iterator();
        } catch (Exception unused) {
            next = null;
        }
        if (!it.hasNext()) {
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The task of preload stop.");
            this.k = false;
            return;
        }
        this.k = true;
        next = it.next();
        try {
            this.b.remove(next);
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(next)) {
            return;
        }
        d.a(1, new Runnable() { // from class: sg.bigo.ads.a.b.3
            final /* synthetic */ String a;

            /* renamed from: sg.bigo.ads.a.b$3$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.e();
                }
            }

            public AnonymousClass3(String next2) {
                str = next2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CustomTabsSession customTabsSessionA;
                Long l = (Long) b.this.f.get(str);
                if (l == null || SystemClock.elapsedRealtime() - l.longValue() > 300000) {
                    Uri uri = Uri.parse(str);
                    sg.bigo.ads.a.a.a aVar = b.this.a;
                    boolean zMayLaunchUrl = (aVar.a == null || (customTabsSessionA = aVar.a()) == null) ? false : customTabsSessionA.mayLaunchUrl(uri, null, null);
                    sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Preload url state: " + zMayLaunchUrl + ", url: " + str);
                    if (!zMayLaunchUrl) {
                        sg.bigo.ads.core.d.b.a(3002, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_LOUDNESS_STRATEGY_3_GAIN_SMOOTHING_IN_SECONDS, String.valueOf(str));
                    }
                    b.this.f.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                } else {
                    sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "The url that wait for preload has been preloaded before: " + str);
                }
                d.a(2, new Runnable() { // from class: sg.bigo.ads.a.b.3.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.e();
                    }
                }, 200L);
            }
        });
    }

    @Override // sg.bigo.ads.a.a.a.InterfaceC0744a
    public final void c() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs service connected.");
        this.i = true;
        this.h = false;
        b();
    }

    @Override // sg.bigo.ads.a.a.a.InterfaceC0744a
    public final void d() {
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Chrome tabs service disconnected.");
        this.i = false;
        this.h = false;
    }

    @MainThread
    public final void b() {
        if (this.k) {
            return;
        }
        e();
    }

    public static b a() {
        return c;
    }

    public final boolean a(Context context) throws PackageManager.NameNotFoundException {
        String str;
        if (!this.j) {
            sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", "Chrome service is unavailable.");
            return false;
        }
        boolean zBindCustomTabsService = true;
        if (this.i) {
            str = "Chrome service connected";
        } else {
            if (!this.h) {
                this.h = true;
                sg.bigo.ads.a.a.a aVar = this.a;
                aVar.c = this;
                if (aVar.a == null) {
                    b.a aVarA = sg.bigo.ads.a.a.b.a(context);
                    if (aVarA == null || !aVarA.a) {
                        zBindCustomTabsService = false;
                    } else {
                        sg.bigo.ads.a.a.c cVar = new sg.bigo.ads.a.a.c(aVar);
                        aVar.b = cVar;
                        zBindCustomTabsService = CustomTabsClient.bindCustomTabsService(context, aVarA.e, cVar);
                    }
                }
                if (!zBindCustomTabsService) {
                    this.h = false;
                    int i = this.g;
                    this.g = i + 1;
                    if (i < 3) {
                        this.j = false;
                    }
                }
                return zBindCustomTabsService;
            }
            str = "Chrome service connect trying.";
        }
        sg.bigo.ads.common.t.a.a(0, 3, "ChromeTabsStatic", str);
        return true;
    }
}
