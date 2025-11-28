package p153OooOOOooOO;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.work.impl.utils.oOooOoOooO;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.FirebaseInstallationId;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import p185o00Oo00O.O0O0oO0O0o;
import p189o00oo00o.C6329oOooooOooo;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p213o0Oo0O.oOOoooOOoo;
import p303oo0ooo0o.O00ooO00oo;
import p325ooo0ooo0.C6692O0o0oO0o0o;
import p325ooo0ooo0.O000oO000o;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: OooOOɲOooOOҍɲ.o000ơo000ࠦơ, reason: invalid class name */
/* loaded from: classes5.dex */
public class o000o000 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C6692O0o0oO0o0o f4583O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final Ooo00Ooo00 f4584O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final CrashlyticsWorkers f4585O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O000oO000o f4586oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final C6329oOooooOooo f4587oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C1398Oo0oOOo0oO f4588oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final p185o00Oo00O.O000oO000o f4589oOooooOooo;

    public o000o000(C1398Oo0oOOo0oO c1398Oo0oOOo0oO, p185o00Oo00O.O000oO000o o000oO000o, C6329oOooooOooo c6329oOooooOooo, O000oO000o o000oO000o2, C6692O0o0oO0o0o c6692O0o0oO0o0o, Ooo00Ooo00 ooo00Ooo00, CrashlyticsWorkers crashlyticsWorkers) {
        this.f4588oOooOoOooO = c1398Oo0oOOo0oO;
        this.f4589oOooooOooo = o000oO000o;
        this.f4587oOoOoOoO = c6329oOooooOooo;
        this.f4586oOOoooOOoo = o000oO000o2;
        this.f4583O000oO000o = c6692O0o0oO0o0o;
        this.f4584O00ooO00oo = ooo00Ooo00;
        this.f4585O0O0oO0O0o = crashlyticsWorkers;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO m3935O0OOoO0OOo(ApplicationExitInfo applicationExitInfo) throws IOException {
        String strM3936O0Oo0O0Oo0 = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strM3936O0Oo0O0Oo0 = m3936O0Oo0O0Oo0(traceInputStream);
            }
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e);
        }
        return AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO.m19641oOooOoOooO().mo19666oOoOoOoO(applicationExitInfo.getImportance()).mo19659O000oO000o(applicationExitInfo.getProcessName()).mo19661O0O0oO0O0o(applicationExitInfo.getReason()).mo19663O0Oo0O0Oo0(applicationExitInfo.getTimestamp()).mo19665oOOoooOOoo(applicationExitInfo.getPid()).mo19660O00ooO00oo(applicationExitInfo.getPss()).mo19662O0OOoO0OOo(applicationExitInfo.getRss()).mo19664O0OooO0Ooo(strM3936O0Oo0O0Oo0).mo19667oOooOoOooO();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m3936O0Oo0O0Oo0(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static o000o000 m3937O0OooO0Ooo(Context context, Ooo00Ooo00 ooo00Ooo00, O0O0oO0O0o o0O0oO0O0o, C1415oOooOoOooO c1415oOooOoOooO, O000oO000o o000oO000o, C6692O0o0oO0o0o c6692O0o0oO0o0o, oOOoooOOoo oooooooooo, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, C1410OoooOooo c1410OoooOooo, C1388O0o0oO0o0o c1388O0o0oO0o0o, CrashlyticsWorkers crashlyticsWorkers) {
        return new o000o000(new C1398Oo0oOOo0oO(context, ooo00Ooo00, c1415oOooOoOooO, oooooooooo, interfaceC6335O0OooO0Ooo), new p185o00Oo00O.O000oO000o(o0O0oO0O0o, interfaceC6335O0OooO0Ooo, c1388O0o0oO0o0o), C6329oOooooOooo.m16806oOooooOooo(context, interfaceC6335O0OooO0Ooo, c1410OoooOooo), o000oO000o, c6692O0o0oO0o0o, ooo00Ooo00, crashlyticsWorkers);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static List m3938O0oOOO0oOO(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(AbstractC6781OoOoOoOo.oOoOoOoO.m19640oOooOoOooO().mo19355oOooooOooo((String) entry.getKey()).mo19353oOoOoOoO((String) entry.getValue()).mo19354oOooOoOooO());
        }
        Collections.sort(arrayList, new Comparator() { // from class: OooOOɲOooOOҍɲ.o0000Ơo0000ୋƠ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((AbstractC6781OoOoOoOo.oOoOoOoO) obj).mo19352oOooooOooo().compareTo(((AbstractC6781OoOoOoOo.oOoOoOoO) obj2).mo19352oOooooOooo());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m3940oOooOoOooO(o000o000 o000o000Var, AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo, EventMetadata eventMetadata, boolean z) {
        o000o000Var.getClass();
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("disk worker: log non-fatal event to persistence");
        o000o000Var.f4589oOooooOooo.m16313Oo00oOo00o(oooooooooo, eventMetadata.getSessionId(), z);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m3942O000oO000o(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo, O000oO000o o000oO000o, C6692O0o0oO0o0o c6692O0o0oO0o0o, Map map) {
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC6783oOooooOooo abstractC6783oOooooOoooMo19428O0OOoO0OOo = oooooooooo.mo19428O0OOoO0OOo();
        String strM19076oOoOoOoO = o000oO000o.m19076oOoOoOoO();
        if (strM19076oOoOoOoO != null) {
            abstractC6783oOooooOoooMo19428O0OOoO0OOo.mo19435oOOoooOOoo(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC0725oOOoooOOoo.m19623oOooOoOooO().mo19535oOooooOooo(strM19076oOoOoOoO).mo19534oOooOoOooO());
        } else {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("No log data to include with this event.");
        }
        List listM3938O0oOOO0oOO = m3938O0oOOO0oOO(c6692O0o0oO0o0o.m19152O000oO000o(map));
        List listM3938O0oOOO0oOO2 = m3938O0oOOO0oOO(c6692O0o0oO0o0o.m19153O00ooO00oo());
        if (!listM3938O0oOOO0oOO.isEmpty() || !listM3938O0oOOO0oOO2.isEmpty()) {
            abstractC6783oOooooOoooMo19428O0OOoO0OOo.mo19438oOooooOooo(oooooooooo.mo19431oOooooOooo().mo19443O0Oo0O0Oo0().mo19447O000oO000o(listM3938O0oOOO0oOO).mo19449O0O0oO0O0o(listM3938O0oOOO0oOO2).mo19453oOooOoOooO());
        }
        return abstractC6783oOooooOoooMo19428O0OOoO0OOo.mo19437oOooOoOooO();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m3943O00ooO00oo(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo, Map map) {
        return m3944O0O0oO0O0o(m3942O000oO000o(oooooooooo, this.f4586oOOoooOOoo, this.f4583O000oO000o, map), this.f4583O000oO000o);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m3944O0O0oO0O0o(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo, C6692O0o0oO0o0o c6692O0o0oO0o0o) {
        List listM19154O0O0oO0O0o = c6692O0o0oO0o0o.m19154O0O0oO0O0o();
        if (listM19154O0O0oO0O0o.isEmpty()) {
            return oooooooooo;
        }
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.AbstractC6783oOooooOooo abstractC6783oOooooOoooMo19428O0OOoO0OOo = oooooooooo.mo19428O0OOoO0OOo();
        abstractC6783oOooooOoooMo19428O0OOoO0OOo.mo19432O000oO000o(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo.O00ooO00oo.m19622oOooOoOooO().mo19552oOooooOooo(listM19154O0O0oO0O0o).mo19551oOooOoOooO());
        return abstractC6783oOooooOoooMo19428O0OOoO0OOo.mo19437oOooOoOooO();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final AbstractC1400OoO0OoO0 m3945O0o00O0o00(AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0) {
        if (abstractC1400OoO0OoO0.mo3889oOooooOooo().mo19595O0OOoO0OOo() != null && abstractC1400OoO0OoO0.mo3889oOooooOooo().mo19594O0O0oO0O0o() != null) {
            return abstractC1400OoO0OoO0;
        }
        FirebaseInstallationId firebaseInstallationIdM3920oOOoooOOoo = this.f4584O00ooO00oo.m3920oOOoooOOoo(true);
        return AbstractC1400OoO0OoO0.m3886oOooOoOooO(abstractC1400OoO0OoO0.mo3889oOooooOooo().m19607OOOoOOOo(firebaseInstallationIdM3920oOOoooOOoo.getFid()).m19605O0oooO0ooo(firebaseInstallationIdM3920oOOoooOOoo.getAuthToken()), abstractC1400OoO0OoO0.mo3887oOOoooOOoo(), abstractC1400OoO0OoO0.mo3888oOoOoOoO());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m3946O0o0OO0o0O(String str, List list, AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC6781OoOoOoOo.oOOoooOOoo.AbstractC6786oOooooOooo abstractC6786oOooooOoooMo3725oOooooOooo = ((InterfaceC1406OooOoOooOo) it.next()).mo3725oOooooOooo();
            if (abstractC6786oOooooOoooMo3725oOooooOooo != null) {
                arrayList.add(abstractC6786oOooooOoooMo3725oOooooOooo);
            }
        }
        this.f4589oOooooOooo.m16307O0o0OO0o0O(str, AbstractC6781OoOoOoOo.oOOoooOOoo.m19638oOooOoOooO().mo19360oOooooOooo(Collections.unmodifiableList(arrayList)).mo19359oOooOoOooO(), abstractC6787oOooOoOooO);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m3947O0o0oO0o0o(long j, String str) {
        this.f4589oOooooOooo.m16306O0o00O0o00(str, j);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final ApplicationExitInfo m3948O0oO0O0oO0(String str, List list) {
        long jM16310O0oo0O0oo0 = this.f4589oOooooOooo.m16310O0oo0O0oo0(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM5851oOooOoOooO = oOooOoOooO.m5851oOooOoOooO(it.next());
            if (applicationExitInfoM5851oOooOoOooO.getTimestamp() < jM16310O0oo0O0oo0) {
                return null;
            }
            if (applicationExitInfoM5851oOooOoOooO.getReason() == 6) {
                return applicationExitInfoM5851oOooOoOooO;
            }
        }
        return null;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m3949O0oOoO0oOo() {
        return this.f4589oOooooOooo.m16311O0ooO0oo();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public SortedSet m3950O0oo0O0oo0() {
        return this.f4589oOooooOooo.m16309O0oOoO0oOo();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final boolean m3951O0oooO0ooo(Task task) {
        if (!task.isSuccessful()) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Crashlytics report could not be enqueued to DataTransport", task.getException());
            return false;
        }
        AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0 = (AbstractC1400OoO0OoO0) task.getResult();
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Crashlytics report successfully enqueued to DataTransport: " + abstractC1400OoO0OoO0.mo3887oOOoooOOoo());
        File fileMo3888oOoOoOoO = abstractC1400OoO0OoO0.mo3888oOoOoOoO();
        if (fileMo3888oOoOoOoO.delete()) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Deleted report file: " + fileMo3888oOoOoOoO.getPath());
            return true;
        }
        O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Crashlytics could not delete report file: " + fileMo3888oOoOoOoO.getPath());
        return true;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m3952O0ooO0oo(String str, long j) {
        this.f4589oOooooOooo.m16314Oo0OOOo0OO(this.f4588oOooOoOooO.m3858O000oO000o(str, j));
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m3953OOOoOOOo(Throwable th, Thread thread, String str, final EventMetadata eventMetadata, boolean z) {
        final boolean zEquals = str.equals("crash");
        final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo ooooooooooM3943O00ooO00oo = m3943O00ooO00oo(this.f4588oOooOoOooO.m3879oOOoooOOoo(th, thread, str, eventMetadata.getTimestamp(), 4, 8, z), eventMetadata.getAdditionalCustomKeys());
        if (z) {
            this.f4589oOooooOooo.m16313Oo00oOo00o(ooooooooooM3943O00ooO00oo, eventMetadata.getSessionId(), zEquals);
        } else {
            this.f4585O0O0oO0O0o.diskWrite.m19020oOOoooOOoo(new Runnable() { // from class: OooOOɲOooOOҍɲ.OooooƞOooooלƞ
                @Override // java.lang.Runnable
                public final void run() {
                    o000o000.m3940oOooOoOooO(this.f4579oOOoooOOoo, ooooooooooM3943O00ooO00oo, eventMetadata, zEquals);
                }
            });
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m3954OOo0OOo0(Throwable th, Thread thread, String str, long j) {
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Persisting fatal event for session " + str);
        m3953OOOoOOOo(th, thread, "crash", new EventMetadata(str, j), true);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public void m3955OOoOOOoO(Throwable th, Thread thread, EventMetadata eventMetadata) {
        O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Persisting non-fatal event for session " + eventMetadata.getSessionId());
        m3953OOOoOOOo(th, thread, "error", eventMetadata, false);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m3956Oo00oOo00o(String str, List list, O000oO000o o000oO000o, C6692O0o0oO0o0o c6692O0o0oO0o0o) {
        ApplicationExitInfo applicationExitInfoM3948O0oO0O0oO0 = m3948O0oO0O0oO0(str, list);
        if (applicationExitInfoM3948O0oO0O0oO0 == null) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo ooooooooooM3880oOoOoOoO = this.f4588oOooOoOooO.m3880oOoOoOoO(m3935O0OOoO0OOo(applicationExitInfoM3948O0oO0O0oO0));
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Persisting anr for session " + str);
        this.f4589oOooooOooo.m16313Oo00oOo00o(m3944O0O0oO0O0o(m3960oOOoooOOoo(ooooooooooM3880oOoOoOoO, o000oO000o, c6692O0o0oO0o0o), c6692O0o0oO0o0o), str, true);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m3957Oo0OOOo0OO() {
        this.f4589oOooooOooo.m16304O0Oo0O0Oo0();
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public Task m3958Oo0OoOo0Oo(Executor executor) {
        return m3959Oo0o0Oo0o0(executor, null);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public Task m3959Oo0o0Oo0o0(Executor executor, String str) {
        List<AbstractC1400OoO0OoO0> listM16312OOo0OOo0 = this.f4589oOooooOooo.m16312OOo0OOo0();
        ArrayList arrayList = new ArrayList();
        for (AbstractC1400OoO0OoO0 abstractC1400OoO0OoO0 : listM16312OOo0OOo0) {
            if (str == null || str.equals(abstractC1400OoO0OoO0.mo3887oOOoooOOoo())) {
                arrayList.add(this.f4587oOoOoOoO.m16807oOoOoOoO(m3945O0o00O0o00(abstractC1400OoO0OoO0), str != null).continueWith(executor, new Continuation() { // from class: OooOOɲOooOOҍɲ.OoooOƟOoooOˡƟ
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return Boolean.valueOf(this.f4575oOooOoOooO.m3951O0oooO0ooo(task));
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo m3960oOOoooOOoo(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo, O000oO000o o000oO000o, C6692O0o0oO0o0o c6692O0o0oO0o0o) {
        return m3942O000oO000o(oooooooooo, o000oO000o, c6692O0o0oO0o0o, Collections.EMPTY_MAP);
    }
}
