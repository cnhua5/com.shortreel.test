package com.shortreel.base.util.utils.activityManager;

import android.app.Activity;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shortreel/base/util/utils/activityManager/PageUtil;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "oOooOęoOooOၑę", "(Landroid/app/Activity;)Z", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PageUtil {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final PageUtil f13896oOooOoOooO = new PageUtil();

    private PageUtil() {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final boolean m12268oOooOoOooO(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isRestricted()) {
            return false;
        }
        try {
            return !activity.isDestroyed();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
