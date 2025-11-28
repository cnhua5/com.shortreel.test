package p153OooOOOooOO;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import com.google.firebase.sessions.api.CrashEventReceiver;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p153OooOOOooOO.C1399OoO0oOoO0o;
import p169OooOoo.InterfaceC1452oOooOoOooO;
import p185o00Oo00O.O0O0oO0O0o;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p303oo0ooo0o.InterfaceC6598oOooOoOooO;
import p303oo0ooo0o.O00ooO00oo;
import p320ooOoooOo.AbstractC6682oOooooOooo;
import p325ooo0ooo0.C6692O0o0oO0o0o;
import p333oooooooo.AbstractC6781OoOoOoOo;
import p333oooooooo.OoOoOOoOoO;

/* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C1391O0oOoO0oOo {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final FilenameFilter f4457OOOoOOOo = new FilenameFilter() { // from class: OooOOɲOooOOҍɲ.O0oOOŲO0oOOࢲŲ
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static final Charset f4458OOo0OOo0 = Charset.forName("UTF-8");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final CrashlyticsWorkers f4459O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Ooo00Ooo00 f4460O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final O0O0oO0O0o f4461O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C1415oOooOoOooO f4462O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final p325ooo0ooo0.O000oO000o f4463O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final InterfaceC6598oOooOoOooO f4464O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final InterfaceC1452oOooOoOooO f4465O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final C1388O0o0oO0o0o f4466O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final o000o000 f4467O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public C1399OoO0oOoO0o f4468O0oO0O0oO0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C6692O0o0oO0o0o f4474oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Oo0o0Oo0o0 f4475oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f4476oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final OoOO0OoOO0 f4477oOooooOooo;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public InterfaceC6335O0OooO0Ooo f4469O0oOOO0oOO = null;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final TaskCompletionSource f4470O0oOoO0oOo = new TaskCompletionSource();

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final TaskCompletionSource f4471O0oo0O0oo0 = new TaskCompletionSource();

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final TaskCompletionSource f4473O0ooO0oo = new TaskCompletionSource();

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final AtomicBoolean f4472O0oooO0ooo = new AtomicBoolean(false);

    /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o implements Callable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ long f4479oOOoooOOoo;

        public O000oO000o(long j) {
            this.f4479oOOoooOOoo = j;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f4479oOOoooOOoo);
            C1391O0oOoO0oOo.this.f4465O0o00O0o00.mo4203oOooOoOooO("_ae", bundle);
            return null;
        }
    }

    /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements SuccessContinuation {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Task f4480oOooOoOooO;

        /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$oOOooşoOOooವş$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements SuccessContinuation {
            public oOooOoOooO() {
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Task then(p196o0O0o0O0.oOOoooOOoo oooooooooo) {
                if (oooooooooo == null) {
                    O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Received null app settings at app startup. Cannot send cached reports");
                    return Tasks.forResult(null);
                }
                C1391O0oOoO0oOo.this.m3814OooOoOooOo();
                C1391O0oOoO0oOo.this.f4467O0o0oO0o0o.m3958Oo0OoOo0Oo(C1391O0oOoO0oOo.this.f4459O000oO000o.common);
                C1391O0oOoO0oOo.this.f4473O0ooO0oo.trySetResult(null);
                return Tasks.forResult(null);
            }
        }

        public oOOoooOOoo(Task task) {
            this.f4480oOooOoOooO = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Task then(Boolean bool) {
            if (bool.booleanValue()) {
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Sending cached crash reports...");
                C1391O0oOoO0oOo.this.f4477oOooooOooo.m3896oOoOoOoO(bool.booleanValue());
                return this.f4480oOooOoOooO.onSuccessTask(C1391O0oOoO0oOo.this.f4459O000oO000o.common, new oOooOoOooO());
            }
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Deleting cached crash reports...");
            C1391O0oOoO0oOo.m3786O0oo0O0oo0(C1391O0oOoO0oOo.this.m3812Ooo0OOoo0O());
            C1391O0oOoO0oOo.this.f4467O0o0oO0o0o.m3957Oo0OOOo0OO();
            C1391O0oOoO0oOo.this.f4473O0ooO0oo.trySetResult(null);
            return Tasks.forResult(null);
        }
    }

    /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements SuccessContinuation {
        public oOoOoOoO() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Task then(Void r1) {
            return Tasks.forResult(Boolean.TRUE);
        }
    }

    /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C1392oOooOoOooO implements C1399OoO0oOoO0o.oOooOoOooO {
        public C1392oOooOoOooO() {
        }

        @Override // p153OooOOOooOO.C1399OoO0oOoO0o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo3828oOooOoOooO(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, Thread thread, Throwable th) throws Throwable {
            C1391O0oOoO0oOo.this.m3808OoOoOOoOoO(interfaceC6335O0OooO0Ooo, thread, th);
        }
    }

    /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class CallableC1393oOooooOooo implements Callable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Throwable f4485O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ Thread f4486O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC6335O0OooO0Ooo f4487O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final /* synthetic */ boolean f4488O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ long f4490oOOoooOOoo;

        /* renamed from: OooOOɲOooOOҍɲ.O0oOoųO0oOoৈų$oOoooĚoOoooюĚ$oOooOęoOooOၑę, reason: invalid class name */
        public class oOooOoOooO implements SuccessContinuation {

            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final /* synthetic */ String f4491oOooOoOooO;

            public oOooOoOooO(String str) {
                this.f4491oOooOoOooO = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Task then(p196o0O0o0O0.oOOoooOOoo oooooooooo) {
                if (oooooooooo != null) {
                    return Tasks.whenAll((Task<?>[]) new Task[]{C1391O0oOoO0oOo.this.m3814OooOoOooOo(), C1391O0oOoO0oOo.this.f4467O0o0oO0o0o.m3959Oo0o0Oo0o0(C1391O0oOoO0oOo.this.f4459O000oO000o.common, CallableC1393oOooooOooo.this.f4488O0OOoO0OOo ? this.f4491oOooOoOooO : null)});
                }
                O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Received null app settings, cannot send reports at crash time.");
                return Tasks.forResult(null);
            }
        }

        public CallableC1393oOooooOooo(long j, Throwable th, Thread thread, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, boolean z) {
            this.f4490oOOoooOOoo = j;
            this.f4485O000oO000o = th;
            this.f4486O00ooO00oo = thread;
            this.f4487O0O0oO0O0o = interfaceC6335O0OooO0Ooo;
            this.f4488O0OOoO0OOo = z;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Task call() throws IOException {
            long jM3790OoOO0OoOO0 = C1391O0oOoO0oOo.m3790OoOO0OoOO0(this.f4490oOOoooOOoo);
            String strM3806Oo0oOOo0oO = C1391O0oOoO0oOo.this.m3806Oo0oOOo0oO();
            if (strM3806Oo0oOOo0oO == null) {
                O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Tried to write a fatal exception while no session was open.");
                return Tasks.forResult(null);
            }
            C1391O0oOoO0oOo.this.f4475oOoOoOoO.m3854oOooOoOooO();
            C1391O0oOoO0oOo.this.f4467O0o0oO0o0o.m3954OOo0OOo0(this.f4485O000oO000o, this.f4486O00ooO00oo, strM3806Oo0oOOo0oO, jM3790OoOO0OoOO0);
            C1391O0oOoO0oOo.this.m3802OOoOOOoO(this.f4490oOOoooOOoo);
            C1391O0oOoO0oOo.this.m3798O0oooO0ooo(this.f4487O0O0oO0O0o);
            C1391O0oOoO0oOo.this.m3801OOo0OOo0(new O0OOoO0OOo().m3731oOoOoOoO(), Boolean.valueOf(this.f4488O0OOoO0OOo));
            return !C1391O0oOoO0oOo.this.f4477oOooooOooo.m3895oOOoooOOoo() ? Tasks.forResult(null) : this.f4487O0O0oO0O0o.mo16842oOooooOooo().onSuccessTask(C1391O0oOoO0oOo.this.f4459O000oO000o.common, new oOooOoOooO(strM3806Oo0oOOo0oO));
        }
    }

    public C1391O0oOoO0oOo(Context context, Ooo00Ooo00 ooo00Ooo00, OoOO0OoOO0 ooOO0OoOO0, O0O0oO0O0o o0O0oO0O0o, Oo0o0Oo0o0 oo0o0Oo0o0, C1415oOooOoOooO c1415oOooOoOooO, C6692O0o0oO0o0o c6692O0o0oO0o0o, p325ooo0ooo0.O000oO000o o000oO000o, o000o000 o000o000Var, InterfaceC6598oOooOoOooO interfaceC6598oOooOoOooO, InterfaceC1452oOooOoOooO interfaceC1452oOooOoOooO, C1388O0o0oO0o0o c1388O0o0oO0o0o, CrashlyticsWorkers crashlyticsWorkers) {
        this.f4476oOooOoOooO = context;
        this.f4460O00ooO00oo = ooo00Ooo00;
        this.f4477oOooooOooo = ooOO0OoOO0;
        this.f4461O0O0oO0O0o = o0O0oO0O0o;
        this.f4475oOoOoOoO = oo0o0Oo0o0;
        this.f4462O0OOoO0OOo = c1415oOooOoOooO;
        this.f4474oOOoooOOoo = c6692O0o0oO0o0o;
        this.f4463O0Oo0O0Oo0 = o000oO000o;
        this.f4464O0OooO0Ooo = interfaceC6598oOooOoOooO;
        this.f4465O0o00O0o00 = interfaceC1452oOooOoOooO;
        this.f4466O0o0OO0o0O = c1388O0o0oO0o0o;
        this.f4467O0o0oO0o0o = o000o000Var;
        this.f4459O000oO000o = crashlyticsWorkers;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static OoOoOOoOoO.oOooOoOooO m3783O0oO0O0oO0(Ooo00Ooo00 ooo00Ooo00, C1415oOooOoOooO c1415oOooOoOooO) {
        return OoOoOOoOoO.oOooOoOooO.m19588oOooooOooo(ooo00Ooo00.m3912O00ooO00oo(), c1415oOooOoOooO.f4595O00ooO00oo, c1415oOooOoOooO.f4596O0O0oO0O0o, ooo00Ooo00.mo3921oOooOoOooO().mo3927oOoOoOoO(), EnumC1403OoOoOoOo.m3907oOooooOooo(c1415oOooOoOooO.f4598oOOoooOOoo).m3908oOoOoOoO(), c1415oOooOoOooO.f4597O0OOoO0OOo);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static OoOoOOoOoO.AbstractC6780oOooooOooo m3784O0oOOO0oOO(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return OoOoOOoOoO.AbstractC6780oOooooOooo.m19589oOoOoOoO(O0Oo0O0Oo0.m3738O0o00O0o00(), Build.MODEL, Runtime.getRuntime().availableProcessors(), O0Oo0O0Oo0.m3759oOooooOooo(context), statFs.getBlockCount() * statFs.getBlockSize(), O0Oo0O0Oo0.m3751Oo0OOOo0OO(), O0Oo0O0Oo0.m3739O0o0OO0o0O(), Build.MANUFACTURER, Build.PRODUCT);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static OoOoOOoOoO.oOoOoOoO m3785O0oOoO0oOo() {
        return OoOoOOoOoO.oOoOoOoO.m19587oOooOoOooO(Build.VERSION.RELEASE, Build.VERSION.CODENAME, O0Oo0O0Oo0.m3752Oo0OoOo0Oo());
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static void m3786O0oo0O0oo0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static boolean m3787Oo0o0Oo0o0() throws ClassNotFoundException {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static List m3788OoO0oOoO0o(p303oo0ooo0o.O0O0oO0O0o o0O0oO0O0o, String str, O0O0oO0O0o o0O0oO0O0o2, byte[] bArr) {
        File fileM16337O0oo0O0oo0 = o0O0oO0O0o2.m16337O0oo0O0oo0(str, "user-data");
        File fileM16337O0oo0O0oo02 = o0O0oO0O0o2.m16337O0oo0O0oo0(str, "keys");
        File fileM16337O0oo0O0oo03 = o0O0oO0O0o2.m16337O0oo0O0oo0(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new O0O0oO0O0o("logs_file", "logs", bArr));
        arrayList.add(new C1402OoOooOoOoo("crash_meta_file", "metadata", o0O0oO0O0o.mo18607O0O0oO0O0o()));
        arrayList.add(new C1402OoOooOoOoo("session_meta_file", "session", o0O0oO0O0o.mo18606O00ooO00oo()));
        arrayList.add(new C1402OoOooOoOoo("app_meta_file", "app", o0O0oO0O0o.mo18608oOOoooOOoo()));
        arrayList.add(new C1402OoOooOoOoo("device_meta_file", "device", o0O0oO0O0o.mo18610oOooOoOooO()));
        arrayList.add(new C1402OoOooOoOoo("os_meta_file", "os", o0O0oO0O0o.mo18605O000oO000o()));
        arrayList.add(m3793OoooOooo(o0O0oO0O0o));
        arrayList.add(new C1402OoOooOoOoo("user_meta_file", "user", fileM16337O0oo0O0oo0));
        arrayList.add(new C1402OoOooOoOoo("keys_file", "keys", fileM16337O0oo0O0oo02));
        arrayList.add(new C1402OoOooOoOoo("rollouts_file", "rollouts", fileM16337O0oo0O0oo03));
        return arrayList;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static long m3789OoO0OoO0() {
        return m3790OoOO0OoOO0(System.currentTimeMillis());
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static long m3790OoOO0OoOO0(long j) {
        return j / 1000;
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static boolean m3791Oooo0Oooo0(String str, File file, AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        if (file == null || !file.exists()) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("No minidump data found for session " + str);
        }
        if (abstractC6787oOooOoOooO == null) {
            O00ooO00oo.m18593O00ooO00oo().m18595O0O0oO0O0o("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && abstractC6787oOooOoOooO == null;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static byte[] m3792OoooOOoooO(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static InterfaceC1406OooOoOooOo m3793OoooOooo(p303oo0ooo0o.O0O0oO0O0o o0O0oO0O0o) {
        File fileMo18609oOoOoOoO = o0O0oO0O0o.mo18609oOoOoOoO();
        return (fileMo18609oOoOoOoO == null || !fileMo18609oOoOoOoO.exists()) ? new O0O0oO0O0o("minidump_file", "minidump", new byte[]{0}) : new C1402OoOooOoOoo("minidump_file", "minidump", fileMo18609oOoOoOoO);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m3798O0oooO0ooo(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) throws IOException {
        m3800OOOoOOOo(false, interfaceC6335O0OooO0Ooo, false);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean m3799O0ooO0oo() {
        CrashlyticsWorkers.m11364oOoOoOoO();
        if (!this.f4475oOoOoOoO.m3853oOoOoOoO()) {
            String strM3806Oo0oOOo0oO = m3806Oo0oOOo0oO();
            return strM3806Oo0oOOo0oO != null && this.f4464O0OooO0Ooo.mo18616oOOoooOOoo(strM3806Oo0oOOo0oO);
        }
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Found previous crash marker.");
        this.f4475oOoOoOoO.m3852oOOoooOOoo();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m3800OOOoOOOo(boolean z, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, boolean z2) throws IOException {
        String str;
        CrashlyticsWorkers.m11364oOoOoOoO();
        ArrayList arrayList = new ArrayList(this.f4467O0o0oO0o0o.m3950O0oo0O0oo0());
        if (arrayList.size() <= z) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z ? 1 : 0);
        if (z2 && interfaceC6335O0OooO0Ooo.mo16841oOooOoOooO().f17071oOooooOooo.f17074oOooooOooo) {
            m3823o00Oo00O(str2);
        } else {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("ANR feature disabled.");
        }
        if (z2 && this.f4464O0OooO0Ooo.mo18616oOOoooOOoo(str2)) {
            m3804Oo0OOOo0OO(str2);
        }
        if (z != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f4466O0o0OO0o0O.m3769O000oO000o(null);
            str = null;
        }
        this.f4467O0o0oO0o0o.m3947O0o0oO0o0o(m3789OoO0OoO0(), str);
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final void m3801OOo0OOo0(String str, Boolean bool) {
        long jM3789OoO0OoO0 = m3789OoO0OoO0();
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Opening a new session with ID " + str);
        this.f4464O0OooO0Ooo.mo18617oOoOoOoO(str, String.format(Locale.US, "Crashlytics Android SDK/%s", C1397Oo0OoOo0Oo.m3835O0o0oO0o0o()), jM3789OoO0OoO0, OoOoOOoOoO.m19586oOooooOooo(m3783O0oO0O0oO0(this.f4460O00ooO00oo, this.f4462O0OOoO0OOo), m3785O0oOoO0oOo(), m3784O0oOOO0oOO(this.f4476oOooOoOooO)));
        if (bool.booleanValue() && str != null) {
            this.f4474oOOoooOOoo.m19158O0o0oO0o0o(str);
        }
        this.f4463O0Oo0O0Oo0.m19072O000oO000o(str);
        this.f4466O0o0OO0o0O.m3769O000oO000o(str);
        this.f4467O0o0oO0o0o.m3952O0ooO0oo(str, jM3789OoO0OoO0);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m3802OOoOOOoO(long j) throws IOException {
        try {
            if (this.f4461O0O0oO0O0o.m16327O0O0oO0O0o(".ae" + j).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Could not create app exception marker file.", e);
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m3803Oo00oOo00o(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) {
        this.f4469O0oOOO0oOO = interfaceC6335O0OooO0Ooo;
        m3815OooooOoooo(str);
        C1399OoO0oOoO0o c1399OoO0oOoO0o = new C1399OoO0oOoO0o(new C1392oOooOoOooO(), interfaceC6335O0OooO0Ooo, uncaughtExceptionHandler, this.f4464O0OooO0Ooo);
        this.f4468O0oO0O0oO0 = c1399OoO0oOoO0o;
        Thread.setDefaultUncaughtExceptionHandler(c1399OoO0oOoO0o);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final void m3804Oo0OOOo0OO(String str) throws IOException {
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Finalizing native report for session " + str);
        p303oo0ooo0o.O0O0oO0O0o o0O0oO0O0oMo18618oOooOoOooO = this.f4464O0OooO0Ooo.mo18618oOooOoOooO(str);
        File fileMo18609oOoOoOoO = o0O0oO0O0oMo18618oOooOoOooO.mo18609oOoOoOoO();
        AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooOMo18611oOooooOooo = o0O0oO0O0oMo18618oOooOoOooO.mo18611oOooooOooo();
        if (m3791Oooo0Oooo0(str, fileMo18609oOoOoOoO, abstractC6787oOooOoOooOMo18611oOooooOooo)) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("No native core present");
            return;
        }
        long jLastModified = fileMo18609oOoOoOoO.lastModified();
        p325ooo0ooo0.O000oO000o o000oO000o = new p325ooo0ooo0.O000oO000o(this.f4461O0O0oO0O0o, str);
        File fileM16331O0o00O0o00 = this.f4461O0O0oO0O0o.m16331O0o00O0o00(str);
        if (!fileM16331O0o00O0o00.isDirectory()) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Couldn't create directory to store native session files, aborting.");
            return;
        }
        m3802OOoOOOoO(jLastModified);
        List listM3788OoO0oOoO0o = m3788OoO0oOoO0o(o0O0oO0O0oMo18618oOooOoOooO, str, this.f4461O0O0oO0O0o, o000oO000o.m19078oOooooOooo());
        AbstractC1407Oooo0Oooo0.m3931oOooooOooo(fileM16331O0o00O0o00, listM3788OoO0oOoO0o);
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("CrashlyticsController#finalizePreviousNativeSession");
        this.f4467O0o0oO0o0o.m3946O0o0OO0o0O(str, listM3788OoO0oOoO0o, abstractC6787oOooOoOooOMo18611oOooooOooo);
        o000oO000o.m19077oOooOoOooO();
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public boolean m3805Oo0OoOo0Oo(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo) {
        CrashlyticsWorkers.m11364oOoOoOoO();
        if (m3811Ooo00Ooo00()) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Finalizing previously open sessions.");
        try {
            m3800OOOoOOOo(true, interfaceC6335O0OooO0Ooo, true);
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final String m3806Oo0oOOo0oO() {
        SortedSet sortedSetM3950O0oo0O0oo0 = this.f4467O0o0oO0o0o.m3950O0oo0O0oo0();
        if (sortedSetM3950O0oo0O0oo0.isEmpty()) {
            return null;
        }
        return (String) sortedSetM3950O0oo0O0oo0.first();
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final InputStream m3807OoO0OOoO0O(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) {
            return classLoader.getResourceAsStream(str);
        }
        O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Couldn't get Class Loader");
        return null;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public void m3808OoOoOOoOoO(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, Thread thread, Throwable th) throws Throwable {
        m3809OoOooOoOoo(interfaceC6335O0OooO0Ooo, thread, th, false);
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public synchronized void m3809OoOooOoOoo(InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, Thread thread, Throwable th, boolean z) throws Throwable {
        Throwable th2;
        try {
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
            if (!z) {
                try {
                    CrashEventReceiver.m11613oOooooOooo();
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            }
            Task taskM19019O000oO000o = this.f4459O000oO000o.common.m19019O000oO000o(new CallableC1393oOooooOooo(System.currentTimeMillis(), th, thread, interfaceC6335O0OooO0Ooo, z));
            if (!z) {
                try {
                    o00O0o00O0.m3963oOooooOooo(taskM19019O000oO000o);
                } catch (TimeoutException unused) {
                    O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e) {
                    O00ooO00oo.m18593O00ooO00oo().m18594O000oO000o("Error handling uncaught exception", e);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public String m3810OoOoOoOo() throws IOException {
        String strM3746O0ooO0oo = O0Oo0O0Oo0.m3746O0ooO0oo(this.f4476oOooOoOooO);
        if (strM3746O0ooO0oo != null) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Read version control info from string resource");
            return Base64.encodeToString(strM3746O0ooO0oo.getBytes(f4458OOo0OOo0), 0);
        }
        InputStream inputStreamM3807OoO0OOoO0O = m3807OoO0OOoO0O("META-INF/version-control-info.textproto");
        if (inputStreamM3807OoO0OOoO0O == null) {
            if (inputStreamM3807OoO0OOoO0O != null) {
                inputStreamM3807OoO0OOoO0O.close();
            }
            O00ooO00oo.m18593O00ooO00oo().m18595O0O0oO0O0o("No version control information found");
            return null;
        }
        try {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Read version control info from file");
            String strEncodeToString = Base64.encodeToString(m3792OoooOOoooO(inputStreamM3807OoO0OOoO0O), 0);
            inputStreamM3807OoO0OOoO0O.close();
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                inputStreamM3807OoO0OOoO0O.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public boolean m3811Ooo00Ooo00() {
        C1399OoO0oOoO0o c1399OoO0oOoO0o = this.f4468O0oO0O0oO0;
        return c1399OoO0oOoO0o != null && c1399OoO0oOoO0o.m3884oOooOoOooO();
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public List m3812Ooo0OOoo0O() {
        return this.f4461O0O0oO0O0o.m16328O0OOoO0OOo(f4457OOOoOOOo);
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final Task m3813Ooo0oOoo0o(long j) {
        if (m3787Oo0o0Oo0o0()) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new O000oO000o(j));
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public final Task m3814OooOoOooOo() {
        ArrayList arrayList = new ArrayList();
        for (File file : m3812Ooo0OOoo0O()) {
            try {
                arrayList.add(m3813Ooo0oOoo0o(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public void m3815OooooOoooo(final String str) {
        this.f4459O000oO000o.common.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.O0oO0űO0oO0ƙű
            @Override // java.lang.Runnable
            public final void run() {
                this.f4456oOOoooOOoo.m3801OOo0OOo0(str, Boolean.FALSE);
            }
        });
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public void m3816o0000o0000() {
        try {
            String strM3810OoOoOoOo = m3810OoOoOoOo();
            if (strM3810OoOoOoOo != null) {
                m3817o000Oo000O("com.crashlytics.version-control-info", strM3810OoOoOoOo);
                O00ooO00oo.m18593O00ooO00oo().m18595O0O0oO0O0o("Saved version control info");
            }
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Unable to save version control info", e);
        }
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public void m3817o000Oo000O(String str, String str2) {
        try {
            this.f4474oOOoooOOoo.m19157O0o0OO0o0O(str, str2);
        } catch (IllegalArgumentException e) {
            Context context = this.f4476oOooOoOooO;
            if (context != null && O0Oo0O0Oo0.m3749OOoOOOoO(context)) {
                throw e;
            }
            O00ooO00oo.m18593O00ooO00oo().m18601oOOoooOOoo("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public void m3818o000oo000o(Task task) {
        if (this.f4467O0o0oO0o0o.m3949O0oOoO0oOo()) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Crash reports are available to be sent.");
            m3820o00O0o00O0().onSuccessTask(this.f4459O000oO000o.common, new oOOoooOOoo(task));
        } else {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("No crash reports are available to be sent.");
            this.f4470O0oOoO0oOo.trySetResult(Boolean.FALSE);
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public void m3819o000o000(Map map) {
        this.f4474oOOoooOOoo.m19156O0o00O0o00(map);
    }

    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    public final Task m3820o00O0o00O0() {
        if (this.f4477oOooooOooo.m3895oOOoooOOoo()) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Automatic data collection is enabled. Allowing upload.");
            this.f4470O0oOoO0oOo.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Automatic data collection is disabled.");
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Notifying that unsent reports are available.");
        this.f4470O0oOoO0oOo.trySetResult(Boolean.TRUE);
        Task taskOnSuccessTask = this.f4477oOooooOooo.m3893O0OOoO0OOo().onSuccessTask(new oOoOoOoO());
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Waiting for send/deleteUnsentReports to be called.");
        return AbstractC6682oOooooOooo.m19023oOooooOooo(taskOnSuccessTask, this.f4471O0oo0O0oo0.getTask());
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public void m3821o00OOo00OO(Thread thread, Throwable th, Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (m3811Ooo00Ooo00()) {
            return;
        }
        long jM3790OoOO0OoOO0 = m3790OoOO0OoOO0(jCurrentTimeMillis);
        String strM3806Oo0oOOo0oO = m3806Oo0oOOo0oO();
        if (strM3806Oo0oOOo0oO == null) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f4467O0o0oO0o0o.m3955OOoOOOoO(th, thread, new EventMetadata(strM3806Oo0oOOo0oO, jM3790OoOO0OoOO0, map));
        }
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public void m3822o00Ooo00Oo(long j, String str) {
        if (m3811Ooo00Ooo00()) {
            return;
        }
        this.f4463O0Oo0O0Oo0.m19074O0O0oO0O0o(j, str);
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public final void m3823o00Oo00O(String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("ANR feature enabled, but device is API " + i);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f4476oOooOoOooO.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f4467O0o0oO0o0o.m3956Oo00oOo00o(str, historicalProcessExitReasons, new p325ooo0ooo0.O000oO000o(this.f4461O0O0oO0O0o, str), C6692O0o0oO0o0o.m19146O0Oo0O0Oo0(str, this.f4461O0O0oO0O0o, this.f4459O000oO000o));
        } else {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("No ApplicationExitInfo available. Session: " + str);
        }
    }
}
