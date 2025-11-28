package com.luck.picture.lib.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes6.dex */
public class ActivityCompatHelper {
    private static final int MIN_FRAGMENT_COUNT = 1;

    public static boolean assertValidRequest(Context context) {
        boolean zIsDestroy;
        if (!(context instanceof Activity)) {
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext() instanceof Activity) {
                    zIsDestroy = isDestroy((Activity) contextWrapper.getBaseContext());
                }
            }
            return true;
        }
        zIsDestroy = isDestroy((Activity) context);
        return !zIsDestroy;
    }

    public static boolean checkFragmentNonExits(FragmentActivity fragmentActivity, String str) {
        return !isDestroy(fragmentActivity) && fragmentActivity.getSupportFragmentManager().findFragmentByTag(str) == null;
    }

    public static boolean checkRootFragment(FragmentActivity fragmentActivity) {
        return !isDestroy(fragmentActivity) && fragmentActivity.getSupportFragmentManager().getBackStackEntryCount() == 1;
    }

    public static boolean isDestroy(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isDestroyed();
    }
}
