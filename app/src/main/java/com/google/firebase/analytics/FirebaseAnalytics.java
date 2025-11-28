package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.Size;
import androidx.work.WorkRequest;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzlk;
import com.google.android.gms.tasks.Tasks;
import com.kuaishou.weapon.p0.g;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes5.dex */
public final class FirebaseAnalytics {

    /* renamed from: oOoooĚoOoooюĚ */
    public static volatile FirebaseAnalytics f12673oOooooOooo;

    /* renamed from: oOooOęoOooOၑę */
    public final zzfb f12674oOooOoOooO;

    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$oOooOęoOooOၑę */
    public enum oOooOoOooO {
        GRANTED,
        DENIED
    }

    /* renamed from: com.google.firebase.analytics.FirebaseAnalytics$oOoooĚoOoooюĚ */
    public enum EnumC5266oOooooOooo {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    public FirebaseAnalytics(zzfb zzfbVar) {
        Preconditions.checkNotNull(zzfbVar);
        this.f12674oOooOoOooO = zzfbVar;
    }

    @NonNull
    @RequiresPermission(allOf = {g.a, g.b, "android.permission.WAKE_LOCK"})
    @Keep
    public static FirebaseAnalytics getInstance(@NonNull Context context) {
        if (f12673oOooooOooo == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f12673oOooooOooo == null) {
                        f12673oOooooOooo = new FirebaseAnalytics(zzfb.zza(context, null));
                    }
                } finally {
                }
            }
        }
        return f12673oOooooOooo;
    }

    @Nullable
    @Keep
    public static zzlk getScionFrontendApiImplementation(Context context, @Nullable Bundle bundle) {
        zzfb zzfbVarZza = zzfb.zza(context, bundle);
        if (zzfbVarZza == null) {
            return null;
        }
        return new p262oOOOoOOO.oOooOoOooO(zzfbVarZza);
    }

    @NonNull
    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) Tasks.await(com.google.firebase.installations.oOooOoOooO.m11408O0oOoO0oOo().getId(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m11334oOooOoOooO(String str, Bundle bundle) {
        this.f12674oOooOoOooO.zzh(str, bundle);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void m11335oOooooOooo(Map map) {
        Bundle bundle = new Bundle();
        oOooOoOooO oooooooooo = (oOooOoOooO) map.get(EnumC5266oOooooOooo.AD_STORAGE);
        if (oooooooooo != null) {
            int iOrdinal = oooooooooo.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        oOooOoOooO oooooooooo2 = (oOooOoOooO) map.get(EnumC5266oOooooOooo.ANALYTICS_STORAGE);
        if (oooooooooo2 != null) {
            int iOrdinal2 = oooooooooo2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        oOooOoOooO oooooooooo3 = (oOooOoOooO) map.get(EnumC5266oOooooOooo.AD_USER_DATA);
        if (oooooooooo3 != null) {
            int iOrdinal3 = oooooooooo3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        oOooOoOooO oooooooooo4 = (oOooOoOooO) map.get(EnumC5266oOooooOooo.AD_PERSONALIZATION);
        if (oooooooooo4 != null) {
            int iOrdinal4 = oooooooooo4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.f12674oOooOoOooO.zzr(bundle);
    }

    @Keep
    @MainThread
    @Deprecated
    public void setCurrentScreen(@NonNull Activity activity, @Nullable @Size(max = 36, min = 1) String str, @Nullable @Size(max = 36, min = 1) String str2) {
        this.f12674oOooOoOooO.zzp(zzdf.zza(activity), str, str2);
    }
}
