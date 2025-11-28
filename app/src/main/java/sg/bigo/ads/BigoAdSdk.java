package sg.bigo.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.ss.ttm.player.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.c;
import sg.bigo.ads.common.m;
import sg.bigo.ads.common.n.d;
import sg.bigo.ads.common.n.e;
import sg.bigo.ads.common.p.h;
import sg.bigo.ads.common.utils.f;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.controller.e.a;
import sg.bigo.ads.controller.e.e;
import sg.bigo.ads.core.player.b;

/* loaded from: classes.dex */
public class BigoAdSdk {
    private static sg.bigo.ads.controller.e.a d;
    private static volatile a e;
    private static final AtomicBoolean a = new AtomicBoolean(false);
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<InitListener> f = new CopyOnWriteArrayList<>();
    private static final List<Pair<String, String>> g = new ArrayList();

    /* renamed from: sg.bigo.ads.BigoAdSdk$1 */
    public static class AnonymousClass1 implements Runnable {
        final /* synthetic */ String a;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BigoAdSdk.a.set(true);
            BigoAdSdk.b.set(false);
            BigoAdSdk.a(str);
            sg.bigo.ads.common.t.a.a(2, 4, "", "Initialized Bigo Ads SDK successfully.");
            Iterator it = BigoAdSdk.f.iterator();
            while (it.hasNext()) {
                InitListener initListener = (InitListener) it.next();
                if (initListener != null) {
                    initListener.onInitialized();
                }
            }
            BigoAdSdk.f.clear();
            if (c.a.a().isEmpty()) {
                return;
            }
            d.a(3, new Runnable() { // from class: sg.bigo.ads.c.2
                @Override // java.lang.Runnable
                public final void run() {
                    sg.bigo.ads.core.d.b.c(a.c());
                    a.b();
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.BigoAdSdk$2 */
    public static class AnonymousClass2 implements Runnable {
        final /* synthetic */ Context b;

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HashMap map = new HashMap();
            map.put(ConsentOptions.GDPR, Integer.valueOf(sg.bigo.ads.common.x.a.m()));
            map.put(ConsentOptions.LGPD, Integer.valueOf(sg.bigo.ads.common.x.a.o()));
            map.put(ConsentOptions.CCPA, Integer.valueOf(sg.bigo.ads.common.x.a.n()));
            map.put(ConsentOptions.COPPA, Integer.valueOf(sg.bigo.ads.common.x.a.p()));
            map.remove(consentOptions);
            int iL = sg.bigo.ads.common.x.a.l();
            sg.bigo.ads.common.t.a.a(2, 5, "", "Revoking user consent...The cached data of user will be deleted now.");
            sg.bigo.ads.core.d.b.b bVar = sg.bigo.ads.core.d.c.a().b;
            if (bVar != null) {
                bVar.c.f();
            }
            sg.bigo.ads.core.b.b.a aVar = sg.bigo.ads.core.b.b.a().a;
            if (aVar != null) {
                aVar.b.g();
            }
            sg.bigo.ads.core.e.a.d dVarA = sg.bigo.ads.core.e.a.d.a();
            dVarA.e = context.getApplicationContext();
            dVarA.b();
            dVarA.a.clear();
            sg.bigo.ads.core.player.b bVarA = sg.bigo.ads.core.player.b.a();
            Context context = context;
            sg.bigo.ads.common.h.b bVar2 = bVarA.g;
            if (bVar2 != null) {
                sg.bigo.ads.common.h.b.b.a();
                bVar2.a.clear();
                bVar2.c.clear();
                bVar2.b.clear();
                bVar2.d.clear();
            }
            List<o> list = bVarA.d;
            if (list != null) {
                list.clear();
            }
            List<o> list2 = bVarA.e;
            if (list2 != null) {
                list2.clear();
            }
            Map<String, b.a> map2 = bVarA.f;
            if (map2 != null) {
                map2.clear();
            }
            h.a.a.e(context);
            f.b(new File(sg.bigo.ads.common.o.a(context)));
            sg.bigo.ads.common.g.a.a.a();
            sg.bigo.ads.common.x.a.s();
            BigoAdSdk.a(consentOptions);
            for (Map.Entry entry : map.entrySet()) {
                int i = AnonymousClass5.a[((ConsentOptions) entry.getKey()).ordinal()];
                if (i == 1) {
                    sg.bigo.ads.common.x.a.e(((Integer) entry.getValue()).intValue());
                } else if (i == 2) {
                    sg.bigo.ads.common.x.a.c(((Integer) entry.getValue()).intValue());
                } else if (i == 3) {
                    sg.bigo.ads.common.x.a.d(((Integer) entry.getValue()).intValue());
                } else if (i == 4) {
                    sg.bigo.ads.common.x.a.f(((Integer) entry.getValue()).intValue());
                }
            }
            sg.bigo.ads.common.x.a.b(iL);
        }
    }

    /* renamed from: sg.bigo.ads.BigoAdSdk$3 */
    public static class AnonymousClass3 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        public AnonymousClass3(String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (BigoAdSdk.d == null || !BigoAdSdk.a.get()) {
                BigoAdSdk.g.add(Pair.create(str, str));
            } else {
                BigoAdSdk.d.a(str, str);
            }
        }
    }

    /* renamed from: sg.bigo.ads.BigoAdSdk$4 */
    public static class AnonymousClass4 implements Runnable {
        final /* synthetic */ String a;

        public AnonymousClass4(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (BigoAdSdk.d != null) {
                for (Pair pair : BigoAdSdk.g) {
                    BigoAdSdk.d.a((String) pair.first, (String) pair.second);
                }
                Map<String, String> mapB = sg.bigo.ads.controller.a.d.b(str);
                if (!k.a(mapB)) {
                    for (Map.Entry<String, String> entry : mapB.entrySet()) {
                        BigoAdSdk.d.a(entry.getKey(), entry.getValue());
                    }
                }
            }
            BigoAdSdk.g.clear();
        }
    }

    /* renamed from: sg.bigo.ads.BigoAdSdk$5 */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConsentOptions.values().length];
            a = iArr;
            try {
                iArr[ConsentOptions.LGPD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConsentOptions.GDPR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConsentOptions.CCPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConsentOptions.COPPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface InitListener {
        void onInitialized();
    }

    public static void addExtraHost(String str, String str2) {
        d.a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.3
            final /* synthetic */ String a;
            final /* synthetic */ String b;

            public AnonymousClass3(String str3, String str22) {
                str = str3;
                str = str22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (BigoAdSdk.d == null || !BigoAdSdk.a.get()) {
                    BigoAdSdk.g.add(Pair.create(str, str));
                } else {
                    BigoAdSdk.d.a(str, str);
                }
            }
        });
    }

