package com.google.android.exoplayer2.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import p109Oo0OOo0O.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class PlatformScheduler implements oOOoooOOoo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final int f11550oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final JobScheduler f11551oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int f11552oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final ComponentName f11553oOooooOooo;

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int iM9758O000oO000o = new Requirements(extras.getInt("requirements")).m9758O000oO000o(this);
            if (iM9758O000oO000o == 0) {
                AbstractC6462OooOoOooOo.m17662oOO0OoOO0O(this, new Intent((String) AbstractC6466oOooOoOooO.m17693O000oO000o(extras.getString("service_action"))).setPackage((String) AbstractC6466oOooOoOooO.m17693O000oO000o(extras.getString("service_package"))));
                return false;
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("PlatformScheduler", "Requirements not met: " + iM9758O000oO000o);
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    static {
        f11550oOOoooOOoo = (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 ? 16 : 0) | 15;
    }

    public PlatformScheduler(Context context, int i) {
        Context applicationContext = context.getApplicationContext();
        this.f11552oOooOoOooO = i;
        this.f11553oOooooOooo = new ComponentName(applicationContext, (Class<?>) PlatformSchedulerService.class);
        this.f11551oOoOoOoO = (JobScheduler) AbstractC6466oOooOoOooO.m17693O000oO000o((JobScheduler) applicationContext.getSystemService("jobscheduler"));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static JobInfo m9756oOoOoOoO(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements requirementsM9769oOooOoOooO = requirements.m9769oOooOoOooO(f11550oOOoooOOoo);
        if (!requirementsM9769oOooOoOooO.equals(requirements)) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("PlatformScheduler", "Ignoring unsupported requirements: " + (requirementsM9769oOooOoOooO.m9759O00ooO00oo() ^ requirements.m9759O00ooO00oo()));
        }
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        if (requirements.m9767OOo0OOo0()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.m9764O0oOoO0oOo()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.m9763O0o0oO0o0o());
        builder.setRequiresCharging(requirements.m9760O0O0oO0O0o());
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 && requirements.m9766O0oooO0ooo()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str);
        persistableBundle.putString("service_package", str2);
        persistableBundle.putInt("requirements", requirements.m9759O00ooO00oo());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    @Override // p109Oo0OOo0O.oOOoooOOoo
    public boolean cancel() {
        this.f11551oOoOoOoO.cancel(this.f11552oOooOoOooO);
        return true;
    }

    @Override // p109Oo0OOo0O.oOOoooOOoo
    /* renamed from: oOooOęoOooOၑę */
    public Requirements mo2275oOooOoOooO(Requirements requirements) {
        return requirements.m9769oOooOoOooO(f11550oOOoooOOoo);
    }

    @Override // p109Oo0OOo0O.oOOoooOOoo
    /* renamed from: oOoooĚoOoooюĚ */
    public boolean mo2276oOooooOooo(Requirements requirements, String str, String str2) {
        return this.f11551oOoOoOoO.schedule(m9756oOoOoOoO(this.f11552oOooOoOooO, this.f11553oOooooOooo, requirements, str2, str)) == 1;
    }
}
