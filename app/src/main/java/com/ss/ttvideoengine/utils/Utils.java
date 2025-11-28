package com.ss.ttvideoengine.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.Strictness;
import com.ss.texturerender.TextureRenderKeys;

/* loaded from: classes7.dex */
public final class Utils {
    private static Object sGson;
    private static boolean sGsonNotFound;

    private Utils() {
    }

    public static int getHeightFormResolution(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] strArrSplit = str.split(TextureRenderKeys.KEY_IS_X);
        if (strArrSplit.length < 2) {
            return 0;
        }
        try {
            return Integer.parseInt(strArrSplit[1]);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int getWidthFormResolution(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] strArrSplit = str.split(TextureRenderKeys.KEY_IS_X);
        if (strArrSplit.length == 0) {
            return 0;
        }
        try {
            return Integer.parseInt(strArrSplit[0]);
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Nullable
    public static String toJson(Object obj) {
        if (obj == null || sGsonNotFound) {
            return null;
        }
        if (sGson == null) {
            try {
                Strictness strictness = Gson.f12993OOoOOOoO;
                sGson = Gson.class.newInstance();
                sGsonNotFound = false;
            } catch (Throwable unused) {
                sGsonNotFound = true;
            }
        }
        Object obj2 = sGson;
        if (obj2 != null) {
            try {
                Object objInvoke = obj2.getClass().getDeclaredMethod("toJson", Object.class).invoke(sGson, obj);
                if (objInvoke instanceof String) {
                    return String.valueOf(objInvoke);
                }
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static String toString(Object obj) {
        String json = toJson(obj);
        return !TextUtils.isEmpty(json) ? json : String.valueOf(obj);
    }
}
