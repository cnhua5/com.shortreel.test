package p331oooooooo;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;
import p015O0O0oO0O0o.oOooOoOooO;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p330oooooooooo.InterfaceC6727oOOoooOOoo;

/* renamed from: ooooȏoooo࣢ȏ.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOOoooOOoo implements Oo0OOOo0OO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final O00ooO00oo f19391oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f19392oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final InterfaceC6727oOOoooOOoo f19393oOooooOooo;

    public oOOoooOOoo(Context context, InterfaceC6727oOOoooOOoo interfaceC6727oOOoooOOoo, O00ooO00oo o00ooO00oo) {
        this.f19392oOooOoOooO = context;
        this.f19393oOooooOooo = interfaceC6727oOOoooOOoo;
        this.f19391oOoOoOoO = o00ooO00oo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m19349oOOoooOOoo(JobScheduler jobScheduler, int i, int i2) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i3 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int m19350oOoOoOoO(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f19392oOooOoOooO.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(abstractC6650O0oOoO0oOo.mo18843oOooooOooo().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo())).array());
        if (abstractC6650O0oOoO0oOo.mo18842oOoOoOoO() != null) {
            adler32.update(abstractC6650O0oOoO0oOo.mo18842oOoOoOoO());
        }
        return (int) adler32.getValue();
    }

    @Override // p331oooooooo.Oo0OOOo0OO
    /* renamed from: oOooOęoOooOၑę */
    public void mo19347oOooOoOooO(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, int i) {
        mo19348oOooooOooo(abstractC6650O0oOoO0oOo, i, false);
    }

    @Override // p331oooooooo.Oo0OOOo0OO
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo19348oOooooOooo(AbstractC6650O0oOoO0oOo abstractC6650O0oOoO0oOo, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.f19392oOooOoOooO, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f19392oOooOoOooO.getSystemService("jobscheduler");
        int iM19350oOoOoOoO = m19350oOoOoOoO(abstractC6650O0oOoO0oOo);
        if (!z && m19349oOOoooOOoo(jobScheduler, iM19350oOoOoOoO, i)) {
            p323ooo0oooo0o.oOooOoOooO.m19032oOooooOooo("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC6650O0oOoO0oOo);
            return;
        }
        long jMo19259O0OOoO0OOo = this.f19393oOooooOooo.mo19259O0OOoO0OOo(abstractC6650O0oOoO0oOo);
        JobInfo.Builder builderM19312oOoOoOoO = this.f19391oOoOoOoO.m19312oOoOoOoO(new JobInfo.Builder(iM19350oOoOoOoO, componentName), abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo(), jMo19259O0OOoO0OOo, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", abstractC6650O0oOoO0oOo.mo18843oOooooOooo());
        persistableBundle.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, oOooOoOooO.m112oOooOoOooO(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo()));
        if (abstractC6650O0oOoO0oOo.mo18842oOoOoOoO() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC6650O0oOoO0oOo.mo18842oOoOoOoO(), 0));
        }
        builderM19312oOoOoOoO.setExtras(persistableBundle);
        p323ooo0oooo0o.oOooOoOooO.m19030oOoOoOoO("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC6650O0oOoO0oOo, Integer.valueOf(iM19350oOoOoOoO), Long.valueOf(this.f19391oOoOoOoO.m19309O0O0oO0O0o(abstractC6650O0oOoO0oOo.mo18841oOOoooOOoo(), jMo19259O0OOoO0OOo, i)), Long.valueOf(jMo19259O0OOoO0OOo), Integer.valueOf(i));
        jobScheduler.schedule(builderM19312oOoOoOoO.build());
    }
}
