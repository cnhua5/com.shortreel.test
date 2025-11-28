package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import p015O0O0oO0O0o.oOooOoOooO;
import p313ooOOoooOOo.AbstractC6650O0oOoO0oOo;
import p313ooOOoooOOo.OOo0OOo0;

@RequiresApi(api = 21)
/* loaded from: classes4.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        OOo0OOo0.m18854O00ooO00oo(getApplicationContext());
        AbstractC6650O0oOoO0oOo.oOooOoOooO ooooooooooMo18844oOOoooOOoo = AbstractC6650O0oOoO0oOo.m18838oOooOoOooO().mo18847oOooooOooo(string).mo18844oOOoooOOoo(oOooOoOooO.m113oOooooOooo(i));
        if (string2 != null) {
            ooooooooooMo18844oOOoooOOoo.mo18845oOoOoOoO(Base64.decode(string2, 0));
        }
        OOo0OOo0.m18856oOoOoOoO().m18857O000oO000o().m19340O0o0oO0o0o(ooooooooooMo18844oOOoooOOoo.mo18846oOooOoOooO(), i2, new Runnable() { // from class: ooooȏoooo࣢ȏ.O000oŠO000o͗Š
            @Override // java.lang.Runnable
            public final void run() {
                this.f19331oOOoooOOoo.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
