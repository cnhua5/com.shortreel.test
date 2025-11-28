package com.ss.mediakit.net;

import android.net.Network;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.LocalDNS;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class LocalDNS extends BaseDNS {
    private static final String TAG = "LocalDNS";
    private static final int TIME_OUT = 10000;
    private InetAddress[] mAddress;
    private Future mFuture;
    private boolean mRet;

    /* renamed from: com.ss.mediakit.net.LocalDNS$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static /* synthetic */ String m13165O00ooO00oo(AnonymousClass1 anonymousClass1) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "----call local dns, host:%s", LocalDNS.this.mHostname);
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static /* synthetic */ String m13166O0O0oO0O0o(AnonymousClass1 anonymousClass1) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "****end call local dns, iplist null host:%s", LocalDNS.this.mHostname);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static /* synthetic */ String m13168oOOoooOOoo(AnonymousClass1 anonymousClass1, Throwable th) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "****end call local dns, end exception:%s host:%s", th, LocalDNS.this.mHostname);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static /* synthetic */ String m13169oOoOoOoO(AnonymousClass1 anonymousClass1) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "****end call local dns, not get address host:%s", LocalDNS.this.mHostname);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ String m13171oOooooOooo(AnonymousClass1 anonymousClass1, String str) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "****end call local dns, suc iplist:%s host:%s", str, LocalDNS.this.mHostname);
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooo0ȇooo0एȇ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return LocalDNS.AnonymousClass1.m13165O00ooO00oo(this.f14924oOooOoOooO);
                }
            });
            try {
                Network curNetwork = AVMDLMultiNetwork.getCurNetwork();
                if (curNetwork != null) {
                    AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooo0oȈooo0oʹȈ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "do local by cellular network", new Object[0]);
                        }
                    });
                    LocalDNS localDNS = LocalDNS.this;
                    localDNS.mAddress = curNetwork.getAllByName(localDNS.mHostname);
                } else {
                    AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oooO0ȊoooO0ຼȊ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "do local by default network", new Object[0]);
                        }
                    });
                    LocalDNS localDNS2 = LocalDNS.this;
                    localDNS2.mAddress = InetAddress.getAllByName(localDNS2.mHostname);
                }
                LocalDNS.this.mRet = true;
                if (LocalDNS.this.mAddress == null) {
                    AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooooȏoooo࣢ȏ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return LocalDNS.AnonymousClass1.m13169oOoOoOoO(this.f14928oOooOoOooO);
                        }
                    });
                    LocalDNS localDNS3 = LocalDNS.this;
                    localDNS3.notifyError(new AVMDLDNSInfo(0, localDNS3.mHostname, (String) null, 0L, localDNS3.mId, localDNS3.mTaskType));
                    return;
                }
                final String str = "";
                for (int i = 0; i < LocalDNS.this.mAddress.length; i++) {
                    String hostAddress = LocalDNS.this.mAddress[i].getHostAddress();
                    if (!TextUtils.isEmpty(hostAddress)) {
                        str = TextUtils.isEmpty(str) ? str + hostAddress : str + "," + hostAddress;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oooooȐoooooງȐ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return LocalDNS.AnonymousClass1.m13166O0O0oO0O0o(this.f14927oOooOoOooO);
                        }
                    });
                    LocalDNS localDNS4 = LocalDNS.this;
                    localDNS4.notifyError(new AVMDLDNSInfo(0, localDNS4.mHostname, (String) null, 0L, localDNS4.mId, localDNS4.mTaskType));
                    return;
                }
                AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooooȑooooސȑ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****default expiredtime:%d force expiredtime:%d ", Integer.valueOf(AVMDLDNSParser.mGlobalDefaultExpiredTime), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
                    }
                });
                int i2 = AVMDLDNSParser.mGlobalForceExpiredTime;
                if (i2 <= 0) {
                    i2 = AVMDLDNSParser.mGlobalDefaultExpiredTime;
                }
                String str2 = LocalDNS.this.mHostname;
                long jCurrentTimeMillis = System.currentTimeMillis() + (i2 * 1000);
                LocalDNS localDNS5 = LocalDNS.this;
                AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(0, str2, str, jCurrentTimeMillis, localDNS5.mId, localDNS5.mTaskType);
                aVMDLDNSInfo.setDnsExtInfo("ttl", i2);
                IPCache.getInstance().put(LocalDNS.this.mHostname, aVMDLDNSInfo);
                LocalDNS.this.notifySuccess(aVMDLDNSInfo);
                if (AVMDLLog.isLogLevelEnabled(1)) {
                    AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O00oȗO00oǁȗ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return LocalDNS.AnonymousClass1.m13171oOooooOooo(this.f14795oOooOoOooO, str);
                        }
                    });
                }
            } catch (Throwable th) {
                th.printStackTrace();
                LocalDNS.this.mRet = true;
                AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oooOOȌoooOOšȌ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return LocalDNS.AnonymousClass1.m13168oOOoooOOoo(this.f14925oOooOoOooO, th);
                    }
                });
                LocalDNS localDNS6 = LocalDNS.this;
                localDNS6.notifyError(new AVMDLDNSInfo(0, localDNS6.mHostname, (String) null, 0L, localDNS6.mId, localDNS6.mTaskType));
            }
        }
    }

    public static class MyRunnable implements Runnable {
        private final WeakReference<LocalDNS> mLocalDNSRef;

        public MyRunnable(LocalDNS localDNS) {
            this.mLocalDNSRef = new WeakReference<>(localDNS);
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0O0oȘO0O0oಌȘ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "----implement delayed check for local dns", new Object[0]);
                }
            });
            LocalDNS localDNS = this.mLocalDNSRef.get();
            if (localDNS == null) {
                AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0o0ȢO0o0ၭȢ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end implement delayed check for local dns, dns object null", new Object[0]);
                    }
                });
            } else {
                if (localDNS.mRet) {
                    return;
                }
                localDNS.cancel();
                AVMDLLog.d(LocalDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oȥO0oࡐȥ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end implement delayed check cancel local dns,", new Object[0]);
                    }
                });
                localDNS.notifyError(new AVMDLDNSInfo(0, localDNS.mHostname, (String) null, 0L, localDNS.mId, -1));
            }
        }
    }

    public LocalDNS(String str, Handler handler, int i) {
        super(str, handler, i);
        this.mRet = false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m13163oOooOoOooO(LocalDNS localDNS, Exception exc) {
        localDNS.getClass();
        return String.format(Locale.US, "****end call local dns, exception:%s host:%s", exc, localDNS.mHostname);
    }

    @Override // com.ss.mediakit.net.BaseDNS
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

    @Override // com.ss.mediakit.net.BaseDNS
    public void close() {
        super.close();
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public boolean isRunning() {
        return this.mRet;
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void start() {
        try {
            this.mFuture = AVMDLThreadPool.addExecuteTask(new AnonymousClass1());
        } catch (Exception e) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.ooOooȅooOooǻȅ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return LocalDNS.m13163oOooOoOooO(this.f14922oOooOoOooO, e);
                }
            });
            notifyError(new AVMDLDNSInfo(0, this.mHostname, (String) null, 0L, this.mId, this.mTaskType));
        }
        this.mHandler.postDelayed(new MyRunnable(this), 10000L);
    }
}
