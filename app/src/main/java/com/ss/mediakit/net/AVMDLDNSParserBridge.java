package com.ss.mediakit.net;

import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class AVMDLDNSParserBridge implements AVMDLDNSParserListener {
    private static final String TAG = "AVMDLDNSParserBridge";
    private static boolean v2Usable = true;
    public String host;
    String ipList = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ String m13102O000oO000o(AVMDLDNSParserBridge aVMDLDNSParserBridge) {
        aVMDLDNSParserBridge.getClass();
        return String.format(Locale.US, "****end call release:%s", aVMDLDNSParserBridge);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static /* synthetic */ String m13104O0O0oO0O0o(AVMDLDNSParserBridge aVMDLDNSParserBridge) {
        aVMDLDNSParserBridge.getClass();
        return String.format(Locale.US, "remove host:%s", aVMDLDNSParserBridge.host);
    }

    private static native void _notifyParserResult(long j, String str, String str2, long j2, String str3);

    private static native void _notifyParserResultV2(long j, String str, String str2, long j2, String str3, int i);

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ String m13108oOOoooOOoo(AVMDLDNSParserBridge aVMDLDNSParserBridge) {
        aVMDLDNSParserBridge.getClass();
        return String.format(Locale.US, "----start release:%s", aVMDLDNSParserBridge);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ String m13109oOoOoOoO(int i, boolean z, String str, int i2) {
        Locale locale = Locale.US;
        Integer numValueOf = Integer.valueOf(i);
        if (z) {
            str = AbstractJsonLexerKt.NULL;
        }
        return String.format(locale, "receive completion code:%d result:%s type:%d", numValueOf, str, Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009d A[Catch: all -> 0x0081, UnsatisfiedLinkError -> 0x00f3, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:7:0x0056, B:9:0x0062, B:11:0x0078, B:23:0x0095, B:25:0x009d, B:28:0x00cb, B:32:0x00e1, B:34:0x00ef, B:42:0x0105, B:44:0x0110, B:18:0x008b, B:39:0x00f9), top: B:53:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int parserResult(long r18, java.lang.String r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLDNSParserBridge.parserResult(long, java.lang.String, int, int, int):int");
    }

    public String getBackUp(String str) {
        AVMDLDNSInfo backUpIp;
        String str2 = (AVMDLDNSParser.getIntValue(5) != 1 || (backUpIp = IPCache.getInstance().getBackUpIp(str)) == null) ? null : backUpIp.mIpList;
        AVMDLLog.d(TAG, "****get backup ip result:" + str2);
        return str2;
    }

    public String getResult() {
        this.lock.lock();
        try {
            String str = this.ipList;
            this.lock.unlock();
            AVMDLLog.d(TAG, "****get result:" + str);
            return str;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public boolean isFinish() {
        return this.isFinish;
    }

    @Override // com.ss.mediakit.net.AVMDLDNSParserListener
    public void onCompletion(int i, String str, String str2, long j, String str3, int i2) {
        if (!this.isFinish && v2Usable) {
            parserResult(i, str, str2, j, str3, i2, 2);
        }
        if (this.isFinish) {
            return;
        }
        parserResult(i, str, str2, j, str3, i2, 1);
    }

    public void release() {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0OOOƶo0OOOདƶ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return AVMDLDNSParserBridge.m13108oOOoooOOoo(this.f14847oOooOoOooO);
            }
        });
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0OOoƷo0OOoݡƷ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParserBridge.m13104O0O0oO0O0o(this.f14848oOooOoOooO);
                }
            });
            AVMDLDNSParser.getInstance().removeHost(this.host, this);
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0Oo0Ƹo0Oo0۝Ƹ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLDNSParserBridge.m13102O000oO000o(this.f14850oOooOoOooO);
                }
            });
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str) {
        long j2;
        String str2;
        int i;
        if (v2Usable) {
            i = parserResult(j, str, 2, -1, -1);
            j2 = j;
            str2 = str;
        } else {
            j2 = j;
            str2 = str;
            i = 0;
        }
        return i <= 0 ? parserResult(j2, str2, 1, -1, -1) : i;
    }

    public void triggerRefresh(long j, String str, int i) {
        AVMDLDNSParser.getInstance().postDNSInfoRefreshMsg(str, i);
    }

    public int start(long j, String str, int i) {
        long j2;
        String str2;
        int i2;
        int i3;
        if (v2Usable) {
            i3 = parserResult(j, str, 2, i, -1);
            j2 = j;
            str2 = str;
            i2 = i;
        } else {
            j2 = j;
            str2 = str;
            i2 = i;
            i3 = 0;
        }
        return i3 <= 0 ? parserResult(j2, str2, 1, i2, -1) : i3;
    }

    public int start(long j, String str, int i, int i2) {
        long j2;
        String str2;
        int i3;
        int i4;
        int i5;
        if (v2Usable) {
            i5 = parserResult(j, str, 2, i, i2);
            j2 = j;
            str2 = str;
            i3 = i;
            i4 = i2;
        } else {
            j2 = j;
            str2 = str;
            i3 = i;
            i4 = i2;
            i5 = 0;
        }
        return i5 <= 0 ? parserResult(j2, str2, 1, i3, i4) : i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void parserResult(final int r20, java.lang.String r21, java.lang.String r22, final long r23, java.lang.String r25, int r26, int r27) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            r2 = r22
            java.lang.String r3 = "AVMDLDNSParserBridge"
            java.util.concurrent.locks.Lock r4 = r1.lock
            r4.lock()
            r4 = 0
            boolean r5 = r1.isFinish     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r6 = 1
            if (r5 != 0) goto L8f
            boolean r5 = com.ss.mediakit.medialoader.AVMDLLog.isLogLevelEnabled(r6)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            if (r5 == 0) goto L2e
            boolean r5 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            com.ss.mediakit.net.o0Ooƹo0Ooൕƹ r7 = new com.ss.mediakit.net.o0Ooƹo0Ooൕƹ     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r8 = r26
            r7.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r7)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            goto L30
        L28:
            r0 = move-exception
            goto Lb5
        L2b:
            r0 = move-exception
            goto La5
        L2e:
            r8 = r26
        L30:
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r9 = 0
            if (r0 == 0) goto L67
            r0 = 5
            int r0 = com.ss.mediakit.net.AVMDLDNSParser.getIntValue(r0)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            if (r0 != r6) goto L67
            java.lang.String r0 = "pare result is null, try get backupip"
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r0)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            com.ss.mediakit.net.IPCache r0 = com.ss.mediakit.net.IPCache.getInstance()     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r13 = r21
            com.ss.mediakit.net.AVMDLDNSInfo r0 = r0.getBackUpIp(r13)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            if (r0 == 0) goto L69
            java.lang.String r2 = r0.mIpList     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            int r0 = r0.mType     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            boolean r5 = com.ss.mediakit.medialoader.AVMDLLog.isLogLevelEnabled(r6)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            if (r5 == 0) goto L62
            com.ss.mediakit.net.o0OoOƺo0OoOပƺ r5 = new com.ss.mediakit.net.o0OoOƺo0OoOပƺ     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r5.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r5)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
        L62:
            r18 = r0
            r15 = r9
        L65:
            r14 = r2
            goto L6e
        L67:
            r13 = r21
        L69:
            r15 = r23
            r18 = r8
            goto L65
        L6e:
            r1.ipList = r14     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r1.isFinish = r6     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            long r11 = r1.handle     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 == 0) goto L9f
            r0 = 2
            r2 = r27
            if (r2 != r0) goto L85
            com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable = r6     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r17 = r25
            _notifyParserResultV2(r11, r13, r14, r15, r17, r18)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            goto L9f
        L85:
            com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable = r4     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r13 = r21
            r17 = r25
            _notifyParserResult(r11, r13, r14, r15, r17)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            goto L9f
        L8f:
            boolean r5 = com.ss.mediakit.medialoader.AVMDLLog.isLogLevelEnabled(r6)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            if (r5 == 0) goto L9f
            com.ss.mediakit.net.o0Oooƻo0OooԹƻ r5 = new com.ss.mediakit.net.o0Oooƻo0OooԹƻ     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            r6 = r23
            r5.<init>()     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r5)     // Catch: java.lang.Throwable -> L28 java.lang.UnsatisfiedLinkError -> L2b
        L9f:
            java.util.concurrent.locks.Lock r0 = r1.lock
            r0.unlock()
            return
        La5:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L28
            com.ss.mediakit.medialoader.AVMDLLog.d(r3, r0)     // Catch: java.lang.Throwable -> L28
            boolean r0 = com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable     // Catch: java.lang.Throwable -> L28
            if (r0 == 0) goto Lb2
            com.ss.mediakit.net.AVMDLDNSParserBridge.v2Usable = r4     // Catch: java.lang.Throwable -> L28
        Lb2:
            r1.isFinish = r4     // Catch: java.lang.Throwable -> L28
            goto L9f
        Lb5:
            java.util.concurrent.locks.Lock r2 = r1.lock
            r2.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLDNSParserBridge.parserResult(int, java.lang.String, java.lang.String, long, java.lang.String, int, int):void");
    }
}
