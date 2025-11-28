package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.CustomHTTPDNS;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public class CustomHTTPDNS extends BaseDNS {
    private static final String TAG = "CustomHTTPDNS";
    private static final int TIME_OUT = 10000;
    private InetAddress[] mAddress;
    private Future mFuture;
    private boolean mRet;

    /* renamed from: com.ss.mediakit.net.CustomHTTPDNS$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static /* synthetic */ String m13136oOOoooOOoo(AnonymousClass1 anonymousClass1, String str) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "****end call custom httpdns, suc iplist:%s host:%s", str, CustomHTTPDNS.this.mHostname);
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static /* synthetic */ String m13137oOoOoOoO(AnonymousClass1 anonymousClass1) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "****end call custom httpdns, result null or iplist null host:%s", CustomHTTPDNS.this.mHostname);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ String m13139oOooooOooo(AnonymousClass1 anonymousClass1) {
            anonymousClass1.getClass();
            return String.format(Locale.US, "----call custom httpdns, host:%s custom parser:%d", CustomHTTPDNS.this.mHostname, Integer.valueOf(AVMDLDNSParser.mCustomHttpDNSParser == null ? 0 : 1));
        }

        @Override // java.lang.Runnable
        @SuppressLint({"CI_DefaultLocale"})
        public void run() {
            AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOOǠoOOOྺǠ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return CustomHTTPDNS.AnonymousClass1.m13139oOooooOooo(this.f14891oOooOoOooO);
                }
            });
            AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser = AVMDLDNSParser.mCustomHttpDNSParser;
            AVMDLCustomHTTPDNSParserResult host = aVMDLCustomHTTPDNSParser != null ? aVMDLCustomHTTPDNSParser.parseHost(CustomHTTPDNS.this.mHostname) : null;
            CustomHTTPDNS.this.mRet = true;
            if (host == null || TextUtils.isEmpty(host.mIPList)) {
                AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOOOǡoOOOOՔǡ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return CustomHTTPDNS.AnonymousClass1.m13137oOoOoOoO(this.f14890oOooOoOooO);
                    }
                });
                CustomHTTPDNS customHTTPDNS = CustomHTTPDNS.this;
                customHTTPDNS.notifyError(new AVMDLDNSInfo(4, customHTTPDNS.mHostname, (String) null, 0L, customHTTPDNS.mId, customHTTPDNS.mTaskType));
                return;
            }
            AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOOoǢoOOOoӿǢ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****default expiredtime:%d force expiredtime:%d ", Integer.valueOf(AVMDLDNSParser.mGlobalDefaultExpiredTime), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
                }
            });
            int i = AVMDLDNSParser.mGlobalForceExpiredTime;
            AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(4, CustomHTTPDNS.this.mHostname, host.mIPList, System.currentTimeMillis() + ((i > 0 ? i : host.mTTL) * 1000), CustomHTTPDNS.this.mId, -1);
            IPCache.getInstance().put(CustomHTTPDNS.this.mHostname, aVMDLDNSInfo);
            CustomHTTPDNS.this.notifySuccess(aVMDLDNSInfo);
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final String str = host.mIPList;
                AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOo0ǣoOOo0̞ǣ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return CustomHTTPDNS.AnonymousClass1.m13136oOOoooOOoo(this.f14892oOooOoOooO, str);
                    }
                });
            }
        }
    }

    public static class MyRunnable implements Runnable {
        private final WeakReference<CustomHTTPDNS> mCustomHTTPDNSRef;

        public MyRunnable(CustomHTTPDNS customHTTPDNS) {
            this.mCustomHTTPDNSRef = new WeakReference<>(customHTTPDNS);
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOoǤoOOoʬǤ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "----implement delayed check for custom httpdns", new Object[0]);
                }
            });
            CustomHTTPDNS customHTTPDNS = this.mCustomHTTPDNSRef.get();
            if (customHTTPDNS == null) {
                AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOo00ǦoOo00ႎǦ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end implement delayed check for custom httpdns, dns object null", new Object[0]);
                    }
                });
            } else {
                if (customHTTPDNS.mRet) {
                    return;
                }
                customHTTPDNS.cancel();
                AVMDLLog.d(CustomHTTPDNS.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOo0OǨoOo0OకǨ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end implement delayed check cancel custom httpdns,", new Object[0]);
                    }
                });
                customHTTPDNS.notifyError(new AVMDLDNSInfo(4, customHTTPDNS.mHostname, (String) null, 0L, customHTTPDNS.mId, -1));
            }
        }
    }

    public CustomHTTPDNS(String str, Handler handler, int i) {
        super(str, handler, i);
        this.mRet = false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m13135oOooOoOooO(CustomHTTPDNS customHTTPDNS, Exception exc) {
        customHTTPDNS.getClass();
        return String.format(Locale.US, "****end call custom httpdns, exception:%s host:%s", exc, customHTTPDNS.mHostname);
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
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOO0ǟoOOO0ࠡǟ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return CustomHTTPDNS.m13135oOooOoOooO(this.f14888oOooOoOooO, e);
                }
            });
            notifyError(new AVMDLDNSInfo(4, this.mHostname, (String) null, 0L, this.mId, this.mTaskType));
        }
        this.mHandler.postDelayed(new MyRunnable(this), 10000L);
    }
}
