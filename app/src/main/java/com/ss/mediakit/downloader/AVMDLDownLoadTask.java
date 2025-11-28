package com.ss.mediakit.downloader;

import android.annotation.SuppressLint;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLThreadPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class AVMDLDownLoadTask {
    public static final int IsHttpOpen = 0;
    public static final int IsHttpRead = 1;
    public static final int IsInValidStep = -1;
    public static final int IsReponseHeader = 0;
    public static final int IsResponseComplete = 3;
    public static final int IsResponseData = 1;
    public static final int IsResponseDownloadInterruptEnd = 5;
    public static final int IsResponseError = 2;
    public static final int IsResponseInfo = 4;
    private static final String TAG = "AVMDLDownLoadTask";
    private File file;
    FileOutputStream fos;
    private Future mFuture;
    private AVMDLRequest mRequest;
    private AVMDLResponse mResponse;
    private long mHandle = 0;
    private boolean mIsRunning = false;
    private int mStep = -1;
    private Lock mHandleLock = new ReentrantLock();
    private Lock mResonseLock = new ReentrantLock();

    private static native void _notifyLoadInfo(long j, int i, long j2, long j3, String str);

    private static native int _onRecvData(long j, byte[] bArr, int i);

    @SuppressLint({"CI_DefaultLocale"})
    private void cancelResponse() {
        try {
            this.mResonseLock.lock();
            if (this.mResponse != null) {
                AVMDLLog.d(TAG, "start cancel response");
                final long jCurrentTimeMillis = System.currentTimeMillis();
                this.mResponse.cancel();
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.O000oŠO000o͗Š
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "end cancel cost time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                });
            }
        } finally {
            this.mResonseLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public AVMDLResponse httOpen(AVMDLRequest aVMDLRequest) throws Exception {
        int i;
        AVMDLResponse aVMDLResponseExcute;
        int i2;
        AVMDLLog.d(TAG, "start http open, url:" + aVMDLRequest.urls[aVMDLRequest.mCurlUrlIndex] + "object:" + this + "handle:" + this.mHandle);
        int i3 = aVMDLRequest.mCurlUrlIndex;
        setResponse(null);
        final int length = i3;
        do {
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i4 = aVMDLRequest.mUrlState[length];
                final int i5 = aVMDLRequest.mUrlErrCount[length];
                final int i6 = aVMDLRequest.mMaxTryCout;
                final String str = aVMDLRequest.urls[length];
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.oOooOęoOooOၑę
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return AVMDLDownLoadTask.m13025oOoOoOoO(length, i4, i5, i6, str);
                    }
                });
            }
            if (aVMDLRequest.mUrlState[length] == 0 && ((i = aVMDLRequest.mMaxTryCout) <= 0 || aVMDLRequest.mUrlErrCount[length] < i)) {
                try {
                    aVMDLResponseExcute = AVMDLHttpExcutor.excute(aVMDLRequest, length);
                } catch (IOException e) {
                    AVMDLLog.d(TAG, "io exception:" + e.getLocalizedMessage() + "for url:" + aVMDLRequest.urls[length]);
                    aVMDLResponseExcute = null;
                }
                if (aVMDLResponseExcute != null && aVMDLResponseExcute.isOpenSuccessful()) {
                    AVMDLLog.d(TAG, "http open suc");
                    setResponse(aVMDLResponseExcute);
                    notifyToNative(0, aVMDLResponseExcute.statusCode, aVMDLResponseExcute.contentlength, null);
                    AVMDLLog.d(TAG, "end http open");
                    aVMDLResponseExcute.request = aVMDLRequest;
                    return aVMDLResponseExcute;
                }
                int[] iArr = aVMDLRequest.mUrlErrCount;
                iArr[length] = iArr[length] + 1;
                if (aVMDLResponseExcute != null && (i2 = aVMDLResponseExcute.statusCode) >= 400 && i2 < 600) {
                    aVMDLRequest.mUrlState[length] = 1;
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.oOoooĚoOoooюĚ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "set url state forbidden index:%d", Integer.valueOf(length));
                        }
                    });
                }
            }
            length = (length + 1) % aVMDLRequest.urls.length;
        } while (length != i3);
        AVMDLLog.d(TAG, "end http open");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CI_DefaultLocale"})
    public AVMDLResponse httpRead(AVMDLResponse aVMDLResponse, byte[] bArr) throws IOException {
        int data = aVMDLResponse.readData(bArr);
        if (data <= 0) {
            return aVMDLResponse;
        }
        try {
            this.mHandleLock.lock();
            long j = this.mHandle;
            if (j != 0) {
                _onRecvData(j, bArr, data);
            }
            return aVMDLResponse;
        } finally {
            this.mHandleLock.unlock();
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ String m13025oOoOoOoO(int i, int i2, int i3, int i4, String str) {
        return String.format(Locale.US, "http open index:%d state:%d trycount:%d maxTry:%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) + " url:" + str;
    }

    @SuppressLint({"CI_DefaultLocale"})
    private void setHandle(final long j) {
        try {
            this.mHandleLock.lock();
            this.mHandle = j;
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.oOoOŞoOoO๓Ş
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "set handle:%d", Long.valueOf(j));
                }
            });
        } finally {
            this.mHandleLock.unlock();
        }
    }

    private void setResponse(AVMDLResponse aVMDLResponse) {
        this.mResonseLock.lock();
        this.mResponse = aVMDLResponse;
        this.mResonseLock.unlock();
    }

    public void close() {
        setHandle(0L);
        this.mIsRunning = false;
        cancelResponse();
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void notifyToNative(final int i, final long j, final long j2, String str) {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.downloader.oOOooşoOOooವş
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "notify type:%d code:%d param:%d ", Integer.valueOf(i), Long.valueOf(j), Long.valueOf(j2));
            }
        });
        try {
            this.mHandleLock.lock();
            long j3 = this.mHandle;
            if (j3 != 0) {
                _notifyLoadInfo(j3, i, j, j2, str);
            }
            this.mHandleLock.unlock();
        } catch (Throwable th) {
            this.mHandleLock.unlock();
            throw th;
        }
    }

    public int open(long j, Object obj, Object obj2, int i, int i2, int i3) {
        if (j == 0 || obj == null) {
            AVMDLLog.e(TAG, "handle zero err");
            return -1;
        }
        AVMDLRequest aVMDLRequest = (AVMDLRequest) obj;
        String[] strArr = aVMDLRequest.urls;
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.e(TAG, "no url err");
            return -2;
        }
        this.mRequest = aVMDLRequest;
        setHandle(j);
        this.mStep = 0;
        this.mIsRunning = true;
        this.mFuture = AVMDLThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.mediakit.downloader.AVMDLDownLoadTask.1
            @Override // java.lang.Runnable
            public void run() throws Exception {
                StringBuilder sb = new StringBuilder();
                sb.append("request start:");
                sb.append(AVMDLDownLoadTask.this.mRequest.urls[0]);
                AVMDLLog.d(AVMDLDownLoadTask.TAG, sb.toString() != null ? AVMDLDownLoadTask.this.mRequest.urls[0] : "url is null");
                AVMDLResponse aVMDLResponse = new AVMDLResponse(AVMDLDownLoadTask.this.mRequest, null, null);
                byte[] bArr = new byte[32768];
                while (AVMDLDownLoadTask.this.mIsRunning) {
                    int i4 = AVMDLDownLoadTask.this.mStep;
                    if (i4 == 0) {
                        aVMDLResponse = AVMDLDownLoadTask.this.httOpen(aVMDLResponse.request);
                        if (aVMDLResponse == null || !aVMDLResponse.isOpenSuccessful()) {
                            AVMDLDownLoadTask.this.notifyToNative(2, -777L, 0L, null);
                            AVMDLLog.d(AVMDLDownLoadTask.TAG, "request is error http open fail");
                            return;
                        }
                        AVMDLDownLoadTask.this.mStep = 1;
                    } else if (i4 != 1) {
                        continue;
                    } else {
                        aVMDLResponse = AVMDLDownLoadTask.this.httpRead(aVMDLResponse, bArr);
                        if (!aVMDLResponse.isReadSuccessful()) {
                            AVMDLLog.d(AVMDLDownLoadTask.TAG, "read fail try http open");
                            AVMDLDownLoadTask.this.mStep = 0;
                        } else if (aVMDLResponse.isFinish()) {
                            AVMDLDownLoadTask.this.notifyToNative(3, 0L, aVMDLResponse.contentlength, null);
                            AVMDLLog.d(AVMDLDownLoadTask.TAG, "request is finish");
                            return;
                        }
                    }
                }
                AVMDLLog.d(AVMDLDownLoadTask.TAG, "request is interrupt end url:" + AVMDLDownLoadTask.this.mRequest.urls[0]);
                AVMDLDownLoadTask.this.notifyToNative(5, 0L, 0L, null);
            }
        });
        return 0;
    }
}
