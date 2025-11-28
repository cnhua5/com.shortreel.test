package sg.bigo.ads.controller.loader;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.CallSuper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.ad.b;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.AdLoader;
import sg.bigo.ads.api.a.h;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.a.l;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.b.d;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.f;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.api.core.q;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.controller.e.a;

/* loaded from: classes6.dex */
public abstract class AbstractAdLoader<U extends Ad, T extends sg.bigo.ads.api.b> implements AdLoader<T>, d.a<U> {
    private static final Map<String, Long> a = new ConcurrentHashMap();
    private static final ConcurrentHashMap<String, List<a>> b = new ConcurrentHashMap<>();

    @NonNull
    private final f<U> c;
    private final String d;

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$1 */
    public class AnonymousClass1 extends AbstractAdLoader<U, T>.a {
        final /* synthetic */ String a;

        /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$1$1 */
        public class RunnableC08291 implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;
            final /* synthetic */ int c;
            final /* synthetic */ String d;
            final /* synthetic */ int e;
            final /* synthetic */ Pair f;

            public RunnableC08291(int i, a aVar, int i2, String str, int i3, Pair pair) {
                i = i;
                aVar = aVar;
                i = i2;
                str = str;
                i = i3;
                pair = pair;
            }

            @Override // java.lang.Runnable
            public final void run() {
                h hVar;
                h hVar2;
                int i = i;
                if (AnonymousClass1.this.c && (hVar2 = i.a) != null) {
                    boolean zB = hVar2.q().b(str);
                    int iF = hVar2.q().f(str);
                    if (!zB || iF > 2) {
                        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to tmax strategy.");
                        if (i != 10207 && i != 10208) {
                            i = 10211;
                        }
                        int i2 = i;
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        AbstractAdLoader.this.a(aVar, 1011, i2, str, anonymousClass1.j == null ? null : new Pair<>(AnonymousClass1.this.j.a, null));
                        return;
                    }
                }
                if (AnonymousClass1.this.d && (hVar = i.a) != null) {
                    boolean zB2 = hVar.q().b(str);
                    int iG = hVar.q().g(str);
                    if (!zB2 || iG > 2) {
                        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to assign strategy.");
                        if (i != 10207 && i != 10208) {
                            i = 10212;
                        }
                        int i3 = i;
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        AbstractAdLoader.this.a(aVar, 1011, i3, str, anonymousClass12.j == null ? null : new Pair<>(AnonymousClass1.this.j.a, null));
                        return;
                    }
                }
                AbstractAdLoader.this.a(aVar, i, i, str, pair);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AbstractAdLoader abstractAdLoader, sg.bigo.ads.api.b bVar, String str, String str2) {
            super(abstractAdLoader, bVar, str);
            str = str2;
        }

