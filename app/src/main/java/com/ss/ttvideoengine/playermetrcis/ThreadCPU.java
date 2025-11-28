package com.ss.ttvideoengine.playermetrcis;

import android.os.Process;
import android.text.TextUtils;
import com.ss.ttvideoengine.NativeThreadInterface;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public class ThreadCPU {
    private static final int INDEX_S_TIME = 13;
    private static final int INDEX_U_TIME = 12;
    private static final String MEDIA_LOAD_TAG = "MediaLoad";
    private static final String PROC_PATH = "/proc/self/stat";
    private static final String TAG = "ThreadCPU";
    private static final String TASK_PATH_PREFIX = "/proc/self/task/";
    private static final String TASK_PATH_SUFFIX = "/stat";
    public static NativeThreadInterface gNativeThreadInterface = null;
    private static final int kClockTicksMs = 10;
    public static boolean sCpuRefreshFix = false;
    public static boolean sUseNativeThread = false;
    private final ConcurrentHashMap<String, Object> mCpuMap = new ConcurrentHashMap<>();
    private CopyOnWriteArrayList<ThreadInfo> mStaticThreads = null;
    private CopyOnWriteArrayList<ThreadInfo> mSingleThreads = null;
    private CopyOnWriteArrayList<Integer> mNativeTids = null;
    private ThreadInfo total = null;
    private int mMdlCpuOverZero = 0;

    private ThreadInfo getMultiCpuTime(String str, ThreadInfo threadInfo, String str2) {
        Object obj;
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        long time = parseTime(str);
        if (time != -1) {
            HashMap<String, Object> map = threadInfo.mMutiThreadUsage;
            if (map != null) {
                if (map.containsKey(str2) && (obj = threadInfo.mMutiThreadUsage.get(str2)) != null && time - ((Long) obj).longValue() > 0) {
                    this.mMdlCpuOverZero++;
                }
                threadInfo.mMutiThreadUsage.put(str2, Long.valueOf(time));
            }
            threadInfo.cpuTime += time;
        }
        return threadInfo;
    }

    private ThreadInfo getSingleCpuTime(String str, ThreadInfo threadInfo) {
        NativeThreadInterface nativeThreadInterface;
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        if (sUseNativeThread && (nativeThreadInterface = gNativeThreadInterface) != null) {
            try {
                threadInfo.cpuUsage = nativeThreadInterface.getThreadCpuUsage(Integer.parseInt(threadInfo.pid));
            } catch (Exception unused) {
            }
            return threadInfo;
        }
        long time = parseTime(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (threadInfo.currentTime == 0 || time == -1) {
            threadInfo.cpuUsage = -1.0f;
        } else {
            threadInfo.cpuUsage = (time - threadInfo.cpuTime) / (jCurrentTimeMillis - r4);
        }
        threadInfo.cpuTime = time;
        threadInfo.currentTime = jCurrentTimeMillis;
        return threadInfo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ void m13212oOoOoOoO(ThreadCPU threadCPU) {
        File[] fileArrListFiles;
        threadCPU.getClass();
        try {
            File file = new File("/proc/" + Process.myPid() + "/task/");
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                String file3 = threadCPU.readFile(file2.getPath() + TASK_PATH_SUFFIX);
                if (!file3.isEmpty()) {
                    try {
                        threadCPU.transStaticThread(threadCPU.parseStat(file3));
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m13213oOooOoOooO(ThreadCPU threadCPU) throws Throwable {
        for (int i = 0; i < threadCPU.mSingleThreads.size(); i++) {
            threadCPU.refreshInternal(threadCPU.mSingleThreads.get(i));
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ void m13214oOooooOooo(ThreadCPU threadCPU) throws Throwable {
        HashSet<String> hashSet;
        String str;
        NativeThreadInterface nativeThreadInterface;
        threadCPU.getClass();
        if (sUseNativeThread && (nativeThreadInterface = gNativeThreadInterface) != null) {
            nativeThreadInterface.carethreadList(threadCPU.mNativeTids);
        }
        for (int i = 0; i < threadCPU.mStaticThreads.size(); i++) {
            ThreadInfo threadInfo = threadCPU.mStaticThreads.get(i);
            if (!sCpuRefreshFix || i != 0) {
                if (threadInfo.type == 2 && (hashSet = threadInfo.pids) != null && hashSet.size() > 0 && (str = threadInfo.pidName) != null && str.contains(MEDIA_LOAD_TAG)) {
                    threadCPU.mCpuMap.put("mdl_cpu_rate", Float.valueOf((float) (threadCPU.mMdlCpuOverZero / (threadInfo.pids.size() * 1.0d))));
                }
                threadCPU.refreshInternal(threadInfo);
            }
        }
        for (int i2 = 0; i2 < threadCPU.mSingleThreads.size(); i2++) {
            threadCPU.refreshInternal(threadCPU.mSingleThreads.get(i2));
        }
        ThreadInfo threadInfo2 = threadCPU.total;
        if (threadInfo2 == null || !sCpuRefreshFix) {
            return;
        }
        threadCPU.getProcInfo(threadInfo2);
    }

    private ThreadInfo refreshCpu(ThreadInfo threadInfo) throws Throwable {
        if (threadInfo == null) {
            return null;
        }
        ThreadInfo threadInfo2 = this.total;
        if (threadInfo2 != null && !sCpuRefreshFix) {
            getProcInfo(threadInfo2);
        }
        int i = threadInfo.type;
        if (i == 1) {
            getSingleThreadInfoByID(threadInfo.pid, threadInfo);
            return threadInfo;
        }
        if (i == 2 && threadInfo.pids != null) {
            threadInfo.cpuTime = 0L;
            if (threadInfo.currentTime == 0) {
                threadInfo.currentTime = System.currentTimeMillis();
            }
            getMultiThreadInfoByID(threadInfo.pids, threadInfo);
            if (threadInfo.cpuTimeStart == 0) {
                threadInfo.cpuTimeStart = threadInfo.cpuTime;
                return threadInfo;
            }
            threadInfo.cpuUsage = (threadInfo.cpuTime - r2) / (System.currentTimeMillis() - threadInfo.currentTime);
        }
        return threadInfo;
    }

    private void refreshForVV() {
        CopyOnWriteArrayList<ThreadInfo> copyOnWriteArrayList = this.mSingleThreads;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        if (this.mSingleThreads.size() <= 0 || this.mSingleThreads.get(0).cpuTime != -1) {
            EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.playermetrcis.oOooOęoOooOၑę
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    ThreadCPU.m13213oOooOoOooO(this.f14972oOOoooOOoo);
                }
            });
        }
    }

    private void refreshInternal(ThreadInfo threadInfo) throws Throwable {
        String str;
        String lowerCase;
        refreshCpu(threadInfo);
        if (threadInfo == null || (str = threadInfo.pidName) == null) {
            return;
        }
        if (str.contains("-")) {
            int iIndexOf = threadInfo.pidName.indexOf("-");
            if (iIndexOf > 0) {
                lowerCase = threadInfo.pidName.substring(0, iIndexOf);
                if (lowerCase != null) {
                    lowerCase = lowerCase.toLowerCase(Locale.ROOT);
                }
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = threadInfo.pidName.toLowerCase(Locale.ROOT);
        }
        if (lowerCase != null) {
            if (!sCpuRefreshFix) {
                this.mCpuMap.put(lowerCase, Float.valueOf(threadInfo.cpuUsage));
                return;
            }
            float f = threadInfo.cpuUsage;
            if (f != -1.0f) {
                this.mCpuMap.put(lowerCase, Float.valueOf(f));
            }
        }
    }

    public ThreadInfo getMultiThreadInfoByID(HashSet<String> hashSet, ThreadInfo threadInfo) throws Throwable {
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        this.mMdlCpuOverZero = 0;
        Iterator<String> it = hashSet.iterator();
        while (it.hasNext()) {
            String next = it.next();
            String file = readFile(TASK_PATH_PREFIX + next + TASK_PATH_SUFFIX);
            if (file == null || file.isEmpty()) {
                it.remove();
            } else {
                getMultiCpuTime(file, threadInfo, next);
            }
        }
        return threadInfo;
    }

    public Map<String, Object> getPlayerThreads() {
        return new HashMap(this.mCpuMap);
    }

    public ThreadInfo getProcInfo(ThreadInfo threadInfo) {
        if (!sUseNativeThread || gNativeThreadInterface == null) {
            getSingleCpuTime(readFile("/proc/self/stat"), threadInfo);
        } else {
            getSingleCpuTime(null, threadInfo);
        }
        float f = threadInfo.cpuUsage;
        if (f > 0.0f) {
            this.mCpuMap.put("proc", Float.valueOf(f));
        }
        return threadInfo;
    }

    public ThreadInfo getSingleThreadInfoByID(String str, ThreadInfo threadInfo) {
        if (threadInfo == null) {
            threadInfo = new ThreadInfo();
        }
        if (str == null) {
            return threadInfo;
        }
        getSingleCpuTime(readFile(TASK_PATH_PREFIX + str + TASK_PATH_SUFFIX), threadInfo);
        return threadInfo;
    }

    public void initProc(String str, int i) {
        ThreadInfo threadInfo = new ThreadInfo();
        threadInfo.pidName = str;
        if (str == null || !str.equals(MEDIA_LOAD_TAG)) {
            threadInfo.type = 1;
        } else {
            threadInfo.type = 2;
        }
        this.mStaticThreads.add(threadInfo);
    }

    public boolean initThreadMonitor(ArrayList<String> arrayList) {
        int i = 0;
        if (arrayList == null) {
            return false;
        }
        this.mStaticThreads = new CopyOnWriteArrayList<>();
        this.mSingleThreads = new CopyOnWriteArrayList<>();
        this.mNativeTids = new CopyOnWriteArrayList<>();
        ThreadInfo threadInfo = new ThreadInfo();
        threadInfo.pidName = "proc";
        threadInfo.type = 1;
        this.total = threadInfo;
        ThreadInfo threadInfo2 = new ThreadInfo();
        threadInfo2.pidName = "self";
        threadInfo2.pid = Process.myPid() + "";
        threadInfo2.type = 1;
        this.mStaticThreads.add(threadInfo2);
        while (i < arrayList.size()) {
            String str = arrayList.get(i);
            i++;
            initProc(str, i);
        }
        return true;
    }

    public String[] parseStat(String str) {
        char[] charArray = str.toCharArray();
        String str2 = null;
        String str3 = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= charArray.length) {
                break;
            }
            char c = charArray[i];
            if (c == ' ' && str3 == null) {
                str3 = new String(charArray, 0, i);
            }
            if (c == '(') {
                i2 = i + 1;
            }
            if (c == ')') {
                str2 = new String(charArray, i2, i - i2);
                break;
            }
            i++;
        }
        return new String[]{str3, str2};
    }

    public long parseTime(String str) {
        if (str == null || str.isEmpty()) {
            return -1L;
        }
        char[] charArray = str.toCharArray();
        String str2 = null;
        int i = 0;
        String str3 = null;
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (i >= charArray.length) {
                break;
            }
            char c = charArray[i];
            if (c == ' ') {
                if (i2 != 12) {
                    if (i2 == 13) {
                        str2 = new String(charArray, i3, i - i3);
                        break;
                    }
                } else {
                    str3 = new String(charArray, i3, i - i3);
                }
                if (z) {
                    i2++;
                    i3 = i + 1;
                }
            }
            if (c == ')') {
                z = true;
            }
            i++;
        }
        if (str3 == null || str2 == null) {
            return -1L;
        }
        try {
            return (Integer.parseInt(str3) + Integer.parseInt(str2)) * 10;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public String readFile(String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                bufferedInputStream = new BufferedInputStream(fileInputStream);
            } catch (Exception unused) {
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i));
                }
                String string = sb.toString();
                try {
                    bufferedInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return string;
            } catch (Exception unused2) {
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return "";
            } catch (Throwable th3) {
                th = th3;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (fileInputStream == null) {
                    throw th;
                }
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e6) {
                    e6.printStackTrace();
                    throw th;
                }
            }
        } catch (Exception unused3) {
            fileInputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            bufferedInputStream = null;
        }
    }

    public void refresh() {
        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.playermetrcis.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ThreadCPU.m13214oOooooOooo(this.f14973oOOoooOOoo);
            }
        });
    }

    public void refreshSingleThreads(String str) {
        if (TextUtils.isEmpty(str) || this.mSingleThreads == null) {
            return;
        }
        String[] strArrSplit = str.split("=|;");
        this.mSingleThreads.clear();
        this.mNativeTids.clear();
        for (int i = 0; i < strArrSplit.length - 1; i += 2) {
            ThreadInfo threadInfo = new ThreadInfo();
            threadInfo.type = 1;
            threadInfo.pidName = strArrSplit[i];
            int i2 = i + 1;
            threadInfo.pid = strArrSplit[i2];
            this.mSingleThreads.add(threadInfo);
            if (sUseNativeThread) {
                try {
                    this.mNativeTids.add(Integer.valueOf(Integer.parseInt(strArrSplit[i2])));
                } catch (Exception unused) {
                }
            }
        }
    }

    public void refreshStaticThreads() {
        EngineThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.ttvideoengine.playermetrcis.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                ThreadCPU.m13212oOoOoOoO(this.f14971oOOoooOOoo);
            }
        });
    }

    public void refreshWhenBegin() {
        refreshForVV();
    }

    public void refreshWhenEnd() {
        refreshForVV();
    }

    public boolean transMulti(String[] strArr, int i) {
        HashSet<String> hashSet;
        if (this.mStaticThreads.get(i).pids == null) {
            this.mStaticThreads.get(i).pids = new HashSet<>();
        }
        if (this.mStaticThreads.get(i).mMutiThreadUsage == null) {
            this.mStaticThreads.get(i).mMutiThreadUsage = new HashMap<>();
        }
        if (this.mStaticThreads.get(i).pids == null || (hashSet = this.mStaticThreads.get(i).pids) == null || hashSet.contains(strArr[0])) {
            return true;
        }
        hashSet.add(strArr[0]);
        return true;
    }

    public void transStaticThread(String[] strArr) {
        for (int i = 1; i < this.mStaticThreads.size() + 1; i++) {
            if (strArr.length == 2 && strArr[1].startsWith(this.mStaticThreads.get(i).pidName)) {
                if (this.mStaticThreads.get(i).type == 2) {
                    transMulti(strArr, i);
                    return;
                }
                ThreadInfo threadInfo = this.mStaticThreads.get(i);
                threadInfo.reset();
                threadInfo.pid = strArr[0];
                threadInfo.currentTime = System.currentTimeMillis();
                return;
            }
        }
    }
}
