package com.tencent.mmkv;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import p054OO00OO00.oOoOoOoO;

/* loaded from: classes7.dex */
public class MMKVContentProvider extends ContentProvider {

    /* renamed from: oOOooşoOOooವş */
    public static Uri f15078oOOoooOOoo;

    /* renamed from: oOOooşoOOooವş */
    public static String m13293oOOoooOOoo(Context context) {
        ProviderInfo providerInfo;
        try {
            ComponentName componentName = new ComponentName(context, MMKVContentProvider.class.getName());
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (providerInfo = packageManager.getProviderInfo(componentName, 0)) == null) {
                return null;
            }
            return providerInfo.authority;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public static Uri m13294oOooOoOooO(Context context) {
        String strM13293oOOoooOOoo;
        Uri uri = f15078oOOoooOOoo;
        if (uri != null) {
            return uri;
        }
        if (context == null || (strM13293oOOoooOOoo = m13293oOOoooOOoo(context)) == null) {
            return null;
        }
        Uri uri2 = Uri.parse("content://" + strM13293oOOoooOOoo);
        f15078oOOoooOOoo = uri2;
        return uri2;
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static String m13295oOooooOooo(Context context, int i) {
        if (i == Process.myPid()) {
            return oOoOoOoO.m1150oOooOoOooO(context);
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        if (str.equals("mmkvFromAshmemID") && bundle != null) {
            try {
                return m13296oOoOoOoO(str2, bundle.getInt("KEY_SIZE"), bundle.getInt("KEY_MODE"), bundle.getString("KEY_CRYPT"));
            } catch (Exception e) {
                Log.e("MMKV", e.getMessage());
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final Bundle m13296oOoOoOoO(String str, int i, int i2, String str2) {
        MMKV mmkvM13274Oo0OoOo0Oo = MMKV.m13274Oo0OoOo0Oo(getContext(), str, i, i2, str2);
        ParcelableMMKV parcelableMMKV = new ParcelableMMKV(mmkvM13274Oo0OoOo0Oo);
        Log.i("MMKV", str + " fd = " + mmkvM13274Oo0OoOo0Oo.ashmemFD() + ", meta fd = " + mmkvM13274Oo0OoOo0Oo.ashmemMetaFD());
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY", parcelableMMKV);
        return bundle;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return getContext() != null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }
}