    public static String getBidderToken() {
        String str;
        String str2;
        if (!a.get()) {
            str = "BigoAdSdk";
            str2 = "Please initialize SDK before get bidder token.";
        } else {
            if (d != null) {
                if (c.compareAndSet(true, false)) {
                    sg.bigo.ads.controller.e.a aVar = d;
                    sg.bigo.ads.controller.e.f fVar = aVar.g;
                    if (fVar == null) {
                        fVar = new sg.bigo.ads.controller.e.f();
                        aVar.g = fVar;
                    }
                    if (fVar.a != null) {
                        synchronized (sg.bigo.ads.controller.e.f.class) {
                            fVar.a = null;
                        }
                    }
                }
                sg.bigo.ads.controller.e.a aVar2 = d;
                if (aVar2.e == null) {
                    return null;
                }
                sg.bigo.ads.controller.e.f fVar2 = aVar2.g;
                if (fVar2 == null) {
                    fVar2 = new sg.bigo.ads.controller.e.f();
                    aVar2.g = fVar2;
                }
                sg.bigo.ads.controller.e.d dVar = aVar2.e;
                sg.bigo.ads.controller.e.f.b = true;
                sg.bigo.ads.api.a.h hVar = i.a;
                int iW = hVar != null ? hVar.w() : 0;
                return iW != 1 ? iW != 2 ? fVar2.a(dVar) : (fVar2.a == null || fVar2.c == 0 || System.currentTimeMillis() - fVar2.c > 300000) ? fVar2.b(dVar) : fVar2.a(dVar) : fVar2.b(dVar);
            }
            str = "BigoAdSdk";
            str2 = "Error to get bidder token with empty controller.";
        }
        sg.bigo.ads.common.t.a.a(0, str, str2);
        return null;
    }

