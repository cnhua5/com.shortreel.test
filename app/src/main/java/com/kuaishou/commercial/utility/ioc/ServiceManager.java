package com.kuaishou.commercial.utility.ioc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.core.Factory;
import com.kuaishou.commercial.utility.ioc.interfaces.Service;
import com.kwai.network.a.h;
import com.kwai.network.a.i;
import com.kwai.network.a.j;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class ServiceManager {
    public static Long initTime;

    @SuppressLint({"StaticFieldLeak"})
    public static Context mContext;
    public static final h<Service> sManager = new h<>(new HashMap(8));

    @Nullable
    public static <T extends Service> T get(@NonNull Class<T> cls) {
        i<? extends Service> iVar;
        j<Service> jVar = sManager.a;
        jVar.getClass();
        return (T) ((cls == null || (iVar = jVar.a.get(cls)) == null) ? null : iVar.a());
    }

    @NonNull
    public static Context getContext() {
        if (mContext == null) {
            Log.e("ServiceManager", "getContext() called before init()");
        }
        return mContext;
    }

    public static long getInitTime() {
        return initTime.longValue();
    }

    public static void init(@NonNull Context context) {
        mContext = context;
        initTime = Long.valueOf(System.currentTimeMillis());
    }

    public static <T extends Service> void register(Class<T> cls, i<T> iVar) {
        sManager.a(cls, iVar);
    }

    public static <T extends Service> void register(Class<T> cls, Factory<T> factory) {
        h<Service> hVar = sManager;
        hVar.getClass();
        hVar.a(cls, new i<>(cls, factory, 0));
    }

    public static <T extends Service> void register(Class<T> cls, Factory<T> factory, int i) {
        h<Service> hVar = sManager;
        hVar.getClass();
        hVar.a(cls, new i<>(cls, factory, i));
    }
}
