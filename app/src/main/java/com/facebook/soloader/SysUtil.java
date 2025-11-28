package com.facebook.soloader;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.TreeSet;

/* loaded from: classes4.dex */
public abstract class SysUtil {

    @O00ooO00oo
    @TargetApi(21)
    public static final class LollipopSysdeps {
        private LollipopSysdeps() {
        }

        @O00ooO00oo
        public static void fallocateIfSupported(FileDescriptor fileDescriptor, long j) throws IOException, ErrnoException {
            int i;
            try {
                Os.posix_fallocate(fileDescriptor, 0L, j);
            } catch (ErrnoException e) {
                if (e.errno != OsConstants.EOPNOTSUPP && (i = e.errno) != OsConstants.ENOSYS && i != OsConstants.EINVAL) {
                    throw new IOException(e.toString(), e);
                }
            }
        }

        @O00ooO00oo
        public static String[] getSupportedAbis() {
            String[] strArr = Build.SUPPORTED_ABIS;
            TreeSet treeSet = new TreeSet();
            try {
                if (is64Bit()) {
                    treeSet.add("arm64-v8a");
                    treeSet.add("x86_64");
                } else {
                    treeSet.add("armeabi-v7a");
                    treeSet.add("x86");
                }
                ArrayList arrayList = new ArrayList();
                for (String str : strArr) {
                    if (treeSet.contains(str)) {
                        arrayList.add(str);
                    }
                }
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            } catch (ErrnoException e) {
                AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SysUtil", String.format("Could not read /proc/self/exe. Falling back to default ABI list: %s. errno: %d Err msg: %s", Arrays.toString(strArr), Integer.valueOf(e.errno), e.getMessage()));
                return Build.SUPPORTED_ABIS;
            }
        }

        @O00ooO00oo
        public static boolean is64Bit() throws ErrnoException {
            return Os.readlink("/proc/self/exe").contains("64");
        }
    }

    @O00ooO00oo
    @TargetApi(23)
    public static final class MarshmallowSysdeps {
        private MarshmallowSysdeps() {
        }

        @O00ooO00oo
        public static String[] getSupportedAbis() {
            String[] strArr = Build.SUPPORTED_ABIS;
            TreeSet treeSet = new TreeSet();
            if (is64Bit()) {
                treeSet.add("arm64-v8a");
                treeSet.add("x86_64");
            } else {
                treeSet.add("armeabi-v7a");
                treeSet.add("x86");
            }
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (treeSet.contains(str)) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        @O00ooO00oo
        public static boolean is64Bit() {
            return Process.is64Bit();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static boolean m8006oOooOoOooO(Context context) {
            return context != null && (context.getApplicationInfo().flags & 268435456) == 0;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static boolean m8007oOooooOooo(Context context, int i) {
            if (i == 2) {
                return true;
            }
            return m8006oOooOoOooO(context);
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m7992O000oO000o(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (str2 != null && str.equals(str2)) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m7993O00ooO00oo(File file) throws IOException {
        Stack stack = new Stack();
        stack.push(file);
        while (!stack.isEmpty()) {
            File file2 = (File) stack.pop();
            if (file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("cannot list directory " + file2);
                }
                for (File file3 : fileArrListFiles) {
                    stack.push(file3);
                }
            } else if (file2.getPath().endsWith("_lock")) {
                continue;
            } else {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "r");
                    try {
                        randomAccessFile.getFD().sync();
                        randomAccessFile.close();
                    } catch (Throwable th) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SysUtil", "Syncing failed for " + file2 + ": " + e.getMessage());
                }
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m7994O0O0oO0O0o(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                return packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            }
        }
        return 0;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C4671O0o0OO0o0O m7995O0OOoO0OOo(File file) {
        return C4671O0o0OO0o0O.m7915oOooooOooo(file);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static C4671O0o0OO0o0O m7996O0Oo0O0Oo0(File file, File file2) throws Throwable {
        boolean z;
        try {
            return m7995O0OOoO0OOo(file2);
        } catch (FileNotFoundException e) {
            z = true;
            try {
                if (!file.setWritable(true)) {
                    throw e;
                }
                C4671O0o0OO0o0O c4671O0o0OO0o0OM7995O0OOoO0OOo = m7995O0OOoO0OOo(file2);
                if (!file.setWritable(false)) {
                    AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SysUtil", "error removing " + file.getCanonicalPath() + " write permission");
                }
                return c4671O0o0OO0o0OM7995O0OOoO0OOo;
            } catch (Throwable th) {
                th = th;
                if (z && !file.setWritable(false)) {
                    AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SysUtil", "error removing " + file.getCanonicalPath() + " write permission");
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (z) {
                AbstractC4672O0o0oO0o0o.m7918O0O0oO0O0o("SysUtil", "error removing " + file.getCanonicalPath() + " write permission");
            }
            throw th;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String[] m7997O0OooO0Ooo() {
        return MarshmallowSysdeps.getSupportedAbis();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m7998O0o00O0o00() {
        return MarshmallowSysdeps.is64Bit();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static boolean m7999O0o0OO0o0O(Context context, int i) {
        return MarshmallowSysdeps.m8007oOooooOooo(context, i);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static String m8000O0o0oO0o0o(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(":");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.contains("!")) {
                arrayList.add(str2);
            }
        }
        return TextUtils.join(":", arrayList);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m8001O0oO0O0oO0(File file) throws IOException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        throw new IOException("cannot mkdir: " + file);
    }

    @O00ooO00oo
    public static String getClassLoaderLdLoadLibrary() throws NoSuchMethodException, SecurityException {
        ClassLoader classLoader = SoLoader.class.getClassLoader();
        if (classLoader == null || (classLoader instanceof BaseDexClassLoader)) {
            try {
                return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", null).invoke((BaseDexClassLoader) classLoader, null);
            } catch (Exception e) {
                AbstractC4672O0o0oO0o0o.m7921oOoOoOoO("SysUtil", "Cannot call getLdLibraryPath", e);
                return null;
            }
        }
        throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
    }

    @O00ooO00oo
    public static Method getNativeLoadRuntimeMethod() throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception e) {
            AbstractC4672O0o0oO0o0o.m7919O0OOoO0OOo("SysUtil", "Cannot get nativeLoad method", e);
            return null;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m8002oOOoooOOoo(FileDescriptor fileDescriptor, long j) throws IOException, ErrnoException {
        LollipopSysdeps.fallocateIfSupported(fileDescriptor, j);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m8003oOoOoOoO(File file) throws IOException {
        Stack stack = new Stack();
        stack.push(file);
        ArrayList arrayList = new ArrayList();
        while (!stack.isEmpty()) {
            File file2 = (File) stack.pop();
            if (file2.isDirectory()) {
                arrayList.add(file2);
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles != null) {
                    for (File file3 : fileArrListFiles) {
                        stack.push(file3);
                    }
                }
            } else {
                m8005oOooooOooo(file2);
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m8005oOooooOooo((File) arrayList.get(size));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m8004oOooOoOooO(RandomAccessFile randomAccessFile, InputStream inputStream, int i, byte[] bArr) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, 0, Math.min(bArr.length, i - i2));
            if (i3 == -1) {
                break;
            }
            randomAccessFile.write(bArr, 0, i3);
            i2 += i3;
        }
        return i2;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m8005oOooooOooo(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.canWrite() && !parentFile.setWritable(true)) {
            AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SysUtil", "Enable write permission failed: " + parentFile);
        }
        if (file.delete() || !file.exists()) {
            return;
        }
        throw new IOException("Could not delete file " + file);
    }
}