    public static String getHashId() {
        return "ad68540";
    }

    public static String getSDKVersion() {
        return "50501";
    }

    public static String getSDKVersionName() {
        return "5.5.1";
    }

    public static void initialize(Context context, AdConfig adConfig, InitListener initListener) {
        boolean z = a.get();
        boolean z2 = !z;
        if (z) {
            sg.bigo.ads.common.t.a.a(2, 5, "", "Bigo Ads SDK init had been invoked.");
        }
        if (sg.bigo.ads.controller.e.c.a().b.get() == -1) {
            sg.bigo.ads.common.t.a.a(2, 5, "", "Bigo Ads SDK wait to initing due to empty config.");
            z2 = true;
        }
        if (!z2) {
            sg.bigo.ads.common.t.a.a(2, 5, "", "Avoid initializing Bigo Ads SDK repeatedly.");
            if (initListener != null) {
                initListener.onInitialized();
                return;
            }
            return;
        }
        if (initListener != null) {
            f.add(initListener);
        }
        m.a(context);
        m.a(adConfig);
        Context applicationContext = context.getApplicationContext();
        m.a(applicationContext);
        if (b.getAndSet(true)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsDebug = adConfig.isDebug();
        sg.bigo.ads.common.y.a.a((int) (System.currentTimeMillis() / 1000));
        sg.bigo.ads.common.x.b.a = applicationContext;
        sg.bigo.ads.common.m.b.a(applicationContext);
        sg.bigo.ads.common.d.a.a().a(applicationContext);
        b(context);
        t.a(zIsDebug);
        String extra = adConfig.getExtra(AdConfig.EXTRA_KEY_HOST_RULES);
        sg.bigo.ads.controller.e.a aVar = new sg.bigo.ads.controller.e.a(applicationContext, adConfig);
        d = aVar;
        AnonymousClass1 anonymousClass1 = new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.1
            final /* synthetic */ String a;

            public AnonymousClass1(String extra2) {
                str = extra2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BigoAdSdk.a.set(true);
                BigoAdSdk.b.set(false);
                BigoAdSdk.a(str);
                sg.bigo.ads.common.t.a.a(2, 4, "", "Initialized Bigo Ads SDK successfully.");
                Iterator it = BigoAdSdk.f.iterator();
                while (it.hasNext()) {
                    InitListener initListener2 = (InitListener) it.next();
                    if (initListener2 != null) {
                        initListener2.onInitialized();
                    }
                }
                BigoAdSdk.f.clear();
                if (c.a.a().isEmpty()) {
                    return;
                }
                d.a(3, new Runnable() { // from class: sg.bigo.ads.c.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        sg.bigo.ads.core.d.b.c(a.c());
                        a.b();
                    }
                });
            }
        };
        aVar.j = jElapsedRealtime;
        aVar.e.a = adConfig;
        aVar.g = new sg.bigo.ads.controller.e.f();
        d.a(new sg.bigo.ads.common.n.a() { // from class: sg.bigo.ads.controller.e.a.4
            public AnonymousClass4() {
            }

            @Override // sg.bigo.ads.common.n.a
            public final void a(Throwable th) {
                sg.bigo.ads.core.d.b.a(3000, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_OUTLET_DB_VALUE, Log.getStackTraceString(th));
            }
        });
        d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.a.5
            final /* synthetic */ Runnable a;

            public AnonymousClass5(Runnable anonymousClass12) {
                runnable = anonymousClass12;
            }

