package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import p149Ooo0Ooo0.ScheduledExecutorServiceC1373O0oOOO0oOO;
import p149Ooo0Ooo0.ThreadFactoryC1384oOooooOooo;
import p233o0ooo0oo.InterfaceC6468oOooooOooo;
import p280oOoOoOoO.InterfaceC6538oOooOoOooO;
import p280oOoOoOoO.InterfaceC6539oOooooOooo;
import p280oOoOoOoO.oOoOoOoO;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.OOOoOOOo;
import p286oOoooOoo.oOOoooOOoo;

@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes5.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: oOooOęoOooOၑę */
    public static final OOOoOOOo f12686oOooOoOooO = new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: Ooo0ɬOoo0ଏɬ.O0oo0ŴO0oo0ဉŴ
        @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
        public final Object get() {
            return ExecutorsRegistrar.m11345O0o0oO0o0o(Executors.newFixedThreadPool(4, ExecutorsRegistrar.m11343O0o00O0o00("Firebase Background", 10, ExecutorsRegistrar.m11341O0Oo0O0Oo0())));
        }
    });

    /* renamed from: oOoooĚoOoooюĚ */
    public static final OOOoOOOo f12687oOooooOooo = new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: Ooo0ɬOoo0ଏɬ.O0ooŵO0ooॷŵ
        @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
        public final Object get() {
            return ExecutorsRegistrar.m11345O0o0oO0o0o(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.m11343O0o00O0o00("Firebase Lite", 0, ExecutorsRegistrar.m11344O0o0OO0o0O())));
        }
    });

    /* renamed from: oOoOŞoOoO๓Ş */
    public static final OOOoOOOo f12685oOoOoOoO = new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: Ooo0ɬOoo0ଏɬ.O0oooŷO0oooـŷ
        @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
        public final Object get() {
            return ExecutorsRegistrar.m11345O0o0oO0o0o(Executors.newCachedThreadPool(ExecutorsRegistrar.m11342O0OooO0Ooo("Firebase Blocking", 11)));
        }
    });

    /* renamed from: oOOooşoOOooವş */
    public static final OOOoOOOo f12684oOOoooOOoo = new OOOoOOOo(new InterfaceC6468oOooooOooo() { // from class: Ooo0ɬOoo0ଏɬ.OOOoźOOOoօź
        @Override // p233o0ooo0oo.InterfaceC6468oOooooOooo
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m11342O0OooO0Ooo("Firebase Scheduler", 0));
        }
    });

    /* renamed from: O000oŠO000o͗Š */
    public static /* synthetic */ ScheduledExecutorService m11337O000oO000o(oOOoooOOoo oooooooooo) {
        return (ScheduledExecutorService) f12685oOoOoOoO.get();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static /* synthetic */ ScheduledExecutorService m11339O0O0oO0O0o(oOOoooOOoo oooooooooo) {
        return (ScheduledExecutorService) f12686oOooOoOooO.get();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static StrictMode.ThreadPolicy m11341O0Oo0O0Oo0() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        builderDetectNetwork.detectResourceMismatches();
        if (i >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    /* renamed from: O0OooūO0Oooېū */
    public static ThreadFactory m11342O0OooO0Ooo(String str, int i) {
        return new ThreadFactoryC1384oOooooOooo(str, i, null);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static ThreadFactory m11343O0o00O0o00(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new ThreadFactoryC1384oOooooOooo(str, i, threadPolicy);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static StrictMode.ThreadPolicy m11344O0o0OO0o0O() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static ScheduledExecutorService m11345O0o0oO0o0o(ExecutorService executorService) {
        return new ScheduledExecutorServiceC1373O0oOOO0oOO(executorService, (ScheduledExecutorService) f12684oOOoooOOoo.get());
    }

    /* renamed from: oOooOęoOooOၑę */
    public static /* synthetic */ ScheduledExecutorService m11348oOooOoOooO(oOOoooOOoo oooooooooo) {
        return (ScheduledExecutorService) f12687oOooooOooo.get();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C6559oOoOoOoO.m18298O00ooO00oo(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, ScheduledExecutorService.class), C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, ExecutorService.class), C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, Executor.class)).m18316O000oO000o(new O0O0oO0O0o() { // from class: Ooo0ɬOoo0ଏɬ.OOo0ŻOOo0૭Ż
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return ExecutorsRegistrar.m11339O0O0oO0O0o(oooooooooo);
            }
        }).m18322oOoOoOoO(), C6559oOoOoOoO.m18298O00ooO00oo(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, ScheduledExecutorService.class), C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, ExecutorService.class), C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, Executor.class)).m18316O000oO000o(new O0O0oO0O0o() { // from class: Ooo0ɬOoo0ଏɬ.OOoOŽOOoOࣗŽ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return ExecutorsRegistrar.m11337O000oO000o(oooooooooo);
            }
        }).m18322oOoOoOoO(), C6559oOoOoOoO.m18298O00ooO00oo(C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, ScheduledExecutorService.class), C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, ExecutorService.class), C6557Oo0oOOo0oO.m18289oOooOoOooO(oOoOoOoO.class, Executor.class)).m18316O000oO000o(new O0O0oO0O0o() { // from class: Ooo0ɬOoo0ଏɬ.Oo00oƀOo00oરƀ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return ExecutorsRegistrar.m11348oOooOoOooO(oooooooooo);
            }
        }).m18322oOoOoOoO(), C6559oOoOoOoO.m18297O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(p280oOoOoOoO.oOOoooOOoo.class, Executor.class)).m18316O000oO000o(new O0O0oO0O0o() { // from class: Ooo0ɬOoo0ଏɬ.Oo0OOƂOo0OOஐƂ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return EnumC1381Oo0oOOo0oO.INSTANCE;
            }
        }).m18322oOoOoOoO());
    }
}
