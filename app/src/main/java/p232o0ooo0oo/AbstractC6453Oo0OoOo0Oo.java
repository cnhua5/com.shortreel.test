package p232o0ooo0oo;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.browser.trusted.AbstractC1468oOooooOooo;
import androidx.media3.common.util.O0Oo0O0Oo0;

/* renamed from: o0ooɜo0ooșɜ.Oo0OoƃOo0Oo෦ƃ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC6453Oo0OoOo0Oo {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m17466oOooOoOooO(Context context, String str, int i, int i2, int i3) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26) {
            NotificationManager notificationManager = (NotificationManager) AbstractC6466oOooOoOooO.m17693O000oO000o((NotificationManager) context.getSystemService("notification"));
            O0Oo0O0Oo0.m5076oOooOoOooO();
            NotificationChannel notificationChannelM4243oOooOoOooO = AbstractC1468oOooooOooo.m4243oOooOoOooO(str, context.getString(i), i3);
            if (i2 != 0) {
                notificationChannelM4243oOooOoOooO.setDescription(context.getString(i2));
            }
            notificationManager.createNotificationChannel(notificationChannelM4243oOooOoOooO);
        }
    }
}
