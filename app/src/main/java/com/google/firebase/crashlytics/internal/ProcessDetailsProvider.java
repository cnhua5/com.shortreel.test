package com.google.firebase.crashlytics.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p333oooooooo.AbstractC6781OoOoOoOo;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/crashlytics/internal/ProcessDetailsProvider;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "LooooɶooooΧɶ/OoOoƒOoOoतƒ$O000oŠO000o͗Š$oOOooşoOOooವş$oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "oOOooşoOOooವş", "(Landroid/content/Context;)Ljava/util/List;", "O000oŠO000o͗Š", "(Landroid/content/Context;)LooooɶooooΧɶ/OoOoƒOoOoतƒ$O000oŠO000o͗Š$oOOooşoOOooವş$oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "", KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_PROCESSNAME, "", "pid", "importance", "", "isDefaultProcess", "oOoooĚoOoooюĚ", "(Ljava/lang/String;IIZ)LooooɶooooΧɶ/OoOoƒOoOoतƒ$O000oŠO000o͗Š$oOOooşoOOooವş$oOooOęoOooOၑę$oOoOŞoOoO๓Ş;", "O00ooťO00ooӂť", "()Ljava/lang/String;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessDetailsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessDetailsProvider.kt\ncom/google/firebase/crashlytics/internal/ProcessDetailsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n774#2:95\n865#2,2:96\n1557#2:98\n1628#2,3:99\n1#3:102\n*S KotlinDebug\n*F\n+ 1 ProcessDetailsProvider.kt\ncom/google/firebase/crashlytics/internal/ProcessDetailsProvider\n*L\n43#1:95\n43#1:96,2\n47#1:98\n47#1:99,3\n*E\n"})
/* loaded from: classes5.dex */
public final class ProcessDetailsProvider {

    /* renamed from: oOooOęoOooOၑę */
    public static final ProcessDetailsProvider f12693oOooOoOooO = new ProcessDetailsProvider();

    private ProcessDetailsProvider() {
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static /* synthetic */ AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO m11353oOoOoOoO(ProcessDetailsProvider processDetailsProvider, String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return processDetailsProvider.m11358oOooooOooo(str, i, i2, z);
    }

    /* renamed from: O000oŠO000o͗Š */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO m11354O000oO000o(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = m11356oOOoooOOoo(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO) next).mo19513oOoOoOoO() == iMyPid) {
                break;
            }
        }
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO oooooooo = (AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO) next;
        return oooooooo == null ? m11353oOoOoOoO(this, m11355O00ooO00oo(), iMyPid, 0, false, 12, null) : oooooooo;
    }

    /* renamed from: O00ooťO00ooӂť */
    public final String m11355O00ooO00oo() {
        String processName;
        int i = Build.VERSION.SDK_INT;
        if (i <= 33) {
            return (i < 28 || (processName = Application.getProcessName()) == null) ? "" : processName;
        }
        String strMyProcessName = Process.myProcessName();
        Intrinsics.checkNotNull(strMyProcessName);
        return strMyProcessName;
    }

    /* renamed from: oOOooşoOOooವş */
    public final List m11356oOOoooOOoo(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listEmptyList;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (listEmptyList = activityManager.getRunningAppProcesses()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(listEmptyList);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            arrayList2.add(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.m19626oOooOoOooO().mo19515O000oO000o(runningAppProcessInfo.processName).mo19516oOOoooOOoo(runningAppProcessInfo.pid).mo19517oOoOoOoO(runningAppProcessInfo.importance).mo19519oOooooOooo(Intrinsics.areEqual(runningAppProcessInfo.processName, str)).mo19518oOooOoOooO());
        }
        return arrayList2;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO m11357oOooOoOooO(String processName, int i, int i2) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        return m11353oOoOoOoO(this, processName, i, i2, false, 8, null);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO m11358oOooooOooo(String str, int pid, int importance, boolean isDefaultProcess) {
        Intrinsics.checkNotNullParameter(str, "processName");
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO ooooooooMo19518oOooOoOooO = AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.oOooOoOooO.oOoOoOoO.m19626oOooOoOooO().mo19515O000oO000o(str).mo19516oOOoooOOoo(pid).mo19517oOoOoOoO(importance).mo19519oOooooOooo(isDefaultProcess).mo19518oOooOoOooO();
        Intrinsics.checkNotNullExpressionValue(ooooooooMo19518oOooOoOooO, "build(...)");
        return ooooooooMo19518oOooOoOooO;
    }
}
