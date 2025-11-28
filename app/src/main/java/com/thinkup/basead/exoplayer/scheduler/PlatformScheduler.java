package com.thinkup.basead.exoplayer.scheduler;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.thinkup.basead.exoplayer.mn.m00;

@TargetApi(21)
/* loaded from: classes7.dex */
public final class PlatformScheduler implements n {
    private static final String m = "PlatformScheduler";
    private static final String n = "service_action";
    private static final String o0 = "service_package";
    private static final String oo = "requirements";
    private final JobScheduler m0;
    private final int om;
    private final ComponentName on;

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public final boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            if (!new o(extras.getInt("requirements")).o(this)) {
                jobFinished(jobParameters, true);
                return false;
            }
            String string = extras.getString(PlatformScheduler.n);
            m00.o((Context) this, new Intent(string).setPackage(extras.getString(PlatformScheduler.o0)));
            return false;
        }

        @Override // android.app.job.JobService
        public final boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    private PlatformScheduler(Context context, int i) {
        this.om = i;
        this.on = new ComponentName(context, (Class<?>) PlatformSchedulerService.class);
        this.m0 = (JobScheduler) context.getSystemService("jobscheduler");
    }

    private static void m() {
    }

    private static /* synthetic */ void n() {
    }

    @Override // com.thinkup.basead.exoplayer.scheduler.n
    public final boolean o(o oVar, String str, String str2) {
        int i;
        JobInfo.Builder builder = new JobInfo.Builder(this.om, this.on);
        int iO = oVar.o();
        if (iO == 0) {
            i = 0;
        } else if (iO != 1) {
            i = 2;
            if (iO != 2) {
                i = 3;
                if (iO != 3) {
                    i = 4;
                    if (iO != 4) {
                        throw new UnsupportedOperationException();
                    }
                    if (m00.o < 26) {
                        throw new UnsupportedOperationException();
                    }
                } else if (m00.o < 24) {
                    throw new UnsupportedOperationException();
                }
            }
        } else {
            i = 1;
        }
        builder.setRequiredNetworkType(i);
        builder.setRequiresDeviceIdle(oVar.n());
        builder.setRequiresCharging(oVar.m());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(n, str2);
        persistableBundle.putString(o0, str);
        persistableBundle.putInt("requirements", oVar.o0());
        builder.setExtras(persistableBundle);
        return this.m0.schedule(builder.build()) == 1;
    }

    @Override // com.thinkup.basead.exoplayer.scheduler.n
    public final boolean o() {
        this.m0.cancel(this.om);
        return true;
    }

    @SuppressLint({"WrongConstant"})
    private static JobInfo o(int i, ComponentName componentName, o oVar, String str, String str2) {
        int i2;
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        int iO = oVar.o();
        if (iO == 0) {
            i2 = 0;
        } else if (iO != 1) {
            i2 = 2;
            if (iO != 2) {
                i2 = 3;
                if (iO != 3) {
                    i2 = 4;
                    if (iO == 4) {
                        if (m00.o < 26) {
                            throw new UnsupportedOperationException();
                        }
                    } else {
                        throw new UnsupportedOperationException();
                    }
                } else if (m00.o < 24) {
                    throw new UnsupportedOperationException();
                }
            }
        } else {
            i2 = 1;
        }
        builder.setRequiredNetworkType(i2);
        builder.setRequiresDeviceIdle(oVar.n());
        builder.setRequiresCharging(oVar.m());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(n, str);
        persistableBundle.putString(o0, str2);
        persistableBundle.putInt("requirements", oVar.o0());
        builder.setExtras(persistableBundle);
        return builder.build();
    }
}
