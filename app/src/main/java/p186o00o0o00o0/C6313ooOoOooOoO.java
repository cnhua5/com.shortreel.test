package p186o00o0o00o0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bytedance.applog.log.LoggerImpl;
import java.util.concurrent.CountDownLatch;

/* renamed from: o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ */
/* loaded from: classes3.dex */
public final class C6313ooOoOooOoO {

    /* renamed from: oOOooşoOOooವş */
    public final Context f16867oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final InterfaceC6314oOooooOooo f16868oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final CountDownLatch f16869oOooOoOooO = new CountDownLatch(1);

    /* renamed from: oOoooĚoOoooюĚ */
    public final Intent f16870oOooooOooo;

    /* renamed from: o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ$oOoooĚoOoooюĚ */
    public interface InterfaceC6314oOooooOooo {
    }

    public C6313ooOoOooOoO(Context context, Intent intent, InterfaceC6314oOooooOooo interfaceC6314oOooooOooo) {
        this.f16867oOOoooOOoo = context;
        this.f16870oOooooOooo = intent;
        this.f16868oOoOoOoO = interfaceC6314oOooooOooo;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m16679oOooOoOooO(oOooOoOooO oooooooooo) {
        if (oooooooooo != null) {
            try {
                this.f16867oOOoooOOoo.unbindService(oooooooooo);
            } catch (Throwable th) {
                LoggerImpl.global().error(1, "Oaid#Release connection failed", th, new Object[0]);
            }
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ.ooOoOȄooOoOͿȄ$oOooOęoOooOၑę */
    public class oOooOoOooO implements ServiceConnection {

        /* renamed from: O000oŠO000o͗Š */
        public final InterfaceC6314oOooooOooo f16871O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public Object f16872O00ooO00oo;

        /* renamed from: oOOooşoOOooವş */
        public final CountDownLatch f16873oOOoooOOoo;

        public oOooOoOooO(C6313ooOoOooOoO c6313ooOoOooOoO, CountDownLatch countDownLatch, InterfaceC6314oOooooOooo interfaceC6314oOooooOooo) {
            this.f16873oOOoooOOoo = countDownLatch;
            this.f16871O000oO000o = interfaceC6314oOooooOooo;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LoggerImpl.global().debug(1, "Oaid#ServiceBlockBinder#onServiceConnected " + componentName, new Object[0]);
            try {
                this.f16872O00ooO00oo = ((p193o0O0Oo0O0O.oOooOoOooO) this.f16871O000oO000o).m16816oOooOoOooO(iBinder);
                try {
                    this.f16873oOOoooOOoo.countDown();
                } catch (Exception e) {
                    LoggerImpl.global().error(1, "Oaid#count down failed", e, new Object[0]);
                }
            } catch (Throwable th) {
                try {
                    LoggerImpl.global().error(1, "Oaid#ServiceBlockBinder#onServiceConnected", th, new Object[0]);
                    try {
                        this.f16873oOOoooOOoo.countDown();
                    } catch (Exception e2) {
                        LoggerImpl.global().error(1, "Oaid#count down failed", e2, new Object[0]);
                    }
                } catch (Throwable th2) {
                    try {
                        this.f16873oOOoooOOoo.countDown();
                    } catch (Exception e3) {
                        LoggerImpl.global().error(1, "Oaid#count down failed", e3, new Object[0]);
                    }
                    throw th2;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LoggerImpl.global().debug(1, "Oaid#ServiceBlockBinder#onServiceDisconnected" + componentName, new Object[0]);
            try {
                this.f16873oOOoooOOoo.countDown();
            } catch (Exception e) {
                LoggerImpl.global().error(1, "Oaid#countDown failed", e, new Object[0]);
            }
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
        }
    }
}
