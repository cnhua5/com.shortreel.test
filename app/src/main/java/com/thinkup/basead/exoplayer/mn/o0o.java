package com.thinkup.basead.exoplayer.mn;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.browser.trusted.AbstractC1468oOooooOooo;
import androidx.media3.common.util.O0Oo0O0Oo0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes7.dex */
public final class o0o {
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = -1000;
    public static final int o0 = 2;
    public static final int om = 4;
    public static final int oo = 3;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    private o0o() {
    }

    private static void o(Context context, String str, @StringRes int i, int i2) {
        if (m00.o >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            O0Oo0O0Oo0.m5076oOooOoOooO();
            notificationManager.createNotificationChannel(AbstractC1468oOooooOooo.m4243oOooOoOooO(str, context.getString(i), i2));
        }
    }

    private static void o(Context context, int i, @Nullable Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notification != null) {
            notificationManager.notify(i, notification);
        } else {
            notificationManager.cancel(i);
        }
    }
}
