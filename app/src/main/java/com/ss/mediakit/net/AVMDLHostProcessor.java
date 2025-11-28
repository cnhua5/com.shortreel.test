package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes6.dex */
public class AVMDLHostProcessor {
    private static final int BACKUP_DNS = 1;
    private static final int MAIN_DNS = 0;
    public static final int STATE_IS_IDLE = 0;
    public static final int STATE_IS_PARSE_END_ERROR = 2;
    public static final int STATE_IS_PARSE_END_SUC = 3;
    public static final int STATE_IS_WAIT_RESULT = 1;
    private static final String TAG = "AVMDLHostProcessor";
    private int mBackUpDelayedTime;
    private int mBackUpDelayedTimeForExpiredCache;
    private int mBackUpType;
    private int mEnableParallel;
    private Handler mHandler;
    public String mHost;
    public HashMap<AVMDLDNSParserListener, Integer> mListeners;
    private int mMainType;
    private BaseDNS[] mParsers;
    private int[] mStates;

    public AVMDLHostProcessor(String str, Handler handler, int i, int i2, int i3, int i4) {
        this.mMainType = i;
        this.mBackUpType = i2;
        this.mHandler = handler;
        this.mHost = str;
        this.mBackUpDelayedTime = i3;
        this.mEnableParallel = i4;
        this.mStates = new int[2];
        this.mParsers = new BaseDNS[2];
        for (int i5 = 0; i5 < 2; i5++) {
            this.mParsers[i5] = null;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            this.mStates[i6] = 0;
        }
        this.mListeners = new HashMap<>();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static /* synthetic */ String m13115O0OOoO0OOo(AVMDLHostProcessor aVMDLHostProcessor) {
        aVMDLHostProcessor.getClass();
        return String.format(Locale.US, "BackUpDelayedTime:%d enableparallel:%d send backup delay first", Integer.valueOf(aVMDLHostProcessor.mBackUpDelayedTime), Integer.valueOf(aVMDLHostProcessor.mEnableParallel));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static /* synthetic */ String m13117O0OooO0Ooo(AVMDLHostProcessor aVMDLHostProcessor) {
        aVMDLHostProcessor.getClass();
        return String.format(Locale.US, "mBackUpDelayedTimeForExpiredCache:%d send backup delay first", Integer.valueOf(aVMDLHostProcessor.mBackUpDelayedTimeForExpiredCache));
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static /* synthetic */ String m13122O0oOOO0oOO(AVMDLHostProcessor aVMDLHostProcessor) {
        aVMDLHostProcessor.getClass();
        return String.format(Locale.US, "BackUpDelayedTime:%d enableparallel:%d send backup delay first", Integer.valueOf(aVMDLHostProcessor.mBackUpDelayedTime), Integer.valueOf(aVMDLHostProcessor.mEnableParallel));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static /* synthetic */ String m13124O0oo0O0oo0(AVMDLHostProcessor aVMDLHostProcessor, AVMDLDNSInfo aVMDLDNSInfo) {
        aVMDLHostProcessor.getClass();
        return String.format(Locale.US, "create backup dns type:%d host:%s", Integer.valueOf(aVMDLHostProcessor.mBackUpType), aVMDLDNSInfo.mHost);
    }

    @SuppressLint({"CI_DefaultLocale"})
    private BaseDNS createDNSParser(final String str, final int i, int i2, int i3) {
        CreateConstructor createConstructor;
        try {
            createConstructor = AVMDLDNSManager.getInstance().getCreateConstructor(i);
        } catch (Exception e) {
            e.printStackTrace();
            createConstructor = null;
        }
        CreateConstructor createConstructor2 = createConstructor;
        if (createConstructor2 != null) {
            return createConstructor2.createDns(str, null, i, this.mHandler, i3);
        }
        if (i != 4 || AVMDLDNSParser.mCustomHttpDNSParser == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0oOǂo0oOЪǂ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "create local dns parser for host:%s type:%d", str, Integer.valueOf(i));
                }
            });
            return new LocalDNS(str, this.mHandler, i3);
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0oO0ǁo0oO0Ҋǁ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "create custom httpdns parser for host:%s type:%d", str, Integer.valueOf(i));
            }
        });
        return new CustomHTTPDNS(str, this.mHandler, i3);
    }

    private void doParseInternal(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0oOOǃo0oOO࣒ǃ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----do parse internal what:%d info:%s", Integer.valueOf(i), aVMDLDNSInfo);
            }
        });
        if (aVMDLDNSInfo == null) {
            return;
        }
        if ((i == 5 || i == 9) && this.mParsers[0] == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0oo0ǅo0oo0࣪ǅ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLHostProcessor.m13130oOoOoOoO(this.f14870oOooOoOooO, aVMDLDNSInfo);
                }
            });
            this.mStates[0] = 1;
            this.mParsers[0] = createDNSParser(aVMDLDNSInfo.mHost, this.mMainType, 0, aVMDLDNSInfo.mTaskType);
            this.mParsers[0].start();
            if (AVMDLDNSParser.mGloabalDisableParallelForExpiredCache <= 0) {
                Message message = new Message();
                message.what = 6;
                message.obj = aVMDLDNSInfo;
                if (this.mBackUpDelayedTime > 0 || this.mEnableParallel > 0) {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0O0ǊoO0O0ѰǊ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLHostProcessor.m13122O0oOOO0oOO(this.f14876oOooOoOooO);
                        }
                    });
                    this.mHandler.sendMessageDelayed(message, this.mBackUpDelayedTime * 1000);
                }
            } else if (i == 9) {
                Message message2 = new Message();
                message2.what = 6;
                message2.obj = aVMDLDNSInfo;
                if (this.mBackUpDelayedTimeForExpiredCache > 0) {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0ooǆo0ooӗǆ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLHostProcessor.m13117O0OooO0Ooo(this.f14873oOooOoOooO);
                        }
                    });
                    this.mHandler.sendMessageDelayed(message2, this.mBackUpDelayedTimeForExpiredCache * 1000);
                }
            } else {
                Message message3 = new Message();
                message3.what = 6;
                message3.obj = aVMDLDNSInfo;
                if (this.mBackUpDelayedTime > 0 || this.mEnableParallel > 0) {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0ooOǇo0ooO݁Ǉ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return AVMDLHostProcessor.m13115O0OOoO0OOo(this.f14872oOooOoOooO);
                        }
                    });
                    this.mHandler.sendMessageDelayed(message3, this.mBackUpDelayedTime * 1000);
                }
            }
        } else if (i == 6 && this.mParsers[1] == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO000ǋoO000ٷǋ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return AVMDLHostProcessor.m13124O0oo0O0oo0(this.f14874oOooOoOooO, aVMDLDNSInfo);
                }
            });
            this.mStates[1] = 1;
            this.mParsers[1] = createDNSParser(aVMDLDNSInfo.mHost, this.mBackUpType, 1, aVMDLDNSInfo.mTaskType);
            this.mParsers[1].start();
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0OOǎoO0OOĚǎ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "****do parse internal end", new Object[0]);
            }
        });
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ String m13130oOoOoOoO(AVMDLHostProcessor aVMDLHostProcessor, AVMDLDNSInfo aVMDLDNSInfo) {
        aVMDLHostProcessor.getClass();
        return String.format(Locale.US, "create main dns type:%d host:%s", Integer.valueOf(aVMDLHostProcessor.mMainType), aVMDLDNSInfo.mHost);
    }

    public boolean isEnd() {
        int i;
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.mParsers[i2] != null && (i = this.mStates[i2]) != 3 && i != 2) {
                return false;
            }
        }
        AVMDLLog.d(TAG, "all dns parse is end");
        return true;
    }

    public boolean isValidSourceId(final String str) {
        if (TextUtils.isEmpty(str)) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0OoǓoO0Oo̯Ǔ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "id: %s is empty", str);
                }
            });
            return false;
        }
        for (final int i = 0; i < 2; i++) {
            BaseDNS baseDNS = this.mParsers[i];
            if (baseDNS != null && str.equals(baseDNS.mId)) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0o0ǔoO0o0Цǔ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "id: %s is valid index: %d", str, Integer.valueOf(i));
                    }
                });
                return true;
            }
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0oǕoO0oՏǕ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "id: %s is valid", str);
            }
        });
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void processMsg(final int r6, final com.ss.mediakit.net.AVMDLDNSInfo r7) {
        /*
            r5 = this;
            com.ss.mediakit.net.o0o00Ƽo0o00ҸƼ r0 = new com.ss.mediakit.net.o0o00Ƽo0o00ҸƼ
            r0.<init>()
            java.lang.String r1 = "AVMDLHostProcessor"
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r0)
            r0 = 5
            r2 = 0
            if (r6 == r0) goto L37
            r0 = 6
            if (r6 == r0) goto L16
            r0 = 9
            if (r6 == r0) goto L37
            goto L48
        L16:
            int[] r0 = r5.mStates
            r2 = r0[r2]
            r3 = 1
            if (r2 == r3) goto L27
            r4 = 2
            if (r2 == r4) goto L27
            r4 = 3
            if (r2 == r4) goto L27
            int r2 = r5.mEnableParallel
            if (r2 <= 0) goto L48
        L27:
            r0 = r0[r3]
            if (r0 != 0) goto L48
            com.ss.mediakit.net.oO00oǏoO00oӊǏ r0 = new com.ss.mediakit.net.oO00oǏoO00oӊǏ
            r0.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r0)
            r5.doParseInternal(r6, r7)
            goto L48
        L37:
            int[] r0 = r5.mStates
            r0 = r0[r2]
            if (r0 != 0) goto L48
            com.ss.mediakit.net.oO00OǍoO00O߾Ǎ r0 = new com.ss.mediakit.net.oO00OǍoO00O߾Ǎ
            r0.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r0)
            r5.doParseInternal(r6, r7)
        L48:
            com.ss.mediakit.net.ooO00ǒooO00Οǒ r0 = new com.ss.mediakit.net.ooO00ǒooO00Οǒ
            r0.<init>()
            com.ss.mediakit.medialoader.AVMDLLog.d(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.mediakit.net.AVMDLHostProcessor.processMsg(int, com.ss.mediakit.net.AVMDLDNSInfo):void");
    }

    public void processResult(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0oOǖoO0oOฒǖ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                int i2 = i;
                AVMDLDNSInfo aVMDLDNSInfo2 = aVMDLDNSInfo;
                return String.format(Locale.US, "----process result what:%d id:%s host:%s", Integer.valueOf(i2), aVMDLDNSInfo2.mId, aVMDLDNSInfo2.mHost);
            }
        });
        String str = ((i == 2 || i == 3) && aVMDLDNSInfo != null) ? aVMDLDNSInfo.mId : null;
        if (TextUtils.isEmpty(str)) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oO0ooǗoO0ooԍǗ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****process result err id is empty", new Object[0]);
                }
            });
            return;
        }
        final int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                break;
            }
            BaseDNS baseDNS = this.mParsers[i2];
            if (baseDNS == null || !str.equals(baseDNS.mId)) {
                i2++;
            } else {
                this.mParsers[i2].close();
                this.mParsers[i2] = null;
                if (i == 3) {
                    this.mStates[i2] = 3;
                } else if (i == 2) {
                    this.mStates[i2] = 2;
                }
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOO00ǚoOO00ྰǚ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****process result parser index:%d is end, be close", Integer.valueOf(i2));
                    }
                });
            }
        }
        if (i2 == 0 && i == 2) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0o0ƽo0o0Ȋƽ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "mian dns parse error, try back up dns", new Object[0]);
                }
            });
            processMsg(6, new AVMDLDNSInfo(this.mBackUpType, aVMDLDNSInfo.mHost, (String) null, 0L, (String) null, aVMDLDNSInfo.mTaskType));
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0o0Oƾo0o0Oĉƾ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                int i3 = i;
                AVMDLDNSInfo aVMDLDNSInfo2 = aVMDLDNSInfo;
                return String.format(Locale.US, "****end process result what:%d id:%s host:%s", Integer.valueOf(i3), aVMDLDNSInfo2.mId, aVMDLDNSInfo2.mHost);
            }
        });
    }

    public AVMDLHostProcessor(String str, Handler handler, int i, int i2, int i3, int i4, int i5) {
        this.mMainType = i;
        this.mBackUpType = i2;
        this.mHandler = handler;
        this.mHost = str;
        this.mBackUpDelayedTime = i3;
        this.mBackUpDelayedTimeForExpiredCache = i5;
        this.mEnableParallel = i4;
        this.mStates = new int[2];
        this.mParsers = new BaseDNS[2];
        for (int i6 = 0; i6 < 2; i6++) {
            this.mParsers[i6] = null;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            this.mStates[i7] = 0;
        }
        this.mListeners = new HashMap<>();
    }
}
