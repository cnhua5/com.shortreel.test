package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class IPCache {
    private static final String TAG = "AVMDLIPCache";
    private static volatile IPCache mInstance = null;
    private static String mNetExtraInfo = null;
    private static int mNetType = -1;
    private ConcurrentHashMap<String, AVMDLDNSInfo> mDNSRecord = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, AVMDLDNSInfo> mBackUps = new ConcurrentHashMap<>();
    private Lock lock = new ReentrantLock();
    private Lock backUplock = new ReentrantLock();

    private IPCache() {
    }

    public static IPCache getInstance() {
        if (mInstance == null) {
            synchronized (IPCache.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new IPCache();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static void setCurNetExtraInfo(String str) {
        mNetExtraInfo = str;
    }

    public void clear() {
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public AVMDLDNSInfo get(final String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            AVMDLDNSInfo aVMDLDNSInfo = concurrentHashMap != null ? concurrentHashMap.get(str) : null;
            if (aVMDLDNSInfo != null && !TextUtils.isEmpty(aVMDLDNSInfo.mIpList) && AVMDLDNSParser.mGlobalEnableBackUpIp > 0) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooOOOȁooOOOԚȁ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "enable backup try get backup ip for:%s", str);
                    }
                });
                final AVMDLDNSInfo backUpIp = getBackUpIp(str);
                if (backUpIp != null && !TextUtils.isEmpty(backUpIp.mIpList)) {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooOOoȂooOOoྔȂ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "succ get backup ip:%s", backUpIp.mIpList);
                        }
                    });
                    aVMDLDNSInfo.mIpList += "," + backUpIp.mIpList;
                }
            }
            this.lock.unlock();
            return aVMDLDNSInfo;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public AVMDLDNSInfo getBackUpIp(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.backUplock.lock();
        try {
            return this.mBackUps.get(str);
        } finally {
            this.backUplock.unlock();
        }
    }

    public String getCurNetExtraInfo() {
        return mNetExtraInfo;
    }

    public int getCurNetType() {
        return mNetType;
    }

    public int getRecordSize() {
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            return concurrentHashMap != null ? concurrentHashMap.size() : -1;
        } finally {
            this.lock.unlock();
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void put(final String str, final AVMDLDNSInfo aVMDLDNSInfo) {
        int i;
        if (aVMDLDNSInfo == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.lock.lock();
        try {
            ConcurrentHashMap<String, AVMDLDNSInfo> concurrentHashMap = this.mDNSRecord;
            if (concurrentHashMap != null) {
                final AVMDLDNSInfo aVMDLDNSInfo2 = concurrentHashMap.get(str);
                if (AVMDLDNSParser.mGlobalEnableParallel > 0 && aVMDLDNSInfo2 != null && (i = aVMDLDNSInfo.mType) == 0 && aVMDLDNSInfo2.mType > i && aVMDLDNSInfo2.mExpiredTime > System.currentTimeMillis()) {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooOo0ǾooOo0পǾ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            String str2 = str;
                            AVMDLDNSInfo aVMDLDNSInfo3 = aVMDLDNSInfo;
                            AVMDLDNSInfo aVMDLDNSInfo4 = aVMDLDNSInfo2;
                            return String.format(Locale.US, "put for host:%s enable parallel info.type:%d info.expiredT:%d cache.type:%d cache.expiredT:%d curT:%d info can not replace cache", str2, Integer.valueOf(aVMDLDNSInfo3.mType), Long.valueOf(aVMDLDNSInfo3.mExpiredTime), Integer.valueOf(aVMDLDNSInfo4.mType), Long.valueOf(aVMDLDNSInfo4.mExpiredTime), Long.valueOf(System.currentTimeMillis()));
                        }
                    });
                    this.lock.unlock();
                    return;
                } else {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooOOȀooOOǖȀ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            AVMDLDNSInfo aVMDLDNSInfo3 = aVMDLDNSInfo;
                            return String.format(Locale.US, "put for host:%s type:%d ip:%s", aVMDLDNSInfo3.mHost, Integer.valueOf(aVMDLDNSInfo3.mType), aVMDLDNSInfo3.mIpList);
                        }
                    });
                    this.mDNSRecord.put(str, aVMDLDNSInfo);
                }
            }
            this.lock.unlock();
            AVMDLLog.d(TAG, "update dns info to native");
            AVMDLDataLoader.getInstance().updateDNSInfo(str, aVMDLDNSInfo.mIpList, aVMDLDNSInfo.mExpiredTime, aVMDLDNSInfo.mExtraInfo, aVMDLDNSInfo.mType);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public void putBackUpIp(String str, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.backUplock.lock();
        try {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooOoOȄooOoOͿȄ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    AVMDLDNSInfo aVMDLDNSInfo2 = aVMDLDNSInfo;
                    return String.format(Locale.US, "put backupip for host:%s type:%d ip:%s", aVMDLDNSInfo2.mHost, Integer.valueOf(aVMDLDNSInfo2.mType), aVMDLDNSInfo2.mIpList);
                }
            });
            this.mBackUps.put(str, aVMDLDNSInfo);
        } finally {
            this.backUplock.unlock();
        }
    }

    public void setCurNetType(int i) {
        mNetType = i;
    }
}