            /* JADX WARN: Removed duplicated region for block: B:69:0x0225  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x022b  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0253  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0259  */
            /* JADX WARN: Removed duplicated region for block: B:77:0x02a1  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x02a6  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x02f2  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0390  */
            /* JADX WARN: Removed duplicated region for block: B:87:0x03a5  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 942
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.e.a.AnonymousClass5.run():void");
            }
        });
        e.a(new sg.bigo.ads.common.n.a() { // from class: sg.bigo.ads.controller.e.a.6
            public AnonymousClass6() {
            }

            @Override // sg.bigo.ads.common.n.a
            public final void a(Throwable th) {
                String name = Thread.currentThread().getName();
                if (name.contains("ReportNet") || name.contains("Stat-Worker")) {
                    return;
                }
                sg.bigo.ads.core.d.b.a(3000, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_OUTLET_DB_VALUE, Log.getStackTraceString(th));
            }
        });
    }

    public static boolean isInitialized() {
        return a.get();
    }

    public static boolean isOffice() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setUserConsent(android.content.Context r4, sg.bigo.ads.ConsentOptions r5, boolean r6) {
        /*
            boolean r0 = sg.bigo.ads.common.x.b.a()
            if (r0 != 0) goto Lc
            android.content.Context r0 = r4.getApplicationContext()
            sg.bigo.ads.common.x.b.a = r0
        Lc:
            boolean r0 = sg.bigo.ads.common.m.b.a()
            if (r0 != 0) goto L19
            android.content.Context r0 = r4.getApplicationContext()
            sg.bigo.ads.common.m.b.a(r0)
        L19:
            sg.bigo.ads.c$1 r0 = new sg.bigo.ads.c$1
            r0.<init>()
            r1 = 3
            sg.bigo.ads.common.n.d.a(r1, r0)
            sg.bigo.ads.ConsentOptions r0 = sg.bigo.ads.ConsentOptions.GDPR
            r1 = 4
            java.lang.String r2 = ""
            r3 = 2
            if (r5 != r0) goto L41
            sg.bigo.ads.common.x.a.a(r6)
            boolean r0 = sg.bigo.ads.common.m.b.e(r4)
            if (r0 == 0) goto L41
            java.lang.String r4 = "Filter the consent status from user: "
        L35:
            java.lang.String r5 = java.lang.String.valueOf(r6)
            java.lang.String r4 = r4.concat(r5)
            sg.bigo.ads.common.t.a.a(r3, r1, r2, r4)
            return
        L41:
            a(r4, r5, r6)
            java.lang.String r4 = "Update the consent status from user: "
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.BigoAdSdk.setUserConsent(android.content.Context, sg.bigo.ads.ConsentOptions, boolean):void");
    }

    public static a a(Context context) {
        if (e == null) {
            e = new a(context);
        }
        if (!e.c) {
            e.b(context);
        }
        return e;
    }

    private static void b(Context context) {
        if (!sg.bigo.ads.common.m.b.f()) {
            sg.bigo.ads.common.t.a.a(0, 3, "GDPR", "GDPRContent is not changed, so return");
            return;
        }
        sg.bigo.ads.common.m.b.g();
        c.set(true);
        if (!sg.bigo.ads.common.x.b.a()) {
            sg.bigo.ads.common.x.b.a = context.getApplicationContext();
        }
        if (!sg.bigo.ads.common.m.b.a()) {
            sg.bigo.ads.common.m.b.a(context.getApplicationContext());
        }
        if (!sg.bigo.ads.common.m.b.e(context)) {
            a(context, ConsentOptions.GDPR, sg.bigo.ads.common.x.a.l() != 2);
            sg.bigo.ads.common.t.a.a(0, 3, "GDPR", "GDPR applies is null, so return");
        } else if (sg.bigo.ads.common.m.a.b()) {
            a(context, ConsentOptions.GDPR, sg.bigo.ads.common.m.a.a());
        } else {
            a(context, ConsentOptions.GDPR, true);
        }
    }

    public static a.C0824a<sg.bigo.ads.api.b> a(sg.bigo.ads.api.b bVar, sg.bigo.ads.controller.c cVar) {
        String str;
        bVar.g.f = System.currentTimeMillis();
        sg.bigo.ads.controller.a aVar = new sg.bigo.ads.controller.a(cVar);
        if (!a.get()) {
            aVar.a(0, 1000, 0, "Please initialize SDK before request ads.", new Pair<>(bVar, null));
            return null;
        }
        b(d.a);
        sg.bigo.ads.controller.e.a aVar2 = d;
        if (q.a((CharSequence) aVar2.e.a.getAppKey())) {
            aVar.a(0, 1013, 10000, "App id cannot be empty, please pass the id when initializing bigo sdk.", (String) new Pair(bVar, null));
            return null;
        }
        sg.bigo.ads.api.core.d dVarB = bVar.b();
        if (dVarB != null) {
            aVar.a(0, dVarB.a, dVarB.b, dVarB.c, (String) new Pair(bVar, null));
            return null;
        }
        int i = 0;
        if (!sg.bigo.ads.common.x.a.q()) {
            a.C0824a<sg.bigo.ads.api.b> c0824a = new a.C0824a<>(bVar, aVar, (byte) 0);
            d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.e.a.9
                final /* synthetic */ sg.bigo.ads.api.b a;
                final /* synthetic */ C0824a b;

