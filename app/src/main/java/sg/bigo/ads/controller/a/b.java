package sg.bigo.ads.controller.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.utils.l;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.a.f;
import sg.bigo.ads.controller.g.k;

/* loaded from: classes6.dex */
public final class b {
    public final sg.bigo.ads.controller.a.a a;
    public final sg.bigo.ads.common.g b;

    @Nullable
    public sg.bigo.ads.controller.b g;
    private final sg.bigo.ads.api.a.h h;
    private final Context i;
    final AtomicBoolean c = new AtomicBoolean(false);
    final AtomicBoolean d = new AtomicBoolean(false);
    final AtomicBoolean e = new AtomicBoolean(false);
    final AtomicBoolean f = new AtomicBoolean(false);
    private final g k = new g() { // from class: sg.bigo.ads.controller.a.b.1
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.controller.a.g
        public final void a(String str) {
            b.this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], reSave config, fromUrlPath=".concat(String.valueOf(str)));
        }

        @Override // sg.bigo.ads.controller.a.g
        public final void a(String str, boolean z) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "fetchConfig, country=" + str + ", fromSDKConfigUrl=" + z);
            if (!z) {
                b.a(b.this, (k.a) null);
            }
            b.a(b.this, str, true);
        }
    };
    private final Runnable l = new Runnable() { // from class: sg.bigo.ads.controller.a.b.2

        /* renamed from: sg.bigo.ads.controller.a.b$2$1 */
        public class AnonymousClass1 implements k.a {
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                b bVar = b.this;
                b.a(bVar, bVar.b.v(), false);
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
            }
        }

        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.a(b.this, new k.a() { // from class: sg.bigo.ads.controller.a.b.2.1
                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.controller.g.k.a
                public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                    b bVar = b.this;
                    b.a(bVar, bVar.b.v(), false);
                }

                @Override // sg.bigo.ads.controller.g.k.a
                public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                }
            })) {
                return;
            }
            b bVar = b.this;
            b.a(bVar, bVar.b.v(), false);
        }
    };
    private final Map<String, String> j = new ConcurrentHashMap();

    /* renamed from: sg.bigo.ads.controller.a.b$1 */
    public class AnonymousClass1 implements g {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.controller.a.g
        public final void a(String str) {
            b.this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], reSave config, fromUrlPath=".concat(String.valueOf(str)));
        }

        @Override // sg.bigo.ads.controller.a.g
        public final void a(String str, boolean z) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "fetchConfig, country=" + str + ", fromSDKConfigUrl=" + z);
            if (!z) {
                b.a(b.this, (k.a) null);
            }
            b.a(b.this, str, true);
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$2 */
    public class AnonymousClass2 implements Runnable {

        /* renamed from: sg.bigo.ads.controller.a.b$2$1 */
        public class AnonymousClass1 implements k.a {
            public AnonymousClass1() {
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                b bVar = b.this;
                b.a(bVar, bVar.b.v(), false);
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
            }
        }

        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b.a(b.this, new k.a() { // from class: sg.bigo.ads.controller.a.b.2.1
                public AnonymousClass1() {
                }

                @Override // sg.bigo.ads.controller.g.k.a
                public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                    b bVar = b.this;
                    b.a(bVar, bVar.b.v(), false);
                }

                @Override // sg.bigo.ads.controller.g.k.a
                public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                }
            })) {
                return;
            }
            b bVar = b.this;
            b.a(bVar, bVar.b.v(), false);
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$3 */
    public class AnonymousClass3 implements k.a {
        final /* synthetic */ sg.bigo.ads.controller.a.a.c a;
        final /* synthetic */ k.a b;

        public AnonymousClass3(sg.bigo.ads.controller.a.a.c cVar, k.a aVar) {
            cVar = cVar;
            aVar = aVar;
        }

        @Override // sg.bigo.ads.controller.g.k.a
        public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
            k.a aVar = aVar;
            if (aVar != null) {
                aVar.a(str, i, i2, i3, str2, map);
            }
        }

        @Override // sg.bigo.ads.controller.g.k.a
        public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
            cVar.h = System.currentTimeMillis();
            b.this.a.a(0L);
            k.a aVar = aVar;
            if (aVar != null) {
                aVar.a(str, i, str2, map);
            }
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$4 */
    public class AnonymousClass4 implements k.a {
        final /* synthetic */ sg.bigo.ads.controller.a.a.c a;
        final /* synthetic */ long b;
        final /* synthetic */ k.a c;

        public AnonymousClass4(sg.bigo.ads.controller.a.a.c cVar, long j, k.a aVar) {
            cVar = cVar;
            j = j;
            aVar = aVar;
        }

        @Override // sg.bigo.ads.controller.g.k.a
        public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
            int i4;
            int i5;
            String str3;
            b.this.c.set(false);
            if (TextUtils.isEmpty(l.a(map, "host_cfg"))) {
                long jElapsedRealtime = j > 0 ? SystemClock.elapsedRealtime() - j : 0L;
                StringBuilder sb = new StringBuilder("code=");
                i4 = i2;
                sb.append(i4);
                sb.append(",subCode=");
                i5 = i3;
                sb.append(i5);
                sb.append(",message=");
                str3 = str2;
                sb.append(str3);
                sg.bigo.ads.core.d.b.a(jElapsedRealtime, false, str, 4001, sb.toString());
            } else {
                i4 = i2;
                i5 = i3;
                str3 = str2;
            }
            k.a aVar = aVar;
            if (aVar != null) {
                aVar.a(str, i, i4, i5, str3, map);
            }
            sg.bigo.ads.controller.b bVar = b.this.g;
            if (bVar != null) {
                bVar.a(i, i2, i3, str2, map);
            }
        }

        @Override // sg.bigo.ads.controller.g.k.a
        public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
            String str3;
            b.this.c.set(false);
            cVar.h = System.currentTimeMillis();
            b.this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config, on sdk config fetch success");
            if (TextUtils.isEmpty(l.a(map, "host_cfg"))) {
                str3 = str;
                sg.bigo.ads.core.d.b.a(j > 0 ? SystemClock.elapsedRealtime() - j : 0L, false, str3, 4002, "host_cfg is empty.");
            } else {
                str3 = str;
            }
            k.a aVar = aVar;
            if (aVar != null) {
                aVar.a(str3, i, str2, map);
            }
            sg.bigo.ads.controller.b bVar = b.this.g;
            if (bVar != null) {
                bVar.a(i, str2);
            }
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$5 */
    public class AnonymousClass5 implements ValueCallback<a> {
        public AnonymousClass5() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(a aVar) {
            k kVar;
            a aVar2 = aVar;
            b.this.d.set(false);
            b.this.e.set(false);
            b.this.f.set(false);
            if (aVar2 == null || (kVar = aVar2.a) == null) {
                return;
            }
            b.this.a(aVar2.b, kVar.a, aVar2.c, true);
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$6 */
    public class AnonymousClass6 implements ValueCallback<String> {
        public AnonymousClass6() {
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(String str) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] all svr urls are fail");
            b.this.e.set(false);
            b.this.f.set(false);
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$7 */
    public class AnonymousClass7 implements ValueCallback<String> {
        final /* synthetic */ String a;
        final /* synthetic */ ValueCallback b;
        final /* synthetic */ ValueCallback c;

        public AnonymousClass7(String str, ValueCallback valueCallback, ValueCallback valueCallback2) {
            str = str;
            valueCallback = valueCallback;
            valueCallback = valueCallback2;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(String str) {
            b.this.d.set(false);
            if (b.this.e.compareAndSet(true, false) && b.this.f.compareAndSet(false, true)) {
                b.this.a(str, valueCallback, valueCallback);
            } else {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] all pay svr urls are fail");
            }
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$8 */
    public class AnonymousClass8 implements ValueCallback<a> {
        final /* synthetic */ sg.bigo.ads.controller.a.a.e a;
        final /* synthetic */ ValueCallback b;

        public AnonymousClass8(sg.bigo.ads.controller.a.a.e eVar, ValueCallback valueCallback) {
            eVar = eVar;
            valueCallback = valueCallback;
        }

        @Override // android.webkit.ValueCallback
        public final /* synthetic */ void onReceiveValue(a aVar) {
            eVar.a(true);
            b.this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] [saveAsync], fetch third free svr config, onSuccess");
            valueCallback.onReceiveValue(aVar);
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.b$9 */
    public class AnonymousClass9 extends sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.d> {
        final /* synthetic */ k a;
        final /* synthetic */ ValueCallback b;
        final /* synthetic */ long c;
        final /* synthetic */ String e;
        final /* synthetic */ sg.bigo.ads.controller.a.a.g f;
        final /* synthetic */ ValueCallback g;

        public AnonymousClass9(k kVar, ValueCallback valueCallback, long j, String str, sg.bigo.ads.controller.a.a.g gVar, ValueCallback valueCallback2) {
            kVar = kVar;
            valueCallback = valueCallback;
            j = j;
            str = str;
            gVar = gVar;
            valueCallback = valueCallback2;
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar) {
            return new sg.bigo.ads.common.u.c.d(aVar);
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] succeed to fetch net disk url: " + kVar.a);
            String strA = ((sg.bigo.ads.common.u.c.d) cVar2).a();
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new a(kVar, strA, j, (byte) 0));
            }
        }

        @Override // sg.bigo.ads.common.u.b
        public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.h hVar) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] try another net disk url due to failed to fetch net disk url: " + kVar.a);
            sg.bigo.ads.core.d.b.a(j > 0 ? SystemClock.elapsedRealtime() - j : 0L, false, kVar.a, 4000, "NetError:" + hVar.a + ", " + hVar.getMessage());
            b.this.a(str, gVar, valueCallback, valueCallback);
        }
    }

    public static class a {
        public final k a;
        public final String b;
        public final long c;

        private a(k kVar, String str, long j) {
            this.a = kVar;
            this.b = str;
            this.c = j;
        }

        public /* synthetic */ a(k kVar, String str, long j, byte b) {
            this(kVar, str, j);
        }
    }

    public b(@NonNull Context context, @NonNull sg.bigo.ads.common.g gVar, @NonNull sg.bigo.ads.api.a.h hVar) {
        this.i = context;
        this.a = new sg.bigo.ads.controller.a.a(context, hVar);
        this.b = gVar;
        this.h = hVar;
    }

    @NonNull
    public final h a(String str, String str2, long j, boolean z) {
        String str3 = str2;
        h hVarA = this.a.a(str, str3, this.j, this.b.v(), this.h.s());
        long jElapsedRealtime = j <= 0 ? 0L : SystemClock.elapsedRealtime() - j;
        if (hVarA.b) {
            this.a.a(0L);
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], update host config, configSource=" + str3 + ", result=" + hVarA);
            if (z) {
                sg.bigo.ads.core.d.b.a(jElapsedRealtime, hVarA.c, str3, true);
            }
        } else {
            long j2 = jElapsedRealtime;
            int i = hVarA.d;
            if (i == 0) {
                if (z) {
                    sg.bigo.ads.core.d.b.a(j2, hVarA.c, str3, false);
                }
            } else if (z) {
                sg.bigo.ads.core.d.b.a(j2, hVarA.c, str3, i, hVarA.e);
                str3 = str3;
            }
        }
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "updateHostConfig, configSource=" + str3 + ", update result=" + hVarA);
        return hVarA;
    }

    public final f b(@NonNull String str, String str2) {
        f.a aVar = new f.a(this.a, this.b, this.h, str, str2);
        aVar.a(this.k);
        return aVar;
    }

    public final void a(long j, String str) {
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "fetchAntiBanConfig, delayMillis=" + j + ", from=" + str);
        sg.bigo.ads.common.n.d.a(this.l);
        sg.bigo.ads.common.n.d.a(1, this.l, Math.max(j, 0L));
    }

    public final void a(String str, String str2) {
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "addExtraHost, country=" + str + ", host=" + str2);
        if (d.a(str2)) {
            if (q.a((CharSequence) str)) {
                str = "all";
            }
            this.j.put(str, str2);
            if (this.a.a(str, str2)) {
                this.a.a(10L);
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "saveAsync, addExtraHost, delayMillis=10");
            }
        }
    }

    public final void a(@NonNull String str, @NonNull sg.bigo.ads.controller.a.a.g gVar, @Nullable ValueCallback<a> valueCallback, @Nullable ValueCallback<String> valueCallback2) {
        k kVarA = gVar.a(str);
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] [saveAsync] fetch svr config, country=" + str + ", url=" + kVarA);
        this.a.a(0L);
        if (kVarA == null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue("not available url.");
            }
        } else {
            sg.bigo.ads.common.u.b.a aVar = new sg.bigo.ads.common.u.b.a(new sg.bigo.ads.common.u.b.d(kVarA.a), this.i);
            aVar.k = sg.bigo.ads.common.u.a.e.b();
            sg.bigo.ads.common.u.g.a(aVar, new sg.bigo.ads.common.u.b<sg.bigo.ads.common.u.b.a, sg.bigo.ads.common.u.c.d>() { // from class: sg.bigo.ads.controller.a.b.9
                final /* synthetic */ k a;
                final /* synthetic */ ValueCallback b;
                final /* synthetic */ long c;
                final /* synthetic */ String e;
                final /* synthetic */ sg.bigo.ads.controller.a.a.g f;
                final /* synthetic */ ValueCallback g;

                public AnonymousClass9(k kVarA2, ValueCallback valueCallback3, long j, String str2, sg.bigo.ads.controller.a.a.g gVar2, ValueCallback valueCallback22) {
                    kVar = kVarA2;
                    valueCallback = valueCallback3;
                    j = j;
                    str = str2;
                    gVar = gVar2;
                    valueCallback = valueCallback22;
                }

                @Override // sg.bigo.ads.common.u.b
                public final /* synthetic */ sg.bigo.ads.common.u.c.c a(@NonNull sg.bigo.ads.common.u.c.a aVar2) {
                    return new sg.bigo.ads.common.u.c.d(aVar2);
                }

                @Override // sg.bigo.ads.common.u.b
                public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.c.c cVar2) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] succeed to fetch net disk url: " + kVar.a);
                    String strA = ((sg.bigo.ads.common.u.c.d) cVar2).a();
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(new a(kVar, strA, j, (byte) 0));
                    }
                }

                @Override // sg.bigo.ads.common.u.b
                public final /* synthetic */ void a(@NonNull sg.bigo.ads.common.u.b.c cVar, @NonNull sg.bigo.ads.common.u.h hVar) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] try another net disk url due to failed to fetch net disk url: " + kVar.a);
                    sg.bigo.ads.core.d.b.a(j > 0 ? SystemClock.elapsedRealtime() - j : 0L, false, kVar.a, 4000, "NetError:" + hVar.a + ", " + hVar.getMessage());
                    b.this.a(str, gVar, valueCallback, valueCallback);
                }
            });
        }
    }

    public final boolean a(String str, ValueCallback<a> valueCallback, ValueCallback<String> valueCallback2) {
        sg.bigo.ads.controller.a.a.e eVar = this.a.k;
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] fetch free svr config, canFetch=" + eVar.a());
        if (!eVar.a()) {
            this.f.set(false);
            return false;
        }
        eVar.b();
        a(str, eVar, new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.8
            final /* synthetic */ sg.bigo.ads.controller.a.a.e a;
            final /* synthetic */ ValueCallback b;

            public AnonymousClass8(sg.bigo.ads.controller.a.a.e eVar2, ValueCallback valueCallback3) {
                eVar = eVar2;
                valueCallback = valueCallback3;
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                eVar.a(true);
                b.this.a.a(0L);
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] [saveAsync], fetch third free svr config, onSuccess");
                valueCallback.onReceiveValue(aVar);
            }
        }, valueCallback2);
        return true;
    }

    public static /* synthetic */ boolean a(b bVar, String str, boolean z) {
        bVar.e.compareAndSet(false, z);
        if (!bVar.d.compareAndSet(false, true)) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] fetch pay svr config return because is fetching, fetch free svr config after fail -> ".concat(String.valueOf(z)));
            return false;
        }
        sg.bigo.ads.controller.a.a.f fVar = bVar.a.j;
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] fetch pay svr config, canFetch=" + fVar.a() + ", fetch free svr config after fail -> " + z);
        ValueCallback<a> anonymousClass5 = new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.5
            public AnonymousClass5() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                k kVar;
                a aVar2 = aVar;
                b.this.d.set(false);
                b.this.e.set(false);
                b.this.f.set(false);
                if (aVar2 == null || (kVar = aVar2.a) == null) {
                    return;
                }
                b.this.a(aVar2.b, kVar.a, aVar2.c, true);
            }
        };
        ValueCallback<String> anonymousClass6 = new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.6
            public AnonymousClass6() {
            }

            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(String str2) {
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] all svr urls are fail");
                b.this.e.set(false);
                b.this.f.set(false);
            }
        };
        if (fVar.a()) {
            fVar.b();
            bVar.a(str, fVar, anonymousClass5, new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.7
                final /* synthetic */ String a;
                final /* synthetic */ ValueCallback b;
                final /* synthetic */ ValueCallback c;

                public AnonymousClass7(String str2, ValueCallback anonymousClass52, ValueCallback anonymousClass62) {
                    str = str2;
                    valueCallback = anonymousClass52;
                    valueCallback = anonymousClass62;
                }

                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(String str2) {
                    b.this.d.set(false);
                    if (b.this.e.compareAndSet(true, false) && b.this.f.compareAndSet(false, true)) {
                        b.this.a(str, valueCallback, valueCallback);
                    } else {
                        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[net disk] all pay svr urls are fail");
                    }
                }
            });
            return true;
        }
        if (bVar.e.compareAndSet(true, false) && bVar.f.compareAndSet(false, true)) {
            bVar.a(str2, anonymousClass52, anonymousClass62);
        }
        bVar.d.set(false);
        return false;
    }

    public static /* synthetic */ boolean a(b bVar, k.a aVar) {
        sg.bigo.ads.controller.a.a.c cVar = bVar.a.g;
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[sdk config] fetch sdk config, canFetch=" + cVar.a() + ", ignoreFetchInterval=false");
        if (!bVar.c.compareAndSet(false, true)) {
            sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[sdk config] fetch sdk config return because it is fetching.");
            return false;
        }
        if (!cVar.a()) {
            bVar.c.set(false);
            return false;
        }
        cVar.g = System.currentTimeMillis();
        bVar.a.a(0L);
        sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config");
        new sg.bigo.ads.controller.g.k(bVar.b, bVar, new k.a() { // from class: sg.bigo.ads.controller.a.b.4
            final /* synthetic */ sg.bigo.ads.controller.a.a.c a;
            final /* synthetic */ long b;
            final /* synthetic */ k.a c;

            public AnonymousClass4(sg.bigo.ads.controller.a.a.c cVar2, long j, k.a aVar2) {
                cVar = cVar2;
                j = j;
                aVar = aVar2;
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                int i4;
                int i5;
                String str3;
                b.this.c.set(false);
                if (TextUtils.isEmpty(l.a(map, "host_cfg"))) {
                    long jElapsedRealtime = j > 0 ? SystemClock.elapsedRealtime() - j : 0L;
                    StringBuilder sb = new StringBuilder("code=");
                    i4 = i2;
                    sb.append(i4);
                    sb.append(",subCode=");
                    i5 = i3;
                    sb.append(i5);
                    sb.append(",message=");
                    str3 = str2;
                    sb.append(str3);
                    sg.bigo.ads.core.d.b.a(jElapsedRealtime, false, str, 4001, sb.toString());
                } else {
                    i4 = i2;
                    i5 = i3;
                    str3 = str2;
                }
                k.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str, i, i4, i5, str3, map);
                }
                sg.bigo.ads.controller.b bVar2 = b.this.g;
                if (bVar2 != null) {
                    bVar2.a(i, i2, i3, str2, map);
                }
            }

            @Override // sg.bigo.ads.controller.g.k.a
            public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                String str3;
                b.this.c.set(false);
                cVar.h = System.currentTimeMillis();
                b.this.a.a(0L);
                sg.bigo.ads.common.t.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config, on sdk config fetch success");
                if (TextUtils.isEmpty(l.a(map, "host_cfg"))) {
                    str3 = str;
                    sg.bigo.ads.core.d.b.a(j > 0 ? SystemClock.elapsedRealtime() - j : 0L, false, str3, 4002, "host_cfg is empty.");
                } else {
                    str3 = str;
                }
                k.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str3, i, str2, map);
                }
                sg.bigo.ads.controller.b bVar2 = b.this.g;
                if (bVar2 != null) {
                    bVar2.a(i, str2);
                }
            }
        }).b();
        return true;
    }
}
