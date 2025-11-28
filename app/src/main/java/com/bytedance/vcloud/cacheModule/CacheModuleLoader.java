package com.bytedance.vcloud.cacheModule;

import android.util.Log;
import p334oooooooo.AbstractC6807oOooooOooo;

/* loaded from: classes4.dex */
public class CacheModuleLoader {
    private static final String TAG = "CacheModuleLoader";
    public static volatile boolean inited = false;
    private static LibraryLoaderProxy sLibraryLoaderProxy;

    public static class DefaultLibraryLoaderProxy implements LibraryLoaderProxy {
        private DefaultLibraryLoaderProxy() {
        }

        @Override // com.bytedance.vcloud.cacheModule.CacheModuleLoader.LibraryLoaderProxy
        public boolean loadLibrary(String str) {
            try {
                System.loadLibrary(str);
                return true;
            } catch (Throwable th) {
                Log.e(CacheModuleLoader.TAG, "default load cacheModule fail : " + th.getMessage());
                return false;
            }
        }
    }

    public interface LibraryLoaderProxy {
        boolean loadLibrary(String str);
    }

    public static synchronized boolean loadLibrary() {
        if (inited) {
            return true;
        }
        AbstractC6807oOooooOooo.m19710oOooOoOooO();
        if (sLibraryLoaderProxy == null) {
            sLibraryLoaderProxy = new DefaultLibraryLoaderProxy();
        }
        try {
            inited = sLibraryLoaderProxy.loadLibrary("cachemodule");
        } catch (Throwable th) {
            Log.e(TAG, "load cacheModule fail : " + th.getMessage());
        }
        return inited;
    }

    public static void setLoadProxy(LibraryLoaderProxy libraryLoaderProxy) {
        sLibraryLoaderProxy = libraryLoaderProxy;
    }
}
