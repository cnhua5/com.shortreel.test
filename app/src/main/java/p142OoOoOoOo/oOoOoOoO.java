package p142OoOoOoOo;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: OoOo̮OoOoԐ̮.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes6.dex */
public class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public ExecutorService f4234oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public ScheduledThreadPoolExecutor f4235oOooooOooo;

    /* renamed from: OoOo̮OoOoԐ̮.oOoOŞoOoO๓Ş$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final oOoOoOoO f4236oOooOoOooO = new oOoOoOoO();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final oOoOoOoO m3523oOooOoOooO() {
        return oOooOoOooO.f4236oOooOoOooO;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m3524oOooooOooo(Runnable runnable) {
        m3523oOooOoOooO().f4234oOooOoOooO.execute(runnable);
    }

    public oOoOoOoO() {
        if (this.f4234oOooOoOooO == null) {
            this.f4234oOooOoOooO = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);
            this.f4235oOooooOooo = new ScheduledThreadPoolExecutor(1, new ThreadPoolExecutor.DiscardPolicy());
        }
    }
}
