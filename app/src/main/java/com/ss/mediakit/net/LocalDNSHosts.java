package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public class LocalDNSHosts {
    private static final String TAG = "BatchParseLocalDNSHosts";
    private static final int TIME_OUT = 10000;
    private InetAddress[] mAddress;
    private Future mFuture;
    protected Handler mHandler;
    public String[] mHosts;
    public String mId;
    private boolean mRet = false;
    protected boolean mCancelled = false;
    protected AVMDLNetClient mNetClient = null;

    /* renamed from: com.ss.mediakit.net.LocalDNSHosts$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"CI_DefaultLocale"})
        public void run() {
            AVMDLLog.d(LocalDNSHosts.TAG, "----call local dns batch parse");
            int i = 0;
            while (true) {
                LocalDNSHosts localDNSHosts = LocalDNSHosts.this;
                String[] strArr = localDNSHosts.mHosts;
                if (i >= strArr.length) {
                    localDNSHosts.mRet = true;
                    AVMDLLog.d(LocalDNSHosts.TAG, "****end call local dns batch parse");
                    return;
                }
                if (!TextUtils.isEmpty(strArr[i])) {
                    try {
                        LocalDNSHosts localDNSHosts2 = LocalDNSHosts.this;
                        localDNSHosts2.mAddress = InetAddress.getAllByName(localDNSHosts2.mHosts[i]);
                        final String str = "";
                        for (int i2 = 0; i2 < LocalDNSHosts.this.mAddress.length; i2++) {
                            String hostAddress = LocalDNSHosts.this.mAddress[i2].getHostAddress();
                            if (!TextUtils.isEmpty(hostAddress)) {
                                str = TextUtils.isEmpty(str) ? str + hostAddress : str + "," + hostAddress;
                            }
                        }
                        if (AVMDLLog.isLogLevelEnabled(1)) {
                            final String str2 = LocalDNSHosts.this.mHosts[i];
                            AVMDLLog.d(LocalDNSHosts.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oooȭO0oooжȭ
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return String.format(Locale.US, "host:%s pasrse suc result:%s", str2, str);
                                }
                            });
                        }
                        if (!TextUtils.isEmpty(str)) {
                            AVMDLLog.d(LocalDNSHosts.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoOoȮOoOoՏȮ
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return String.format(Locale.US, "****default expiredtime:%d force expiredtime:%d ", Integer.valueOf(AVMDLDNSParser.mGlobalDefaultExpiredTime), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
                                }
                            });
                            int i3 = AVMDLDNSParser.mGlobalForceExpiredTime;
                            if (i3 <= 0) {
                                i3 = AVMDLDNSParser.mGlobalDefaultExpiredTime;
                            }
                            IPCache.getInstance().put(LocalDNSHosts.this.mHosts[i], new AVMDLDNSInfo(0, LocalDNSHosts.this.mHosts[i], str, (i3 * 1000) + System.currentTimeMillis(), LocalDNSHosts.this.mId, -1));
                        }
                    } catch (Throwable th) {
                        if (AVMDLLog.isLogLevelEnabled(1)) {
                            final String str3 = LocalDNSHosts.this.mHosts[i];
                            AVMDLLog.d(LocalDNSHosts.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0ooOȬO0ooOࡈȬ
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return String.format(Locale.US, "host:%s pasrse err:%s", str3, th.getMessage());
                                }
                            });
                        }
                    }
                }
                i++;
            }
        }
    }

    public static class MyRunnable implements Runnable {
        private final WeakReference<LocalDNSHosts> mLocalDNSRef;

        public MyRunnable(LocalDNSHosts localDNSHosts) {
            this.mLocalDNSRef = new WeakReference<>(localDNSHosts);
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLLog.d(LocalDNSHosts.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OO00OȰOO00OࢠȰ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "----implement delayed check for local dns", new Object[0]);
                }
            });
            LocalDNSHosts localDNSHosts = this.mLocalDNSRef.get();
            if (localDNSHosts == null) {
                AVMDLLog.d(LocalDNSHosts.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OO00oȱOO00oԀȱ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end implement delayed check for local dns, dns object null", new Object[0]);
                    }
                });
            } else {
                if (localDNSHosts.mRet) {
                    return;
                }
                localDNSHosts.cancel();
                AVMDLLog.d(LocalDNSHosts.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OO0OȲOO0OൊȲ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end implement delayed check cancel local dns,", new Object[0]);
                    }
                });
            }
        }
    }

    public LocalDNSHosts(String[] strArr, Handler handler) {
        this.mHosts = strArr;
        this.mHandler = handler;
    }

    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    public void close() {
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    public boolean isRunning() {
        return this.mRet;
    }

    public void start() {
        try {
            this.mFuture = AVMDLThreadPool.addExecuteTask(new AnonymousClass1());
        } catch (Exception e) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oOȧO0oOɼȧ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end call local dns, exception:%s", e);
                }
            });
        }
        this.mHandler.postDelayed(new MyRunnable(this), 10000L);
    }
}