        @Override // sg.bigo.ads.controller.e
        public final /* synthetic */ void a(int i, int i2, int i3, @NonNull String str, @Nullable Pair<sg.bigo.ads.api.b, l> pair) {
            sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.1.1
                final /* synthetic */ int a;
                final /* synthetic */ a b;
                final /* synthetic */ int c;
                final /* synthetic */ String d;
                final /* synthetic */ int e;
                final /* synthetic */ Pair f;

                public RunnableC08291(int i32, a this, int i4, String str2, int i22, Pair pair2) {
                    i = i32;
                    aVar = this;
                    i = i4;
                    str = str2;
                    i = i22;
                    pair = pair2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    h hVar;
                    h hVar2;
                    int i4 = i;
                    if (AnonymousClass1.this.c && (hVar2 = i.a) != null) {
                        boolean zB = hVar2.q().b(str);
                        int iF = hVar2.q().f(str);
                        if (!zB || iF > 2) {
                            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to tmax strategy.");
                            if (i4 != 10207 && i4 != 10208) {
                                i4 = 10211;
                            }
                            int i22 = i4;
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            AbstractAdLoader.this.a(aVar, 1011, i22, str, anonymousClass1.j == null ? null : new Pair<>(AnonymousClass1.this.j.a, null));
                            return;
                        }
                    }
                    if (AnonymousClass1.this.d && (hVar = i.a) != null) {
                        boolean zB2 = hVar.q().b(str);
                        int iG = hVar.q().g(str);
                        if (!zB2 || iG > 2) {
                            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to assign strategy.");
                            if (i4 != 10207 && i4 != 10208) {
                                i4 = 10212;
                            }
                            int i32 = i4;
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            AbstractAdLoader.this.a(aVar, 1011, i32, str, anonymousClass12.j == null ? null : new Pair<>(AnonymousClass1.this.j.a, null));
                            return;
                        }
                    }
                    AbstractAdLoader.this.a(aVar, i, i4, str, pair);
                }
            });
        }

        @Override // sg.bigo.ads.controller.e
        public final /* synthetic */ void a(int i, @NonNull sg.bigo.ads.api.b bVar, @NonNull g[] gVarArr) {
            q qVar;
            q qVar2;
            q qVar3;
            q qVar4;
            g gVar;
            h hVar;
            h hVar2;
            sg.bigo.ads.api.b bVar2 = bVar;
            g[] gVarArr2 = gVarArr;
            c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(gVarArr2);
            this.e = cVarArrA;
            a.C0824a<sg.bigo.ads.api.b> c0824a = this.j;
            boolean z = false;
            if (c0824a != null) {
                sg.bigo.ads.controller.loader.a.a(cVarArrA, c0824a.f);
                c[] cVarArr = this.e;
                q qVar5 = this.j.g;
                if (!k.a(cVarArr)) {
                    for (c cVar : cVarArr) {
                        if (cVar != null) {
                            cVar.a(qVar5);
                        }
                    }
                }
            }
            bVar2.g.a();
            int i2 = 3;
            String str = null;
            if (this.c && (hVar2 = i.a) != null) {
                boolean zB = hVar2.q().b(str);
                int iF = hVar2.q().f(str);
                if (!zB || iF > 2) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to tmax strategy.");
                    AbstractAdLoader.this.a(this, 1011, 10209, "no fill", this.j == null ? null : new Pair<>(this.j.a, null));
                    return;
                }
            }
            if (this.d && (hVar = i.a) != null) {
                boolean zB2 = hVar.q().b(str);
                int iG = hVar.q().g(str);
                if (!zB2 || iG > 2) {
                    sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Ad data request stop due to assign strateg   y.");
                    AbstractAdLoader.this.a(this, 1011, 10210, "no fill", this.j == null ? null : new Pair<>(this.j.a, null));
                    return;
                }
            }
            l lVarH = bVar2.h();
            if (lVarH == null && (gVar = (g) k.b(gVarArr2)) != null) {
                lVarH = gVar.b;
            }
            l lVar = lVarH;
            c[] cVarArrA2 = sg.bigo.ads.controller.loader.a.a(gVarArr2);
            c cVar2 = (c) k.b(cVarArrA2);
            if (lVar != null && cVar2 != null) {
                boolean z2 = lVar.s() && cVar2.ac();
                int i3 = 4;
                int i4 = this.c ? 2 : this.d ? 4 : 1;
                a.C0824a<sg.bigo.ads.api.b> c0824a2 = this.j;
                int i5 = c0824a2 != null ? c0824a2.f : 0;
                if (c0824a2 != null && (qVar4 = c0824a2.g) != null) {
                    i2 = qVar4.a ? 1 : 0;
                }
                if (c0824a2 != null && (qVar3 = c0824a2.g) != null && qVar3.b) {
                    z = true;
                }
                if (c0824a2 != null && (qVar2 = c0824a2.g) != null) {
                    i3 = qVar2.c;
                }
                if (c0824a2 != null && (qVar = c0824a2.g) != null) {
                    str = qVar.d;
                }
                sg.bigo.ads.core.d.b.a(cVarArrA2, bVar2, z2, i4, i5, i2, z, i3, str);
            }
            AbstractAdLoader.this.a(this, i, lVar, bVar2, gVarArr2);
        }

        @Override // sg.bigo.ads.controller.d
        public final void a(@NonNull l lVar, @NonNull U u) {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Get ad from cache.");
            AbstractAdLoader.this.a(lVar, str, this, u);
        }
    }

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ sg.bigo.ads.api.b b;

        public AnonymousClass2(AtomicBoolean atomicBoolean, sg.bigo.ads.api.b bVar) {
            atomicBoolean = atomicBoolean;
            bVar = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (atomicBoolean.compareAndSet(false, true)) {
                AbstractAdLoader.this.a((AbstractAdLoader) bVar);
            }
        }
    }

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$3 */
    public class AnonymousClass3 implements BigoAdSdk.InitListener {
        final /* synthetic */ AtomicBoolean a;
        final /* synthetic */ sg.bigo.ads.api.b b;

        public AnonymousClass3(AtomicBoolean atomicBoolean, sg.bigo.ads.api.b bVar) {
            atomicBoolean = atomicBoolean;
            bVar = bVar;
        }

        @Override // sg.bigo.ads.BigoAdSdk.InitListener
        public final void onInitialized() {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Bigo ads sdk initialized before ad load.");
            if (atomicBoolean.compareAndSet(false, true)) {
                AbstractAdLoader.this.a((AbstractAdLoader) bVar);
            }
        }
    }

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ l b;
        final /* synthetic */ Ad c;
        final /* synthetic */ String d;

        /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$4$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                aVar.l.a(ad, true);
            }
        }

        public AnonymousClass4(a aVar, l lVar, Ad ad, String str) {
            aVar = aVar;
            lVar = lVar;
            ad = ad;
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (aVar.c) {
                b.a.a.a(lVar, ad);
                a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The request has been timeout before get ad from cache for session id: " + (c0824a == null ? "unknown" : c0824a.a.g.b) + ", ad: " + String.valueOf(ad));
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                AbstractAdLoader.a.remove(str);
            }
            a.C0824a<sg.bigo.ads.api.b> c0824a2 = aVar.j;
            sg.bigo.ads.controller.loader.a.a(ad, c0824a2 == null ? "0" : c0824a2.a.g.b);
            a aVar = aVar;
            a.C0824a<sg.bigo.ads.api.b> c0824a3 = aVar.j;
            if (c0824a3 != null) {
                c0824a3.d = true;
                if (c0824a3.f == 0) {
                    c0824a3.f = c0824a3.e;
                }
            }
            aVar.g = true;
            AbstractAdLoader.b(str, aVar);
            aVar.a();
            aVar.d = true;
            c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(ad);
            a aVar2 = aVar;
            aVar2.f = cVarArrA;
            a.C0824a<sg.bigo.ads.api.b> c0824a4 = aVar2.j;
            sg.bigo.ads.controller.loader.a.a(cVarArrA, 4, c0824a4 == null ? 1 : c0824a4.f, true);
            AbstractAdLoader.this.a(str, aVar, cVarArrA, 1, 0, 0, null, true, ad);
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.4.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    aVar.l.a(ad, true);
                }
            });
        }
    }

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$5 */
    public class AnonymousClass5 implements b<U, T> {
        final /* synthetic */ a a;
        final /* synthetic */ int b;
        final /* synthetic */ l c;

        public AnonymousClass5(a aVar, int i, l lVar) {
            aVar = aVar;
            i = i;
            lVar = lVar;
        }

        @Override // sg.bigo.ads.controller.loader.AbstractAdLoader.b
        public final AbstractAdLoader<U, T> a() {
            return AbstractAdLoader.this;
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final void a(U u) {
            sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.6
                final /* synthetic */ l a;
                final /* synthetic */ a b;
                final /* synthetic */ int c;
                final /* synthetic */ Ad d;

                public AnonymousClass6(l lVar, a aVar, int i, Ad u2) {
                    lVar = lVar;
                    aVar = aVar;
                    i = i;
                    ad = u2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    l lVar = lVar;
                    String strL = lVar == null ? null : lVar.l();
                    if (!TextUtils.isEmpty(strL)) {
                        AbstractAdLoader.a.remove(strL);
                    }
                    a aVar = aVar;
                    aVar.g = true;
                    AbstractAdLoader.b(strL, aVar);
                    aVar.a();
                    AbstractAdLoader<U, T>.a aVar2 = aVar;
                    if (aVar2.c) {
                        AbstractAdLoader.this.a(aVar2, lVar, ad, 1);
                    } else if (aVar2.d) {
                        AbstractAdLoader.this.a(aVar2, lVar, ad, 2);
                    } else {
                        AbstractAdLoader.this.a(strL, aVar2, sg.bigo.ads.controller.loader.a.a(ad), 1, 0, 0, null, true, ad);
                        AbstractAdLoader.this.a(ad, true);
                    }
                }
            });
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final void a(U u, int i, int i2, String str) {
            AbstractAdLoader abstractAdLoader = AbstractAdLoader.this;
            l lVar = lVar;
            abstractAdLoader.a(lVar == null ? null : lVar.l(), aVar, (a) u, i, i2, str);
        }

        @Override // sg.bigo.ads.api.b.d.a
        public final void a(U u, boolean z, int i, int i2, String str, boolean z2) {
        }
    }

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ l a;
        final /* synthetic */ a b;
        final /* synthetic */ int c;
        final /* synthetic */ Ad d;

        public AnonymousClass6(l lVar, a aVar, int i, Ad u2) {
            lVar = lVar;
            aVar = aVar;
            i = i;
            ad = u2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = lVar;
            String strL = lVar == null ? null : lVar.l();
            if (!TextUtils.isEmpty(strL)) {
                AbstractAdLoader.a.remove(strL);
            }
            a aVar = aVar;
            aVar.g = true;
            AbstractAdLoader.b(strL, aVar);
            aVar.a();
            AbstractAdLoader<U, T>.a aVar2 = aVar;
            if (aVar2.c) {
                AbstractAdLoader.this.a(aVar2, lVar, ad, 1);
            } else if (aVar2.d) {
                AbstractAdLoader.this.a(aVar2, lVar, ad, 2);
            } else {
                AbstractAdLoader.this.a(strL, aVar2, sg.bigo.ads.controller.loader.a.a(ad), 1, 0, 0, null, true, ad);
                AbstractAdLoader.this.a(ad, true);
            }
        }
    }

    /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;
        final /* synthetic */ c[] d;
        final /* synthetic */ boolean e;
        final /* synthetic */ Ad f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;
        final /* synthetic */ int i;
        final /* synthetic */ int j;
        final /* synthetic */ String k;

        public AnonymousClass7(boolean z, int i, a aVar, c[] cVarArr, boolean z2, Ad ad, String str, String str2, int i2, int i3, String str3) {
            z = z;
            i = i;
            aVar = aVar;
            cVarArr = cVarArr;
            z = z2;
            ad = ad;
            str = str;
            str = str2;
            i = i2;
            i = i3;
            str = str3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:191:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:192:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x00d4  */
        /* JADX WARN: Removed duplicated region for block: B:201:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x0111  */
        /* JADX WARN: Removed duplicated region for block: B:212:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:214:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:225:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:228:0x0148  */
        /* JADX WARN: Removed duplicated region for block: B:230:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x016c  */
        /* JADX WARN: Removed duplicated region for block: B:242:0x0178  */
        /* JADX WARN: Removed duplicated region for block: B:244:0x017c  */
        /* JADX WARN: Removed duplicated region for block: B:247:0x0182  */
        /* JADX WARN: Removed duplicated region for block: B:249:0x018e  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 405
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.loader.AbstractAdLoader.AnonymousClass7.run():void");
        }
    }

    public abstract class a implements sg.bigo.ads.controller.d<U> {

        @Nullable
        c[] e;

        @Nullable
        c[] f;
        String h;

        @Nullable
        a.C0824a<sg.bigo.ads.api.b> j;
        sg.bigo.ads.api.b k;
        final AbstractAdLoader l;
        boolean c = false;
        boolean d = false;
        boolean g = false;
        private boolean a = false;
        final Runnable m = new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.a.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The request is timeout.");
                a aVar = a.this;
                a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
                if (c0824a == null || aVar.g) {
                    return;
                }
                aVar.c = true;
                c0824a.c = true;
                if (c0824a.f == 0) {
                    c0824a.f = c0824a.e;
                }
                if (k.a(aVar.e)) {
                    a aVar2 = a.this;
                    sg.bigo.ads.controller.loader.a.a(aVar2.e, aVar2.j.f);
                    a aVar3 = a.this;
                    int i = aVar3.c ? 2 : aVar3.d ? 4 : 1;
                    a.C0824a<sg.bigo.ads.api.b> c0824a2 = aVar3.j;
                    sg.bigo.ads.controller.loader.a.a(aVar3.e, i, c0824a2 == null ? 1 : c0824a2.f, true);
                }
                AbstractAdLoader<U, T>.a aVar4 = a.this;
                AbstractAdLoader.this.a(aVar4, 1011, 10206, "Ad request is timeout due to bad network.", new Pair<>(aVar4.j.a, null));
            }
        };
        final long i = SystemClock.elapsedRealtime();

        /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$a$1 */
        public class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The request is timeout.");
                a aVar = a.this;
                a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
                if (c0824a == null || aVar.g) {
                    return;
                }
                aVar.c = true;
                c0824a.c = true;
                if (c0824a.f == 0) {
                    c0824a.f = c0824a.e;
                }
                if (k.a(aVar.e)) {
                    a aVar2 = a.this;
                    sg.bigo.ads.controller.loader.a.a(aVar2.e, aVar2.j.f);
                    a aVar3 = a.this;
                    int i = aVar3.c ? 2 : aVar3.d ? 4 : 1;
                    a.C0824a<sg.bigo.ads.api.b> c0824a2 = aVar3.j;
                    sg.bigo.ads.controller.loader.a.a(aVar3.e, i, c0824a2 == null ? 1 : c0824a2.f, true);
                }
                AbstractAdLoader<U, T>.a aVar4 = a.this;
                AbstractAdLoader.this.a(aVar4, 1011, 10206, "Ad request is timeout due to bad network.", new Pair<>(aVar4.j.a, null));
            }
        }

        public a(AbstractAdLoader abstractAdLoader, sg.bigo.ads.api.b bVar, String str) {
            this.h = str;
            this.l = abstractAdLoader;
            this.k = bVar;
        }

        public final void a() {
            sg.bigo.ads.common.n.d.a(this.m);
            if (this.a) {
                return;
            }
            this.a = true;
            StringBuilder sb = new StringBuilder("Remove timeout task for session id: ");
            a.C0824a<sg.bigo.ads.api.b> c0824a = this.j;
            sb.append(c0824a == null ? "unknown" : c0824a.a.g.b);
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", sb.toString());
        }

        public final String b() {
            a.C0824a<sg.bigo.ads.api.b> c0824a = this.j;
            String str = c0824a == null ? null : c0824a.a.a;
            return TextUtils.isEmpty(str) ? this.h : str;
        }
    }

    public interface b<U extends Ad, T extends sg.bigo.ads.api.b> extends d.a<U> {
        AbstractAdLoader<U, T> a();
    }

    public AbstractAdLoader(AdLoadListener<U> adLoadListener, String str) {
        if (adLoadListener == null) {
            this.c = new f<>();
        } else {
            this.c = new f<>(adLoadListener);
        }
        this.d = str;
    }

    public static void b(String str, AbstractAdLoader<U, T>.a aVar) {
        List<a> list;
        if (TextUtils.isEmpty(str) || (list = b.get(str)) == null || list.size() <= 0) {
            return;
        }
        list.remove(aVar);
    }

    private boolean b(T t) {
        String[] strArrSplit;
        String str;
        boolean zIsInitialized = BigoAdSdk.isInitialized();
        boolean z = !zIsInitialized;
        if (!zIsInitialized) {
            Activity activityB = sg.bigo.ads.common.f.b.b();
            applicationContext = activityB != null ? activityB.getApplicationContext() : null;
            if (applicationContext == null) {
                applicationContext = sg.bigo.ads.common.f.b.a();
            }
            z = applicationContext != null;
        }
        String str2 = "";
        if (z) {
            String str3 = t.a;
            if (str3 != null && !str3.isEmpty() && (strArrSplit = str3.split("-")) != null && strArrSplit.length >= 2 && (str = strArrSplit[0]) != null && !str.isEmpty()) {
                str2 = strArrSplit[0];
            }
            z = (str2 == null || str2.isEmpty()) ? false : true;
        }
        if (z) {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Initialize bigo sdk before requesting ad.");
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.2
                final /* synthetic */ AtomicBoolean a;
                final /* synthetic */ sg.bigo.ads.api.b b;

                public AnonymousClass2(AtomicBoolean atomicBoolean2, sg.bigo.ads.api.b t2) {
                    atomicBoolean = atomicBoolean2;
                    bVar = t2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        AbstractAdLoader.this.a((AbstractAdLoader) bVar);
                    }
                }
            }, 1000L);
            try {
                AdConfig.Builder builder = new AdConfig.Builder();
                builder.setAppId(str2);
                BigoAdSdk.initialize(applicationContext.getApplicationContext(), builder.build(), new BigoAdSdk.InitListener() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.3
                    final /* synthetic */ AtomicBoolean a;
                    final /* synthetic */ sg.bigo.ads.api.b b;

                    public AnonymousClass3(AtomicBoolean atomicBoolean2, sg.bigo.ads.api.b t2) {
                        atomicBoolean = atomicBoolean2;
                        bVar = t2;
                    }

                    @Override // sg.bigo.ads.BigoAdSdk.InitListener
                    public final void onInitialized() {
                        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "Bigo ads sdk initialized before ad load.");
                        if (atomicBoolean.compareAndSet(false, true)) {
                            AbstractAdLoader.this.a((AbstractAdLoader) bVar);
                        }
                    }
                });
                return z;
            } catch (Exception unused) {
                if (atomicBoolean2.compareAndSet(false, true)) {
                    a((AbstractAdLoader<U, T>) t2);
                }
            }
        }
        return z;
    }

    public U a(@NonNull sg.bigo.ads.api.b bVar, g... gVarArr) {
        return null;
    }

    @Keep
    @CallSuper
    public void loadAd(T t) {
        if (b(t)) {
            return;
        }
        a((AbstractAdLoader<U, T>) t);
    }

    public U a(g gVar) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, AbstractAdLoader<U, T>.a aVar, U u, int i, int i2, String str2) {
        if (!TextUtils.isEmpty(str)) {
            a.remove(str);
        }
        aVar.a();
        aVar.g = true;
        b(aVar.b(), aVar);
        if (aVar.c || aVar.d) {
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The error ad has been timeout or assign");
        } else {
            a(str, aVar, sg.bigo.ads.controller.loader.a.a(u), 0, i, i2, str2, false, u);
            a((AbstractAdLoader<U, T>) u, i, i2, str2);
        }
    }

    public void a(String str, AbstractAdLoader<U, T>.a aVar, c[] cVarArr, int i, int i2, int i3, String str2, boolean z, Ad ad) {
        boolean zC;
        String strD;
        h hVar;
        if (TextUtils.isEmpty(str)) {
            str = aVar.b();
        }
        String str3 = str;
        if (TextUtils.isEmpty(str3) || (hVar = i.a) == null) {
            zC = false;
            strD = null;
        } else {
            sg.bigo.ads.api.a.b bVarQ = hVar.q();
            zC = bVarQ.c(str3);
            strD = bVarQ.d(str3);
        }
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.7
            final /* synthetic */ boolean a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;
            final /* synthetic */ c[] d;
            final /* synthetic */ boolean e;
            final /* synthetic */ Ad f;
            final /* synthetic */ String g;
            final /* synthetic */ String h;
            final /* synthetic */ int i;
            final /* synthetic */ int j;
            final /* synthetic */ String k;

            public AnonymousClass7(boolean z2, int i32, a aVar2, c[] cVarArr2, boolean zC2, Ad ad2, String str32, String strD2, int i4, int i22, String str22) {
                z = z2;
                i = i32;
                aVar = aVar2;
                cVarArr = cVarArr2;
                z = zC2;
                ad = ad2;
                str = str32;
                str = strD2;
                i = i4;
                i = i22;
                str = str22;
            }

            @Override // java.lang.Runnable
            public final void run() {
                /*
                    Method dump skipped, instructions count: 405
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.loader.AbstractAdLoader.AnonymousClass7.run():void");
            }
        });
    }

    @Override // sg.bigo.ads.api.b.d.a
    public final void a(U u) {
        a((Ad) u, true);
    }

    @Override // sg.bigo.ads.api.b.d.a
    public final void a(U u, int i, int i2, String str) {
        if (u instanceof sg.bigo.ads.api.b.a) {
            ((sg.bigo.ads.api.b.a) u).a(i, i2, str);
        }
        sg.bigo.ads.common.t.a.a(2, 5, "", "Failed to load ads: (" + i + ") " + str);
        this.c.onError(new AdError(i, str));
    }

    public final void a(Ad ad, boolean z) {
        boolean z2 = ad instanceof sg.bigo.ads.api.b.a;
        if (z2) {
            ((sg.bigo.ads.api.b.a) ad).b();
        }
        if (z) {
            if (z2) {
                ((sg.bigo.ads.api.b.a) ad).c();
            }
            this.c.onAdLoaded(ad);
        }
    }

    @Override // sg.bigo.ads.api.b.d.a
    public final void a(U u, boolean z, int i, int i2, String str, boolean z2) {
    }

    public void a(l lVar, String str, @NonNull AbstractAdLoader<U, T>.a aVar, Ad ad) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.4
            final /* synthetic */ a a;
            final /* synthetic */ l b;
            final /* synthetic */ Ad c;
            final /* synthetic */ String d;

            /* renamed from: sg.bigo.ads.controller.loader.AbstractAdLoader$4$1 */
            public class AnonymousClass1 implements Runnable {
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                    aVar.l.a(ad, true);
                }
            }

            public AnonymousClass4(a aVar2, l lVar2, Ad ad2, String str2) {
                aVar = aVar2;
                lVar = lVar2;
                ad = ad2;
                str = str2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (aVar.c) {
                    b.a.a.a(lVar, ad);
                    a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
                    sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The request has been timeout before get ad from cache for session id: " + (c0824a == null ? "unknown" : c0824a.a.g.b) + ", ad: " + String.valueOf(ad));
                    return;
                }
                if (!TextUtils.isEmpty(str)) {
                    AbstractAdLoader.a.remove(str);
                }
                a.C0824a<sg.bigo.ads.api.b> c0824a2 = aVar.j;
                sg.bigo.ads.controller.loader.a.a(ad, c0824a2 == null ? "0" : c0824a2.a.g.b);
                a aVar2 = aVar;
                a.C0824a<sg.bigo.ads.api.b> c0824a3 = aVar2.j;
                if (c0824a3 != null) {
                    c0824a3.d = true;
                    if (c0824a3.f == 0) {
                        c0824a3.f = c0824a3.e;
                    }
                }
                aVar2.g = true;
                AbstractAdLoader.b(str, aVar2);
                aVar.a();
                aVar.d = true;
                c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(ad);
                a aVar22 = aVar;
                aVar22.f = cVarArrA;
                a.C0824a<sg.bigo.ads.api.b> c0824a4 = aVar22.j;
                sg.bigo.ads.controller.loader.a.a(cVarArrA, 4, c0824a4 == null ? 1 : c0824a4.f, true);
                AbstractAdLoader.this.a(str, aVar, cVarArrA, 1, 0, 0, null, true, ad);
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.4.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        aVar.l.a(ad, true);
                    }
                });
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(T r14) {
        /*
            r13 = this;
            r0 = 0
            r14.c = r0
            java.lang.String r1 = r13.d
            r14.a(r1)
            java.lang.String r6 = r14.a
            sg.bigo.ads.controller.loader.AbstractAdLoader$1 r2 = new sg.bigo.ads.controller.loader.AbstractAdLoader$1
            r4 = r13
            r7 = r6
            r3 = r13
            r5 = r14
            r2.<init>(r4, r5, r6)
            boolean r14 = a(r6)
            if (r14 == 0) goto L2b
            android.util.Pair r12 = new android.util.Pair
            r14 = 0
            r12.<init>(r5, r14)
            r9 = 1012(0x3f4, float:1.418E-42)
            r10 = 10213(0x27e5, float:1.4311E-41)
            java.lang.String r11 = "The ad is loading"
            r7 = r13
            r8 = r2
            r7.a(r8, r9, r10, r11, r12)
            return
        L2b:
            boolean r14 = android.text.TextUtils.isEmpty(r6)
            if (r14 != 0) goto L3e
            java.util.Map<java.lang.String, java.lang.Long> r14 = sg.bigo.ads.controller.loader.AbstractAdLoader.a
            long r3 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r14.put(r6, r1)
        L3e:
            boolean r14 = android.text.TextUtils.isEmpty(r6)
            r1 = 3
            java.lang.String r3 = "AbstractAdLoader"
            r7 = -1
            if (r14 != 0) goto L76
            sg.bigo.ads.api.a.h r14 = sg.bigo.ads.api.a.i.a
            if (r14 == 0) goto L76
            sg.bigo.ads.api.a.b r14 = r14.q()
            boolean r4 = r14.b(r6)
            if (r4 == 0) goto L76
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<sg.bigo.ads.controller.loader.AbstractAdLoader$a>> r4 = sg.bigo.ads.controller.loader.AbstractAdLoader.b
            java.lang.Object r9 = r4.get(r6)
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L69
            java.util.concurrent.CopyOnWriteArrayList r9 = new java.util.concurrent.CopyOnWriteArrayList
            r9.<init>()
            r4.put(r6, r9)
        L69:
            r9.add(r0, r2)
            long r9 = r14.e(r6)
            java.lang.String r14 = "Prepare for ad load, the tmax switch is on."
            sg.bigo.ads.common.t.a.a(r0, r1, r3, r14)
            goto L77
        L76:
            r9 = r7
        L77:
            sg.bigo.ads.controller.e.a$a r14 = sg.bigo.ads.BigoAdSdk.a(r5, r2)
            if (r14 == 0) goto L9c
            r2.j = r14
            int r14 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r14 <= 0) goto L9c
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r4 = "Start timeout task for "
            r14.<init>(r4)
            r14.append(r9)
            java.lang.String r4 = "s"
            r14.append(r4)
            java.lang.String r14 = r14.toString()
            sg.bigo.ads.common.t.a.a(r0, r1, r3, r14)
            a(r2, r9)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.loader.AbstractAdLoader.a(sg.bigo.ads.api.b):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(AbstractAdLoader<U, T>.a aVar, int i, int i2, @NonNull String str, @Nullable Pair<sg.bigo.ads.api.b, l> pair) {
        l lVar;
        sg.bigo.ads.api.b bVar;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        String str2;
        q qVar;
        q qVar2;
        q qVar3;
        q qVar4;
        if (pair != null) {
            bVar = (sg.bigo.ads.api.b) pair.first;
            lVar = (l) pair.second;
        } else {
            lVar = null;
            bVar = null;
        }
        if (bVar != null) {
            bVar.g.a();
        }
        String strL = lVar != null ? lVar.l() : null;
        if (TextUtils.isEmpty(strL) && bVar != null) {
            strL = bVar.a;
        }
        if (TextUtils.isEmpty(strL)) {
            strL = aVar.h;
        }
        boolean z2 = i2 == 10213;
        if (!z2 && !TextUtils.isEmpty(strL)) {
            a.remove(strL);
        }
        boolean z3 = i == 1011;
        boolean z4 = i2 == 10206;
        if (z4) {
            i3 = 3;
        } else {
            if (z2) {
                i4 = 3;
            } else if (aVar.c) {
                i4 = 2;
            } else {
                i4 = aVar.d ? 4 : 1;
            }
            a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
            int i9 = c0824a != null ? c0824a.f : 0;
            int i10 = (c0824a == null || (qVar4 = c0824a.g) == null) ? 3 : qVar4.a ? 1 : 0;
            if (c0824a == null || (qVar3 = c0824a.g) == null || !qVar3.b) {
                i5 = 4;
                i6 = i9;
                z = false;
            } else {
                i5 = 4;
                i6 = i9;
                z = true;
            }
            if (c0824a != null && (qVar2 = c0824a.g) != null) {
                i5 = qVar2.c;
            }
            if (c0824a == null || (qVar = c0824a.g) == null) {
                i7 = i10;
                i8 = i5;
                str2 = null;
            } else {
                i7 = i10;
                i8 = i5;
                str2 = qVar.d;
            }
            i3 = 3;
            sg.bigo.ads.core.d.b.a(lVar, bVar, i, i2, str, i4, i6, i7, z, i8, str2);
        }
        aVar.a();
        aVar.g = true;
        b(aVar.b(), aVar);
        if (!z4 && (aVar.c || aVar.d || z3)) {
            sg.bigo.ads.common.t.a.a(0, i3, "AbstractAdLoader", "The error ad has been timeout or assign");
        } else {
            a(strL, aVar, null, 0, i, i2, str, false, null);
            this.c.onError(new AdError(i, str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CallSuper
    public final void a(AbstractAdLoader<U, T>.a aVar, int i, l lVar, @NonNull sg.bigo.ads.api.b bVar, @NonNull g... gVarArr) {
        Ad adA = bVar.e() ? a(bVar, gVarArr) : a((g) k.b(gVarArr));
        if (adA == null) {
            a(aVar.b(), (AbstractAdLoader<U, T>.a) aVar, (AbstractAdLoader<U, T>.a) null, 1005, 1009, "Unmatched ad type.");
            return;
        }
        if (!(adA instanceof d)) {
            a(lVar == null ? null : lVar.l(), (AbstractAdLoader<U, T>.a) aVar, (AbstractAdLoader<U, T>.a) adA, 1024, 1010, "Unknown ad.");
            return;
        }
        a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
        if (c0824a != null) {
            c0824a.e = 3;
        }
        c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(adA);
        int i2 = aVar.c ? 2 : aVar.d ? 4 : 1;
        a.C0824a<sg.bigo.ads.api.b> c0824a2 = aVar.j;
        sg.bigo.ads.controller.loader.a.a(cVarArrA, i2, c0824a2 == null ? 0 : c0824a2.f, false);
        ((d) adA).a(new b<U, T>() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.5
            final /* synthetic */ a a;
            final /* synthetic */ int b;
            final /* synthetic */ l c;

            public AnonymousClass5(a aVar2, int i3, l lVar2) {
                aVar = aVar2;
                i = i3;
                lVar = lVar2;
            }

            @Override // sg.bigo.ads.controller.loader.AbstractAdLoader.b
            public final AbstractAdLoader<U, T> a() {
                return AbstractAdLoader.this;
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final void a(Ad u2) {
                sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.controller.loader.AbstractAdLoader.6
                    final /* synthetic */ l a;
                    final /* synthetic */ a b;
                    final /* synthetic */ int c;
                    final /* synthetic */ Ad d;

                    public AnonymousClass6(l lVar2, a aVar2, int i3, Ad u22) {
                        lVar = lVar2;
                        aVar = aVar2;
                        i = i3;
                        ad = u22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        l lVar2 = lVar;
                        String strL = lVar2 == null ? null : lVar2.l();
                        if (!TextUtils.isEmpty(strL)) {
                            AbstractAdLoader.a.remove(strL);
                        }
                        a aVar2 = aVar;
                        aVar2.g = true;
                        AbstractAdLoader.b(strL, aVar2);
                        aVar.a();
                        AbstractAdLoader<U, T>.a aVar22 = aVar;
                        if (aVar22.c) {
                            AbstractAdLoader.this.a(aVar22, lVar, ad, 1);
                        } else if (aVar22.d) {
                            AbstractAdLoader.this.a(aVar22, lVar, ad, 2);
                        } else {
                            AbstractAdLoader.this.a(strL, aVar22, sg.bigo.ads.controller.loader.a.a(ad), 1, 0, 0, null, true, ad);
                            AbstractAdLoader.this.a(ad, true);
                        }
                    }
                });
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final void a(U u, int i3, int i22, String str) {
                AbstractAdLoader abstractAdLoader = AbstractAdLoader.this;
                l lVar2 = lVar;
                abstractAdLoader.a(lVar2 == null ? null : lVar2.l(), aVar, (a) u, i3, i22, str);
            }

            @Override // sg.bigo.ads.api.b.d.a
            public final void a(U u, boolean z, int i3, int i22, String str, boolean z2) {
            }
        });
    }

    private static void a(AbstractAdLoader<U, T>.a aVar, long j) {
        sg.bigo.ads.common.n.d.a(3, aVar.m, j * 1000);
    }

    @CallSuper
    public final void a(AbstractAdLoader<U, T>.a aVar, l lVar, @NonNull Ad ad, int i) {
        List<a> list;
        a.C0824a<sg.bigo.ads.api.b> c0824a = aVar.j;
        String str = c0824a == null ? "unknown" : c0824a.a.g.b;
        sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The ad timeout for session id: ".concat(String.valueOf(str)));
        if (lVar != null) {
            String strL = lVar.l();
            if (TextUtils.isEmpty(strL)) {
                strL = aVar.b();
            }
            if (TextUtils.isEmpty(strL)) {
                return;
            }
            c[] cVarArrA = sg.bigo.ads.controller.loader.a.a(ad);
            for (int i2 = 0; cVarArrA != null && i2 < cVarArrA.length; i2++) {
                c cVar = cVarArrA[i2];
                cVar.T();
                cVar.c(i);
                cVar.S();
            }
            a aVarRemove = (TextUtils.isEmpty(strL) || (list = b.get(strL)) == null || list.size() <= 0) ? null : list.remove(0);
            if (aVarRemove != null) {
                a(lVar, strL, aVarRemove, ad);
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The timeout ad fill to another request for session id: ".concat(String.valueOf(str)));
                return;
            }
            sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The timeout ad put in cache for session id: " + str + ", ad: " + String.valueOf(ad));
            a(ad, false);
            b.a.a.a(lVar, ad);
        }
    }

    private static boolean a(String str) {
        h hVar;
        if (!TextUtils.isEmpty(str) && (hVar = i.a) != null && hVar.q().i(str)) {
            long j = i.a.q().j(str);
            if (j < 0) {
                return false;
            }
            if (j == 0 && a.containsKey(str)) {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The slot request stop due to single ad mode.");
                return true;
            }
            long j2 = j * 1000;
            Long l = a.get(str);
            if (l != null && SystemClock.elapsedRealtime() - l.longValue() < j2) {
                sg.bigo.ads.common.t.a.a(0, 3, "AbstractAdLoader", "The slot request stop due to single ad mode.");
                return true;
            }
        }
        return false;
    }
}
