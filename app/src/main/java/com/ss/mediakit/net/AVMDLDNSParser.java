package com.ss.mediakit.net;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class AVMDLDNSParser {
    public static final int AVMDL_DNS_BACKUP_TYPE = 1;
    public static final int AVMDL_DNS_DEFAULT_EXPIRED_TIME = 2;
    public static final int AVMDL_DNS_DISABLE_PARALLEL_FOR_EXPIRED_CACHE = 11;
    public static final int AVMDL_DNS_ENABLE_BACKUP_IP = 5;
    public static final int AVMDL_DNS_ENABLE_DNS_LOG = 7;
    public static final int AVMDL_DNS_ENABLE_PARALLEL = 4;
    public static final int AVMDL_DNS_ENABLE_REFRESH = 6;
    public static final int AVMDL_DNS_FORCE_EXPIRED_TIME = 10;
    public static final int AVMDL_DNS_GOOGLE_PARSE_HOST = 9;
    public static final int AVMDL_DNS_MAIN_DELAYED_USE_BACKUP_FOR_EXPIRED_CACHE_TIME = 12;
    public static final int AVMDL_DNS_MAIN_DELAYED_USE_BACKUP_TIME = 3;
    public static final int AVMDL_DNS_MAIN_TYPE = 0;
    public static final int AVMDL_DNS_OWN_PARSE_HOST = 8;
    public static final int DNS_TYPE_BACKUP_IP = 11;
    public static final int DNS_TYPE_HTTP_ALI = 1;
    public static final int DNS_TYPE_HTTP_CUSTOM = 4;
    public static final int DNS_TYPE_HTTP_GOOGLE = 3;
    public static final int DNS_TYPE_HTTP_OWN = 2;
    public static final int DNS_TYPE_HTTP_OWN_HASH = 5;
    public static final int DNS_TYPE_HTTP_SERVER = 10;
    public static final int DNS_TYPE_LOCAL = 0;
    public static final int PARSER_IS_BACKUP = 1;
    public static final int PARSER_IS_MAIN = 0;
    private static final String TAG = "AVMDLDNSParser";
    public static AVMDLCustomHTTPDNSParser mCustomHttpDNSParser = null;
    public static int mGloabalDisableParallelForExpiredCache = 0;
    public static int mGlobalBackType = 2;
    public static int mGlobalBackUpDelayedTime = 0;
    public static int mGlobalBackUpDelayedTimeForExpiredCache = 0;
    public static int mGlobalDefaultExpiredTime = 60;
    public static int mGlobalEnableBackUpIp = 0;
    public static int mGlobalEnableDNSLog = 0;
    public static int mGlobalEnableParallel = 0;
    public static int mGlobalEnableRefresh = 0;
    public static int mGlobalForceExpiredTime = 0;
    public static String mGlobalGoogleDNSParseHost = "";
    public static int mGlobalMainType = 0;
    public static String mGlobalOwnDNSParseHost = "";
    private static volatile AVMDLDNSParser mInstance;
    public static AVMDLNetClientMaker mNetClientMaker;
    private Handler mHandler;
    private int mRefCount;
    private int mState;
    private HandlerThread mThread;
    private int mType;
    private int mTimeOut = 5;
    private Lock mLock = new ReentrantLock();
    private Map<String, AVMDLHostProcessor> mProcessors = new HashMap();

    /* renamed from: com.ss.mediakit.net.AVMDLDNSParser$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        @SuppressLint({"CI_DefaultLocale"})
        public void handleMessage(Message message) {
            Object obj = message.obj;
            final AVMDLDNSInfo aVMDLDNSInfo = obj != null ? (AVMDLDNSInfo) obj : null;
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i = message.what;
                AVMDLLog.d(AVMDLDNSParser.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o00ooƬo00ooญƬ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "----receive msg what:%d info:%s", Integer.valueOf(i), aVMDLDNSInfo);
                    }
                });
            }
            int i2 = message.what;
            if (i2 == 2) {
                AVMDLDNSParser.this.proccessFailMsg(i2, aVMDLDNSInfo);
            } else if (i2 == 3) {
                AVMDLDNSParser.this.proccessSucMsg(i2, aVMDLDNSInfo);
            } else if (i2 == 4) {
                AVMDLDNSParser.this.proccessPreParseMsg(i2, aVMDLDNSInfo);
            } else if (i2 == 6) {
                AVMDLDNSParser.this.processBackupParseMsg(i2, aVMDLDNSInfo);
            } else if (i2 == 7) {
                AVMDLDNSParser.this.processBatchParseMsg(i2, aVMDLDNSInfo);
            } else if (i2 == 8) {
                AVMDLDNSParser.this.processDNSTypeChangedParseMsg(i2, aVMDLDNSInfo);
            }
            if (AVMDLLog.isLogLevelEnabled(1)) {
                final int i3 = message.what;
                AVMDLLog.d(AVMDLDNSParser.TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oo000ưoo000ວư
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****end proc msg what:%d info:%s", Integer.valueOf(i3), aVMDLDNSInfo);
                    }
                });
            }
        }
    }

    public AVMDLDNSParser() {
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.mThread = handlerThread;
        handlerThread.start();
        this.mHandler = new AnonymousClass1(this.mThread.getLooper());
    }

    private void addListenerInternal(final String str, final AVMDLDNSParserListener aVMDLDNSParserListener, final int i, int i2) {
        AVMDLHostProcessor aVMDLHostProcessor;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oOOŲO0oOOࢲŲ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "---add listener:%s for host:%s dnstype:%d", aVMDLDNSParserListener, str, Integer.valueOf(i));
            }
        });
        this.mLock.lock();
        try {
            final AVMDLHostProcessor aVMDLHostProcessor2 = this.mProcessors.get(str);
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oOoųO0oOoৈų
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "get processor:%s", aVMDLHostProcessor2);
                }
            });
            final int i3 = mGlobalMainType;
            final int i4 = mGlobalBackType;
            boolean z = false;
            if (i == 2 || i == 3 || i == 5) {
                i3 = i;
                i4 = 0;
            }
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oo0ŴO0oo0ဉŴ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "mainType:%d backType:%d", Integer.valueOf(i3), Integer.valueOf(i4));
                }
            });
            if (aVMDLHostProcessor2 == null) {
                final AVMDLHostProcessor aVMDLHostProcessor3 = new AVMDLHostProcessor(str, this.mHandler, i3, i4, mGlobalBackUpDelayedTime, mGlobalEnableParallel, mGlobalBackUpDelayedTimeForExpiredCache);
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0ooŵO0ooॷŵ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "create processor:%s", aVMDLHostProcessor3);
                    }
                });
                aVMDLHostProcessor = aVMDLHostProcessor3;
                z = true;
            } else {
                aVMDLHostProcessor = aVMDLHostProcessor2;
            }
            if (aVMDLDNSParserListener != null && !aVMDLHostProcessor.mListeners.containsKey(aVMDLDNSParserListener)) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oooŷO0oooـŷ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "add listener", new Object[0]);
                    }
                });
                aVMDLHostProcessor.mListeners.put(aVMDLDNSParserListener, 1);
            }
            this.mProcessors.put(str, aVMDLHostProcessor);
            if (z) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OOOoźOOOoօź
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "new processor implement parse", new Object[0]);
                    }
                });
                AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i3, str, (String) null, 0L, (String) null, i2);
                if (mGloabalDisableParallelForExpiredCache <= 0 || aVMDLDNSParserListener != null) {
                    aVMDLHostProcessor.processMsg(5, aVMDLDNSInfo);
                } else {
                    aVMDLHostProcessor.processMsg(9, aVMDLDNSInfo);
                }
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OOo0ŻOOo0૭Ż
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end add listener", new Object[0]);
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public static AVMDLDNSParser getInstance() {
        if (mInstance == null) {
            synchronized (AVMDLDNSParser.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new AVMDLDNSParser();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public static int getIntValue(final int i) {
        final int i2;
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoO0oƋOoO0oǯƋ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----get value for key:%d", Integer.valueOf(i));
            }
        });
        synchronized (AVMDLDNSParser.class) {
            try {
                switch (i) {
                    case 0:
                        i2 = mGlobalMainType;
                        break;
                    case 1:
                        i2 = mGlobalBackType;
                        break;
                    case 2:
                        i2 = mGlobalDefaultExpiredTime;
                        break;
                    case 3:
                        i2 = mGlobalBackUpDelayedTime;
                        break;
                    case 4:
                        i2 = mGlobalEnableParallel;
                        break;
                    case 5:
                        i2 = mGlobalEnableBackUpIp;
                        break;
                    case 6:
                        i2 = mGlobalEnableRefresh;
                        break;
                    case 7:
                        i2 = mGlobalEnableDNSLog;
                        break;
                    case 8:
                    case 9:
                    default:
                        i2 = Integer.MIN_VALUE;
                        break;
                    case 10:
                        i2 = mGlobalForceExpiredTime;
                        break;
                    case 11:
                        i2 = mGloabalDisableParallelForExpiredCache;
                        break;
                    case 12:
                        i2 = mGlobalBackUpDelayedTimeForExpiredCache;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoO0OƌOoO0Oҏƌ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "****get value:%d for key:%d", Integer.valueOf(i2), Integer.valueOf(i));
            }
        });
        return i2;
    }

    public static AVMDLNetClient getNetClient() {
        AVMDLNetClient netClient;
        synchronized (AVMDLDNSParser.class) {
            try {
                AVMDLNetClientMaker aVMDLNetClientMaker = mNetClientMaker;
                netClient = aVMDLNetClientMaker != null ? aVMDLNetClientMaker.getNetClient() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return netClient == null ? new AVMDLHTTPNetwork() : netClient;
    }

    public void proccessFailMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoOO0ƏOoOO0ҞƏ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "proc fail msg  fail, info or host is null", new Object[0]);
                }
            });
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoOoƒOoOoतƒ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----proc fail msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
            }
        });
        this.mLock.lock();
        try {
            final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoOoOƓOoOoOಢƓ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost);
                }
            });
            if (aVMDLHostProcessor != null && aVMDLHostProcessor.isValidSourceId(aVMDLDNSInfo.mId)) {
                aVMDLHostProcessor.processResult(i, aVMDLDNSInfo);
                if (aVMDLHostProcessor.isEnd()) {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Ooo00ƕOoo00ชƕ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "processor end, notify result", new Object[0]);
                        }
                    });
                    for (final AVMDLDNSParserListener aVMDLDNSParserListener : aVMDLHostProcessor.mListeners.keySet()) {
                        if (aVMDLDNSParserListener != null) {
                            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Ooo0OƗOoo0OઘƗ
                                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                public final String get() {
                                    return String.format(Locale.US, "listener:%s oncompletion fail", aVMDLDNSParserListener);
                                }
                            });
                            aVMDLDNSParserListener.onCompletion(0, aVMDLDNSInfo.mHost, null, 0L, null, aVMDLDNSInfo.mType);
                        }
                    }
                    aVMDLHostProcessor.mListeners.clear();
                    this.mProcessors.remove(aVMDLDNSInfo.mHost);
                } else {
                    AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Ooo0oƘOoo0oฑƘ
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return String.format(Locale.US, "processor is not end", new Object[0]);
                        }
                    });
                }
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OooOoƛOooOo߰ƛ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end proc fail msg what", new Object[0]);
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public void proccessPreParseMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (mGlobalEnableRefresh <= 0) {
            AVMDLLog.d(TAG, "not support preparse");
            return;
        }
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0Oo0ũO0Oo0ಒũ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "proc pre msg  fail, info or host is null", new Object[0]);
                }
            });
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0OooūO0Oooېū
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----proc pre parse msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
            }
        });
        final AVMDLDNSInfo aVMDLDNSInfo2 = IPCache.getInstance().get(aVMDLDNSInfo.mHost);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0o00ŬO0o00̹Ŭ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                AVMDLDNSInfo aVMDLDNSInfo3 = aVMDLDNSInfo2;
                return String.format(Locale.US, "cache:%s expiredT:%d", aVMDLDNSInfo3, Long.valueOf(aVMDLDNSInfo3 == null ? -1L : aVMDLDNSInfo3.mExpiredTime));
            }
        });
        if (aVMDLDNSInfo2 == null || aVMDLDNSInfo2.mExpiredTime < jCurrentTimeMillis) {
            AVMDLLog.d(TAG, "add host for preparse");
            addListenerInternal(aVMDLDNSInfo.mHost, null, aVMDLDNSInfo.mType, aVMDLDNSInfo.mTaskType);
        }
        AVMDLLog.d(TAG, "****proc pre parse msg what:%d host:%s");
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void proccessSucMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        HashMap<AVMDLDNSParserListener, Integer> map;
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OOoOŽOOoOࣗŽ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "proc suc msg  fail, info or host is null", new Object[0]);
                }
            });
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Oo0OOƂOo0OOஐƂ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----proc suc msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
            }
        });
        this.mLock.lock();
        try {
            final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Oo0OoƃOo0Oo෦ƃ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost);
                }
            });
            if (aVMDLHostProcessor != null && (map = aVMDLHostProcessor.mListeners) != null) {
                for (final AVMDLDNSParserListener aVMDLDNSParserListener : map.keySet()) {
                    if (aVMDLDNSParserListener != null) {
                        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Oo0o0ƄOo0o0కƄ
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return String.format(Locale.US, "listener:%s oncompletion suc", aVMDLDNSParserListener);
                            }
                        });
                        aVMDLDNSParserListener.onCompletion(0, aVMDLDNSInfo.mHost, aVMDLDNSInfo.mIpList, aVMDLDNSInfo.mExpiredTime, aVMDLDNSInfo.mExtraInfo, aVMDLDNSInfo.mType);
                    }
                }
                aVMDLHostProcessor.mListeners.clear();
                this.mProcessors.remove(aVMDLDNSInfo.mHost);
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Oo0oOƆOo0oOࡂƆ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "remove all listeners and remove host", new Object[0]);
                    }
                });
            }
            sendPreParseMsg(aVMDLDNSInfo.mHost, aVMDLDNSInfo.mExpiredTime - System.currentTimeMillis(), aVMDLDNSInfo.mTaskType);
            reportLog(aVMDLDNSInfo);
            this.mLock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoO0ƊOoO0јƊ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end proc suc msg", new Object[0]);
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void processBackupParseMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OooooƞOooooלƞ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "proc parser msg  fail, info or host is null", new Object[0]);
                }
            });
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoooOƟOoooOˡƟ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----proc parser msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
            }
        });
        this.mLock.lock();
        try {
            final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(aVMDLDNSInfo.mHost);
            if (aVMDLHostProcessor != null) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o0000Ơo0000ୋƠ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "----get processor:%s host:%s", aVMDLHostProcessor, aVMDLDNSInfo.mHost);
                    }
                });
                aVMDLHostProcessor.processMsg(i, aVMDLDNSInfo);
            } else {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o000ơo000ࠦơ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "****get processor null for host:%s", aVMDLDNSInfo.mHost);
                    }
                });
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o000oƣo000o০ƣ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end proc parser msg", new Object[0]);
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void processBatchParseMsg(final int i, AVMDLDNSInfo aVMDLDNSInfo) {
        String[] strArr;
        int i2;
        if (aVMDLDNSInfo == null || (strArr = aVMDLDNSInfo.mHosts) == null || strArr.length == 0) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o00OƦo00O॔Ʀ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "proc parser msg  fail, info or host is null", new Object[0]);
                }
            });
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o00OOƧo00OOਹƧ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----proc batch parse msg what:%d", Integer.valueOf(i));
            }
        });
        if (mGlobalEnableParallel <= 0 && (i2 = mGlobalMainType) != 2 && i2 != 5) {
            new LocalDNSHosts(aVMDLDNSInfo.mHosts, this.mHandler).start();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o00o0Ʃo00o0శƩ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end proc batch parser msg", new Object[0]);
                }
            });
        } else {
            try {
                new HTTPDNSHosts(aVMDLDNSInfo.mHosts, null, mGlobalMainType == 5 ? 5 : 2, this.mHandler).start();
            } catch (Exception e) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o00Ooƨo00Oo٨ƨ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "parse end create httpdnshosts fail" + e, new Object[0]);
                    }
                });
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public void processDNSTypeChangedParseMsg(final int i, final AVMDLDNSInfo aVMDLDNSInfo) {
        if (aVMDLDNSInfo == null || aVMDLDNSInfo.mHost == null) {
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O00ooťO00ooӂť
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "proc main parse msg  fail, info or host is null", new Object[0]);
                }
            });
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0O0oŦO0O0oࢼŦ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----proc dnstype change parse msg what:%d host:%s", Integer.valueOf(i), aVMDLDNSInfo.mHost);
            }
        });
        this.mLock.lock();
        try {
            getInstance().addHost(aVMDLDNSInfo.mHost, null, aVMDLDNSInfo.mType, aVMDLDNSInfo.mTaskType);
            this.mLock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0OOoŨO0OOoચŨ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end proc main parse msg", new Object[0]);
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public static void processHijack() {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOoooĚoOoooюĚ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "----process hijack old dnsmain:%d back:%d", Integer.valueOf(AVMDLDNSParser.mGlobalMainType), Integer.valueOf(AVMDLDNSParser.mGlobalBackType));
            }
        });
        int i = mGlobalMainType;
        if (i == 0) {
            mGlobalMainType = mGlobalBackType;
            mGlobalBackType = i;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOoOŞoOoO๓Ş
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "****process hijack new dnsmain:%d back:%d", Integer.valueOf(AVMDLDNSParser.mGlobalMainType), Integer.valueOf(AVMDLDNSParser.mGlobalBackType));
            }
        });
    }

    private void removeListenerInternal(final String str, final AVMDLDNSParserListener aVMDLDNSParserListener) {
        if (TextUtils.isEmpty(str) || aVMDLDNSParserListener == null) {
            return;
        }
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOooOęoOooOၑę
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "---remove listener:%s for host:%s", aVMDLDNSParserListener, str);
            }
        });
        this.mLock.lock();
        try {
            final AVMDLHostProcessor aVMDLHostProcessor = this.mProcessors.get(str);
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0o0OŮO0o0OࢎŮ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "get processor:%s", aVMDLHostProcessor);
                }
            });
            if (aVMDLHostProcessor != null) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Oo00oƀOo00oરƀ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "remove listener", new Object[0]);
                    }
                });
                aVMDLHostProcessor.mListeners.remove(aVMDLDNSParserListener);
            }
            if (aVMDLHostProcessor != null && aVMDLHostProcessor.mListeners.size() == 0) {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoOooƔOoOooғƔ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "listeners empty for processors", new Object[0]);
                    }
                });
            }
            this.mLock.unlock();
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o000OƢo000OཱƢ
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "****end remove listener", new Object[0]);
                }
            });
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    private void reportLog(AVMDLDNSInfo aVMDLDNSInfo) throws JSONException {
        if (aVMDLDNSInfo == null || TextUtils.isEmpty(aVMDLDNSInfo.mIpList) || mGlobalEnableDNSLog <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("log_type", "mdl_dns_log");
            jSONObject.put("dns_type", aVMDLDNSInfo.mType);
            jSONObject.put("ip_list", aVMDLDNSInfo.mIpList);
            AVMDLDataLoader.getInstance().onLogInfo(15, 0, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    private void sendBatchParseMsg(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.d(TAG, "hosts null not need do batch parse");
            return;
        }
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(mGlobalMainType, strArr, (String) null, 0L, (String) null, -1);
        Message message = new Message();
        message.what = 7;
        message.obj = aVMDLDNSInfo;
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.Oooo0ƜOooo0भƜ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "send msg for batch parse", new Object[0]);
            }
        });
        this.mHandler.sendMessage(message);
    }

    private void sendPreParseMsg(String str, final long j, int i) {
        if (TextUtils.isEmpty(str) || j <= 0) {
            AVMDLLog.d(TAG, "host is null or delayTimeMs invalid,not support preparse");
            return;
        }
        if (mGlobalEnableRefresh > 0) {
            final AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(mGlobalMainType, str, (String) null, 0L, (String) null, i);
            Message message = new Message();
            message.what = 4;
            message.obj = aVMDLDNSInfo;
            AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0oO0űO0oO0ƙű
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return String.format(Locale.US, "send preparse for host:%s delayTime:%d", aVMDLDNSInfo.mHost, Long.valueOf(j + 3000));
                }
            });
            this.mHandler.sendMessageDelayed(message, j + 3000);
        }
    }

    public static void setClientMaker(AVMDLNetClientMaker aVMDLNetClientMaker) {
        synchronized (AVMDLDNSParser.class) {
            if (aVMDLNetClientMaker != null) {
                try {
                    mNetClientMaker = aVMDLNetClientMaker;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static void setCustomHttpDNSParser(final AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser) {
        synchronized (AVMDLDNSParser.class) {
            try {
                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.OoooƝOoooैƝ
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return String.format(Locale.US, "set custom http dns parser:%d", Integer.valueOf(aVMDLCustomHTTPDNSParser == null ? 0 : 1));
                    }
                });
                if (aVMDLCustomHTTPDNSParser != null) {
                    mCustomHttpDNSParser = aVMDLCustomHTTPDNSParser;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static void setIntValue(final int i, final int i2) {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.o00O0ƥo00O0υƥ
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "****set value:%d for key:%d", Integer.valueOf(i2), Integer.valueOf(i));
            }
        });
        synchronized (AVMDLDNSParser.class) {
            try {
                switch (i) {
                    case 0:
                        mGlobalMainType = i2;
                        break;
                    case 1:
                        mGlobalBackType = i2;
                        break;
                    case 2:
                        mGlobalDefaultExpiredTime = i2;
                        break;
                    case 3:
                        mGlobalBackUpDelayedTime = i2;
                        break;
                    case 4:
                        mGlobalEnableParallel = i2;
                        break;
                    case 5:
                        mGlobalEnableBackUpIp = i2;
                        break;
                    case 6:
                        mGlobalEnableRefresh = i2;
                        break;
                    case 7:
                        mGlobalEnableDNSLog = i2;
                        break;
                    case 10:
                        mGlobalForceExpiredTime = i2;
                        break;
                    case 11:
                        mGloabalDisableParallelForExpiredCache = i2;
                        break;
                    case 12:
                        mGlobalBackUpDelayedTimeForExpiredCache = i2;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setStringValue(final int i, final String str) {
        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O0o0oůO0o0oͻů
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return String.format(Locale.US, "****set value:%s for key:%d", str, Integer.valueOf(i));
            }
        });
        synchronized (AVMDLDNSParser.class) {
            try {
                if (i != 8) {
                    if (i == 9 && !TextUtils.isEmpty(str)) {
                        mGlobalGoogleDNSParseHost = str;
                    }
                } else if (!TextUtils.isEmpty(str)) {
                    mGlobalOwnDNSParseHost = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateDNSInfo(String str, String str2, long j) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AVMDLLog.d(TAG, "ip direct info invalid");
            return;
        }
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(10, str, str2, (j + mGlobalDefaultExpiredTime) * 1000, (String) null, -1);
        AVMDLLog.d(TAG, "server iplist, host = " + str + " type = 10 iplist = " + str2);
        IPCache.getInstance().put(str, aVMDLDNSInfo);
    }

    public void addHost(String str, AVMDLDNSParserListener aVMDLDNSParserListener, int i, int i2) {
        addListenerInternal(str, aVMDLDNSParserListener, i, i2);
    }

    public void doParseHosts(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.d(TAG, "hosts is null, not need do batch host parse");
            return;
        }
        int length = strArr.length;
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                if (IPCache.getInstance().get(strArr[i]) != null) {
                    if (AVMDLLog.isLogLevelEnabled(1)) {
                        final String str = strArr[i];
                        AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.oOOooşoOOooವş
                            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                            public final String get() {
                                return String.format(Locale.US, "for host:%s has dns info not need do batch parse", str);
                            }
                        });
                    }
                    strArr[i] = null;
                    length--;
                } else {
                    this.mLock.lock();
                    try {
                        if (this.mProcessors.get(strArr[i]) != null) {
                            if (AVMDLLog.isLogLevelEnabled(1)) {
                                final String str2 = strArr[i];
                                AVMDLLog.d(TAG, new AVMDLLog.LogMessageSupplier() { // from class: com.ss.mediakit.net.O000oŠO000o͗Š
                                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                    public final String get() {
                                        return String.format(Locale.US, "for host:%s has processor not need do batch parse", str2);
                                    }
                                });
                            }
                            strArr[i] = null;
                            length--;
                        }
                        this.mLock.unlock();
                    } catch (Throwable th) {
                        this.mLock.unlock();
                        throw th;
                    }
                }
            }
        }
        if (length == 0) {
            AVMDLLog.d(TAG, "has no hosts need do batch parse");
        } else {
            sendBatchParseMsg(strArr);
        }
    }

    public void postDNSInfoRefreshMsg(String str, int i) {
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i, str, (String) null, 0L, (String) null, -1);
        Message message = new Message();
        message.what = 8;
        message.obj = aVMDLDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public void postParseHostMsg(String str, int i, int i2) {
        AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i, str, (String) null, 0L, (String) null, i2);
        Message message = new Message();
        message.what = 5;
        message.obj = aVMDLDNSInfo;
        this.mHandler.sendMessage(message);
    }

    public void release() {
    }

    public void removeHost(String str, AVMDLDNSParserListener aVMDLDNSParserListener) {
        removeListenerInternal(str, aVMDLDNSParserListener);
    }

    public void setBackUpIP(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        IPCache.getInstance().putBackUpIp(str, new AVMDLDNSInfo(11, str, str2, 0L, (String) null, -1));
    }
}