                /* renamed from: sg.bigo.ads.controller.e.a$9$1 */
                public class AnonymousClass1 implements e.a {
                    public AnonymousClass1() {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // sg.bigo.ads.controller.e.e.a
                    public final void a(int i) throws JSONException {
                        a.a(a.this, 1, (Map) null);
                        ((sg.bigo.ads.api.b) c0824a.a).b(i);
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        a.a(a.this, c0824a);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // sg.bigo.ads.controller.e.e.a
                    public final void a(int i, int i2, String str) {
                        ((sg.bigo.ads.api.b) c0824a.a).b(i);
                        if (a.this.b.N()) {
                            AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                            a.a(a.this, c0824a);
                        } else {
                            AnonymousClass9 anonymousClass92 = AnonymousClass9.this;
                            a.this.a(c0824a, 1008, i2, str);
                        }
                    }
                }

                public AnonymousClass9(sg.bigo.ads.api.b bVar2, C0824a c0824a2) {
                    bVar = bVar2;
                    c0824a = c0824a2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    if (bVar.f()) {
                        ((sg.bigo.ads.api.b) c0824a.a).b(0);
                        a.a(a.this, c0824a);
                    } else {
                        a.this.l.b();
                        a.this.f.a(new e.a() { // from class: sg.bigo.ads.controller.e.a.9.1
                            public AnonymousClass1() {
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // sg.bigo.ads.controller.e.e.a
                            public final void a(int i2) throws JSONException {
                                a.a(a.this, 1, (Map) null);
                                ((sg.bigo.ads.api.b) c0824a.a).b(i2);
                                AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                                a.a(a.this, c0824a);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // sg.bigo.ads.controller.e.e.a
                            public final void a(int i2, int i22, String str2) {
                                ((sg.bigo.ads.api.b) c0824a.a).b(i2);
                                if (a.this.b.N()) {
                                    AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                                    a.a(a.this, c0824a);
                                } else {
                                    AnonymousClass9 anonymousClass92 = AnonymousClass9.this;
                                    a.this.a(c0824a, 1008, i22, str2);
                                }
                            }
                        }, 1);
                    }
                }
            });
            return c0824a2;
        }
        String str2 = "Missing CCPA consent";
        if (sg.bigo.ads.common.x.a.m() == 2) {
            str = "Missing GDPR consent";
            i = 1;
        } else {
            str = "Missing CCPA consent";
        }
        if (sg.bigo.ads.common.x.a.o() == 2) {
            i++;
            str = "Missing LGPD consent";
        }
        if (sg.bigo.ads.common.x.a.n() == 2) {
            i++;
        } else {
            str2 = str;
        }
        if (sg.bigo.ads.common.x.a.p() == 2) {
            i++;
            str2 = "Missing COPPA consent";
        }
        if (i > 1) {
            str2 = "Missing user consent";
        }
        aVar.a(0, 1001, 800, str2, (String) new Pair(bVar2, null));
        return null;
    }

