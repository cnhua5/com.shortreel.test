package com.luck.picture.lib.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.utils.SpUtils;

/* loaded from: classes6.dex */
public class PermissionUtil {
    public static final String ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION";
    public static final int DEFAULT = 0;
    public static final int REFUSE = 2;
    public static final int REFUSE_PERMANENT = 3;
    public static final int SUCCESS = 1;

    public static int getPermissionStatus(Activity activity, String str) {
        int iCheckSelfPermission = ContextCompat.checkSelfPermission(activity, str);
        if (ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
            return 2;
        }
        if (iCheckSelfPermission == 0) {
            return 1;
        }
        return !SpUtils.contains(activity, str) ? 0 : 3;
    }

    public static void goIntentSetting(Fragment fragment, int i) {
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", fragment.getActivity().getPackageName(), null));
            fragment.startActivityForResult(intent, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean hasPermissions(@NonNull Context context, @NonNull @Size(min = 1) String... strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isAllGranted(android.content.Context r4, java.lang.String[] r5, int[] r6) {
        /*
            android.content.pm.ApplicationInfo r0 = r4.getApplicationInfo()
            int r0 = r0.targetSdkVersion
            r1 = 34
            r2 = 1
            r3 = 0
            if (r0 < r1) goto L16
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            int r4 = androidx.core.content.ContextCompat.checkSelfPermission(r4, r0)
            if (r4 != 0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = r3
        L17:
            int r0 = r6.length
            if (r0 <= 0) goto L3e
            r0 = r3
        L1b:
            int r1 = r6.length
            if (r0 >= r1) goto L3d
            r1 = r6[r0]
            if (r1 == 0) goto L3a
            if (r4 == 0) goto L39
            r4 = r5[r0]
            java.lang.String r6 = "android.permission.READ_MEDIA_IMAGES"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L3d
            r4 = r5[r0]
            java.lang.String r5 = "android.permission.READ_MEDIA_VIDEO"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L39
            goto L3d
        L39:
            return r3
        L3a:
            int r0 = r0 + 1
            goto L1b
        L3d:
            return r2
        L3e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.permissions.PermissionUtil.isAllGranted(android.content.Context, java.lang.String[], int[]):boolean");
    }
}
