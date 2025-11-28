package com.shortreel.base.util.retrofit;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\f\u001a\u00020\u000b2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\tH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H$¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00030\u00030\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/shortreel/base/util/retrofit/RetrofitSafeCallback;", "T", "Lretrofit2/Callback;", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "Lretrofit2/Call;", NotificationCompat.CATEGORY_CALL, "Lretrofit2/Response;", "response", "", "onResponse", "(Lretrofit2/Call;Lretrofit2/Response;)V", "", IVideoEventLogger.LOG_CALLBACK_TIME, "onFailure", "(Lretrofit2/Call;Ljava/lang/Throwable;)V", "data", "oOoooĚoOoooюĚ", "(Ljava/lang/Object;)V", "", "errMsg", "oOooOęoOooOၑę", "(Ljava/lang/String;)V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "Ljava/lang/ref/WeakReference;", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class RetrofitSafeCallback<T> implements Callback<T> {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final WeakReference activity;

    public RetrofitSafeCallback(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = new WeakReference(activity);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract void mo12225oOooOoOooO(String errMsg);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public abstract void mo12226oOooooOooo(Object data);

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable t) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t, "t");
        Activity activity = (Activity) this.activity.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            mo12225oOooOoOooO("Activity is finishing or destroyed.");
        } else {
            mo12225oOooOoOooO(t.getMessage());
        }
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        Activity activity = (Activity) this.activity.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            mo12225oOooOoOooO("Activity is finishing or destroyed.");
        } else if (!response.isSuccessful() || response.body() == null) {
            mo12225oOooOoOooO("Response is not successful or body is null.");
        } else {
            mo12226oOooooOooo(response.body());
        }
    }
}