    private static void a(Context context, ConsentOptions consentOptions, boolean z) {
        boolean zA = a(consentOptions, z);
        if (z || !zA) {
            return;
        }
        d.a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.2
            final /* synthetic */ Context b;

            public AnonymousClass2(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                HashMap map = new HashMap();
                map.put(ConsentOptions.GDPR, Integer.valueOf(sg.bigo.ads.common.x.a.m()));
                map.put(ConsentOptions.LGPD, Integer.valueOf(sg.bigo.ads.common.x.a.o()));
                map.put(ConsentOptions.CCPA, Integer.valueOf(sg.bigo.ads.common.x.a.n()));
                map.put(ConsentOptions.COPPA, Integer.valueOf(sg.bigo.ads.common.x.a.p()));
                map.remove(consentOptions);
                int iL = sg.bigo.ads.common.x.a.l();
                sg.bigo.ads.common.t.a.a(2, 5, "", "Revoking user consent...The cached data of user will be deleted now.");
                sg.bigo.ads.core.d.b.b bVar = sg.bigo.ads.core.d.c.a().b;
                if (bVar != null) {
                    bVar.c.f();
                }
                sg.bigo.ads.core.b.b.a aVar = sg.bigo.ads.core.b.b.a().a;
                if (aVar != null) {
                    aVar.b.g();
                }
                sg.bigo.ads.core.e.a.d dVarA = sg.bigo.ads.core.e.a.d.a();
                dVarA.e = context.getApplicationContext();
                dVarA.b();
                dVarA.a.clear();
                sg.bigo.ads.core.player.b bVarA = sg.bigo.ads.core.player.b.a();
                Context context2 = context;
                sg.bigo.ads.common.h.b bVar2 = bVarA.g;
                if (bVar2 != null) {
                    sg.bigo.ads.common.h.b.b.a();
                    bVar2.a.clear();
                    bVar2.c.clear();
                    bVar2.b.clear();
                    bVar2.d.clear();
                }
                List<o> list = bVarA.d;
                if (list != null) {
                    list.clear();
                }
                List<o> list2 = bVarA.e;
                if (list2 != null) {
                    list2.clear();
                }
                Map<String, b.a> map2 = bVarA.f;
                if (map2 != null) {
                    map2.clear();
                }
                h.a.a.e(context2);
                f.b(new File(sg.bigo.ads.common.o.a(context)));
                sg.bigo.ads.common.g.a.a.a();
                sg.bigo.ads.common.x.a.s();
                BigoAdSdk.a(consentOptions);
                for (Map.Entry entry : map.entrySet()) {
                    int i = AnonymousClass5.a[((ConsentOptions) entry.getKey()).ordinal()];
                    if (i == 1) {
                        sg.bigo.ads.common.x.a.e(((Integer) entry.getValue()).intValue());
                    } else if (i == 2) {
                        sg.bigo.ads.common.x.a.c(((Integer) entry.getValue()).intValue());
                    } else if (i == 3) {
                        sg.bigo.ads.common.x.a.d(((Integer) entry.getValue()).intValue());
                    } else if (i == 4) {
                        sg.bigo.ads.common.x.a.f(((Integer) entry.getValue()).intValue());
                    }
                }
                sg.bigo.ads.common.x.a.b(iL);
            }
        });
    }

    public static /* synthetic */ void a(String str) {
        d.a(1, new Runnable() { // from class: sg.bigo.ads.BigoAdSdk.4
            final /* synthetic */ String a;

            public AnonymousClass4(String str2) {
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (BigoAdSdk.d != null) {
                    for (Pair pair : BigoAdSdk.g) {
                        BigoAdSdk.d.a((String) pair.first, (String) pair.second);
                    }
                    Map<String, String> mapB = sg.bigo.ads.controller.a.d.b(str);
                    if (!k.a(mapB)) {
                        for (Map.Entry<String, String> entry : mapB.entrySet()) {
                            BigoAdSdk.d.a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                BigoAdSdk.g.clear();
            }
        });
    }

    public static /* synthetic */ boolean a(ConsentOptions consentOptions) {
        return a(consentOptions, false);
    }

    private static boolean a(ConsentOptions consentOptions, boolean z) {
        boolean z2;
        int i = z ? 1 : 2;
        int i2 = AnonymousClass5.a[consentOptions.ordinal()];
        if (i2 == 1) {
            if (i != sg.bigo.ads.common.x.a.o()) {
                sg.bigo.ads.common.x.a.e(i);
                z2 = true;
            }
            z2 = false;
        } else if (i2 == 2) {
            if (i != sg.bigo.ads.common.x.a.m()) {
                sg.bigo.ads.common.x.a.c(i);
                z2 = true;
            }
            z2 = false;
        } else if (i2 != 3) {
            if (i2 == 4 && i != sg.bigo.ads.common.x.a.p()) {
                sg.bigo.ads.common.x.a.f(i);
                z2 = true;
            }
            z2 = false;
        } else {
            if (i != sg.bigo.ads.common.x.a.n()) {
                sg.bigo.ads.common.x.a.d(i);
                z2 = true;
            }
            z2 = false;
        }
        if (z2) {
            c.set(true);
        }
        return z2;
    }
}
