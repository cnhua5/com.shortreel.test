package com.kwai.network.library.crash.handler;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import android.util.Printer;
import androidx.annotation.Keep;
import com.kwai.network.a.e9;
import com.kwai.network.a.fa;
import com.kwai.network.a.h9;
import com.kwai.network.a.i8;
import com.kwai.network.a.i9;
import com.kwai.network.a.l8;
import com.kwai.network.a.l9;
import com.kwai.network.a.m9;
import com.kwai.network.a.nd;
import com.kwai.network.a.s9;
import com.kwai.network.a.v9;
import com.kwai.network.a.w8;
import com.kwai.network.library.crash.model.message.AnrExceptionMessage;
import com.kwai.network.library.crash.model.message.AnrReason;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class AnrHandler extends m9 {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static long f13319oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final int f13320oOooooOooo = Process.myPid();

    /* renamed from: com.kwai.network.library.crash.handler.AnrHandler$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO implements Printer {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ StringBuilder f13321oOooOoOooO;

        public oOooOoOooO(StringBuilder sb) {
            this.f13321oOooOoOooO = sb;
        }

        @Override // android.util.Printer
        public void println(String str) {
            StringBuilder sb = this.f13321oOooOoOooO;
            sb.append(str);
            sb.append("\n");
        }
    }

    /* renamed from: com.kwai.network.library.crash.handler.AnrHandler$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C5452oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final AnrHandler f13322oOooOoOooO = new AnrHandler();
    }

    static {
        Pattern.compile("-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}");
        w8.a(21);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static AnrHandler m11890oOOoooOOoo() {
        return C5452oOooooOooo.f13322oOooOoOooO;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m11891oOoOoOoO(String str, File file) {
        nd.a("AnrHandler", "ANR getAnrReasonInner");
        v9 v9Var = C5452oOooooOooo.f13322oOooOoOooO.h;
        if (str != null) {
            try {
                long jLastModified = new File(str).lastModified();
                if (Math.abs(jLastModified - f13319oOooOoOooO) < 10000) {
                    return;
                } else {
                    f13319oOooOoOooO = jLastModified;
                }
            } catch (Throwable th) {
                if (v9Var != null) {
                    th.toString();
                    return;
                }
                return;
            }
        }
        ActivityManager activityManager = (ActivityManager) h9.a.a.b.i.getSystemService("activity");
        if (activityManager == null) {
            return;
        }
        ActivityManager.ProcessErrorStateInfo processErrorStateInfo = null;
        for (int i = 0; i < 20; i++) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.ProcessErrorStateInfo next = it.next();
                    if (next.condition == 2) {
                        processErrorStateInfo = next;
                        break;
                    }
                }
            }
            if (processErrorStateInfo != null) {
                break;
            }
            Thread.sleep(500L);
        }
        if (processErrorStateInfo != null && processErrorStateInfo.pid == f13320oOooooOooo) {
            AnrReason anrReason = new AnrReason();
            anrReason.a = processErrorStateInfo.tag;
            anrReason.b = processErrorStateInfo.shortMsg;
            anrReason.c = processErrorStateInfo.longMsg;
            fa.a(file, anrReason.toJson().toString());
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static synchronized void m11892oOooOoOooO(String str, int i) {
        nd.a("AnrHandler", "ANR dumpAnr tracePath=" + str + " index=" + i);
        AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
        AnrHandler anrHandler = C5452oOooooOooo.f13322oOooOoOooO;
        File file = anrHandler.c;
        boolean z = true;
        try {
            if (!file.exists() && !file.mkdirs()) {
                nd.a("AnrHandler", "ANR dumpAnr create dir failed.");
                anrExceptionMessage.o += "create " + file.getPath() + " failed!\n";
                z = false;
            }
            if (str != null && z) {
                StringBuilder sb = new StringBuilder();
                String str2 = m9.i;
                sb.append(str2);
                sb.append("-");
                sb.append(i);
                sb.append(".dump");
                l8.b(new File(str), new File(file, sb.toString()));
                fa.d(new File(file, str2 + "-" + i + ".log"));
            }
            fa.a((Throwable) null, anrExceptionMessage, h9.a.a.b.i);
            fa.a(anrExceptionMessage, 3);
            i9 i9Var = anrHandler.a;
            if (i9Var != null) {
                if (anrHandler == null) {
                    throw null;
                }
                i9Var.a(3, anrExceptionMessage);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m11893oOooooOooo(String str, int i, AnrExceptionMessage anrExceptionMessage, boolean z) throws Throwable {
        nd.a("AnrHandler", "ANR dumpAnrReason tracePath=" + str + " index=" + i + " dirReady=" + z);
        AnrHandler anrHandler = C5452oOooooOooo.f13322oOooOoOooO;
        v9 v9Var = anrHandler.h;
        try {
            File file = anrHandler.c;
            StringBuilder sb = new StringBuilder();
            Looper.getMainLooper().dump(new oOooOoOooO(sb), "");
            anrExceptionMessage.H = sb.substring(0, sb.length() - 1);
            String string = anrExceptionMessage.toJson().toString();
            StringBuilder sb2 = new StringBuilder();
            String str2 = m9.i;
            sb2.append(str2);
            sb2.append("-");
            sb2.append(i);
            sb2.append(".dump");
            File file2 = new File(file, sb2.toString());
            if (z) {
                File file3 = new File(file, str2 + "-" + i + ".msg");
                File file4 = new File(file, str2 + "-" + i + ".minfo");
                fa.a(file3, string);
                anrHandler.a(file);
                if (v9Var != null) {
                    anrExceptionMessage.toString();
                }
                fa.a(v9Var, "AnrHandler", file2);
                anrHandler.a();
                fa.c(file4);
            } else if (v9Var != null) {
                if (str != null) {
                    ((e9.a) v9Var).a(anrExceptionMessage, null);
                }
                anrExceptionMessage.toString();
            }
            File file5 = new File(file, str2 + "-" + i + ".anr");
            nd.a("AnrHandler", "ANR getAnrReason");
            if (str == null) {
                i8.a(new l9(file5), 0L, TimeUnit.MILLISECONDS);
            } else {
                m11891oOoOoOoO(str, file5);
            }
        } catch (Throwable th) {
            nd.d(th);
            if (v9Var != null) {
                fa.a(th);
            }
        }
    }

    @Keep
    public static void onCallFromNative(int i) {
        nd.a("AnrHandler", "ANR onCallFromNative index=" + i);
        m11892oOooOoOooO(null, i);
    }

    @Override // com.kwai.network.a.m9
    public void a(File[] fileArr, CountDownLatch countDownLatch) {
        s9 s9Var = new s9();
        s9Var.a = this.h;
        for (File file : fileArr) {
            s9Var.a(file, countDownLatch);
        }
    }
}
