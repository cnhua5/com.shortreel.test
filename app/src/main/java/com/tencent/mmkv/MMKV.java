package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import androidx.annotation.Nullable;
import dalvik.annotation.optimization.FastNative;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p054OO00OO00.EnumC1035oOooooOooo;
import p054OO00OO00.InterfaceC1034oOooOoOooO;
import p054OO00OO00.oOOoooOOoo;

/* loaded from: classes7.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String f15069O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static boolean f15070O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final HashMap f15071O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static boolean f15072O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Set f15073oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final EnumC1035oOooooOooo[] f15074oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final EnumMap f15075oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final EnumMap f15076oOooooOooo;
    private final long nativeHandle;

    /* renamed from: com.tencent.mmkv.MMKV$oOooOęoOooOၑę, reason: invalid class name */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ int[] f15077oOooOoOooO;

        static {
            int[] iArr = new int[EnumC1035oOooooOooo.values().length];
            f15077oOooOoOooO = iArr;
            try {
                iArr[EnumC1035oOooooOooo.LevelDebug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15077oOooOoOooO[EnumC1035oOooooOooo.LevelWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15077oOooOoOooO[EnumC1035oOooooOooo.LevelError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15077oOooOoOooO[EnumC1035oOooooOooo.LevelNone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15077oOooOoOooO[EnumC1035oOooooOooo.LevelInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.tencent.mmkv.MMKV$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC5674oOooooOooo {
        void loadLibrary(String str);
    }

    static {
        EnumMap enumMap = new EnumMap(oOOoooOOoo.class);
        f15075oOooOoOooO = enumMap;
        enumMap.put((EnumMap) oOOoooOOoo.OnErrorDiscard, (oOOoooOOoo) 0);
        enumMap.put((EnumMap) oOOoooOOoo.OnErrorRecover, (oOOoooOOoo) 1);
        EnumMap enumMap2 = new EnumMap(EnumC1035oOooooOooo.class);
        f15076oOooooOooo = enumMap2;
        EnumC1035oOooooOooo enumC1035oOooooOooo = EnumC1035oOooooOooo.LevelDebug;
        enumMap2.put((EnumMap) enumC1035oOooooOooo, (EnumC1035oOooooOooo) 0);
        EnumC1035oOooooOooo enumC1035oOooooOooo2 = EnumC1035oOooooOooo.LevelInfo;
        enumMap2.put((EnumMap) enumC1035oOooooOooo2, (EnumC1035oOooooOooo) 1);
        EnumC1035oOooooOooo enumC1035oOooooOooo3 = EnumC1035oOooooOooo.LevelWarning;
        enumMap2.put((EnumMap) enumC1035oOooooOooo3, (EnumC1035oOooooOooo) 2);
        EnumC1035oOooooOooo enumC1035oOooooOooo4 = EnumC1035oOooooOooo.LevelError;
        enumMap2.put((EnumMap) enumC1035oOooooOooo4, (EnumC1035oOooooOooo) 3);
        EnumC1035oOooooOooo enumC1035oOooooOooo5 = EnumC1035oOooooOooo.LevelNone;
        enumMap2.put((EnumMap) enumC1035oOooooOooo5, (EnumC1035oOooooOooo) 4);
        f15074oOoOoOoO = new EnumC1035oOooooOooo[]{enumC1035oOooooOooo, enumC1035oOooooOooo2, enumC1035oOooooOooo3, enumC1035oOooooOooo4, enumC1035oOooooOooo5};
        f15073oOOoooOOoo = new HashSet();
        f15069O000oO000o = null;
        f15070O00ooO00oo = true;
        f15071O0O0oO0O0o = new HashMap();
        f15072O0OOoO0OOo = false;
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static MMKV m13266O0o00O0o00() {
        if (f15069O000oO000o != null) {
            return m13276oOooOoOooO(getDefaultMMKV(1, null), "DefaultMMKV", 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static void m13267O0o0OO0o0O() {
        synchronized (f15073oOOoooOOoo) {
            f15070O00ooO00oo = false;
        }
        Log.i("MMKV", "Disable checkProcessMode()");
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static String m13268O0o0oO0o0o(String str, String str2, InterfaceC5674oOooooOooo interfaceC5674oOooooOooo, EnumC1035oOooooOooo enumC1035oOooooOooo, boolean z) {
        if (interfaceC5674oOooooOooo != null) {
            interfaceC5674oOooooOooo.loadLibrary("mmkv");
        } else {
            System.loadLibrary("mmkv");
        }
        jniInitialize(str, str2, m13272Oo00oOo00o(enumC1035oOooooOooo), z);
        f15069O000oO000o = str;
        return str;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m13269O0oO0O0oO0() {
        synchronized (f15073oOOoooOOoo) {
            f15070O00ooO00oo = true;
        }
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static String m13270OOo0OOo0(Context context) {
        return m13271OOoOOOoO(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, EnumC1035oOooooOooo.LevelInfo, null);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static String m13271OOoOOOoO(Context context, String str, InterfaceC5674oOooooOooo interfaceC5674oOooooOooo, EnumC1035oOooooOooo enumC1035oOooooOooo, InterfaceC1034oOooOoOooO interfaceC1034oOooOoOooO) {
        if ((context.getApplicationInfo().flags & 2) == 0) {
            m13267O0o0OO0o0O();
        } else {
            m13269O0oO0O0oO0();
        }
        return m13268O0o0oO0o0o(str, context.getCacheDir().getAbsolutePath(), interfaceC5674oOooooOooo, enumC1035oOooooOooo, f15072O0OOoO0OOo);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static int m13272Oo00oOo00o(EnumC1035oOooooOooo enumC1035oOooooOooo) {
        int i = oOooOoOooO.f15077oOooOoOooO[enumC1035oOooooOooo.ordinal()];
        if (i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    return 1;
                }
            }
        }
        return i2;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static MMKV m13273Oo0OOOo0OO(String str, int i, int i2, String str2) {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(str, i, i2, str2);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        throw new RuntimeException("Fail to create an ashmem MMKV instance [" + str + "] in JNI");
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static MMKV m13274Oo0OoOo0Oo(Context context, String str, int i, int i2, String str2) {
        MMKV mmkvM13297oOooOoOooO;
        if (f15069O000oO000o == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        String strM13295oOooooOooo = MMKVContentProvider.m13295oOooooOooo(context, Process.myPid());
        if (strM13295oOooooOooo == null || strM13295oOooooOooo.length() == 0) {
            m13275Oo0oOOo0oO(EnumC1035oOooooOooo.LevelError, "process name detect fail, try again later");
            throw new IllegalStateException("process name detect fail, try again later");
        }
        if (strM13295oOooooOooo.contains(":")) {
            Uri uriM13294oOooOoOooO = MMKVContentProvider.m13294oOooOoOooO(context);
            if (uriM13294oOooOoOooO == null) {
                m13275Oo0oOOo0oO(EnumC1035oOooooOooo.LevelError, "MMKVContentProvider has invalid authority");
                throw new IllegalStateException("MMKVContentProvider has invalid authority");
            }
            EnumC1035oOooooOooo enumC1035oOooooOooo = EnumC1035oOooooOooo.LevelInfo;
            m13275Oo0oOOo0oO(enumC1035oOooooOooo, "getting parcelable mmkv in process, Uri = " + uriM13294oOooOoOooO);
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_SIZE", i);
            bundle.putInt("KEY_MODE", i2);
            if (str2 != null) {
                bundle.putString("KEY_CRYPT", str2);
            }
            Bundle bundleCall = context.getContentResolver().call(uriM13294oOooOoOooO, "mmkvFromAshmemID", str, bundle);
            if (bundleCall != null) {
                bundleCall.setClassLoader(ParcelableMMKV.class.getClassLoader());
                ParcelableMMKV parcelableMMKV = (ParcelableMMKV) bundleCall.getParcelable("KEY");
                if (parcelableMMKV != null && (mmkvM13297oOooOoOooO = parcelableMMKV.m13297oOooOoOooO()) != null) {
                    m13275Oo0oOOo0oO(enumC1035oOooooOooo, mmkvM13297oOooOoOooO.mmapID() + " fd = " + mmkvM13297oOooOoOooO.ashmemFD() + ", meta fd = " + mmkvM13297oOooOoOooO.ashmemMetaFD());
                    return mmkvM13297oOooOoOooO;
                }
            }
        }
        m13275Oo0oOOo0oO(EnumC1035oOooooOooo.LevelInfo, "getting mmkv in main process");
        long mMKVWithIDAndSize = getMMKVWithIDAndSize(str, i, i2 | 8, str2);
        if (mMKVWithIDAndSize != 0) {
            return new MMKV(mMKVWithIDAndSize);
        }
        throw new IllegalStateException("Fail to create an Ashmem MMKV instance [" + str + "]");
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static void m13275Oo0oOOo0oO(EnumC1035oOooooOooo enumC1035oOooooOooo, String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = (Integer) f15076oOooooOooo.get(enumC1035oOooooOooo);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, @Nullable String str3);

    private static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z);

    private static native long createNB(int i);

    private native boolean decodeBool(long j, String str, boolean z);

    @Nullable
    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d);

    private native float decodeFloat(long j, String str, float f);

    private native int decodeInt(long j, String str, int i);

    private native long decodeLong(long j, String str, long j2);

    @Nullable
    private native String decodeString(long j, String str, @Nullable String str2);

    @Nullable
    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBool_2(long j, String str, boolean z, int i);

    private native boolean encodeBytes(long j, String str, @Nullable byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, @Nullable byte[] bArr, int i);

    private native boolean encodeDouble(long j, String str, double d);

    private native boolean encodeDouble_2(long j, String str, double d, int i);

    private native boolean encodeFloat(long j, String str, float f);

    private native boolean encodeFloat_2(long j, String str, float f, int i);

    private native boolean encodeInt(long j, String str, int i);

    private native boolean encodeInt_2(long j, String str, int i, int i2);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeLong_2(long j, String str, long j2, int i);

    private native boolean encodeSet(long j, String str, @Nullable String[] strArr);

    private native boolean encodeSet_2(long j, String str, @Nullable String[] strArr, int i);

    private native boolean encodeString(long j, String str, @Nullable String str2);

    private native boolean encodeString_2(long j, String str, @Nullable String str2, int i);

    private static native long getDefaultMMKV(int i, @Nullable String str);

    private static native long getMMKVWithAshmemFD(String str, int i, int i2, @Nullable String str2);

    private static native long getMMKVWithID(String str, int i, @Nullable String str2, @Nullable String str3, long j);

    private static native long getMMKVWithIDAndSize(String str, int i, int i2, @Nullable String str2);

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, @Nullable String str2);

    private static native void jniInitialize(String str, String str2, int i, boolean z);

    private static void mmkvLogImp(int i, String str, int i2, String str2, String str3) {
        int i3 = oOooOoOooO.f15077oOooOoOooO[f15074oOoOoOoO[i].ordinal()];
        if (i3 == 1) {
            Log.d("MMKV", str3);
            return;
        }
        if (i3 == 2) {
            Log.w("MMKV", str3);
        } else if (i3 == 3) {
            Log.e("MMKV", str3);
        } else {
            if (i3 != 5) {
                return;
            }
            Log.i("MMKV", str3);
        }
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static MMKV m13276oOooOoOooO(long j, String str, int i) {
        String str2;
        if (j == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [" + str + "] in JNI");
        }
        if (!f15070O00ooO00oo) {
            return new MMKV(j);
        }
        Set set = f15073oOOoooOOoo;
        synchronized (set) {
            try {
                if (!set.contains(Long.valueOf(j))) {
                    if (!checkProcessMode(j)) {
                        if (i == 1) {
                            str2 = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            str2 = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                        }
                        throw new IllegalArgumentException(str2);
                    }
                    set.add(Long.valueOf(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(j);
    }

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        oOOoooOOoo oooooooooo = oOOoooOOoo.OnErrorDiscard;
        m13275Oo0oOOo0oO(EnumC1035oOooooOooo.LevelInfo, "Recover strategic for " + str + " is " + oooooooooo);
        Integer num = (Integer) f15075oOooOoOooO.get(oooooooooo);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        oOOoooOOoo oooooooooo = oOOoooOOoo.OnErrorDiscard;
        m13275Oo0oOOo0oO(EnumC1035oOooooOooo.LevelInfo, "Recover strategic for " + str + " is " + oooooooooo);
        Integer num = (Integer) f15075oOooOoOooO.get(oooooooooo);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    public static native boolean removeStorage(String str, @Nullable String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, @Nullable String str3);

    private static native void setCallbackHandler(boolean z, boolean z2);

    private static native void setLogLevel(int i);

    private static native void setWantsContentChangeNotify(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public float m13277O000oO000o(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m13278O00ooO00oo(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long m13279O0O0oO0O0o(String str) {
        return decodeLong(this.nativeHandle, str, 0L);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public String m13280O0OOoO0OOo(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Set m13281O0Oo0O0Oo0(String str, Set set) {
        return m13282O0OooO0Ooo(str, set, HashSet.class);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Set m13282O0OooO0Ooo(String str, Set set, Class cls) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet != null) {
            try {
                Set set2 = (Set) cls.newInstance();
                set2.addAll(Arrays.asList(strArrDecodeStringSet));
                return set2;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public boolean m13283O0oOOO0oOO(String str, float f) {
        return encodeFloat(this.nativeHandle, str, f);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m13284O0oOoO0oOo(String str, int i) {
        return encodeInt(this.nativeHandle, str, i);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public boolean m13285O0oo0O0oo0(String str, long j) {
        return encodeLong(this.nativeHandle, str, j);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean m13286O0oooO0ooo(String str, Set set) {
        return encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean m13287O0ooO0oo(String str, String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public boolean m13288OOOoOOOo(String str, boolean z) {
        return encodeBool(this.nativeHandle, str, z);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public void m13289Oo0o0Oo0o0(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@Nullable String str);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return m13292oOooooOooo(str);
    }

    @Nullable
    public native String cryptKey();

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i);

    @Override // android.content.SharedPreferences
    public Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        return m13281O0Oo0O0Oo0(str, set);
    }

    public native void lock();

    public native String mmapID();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public float m13290oOOoooOOoo(String str) {
        return decodeFloat(this.nativeHandle, str, 0.0f);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m13291oOoOoOoO(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m13292oOooooOooo(String str) {
        return containsKey(this.nativeHandle, str);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        encodeFloat(this.nativeHandle, str, f);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        encodeInt(this.nativeHandle, str, i);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        m13286O0oooO0ooo(str, set);
        return this;
    }

    public native boolean reKey(@Nullable String str);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        m13289Oo0o0Oo0o0(str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }
}
