package com.thinkup.core.api;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o;
import com.thinkup.core.common.o0o;
import com.thinkup.core.common.ooo.o0m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class TUSDKGlobalSetting {
    public static long mDelayInspectTime = 0;
    private static boolean mDenyApi_getRunningAppProcesses = false;
    private static volatile Drawable mDirectlySplashAdCTAButtongBgDrawable;
    private static volatile String mDirectlySplashAdShakeIconString;
    private static WeakReference<View> mDirectlySplashCTAButton;
    private static Boolean mDirectlySplashMuteIconVisible;
    private static WeakReference<View> mDirectlySplashShakeButton;
    public static long mInspectInterval;
    private static final List<String> sensorNetworkList = new CopyOnWriteArrayList();
    public static SHAKE_TYPE shakeControlType = SHAKE_TYPE.DEFAULT_NETWORK;
    public static boolean isHideNavAndStatusBar = false;
    public static boolean enableGetDeviceInfoInBg = false;
    public static Boolean isGlobalMute = null;

    public enum SHAKE_TYPE {
        DEFAULT_NETWORK,
        FORBID_ALL,
        ALLOW_ALL,
        ALLOW_NETWORK
    }

    public static void clearCache(String str, int i) {
        o.o().o(str, i, true, 7);
    }

    public static TUCustomContentResult customContentResultReviewByInfos(List<TUCustomContentInfo> list) {
        return o0m.m(list);
    }

    public static TUCustomContentInfo customContentReviewResult(List<TUCustomContentInfo> list) {
        return o0m.o(list);
    }

    public static Drawable getDirectlySplashAdCTAButtongBgDrawable() {
        return mDirectlySplashAdCTAButtongBgDrawable;
    }

    public static String getDirectlySplashAdShakeIconString() {
        return mDirectlySplashAdShakeIconString;
    }

    public static View getDirectlySplashCTAButton() {
        View view;
        WeakReference<View> weakReference = mDirectlySplashCTAButton;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return null;
        }
        return view;
    }

    public static Boolean getDirectlySplashMuteIconVisible() {
        return mDirectlySplashMuteIconVisible;
    }

    public static View getDirectlySplashShakeButton() {
        View view;
        WeakReference<View> weakReference = mDirectlySplashShakeButton;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return null;
        }
        return view;
    }

    public static boolean isDenyApi_getRunningAppProcesses() {
        return mDenyApi_getRunningAppProcesses;
    }

    public static Boolean isShakeEnabled(int i) {
        SHAKE_TYPE shake_type = shakeControlType;
        if (shake_type == SHAKE_TYPE.ALLOW_ALL) {
            return Boolean.TRUE;
        }
        if (shake_type == SHAKE_TYPE.FORBID_ALL) {
            return Boolean.FALSE;
        }
        if (shake_type == SHAKE_TYPE.ALLOW_NETWORK) {
            return Boolean.valueOf(sensorNetworkList.contains(String.valueOf(i)));
        }
        return null;
    }

    public static void needTraminiInfo(Context context, boolean z) {
        o0o.o(context).o(z);
    }

    public static void setAdMuted(Boolean bool) {
        isGlobalMute = bool;
    }

    public static void setDenyApi_getRunningAppProcesses(boolean z) {
        mDenyApi_getRunningAppProcesses = z;
    }

    public static void setDirectlySplashAdCTAButtongBgDrawable(Drawable drawable) {
        mDirectlySplashAdCTAButtongBgDrawable = drawable;
    }

    public static void setDirectlySplashAdShakeIconString(String str) {
        mDirectlySplashAdShakeIconString = str;
    }

    public static void setDirectlySplashCTAButton(View view) {
        if (view != null) {
            mDirectlySplashCTAButton = new WeakReference<>(view);
        }
    }

    public static void setDirectlySplashMuteIconVisible(boolean z) {
        mDirectlySplashMuteIconVisible = Boolean.valueOf(z);
    }

    public static void setDirectlySplashShakeButton(View view) {
        if (view != null) {
            mDirectlySplashShakeButton = new WeakReference<>(view);
        }
    }

    public static void setEnableGetDeviceInfoInBg(boolean z) {
        enableGetDeviceInfoInBg = z;
    }

    public static void setHideNavAndStatusBar(boolean z) {
        isHideNavAndStatusBar = z;
    }

    public static void setShakeControl(SHAKE_TYPE shake_type, List<String> list) {
        try {
            if (shakeControlType != shake_type) {
                o0n.m();
                o0n.o(String.valueOf(shake_type.ordinal()), list != null ? list.toString() : new ArrayList().toString());
            }
            shakeControlType = shake_type;
            if (shake_type == SHAKE_TYPE.ALLOW_NETWORK && list != null && !list.isEmpty()) {
                List<String> list2 = sensorNetworkList;
                list2.clear();
                list2.addAll(list);
            }
            o0n.m().o(isShakeEnabled(66));
        } catch (Throwable unused) {
        }
    }

    public static void clearCache(String str, List<TUAdInfo> list) {
        o.o().o(str, list, true, 7);
    }
}
